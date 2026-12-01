package net.lainy.servermod_skills.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.Set;

/**
 * Applies SAO Sword Skill body transforms (lift, spin, lean) and first-person hand
 * choreography — including visible off-hand lower-hilt support for Two-Handed Sword (Section 2.1)
 * and crisp PRE_MOTION hilt pull-back — working smoothly alongside SmoothPlayerAnimations (spa_packs).
 */
@Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PlayerBodyRenderHandler {
    private static final Set<Integer> PUSHED_PLAYERS = new HashSet<>();

    private PlayerBodyRenderHandler() {
    }

    @SubscribeEvent
    public static void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();
        CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(player.getId(), event.getPartialTick());
        if (sampled != null && sampled.blendWeight() > 0.001f) {
            CharacterPose pose = sampled.pose();
            float w = Mth.clamp(sampled.blendWeight(), 0f, 1f);

            PoseStack poseStack = event.getPoseStack();
            poseStack.pushPose();
            PUSHED_PLAYERS.add(player.getId());

            float lift = pose.verticalLift() * w;
            if (lift != 0f) {
                poseStack.translate(0.0, lift, 0.0);
            }

            // Smoothly unwind spin angle toward nearest full turn as blendWeight fades out
            PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(player.getId());
            boolean mirrorSpin = player.getMainArm() == HumanoidArm.LEFT
                    && (anim == null || !anim.dualWielding());
            float rawSpin = mirrorSpin ? -pose.bodySpinDeg() : pose.bodySpinDeg();
            float nearestFullTurn = Math.round(rawSpin / 360.0f) * 360.0f;
            float spin = Mth.lerp(w, nearestFullTurn, rawSpin);
            if (Math.abs(spin % 360.0f) > 0.01f) {
                poseStack.mulPose(Axis.YP.rotationDegrees(spin));
            }

            float lean = pose.bodyLeanDeg() * w;
            if (lean != 0f) {
                poseStack.mulPose(Axis.XP.rotationDegrees(lean));
            }
        }
    }

    @SubscribeEvent
    public static void onRenderPlayerPost(RenderPlayerEvent.Post event) {
        if (PUSHED_PLAYERS.remove(event.getEntity().getId())) {
            event.getPoseStack().popPose();
        }
    }

    @SubscribeEvent
    public static void onRenderFirstPersonHand(RenderHandEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return;
        }
        PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(mc.player.getId());
        CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(mc.player.getId(), event.getPartialTick());
        boolean isMain = event.getHand() == InteractionHand.MAIN_HAND;
        PoseStack poseStack = event.getPoseStack();

        if (anim == null || sampled == null || sampled.blendWeight() <= 0.001f) {
            if (isMain && WeaponStanceManager.isKatanaSheathed(mc.player, event.getPartialTick())
                    && mc.options.getCameraType().isFirstPerson()) {
                renderFirstPersonSheathedKatana(mc, event, poseStack);
                event.setCanceled(true);
                return;
            }

            WeaponStanceManager.SampledStance stanceSample =
                    (isMain && mc.options.getCameraType().isFirstPerson())
                            ? WeaponStanceManager.sampleStance(mc.player, event.getPartialTick())
                            : WeaponStanceManager.peekStance(mc.player, event.getPartialTick());
            if (stanceSample == null || stanceSample.itemWeight() <= 0.001f) {
                return;
            }
            WeaponStanceRegistry.WeaponStance stance = stanceSample.stance();
            WeaponStanceRegistry.ItemTransform fp = isMain ? stance.fpMainHand() : stance.fpOffHand();
            if (fp == WeaponStanceRegistry.ItemTransform.IDENTITY) {
                return;
            }
            float w = stanceSample.itemWeight();
            float sw = stanceSample.sprintWeight() * w;
            float breath = stanceSample.breathOffset() * 0.28f;

            // Section 2.1: When holding a Two-Handed Sword in First-Person with an empty off-hand,
            // render the player's actual left arm gripping the lower part of the hilt!
            if (isMain && stance.category() == WeaponCategory.TWO_HANDED_SWORD
                    && mc.player.getOffhandItem().isEmpty()
                    && mc.options.getCameraType().isFirstPerson()
                    && w > 0.35f) {
                renderFirstPersonSupportHand(mc, event, w, sw, breath);
            }

            // Section 2.7: When in bare-handed Martial Arts stance in First-Person, show raised left guard fist too
            if (isMain && stance.category() == WeaponCategory.MARTIAL_ARTS
                    && mc.player.getMainHandItem().isEmpty()
                    && mc.player.getOffhandItem().isEmpty()
                    && mc.options.getCameraType().isFirstPerson()
                    && w > 0.35f) {
                renderFirstPersonMartialLeftFist(mc, event, w, breath);
            }

            // Section 2.9: Dual Blades canonical X-cross STANCE_ENTER in First-Person
            if (stance.category() == WeaponCategory.DUAL_BLADES && stanceSample.dualCrossMix() > 0.001f) {
                float cm = stanceSample.dualCrossMix() * w;
                float side = isMain ? 1.0f : -1.0f;
                float tx = Mth.lerp(cm, fp.translateX() * w, -0.26f * side * w);
                float ty = Mth.lerp(cm, fp.translateY() * w + breath, 0.04f * w);
                float tz = Mth.lerp(cm, fp.translateZ() * w, (isMain ? -0.14f : -0.18f) * w);
                poseStack.translate(tx, ty, tz);
                poseStack.mulPose(Axis.XP.rotationDegrees(Mth.lerp(cm, fp.rotXDeg() * w, -12.0f * w)));
                poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(cm, fp.rotYDeg() * w, 18.0f * side * w)));
                poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(cm, fp.rotZDeg() * w, 42.0f * side * w)));
                return;
            }

            float sprintTx;
            float sprintTy;
            float sprintRx;
            float sprintRy;
            if (stance.category() == WeaponCategory.DUAL_BLADES) {
                // Kirito sprint: sweep both blades back-down smoothly out of center view
                sprintTx = sw * (isMain ? 0.08f : -0.06f);
                sprintTy = sw * -0.10f;
                sprintRx = sw * 18.0f;
                sprintRy = sw * (isMain ? -12.0f : 14.0f);
            } else if (isMain) {
                sprintTx = sw * 0.10f;
                sprintTy = sw * -0.07f;
                sprintRx = sw * 14.0f;
                sprintRy = sw * -16.0f;
            } else {
                sprintTx = 0f;
                sprintTy = 0f;
                sprintRx = 0f;
                sprintRy = 0f;
            }

            float walkLift = isMain ? stance.dynamics().walkItemLiftY() * 0.65f * stanceSample.walkWeight() * w : 0f;

            poseStack.translate(
                    fp.translateX() * w + sprintTx,
                    fp.translateY() * w + breath + sprintTy + walkLift,
                    fp.translateZ() * w
            );
            if (fp.rotXDeg() != 0f || sprintRx != 0f) {
                poseStack.mulPose(Axis.XP.rotationDegrees(fp.rotXDeg() * w + sprintRx));
            }
            if (fp.rotYDeg() != 0f || sprintRy != 0f) {
                poseStack.mulPose(Axis.YP.rotationDegrees(fp.rotYDeg() * w + sprintRy));
            }
            if (fp.rotZDeg() != 0f) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(fp.rotZDeg() * w));
            }
            return;
        }

        // During Katana PRE_MOTION (0..78% before draw flash), keep sheathed preview in FP too
        if (isMain && WeaponStanceManager.isKatanaSheathed(mc.player, event.getPartialTick())
                && mc.options.getCameraType().isFirstPerson()) {
            renderFirstPersonSheathedKatana(mc, event, poseStack);
            event.setCanceled(true);
            return;
        }

        CharacterPose pose = sampled.pose();
        float w = Mth.clamp(sampled.blendWeight(), 0f, 1f);

        // SAO PRE_MOTION in First-Person: плавный старт из стойки + pullback к груди (для обеих рук при Dual Blades!)
        if (sampled.phase() == SaoAnimationPhase.PRE_MOTION) {
            WeaponCategory cat = anim.stanceCategory() != null ? anim.stanceCategory() : WeaponCategory.resolveActiveCategory(mc.player);
            WeaponStanceRegistry.WeaponStance st = cat != null ? WeaponStanceRegistry.get(cat) : null;
            WeaponStanceRegistry.ItemTransform fpStart = st != null
                    ? (isMain ? st.fpMainHand() : st.fpOffHand())
                    : WeaponStanceRegistry.ItemTransform.IDENTITY;
            if (isMain || fpStart != WeaponStanceRegistry.ItemTransform.IDENTITY) {
                float side = isMain ? 1.0f : -1.0f;
                float inv = (1.0f - sampled.preMotionProgress()) * w;
                float pull = sampled.preMotionProgress() * w;
                poseStack.translate(
                        fpStart.translateX() * inv - 0.08f * side * pull,
                        fpStart.translateY() * inv - 0.05f * pull,
                        fpStart.translateZ() * inv + 0.20f * pull
                );
                poseStack.mulPose(Axis.XP.rotationDegrees(fpStart.rotXDeg() * inv - 14.0f * pull));
                poseStack.mulPose(Axis.YP.rotationDegrees(fpStart.rotYDeg() * inv + 16.0f * side * pull));
                if (fpStart.rotZDeg() != 0f) {
                    poseStack.mulPose(Axis.ZP.rotationDegrees(fpStart.rotZDeg() * inv));
                }
                return;
            }
        }

        // Dedicated crisp linear needle-thrust presentation for Rapier thrusts, Quick Thrust, Viper Fang & Vorpal Strike skills in first-person
        if ((anim.animationId().startsWith("rapier_") && !"rapier_pierce_fang".equals(anim.animationId()))
                || "dagger_quick_thrust".equals(anim.animationId())
                || "thrust_linear".equals(anim.animationId())
                || "vorpal_strike".equals(anim.animationId())
                || "one_hand_vorpal_strike".equals(anim.animationId())
                || "one_hand_rage_spike".equals(anim.animationId())
                || "curved_viper_fang".equals(anim.animationId())) {
            if (!isMain) {
                return;
            }
            float thrustDrive = Mth.clamp((-pose.rightArmX() - 0.90f) / 0.72f, 0f, 1f) * w;
            float aimYawOffset = pose.rightArmY() * 0.25f * w;
            poseStack.translate(-aimYawOffset, -0.04f * w + thrustDrive * 0.04f, -0.44f * thrustDrive + 0.08f * (1f - thrustDrive) * w);
            poseStack.mulPose(Axis.XP.rotationDegrees(-46.0f * w));
            poseStack.mulPose(Axis.YP.rotationDegrees(10.0f * w - aimYawOffset * 28.0f));
            return;
        }

        // Dedicated crisp horizontal-rising iaijutsu quick-draw for Katana skills in first-person
        if ("katana_draw".equals(anim.animationId())
                || "katana_void".equals(anim.animationId())
                || "katana_flash_draw".equals(anim.animationId())
                || "katana_phantom_cut".equals(anim.animationId())
                || "katana_void_edge".equals(anim.animationId())) {
            if (!isMain) {
                return;
            }
            float sweep = Mth.clamp((0.66f - pose.rightArmY()) / 1.43f, 0f, 1f);
            float xSlide = Mth.lerp(sweep, -0.34f, 0.26f) * w;
            float ySlide = Mth.lerp(sweep, -0.18f, 0.08f) * w;
            float zSlide = (-0.28f * Mth.sin(sweep * Mth.PI)) * w;
            poseStack.translate(xSlide, ySlide, zSlide);
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(sweep, 48.0f, -52.0f) * w));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(sweep, 32.0f, -44.0f) * w));
            poseStack.mulPose(Axis.XP.rotationDegrees(-18.0f * w));
            return;
        }

        // Dedicated X-crossed swords presentation for Dual Blades Cross Block (Крестовидный блок) in first-person
        if ("dual_cross_block".equals(anim.animationId()) || ("defensive_guard".equals(anim.animationId()) && anim.dualWielding())) {
            float side = isMain ? 1.0f : -1.0f;
            float depth = isMain ? -0.14f : -0.19f;
            poseStack.translate(-0.28f * side * w, 0.06f * w, depth * w);
            poseStack.mulPose(Axis.ZP.rotationDegrees(44.0f * side * w));
            poseStack.mulPose(Axis.YP.rotationDegrees(18.0f * side * w));
            poseStack.mulPose(Axis.XP.rotationDegrees(-12.0f * w));
            return;
        }

        float armX = (isMain ? pose.rightArmX() : pose.leftArmX()) * w;
        float armY = (isMain ? pose.rightArmY() : pose.leftArmY()) * w;
        float armZ = (isMain ? pose.rightArmZ() : pose.leftArmZ()) * w;

        poseStack.translate(
                -armY * 0.14f,
                pose.verticalLift() * 0.22f * w,
                -Math.min(0.28f, Math.abs(armX) * 0.12f)
        );
        poseStack.mulPose(Axis.XP.rotation(Mth.clamp(armX * 0.44f, -0.82f, 0.72f)));
        poseStack.mulPose(Axis.YP.rotation(armY * 0.65f));
        poseStack.mulPose(Axis.ZP.rotation(armZ * 0.52f));
    }

    /**
     * Renders the player's support (off-hand) arm reaching across to grip the lower hilt
     * of a Two-Handed Sword in First-Person view (Section 2.1).
     */
    private static void renderFirstPersonSupportHand(
            Minecraft mc,
            RenderHandEvent event,
            float weight,
            float sprintWeight,
            float breath
    ) {
        AbstractClientPlayer player = mc.player;
        if (player == null) {
            return;
        }
        EntityRenderer<? super AbstractClientPlayer> renderer = mc.getEntityRenderDispatcher().getRenderer(player);
        if (!(renderer instanceof PlayerRenderer playerRenderer)) {
            return;
        }

        boolean rightMain = player.getMainArm() == HumanoidArm.RIGHT;
        float side = rightMain ? 1.0f : -1.0f;
        PoseStack ps = event.getPoseStack();

        ps.pushPose();
        ps.translate(
                (0.18f + sprintWeight * 0.08f) * side * weight,
                -0.56f - (1.0f - weight) * 0.25f + breath * 0.8f - sprintWeight * 0.05f,
                -0.52f
        );
        ps.mulPose(Axis.YP.rotationDegrees((-38.0f - sprintWeight * 12.0f) * side));
        ps.mulPose(Axis.XP.rotationDegrees(62.0f + sprintWeight * 10.0f));
        ps.mulPose(Axis.ZP.rotationDegrees(26.0f * side));
        if (rightMain) {
            playerRenderer.renderLeftHand(ps, event.getMultiBufferSource(), event.getPackedLight(), player);
        } else {
            playerRenderer.renderRightHand(ps, event.getMultiBufferSource(), event.getPackedLight(), player);
        }
        ps.popPose();
    }

    /**
     * Section 2.8: Renders the lower-left edge of the waist scabbard, gold Tsuba, wrapped Tsuka,
     * and the player's right hand gripping the hilt while the Katana is sheathed in First-Person.
     */
    private static void renderFirstPersonSheathedKatana(
            Minecraft mc,
            RenderHandEvent event,
            PoseStack ps
    ) {
        AbstractClientPlayer player = mc.player;
        if (player == null) {
            return;
        }
        KatanaScabbardRenderer.renderFirstPersonSheathedScabbard(ps, event.getMultiBufferSource(), event.getPackedLight());
        EntityRenderer<? super AbstractClientPlayer> renderer = mc.getEntityRenderDispatcher().getRenderer(player);
        if (!(renderer instanceof PlayerRenderer playerRenderer)) {
            return;
        }
        ps.pushPose();
        ps.translate(-0.34f, -0.46f, -0.78f);
        ps.mulPose(Axis.YP.rotationDegrees(48.0f));
        ps.mulPose(Axis.XP.rotationDegrees(66.0f));
        ps.mulPose(Axis.ZP.rotationDegrees(-24.0f));
        if (player.getMainArm() == HumanoidArm.RIGHT) {
            playerRenderer.renderRightHand(ps, event.getMultiBufferSource(), event.getPackedLight(), player);
        } else {
            playerRenderer.renderLeftHand(ps, event.getMultiBufferSource(), event.getPackedLight(), player);
        }
        ps.popPose();
    }

    /**
     * Section 2.7: Renders the raised left guard fist closer and higher in First-Person
     * during bare-handed Martial Arts combat stance.
     */
    private static void renderFirstPersonMartialLeftFist(
            Minecraft mc,
            RenderHandEvent event,
            float weight,
            float breath
    ) {
        AbstractClientPlayer player = mc.player;
        if (player == null) {
            return;
        }
        EntityRenderer<? super AbstractClientPlayer> renderer = mc.getEntityRenderDispatcher().getRenderer(player);
        if (!(renderer instanceof PlayerRenderer playerRenderer)) {
            return;
        }
        PoseStack ps = event.getPoseStack();
        ps.pushPose();
        ps.translate(-0.42f * weight, -0.34f + breath * 0.9f, -0.62f);
        ps.mulPose(Axis.YP.rotationDegrees(26.0f));
        ps.mulPose(Axis.XP.rotationDegrees(58.0f));
        ps.mulPose(Axis.ZP.rotationDegrees(-18.0f));
        playerRenderer.renderLeftHand(ps, event.getMultiBufferSource(), event.getPackedLight(), player);
        ps.popPose();
    }
}
