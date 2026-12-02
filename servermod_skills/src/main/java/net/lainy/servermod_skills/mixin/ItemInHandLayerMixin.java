package net.lainy.servermod_skills.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.lainy.servermod_skills.client.anim.CharacterPose;
import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.lainy.servermod_skills.client.anim.SaoAnimationPhase;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.client.anim.WeaponStanceRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Применяет ориентацию оружия для всех 9 боевых стоек (включая обе руки для Dual Blades
 * и спринт Кирито) и обеспечивает бесшовный переход ItemTransform на t = 0.0s и POST_MOTION.
 */
@Mixin(value = ItemInHandLayer.class, priority = 1200)
public abstract class ItemInHandLayerMixin {

    @Inject(
            method = "renderArmWithItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
                    shift = At.Shift.BEFORE
            ),
            cancellable = true
    )
    private void servermod_skills$applyStanceItemTransform(
            LivingEntity entity,
            ItemStack stack,
            ItemDisplayContext displayContext,
            HumanoidArm arm,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            CallbackInfo ci
    ) {
        if (stack.isEmpty() || !(entity instanceof AbstractClientPlayer player)) {
            return;
        }

        float partialTick = Minecraft.getInstance().getFrameTime();
        boolean isMain = WeaponStanceManager.isMainArm(player, arm);

        // Вложенная катана скрыта из руки и рендерится в ножнах на поясе (KatanaWaistLayer)
        if (isMain && WeaponStanceManager.isKatanaSheathed(player, partialTick)) {
            poseStack.popPose();
            ci.cancel();
            return;
        }

        // 1) Активный навык: плавно переходим от зафиксированного ItemTransform стойки на t=0.0s
        PlayerAnimationManager.ActivePlayerAnim activeAnim = PlayerAnimationManager.getActiveAnim(player.getId());
        CharacterPose.SampledPose activeSkill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
        if (activeSkill != null && activeSkill.blendWeight() > 0.001f) {
            WeaponCategory cat = activeAnim != null && activeAnim.stanceCategory() != null
                    ? activeAnim.stanceCategory()
                    : WeaponCategory.resolveActiveCategory(player);
            WeaponStanceRegistry.WeaponStance st = cat != null ? WeaponStanceRegistry.get(cat) : null;
            WeaponStanceManager.StanceSnapshot snap = activeAnim != null ? activeAnim.startSnapshot() : null;

            float mirror = (arm == HumanoidArm.LEFT && isMain) ? -1.0f : 1.0f;

            // Для колющих фехтовальных приёмов Рапиры, Vorpal Strike, Rapid Bite и Crimson Splash удерживаем укол остриём вперёд
            if (isMain && activeAnim != null
                    && ((activeAnim.animationId().startsWith("rapier_") && !"rapier_folium".equals(activeAnim.animationId()))
                            || "dagger_rapid_bite".equals(activeAnim.animationId())
                            || "one_hand_vorpal_strike".equals(activeAnim.animationId())
                            || "vorpal_strike".equals(activeAnim.animationId())
                            || "one_hand_rage_spike".equals(activeAnim.animationId())
                            || "thrust_linear".equals(activeAnim.animationId())
                            || "dual_crimson_splash".equals(activeAnim.animationId()))
                    && st != null) {
                WeaponStanceRegistry.ItemTransform thrustItem = switch (activeAnim.animationId()) {
                    case "dagger_rapid_bite" -> new WeaponStanceRegistry.ItemTransform(0.0f, 0.01f, -0.04f, -82f, 0f, 0f);
                    case "one_hand_vorpal_strike", "vorpal_strike", "one_hand_rage_spike", "thrust_linear", "dual_crimson_splash" ->
                            new WeaponStanceRegistry.ItemTransform(0.0f, 0.02f, -0.05f, -82f, 0f, 0f);
                    default -> new WeaponStanceRegistry.ItemTransform(0.0f, -0.025f, -0.01f, -84f, 0f, 0f);
                };
                if (activeSkill.phase() == SaoAnimationPhase.PRE_MOTION) {
                    WeaponStanceRegistry.ItemTransform startItem = snap != null ? snap.mainItem() : st.mainHandItem();
                    WeaponStanceRegistry.ItemTransform blended = WeaponStanceRegistry.ItemTransform.lerp(
                            startItem, thrustItem, activeSkill.preMotionProgress()
                    );
                    applyTransform(poseStack, blended, 1.0f, mirror);
                } else if (activeSkill.phase() == SaoAnimationPhase.POST_MOTION && activeSkill.postReturnProgress() > 0.001f) {
                    WeaponStanceRegistry.ItemTransform blended = WeaponStanceRegistry.ItemTransform.lerp(
                            thrustItem, st.mainHandItem(), activeSkill.postReturnProgress()
                    );
                    applyTransform(poseStack, blended, 1.0f, mirror);
                } else {
                    applyTransform(poseStack, thrustItem, 1.0f, mirror);
                }
                if (activeSkill.phase() == SaoAnimationPhase.PRE_MOTION && st.dynamics().preMotionPullbackPx() > 0f) {
                    float pullBlocks = (st.dynamics().preMotionPullbackPx() / 16.0f) * activeSkill.preMotionProgress();
                    poseStack.translate(0.0, 0.0, pullBlocks);
                }
                return;
            }

            if (activeSkill.phase() == SaoAnimationPhase.PRE_MOTION) {
                WeaponStanceRegistry.ItemTransform startItem = snap != null
                        ? (isMain ? snap.mainItem() : snap.offItem())
                        : (st != null ? (isMain ? st.mainHandItem() : st.offHandItem()) : WeaponStanceRegistry.ItemTransform.IDENTITY);
                WeaponStanceRegistry.ItemTransform blended = WeaponStanceRegistry.ItemTransform.lerp(
                        startItem, WeaponStanceRegistry.ItemTransform.IDENTITY, activeSkill.preMotionProgress()
                );
                applyTransform(poseStack, blended, 1.0f, mirror);
                if (isMain && st != null && st.dynamics().preMotionPullbackPx() > 0f) {
                    float pullBlocks = (st.dynamics().preMotionPullbackPx() / 16.0f) * activeSkill.preMotionProgress();
                    poseStack.translate(0.0, 0.0, pullBlocks);
                }
            } else if (activeSkill.phase() == SaoAnimationPhase.POST_MOTION && activeSkill.postReturnProgress() > 0.001f && st != null) {
                WeaponStanceRegistry.ItemTransform targetItem = isMain ? st.mainHandItem() : st.offHandItem();
                WeaponStanceRegistry.ItemTransform blended = WeaponStanceRegistry.ItemTransform.lerp(
                        WeaponStanceRegistry.ItemTransform.IDENTITY, targetItem, activeSkill.postReturnProgress()
                );
                applyTransform(poseStack, blended, 1.0f, mirror);
            }
            return;
        }

        // 2) Боевая стойка (уже включает X-скрест, спринт Кирито, дыхание и т.д.)
        WeaponStanceManager.SampledStance sampled = WeaponStanceManager.peekStance(player, partialTick);
        if (sampled == null || sampled.itemWeight() <= 0.001f) {
            return;
        }

        float armWeight = isMain ? sampled.upperWeight() : sampled.leftArmWeight();
        if (armWeight <= 0.05f) {
            return;
        }

        WeaponStanceRegistry.ItemTransform xform = isMain ? sampled.resolvedMainItem() : sampled.resolvedOffItem();
        if (xform == WeaponStanceRegistry.ItemTransform.IDENTITY) {
            return;
        }

        float w = Math.min(sampled.itemWeight(), armWeight);
        float mirror = (arm == HumanoidArm.LEFT && isMain) ? -1.0f : 1.0f;
        applyTransform(poseStack, xform, w, mirror);
    }

    private static void applyTransform(
            PoseStack poseStack,
            WeaponStanceRegistry.ItemTransform xform,
            float weight,
            float mirror
    ) {
        float tx = xform.translateX() * weight;
        float ty = xform.translateY() * weight;
        float tz = xform.translateZ() * weight;
        if (tx != 0f || ty != 0f || tz != 0f) {
            poseStack.translate(tx * mirror, ty, tz);
        }

        float rx = xform.rotXDeg() * weight;
        float ry = xform.rotYDeg() * weight;
        float rz = xform.rotZDeg() * weight;
        if (rx != 0f) {
            poseStack.mulPose(Axis.XP.rotationDegrees(rx));
        }
        if (ry != 0f) {
            poseStack.mulPose(Axis.YP.rotationDegrees(ry * mirror));
        }
        if (rz != 0f) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(rz * mirror));
        }
    }
}
