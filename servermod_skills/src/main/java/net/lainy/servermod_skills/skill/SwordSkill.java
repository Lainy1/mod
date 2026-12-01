package net.lainy.servermod_skills.skill;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.network.chat.Component;

public record SwordSkill(
        String id,
        WeaponCategory category,
        int hitCount,
        boolean defensive,
        float damageMultiplierPerHit,
        int cooldownTicks,
        int requiredMasteryLevel,
        String animationTrigger,
        int trailColorHex,
        int secondaryColorHex,
        float lungeVelocity,
        double range,
        float arcDegrees,
        int hitIntervalTicks,
        int masteryXpReward,
        int preMotionTicks,
        int postMotionTicks,
        int[] hitTicks,
        float[] hitDamageWeights
) {
    private static final int[] EMPTY_TICKS = new int[0];
    private static final float[] EMPTY_WEIGHTS = new float[0];

    public SwordSkill(
            String id,
            WeaponCategory category,
            int hitCount,
            boolean defensive,
            float damageMultiplierPerHit,
            int cooldownTicks,
            int requiredMasteryLevel,
            String animationTrigger,
            int trailColorHex,
            float lungeVelocity,
            double range,
            float arcDegrees,
            int hitIntervalTicks,
            int masteryXpReward
    ) {
        this(
                id, category, hitCount, defensive, damageMultiplierPerHit, cooldownTicks,
                requiredMasteryLevel, animationTrigger, trailColorHex, 0xFFFFFF,
                lungeVelocity, range, arcDegrees, hitIntervalTicks, masteryXpReward,
                -1, -1, EMPTY_TICKS, EMPTY_WEIGHTS
        );
    }

    public boolean hasExactHitSchedule() {
        return hitTicks != null && hitTicks.length > 0 && hitTicks.length == hitCount;
    }

    public int getHitTick(int hitIndex, int defaultWindupTicks) {
        if (hitTicks != null && hitIndex >= 0 && hitIndex < hitTicks.length) {
            return hitTicks[hitIndex];
        }
        return defaultWindupTicks + Math.max(1, hitIntervalTicks / 2) + hitIndex * Math.max(1, hitIntervalTicks);
    }

    public float getHitDamageMultiplier(int hitIndex) {
        if (hitDamageWeights != null && hitIndex >= 0 && hitIndex < hitDamageWeights.length) {
            return hitDamageWeights[hitIndex];
        }
        return damageMultiplierPerHit;
    }

    public Component getDisplayName() {
        return Component.translatable("skill.servermod_skills." + id);
    }

    public int totalDurationTicks() {
        if (defensive) {
            return Math.max(22, (preMotionTicks > 0 ? preMotionTicks : 2) + 16 + (postMotionTicks > 0 ? postMotionTicks : 4));
        }
        if (hasExactHitSchedule()) {
            int lastHit = hitTicks[hitTicks.length - 1];
            int post = postMotionTicks > 0 ? postMotionTicks : 8;
            return lastHit + 4 + post;
        }
        return Math.max(8, hitCount * Math.max(1, hitIntervalTicks) + 6);
    }
}
