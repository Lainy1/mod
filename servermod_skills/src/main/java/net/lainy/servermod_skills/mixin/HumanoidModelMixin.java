package net.lainy.servermod_skills.mixin;

import net.lainy.servermod_skills.client.anim.CharacterPose;
import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.lainy.servermod_skills.client.anim.PlayerSkillAnimRegistry;
import net.lainy.servermod_skills.client.anim.SaoAnimationPhase;
import net.lainy.servermod_skills.client.anim.SpaExternalBridge;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.client.anim.WeaponStanceRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Применяет позы всех 9 боевых стоек и навыков SAO на HumanoidModel игрока.
 *
 * Приоритет 1200 гарантирует выполнение ПОСЛЕ BipedModelMixin из SmoothPlayerAnimations (priority 500):
 * - Подавляет ванильный idle/walk/swing на активных частях тела во время стойки и навыка.
 * - Использует единый resolvedPose / snapshot, чтобы кадр t = 0.0s любого навыка совпадал со стойкой без рывков.
 * - При активном CEM ON (или без SPA) применяет ротационную компенсацию локтей/коленей/спины.
 */
@Mixin(value = HumanoidModel.class, priority = 1200)
public abstract class HumanoidModelMixin<T extends LivingEntity> {
    private static final float DEG_TO_RAD = (float) (Math.PI / 180.0);

