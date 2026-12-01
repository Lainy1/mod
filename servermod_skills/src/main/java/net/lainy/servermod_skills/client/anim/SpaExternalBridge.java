package net.lainy.servermod_skills.client.anim;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.ModList;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Мост интеграции в ExternalPose мода SmoothPlayerAnimations 2.1.0 (spa_packs).
 * Проверен по байткоду RigPlayerModel / ExternalBlend / PartRetarget:
 *   - Индексы: 0 = body, 1 = head, 2 = rightArm, 3 = leftArm, 4 = rightLeg, 5 = leftLeg
 *   - value[i] = { x, y, z, xRot, yRot, zRot }
 *   - bend[i]  = { axisAngleRad (0 = ось X), bendAngleRad }
 *     * bend[0][1] > 0: наклон/сгиб позвоночника вперёд
 *     * bend[2/3][1] < 0: сгибание локтей вперёд/вверх
 *     * bend[4/5][1] > 0: сгибание коленей назад
 *   - weight[1] = uw: гарантирует, что ExternalBlend.attached(1, 12, 1.0f) вычтет поворот торса
 *     и удержит взгляд головы строго по направлению netHeadYaw/headPitch!
 */
@OnlyIn(Dist.CLIENT)
public final class SpaExternalBridge {
    private static final float DEG_TO_RAD = (float) (Math.PI / 180.0);

    private static boolean initialized = false;
    private static boolean available = false;
    private static Field weightField;
    private static Field valueField;
    private static Field bendField;
    private static Field exclusiveField;

    private static boolean cemReflectInit = false;
    private static Method modConfigGetMethod;
    private static Field cemEnabledField;
    private static volatile long lastSpaCaptureNanos = 0L;

    private SpaExternalBridge() {
    }

    public static boolean isBendableRigActive() {
        return ModList.get().isLoaded("spa_packs")
                && !isCemModeActive()
                && lastSpaCaptureNanos != 0L
                && (System.nanoTime() - lastSpaCaptureNanos) < 2_000_000_000L;
    }

