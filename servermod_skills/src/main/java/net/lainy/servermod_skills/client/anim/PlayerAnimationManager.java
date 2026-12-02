package net.lainy.servermod_skills.client.anim;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Управляет активными анимациями навыков SAO на клиенте.
 * При старте любого навыка фиксирует StanceSnapshot из WeaponStanceManager,
 * чтобы кадр t = 0.0s стартовал точно из текущей позы стойки без рывков и сброса в ваниль.
 */
@OnlyIn(Dist.CLIENT)
public final class PlayerAnimationManager {
    private static final int[] EMPTY_TICKS = new int[0];

    public record ActivePlayerAnim(
            String animationId,
            long startGameTick,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            int trailColorHex,
            int secondaryColorHex,
            float bladeLength,
            @Nullable WeaponCategory stanceCategory,
            int[] hitTicks,
            @Nullable WeaponStanceManager.StanceSnapshot startSnapshot
    ) {
        public int totalTicks() {
            if ("defensive_guard".equals(animationId) || "dual_cross_block".equals(animationId)) {
                return Math.max(22, windupTicks + Math.max(14, hitCount * hitIntervalTicks) + recoveryTicks);
            }
            if (hitTicks != null && hitTicks.length > 0) {
                return hitTicks[hitTicks.length - 1] + 4 + Math.max(4, recoveryTicks);
            }
            return Math.max(1, windupTicks)
                    + Math.max(1, hitCount) * Math.max(1, hitIntervalTicks)
                    + Math.max(4, recoveryTicks);
        }
    }

    private static final Map<Integer, ActivePlayerAnim> ACTIVE_ANIMS = new HashMap<>();

    private PlayerAnimationManager() {
    }

    public static void startAnimation(
            int entityId,
            String animationId,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            int trailColorHex,
            float bladeLength
    ) {
        startAnimation(entityId, animationId, windupTicks, hitCount, hitIntervalTicks, recoveryTicks,
                dualWielding, trailColorHex, 0xFFFFFF, bladeLength, EMPTY_TICKS);
    }

    public static void startAnimation(
            int entityId,
            String animationId,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            int trailColorHex,
            int secondaryColorHex,
            float bladeLength,
            int[] hitTicks
    ) {
        if ("CANCEL".equals(animationId)) {
            ACTIVE_ANIMS.remove(entityId);
            return;
        }
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        int wTicks = Math.max(1, windupTicks);
        int hCount = Math.max(1, hitCount);
        int hInterval = Math.max(1, hitIntervalTicks);
        int rTicks = Math.max(4, recoveryTicks);

        WeaponCategory stanceCat = resolveCategoryFromAnimId(animationId);
        WeaponStanceManager.StanceSnapshot snapshot = null;
        Entity entity = level.getEntity(entityId);
        if (entity instanceof Player player) {
            if (stanceCat == null) {
                stanceCat = WeaponCategory.resolveActiveCategory(player);
            }
            float partialTick = Minecraft.getInstance().getFrameTime();
            snapshot = WeaponStanceManager.captureStanceSnapshot(player, partialTick);
        }
        if (stanceCat == null && dualWielding) {
            stanceCat = WeaponCategory.DUAL_BLADES;
        }

        ACTIVE_ANIMS.put(entityId, new ActivePlayerAnim(
                animationId,
                level.getGameTime(),
                wTicks,
                hCount,
                hInterval,
                rTicks,
                dualWielding,
                trailColorHex,
                secondaryColorHex,
                Math.max(0.75f, bladeLength),
                stanceCat,
                hitTicks != null ? hitTicks : EMPTY_TICKS,
                snapshot
        ));
    }

    @Nullable
    private static WeaponCategory resolveCategoryFromAnimId(@Nullable String animId) {
        if (animId == null) {
            return null;
        }
        if (animId.startsWith("one_hand_")) return WeaponCategory.ONE_HANDED_SWORD;
        if (animId.startsWith("curved_")) return WeaponCategory.CURVED_SWORD;
        if (animId.startsWith("axe_")) return WeaponCategory.TWO_HANDED_BATTLE_AXE;
        if (animId.startsWith("greatsword_")) return WeaponCategory.TWO_HANDED_SWORD;
        if (animId.startsWith("rapier_")) return WeaponCategory.RAPIER;
        if (animId.startsWith("dagger_")) return WeaponCategory.DAGGER;
        if (animId.startsWith("martial_")) return WeaponCategory.MARTIAL_ARTS;
        if (animId.startsWith("katana_")) return WeaponCategory.KATANA;
        if (animId.startsWith("dual_")) return WeaponCategory.DUAL_BLADES;
        return null;
    }

    @Nullable
    public static ActivePlayerAnim getActiveAnim(int entityId) {
        return ACTIVE_ANIMS.get(entityId);
    }

    @Nullable
    public static CharacterPose.SampledPose sampleCurrentPose(int entityId, float partialTick) {
        ActivePlayerAnim anim = ACTIVE_ANIMS.get(entityId);
        if (anim == null) {
            return null;
        }
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            ACTIVE_ANIMS.remove(entityId);
            return null;
        }
        float elapsed = (level.getGameTime() - anim.startGameTick()) + partialTick;
        if (elapsed < 0f) {
            CharacterPose startPose = anim.startSnapshot() != null
                    ? anim.startSnapshot().pose()
                    : (anim.stanceCategory() != null && WeaponStanceRegistry.get(anim.stanceCategory()) != null
                            ? WeaponStanceRegistry.get(anim.stanceCategory()).pose()
                            : CharacterPose.NEUTRAL);
            boolean hasBase = anim.startSnapshot() != null || anim.stanceCategory() != null;
            return new CharacterPose.SampledPose(startPose, hasBase ? 1.0f : 0f, false, false, false,
                    SaoAnimationPhase.PRE_MOTION, 0f, 0f);
        }
        if (elapsed >= anim.totalTicks()) {
            ACTIVE_ANIMS.remove(entityId);
            return null;
        }
        return samplePoseAt(anim, elapsed);
    }

    /** Samples an active skill animation at any continuous tick offset (used by frame & sub-frame trail interpolation). */
    public static CharacterPose.SampledPose samplePoseAt(ActivePlayerAnim anim, float elapsedTicks) {
        float clampedElapsed = Math.max(0f, elapsedTicks);
        boolean twoHandedSwordPreMotion = anim.stanceCategory() == WeaponCategory.TWO_HANDED_SWORD
                || anim.bladeLength() >= 1.80f
                || anim.animationId().startsWith("greatsword_");
        return PlayerSkillAnimRegistry.sample(
                anim.animationId(),
                clampedElapsed,
                anim.windupTicks(),
                anim.hitCount(),
                anim.hitIntervalTicks(),
                anim.recoveryTicks(),
                anim.dualWielding(),
                twoHandedSwordPreMotion,
                anim.stanceCategory(),
                anim.hitTicks(),
                anim.startSnapshot()
        );
    }

    public static boolean isPlaying(int entityId) {
        return ACTIVE_ANIMS.containsKey(entityId);
    }

    public static void clearAll() {
        ACTIVE_ANIMS.clear();
    }
}
