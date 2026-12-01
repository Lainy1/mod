package net.lainy.servermod_skills.client.trail;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.client.effect.SaoEffectManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/**
 * Renders smooth, additive-glowing 3D Slash Trails ribbons directly behind every active
 * Sword Skill blade using Catmull-Rom spline subdivision (outer colored SAO energy arc +
 * inner white-hot cutting edge).
 */
@Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class SwordTrailRenderer {
    private static final int SPLINE_SUBDIVISIONS = 4;

    private SwordTrailRenderer() {
    }

    @SubscribeEvent
    public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        SwordTrailManager.clearAll();
        PlayerAnimationManager.clearAll();
        WeaponStanceManager.clearAll();
        SaoEffectManager.clearAll();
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
        // Record exact blade position at full render framerate for all players (1st & 3rd person + multiplayer)
        for (AbstractClientPlayer player : level.players()) {
            SwordTrailManager.samplePlayerTrails(player, partialTick);
        }

        long nowNanos = System.nanoTime();
        List<SwordTrailManager.TrailStroke> strokes = SwordTrailManager.collectActiveStrokesAndPrune(nowNanos);
        if (strokes.isEmpty()) {
            return;
        }

        PoseStack poseStack = event.getPoseStack();
        Vec3 camPos = event.getCamera().getPosition();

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

        for (SwordTrailManager.TrailStroke stroke : strokes) {
            List<SubdividedSample> curve = subdivideStroke(stroke.nodes, nowNanos);
            if (curve.size() < 2) {
                continue;
            }

            // Layer 0: Outer SAO neon halo (soft translucent extension beyond blade tip)
            buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i < curve.size(); i++) {
                SubdividedSample s = curve.get(i);
                float tPos = (float) i / (float) (curve.size() - 1);
                float taper = Mth.sin(tPos * Mth.HALF_PI) * s.lifeAlpha;
                float haloAlpha = Mth.clamp(taper * (s.finalStrike ? 0.38f : 0.28f), 0f, 1f);
                Vec3 bladeDir = s.tip.subtract(s.base);
                Vec3 haloOuter = s.tip.add(bladeDir.scale(0.14));
                Vec3 haloInner = s.base.lerp(s.tip, 0.35f + (1.0f - taper) * 0.45f);

                buffer.vertex(matrix, (float) haloInner.x, (float) haloInner.y, (float) haloInner.z)
                        .color(s.r, s.g, s.b, 0.0f)
                        .endVertex();
                buffer.vertex(matrix, (float) haloOuter.x, (float) haloOuter.y, (float) haloOuter.z)
                        .color(s.r, s.g, s.b, haloAlpha)
                        .endVertex();
            }
            tesselator.end();

            // Layer 1: Full-width SAO colored energy ribbon (hilt -> tip)
            buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i < curve.size(); i++) {
                SubdividedSample s = curve.get(i);
                float tPos = (float) i / (float) (curve.size() - 1);
                // Smooth tapered silhouette: crisp tip at head, graceful fade-out at tail
                float taper = Mth.sin(tPos * Mth.HALF_PI) * s.lifeAlpha;
                float edgeAlpha = Mth.clamp(taper * (s.finalStrike ? 0.92f : 0.78f), 0f, 1f);
                float hiltAlpha = edgeAlpha * 0.08f;

                // Slight tail narrowing toward the tip for sleek Slash Trails crescent shape
                Vec3 narrowedBase = s.base.lerp(s.tip, (1.0f - taper) * 0.55f);

                buffer.vertex(matrix, (float) narrowedBase.x, (float) narrowedBase.y, (float) narrowedBase.z)
                        .color(s.r, s.g, s.b, hiltAlpha)
                        .endVertex();
                buffer.vertex(matrix, (float) s.tip.x, (float) s.tip.y, (float) s.tip.z)
                        .color(s.r, s.g, s.b, edgeAlpha)
                        .endVertex();
            }
            tesselator.end();

            // Layer 2: Razor-sharp white-hot anime blade core along the outer 35% of the arc
            buffer.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i < curve.size(); i++) {
                SubdividedSample s = curve.get(i);
                float tPos = (float) i / (float) (curve.size() - 1);
                float taper = Mth.sin(tPos * Mth.HALF_PI) * s.lifeAlpha;
                float coreAlpha = Mth.clamp(taper * (s.finalStrike ? 1.0f : 0.88f), 0f, 1f);

                Vec3 innerCore = s.base.lerp(s.tip, 0.68f + (1.0f - taper) * 0.24f);
                buffer.vertex(matrix, (float) innerCore.x, (float) innerCore.y, (float) innerCore.z)
                        .color(1.0f, 1.0f, 1.0f, coreAlpha * 0.15f)
                        .endVertex();
                buffer.vertex(matrix, (float) s.tip.x, (float) s.tip.y, (float) s.tip.z)
                        .color(1.0f, 1.0f, 1.0f, coreAlpha)
                        .endVertex();
            }
            tesselator.end();
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        poseStack.popPose();
    }

    private record SubdividedSample(
            Vec3 base, Vec3 tip, float lifeAlpha,
            float r, float g, float b, boolean finalStrike
    ) {}

    private static List<SubdividedSample> subdivideStroke(List<SwordTrailManager.TrailNode> nodes, long nowNanos) {
        int count = nodes.size();
        List<SubdividedSample> out = new ArrayList<>((count - 1) * SPLINE_SUBDIVISIONS + 1);
        double lifetime = (double) SwordTrailManager.TRAIL_LIFETIME_NANOS;

        for (int i = 0; i < count - 1; i++) {
            SwordTrailManager.TrailNode n0 = nodes.get(Math.max(0, i - 1));
            SwordTrailManager.TrailNode n1 = nodes.get(i);
            SwordTrailManager.TrailNode n2 = nodes.get(i + 1);
            SwordTrailManager.TrailNode n3 = nodes.get(Math.min(count - 1, i + 2));

            float a1 = Mth.clamp(1.0f - (float) ((nowNanos - n1.createdNanos()) / lifetime), 0f, 1f);
            float a2 = Mth.clamp(1.0f - (float) ((nowNanos - n2.createdNanos()) / lifetime), 0f, 1f);

            int steps = (i == count - 2) ? SPLINE_SUBDIVISIONS : SPLINE_SUBDIVISIONS - 1;
            for (int step = 0; step <= steps; step++) {
                float t = (float) step / (float) SPLINE_SUBDIVISIONS;
                Vec3 base = catmullRom(n0.base(), n1.base(), n2.base(), n3.base(), t);
                Vec3 tip = catmullRom(n0.tip(), n1.tip(), n2.tip(), n3.tip(), t);
                float alpha = Mth.lerp(t, a1, a2);
                out.add(new SubdividedSample(
                        base, tip, alpha * alpha,
                        Mth.lerp(t, n1.r(), n2.r()),
                        Mth.lerp(t, n1.g(), n2.g()),
                        Mth.lerp(t, n1.b(), n2.b()),
                        n1.finalStrike() || n2.finalStrike()
                ));
            }
        }
        return out;
    }

    private static Vec3 catmullRom(Vec3 p0, Vec3 p1, Vec3 p2, Vec3 p3, float t) {
        float t2 = t * t;
        float t3 = t2 * t;
        double x = 0.5 * ((2.0 * p1.x)
                + (-p0.x + p2.x) * t
                + (2.0 * p0.x - 5.0 * p1.x + 4.0 * p2.x - p3.x) * t2
                + (-p0.x + 3.0 * p1.x - 3.0 * p2.x + p3.x) * t3);
        double y = 0.5 * ((2.0 * p1.y)
                + (-p0.y + p2.y) * t
                + (2.0 * p0.y - 5.0 * p1.y + 4.0 * p2.y - p3.y) * t2
                + (-p0.y + 3.0 * p1.y - 3.0 * p2.y + p3.y) * t3);
        double z = 0.5 * ((2.0 * p1.z)
                + (-p0.z + p2.z) * t
                + (2.0 * p0.z - 5.0 * p1.z + 4.0 * p2.z - p3.z) * t2
                + (-p0.z + 3.0 * p1.z - 3.0 * p2.z + p3.z) * t3);
        return new Vec3(x, y, z);
    }
}