    public static boolean isCemModeActive() {
        if (!ModList.get().isLoaded("spa_packs")) {
            return false;
        }
        if (!cemReflectInit) {
            cemReflectInit = true;
            try {
                Class<?> cfgCls = Class.forName("com.huaxiaosheng.spapacks.client.ModConfig");
                modConfigGetMethod = cfgCls.getMethod("get");
                cemEnabledField = cfgCls.getField("cemEnabled");
            } catch (Throwable ignored) {
                modConfigGetMethod = null;
                cemEnabledField = null;
            }
        }
        if (modConfigGetMethod == null || cemEnabledField == null) {
            return false;
        }
        try {
            Object cfg = modConfigGetMethod.invoke(null);
            return cfg != null && cemEnabledField.getBoolean(cfg);
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean ensureInitialized(Object externalPose) {
        if (initialized) {
            return available;
        }
        initialized = true;
        try {
            Class<?> cls = externalPose.getClass();
            weightField = cls.getDeclaredField("weight");
            weightField.setAccessible(true);
            valueField = cls.getDeclaredField("value");
            valueField.setAccessible(true);
            bendField = cls.getDeclaredField("bend");
            bendField.setAccessible(true);
            exclusiveField = cls.getDeclaredField("exclusive");
            exclusiveField.setAccessible(true);
            available = true;
        } catch (Throwable t) {
            available = false;
        }
        return available;
    }

    public static void applyToExternalPose(
            HumanoidModel<?> model,
            AbstractClientPlayer player,
            Object externalPose
    ) {
        if (model == null || player == null || externalPose == null) {
            return;
        }
        lastSpaCaptureNanos = System.nanoTime();
        if (!ensureInitialized(externalPose)) {
            return;
        }

        try {
            float partialTick = Minecraft.getInstance().getFrameTime();
            float[] weight = (float[]) weightField.get(externalPose);
            float[][] value = (float[][]) valueField.get(externalPose);
            float[][] bend = (float[][]) bendField.get(externalPose);
            if (weight == null || value == null || bend == null || weight.length < 6 || value.length < 6 || bend.length < 6) {
                return;
            }

            boolean cemMode = isCemModeActive();

            // 1) Активный навык SAO: плавный бленд сгибов от зафиксированной стойки (t=0.0s) и возврат в POST_MOTION
            PlayerAnimationManager.ActivePlayerAnim activeAnim = PlayerAnimationManager.getActiveAnim(player.getId());
            CharacterPose.SampledPose sampledSkill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
            if (sampledSkill != null && sampledSkill.blendWeight() > 0.001f) {
                float w = Mth.clamp(sampledSkill.blendWeight(), 0f, 1f);
                copyAllParts(model, value);
                for (int i = 0; i < 6; i++) {
                    weight[i] = Math.max(weight[i], w);
                    bend[i][0] = 0.0f;
                    bend[i][1] = 0.0f;
                }

                if (!cemMode) {
                    WeaponCategory activeCat = activeAnim != null && activeAnim.stanceCategory() != null
                            ? activeAnim.stanceCategory()
                            : WeaponCategory.resolveActiveCategory(player);
                    WeaponStanceRegistry.WeaponStance baseStance = activeCat != null ? WeaponStanceRegistry.get(activeCat) : null;
                    WeaponStanceRegistry.LimbBends startBends = (activeAnim != null && activeAnim.startSnapshot() != null)
                            ? activeAnim.startSnapshot().bends()
                            : (baseStance != null ? baseStance.bends() : WeaponStanceRegistry.LimbBends.ZERO);
                    WeaponStanceRegistry.LimbBends returnBends = (activeCat == WeaponCategory.KATANA)
                            ? WeaponStanceRegistry.KATANA_DRAWN_READY_BENDS
                            : (baseStance != null ? baseStance.bends() : WeaponStanceRegistry.LimbBends.ZERO);

                    boolean mirror = player.getMainArm() == HumanoidArm.LEFT
                            && activeCat != WeaponCategory.DUAL_BLADES;
                    WeaponStanceRegistry.LimbBends execBends = PlayerSkillAnimRegistry.resolveExecutionBends(
                            activeAnim != null ? activeAnim.animationId() : null, activeCat
                    );

                    WeaponStanceRegistry.LimbBends resolvedBends;
                    if (sampledSkill.phase() == SaoAnimationPhase.PRE_MOTION) {
                        resolvedBends = WeaponStanceRegistry.LimbBends.lerp(startBends, execBends, sampledSkill.preMotionProgress());
                    } else if (sampledSkill.phase() == SaoAnimationPhase.POST_MOTION && sampledSkill.postReturnProgress() > 0.001f) {
                        resolvedBends = WeaponStanceRegistry.LimbBends.lerp(execBends, returnBends, sampledSkill.postReturnProgress());
                    } else {
                        resolvedBends = execBends;
                    }

                    bend[0][1] = (resolvedBends.spineBendDeg() + sampledSkill.spineBendBonusDeg()) * DEG_TO_RAD * w;
                    bend[2][1] = (mirror ? resolvedBends.leftElbowDeg() : resolvedBends.rightElbowDeg()) * DEG_TO_RAD * w;
                    bend[3][1] = (mirror ? resolvedBends.rightElbowDeg() : resolvedBends.leftElbowDeg()) * DEG_TO_RAD * w;
                    bend[4][1] = (mirror ? resolvedBends.leftKneeDeg() : resolvedBends.rightKneeDeg()) * DEG_TO_RAD * w;
                    bend[5][1] = (mirror ? resolvedBends.rightKneeDeg() : resolvedBends.leftKneeDeg()) * DEG_TO_RAD * w;
                }

                exclusiveField.setBoolean(externalPose, true);
                return;
            }

            // 2) Боевая стойка (уважаем другие эксклюзивные моды, если они захватили externalPose)
            if (exclusiveField.getBoolean(externalPose)) {
                return;
            }

            WeaponStanceManager.SampledStance sampledStance = WeaponStanceManager.peekStance(player, partialTick);
            if (sampledStance == null || (sampledStance.upperWeight() <= 0.001f && sampledStance.lowerWeight() <= 0.001f)) {
                return;
            }

            WeaponStanceRegistry.WeaponStance stance = sampledStance.stance();
            WeaponStanceRegistry.LimbBends bends = sampledStance.resolvedBends();

            float uw = Mth.clamp(sampledStance.upperWeight(), 0f, 1f);
            float law = Mth.clamp(sampledStance.leftArmWeight(), 0f, 1f);
            float lw = Mth.clamp(sampledStance.lowerWeight(), 0f, 1f);

            boolean mirror = player.getMainArm() == HumanoidArm.LEFT
                    && stance.category() != WeaponCategory.DUAL_BLADES;

            float rightArmW = mirror ? law : uw;
            float leftArmW = mirror ? uw : law;

            copyAllParts(model, value);

            // Body (0), Head (1), Arms (2,3) -> uw; Legs (4,5) -> lw (в движении 0, чтобы SPA шаг работал чисто)
            weight[0] = Math.max(weight[0], uw);
            weight[1] = Math.max(weight[1], uw);
            weight[2] = Math.max(weight[2], rightArmW);
            weight[3] = Math.max(weight[3], leftArmW);
            weight[4] = Math.max(weight[4], lw);
            weight[5] = Math.max(weight[5], lw);

            if (cemMode) {
                for (int i = 0; i < 6; i++) {
                    bend[i][0] = 0.0f;
                    bend[i][1] = 0.0f;
                }
                return;
            }

            float rightElbowDeg = mirror ? bends.leftElbowDeg() : bends.rightElbowDeg();
            float leftElbowDeg = mirror ? bends.rightElbowDeg() : bends.leftElbowDeg();
            float rightKneeDeg = mirror ? bends.leftKneeDeg() : bends.rightKneeDeg();
            float leftKneeDeg = mirror ? bends.rightKneeDeg() : bends.leftKneeDeg();

            bend[0][0] = 0.0f;
            bend[0][1] = bends.spineBendDeg() * DEG_TO_RAD * uw;
            bend[1][0] = 0.0f;
            bend[1][1] = 0.0f;
            bend[2][0] = 0.0f;
            bend[2][1] = rightElbowDeg * DEG_TO_RAD * rightArmW;
            bend[3][0] = 0.0f;
            bend[3][1] = leftElbowDeg * DEG_TO_RAD * leftArmW;
            bend[4][0] = 0.0f;
            bend[4][1] = rightKneeDeg * DEG_TO_RAD * lw;
            bend[5][0] = 0.0f;
            bend[5][1] = leftKneeDeg * DEG_TO_RAD * lw;
        } catch (Throwable ignored) {
        }
    }

    private static void copyAllParts(HumanoidModel<?> model, float[][] value) {
        copyPart(model.body, value[0]);
        copyPart(model.head, value[1]);
        copyPart(model.rightArm, value[2]);
        copyPart(model.leftArm, value[3]);
        copyPart(model.rightLeg, value[4]);
        copyPart(model.leftLeg, value[5]);
    }

    private static void copyPart(ModelPart part, float[] dst) {
        dst[0] = part.x;
        dst[1] = part.y;
        dst[2] = part.z;
        dst[3] = part.xRot;
        dst[4] = part.yRot;
        dst[5] = part.zRot;
    }
}
