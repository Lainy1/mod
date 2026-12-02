package net.lainy.servermod_skills.client.effect;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.client.anim.*;
import net.lainy.servermod_skills.client.trail.SwordTrailManager;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.List;

/**
 * Renders 3D Sword Art Online visual effects synchronized with GeckoLib 4 & SPA:
 *  1) SAOPreMotionFlash: running guard-to-tip luminous energy pulse + iconic 4-point
 *     cross-shaped star glint along the blade during PRE_MOTION + converging charge sparks.
 *  2) SAOHitSparks: flat 3D spinning Aincrad geometric shards (triangles & diamonds)
 *     bursting outward from struck targets with neon color + incandescent white core.
 */
@Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class SaoEffectsRenderer {

    private SaoEffectsRenderer() {
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null) {
            return;
        }

        float partialTick = event.getPartialTick();
        long nowNanos = System.nanoTime();
        Camera camera = event.getCamera();
        Vec3 camPos = camera.getPosition();
        Vector3f camLeft = camera.getLeftVector();
        Vector3f camUp = camera.getUpVector();

        // Collect players currently in PRE_MOTION for SAOPreMotionFlash
        boolean hasPreMotion = false;
        for (AbstractClientPlayer player : level.players()) {
            CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
            if (sampled != null && sampled.phase() == SaoAnimationPhase.PRE_MOTION) {
                hasPreMotion = true;
                break;
            }
        }

        List<SaoEffectManager.HitShard> hitShards = SaoEffectManager.getAndPruneHitShards(nowNanos);
        List<SaoEffectManager.ChargeSpark> chargeSparks = SaoEffectManager.getAndPruneChargeSparks(nowNanos);
        List<SaoEffectManager.ShockwaveRing> shockwaves = SaoEffectManager.getAndPruneShockwaves(nowNanos);
        List<SaoEffectManager.HexBarrier> hexBarriers = SaoEffectManager.getAndPruneHexBarriers(nowNanos);
        List<SaoEffectManager.EclipseSphere> eclipseSpheres = SaoEffectManager.getAndPruneEclipseSpheres(nowNanos);

        if (!hasPreMotion && hitShards.isEmpty() && chargeSparks.isEmpty()
                && shockwaves.isEmpty() && hexBarriers.isEmpty() && eclipseSpheres.isEmpty()) {
            return;
        }

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        poseStack.translate(-camPos.x, -camPos.y, -camPos.z);
        Matrix4f matrix = poseStack.last().pose();

        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.getBuilder();

        // 1) Render SAOPreMotionFlash (running hilt->tip pulse + 4-point cross glint + spark emission)
        if (hasPreMotion) {
            for (AbstractClientPlayer player : level.players()) {
                PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(player.getId());
                CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
                if (anim == null || sampled == null || sampled.phase() != SaoAnimationPhase.PRE_MOTION) {
                    continue;
                }
                renderPreMotionFlash(player, anim, sampled, partialTick, matrix, tesselator, buffer, camLeft, camUp);
            }
        }

        // 2) Render converging Pre-Motion sparks
        if (!chargeSparks.isEmpty()) {
            renderChargeSparks(chargeSparks, nowNanos, matrix, tesselator, buffer, camLeft, camUp);
        }

        // 3) Render 3D flat luminous Aincrad geometric SAOHitSparks (triangles & diamonds)
        if (!hitShards.isEmpty()) {
            renderHitShards(hitShards, nowNanos, matrix, tesselator, buffer);
        }

        // 4) Render expanding 3D SAOShockwave rings
        if (!shockwaves.isEmpty()) {
            renderShockwaves(shockwaves, nowNanos, matrix, tesselator, buffer);
        }

        // 5) Render Cross Block hexagonal SAO barriers
        if (!hexBarriers.isEmpty()) {
            renderHexBarriers(hexBarriers, nowNanos, matrix, tesselator, buffer);
        }

        // 6) Render The Eclipse 3D burst sphere & corona
        if (!eclipseSpheres.isEmpty()) {
            renderEclipseSpheres(eclipseSpheres, nowNanos, matrix, tesselator, buffer, camLeft, camUp);
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        poseStack.popPose();
    }

    private static void renderPreMotionFlash(
            AbstractClientPlayer player,
            PlayerAnimationManager.ActivePlayerAnim anim,
            CharacterPose.SampledPose sampled,
            float partialTick,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer,
            Vector3f camLeft,
            Vector3f camUp
    ) {
        float progress = Mth.clamp(sampled.preMotionProgress(), 0f, 1f);
        WeaponCategory cat = WeaponCategory.resolveActiveCategory(player);
        WeaponStanceRegistry.WeaponStance stance = cat != null ? WeaponStanceRegistry.get(cat) : null;
        boolean heavy = cat == WeaponCategory.TWO_HANDED_SWORD || cat == WeaponCategory.TWO_HANDED_BATTLE_AXE;

        int primaryHex = anim.trailColorHex();
        int secondaryHex = stance != null ? stance.dynamics().preMotionSecondaryHex() : 0xFFFFFF;
        if (stance != null && (cat == WeaponCategory.TWO_HANDED_SWORD || cat == WeaponCategory.TWO_HANDED_BATTLE_AXE)) {
            primaryHex = stance.dynamics().preMotionPrimaryHex();
            secondaryHex = stance.dynamics().preMotionSecondaryHex();
        }

        boolean isThrust = (anim.animationId().startsWith("rapier_") && !"rapier_folium".equals(anim.animationId()))
                || "dagger_rapid_bite".equals(anim.animationId())
                || "dual_crimson_splash".equals(anim.animationId())
                || "thrust_linear".equals(anim.animationId())
                || "vorpal_strike".equals(anim.animationId())
                || "one_hand_vorpal_strike".equals(anim.animationId())
                || "one_hand_rage_spike".equals(anim.animationId());

        renderBladePreMotionFlash(player, anim, sampled, partialTick, false, isThrust, heavy,
                progress, primaryHex, secondaryHex, matrix, tesselator, buffer, camLeft, camUp);

        if (anim.dualWielding()) {
            int offPrimary = (anim.secondaryColorHex() != 0xFFFFFF && anim.secondaryColorHex() != primaryHex)
                    ? anim.secondaryColorHex()
                    : 0x40FFF2;
            renderBladePreMotionFlash(player, anim, sampled, partialTick, true, isThrust, false,
                    progress, offPrimary, 0xFFFFFF, matrix, tesselator, buffer, camLeft, camUp);
        }
    }

    private static void renderBladePreMotionFlash(
            AbstractClientPlayer player,
            PlayerAnimationManager.ActivePlayerAnim anim,
            CharacterPose.SampledPose sampled,
            float partialTick,
            boolean offHand,
            boolean isThrust,
            boolean heavy,
            float progress,
            int primaryHex,
            int secondaryHex,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer,
            Vector3f camLeft,
            Vector3f camUp
    ) {
        float r1 = ((primaryHex >> 16) & 0xFF) / 255.0f;
        float g1 = ((primaryHex >> 8) & 0xFF) / 255.0f;
        float b1 = (primaryHex & 0xFF) / 255.0f;

        Vec3[] seg = SwordTrailManager.computeWorldBladeSegment(
                player, sampled.pose(), sampled.blendWeight(), partialTick, offHand, anim.bladeLength(), isThrust
        );
        Vec3 hilt = seg[0];
        Vec3 tip = seg[1];

        // Emit heavy gathering sparks along blade (throttled lightly by frame time)
        if (player.level().random.nextFloat() < (heavy ? 0.65f : 0.42f)) {
            SaoEffectManager.emitPreMotionSparks(hilt, tip, progress, primaryHex, secondaryHex, heavy);
        }

        // Running light pulse sweeping from guard (0.0) to tip (1.0)
        float waveStart = Mth.clamp(progress - 0.28f, 0f, 1f);
        float waveEnd = Mth.clamp(progress + 0.14f, 0f, 1f);
        Vec3 p0 = hilt.lerp(tip, waveStart);
        Vec3 pMid = hilt.lerp(tip, progress);
        Vec3 p1 = hilt.lerp(tip, waveEnd);

        Vec3 bladeDir = tip.subtract(hilt);
        if (bladeDir.lengthSqr() < 1e-5) {
            return;
        }
        Vec3 camRight = new Vec3(-camLeft.x(), -camLeft.y(), -camLeft.z());
        Vec3 perp = bladeDir.cross(camRight);
        if (perp.lengthSqr() < 1e-5) {
            perp = new Vec3(camUp.x(), camUp.y(), camUp.z());
        } else {
            perp = perp.normalize();
        }

        float halfWidth = heavy ? 0.16f : 0.11f;
        float flashAlpha = Mth.clamp(Mth.sin(progress * Mth.PI) * 1.15f, 0.25f, 1.0f);

        // Colored pulse sheath along blade
        buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        emitStripPair(buffer, matrix, p0, perp, halfWidth * 0.4f, r1, g1, b1, 0.0f);
        emitStripPair(buffer, matrix, pMid, perp, halfWidth, r1, g1, b1, flashAlpha * 0.92f);
        emitStripPair(buffer, matrix, p1, perp, halfWidth * 0.5f, 1.0f, 1.0f, 1.0f, flashAlpha * 0.65f);
        tesselator.end();

        // Iconic SAO 4-point cross-shaped star glint (glint) running along the blade!
        float glintScale = (heavy ? 0.62f : 0.44f) * (0.45f + 0.75f * Mth.sin(progress * Mth.PI));
        float glintThin = glintScale * 0.11f;
        Vec3 rightV = new Vec3(-camLeft.x(), -camLeft.y(), -camLeft.z());
        Vec3 upV = new Vec3(camUp.x(), camUp.y(), camUp.z());

        // Horizontal star ray
        drawGlintDiamond(buffer, tesselator, matrix, pMid, rightV.scale(glintScale * 1.35), upV.scale(glintThin), r1, g1, b1, flashAlpha);
        // Vertical star ray
        drawGlintDiamond(buffer, tesselator, matrix, pMid, upV.scale(glintScale), rightV.scale(glintThin), r1, g1, b1, flashAlpha);
        // Crisp white-hot core cross
        drawGlintDiamond(buffer, tesselator, matrix, pMid, rightV.scale(glintScale * 0.78), upV.scale(glintThin * 0.48), 1f, 1f, 1f, flashAlpha);
        drawGlintDiamond(buffer, tesselator, matrix, pMid, upV.scale(glintScale * 0.60), rightV.scale(glintThin * 0.48), 1f, 1f, 1f, flashAlpha);
    }

    private static void emitStripPair(
            BufferBuilder buffer, Matrix4f matrix, Vec3 center, Vec3 perp, float halfW,
            float r, float g, float b, float a
    ) {
        Vec3 lo = center.subtract(perp.scale(halfW));
        Vec3 hi = center.add(perp.scale(halfW));
        buffer.vertex(matrix, (float) lo.x, (float) lo.y, (float) lo.z).color(r, g, b, a).endVertex();
        buffer.vertex(matrix, (float) hi.x, (float) hi.y, (float) hi.z).color(r, g, b, a).endVertex();
    }

    private static void drawGlintDiamond(
            BufferBuilder buffer, Tesselator tesselator, Matrix4f matrix,
            Vec3 center, Vec3 majorAxis, Vec3 minorAxis,
            float r, float g, float b, float alpha
    ) {
        Vec3 a = center.add(majorAxis);
        Vec3 bPt = center.add(minorAxis);
        Vec3 c = center.subtract(majorAxis);
        Vec3 d = center.subtract(minorAxis);

        buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
        // 4 triangles meeting at bright center
        emitTri(buffer, matrix, center, a, bPt, r, g, b, alpha, 0.0f);
        emitTri(buffer, matrix, center, bPt, c, r, g, b, alpha, 0.0f);
        emitTri(buffer, matrix, center, c, d, r, g, b, alpha, 0.0f);
        emitTri(buffer, matrix, center, d, a, r, g, b, alpha, 0.0f);
        tesselator.end();
    }

    private static void emitTri(
            BufferBuilder buffer, Matrix4f matrix,
            Vec3 c, Vec3 p1, Vec3 p2,
            float r, float g, float b, float centerAlpha, float edgeAlpha
    ) {
        buffer.vertex(matrix, (float) c.x, (float) c.y, (float) c.z).color(r, g, b, centerAlpha).endVertex();
        buffer.vertex(matrix, (float) p1.x, (float) p1.y, (float) p1.z).color(r, g, b, edgeAlpha).endVertex();
        buffer.vertex(matrix, (float) p2.x, (float) p2.y, (float) p2.z).color(r, g, b, edgeAlpha).endVertex();
    }

    private static void renderChargeSparks(
            List<SaoEffectManager.ChargeSpark> sparks,
            long nowNanos,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer,
            Vector3f camLeft,
            Vector3f camUp
    ) {
        Vec3 rightV = new Vec3(-camLeft.x(), -camLeft.y(), -camLeft.z());
        Vec3 upV = new Vec3(camUp.x(), camUp.y(), camUp.z());

        buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
        for (SaoEffectManager.ChargeSpark s : sparks) {
            float t = Mth.clamp((float) ((double) (nowNanos - s.createdNanos) / (double) s.lifetimeNanos), 0f, 1f);
            float ease = t * t;
            double x = Mth.lerp(ease, s.startX, s.targetX);
            double y = Mth.lerp(ease, s.startY, s.targetY);
            double z = Mth.lerp(ease, s.startZ, s.targetZ);
            float alpha = Mth.sin(t * Mth.PI);
            float sz = s.size * (1.15f - t * 0.45f);

            Vec3 center = new Vec3(x, y, z);
            Vec3 top = center.add(upV.scale(sz * 1.4));
            Vec3 bot = center.subtract(upV.scale(sz * 1.4));
            Vec3 lft = center.subtract(rightV.scale(sz));
            Vec3 rgt = center.add(rightV.scale(sz));

            // Diamond charge spark
            buffer.vertex(matrix, (float) top.x, (float) top.y, (float) top.z).color(s.r, s.g, s.b, alpha).endVertex();
            buffer.vertex(matrix, (float) rgt.x, (float) rgt.y, (float) rgt.z).color(1f, 1f, 1f, alpha).endVertex();
            buffer.vertex(matrix, (float) lft.x, (float) lft.y, (float) lft.z).color(1f, 1f, 1f, alpha).endVertex();

            buffer.vertex(matrix, (float) bot.x, (float) bot.y, (float) bot.z).color(s.r, s.g, s.b, alpha).endVertex();
            buffer.vertex(matrix, (float) lft.x, (float) lft.y, (float) lft.z).color(1f, 1f, 1f, alpha).endVertex();
            buffer.vertex(matrix, (float) rgt.x, (float) rgt.y, (float) rgt.z).color(1f, 1f, 1f, alpha).endVertex();
        }
        tesselator.end();
    }

    /**
     * Renders flat 3D Aincrad geometric shards (triangles & rhombi) spinning outward from hit impacts.
     */
    private static void renderHitShards(
            List<SaoEffectManager.HitShard> shards,
            long nowNanos,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer
    ) {
        buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
        for (SaoEffectManager.HitShard s : shards) {
            float ageSec = (float) ((nowNanos - s.createdNanos) * 1.0e-9);
            float norm = Mth.clamp((float) ((double) (nowNanos - s.createdNanos) / (double) s.lifetimeNanos), 0f, 1f);
            // Smooth aerodynamic drag + light gravity
            float drag = 1.0f - norm * 0.42f;
            double x = s.originX + s.vx * ageSec * drag;
            double y = s.originY + s.vy * ageSec * drag - 1.6 * ageSec * ageSec;
            double z = s.originZ + s.vz * ageSec * drag;

            float alpha = (1.0f - norm) * (1.0f - norm * 0.35f);
            float scale = s.size * (1.0f - norm * 0.55f);

            float yaw = s.initYaw + ageSec * s.spinSpeed;
            float pitch = s.initPitch + ageSec * s.spinSpeed * 0.7f;
            float cy = Mth.cos(yaw), sy = Mth.sin(yaw);
            float cp = Mth.cos(pitch), sp = Mth.sin(pitch);

            // Local 3D orthonormal plane basis for the flat geometric shard
            Vec3 u = new Vec3(cy, 0.0, sy).scale(scale);
            Vec3 v = new Vec3(-sy * sp, cp, cy * sp).scale(scale * 1.45);
            Vec3 c = new Vec3(x, y, z);

            if (s.shape == SaoEffectManager.SHAPE_DIAMOND) {
                Vec3 pTop = c.add(v);
                Vec3 pBot = c.subtract(v);
                Vec3 pRight = c.add(u.scale(0.65));
                Vec3 pLeft = c.subtract(u.scale(0.65));

                // Luminous diamond (rhombus) with bright center tint
                buffer.vertex(matrix, (float) pTop.x, (float) pTop.y, (float) pTop.z).color(s.r, s.g, s.b, alpha).endVertex();
                buffer.vertex(matrix, (float) pRight.x, (float) pRight.y, (float) pRight.z).color(1f, 1f, 1f, alpha * 0.92f).endVertex();
                buffer.vertex(matrix, (float) pLeft.x, (float) pLeft.y, (float) pLeft.z).color(1f, 1f, 1f, alpha * 0.92f).endVertex();

                buffer.vertex(matrix, (float) pBot.x, (float) pBot.y, (float) pBot.z).color(s.r, s.g, s.b, alpha).endVertex();
                buffer.vertex(matrix, (float) pLeft.x, (float) pLeft.y, (float) pLeft.z).color(1f, 1f, 1f, alpha * 0.92f).endVertex();
                buffer.vertex(matrix, (float) pRight.x, (float) pRight.y, (float) pRight.z).color(1f, 1f, 1f, alpha * 0.92f).endVertex();
            } else {
                // Sharp Aincrad shard triangle
                Vec3 p0 = c.add(v);
                Vec3 p1 = c.subtract(v.scale(0.55)).add(u.scale(0.85));
                Vec3 p2 = c.subtract(v.scale(0.55)).subtract(u.scale(0.85));

                buffer.vertex(matrix, (float) p0.x, (float) p0.y, (float) p0.z).color(1f, 1f, 1f, alpha).endVertex();
                buffer.vertex(matrix, (float) p1.x, (float) p1.y, (float) p1.z).color(s.r, s.g, s.b, alpha * 0.9f).endVertex();
                buffer.vertex(matrix, (float) p2.x, (float) p2.y, (float) p2.z).color(s.r, s.g, s.b, alpha * 0.9f).endVertex();
            }
        }
        tesselator.end();
    }

    private static void renderShockwaves(
            List<SaoEffectManager.ShockwaveRing> rings,
            long nowNanos,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer
    ) {
        int segs = 28;
        for (SaoEffectManager.ShockwaveRing ring : rings) {
            float norm = Mth.clamp((float) ((double) (nowNanos - ring.createdNanos()) / (double) ring.lifetimeNanos()), 0f, 1f);
            float ease = 1.0f - (1.0f - norm) * (1.0f - norm);
            float outerR = Mth.lerp(ease, 0.35f, ring.maxRadius());
            float innerR = Math.max(0.05f, outerR - 0.32f * (1.0f - norm * 0.4f));
            float alpha = (1.0f - norm) * 0.85f;

            float r1 = ((ring.primaryHex() >> 16) & 0xFF) / 255.0f;
            float g1 = ((ring.primaryHex() >> 8) & 0xFF) / 255.0f;
            float b1 = (ring.primaryHex() & 0xFF) / 255.0f;
            float r2 = ((ring.rimHex() >> 16) & 0xFF) / 255.0f;
            float g2 = ((ring.rimHex() >> 8) & 0xFF) / 255.0f;
            float b2 = (ring.rimHex() & 0xFF) / 255.0f;

            buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i <= segs; i++) {
                float a = (i / (float) segs) * Mth.TWO_PI;
                float ca = Mth.cos(a), sa = Mth.sin(a);
                buffer.vertex(matrix, (float) (ring.x() + ca * innerR), (float) ring.y() + 0.04f, (float) (ring.z() + sa * innerR))
                        .color(r1, g1, b1, alpha * 0.15f).endVertex();
                buffer.vertex(matrix, (float) (ring.x() + ca * outerR), (float) ring.y() + 0.06f, (float) (ring.z() + sa * outerR))
                        .color(r2, g2, b2, alpha).endVertex();
            }
            tesselator.end();
        }
    }

    private static void renderHexBarriers(
            List<SaoEffectManager.HexBarrier> barriers,
            long nowNanos,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer
    ) {
        for (SaoEffectManager.HexBarrier b : barriers) {
            float norm = Mth.clamp((float) ((double) (nowNanos - b.createdNanos()) / (double) b.lifetimeNanos()), 0f, 1f);
            float alpha = (1.0f - norm) * 0.90f;
            float scale = b.radius() * (0.75f + 0.35f * Mth.sin(norm * Mth.HALF_PI));
            float yawRad = b.yawDeg() * Mth.DEG_TO_RAD;
            Vec3 right = new Vec3(-Mth.cos(yawRad), 0.0, -Mth.sin(yawRad));
            Vec3 up = new Vec3(0.0, 1.0, 0.0);
            Vec3 center = new Vec3(b.x(), b.y(), b.z());

            float r = ((b.colorHex() >> 16) & 0xFF) / 255.0f;
            float g = ((b.colorHex() >> 8) & 0xFF) / 255.0f;
            float bl = (b.colorHex() & 0xFF) / 255.0f;

            buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i < 6; i++) {
                float a0 = (i / 6.0f) * Mth.TWO_PI;
                float a1 = ((i + 1) / 6.0f) * Mth.TWO_PI;
                Vec3 p0 = center.add(right.scale(Mth.cos(a0) * scale)).add(up.scale(Mth.sin(a0) * scale));
                Vec3 p1 = center.add(right.scale(Mth.cos(a1) * scale)).add(up.scale(Mth.sin(a1) * scale));
                buffer.vertex(matrix, (float) center.x, (float) center.y, (float) center.z).color(1f, 1f, 1f, alpha * 0.55f).endVertex();
                buffer.vertex(matrix, (float) p0.x, (float) p0.y, (float) p0.z).color(r, g, bl, alpha).endVertex();
                buffer.vertex(matrix, (float) p1.x, (float) p1.y, (float) p1.z).color(r, g, bl, alpha).endVertex();
            }
            tesselator.end();
        }
    }

    private static void renderEclipseSpheres(
            List<SaoEffectManager.EclipseSphere> spheres,
            long nowNanos,
            Matrix4f matrix,
            Tesselator tesselator,
            BufferBuilder buffer,
            Vector3f camLeft,
            Vector3f camUp
    ) {
        Vec3 rightV = new Vec3(-camLeft.x(), -camLeft.y(), -camLeft.z());
        Vec3 upV = new Vec3(camUp.x(), camUp.y(), camUp.z());
        int segs = 24;
        for (SaoEffectManager.EclipseSphere s : spheres) {
            float norm = Mth.clamp((float) ((double) (nowNanos - s.createdNanos()) / (double) s.lifetimeNanos()), 0f, 1f);
            float ease = 1.0f - (1.0f - norm) * (1.0f - norm);
            float radius = Mth.lerp(ease, 0.45f, s.maxRadius());
            float coreR = radius * 0.62f;
            float alpha = (1.0f - norm) * 0.95f;
            Vec3 c = new Vec3(s.x(), s.y(), s.z());

            // Dark-indigo eclipse core + blinding cyan-white corona
            buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i < segs; i++) {
                float a0 = (i / (float) segs) * Mth.TWO_PI;
                float a1 = ((i + 1) / (float) segs) * Mth.TWO_PI;
                Vec3 c0 = c.add(rightV.scale(Mth.cos(a0) * coreR)).add(upV.scale(Mth.sin(a0) * coreR));
                Vec3 c1 = c.add(rightV.scale(Mth.cos(a1) * coreR)).add(upV.scale(Mth.sin(a1) * coreR));
                buffer.vertex(matrix, (float) c.x, (float) c.y, (float) c.z).color(0.06f, 0.09f, 0.25f, alpha * 0.85f).endVertex();
                buffer.vertex(matrix, (float) c0.x, (float) c0.y, (float) c0.z).color(0.0f, 0.63f, 1.0f, alpha).endVertex();
                buffer.vertex(matrix, (float) c1.x, (float) c1.y, (float) c1.z).color(0.0f, 0.63f, 1.0f, alpha).endVertex();
            }
            tesselator.end();

            buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i <= segs; i++) {
                float a = (i / (float) segs) * Mth.TWO_PI;
                Vec3 inner = c.add(rightV.scale(Mth.cos(a) * coreR)).add(upV.scale(Mth.sin(a) * coreR));
                Vec3 outer = c.add(rightV.scale(Mth.cos(a) * radius)).add(upV.scale(Mth.sin(a) * radius));
                buffer.vertex(matrix, (float) inner.x, (float) inner.y, (float) inner.z).color(0.88f, 1.0f, 1.0f, alpha).endVertex();
                buffer.vertex(matrix, (float) outer.x, (float) outer.y, (float) outer.z).color(0.25f, 1.0f, 0.95f, 0.0f).endVertex();
            }
            tesselator.end();
        }
    }
}