    @Shadow @Final public ModelPart head;
    @Shadow @Final public ModelPart hat;
    @Shadow @Final public ModelPart body;
    @Shadow @Final public ModelPart rightArm;
    @Shadow @Final public ModelPart leftArm;
    @Shadow @Final public ModelPart rightLeg;
    @Shadow @Final public ModelPart leftLeg;

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("HEAD"))
    private void servermod_skills$suppressVanillaAndReset(
            T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
            float netHeadYaw, float headPitch, CallbackInfo ci
    ) {
        if (!(entity instanceof AbstractClientPlayer player)) {
            return;
        }
        // Подавляем ванильный взмах (attackTime) во время активного навыка или боевой стойки
        if (WeaponStanceManager.shouldSuppressVanilla(player)) {
            ((EntityModel<?>) (Object) this).attackTime = 0.0F;
        }
        this.head.zRot = 0.0F;
        this.body.xRot = 0.0F;
        this.body.yRot = 0.0F;
        this.body.zRot = 0.0F;
        this.rightArm.xRot = 0.0F;
        this.rightArm.yRot = 0.0F;
        this.rightArm.zRot = 0.0F;
        this.leftArm.xRot = 0.0F;
        this.leftArm.yRot = 0.0F;
        this.leftArm.zRot = 0.0F;
        this.rightLeg.xRot = 0.0F;
        this.rightLeg.yRot = 0.0F;
        this.rightLeg.zRot = 0.0F;
        this.leftLeg.xRot = 0.0F;
        this.leftLeg.yRot = 0.0F;
        this.leftLeg.zRot = 0.0F;
    }

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void servermod_skills$applySaoBodyAnimation(
            T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
            float netHeadYaw, float headPitch, CallbackInfo ci
    ) {
        if (!(entity instanceof AbstractClientPlayer player)) {
            return;
        }
        float partialTick = Minecraft.getInstance().getFrameTime();
        boolean straightLimbCompat = !SpaExternalBridge.isBendableRigActive();

        // 1) Активный навык (PRE_MOTION / SKILL_EXECUTION / POST_MOTION)
        PlayerAnimationManager.ActivePlayerAnim activeAnim = PlayerAnimationManager.getActiveAnim(player.getId());
        CharacterPose.SampledPose sampledSkill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
        if (sampledSkill != null && sampledSkill.blendWeight() > 0.001f) {
            CharacterPose pose = sampledSkill.pose();
            float w = Mth.clamp(sampledSkill.blendWeight(), 0f, 1f);

            // Плавный переход сгибов (bends) от зафиксированной стойки на t=0.0s и возврат в POST_MOTION
            WeaponStanceManager.StanceSnapshot snap = activeAnim != null ? activeAnim.startSnapshot() : null;
            WeaponCategory cat = activeAnim != null && activeAnim.stanceCategory() != null
                    ? activeAnim.stanceCategory()
                    : WeaponCategory.resolveActiveCategory(player);
            WeaponStanceRegistry.WeaponStance baseStance = cat != null ? WeaponStanceRegistry.get(cat) : null;
            WeaponStanceRegistry.LimbBends startBends = snap != null
                    ? snap.bends()
                    : (baseStance != null ? baseStance.bends() : WeaponStanceRegistry.LimbBends.ZERO);
            WeaponStanceRegistry.LimbBends returnBends = (cat == WeaponCategory.KATANA)
                    ? WeaponStanceRegistry.KATANA_DRAWN_READY_BENDS
                    : (baseStance != null ? baseStance.bends() : WeaponStanceRegistry.LimbBends.ZERO);

            WeaponStanceRegistry.LimbBends execBends = PlayerSkillAnimRegistry.resolveExecutionBends(
                    activeAnim != null ? activeAnim.animationId() : null, cat
            );
            float stanceBlendFactor = 0f;
            WeaponStanceRegistry.LimbBends activeBends = execBends;
            if (sampledSkill.phase() == SaoAnimationPhase.PRE_MOTION) {
                stanceBlendFactor = 1.0f - Mth.clamp(sampledSkill.preMotionProgress(), 0f, 1f);
                activeBends = WeaponStanceRegistry.LimbBends.lerp(startBends, execBends, sampledSkill.preMotionProgress());
            } else if (sampledSkill.phase() == SaoAnimationPhase.POST_MOTION && sampledSkill.postReturnProgress() > 0.001f) {
                stanceBlendFactor = sampledSkill.postReturnProgress();
                activeBends = WeaponStanceRegistry.LimbBends.lerp(execBends, returnBends, sampledSkill.postReturnProgress());
            }

            boolean mirror = player.getMainArm() == HumanoidArm.LEFT && cat != WeaponCategory.DUAL_BLADES;
            float sideSign = mirror ? -1.0f : 1.0f;

            float spineCompRad = straightLimbCompat
                    ? ((activeBends.spineBendDeg() + sampledSkill.spineBendBonusDeg()) * 0.45f * DEG_TO_RAD)
                    : 0f;
            float rElbowComp = straightLimbCompat ? (activeBends.rightElbowDeg() * 0.35f * DEG_TO_RAD) : 0f;
            float lElbowComp = straightLimbCompat ? (activeBends.leftElbowDeg() * 0.35f * DEG_TO_RAD) : 0f;
            float rKneeComp = straightLimbCompat ? (-activeBends.rightKneeDeg() * 0.20f * DEG_TO_RAD) : 0f;
            float lKneeComp = straightLimbCompat ? (-activeBends.leftKneeDeg() * 0.20f * DEG_TO_RAD) : 0f;

            // Голова на PRE_MOTION (t=0.0s) совпадает со стойкой, без скачка на headY
            float headMotionWeight = sampledSkill.phase() == SaoAnimationPhase.PRE_MOTION
                    ? sampledSkill.preMotionProgress()
                    : (sampledSkill.phase() == SaoAnimationPhase.POST_MOTION ? (1.0f - sampledSkill.postReturnProgress()) : 1.0f);
            this.head.xRot = Mth.lerp(w, this.head.xRot, this.head.xRot + pose.headX() * Mth.lerp(headMotionWeight, 0.35f, 1.0f));
            this.head.yRot = Mth.lerp(w * headMotionWeight, this.head.yRot, this.head.yRot + pose.headY() * sideSign);
            this.hat.copyFrom(this.head);

            this.body.xRot = Mth.lerp(w, this.body.xRot, pose.bodyX() + spineCompRad);
            this.body.yRot = Mth.lerp(w, this.body.yRot, pose.bodyY() * sideSign);
            this.body.zRot = Mth.lerp(w, this.body.zRot, pose.bodyZ() * sideSign);

            if (!mirror) {
                this.rightArm.xRot = Mth.lerp(w, this.rightArm.xRot, pose.rightArmX() + rElbowComp);
                this.rightArm.yRot = Mth.lerp(w, this.rightArm.yRot, pose.rightArmY());
                this.rightArm.zRot = Mth.lerp(w, this.rightArm.zRot, pose.rightArmZ());

                this.leftArm.xRot = Mth.lerp(w, this.leftArm.xRot, pose.leftArmX() + lElbowComp);
                this.leftArm.yRot = Mth.lerp(w, this.leftArm.yRot, pose.leftArmY());
                this.leftArm.zRot = Mth.lerp(w, this.leftArm.zRot, pose.leftArmZ());

                this.rightLeg.xRot = Mth.lerp(w, this.rightLeg.xRot, pose.rightLegX() + rKneeComp);
                this.rightLeg.yRot = Mth.lerp(w, this.rightLeg.yRot, pose.rightLegY());
                this.rightLeg.zRot = Mth.lerp(w, this.rightLeg.zRot, pose.rightLegZ());
                this.leftLeg.xRot = Mth.lerp(w, this.leftLeg.xRot, pose.leftLegX() + lKneeComp);
                this.leftLeg.yRot = Mth.lerp(w, this.leftLeg.yRot, pose.leftLegY());
                this.leftLeg.zRot = Mth.lerp(w, this.leftLeg.zRot, pose.leftLegZ());
            } else {
                this.leftArm.xRot = Mth.lerp(w, this.leftArm.xRot, pose.rightArmX() + rElbowComp);
                this.leftArm.yRot = Mth.lerp(w, this.leftArm.yRot, -pose.rightArmY());
                this.leftArm.zRot = Mth.lerp(w, this.leftArm.zRot, -pose.rightArmZ());

                this.rightArm.xRot = Mth.lerp(w, this.rightArm.xRot, pose.leftArmX() + lElbowComp);
                this.rightArm.yRot = Mth.lerp(w, this.rightArm.yRot, -pose.leftArmY());
                this.rightArm.zRot = Mth.lerp(w, this.rightArm.zRot, -pose.leftArmZ());

                this.leftLeg.xRot = Mth.lerp(w, this.leftLeg.xRot, pose.rightLegX() + rKneeComp);
                this.leftLeg.yRot = Mth.lerp(w, this.leftLeg.yRot, -pose.rightLegY());
                this.leftLeg.zRot = Mth.lerp(w, this.leftLeg.zRot, -pose.rightLegZ());
                this.rightLeg.xRot = Mth.lerp(w, this.rightLeg.xRot, pose.leftLegX() + lKneeComp);
                this.rightLeg.yRot = Mth.lerp(w, this.rightLeg.yRot, -pose.leftLegY());
                this.rightLeg.zRot = Mth.lerp(w, this.rightLeg.zRot, -pose.leftLegZ());
            }

            // Плавный переход пивотов (pelvis drop) из стойки в начале и обратно в конце навыка
            WeaponStanceRegistry.PivotOffsets piv = snap != null
                    ? snap.pivots()
                    : (baseStance != null ? baseStance.pivots() : null);
            if (piv != null && stanceBlendFactor > 0.001f) {
                float stanceCarry = stanceBlendFactor * w;
                this.head.y += piv.headY() * stanceCarry;
                this.hat.y = this.head.y;
                this.body.y += piv.bodyY() * stanceCarry;
                this.rightArm.y += piv.armY() * stanceCarry;
                this.leftArm.y += piv.armY() * stanceCarry;
                this.rightLeg.y += piv.rightLegY() * stanceCarry;
                this.rightLeg.z += piv.rightLegZ() * stanceCarry;
                this.leftLeg.y += piv.leftLegY() * stanceCarry;
                this.leftLeg.z += piv.leftLegZ() * stanceCarry;
            }

            syncOuterPlayerLayers();
            return;
        }

        // 2) Боевая стойка (STANCE_ENTER / IDLE_STANCE / MOVE_BLENDED / KATANA_SHEATHE)
        WeaponStanceManager.SampledStance sampledStance = WeaponStanceManager.sampleStance(player, partialTick);
        if (sampledStance == null || (sampledStance.upperWeight() <= 0.001f && sampledStance.lowerWeight() <= 0.001f)) {
            return;
        }

        WeaponStanceRegistry.WeaponStance stance = sampledStance.stance();
        WeaponStanceRegistry.StanceDynamics dyn = stance.dynamics();
        WeaponStanceRegistry.LimbBends bends = sampledStance.resolvedBends();
        CharacterPose pose = sampledStance.resolvedPose();
        WeaponStanceRegistry.PivotOffsets pivots = stance.pivots();

        float uw = Mth.clamp(sampledStance.upperWeight(), 0f, 1f);
        float law = Mth.clamp(sampledStance.leftArmWeight(), 0f, 1f);
        float lw = Mth.clamp(sampledStance.lowerWeight(), 0f, 1f);
        float walkW = sampledStance.walkWeight();
        float breath = sampledStance.breathOffset();

        boolean mirror = player.getMainArm() == HumanoidArm.LEFT
                && stance.category() != WeaponCategory.DUAL_BLADES;
        float sideSign = mirror ? -1.0f : 1.0f;

        // Контролируемое покачивание при ходьбе/беге (взамен ванильной болтанки)
        float stepSwayRad = Mth.sin(limbSwing * 0.6662f) * limbSwingAmount * (dyn.walkSwayDeg() * DEG_TO_RAD) * walkW;

        // Компенсация прямых костей при CEM ON или отсутствии SPA
        float spineComp = straightLimbCompat ? (bends.spineBendDeg() * 0.45f * DEG_TO_RAD) : 0f;
        float rElbowComp = straightLimbCompat ? (bends.rightElbowDeg() * 0.35f * DEG_TO_RAD) : 0f;
        float lElbowComp = straightLimbCompat ? (bends.leftElbowDeg() * 0.35f * DEG_TO_RAD) : 0f;
        float rKneeComp = straightLimbCompat ? (-bends.rightKneeDeg() * 0.20f * DEG_TO_RAD) : 0f;
        float lKneeComp = straightLimbCompat ? (-bends.leftKneeDeg() * 0.20f * DEG_TO_RAD) : 0f;

        // Торс и голова (голова сохраняет направление взгляда игрока, слегка кивая с корпусом)
        this.body.xRot = Mth.lerp(uw, this.body.xRot, pose.bodyX() + spineComp);
        this.body.yRot = Mth.lerp(uw, this.body.yRot, (pose.bodyY() + stepSwayRad * 0.45f) * sideSign);
        this.body.zRot = Mth.lerp(uw, this.body.zRot, (pose.bodyZ() + stepSwayRad * 0.25f) * sideSign);

        this.head.xRot = Mth.lerp(uw * 0.5f, this.head.xRot, this.head.xRot + pose.headX() * 0.35f);
        this.hat.copyFrom(this.head);

        // Руки (resolvedPose уже содержит дыхание и спринт-позу)
        if (!mirror) {
            this.rightArm.xRot = Mth.lerp(uw, this.rightArm.xRot, pose.rightArmX() + rElbowComp + stepSwayRad * 0.65f);
            this.rightArm.yRot = Mth.lerp(uw, this.rightArm.yRot, pose.rightArmY());
            this.rightArm.zRot = Mth.lerp(uw, this.rightArm.zRot, pose.rightArmZ());

            this.leftArm.xRot = Mth.lerp(law, this.leftArm.xRot, pose.leftArmX() + lElbowComp - stepSwayRad * 0.55f);
            this.leftArm.yRot = Mth.lerp(law, this.leftArm.yRot, pose.leftArmY());
            this.leftArm.zRot = Mth.lerp(law, this.leftArm.zRot, pose.leftArmZ());
        } else {
            this.leftArm.xRot = Mth.lerp(uw, this.leftArm.xRot, pose.rightArmX() + rElbowComp + stepSwayRad * 0.65f);
            this.leftArm.yRot = Mth.lerp(uw, this.leftArm.yRot, -pose.rightArmY());
            this.leftArm.zRot = Mth.lerp(uw, this.leftArm.zRot, -pose.rightArmZ());

            this.rightArm.xRot = Mth.lerp(law, this.rightArm.xRot, pose.leftArmX() + lElbowComp - stepSwayRad * 0.55f);
            this.rightArm.yRot = Mth.lerp(law, this.rightArm.yRot, -pose.leftArmY());
            this.rightArm.zRot = Mth.lerp(law, this.rightArm.zRot, -pose.leftArmZ());
        }

        // Ноги (в IDLE_STANCE держат стойку; при ходьбе/беге плавно уступают SPA/ванильному шагу)
        if (lw > 0.001f) {
            if (!mirror) {
                this.rightLeg.xRot = Mth.lerp(lw, this.rightLeg.xRot, pose.rightLegX() + rKneeComp);
                this.rightLeg.yRot = Mth.lerp(lw, this.rightLeg.yRot, pose.rightLegY());
                this.rightLeg.zRot = Mth.lerp(lw, this.rightLeg.zRot, pose.rightLegZ());
                this.leftLeg.xRot = Mth.lerp(lw, this.leftLeg.xRot, pose.leftLegX() + lKneeComp);
                this.leftLeg.yRot = Mth.lerp(lw, this.leftLeg.yRot, pose.leftLegY());
                this.leftLeg.zRot = Mth.lerp(lw, this.leftLeg.zRot, pose.leftLegZ());
            } else {
                this.leftLeg.xRot = Mth.lerp(lw, this.leftLeg.xRot, pose.rightLegX() + rKneeComp);
                this.leftLeg.yRot = Mth.lerp(lw, this.leftLeg.yRot, -pose.rightLegY());
                this.leftLeg.zRot = Mth.lerp(lw, this.leftLeg.zRot, -pose.rightLegZ());
                this.rightLeg.xRot = Mth.lerp(lw, this.rightLeg.xRot, pose.leftLegX() + lKneeComp);
                this.rightLeg.yRot = Mth.lerp(lw, this.rightLeg.yRot, -pose.leftLegY());
                this.rightLeg.zRot = Mth.lerp(lw, this.rightLeg.zRot, -pose.leftLegZ());
            }

            this.head.y += pivots.headY() * lw;
            this.hat.y = this.head.y;
            this.body.y += pivots.bodyY() * lw;
            this.rightArm.y += pivots.armY() * lw;
            this.leftArm.y += pivots.armY() * lw;
            this.rightLeg.y += pivots.rightLegY() * lw;
            this.rightLeg.z += pivots.rightLegZ() * lw;
            this.leftLeg.y += pivots.leftLegY() * lw;
            this.leftLeg.z += pivots.leftLegZ() * lw;
        }

        // Микро-дыхание по Y на руках даже при движении (не зависит от lowerWeight)
        if (uw > 0.001f && breath != 0f) {
            this.rightArm.y += breath * 0.45f * uw;
            this.leftArm.y += breath * 0.45f * law;
        }

        syncOuterPlayerLayers();
    }

    private void syncOuterPlayerLayers() {
        if ((Object) this instanceof PlayerModel<?> playerModel) {
            playerModel.jacket.copyFrom(this.body);
            playerModel.rightSleeve.copyFrom(this.rightArm);
            playerModel.leftSleeve.copyFrom(this.leftArm);
            playerModel.rightPants.copyFrom(this.rightLeg);
            playerModel.leftPants.copyFrom(this.leftLeg);
        }
    }
}
