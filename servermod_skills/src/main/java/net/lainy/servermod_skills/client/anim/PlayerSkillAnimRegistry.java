package net.lainy.servermod_skills.client.anim;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

/**
 * Authentic Sword Art Online anime full-body choreography engine.
 *
 * Every Sword Skill executes in 3 distinct SAO phases synchronized 1-to-1 with server hits:
 *  1. Pre-Motion Coil (windupTicks): snappy lock into the iconic SAO starting stance.
 *  2. Explosive Strike Sequence (hitCount * hitIntervalTicks): each individual hit
 *     performs a razor-sharp whip slash (SNAP_STRIKE easing) with active blade trails
 *     timed so the blade sweeps cleanly through the target on the exact hit tick.
 *  3. Post-Motion Zanshin & Smooth Recovery (recoveryTicks): brief dramatic follow-through
 *     hold followed by a silky quintic blend-out (blendWeight 1 -> 0) back into vanilla pose.
 */
@OnlyIn(Dist.CLIENT)
public final class PlayerSkillAnimRegistry {

    /** A single discrete slash step: sharp coil -> explosive strike -> brief follow-through. */
    private record StrikeStep(
            CharacterPose windup,
            CharacterPose impact,
            boolean mainTrail,
            boolean offTrail,
            float spinStartDeg,
            float spinEndDeg
    ) {}

    /** Groups simultaneous twin-blade hits (delta <= 1 tick) into one cohesive motion window. */
    private record StrikeGroup(
            int firstHitIdx,
            int lastHitIdx,
            int firstTick,
            int peakTick
    ) {}

    private static java.util.List<StrikeGroup> buildStrikeGroups(int[] hitTicks) {
        java.util.List<StrikeGroup> groups = new java.util.ArrayList<>(hitTicks.length);
        int gStart = 0;
        for (int i = 1; i < hitTicks.length; i++) {
            if (hitTicks[i] - hitTicks[i - 1] > 1) {
                groups.add(new StrikeGroup(gStart, i - 1, hitTicks[gStart], hitTicks[i - 1]));
                gStart = i;
            }
        }
        groups.add(new StrikeGroup(gStart, hitTicks.length - 1, hitTicks[gStart], hitTicks[hitTicks.length - 1]));
        return groups;
    }

    private PlayerSkillAnimRegistry() {
    }

    public static CharacterPose.SampledPose sample(
            String animationId,
            float elapsedTicks,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding
    ) {
        return sample(animationId, elapsedTicks, windupTicks, hitCount, hitIntervalTicks, recoveryTicks,
                dualWielding, animationId.startsWith("greatsword_"));
    }

    public static CharacterPose.SampledPose sample(
            String animationId,
            float elapsedTicks,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            boolean twoHandedSwordPreMotion
    ) {
        return sample(animationId, elapsedTicks, windupTicks, hitCount, hitIntervalTicks, recoveryTicks,
                dualWielding, twoHandedSwordPreMotion, null);
    }

    public static CharacterPose.SampledPose sample(
            String animationId,
            float elapsedTicks,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            boolean twoHandedSwordPreMotion,
            @Nullable WeaponCategory stanceCategory
    ) {
        return sample(animationId, elapsedTicks, windupTicks, hitCount, hitIntervalTicks, recoveryTicks,
                dualWielding, twoHandedSwordPreMotion, stanceCategory, null);
    }

    public static CharacterPose.SampledPose sample(
            String animationId,
            float elapsedTicks,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            boolean twoHandedSwordPreMotion,
            @Nullable WeaponCategory stanceCategory,
            @Nullable int[] hitTicks
    ) {
        return sample(animationId, elapsedTicks, windupTicks, hitCount, hitIntervalTicks,
                recoveryTicks, dualWielding, twoHandedSwordPreMotion, stanceCategory, hitTicks, null);
    }

    public static CharacterPose.SampledPose sample(
            String animationId,
            float elapsedTicks,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            boolean twoHandedSwordPreMotion,
            @Nullable WeaponCategory stanceCategory,
            @Nullable int[] hitTicks,
            @Nullable WeaponStanceManager.StanceSnapshot startSnapshot
    ) {
        WeaponStanceRegistry.WeaponStance baseStance = stanceCategory != null
                ? WeaponStanceRegistry.get(stanceCategory)
                : null;
        CharacterPose stanceReturnPose = baseStance != null ? baseStance.pose() : CharacterPose.NEUTRAL;
        CharacterPose startPose = startSnapshot != null ? startSnapshot.pose() : stanceReturnPose;
        boolean hasStanceBase = baseStance != null || startSnapshot != null;

        if ("defensive_guard".equals(animationId) || "dual_cross_block".equals(animationId)) {
            boolean isCrossBlock = dualWielding || "dual_cross_block".equals(animationId);
            return sampleDefensiveGuard(elapsedTicks, windupTicks + Math.max(12, hitCount * hitIntervalTicks) + recoveryTicks, isCrossBlock, startPose, stanceReturnPose, hasStanceBase);
        }

        int safeHits = Math.max(1, hitCount);
        int safeInterval = Math.max(1, hitIntervalTicks);
        int safeWindup = Math.max(1, windupTicks);
        int safeRecovery = Math.max(4, recoveryTicks);
        int strikesTotalTicks = safeHits * safeInterval;

        // Phase 1: Snappy SAO Pre-Motion Stance (Zero-Interrupt Rule: starts directly from captured stance at 0.0s!)
        if (elapsedTicks < safeWindup) {
            float t = Mth.clamp(elapsedTicks / (float) safeWindup, 0f, 1f);
            StrikeStep firstStep = buildStrikeStep(animationId, 0, safeHits, dualWielding);
            float blendIn = hasStanceBase ? 1.0f : CharacterPose.easeInOutSine(Math.min(1f, t * 2.1f));
            boolean isGreatswordSkill = twoHandedSwordPreMotion || animationId.startsWith("greatsword_");
            float spineBonus = (baseStance != null
                    ? baseStance.dynamics().preMotionSpineBonusDeg()
                    : (isGreatswordSkill ? 5.0f : 3.0f)) * CharacterPose.easeInOutSine(t);
            CharacterPose coiled;
            if (isGreatswordSkill) {
                CharacterPose prePullback = CharacterPose.degFull(
                        -4, 0,
                        8, -18, 0,
                        -58, -10, 8,
                        -58, 28, 6,
                        18, 10, 4,
                        -16, -4, -4,
                        0, 5, -0.03f
                );
                coiled = t < 0.65f
                        ? CharacterPose.lerp(startPose, prePullback, t / 0.65f, CharacterPose.Easing.EASE_IN_OUT_SINE)
                        : CharacterPose.lerp(prePullback, firstStep.windup(), (t - 0.65f) / 0.35f, CharacterPose.Easing.COIL);
            } else {
                coiled = CharacterPose.lerp(startPose, firstStep.windup(), t, CharacterPose.Easing.COIL);
            }
            return new CharacterPose.SampledPose(
                    coiled, blendIn, false, false, false,
                    SaoAnimationPhase.PRE_MOTION, t, spineBonus
            );
        }

        // Phase 2: Synchronized Explosive Strikes (SKILL_EXECUTION, 1-to-1 with every server hit & merged simultaneous X-slashes!)
        if (hitTicks != null && hitTicks.length > 0) {
            float execEnd = hitTicks[hitTicks.length - 1] + 4.0f;
            java.util.List<StrikeGroup> groups = buildStrikeGroups(hitTicks);
            if (elapsedTicks < execEnd) {
                int gIdx = 0;
                for (int i = 0; i < groups.size(); i++) {
                    float gEnd = (i < groups.size() - 1)
                            ? (groups.get(i).peakTick() + groups.get(i + 1).firstTick()) * 0.5f
                            : execEnd;
                    if (elapsedTicks < gEnd) {
                        gIdx = i;
                        break;
                    }
                    gIdx = i;
                }
                StrikeGroup grp = groups.get(gIdx);
                float segStart = (gIdx == 0)
                        ? (float) safeWindup
                        : (groups.get(gIdx - 1).peakTick() + grp.firstTick()) * 0.5f;
                float segEnd = (gIdx < groups.size() - 1)
                        ? (grp.peakTick() + groups.get(gIdx + 1).firstTick()) * 0.5f
                        : execEnd;
                float segDur = Math.max(1.0f, segEnd - segStart);
                float localT = Mth.clamp((elapsedTicks - segStart) / segDur, 0f, 1f);

                StrikeStep step = buildStrikeStep(animationId, grp.firstHitIdx(), hitTicks.length, dualWielding);
                boolean simultaneousTwin = grp.lastHitIdx() > grp.firstHitIdx();
                boolean mainTrail = step.mainTrail() || simultaneousTwin;
                boolean offTrail = step.offTrail() || (simultaneousTwin && dualWielding);
                boolean isFinal = (grp.lastHitIdx() == hitTicks.length - 1);

                // Align blade impact apex cleanly onto the server peakTick
                float hitLocalT = Mth.clamp((grp.peakTick() - segStart) / segDur, 0.42f, 0.86f);
                float swingStart = (gIdx == 0) ? 0.0f : Math.min(0.24f, hitLocalT * 0.42f);

                if (gIdx > 0 && localT < swingStart) {
                    StrikeGroup prevGrp = groups.get(gIdx - 1);
                    StrikeStep prev = buildStrikeStep(animationId, prevGrp.firstHitIdx(), hitTicks.length, dualWielding);
                    CharacterPose pose = CharacterPose.lerp(prev.impact(), step.windup(), localT / swingStart, CharacterPose.Easing.COIL);
                    return new CharacterPose.SampledPose(
                            pose, 1.0f, false, false, false,
                            SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                    );
                }

                if (localT <= hitLocalT) {
                    float swingT = Mth.clamp((localT - swingStart) / Math.max(0.05f, hitLocalT - swingStart), 0f, 1f);
                    CharacterPose pose = CharacterPose.lerp(step.windup(), step.impact(), swingT, CharacterPose.Easing.SNAP_STRIKE);
                    boolean trailOn = swingT >= 0.01f;
                    return new CharacterPose.SampledPose(
                            pose, 1.0f, trailOn && mainTrail, trailOn && offTrail, isFinal,
                            SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                    );
                } else {
                    float settleT = (localT - hitLocalT) / Math.max(0.05f, 1.0f - hitLocalT);
                    CharacterPose slightOvershoot = addFollowThroughDrift(step.impact(), settleT * 0.08f);
                    boolean trailFollowThrough = settleT <= 0.42f;
                    return new CharacterPose.SampledPose(
                            slightOvershoot, 1.0f, trailFollowThrough && mainTrail, trailFollowThrough && offTrail, isFinal,
                            SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                    );
                }
            }

            float recElapsed = elapsedTicks - execEnd;
            float recNorm = Mth.clamp(recElapsed / (float) safeRecovery, 0f, 1f);
            StrikeGroup lastGrp = groups.get(groups.size() - 1);
            StrikeStep lastStep = buildStrikeStep(animationId, lastGrp.firstHitIdx(), hitTicks.length, dualWielding);
            CharacterPose finalImpact = lastStep.impact();
            CharacterPose zanshinPose = createZanshinHoldPose(finalImpact);
            if (recNorm < 0.42f) {
                CharacterPose held = CharacterPose.lerp(finalImpact, zanshinPose, recNorm / 0.42f, CharacterPose.Easing.HOLD);
                return new CharacterPose.SampledPose(
                        held, 1.0f, false, false, true,
                        SaoAnimationPhase.POST_MOTION, 0f, 0f
                );
            }
            float exitT = (recNorm - 0.42f) / 0.58f;
            float smoothOut = CharacterPose.applyEasing(exitT, CharacterPose.Easing.EASE_IN_OUT_SINE);
            if (hasStanceBase) {
                CharacterPose returnPose = (stanceCategory == WeaponCategory.KATANA)
                        ? WeaponStanceRegistry.KATANA_DRAWN_READY_POSE
                        : stanceReturnPose;
                CharacterPose blendedBack = CharacterPose.lerp(zanshinPose, returnPose, smoothOut, CharacterPose.Easing.HOLD);
                return new CharacterPose.SampledPose(
                        blendedBack, 1.0f, false, false, false,
                        SaoAnimationPhase.POST_MOTION, 0f, 0f, smoothOut
                );
            }
            CharacterPose relaxed = CharacterPose.lerp(zanshinPose, CharacterPose.NEUTRAL, exitT * 0.65f, CharacterPose.Easing.SMOOTH_EXIT);
            return new CharacterPose.SampledPose(
                    relaxed, 1.0f - smoothOut, false, false, false,
                    SaoAnimationPhase.POST_MOTION, 0f, 0f
            );
        }

        float strikeElapsed = elapsedTicks - safeWindup;
        if (strikeElapsed < strikesTotalTicks) {
            int hitIdx = Math.min(safeHits - 1, (int) (strikeElapsed / safeInterval));
            float localT = (strikeElapsed - hitIdx * safeInterval) / (float) safeInterval;
            StrikeStep step = buildStrikeStep(animationId, hitIdx, safeHits, dualWielding);
            boolean isFinal = (hitIdx == safeHits - 1);

            CharacterPose stepStartPose = step.windup();
            // For subsequent combo hits, transition crisply from previous impact into current coil
            if (hitIdx > 0 && localT < 0.22f) {
                StrikeStep prev = buildStrikeStep(animationId, hitIdx - 1, safeHits, dualWielding);
                float prepT = localT / 0.22f;
                CharacterPose pose = CharacterPose.lerp(prev.impact(), step.windup(), prepT, CharacterPose.Easing.COIL);
                return new CharacterPose.SampledPose(
                        pose, 1.0f, false, false, false,
                        SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                );
            }

            // Explosive anime whip slash window (22% -> 72% of hit interval; 0% -> 62% on hit 0)
            float swingStart = (hitIdx == 0) ? 0.0f : 0.22f;
            float swingEnd = (hitIdx == 0) ? 0.62f : 0.78f;

            if (localT <= swingEnd) {
                float swingT = Mth.clamp((localT - swingStart) / Math.max(0.05f, swingEnd - swingStart), 0f, 1f);
                CharacterPose pose = CharacterPose.lerp(stepStartPose, step.impact(), swingT, CharacterPose.Easing.SNAP_STRIKE);
                // Keep blade trail blazing through the actual sweep arc!
                boolean trailOn = swingT >= 0.04f && swingT <= 0.96f;
                return new CharacterPose.SampledPose(
                        pose,
                        1.0f,
                        trailOn && step.mainTrail(),
                        trailOn && step.offTrail(),
                        isFinal,
                        SaoAnimationPhase.SKILL_EXECUTION,
                        1.0f,
                        0f
                );
            } else {
                // Micro impact-stop / follow-through inertia (anime hitstop feel!)
                float settleT = (localT - swingEnd) / Math.max(0.05f, 1.0f - swingEnd);
                CharacterPose slightOvershoot = addFollowThroughDrift(step.impact(), settleT * 0.08f);
                return new CharacterPose.SampledPose(
                        slightOvershoot, 1.0f, false, false, isFinal,
                        SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                );
            }
        }

        // Phase 3: SAO Post-Motion Zanshin Hold (0.15-0.25s) + Smooth SPA Blend-Out (0.20-0.25s)
        float recElapsed = strikeElapsed - strikesTotalTicks;
        float recNorm = Mth.clamp(recElapsed / (float) safeRecovery, 0f, 1f);
        StrikeStep lastStep = buildStrikeStep(animationId, safeHits - 1, safeHits, dualWielding);
        CharacterPose finalImpact = lastStep.impact();
        CharacterPose zanshinPose = createZanshinHoldPose(finalImpact);

        // First 42% of recovery (~0.18-0.20s): dramatic SAO Zanshin inertia hold
        if (recNorm < 0.42f) {
            float holdT = recNorm / 0.42f;
            CharacterPose held = CharacterPose.lerp(finalImpact, zanshinPose, holdT, CharacterPose.Easing.HOLD);
            return new CharacterPose.SampledPose(
                    held, 1.0f, false, false, true,
                    SaoAnimationPhase.POST_MOTION, 0f, 0f
            );
        }

        // Remaining 58% of recovery (~0.22-0.25s): silky easeInOutSine return directly into STANCE_POSE (or SPA)
        float exitT = (recNorm - 0.42f) / 0.58f;
        float smoothOut = CharacterPose.applyEasing(exitT, CharacterPose.Easing.EASE_IN_OUT_SINE);
        if (hasStanceBase) {
            CharacterPose returnPose = (stanceCategory == WeaponCategory.KATANA)
                    ? WeaponStanceRegistry.KATANA_DRAWN_READY_POSE
                    : stanceReturnPose;
            CharacterPose blendedBack = CharacterPose.lerp(zanshinPose, returnPose, smoothOut, CharacterPose.Easing.HOLD);
            return new CharacterPose.SampledPose(
                    blendedBack, 1.0f, false, false, false,
                    SaoAnimationPhase.POST_MOTION, 0f, 0f, smoothOut
            );
        }
        float blendWeight = 1.0f - smoothOut;
        CharacterPose relaxed = CharacterPose.lerp(zanshinPose, CharacterPose.NEUTRAL, exitT * 0.65f, CharacterPose.Easing.SMOOTH_EXIT);
        return new CharacterPose.SampledPose(
                relaxed, blendWeight, false, false, false,
                SaoAnimationPhase.POST_MOTION, 0f, 0f
        );
    }

    private static CharacterPose.SampledPose sampleDefensiveGuard(
            float elapsedTicks,
            int totalTicks,
            boolean dualWielding,
            CharacterPose startPose,
            CharacterPose stanceReturnPose,
            boolean hasStanceBase
    ) {
        int safeTotal = Math.max(24, totalTicks);
        float norm = Mth.clamp(elapsedTicks / (float) safeTotal, 0f, 1f);

        if (dualWielding) {
            // Iconic SAO Cross Block (Крестовидный блок):
            // Kneel low on right knee (verticalLift = -0.34, rightLeg back +76 deg, leftLeg braced forward -58 deg)
            // and cross both swords symmetrically in a tight X-cross directly in front of the chest/head.
            CharacterPose kneelPrep = CharacterPose.deg(
                    -4, 0,
                    10, 0, 0,
                    -64, -24, -10,
                    -66, 24, 10,
                    42, 4,
                    -34, -5,
                    0, 0, -0.18f
            );
            CharacterPose crossBlockPose = CharacterPose.deg(
                    -10, 0,
                    16, 0, 0,
                    -76, -34, -22,
                    -78, 34, 22,
                    76, 6,
                    -58, -8,
                    0, 0, -0.34f
            );

            if (norm < 0.14f) {
                float t = norm / 0.14f;
                CharacterPose p = t < 0.35f
                        ? CharacterPose.lerp(startPose, kneelPrep, t / 0.35f, CharacterPose.Easing.COIL)
                        : CharacterPose.lerp(kneelPrep, crossBlockPose, (t - 0.35f) / 0.65f, CharacterPose.Easing.SNAP_STRIKE);
                float blendIn = hasStanceBase ? 1.0f : CharacterPose.smoothstep(Math.min(1f, t * 1.8f));
                return new CharacterPose.SampledPose(
                        p, blendIn, true, true, false,
                        SaoAnimationPhase.PRE_MOTION, t, 4.0f * t
                );
            }
            if (norm < 0.78f) {
                // Steady kneeling X-cross hold with subtle symmetrical bracing breath
                float brace = Mth.sin(elapsedTicks * 0.42f) * 0.025f;
                CharacterPose braced = new CharacterPose(
                        crossBlockPose.headX(), crossBlockPose.headY(),
                        crossBlockPose.bodyX() + brace * 0.5f, 0f, 0f,
                        crossBlockPose.rightArmX() - brace, crossBlockPose.rightArmY(), crossBlockPose.rightArmZ(),
                        crossBlockPose.leftArmX() - brace, crossBlockPose.leftArmY(), crossBlockPose.leftArmZ(),
                        crossBlockPose.rightLegX(), crossBlockPose.rightLegY(), crossBlockPose.rightLegZ(),
                        crossBlockPose.leftLegX(), crossBlockPose.leftLegY(), crossBlockPose.leftLegZ(),
                        0f, 0f, crossBlockPose.verticalLift()
                );
                return new CharacterPose.SampledPose(
                        braced, 1.0f, false, false, false,
                        SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
                );
            }
            float exitT = (norm - 0.78f) / 0.22f;
            float smoothOut = CharacterPose.applyEasing(exitT, CharacterPose.Easing.EASE_IN_OUT_SINE);
            CharacterPose rising = hasStanceBase
                    ? CharacterPose.lerp(crossBlockPose, stanceReturnPose, smoothOut, CharacterPose.Easing.HOLD)
                    : CharacterPose.lerp(crossBlockPose, CharacterPose.NEUTRAL, exitT * 0.65f, CharacterPose.Easing.SMOOTH_EXIT);
            return new CharacterPose.SampledPose(
                    rising, hasStanceBase ? 1.0f : (1.0f - smoothOut), false, false, false,
                    SaoAnimationPhase.POST_MOTION, 0f, 0f, smoothOut
            );
        }

        // One-handed Spinning Shield bracing stance
        CharacterPose guardPose = CharacterPose.deg(
                8, -12,
                16, -16, 0,
                -86, -28, 24,
                -56, 20, -18,
                -24, 10,
                24, -10,
                0, 12, -0.04f
        );

        if (norm < 0.14f) {
            float t = norm / 0.14f;
            CharacterPose p = CharacterPose.lerp(startPose, guardPose, t, CharacterPose.Easing.SNAP_STRIKE);
            return new CharacterPose.SampledPose(
                    p, hasStanceBase ? 1.0f : CharacterPose.smoothstep(t), true, false, false,
                    SaoAnimationPhase.PRE_MOTION, t, 3.0f * t
            );
        }
        if (norm < 0.76f) {
            float pulse = Mth.sin(elapsedTicks * 0.55f) * 0.04f;
            CharacterPose pulsed = addFollowThroughDrift(guardPose, pulse);
            return new CharacterPose.SampledPose(
                    pulsed, 1.0f, false, false, false,
                    SaoAnimationPhase.SKILL_EXECUTION, 1.0f, 0f
            );
        }
        float exitT = (norm - 0.76f) / 0.24f;
        float smoothOut = CharacterPose.applyEasing(exitT, CharacterPose.Easing.EASE_IN_OUT_SINE);
        CharacterPose returnPose = hasStanceBase
                ? CharacterPose.lerp(guardPose, stanceReturnPose, smoothOut, CharacterPose.Easing.HOLD)
                : guardPose;
        return new CharacterPose.SampledPose(
                returnPose, hasStanceBase ? 1.0f : (1.0f - smoothOut), false, false, false,
                SaoAnimationPhase.POST_MOTION, 0f, 0f, smoothOut
        );
    }

    /**
     * Generates the exact SAO anime strike pair (coil -> impact) for hit `hitIdx` out of `totalHits`.
     * Every single hit in 1-hit, 2-hit, 3-hit, 4-hit, 7/8/10-hit, 16-hit Starburst Stream,
     * and 27-hit The Eclipse gets a crisp, unmistakable blade sweep!
     */
    private static StrikeStep buildStrikeStep(String animId, int hitIdx, int totalHits, boolean dualWielding) {
        boolean isFinal = (hitIdx == totalHits - 1);

        return switch (animId) {
            // === ПАЧКА 1: ОДНОРУЧНЫЙ МЕЧ (8 канонических навыков) ===
            // 1. Horizontal Square: 4 быстрых горизонтально-наклонных реза по квадрату
            case "one_hand_horizontal_square" -> buildSquareComboStep(hitIdx, isFinal);

            // 2. Vertical: стойка с мечом у правого плеча -> резкий вертикальный рассек сверху вниз
            case "one_hand_vertical" -> new StrikeStep(
                    CharacterPose.deg(-10, 6, -6, 14, 0, -152, -8, 10, -42, 22, -14, 24, 6, -24, -6, -10, -4, 0.0f),
                    CharacterPose.deg(16, -6, 30, -10, 0, -6, 4, -4, 38, -18, -20, -32, 6, 32, -6, 6, 24, 0.0f),
                    true, false, -10, 6
            );

            // 3. Slant (Наклонный удар): быстрая активация -> острый 45° диагональный срез снизу-слева вверх-вправо с рывком сквозь цель
            case "one_hand_slant" -> new StrikeStep(
                    CharacterPose.deg(8, -24, 18, -28, 6, -24, -44, 52, -34, 22, -16, -28, 8, 26, -8, 30, 12, -0.04f),
                    CharacterPose.deg(-10, 24, 12, 28, -6, -148, -22, -30, 38, -22, -26, 32, 6, -30, -6, -30, 22, 0.04f),
                    true, false, 30, -30
            );

            // 4. Sonic Leap (Звуковой напрыг): подъём меча к плечу/голове -> взрывной рывок с вертикальным рассеком в низкий выпад на одно колено
            case "one_hand_sonic_leap" -> new StrikeStep(
                    CharacterPose.deg(-8, 0, 14, 12, 0, -136, -8, 8, -44, 20, -14, -34, 8, 34, -8, -10, 20, 0.04f),
                    CharacterPose.deg(16, 0, 34, -10, 0, 26, -12, 16, 64, -22, -28, -46, 8, 48, -8, 10, 36, -0.14f),
                    true, false, -10, 10
            );

            // 5. Vorpal Strike (Стрижающий удар): рука согнута у правого плеча, лёгкий поворот корпуса вправо -> сверхбыстрый прямой выпад вперёд
            case "one_hand_vorpal_strike" -> new StrikeStep(
                    CharacterPose.deg(2, 16, 8, 18, 0, -52, 12, 12, -34, 18, -18, -28, 6, 30, -6, -12, 6, -0.04f),
                    CharacterPose.deg(0, 4, 22, 4, 0, -86, -4, 0, 44, -16, -32, -40, 6, 42, -6, 0, 22, 0.02f),
                    true, false, -12, 0
            );

            // 6. Sharp Nail (Острый коготь): 3 удара — диагональ снизу-слева вверх-вправо -> горизонталь слева направо -> диагональ сверху-слева вниз-вправо
            case "one_hand_sharp_nail" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(10, -24, 20, -28, 6, -24, -44, 52, -32, 20, -18, -30, 8, 28, -8, 30, 14, -0.06f),
                            CharacterPose.deg(-14, 24, -4, 28, -6, -148, -22, -30, 34, -20, -24, 26, 6, -28, -6, -28, 8, 0.12f),
                            true, false, 30, -28
                    );
                }
                if (hitIdx == 1) {
                    yield new StrikeStep(
                            CharacterPose.deg(2, 30, 14, -34, 4, -16, 0, 66, 30, -18, -22, 26, 6, -26, -6, 46, 16, -0.04f),
                            CharacterPose.deg(2, -32, 20, 34, -4, -18, 0, 84, -40, 24, -22, -28, 6, 28, -6, -48, 20, -0.02f),
                            true, false, 46, -48
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(-10, 20, -4, -24, -4, -150, 24, 34, -44, 24, -16, -28, 6, 28, -6, 30, 6, 0.10f),
                        CharacterPose.deg(10, -24, 24, 30, 6, -26, 40, -48, 40, -24, -28, 34, 6, -32, -6, -36, 24, 0.14f),
                        true, false, 30, -36
                );
            }

            // 7. Rage Spike (Шип ярости): глубокий низкий присед у земли -> горизонтальный выпад во весь рост с прямой вытянутой рукой
            case "one_hand_rage_spike" -> new StrikeStep(
                    CharacterPose.deg(6, 16, 22, 22, 0, -44, 14, 16, -34, 18, -18, -36, 8, 36, -8, -16, 22, -0.14f),
                    CharacterPose.deg(0, -10, 28, -16, 0, -92, -10, 0, 52, -18, -30, -46, 8, 52, -8, 10, 38, -0.10f),
                    true, false, -16, 10
            );

            // 8. Savage Fulcrum (Беспощадная ось вращения): траектория цифры «4» —
            // горизонтальный срез справа налево -> поворот клинка на 90° вверх -> полный вертикальный рассек сверху вниз
            case "one_hand_savage_fulcrum" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(2, -30, 12, 34, -4, -20, 0, 82, -42, 24, -18, -26, 8, 26, -8, -54, 12, 0.0f),
                            CharacterPose.deg(2, 30, 16, -32, 4, -24, 0, 74, 34, -22, -26, 28, 8, -28, -8, 48, 14, 0.0f),
                            true, false, -54, 48
                    );
                }
                if (hitIdx == 1) {
                    yield new StrikeStep(
                            CharacterPose.deg(8, 24, 18, -24, 6, -26, -42, 48, 28, -18, -22, 28, 8, -28, -8, 36, 16, -0.06f),
                            CharacterPose.deg(-14, -6, -6, 10, -4, -156, -6, 6, -38, 20, -16, -26, 8, 26, -8, -6, -4, 0.12f),
                            true, false, 36, -6
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(-16, -6, -8, 12, 0, -162, -6, 8, -42, 22, -16, -28, 8, 28, -8, -8, -6, 0.14f),
                        CharacterPose.deg(16, 6, 32, -10, 0, -8, 6, -4, 42, -20, -24, 34, 8, -34, -8, 8, 26, 0.0f),
                        true, false, -8, 8
                );
            }

            // 9. Nova Ascension (en.namu.wiki): 10-hit top One-Handed Straight Sword combo!
            case "one_hand_nova_ascension" -> buildSingleBladeComboStep(hitIdx, totalHits, isFinal);

            // === DUAL BLADES (Batch 1): STARBURST STREAM (16 HITS) ===
            case "dual_starburst_16" -> buildStarburstStreamStep(hitIdx, isFinal);

            // === DUAL BLADES (Batch 1): THE ECLIPSE (27 HITS, 5 WAVES) ===
            case "dual_eclipse_27" -> buildTheEclipseStep(hitIdx, isFinal);

            // === DUAL BLADES: DOUBLE CIRCULAR (2-HIT TWIN DASH) ===
            case "dual_double_circular" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(4, -28, 16, 34, 0, -22, 0, 82, -52, 28, -22, -30, 10, 28, -10, -48, 16, 0.04f),
                            CharacterPose.deg(4, 30, 18, -34, 0, -22, 0, 76, -24, 0, -78, 32, 10, -30, -10, 46, 18, 0.06f),
                            true, false, -48, 46
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(2, 24, 16, -28, 0, -34, -22, 28, -20, 0, -82, -28, 10, 28, -10, 46, 14, 0.08f),
                        CharacterPose.deg(6, 0, 22, 24, 0, -42, 18, -16, -22, 0, -76, 34, 10, -32, -10, -314, 20, 0.04f),
                        false, true, 46, -314
                );
            }

            // === DUAL BLADES (en.namu.wiki): remaining canonical skills ===
            // End Revolver (2-hit AoE): swings both swords like windmills around user twice
            case "dual_end_revolver" -> {
                float spinStart = hitIdx * 360.0f;
                float spinEnd = spinStart + 360.0f;
                yield new StrikeStep(
                        CharacterPose.deg(4, -24, 18, 28, 0, -24, 0, 84, -24, 0, -84, -28, 12, 28, -12, spinStart, 16, 0.06f),
                        CharacterPose.deg(4, 24, 18, -28, 0, -24, 0, 82, -24, 0, -82, 28, 12, -28, -12, spinEnd, 18, 0.12f),
                        true, true, spinStart, spinEnd
                );
            }

            // Countless Spike (4-hit): swings both swords top-to-bottom 4 times
            case "dual_countless_spike" -> new StrikeStep(
                    CharacterPose.deg(-16, 0, -10, 0, 0, -162, -16, -22, -162, 16, 22, -28, 8, 28, -8, 0, -6, 0.12f),
                    CharacterPose.deg(14, 0, 28, 0, 0, -18, -28, 34, -18, 28, -34, 34, 8, -32, -8, 0, 24, 0.0f),
                    true, true, 0, 0
            );

            // Depth Impact (5-hit): 3 consecutive slashes + 2 consecutive stabs
            case "dual_depth_impact" -> {
                if (hitIdx < 3) {
                    yield buildDualBladesFlurryStep(hitIdx, 5, false);
                }
                yield new StrikeStep(
                        CharacterPose.deg(2, 18, 12, -20, 0, -48, 10, 12, -48, -10, -12, -26, 6, 26, -6, 0, 10, 0.0f),
                        CharacterPose.deg(0, -12, 24, 16, 0, -92, 0, 6, -92, 0, -6, 36, 6, -34, -6, 0, 22, 0.04f),
                        true, true, 0, 0
                );
            }

            // Locus Hexadra (7-hit): alternating hexagonal pattern
            case "dual_locus_hexadra" -> buildDualBladesFlurryStep(hitIdx, 7, isFinal);

            // Crimson Splash (8-hit): purely stabbing motions with both swords
            case "dual_crimson_splash" -> {
                boolean right = (hitIdx % 2 == 0);
                if (isFinal) {
                    yield new StrikeStep(
                            CharacterPose.deg(4, 0, 14, 0, 0, -48, 10, 12, -48, -10, -12, -28, 6, 28, -6, 0, 12, 0.0f),
                            CharacterPose.deg(2, 0, 26, 0, 0, -92, 0, 6, -92, 0, -6, 40, 6, -38, -6, 0, 24, 0.04f),
                            true, true, 0, 0
                    );
                }
                yield right
                        ? new StrikeStep(
                                CharacterPose.deg(0, 20, 12, -22, 0, -46, 12, 14, -36, -12, -16, -24, 6, 24, -6, 12, 10, 0.0f),
                                CharacterPose.deg(0, -14, 18, 18, 0, -94, 0, 8, -44, -12, -20, 30, 6, -30, -6, -12, 16, 0.02f),
                                true, false, 12, -12)
                        : new StrikeStep(
                                CharacterPose.deg(0, -20, 12, 22, 0, -36, 12, 16, -46, -12, -14, 24, 6, -24, -6, -12, 10, 0.0f),
                                CharacterPose.deg(0, 14, 18, -18, 0, -44, 12, 20, -94, 0, -8, -30, 6, 30, -6, 12, 16, 0.02f),
                                false, true, -12, 12);
            }

            // Inferno Raid (9-hit): one sword up, one down, spinning 3 times like a windmill
            case "dual_inferno_raid" -> {
                float spinStart = hitIdx * 120.0f;
                float spinEnd = spinStart + 120.0f;
                yield new StrikeStep(
                        CharacterPose.deg(2, -24, 18, 28, 0, -148, -16, -18, 24, 16, -24, -28, 10, 28, -10, spinStart, 16, 0.08f),
                        CharacterPose.deg(2, 24, 18, -28, 0, -142, -16, -22, 20, 16, -28, 28, 10, -28, -10, spinEnd, 18, 0.14f),
                        true, true, spinStart, spinEnd
                );
            }

            // === ONE-HANDED SINGLE DIAGONAL SLASH (Slant, Rage Spike, Vorpal Strike, Sonic Charge) ===
            case "slash_single" -> new StrikeStep(
                    // Iconic SAO Slant coil: blade cocked high-right behind shoulder, body coiled back
                    CharacterPose.deg(-8, -32, 12, -38, -6, -158, -38, 46, -34, 28, -20, -28, 8, 24, -8, -32, 8, 0.02f),
                    // Razor-sharp diagonal cleave across to low-left
                    CharacterPose.deg(10, 36, 24, 44, 10, -16, 62, -52, 42, -26, -32, 34, 6, -30, -6, 36, 20, 0.06f),
                    true, false, -32, 36
            );

            // === LINEAR THRUST (Rage Spike) ===
            case "thrust_linear" -> new StrikeStep(
                    CharacterPose.deg(2, 22, 10, -24, 0, -48, -14, 12, 26, -12, -26, -24, 6, 26, -6, -24, 8, 0.0f),
                    CharacterPose.deg(0, 18, 20, -16, 0, -94, 8, 0, 42, -16, -34, -36, 6, 38, -6, -16, 22, 0.04f),
                    true, false, -24, -16
            );

            // === SONIC LEAP / SONIC CHARGE (Leaping Arc Dash Cleave) ===
            case "sonic_leap" -> new StrikeStep(
                    CharacterPose.deg(-14, -16, 24, -22, 0, -144, -24, 26, -42, 24, -22, -38, 8, 34, -8, -18, 22, 0.24f),
                    CharacterPose.deg(14, 22, 30, 28, 6, -14, 46, -38, 42, -24, -30, 36, 8, -32, -8, 24, 28, 0.34f),
                    true, false, -18, 24
            );

            // === VERTICAL OVERHEAD CLEAVE (Vertical) ===
            case "slash_vertical" -> new StrikeStep(
                    CharacterPose.deg(-20, 0, -14, -14, 0, -176, -10, 14, -138, 22, -16, -34, 6, 26, -6, -10, -10, 0.26f),
                    CharacterPose.deg(18, 10, 34, 18, 0, -8, 18, -12, 44, -18, -22, 38, 8, -34, -8, 12, 26, 0.0f),
                    true, false, -10, 12
            );

            // === LIGHTNING FALL (Aerial Downward Crash + Shock Absorption) ===
            case "lightning_fall" -> new StrikeStep(
                    CharacterPose.deg(-24, 0, -16, -10, 0, -178, -8, 12, -150, 20, -14, -38, 8, 30, -8, -8, -12, 0.52f),
                    CharacterPose.deg(22, 8, 38, 14, 0, -6, 16, -10, 48, -20, -24, 42, 10, -38, -10, 10, 30, -0.14f),
                    true, false, -8, 10
            );

            // === HORIZONTAL WIDE SWEEP (Horizontal, Serrated Wave) ===
            case "slash_horizontal", "serrated_wave" -> new StrikeStep(
                    CharacterPose.deg(2, -46, 16, -54, 0, -90, -78, 86, -28, 32, -26, -26, 10, 26, -10, -58, 14, 0.0f),
                    CharacterPose.deg(2, 48, 18, 56, 0, -84, 78, -80, 36, -32, -36, 30, 10, -28, -10, 62, 18, 0.05f),
                    true, false, -58, 62
            );

            // === RISING UPPERCUT (Uppercut) ===
            case "slash_uppercut" -> new StrikeStep(
                    CharacterPose.deg(18, -18, 30, -28, 8, 46, -24, 28, -20, 16, -18, -40, 8, 36, -8, -24, 22, -0.16f),
                    CharacterPose.deg(-24, 20, -16, 28, -8, -172, 28, -22, 34, -22, -28, 26, 6, -30, -6, 22, -12, 0.40f),
                    true, false, -24, 22
            );

            // === VORPAL STRIKE (Heavy Armor-Piercing Power Thrust/Cleave) ===
            case "vorpal_strike" -> new StrikeStep(
                    CharacterPose.deg(-6, -42, 14, -48, -6, -132, -52, 46, -26, 28, -24, -34, 8, 32, -8, -46, 8, -0.04f),
                    CharacterPose.deg(10, 34, 28, 38, 8, -84, 42, -36, 46, -28, -34, 40, 8, -38, -8, 34, 26, 0.04f),
                    true, false, -46, 34
            );

            // === 2-HIT VERTICAL ARC (Downward then Instant Upward Return) ===
            case "slash_combo_2" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(-16, -20, -8, -24, 0, -172, -22, 26, -42, 24, -22, -28, 6, 26, -6, -22, 4, 0.22f),
                            CharacterPose.deg(14, 26, 26, 32, 8, -12, 44, -40, 34, -20, -24, 30, 6, -28, -6, 26, 20, 0.0f),
                            true, false, -22, 26
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(16, 26, 26, 32, 8, 28, 42, -32, 28, -18, -22, 24, 6, -22, -6, 26, 18, 0.0f),
                        CharacterPose.deg(-22, -20, -14, -26, -8, -168, -28, 24, 32, -18, -28, -26, 6, 30, -6, -22, -10, 0.34f),
                        true, false, 26, -22
                );
            }

            // === SNAKE BITE (2-Hit Undulating Whipping Slash) ===
            case "snake_bite" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(4, -38, 16, -46, -8, -88, -66, 72, -30, 26, -22, -28, 8, 28, -8, -42, 14, 0.0f),
                            CharacterPose.deg(6, 44, 18, 52, 8, -76, 72, -68, 34, -26, -30, 30, 8, -28, -8, 46, 16, 0.04f),
                            true, false, -42, 46
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(4, 42, 16, 48, 8, -74, 70, -64, 30, -24, -28, 28, 8, -26, -8, 44, 14, 0.02f),
                        CharacterPose.deg(-6, -46, 14, -52, -8, -102, -74, 76, -34, 28, -26, -30, 8, 30, -8, -48, 16, 0.08f),
                        true, false, 44, -48
                );
            }

            // === 3-HIT COMBO (Sharp Nail, Savage Fulcrum, Crimson Fan) ===
            case "slash_combo_3" -> buildSingleBladeComboStep(hitIdx, totalHits, isFinal);

            // === 4-HIT HORIZONTAL SQUARE COMBO (Horizontal Square, Fad Edge) ===
            case "slash_combo_4" -> buildSquareComboStep(hitIdx, isFinal);

            // === 4-HIT VERTICAL SQUARE COMBO (Vertical Square) ===
            case "vertical_square" -> buildVerticalSquareStep(hitIdx, isFinal);

            // === 7/8/10-HIT HIGH-TIER COMBOS (Deadly Sins, Howling Octave, Nova Ascension) ===
            case "slash_combo_7", "slash_combo_8", "slash_combo_10" -> buildSingleBladeComboStep(hitIdx, totalHits, isFinal);

            // === ПАЧКА 2: ИЗОГНУТЫЙ МЕЧ (en.namu.wiki: Reaver, Fell Crescent, Slashing Ray, Treble Scythe) ===
            // Reaver: низкая стойка с клинком у плеча -> скоростной горизонтальный прыжок-разруб в полёте
            case "curved_reaver" -> new StrikeStep(
                    CharacterPose.deg(8, -20, 22, 28, -4, -138, -18, -28, -44, 22, -16, -36, 10, 36, -10, -40, 18, -0.10f),
                    CharacterPose.deg(4, 24, 24, -34, 6, -22, 0, 78, 48, -24, -28, 36, 8, -32, -8, 44, 28, 0.22f),
                    true, false, -40, 44
            );

            // Fell Crescent: клинок за спиной -> рывок 4 м за 0.4 с -> наклонный полумесячный срез
            case "curved_fell_crescent" -> new StrikeStep(
                    CharacterPose.deg(6, -18, 22, 26, 0, 28, 26, 22, -46, 24, -16, -34, 10, 34, -10, -34, 22, -0.12f),
                    CharacterPose.deg(-8, 24, 14, -32, -6, -142, -22, -32, 38, -22, -26, 34, 10, -34, -10, 38, 16, 0.04f),
                    true, false, -34, 38
            );

            // Slashing Ray: высокоуровневый вертикальный срез, прочерчивающий вертикальную линию
            case "curved_slashing_ray" -> new StrikeStep(
                    CharacterPose.deg(-12, 6, -6, 14, 0, -156, -8, 10, -44, 22, -14, 24, 8, -24, -8, -10, -4, 0.08f),
                    CharacterPose.deg(16, -6, 30, -10, 0, -8, 4, -4, 40, -18, -22, -34, 8, 34, -8, 6, 24, 0.0f),
                    true, false, -10, 6
            );

            // Treble Scythe (3-hit): горизонтальный срез L->R, затем 2 вращения волчком с горизонтальными ударами
            case "curved_treble_scythe" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(4, 24, 16, -28, 0, -24, 0, 80, -44, 24, -18, -28, 10, 28, -10, 36, 14, -0.06f),
                            CharacterPose.deg(4, -24, 18, 32, 0, -20, 0, 82, 38, -24, -26, 28, 10, -28, -10, -36, 16, -0.04f),
                            true, false, 36, -36
                    );
                }
                float spinStart = (hitIdx - 1) * 360.0f;
                float spinEnd = spinStart + 360.0f;
                yield new StrikeStep(
                        CharacterPose.deg(4, -24, 16, 28, -4, -18, 0, 82, -46, 28, -20, -30, 10, 30, -10, spinStart, 16, -0.04f),
                        CharacterPose.deg(4, 24, 18, -32, 4, -20, 0, 80, 38, -26, -28, 30, 10, -30, -10, spinEnd, 18, 0.06f),
                        true, false, spinStart, spinEnd
                );
            }

            // === ПАЧКА 3: ДВУРУЧНАЯ БОЕВАЯ СЕКИРА (en.namu.wiki: Volcano, Whirlwind, Fierce Shock, Rockfang, Rising Cross) ===
            // Volcano: мощный восходящий диагональный удар снизу-справа вверх-влево (подбрасывает цель)
            case "axe_volcano" -> new StrikeStep(
                    CharacterPose.deg(14, -22, 24, 28, 6, 36, -20, 20, 30, 18, -12, -32, 10, 30, -10, -26, 18, -0.10f),
                    CharacterPose.deg(-20, 20, -10, -26, -6, -168, 16, -16, -160, -18, 14, 30, 10, -30, -10, 24, -6, 0.24f),
                    true, false, -26, 24
            );

            // Whirlwind (зелёное свечение): вертикальный подъём -> 360° размашистое вращение
            case "axe_whirlwind" -> new StrikeStep(
                    CharacterPose.deg(4, -20, 16, 24, 0, -24, 0, 82, -52, 42, 48, -28, 10, 28, -10, -36, 12, 0.02f),
                    CharacterPose.deg(6, 20, 18, -22, 0, -22, 0, 82, -50, 42, 48, 28, 10, -28, -10, 360, 16, 0.08f),
                    true, false, -36, 360
            );

            // Fierce Shock: хват как бейсбольная бита, присед на колено -> прыжок и вертикальный удар вниз
            case "axe_fierce_shock" -> new StrikeStep(
                    CharacterPose.deg(8, -26, 22, 32, 0, -138, 14, 18, -130, -16, -14, -38, 10, 38, -10, -28, 18, -0.14f),
                    CharacterPose.deg(18, 8, 28, -10, 0, -10, 20, -12, -14, -20, 12, 36, 10, -34, -10, 12, 24, 0.16f),
                    true, false, -28, 12
            );

            // Rockfang: опускает секиру, поднимает обеими руками и вбивает вертикально в пол с ударной волной
            case "axe_rockfang" -> new StrikeStep(
                    CharacterPose.deg(-22, 0, -16, 0, 0, -178, 12, 12, -172, -14, -12, -32, 10, 28, -10, 0, -12, 0.34f),
                    CharacterPose.deg(22, 0, 34, 0, 0, -6, 18, -10, -10, -18, 10, 42, 12, -38, -12, 0, 30, -0.10f),
                    true, false, 0, 0
            );

            // Rising Cross (2-hit): низкий хват -> срез снизу-справа вверх-влево -> срез снизу-слева вверх-вправо
            case "axe_rising_cross" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.deg(14, -22, 22, 28, 6, 34, -18, 22, 28, 16, -14, -32, 10, 30, -10, -24, 16, -0.08f),
                            CharacterPose.deg(-18, 20, -8, -26, -6, -162, 16, -16, -156, -18, 14, 28, 10, -28, -10, 22, -4, 0.14f),
                            true, false, -24, 22
                    );
                }
                yield new StrikeStep(
                        CharacterPose.deg(14, 22, 22, -28, -6, 34, 18, -22, 28, -16, 14, 32, 10, -30, -10, 24, 16, -0.08f),
                        CharacterPose.deg(-18, -20, -8, 26, 6, -162, -16, 16, -156, 18, -14, -28, 10, 28, -10, -22, -4, 0.18f),
                        true, false, 24, -22
                );
            }

            // === ПАЧКА 4: ДВУРУЧНЫЙ МЕЧ (en.namu.wiki: Cascade, Back Rush, Cyclone, Avalanche, Brutal Fang) ===
            // Cascade: высокий подъём двуручного меча над головой -> мощный вертикальный удар вниз
            case "greatsword_cascade" -> new StrikeStep(
                    CharacterPose.deg(-22, 0, -16, 0, 0, -178, 12, 12, -172, -16, -12, -32, 10, 28, -10, 0, -12, 0.30f),
                    CharacterPose.deg(22, 0, 34, 0, 0, -6, 20, -10, -10, -20, 10, 42, 12, -38, -12, 0, 30, -0.08f),
                    true, false, 0, 0
            );

            // Back Rush: контратака с разворотом корпуса
            case "greatsword_back_rush" -> new StrikeStep(
                    CharacterPose.deg(16, -20, 28, -28, 6, 42, -18, 16, 36, 16, -12, -34, 8, 32, -8, -26, 20, -0.10f),
                    CharacterPose.deg(-22, 18, -14, 24, -6, -174, 16, -14, -168, -18, 12, 30, 8, -32, -8, 22, -10, 0.30f),
                    true, false, -26, 22
            );

            // Cyclone: двуручное вращение на 360° с широким AoE-разрубом
            case "greatsword_cyclone" -> new StrikeStep(
                    CharacterPose.deg(8, -24, 18, 32, -4, -14, -28, 36, -38, 46, 20, -30, 10, 30, -10, -36, 14, -0.08f),
                    CharacterPose.deg(4, 18, 22, -24, 4, -104, -14, -18, -100, 26, 16, 40, 10, -40, -10, 360, 26, -0.06f),
                    true, false, -36, 360
            );

            // Avalanche: прыжок и вращение вперёд сокрушающим вертикальным ударом сверху вниз
            case "greatsword_avalanche" -> new StrikeStep(
                    CharacterPose.deg(-16, 0, -10, 10, 0, -176, -14, 10, -170, 20, -10, 24, 8, -26, -8, -8, -6, 0.28f),
                    CharacterPose.deg(18, 0, 30, -8, 0, -8, -18, -12, -12, 22, 12, 36, 8, -34, -8, 8, 24, -0.04f),
                    true, false, -8, 8
            );

            // Brutal Fang (4-hit): диагональ -> снизу-справа вверх-влево -> 2 горизонтальных удара R->L
            case "greatsword_brutal_fang" -> switch (hitIdx % 4) {
                case 0 -> new StrikeStep(
                        CharacterPose.deg(-14, -24, -6, 28, -4, -158, -18, -24, -152, 18, 18, -30, 10, 30, -10, -32, 4, 0.08f),
                        CharacterPose.deg(14, 24, 24, -30, 6, -18, -30, 34, -20, 22, -28, 32, 10, -30, -10, 32, 20, 0.0f),
                        true, false, -32, 32
                );
                case 1 -> new StrikeStep(
                        CharacterPose.deg(18, -22, 28, -30, 6, 42, -20, 18, 34, 16, -12, -34, 8, 32, -8, -26, 20, -0.10f),
                        CharacterPose.deg(-22, 20, -12, 26, -6, -172, 18, -16, -166, -18, 14, 30, 8, -32, -8, 24, -8, 0.26f),
                        true, false, -26, 24
                );
                default -> new StrikeStep(
                        CharacterPose.deg(2, -32, 14, 34, 0, -24, 0, 82, -52, 42, 48, -30, 10, 28, -10, -54, 14, -0.02f),
                        CharacterPose.deg(2, 34, 20, -36, 0, -24, 0, 78, -50, 40, 48, 32, 10, -30, -10, 58, 20, 0.02f),
                        true, false, -54, 58
                );
            };

            // === ПАЧКА 5: РАПИРА (en.namu.wiki: Linear, Oblique, Quadruple Pain, Folium, Flashing Penetrator, Crucifixion, Star Splash) ===
            // Linear: рапира перед торсом -> молниеносный прямой выпад вперёд
            case "rapier_linear" -> new StrikeStep(
                    CharacterPose.deg(-1, 18, 4, -40, 0, -54, 4, 6, 30, -4, -22, -18, 4, 20, -30, 0, 6, 0.0f),
                    CharacterPose.deg(-1, 12, 12, -38, 0, -90, 0, 8, 38, -8, -32, -34, 4, 32, -32, 6, 14, 0.02f),
                    true, false, 0, 6
            );

            // Oblique: более узкий и мощный нижний выпад с вложением веса тела
            case "rapier_oblique" -> new StrikeStep(
                    CharacterPose.deg(-1, 18, 6, -40, 0, -58, 4, 6, 30, -4, -22, -20, 4, 18, -30, 0, 8, 0.08f),
                    CharacterPose.deg(6, 14, 18, -38, 0, -76, 0, 8, 36, -6, -28, -34, 4, 32, -32, 6, 18, -0.06f),
                    true, false, 0, 6
            );

            // Quadruple Pain: 4 быстрых точных укола крестом в уязвимые точки
            case "rapier_quadruple_pain" -> buildQuadruplePainStep(hitIdx, isFinal);

            // Folium: дуга от левого бедра вверх с петлёй на пике -> рубящий удар в нижнюю правую сторону (траектория «l»)
            case "rapier_folium" -> new StrikeStep(
                    CharacterPose.deg(-8, 18, 6, -24, -4, -134, -18, 22, 32, -4, -24, -24, 4, 24, -30, 24, 6, 0.04f),
                    CharacterPose.deg(8, -20, 18, 32, 6, -22, 34, 48, 40, -10, -34, 34, 4, -34, -32, -28, 20, -0.04f),
                    true, false, 24, -28
            );

            // Flashing Penetrator: низкий присед -> сверхскоростной прыжок-выпад со шлейфом кометы
            case "rapier_flashing_penetrator" -> new StrikeStep(
                    CharacterPose.deg(4, 18, 18, -42, 0, -44, 4, 8, 36, -6, -26, -34, 6, 38, -34, 0, 18, -0.14f),
                    CharacterPose.deg(-2, 10, 22, -36, 0, -90, 0, 8, 46, -10, -38, -44, 6, 44, -36, 6, 30, 0.16f),
                    true, false, 0, 6
            );

            // Crucifixion (6-hit): 3 вертикальных укола + 3 горизонтальных укола, образующих крест
            case "rapier_crucifixion" -> {
                float pitch = (hitIdx < 3) ? (-104f + hitIdx * 12f) : -90f;
                float yaw = (hitIdx < 3) ? 8f : (-6f + (hitIdx - 3) * 14f);
                float roll = (hitIdx < 3) ? 8f : (18f - (hitIdx - 3) * 10f);
                float lunge = isFinal ? 18f : 12f;
                yield new StrikeStep(
                        CharacterPose.deg(0, 16, 6, -40, 0, -54, 4, 8, 30, -4, -24, -22, 4, 24, -30, 0, 8, 0.0f),
                        CharacterPose.deg(-1, 12, lunge, -38, 0, pitch, yaw, roll, 36, -8, -32, -32, 4, 32, -32, 6, lunge, isFinal ? 0.04f : 0.01f),
                        true, false, 0, 6
                );
            }

            // Star Splash: 3 укола в грудь -> 2 укола в ноги -> 2 удара сверху и снизу -> финал в грудь
            case "rapier_star_splash" -> buildStarSplashStep(hitIdx, isFinal);

            // === ПАЧКА 6: КИНЖАЛ (en.namu.wiki: Rapid Bite, Incision, Pad Edge, Rising Helix, Trend Edge) ===
            // Rapid Bite: стремительный рывок-укол кинжалом вперёд
            case "dagger_rapid_bite" -> new StrikeStep(
                    CharacterPose.degFull(2, 6, 12, 20, 0, -44, 12, 14, -48, 22, -10, -22, -4, 8, 24, 6, -8, -18, 10, -0.06f),
                    CharacterPose.degFull(0, -10, 20, -16, 0, -92, 0, 8, 36, -16, -22, -32, -4, 8, 34, 6, -8, 10, 18, 0.0f),
                    true, false, -18, 10
            );

            // Incision: прыжок вверх с одновременным разворотом и рассечением цели перед собой
            case "dagger_incision" -> new StrikeStep(
                    CharacterPose.degFull(4, -24, 16, 32, -8, -18, 0, 82, -50, 26, -16, -32, -6, 10, 34, 8, -10, -36, 14, 0.24f),
                    CharacterPose.degFull(2, 26, 18, -36, 8, -24, 0, 76, 38, -24, -28, 34, 8, -10, -32, -8, 10, 360, 22, 0.04f),
                    true, false, -36, 360
            );

            // Pad Edge (2-hit): два быстрых перекрёстных выпада кинжалом
            case "dagger_pad_edge" -> {
                if (hitIdx == 0) {
                    yield new StrikeStep(
                            CharacterPose.degFull(-4, -22, 12, 28, -6, -142, -26, -34, -44, 22, -16, -26, -6, 8, 26, 6, -8, -28, 10, -0.04f),
                            CharacterPose.degFull(6, 22, 22, -32, 6, -28, -44, 52, 34, -20, -24, 30, 6, -8, -28, -6, 8, 32, 16, 0.02f),
                            true, false, -28, 32
                    );
                }
                yield new StrikeStep(
                        CharacterPose.degFull(8, 20, 18, -28, 6, -24, -42, 50, -36, 18, -18, 26, 4, -8, -26, -4, 8, 30, 14, -0.06f),
                        CharacterPose.degFull(-12, -22, -4, 30, -8, -148, -22, -30, 32, -20, -26, -28, -6, 8, 28, 6, -8, -28, -4, 0.12f),
                        true, false, 30, -28
                );
            }

            // Rising Helix: высокий прыжок со спиральным переворотом в воздухе и рубящим ударом вниз
            case "dagger_rising_helix" -> new StrikeStep(
                    CharacterPose.degFull(-16, -20, 14, 28, -12, -154, -22, -28, -44, 24, -18, -30, -6, 8, 30, 6, -8, -32, 8, 0.44f),
                    CharacterPose.degFull(16, 24, 28, -32, 12, -18, -34, 42, 36, -22, -26, 34, 6, -8, -32, -6, 8, 360, 24, -0.04f),
                    true, false, -32, 360
            );

            // Trend Edge (4-hit): укол со сближением -> обратный хват снизу-слева вверх-вправо -> спиральный прыжок вверх -> вертикальный удар вниз
            case "dagger_trend_edge" -> switch (hitIdx % 4) {
                case 0 -> new StrikeStep(
                        CharacterPose.degFull(2, 6, 12, 20, 0, -44, 12, 14, -48, 22, -10, -22, -4, 8, 24, 6, -8, -18, 10, -0.06f),
                        CharacterPose.degFull(0, -10, 20, -16, 0, -92, 0, 8, 36, -16, -22, -32, -4, 8, 34, 6, -8, 10, 18, 0.0f),
                        true, false, -18, 10
                );
                case 1 -> new StrikeStep(
                        CharacterPose.degFull(8, 20, 18, -28, 6, -24, -42, 50, -36, 18, -18, 26, 4, -8, -26, -4, 8, 30, 14, -0.06f),
                        CharacterPose.degFull(-12, -22, -4, 30, -8, -148, -22, -30, 32, -20, -26, -28, -6, 8, 28, 6, -8, -28, -4, 0.12f),
                        true, false, 30, -28
                );
                case 2 -> new StrikeStep(
                        CharacterPose.degFull(4, -22, 16, 30, -6, -22, 0, 80, -48, 26, -16, -30, -6, 10, 32, 8, -10, -28, 14, 0.18f),
                        CharacterPose.degFull(-14, 24, -4, -34, 6, -152, -22, -30, 34, -22, -26, 30, 8, -10, -30, -8, 10, 360, 4, 0.34f),
                        true, false, -28, 360
                );
                default -> new StrikeStep(
                        CharacterPose.degFull(-14, 0, -8, 12, 0, -158, -8, 10, -42, 22, -14, -26, -6, 8, 26, 6, -8, 360, -4, 0.28f),
                        CharacterPose.degFull(16, 0, 30, -10, 0, -10, 6, -6, 40, -18, -22, 34, 6, -8, -32, -6, 8, 360, 24, -0.04f),
                        true, false, 360, 360
                );
            };

            // === ПАЧКА 7: БОЕВЫЕ ИСКУССТВА (en.namu.wiki: Flash Strike, Suigetsu, Moon Wheel, Gengetsu, Embracer) ===
            // Flash Strike (Senda): самый быстрый приём БИ — прямой стремительный апперкот кулаком
            case "martial_flash_strike" -> new StrikeStep(
                    CharacterPose.degFull(6, 0, 12, 32, 0, 22, -14, 14, -66, 22, -10, -24, -6, 6, 26, -22, -6, -24, 10, -0.06f),
                    CharacterPose.degFull(-4, 6, 4, -28, 0, -124, 0, 8, -42, 18, -12, -30, -6, 6, 32, -24, -6, 22, 12, 0.06f),
                    true, false, -24, 22
            );

            // Suigetsu (Water Moon): горизонтальный вращающийся удар ногой на 360°
            case "martial_suigetsu" -> new StrikeStep(
                    CharacterPose.degFull(2, -24, 8, 34, -10, -46, -20, 24, -58, 24, -24, -42, -8, 18, 12, -12, -6, -32, 4, 0.04f),
                    CharacterPose.degFull(0, 20, -8, -38, 16, -54, 34, 42, 28, -26, -42, -102, 24, 28, 14, -10, -8, 360, -12, 0.14f),
                    true, false, -32, 360
            );

            // Moon Wheel: вращающийся назад удар ногой вертикально вверх
            case "martial_moon_wheel" -> new StrikeStep(
                    CharacterPose.degFull(10, -10, 24, 26, 6, 36, -18, 20, -56, 22, -12, -34, -6, 8, 36, -20, -8, -24, 18, -0.10f),
                    CharacterPose.degFull(-20, 12, -14, -24, -6, -138, 20, -16, 32, -18, -22, -118, 8, 12, 26, -12, 6, 180, -10, 0.34f),
                    true, false, -24, 180
            );

            // Gengetsu: сальто назад / удар ногой с разворотом назад
            case "martial_gengetsu" -> new StrikeStep(
                    CharacterPose.degFull(-22, 0, -18, 16, 0, -124, -26, 34, -118, 26, -34, -118, -4, 10, 36, -12, -10, -16, -24, 0.52f),
                    CharacterPose.degFull(20, 10, 32, -18, 0, 38, 24, 28, 38, -24, -28, -42, 4, 6, 42, -10, -8, 16, 26, -0.10f),
                    true, false, -16, 16
            );

            // Embracer: выпрямленные пальцы, рука согнута в локте и отведена назад -> пронзающий удар рукой в живот
            case "martial_embracer" -> new StrikeStep(
                    CharacterPose.degFull(4, 12, 14, 36, 0, 24, -22, 18, -72, 18, -8, -28, -6, 10, 30, -20, -10, -30, 10, -0.08f),
                    CharacterPose.degFull(2, 6, 26, -34, 0, -96, 0, 8, -44, 18, -12, -38, -6, 8, 40, -18, -8, 28, 24, 0.02f),
                    true, false, -30, 28
            );

            // === ПАЧКА 8: КАТАНА (en.namu.wiki: Tsujikaze, Tsumujiguruma, Ukifune, Hiogi, Iai) ===
            // Tsujikaze: низкая зарядка у левого бедра -> ослепительно быстрый выхват и диагональный срез спереди вверх-вправо
            case "katana_tsujikaze" -> new StrikeStep(
                    CharacterPose.degFull(8, -12, 18, 20, 0, -28, 32, 18, -34, 24, -10, 20, 6, 4, -24, -6, -4, 20, 14, -0.10f),
                    CharacterPose.degFull(-4, 14, 10, -22, 0, -104, -26, -20, 30, -18, -24, 28, 6, 4, -28, -6, -4, -24, 10, 0.04f),
                    true, false, 20, -24
            );

            // Tsumujiguruma: присед -> высокий прыжок с вращением -> тяжёлый 360° AoE срез при приземлении
            case "katana_tsumujiguruma" -> new StrikeStep(
                    CharacterPose.degFull(6, -18, 18, 28, -4, -18, 0, 82, -48, 28, -20, -32, 6, 6, 32, -6, -6, -36, 14, 0.52f),
                    CharacterPose.degFull(4, 20, 22, -32, 4, -22, 0, 80, 36, -24, -28, 34, 6, 6, -32, -6, -6, 720, 20, -0.06f),
                    true, false, -36, 720
            );

            // Ukifune: катана высоко над головой -> диагональный удар L->R, подбрасывающий цель
            case "katana_ukifune" -> new StrikeStep(
                    CharacterPose.degFull(-10, 20, -4, -24, -4, -150, 24, 34, -44, 24, -16, -28, 6, 6, 28, -6, -6, 30, 6, 0.08f),
                    CharacterPose.degFull(8, -22, 20, 30, 6, -26, 40, -48, 38, -24, -28, 34, 6, 6, -32, -6, -6, -36, 22, 0.02f),
                    true, false, 30, -36
            );

            // Hiogi (3-hit): сверхбыстрый удар снизу вверх -> удар сверху вниз -> финальный прямой выпад
            case "katana_hiogi" -> switch (hitIdx % 3) {
                case 0 -> new StrikeStep(
                        CharacterPose.degFull(10, -20, 20, -24, 4, 28, -24, 26, -36, 22, -14, -28, 6, 4, 28, -6, -4, 24, 14, -0.04f),
                        CharacterPose.degFull(-12, 22, -4, 26, -4, -152, -20, -28, 32, -18, -24, 28, 6, 4, -28, -6, -4, -26, 4, 0.06f),
                        true, false, 24, -26
                );
                case 1 -> new StrikeStep(
                        CharacterPose.degFull(-12, 22, -4, 26, -4, -154, -20, -28, -38, 22, -14, 26, 6, 4, -26, -6, -4, -26, 4, 0.06f),
                        CharacterPose.degFull(12, -22, 22, -28, 4, -22, 34, -42, 36, -20, -26, -30, 6, 4, 30, -6, -4, 28, 20, -0.02f),
                        true, false, -26, 28
                );
                default -> new StrikeStep(
                        CharacterPose.degFull(4, 18, 16, 24, 0, -46, 12, 12, -36, 20, -14, -28, 6, 4, 28, -6, -4, -24, 14, -0.04f),
                        CharacterPose.degFull(0, -14, 24, -20, 0, -92, -8, 0, 42, -18, -28, 34, 6, 4, -34, -6, -4, 18, 24, 0.04f),
                        true, false, -24, 18
                );
            };

            // Iai: высший приём иайдо — молниеносный выхват и рассечение из ножен
            case "katana_iai" -> new StrikeStep(
                    CharacterPose.degFull(-6, -24, 10, 32, -4, -144, -26, -36, -38, 24, -14, -28, 6, 4, 30, -6, -4, -34, 8, -0.04f),
                    CharacterPose.degFull(10, 26, 20, -36, 6, -28, -46, 52, 34, -16, -28, 34, 6, 4, -32, -6, -4, 38, 22, 0.04f),
                    true, false, -34, 38
            );

            // === CURVED SWORD SWEEPING REAP (Legacy fallback) ===
            case "curved_reap" -> new StrikeStep(
                    CharacterPose.deg(4, 24, 10, -24, 0, -82, -52, 62, -28, 22, -18, -24, 6, 22, -6, -28, 10, 0.0f),
                    CharacterPose.deg(-4, -24, 10, 26, 0, -94, 54, -58, 30, -20, -26, 26, 6, -24, -6, 32, 12, 0.06f),
                    true, false, -28, 32
            );

            // === HEAVY GREATSWORD OVERHEAD SLAM (Legacy fallback) ===
            case "greatsword_cleave" -> new StrikeStep(
                    CharacterPose.deg(-18, 0, -12, -8, 0, -174, 14, 8, -168, -20, -8, -26, 8, 22, -8, -8, -8, 0.24f),
                    CharacterPose.deg(16, 0, 22, 8, 0, -10, 22, -12, -14, -22, 12, 34, 8, -32, -8, 8, 18, 0.0f),
                    true, false, -8, 8
            );

            // === RAPIER LINEAR / FLASHING PENETRATOR (Poised Asuna-style linear fencing lunge!) ===
            case "rapier_thrust" -> new StrikeStep(
                    CharacterPose.deg(0, 18, 6, -14, 0, -54, -12, 10, 24, -10, -26, -16, 4, 20, -6, -18, 6, 0.0f),
                    CharacterPose.deg(0, 18, 12, -14, 0, -92, 10, 0, 36, -14, -34, -32, 4, 34, -6, -18, 14, 0.02f),
                    true, false, -18, -18
            );

            // === RAPIER MULTI-THRUST FLURRY (Parallel Sting, Triangular, Star Splash, Neutron, Crucifixion) ===
            case "rapier_flurry" -> buildRapierFlurryStep(hitIdx, isFinal);

            // === DAGGER ASSASSIN STING (Rapid Bite, Armor Piercer) ===
            case "dagger_sting" -> new StrikeStep(
                    CharacterPose.deg(8, 18, 16, -18, 0, -38, -22, 20, -28, 18, -20, -28, 6, 26, -6, -18, 14, -0.06f),
                    CharacterPose.deg(4, -20, 16, 22, 0, -108, 38, -28, 34, -18, -26, 30, 6, -28, -6, 22, 14, 0.04f),
                    true, false, -18, 22
            );

            // === MARTIAL ARTS PUNCHES & SPINNING KICK RUSH ===
            case "martial_combo" -> buildMartialArtsStep(hitIdx, isFinal);

            // === KATANA IAIJUTSU QUICK-DRAW SLASH (Tsujikaze, Gengetsu, Ukifune) ===
            case "katana_draw" -> new StrikeStep(
                    CharacterPose.deg(6, 28, 8, -12, 0, -32, 38, 10, -28, -14, -10, -22, 5, 24, -5, -22, 12, -0.06f),
                    CharacterPose.deg(-4, -28, 6, 12, 0, -88, -44, 48, 28, -12, -24, 26, 5, -24, -5, 24, 12, 0.04f),
                    true, false, -22, 24
            );

            // === KATANA HIOUGI (Колесо смерти — 360° Vertical-Diagonal Wheel Cut) ===
            case "katana_wheel" -> new StrikeStep(
                    CharacterPose.deg(-8, -22, 16, -28, -10, -148, -32, 36, -42, 24, -22, -28, 8, 28, -8, -24, 14, 0.10f),
                    CharacterPose.deg(8, 24, 18, 30, 10, -22, 48, -44, 36, -22, -28, 32, 8, -30, -8, 360, 16, 0.22f),
                    true, false, -24, 360
            );

            // === KATANA ZETSU KUU (Абсолютная пустота — Deep Iaido Focus -> Instant Space-Tear) ===
            case "katana_void" -> new StrikeStep(
                    CharacterPose.deg(10, 34, 16, -20, 0, -26, 46, 12, -32, -16, -12, -30, 6, 32, -6, -28, 16, -0.10f),
                    CharacterPose.deg(-6, -34, 8, 22, 0, -92, -56, 58, 34, -14, -28, 34, 6, -32, -6, 32, 16, 0.06f),
                    true, false, -28, 32
            );

            default -> buildSingleBladeComboStep(hitIdx, totalHits, isFinal);
        };
    }

    /** 4-hit Vertical Square combo: down-left -> diagonal up -> down-right -> crossing finisher. */
    private static StrikeStep buildVerticalSquareStep(int hitIdx, boolean isFinal) {
        return switch (hitIdx % 4) {
            case 0 -> new StrikeStep(
                    CharacterPose.deg(-16, -24, -8, -26, 0, -172, -26, 24, -44, 24, -20, -28, 6, 26, -6, -24, 4, 0.16f),
                    CharacterPose.deg(14, -18, 24, -20, 4, -14, -24, 20, 34, -18, -22, 28, 6, -26, -6, -18, 18, 0.0f),
                    true, false, -24, -18
            );
            case 1 -> new StrikeStep(
                    CharacterPose.deg(14, -18, 24, -20, 4, 24, -22, 20, 30, -18, -22, 26, 6, -24, -6, -18, 16, 0.0f),
                    CharacterPose.deg(-18, 26, -10, 28, -4, -172, 28, -24, 34, -20, -24, -26, 6, 28, -6, 26, -6, 0.24f),
                    true, false, -18, 26
            );
            case 2 -> new StrikeStep(
                    CharacterPose.deg(-18, 26, -10, 28, -4, -172, 28, -24, -42, 24, -20, -26, 6, 28, -6, 26, -4, 0.22f),
                    CharacterPose.deg(16, 22, 26, 26, 6, -12, 30, -26, 36, -20, -24, 30, 6, -28, -6, 22, 20, 0.0f),
                    true, false, 26, 22
            );
            default -> new StrikeStep(
                    CharacterPose.deg(8, 36, 18, 42, 6, -90, 68, -66, 32, -22, -28, 28, 8, -28, -8, 40, 16, isFinal ? 0.18f : 0.08f),
                    CharacterPose.deg(-10, -40, 22, -46, -8, -106, -72, 74, -36, 26, -24, -32, 8, 32, -8, -44, 20, 0.0f),
                    true, false, 40, -44
            );
        };
    }

    /**
     * Authentic Kirito Starburst Stream (16 hits — exact VK article choreography):
     *   - 0:    Right sword horizontal L -> R sweep
     *   - 1:    Left sword immediate horizontal R -> L counter
     *   - 2..3: Leap & spin twice slashing L -> R with BOTH swords
     *   - 4..5: Land facing target: Downward X-cut -> Upward X-cut
     *   - 6..7: Leap into diverging diagonals from same start point (L upper->lower-left, R lower->upper-right)
     *   - 8:    Grip-switch heavy overhead twin strike top-to-bottom
     *   - 9:    Low rolling 360-deg cleave maneuver
     *   - 10..11: Two consecutive X-cuts (downward X -> upward X)
     *   - 12:   Right sword diagonal slash
     *   - 13:   Spin LEFT & whip momentum into horizontal R -> L left-sword slash
     *   - 14:   High-speed rising launch (with right-sword push-out)
     *   - 15:   Final strong downward plunge/thrust with left sword (Dark Repulser)!
     */
    private static StrikeStep buildStarburstStreamStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            // 15: Strong downward plunging thrust with left sword (Dark Repulser) from airborne peak
            return new StrikeStep(
                    CharacterPose.deg(-12, 0, 6, 18, 0, -148, -22, -24, -124, 14, 10, -30, 10, 30, -10, -360, 4, 0.36f),
                    CharacterPose.deg(14, -6, 28, -22, 0, 38, -20, 24, -52, 0, -6, 42, 10, -40, -10, -360, 28, -0.08f),
                    false, true, -360, -360
            );
        }
        return switch (hitIdx) {
            // 0: Right sword horizontal slash (L -> R)
            case 0 -> new StrikeStep(
                    CharacterPose.deg(0, 30, 16, -30, 0, -48, -38, -22, -44, 22, -20, 28, 8, -28, -8, 44, 14, 0.02f),
                    CharacterPose.deg(0, -30, 18, 34, 0, -20, 44, 56, -42, 18, -22, -30, 8, 28, -8, -46, 16, 0.04f),
                    true, false, 44, -46
            );
            // 1: Left sword immediate horizontal slash (R -> L)
            case 1 -> new StrikeStep(
                    CharacterPose.deg(0, -30, 16, 34, 0, -36, 26, 28, -48, 38, 22, -28, 8, 28, -8, -44, 14, 0.02f),
                    CharacterPose.deg(0, 30, 18, -34, 0, -46, -24, 22, -22, -40, -64, 30, 8, -28, -8, 44, 16, 0.04f),
                    false, true, -44, 44
            );
            // 2..3: Leap & spin L -> R slashing twice with BOTH swords
            case 2 -> new StrikeStep(
                    CharacterPose.deg(-4, 24, 16, -28, 0, -24, 0, -44, -22, 0, -82, 28, 10, -28, -10, 44, 14, 0.14f),
                    CharacterPose.deg(-4, 0, 18, 0, 0, -20, 24, 82, -20, 24, -82, -28, 10, 28, -10, -140, 16, 0.24f),
                    true, true, 44, -140
            );
            case 3 -> new StrikeStep(
                    CharacterPose.deg(-4, 0, 18, 0, 0, -20, 24, 82, -20, 24, -82, -28, 10, 28, -10, -140, 16, 0.24f),
                    CharacterPose.deg(4, -22, 18, 28, 0, -22, 0, 80, -22, 0, -80, 28, 10, -28, -10, -360, 16, 0.08f),
                    true, true, -140, -360
            );
            // 4: Land facing target -> Downward X-cut (top-to-bottom)
            case 4 -> new StrikeStep(
                    CharacterPose.deg(-8, 0, 10, 0, 0, -112, -26, 28, -112, 26, -28, -28, 8, 28, -8, -360, 8, 0.06f),
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, 32, 8, -30, -8, -360, 20, 0.02f),
                    true, true, -360, -360
            );
            // 5: Upward X-cut (bottom-to-top)
            case 5 -> new StrikeStep(
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, 30, 8, -30, -8, -360, 20, 0.0f),
                    CharacterPose.deg(-12, 0, 6, 0, 0, -114, -24, 26, -114, 24, -26, -28, 8, 28, -8, -360, 6, 0.10f),
                    true, true, -360, -360
            );
            // 6..7: Leap & diverge from same center point: L upper->lower-left, R lower->upper-right
            case 6 -> new StrikeStep(
                    CharacterPose.deg(-6, 16, 12, -20, -4, -36, -32, -26, -110, -28, 18, -28, 8, 28, -8, -340, 10, 0.10f),
                    CharacterPose.deg(8, 26, 22, -28, 6, -34, -34, -28, -24, -36, -54, 30, 8, -28, -8, -320, 18, 0.14f),
                    false, true, -340, -320
            );
            case 7 -> new StrikeStep(
                    CharacterPose.deg(6, -18, 16, -24, 6, -34, -34, -28, -34, -32, -44, 28, 8, -28, -8, -320, 14, 0.12f),
                    CharacterPose.deg(-10, -24, -2, 32, -6, -118, 32, -34, -38, -24, -36, -30, 8, 28, -8, -388, 4, 0.16f),
                    true, false, -320, -388
            );
            // 8: Grip-switch heavy twin overhead strike (top-to-bottom)
            case 8 -> new StrikeStep(
                    CharacterPose.deg(-16, 0, -12, 6, 0, -160, -14, 8, -158, 14, -8, -28, 8, 28, -8, -360, -4, 0.12f),
                    CharacterPose.deg(14, 0, 28, -6, 0, -14, 16, 16, -16, -16, -16, 34, 8, -32, -8, -360, 24, 0.0f),
                    true, true, -360, -360
            );
            // 9: Rolling-like 360-deg forward maneuver while slashing
            case 9 -> new StrikeStep(
                    CharacterPose.deg(12, 20, 34, -24, 0, -24, 0, 82, -24, 0, -82, -34, 10, 34, -10, -360, 46, -0.10f),
                    CharacterPose.deg(10, -20, 30, 24, 0, -22, 0, 80, -22, 0, -80, 34, 10, -34, -10, -720, 36, 0.06f),
                    true, true, -360, -720
            );
            // 10..11: Two more X-cuts (downward X -> upward X)
            case 10 -> new StrikeStep(
                    CharacterPose.deg(-6, 0, 12, 0, 0, -112, -26, 28, -112, 26, -28, -28, 8, 28, -8, -720, 10, 0.04f),
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, 32, 8, -30, -8, -720, 20, 0.02f),
                    true, true, -720, -720
            );
            case 11 -> new StrikeStep(
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, 30, 8, -30, -8, -720, 20, 0.0f),
                    CharacterPose.deg(-10, 0, 8, 0, 0, -114, -24, 26, -114, 24, -26, -28, 8, 28, -8, -720, 8, 0.08f),
                    true, true, -720, -720
            );
            // 12: Diagonal slash with right sword
            case 12 -> new StrikeStep(
                    CharacterPose.deg(-8, -22, 12, 24, -4, -126, 24, -36, -42, 24, -22, -28, 10, 28, -10, -744, 12, 0.04f),
                    CharacterPose.deg(8, 24, 22, -26, 4, -28, -32, -34, -40, 28, 18, 30, 10, -28, -10, -700, 18, 0.04f),
                    true, false, -744, -700
            );
            // 13: Spin LEFT (-700 -> -360, +340 deg CCW) -> whip momentum into horizontal R -> L left-sword slash
            case 13 -> new StrikeStep(
                    CharacterPose.deg(0, -28, 16, 32, 0, -44, 18, 24, -22, 34, 32, -28, 10, 28, -10, -700, 16, 0.06f),
                    CharacterPose.deg(0, 28, 18, -32, 0, -46, -22, 22, -22, -36, -78, 30, 10, -28, -10, -360, 18, 0.06f),
                    false, true, -700, -360
            );
            // 14: High-speed twin rising launch & right-sword thrust out before final left plunge
            default -> new StrikeStep(
                    CharacterPose.deg(12, 0, 22, 0, 0, -32, 34, 46, -32, -34, -46, -30, 10, 30, -10, -360, 16, 0.04f),
                    CharacterPose.deg(-18, 0, -10, 0, 0, -104, -10, -6, -152, 20, 22, 26, 8, -26, -8, -360, -4, 0.36f),
                    true, true, -360, -360
            );
        };
    }

    /**
     * Authentic Kirito The Eclipse (27 hits across 5 anime waves):
     *   - Wave 1 (0..4): Surrounding alternating R/L entry
     *   - Wave 2 (5..12): 8-hit omnidirectional flurry
     *   - Wave 3 (13..18): 3 twin fractures (converging X, diverging X, double vertical)
     *   - Wave 4 (19..24): 720-degree rising twin spiral
     *   - Wave 5 (25..26): Crushing twin crescent -> Final Eclipse piercing cleave!
     */
    private static StrikeStep buildTheEclipseStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(-14, 0, -6, 0, 0, -118, -26, 28, -118, 26, -28, -34, 12, 34, -12, 720, -4, 0.24f),
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 48, -32, -34, -48, 38, 12, -38, -12, 720, 22, 0.02f),
                    true, true, 720, 720
            );
        }
        if (hitIdx <= 4) {
            boolean right = (hitIdx % 2 == 0);
            return right
                    ? new StrikeStep(
                            CharacterPose.deg(0, -34, 18, 38, 0, -20, 0, 82, -50, 26, -20, -26, 10, 26, -10, -42, 16, 0.04f),
                            CharacterPose.deg(0, 34, 20, -38, 0, -24, 0, 74, -44, 18, -24, 28, 10, -28, -10, 46, 18, 0.06f),
                            true, false, -42, 46)
                    : new StrikeStep(
                            CharacterPose.deg(0, 34, 18, -38, 0, -44, -18, 24, -20, 0, -82, 26, 10, -26, -10, 42, 16, 0.04f),
                            CharacterPose.deg(0, -34, 20, 38, 0, -50, -26, 20, -24, 0, -74, -28, 10, 28, -10, -46, 18, 0.06f),
                            false, true, 42, -46);
        }
        if (hitIdx <= 12) {
            return buildDualBladesFlurryStep(hitIdx - 5, 27, false);
        }
        if (hitIdx == 13 || hitIdx == 14) {
            return new StrikeStep(
                    CharacterPose.deg(-4, 0, 12, 0, 0, -112, -26, 28, -112, 26, -28, -30, 10, 30, -10, 0, 12, 0.06f),
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, 34, 10, -32, -10, 0, 22, 0.04f),
                    true, true, 0, 0
            );
        }
        if (hitIdx == 15 || hitIdx == 16) {
            return new StrikeStep(
                    CharacterPose.deg(10, 0, 24, 0, 0, -32, 34, 46, -32, -34, -46, -30, 10, 30, -10, 0, 20, 0.04f),
                    CharacterPose.deg(-8, 0, 8, 0, 0, -114, -24, 26, -114, 24, -26, 32, 10, -30, -10, 0, 10, 0.12f),
                    true, true, 0, 0
            );
        }
        if (hitIdx == 17 || hitIdx == 18) {
            return new StrikeStep(
                    CharacterPose.deg(-20, 0, -12, 0, 0, -172, -16, -20, -172, 16, 20, -32, 10, 32, -10, 0, -8, 0.24f),
                    CharacterPose.deg(18, 0, 32, 0, 0, -16, -30, 34, -16, 30, -34, 36, 10, -34, -10, 0, 26, 0.02f),
                    true, true, 0, 0
            );
        }
        if (hitIdx <= 24) {
            float spinStart = (hitIdx - 19) * 120.0f;
            float spinEnd = spinStart + 120.0f;
            float lift = 0.08f + (hitIdx - 19) * 0.055f;
            return new StrikeStep(
                    CharacterPose.deg(-6, -20, 16, 24, 0, -22, 0, 82, -22, 0, -82, -26, 12, 26, -12, spinStart, 14, lift),
                    CharacterPose.deg(-6, 20, 16, -24, 0, -22, 0, 82, -22, 0, -82, 26, 12, -26, -12, spinEnd, 16, lift + 0.04f),
                    true, true, spinStart, spinEnd
            );
        }
        // Hit 25 (index 25 = 26th hit): heavy twin downward crescent slam on landing
        return new StrikeStep(
                CharacterPose.deg(-18, 0, -10, 0, 0, -168, -22, -28, -168, 22, 28, -32, 10, 32, -10, 720, -6, 0.28f),
                CharacterPose.deg(16, 0, 30, 0, 0, -24, -44, 50, -24, 44, -50, 38, 10, -36, -10, 720, 24, 0.0f),
                true, true, 720, 720
        );
    }

    private static StrikeStep buildNovaAscensionStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(12, 0, 22, 0, 0, -24, -38, 46, -24, 38, -46, -30, 10, 30, -10, 0, 16, 0.34f),
                    CharacterPose.deg(-20, 0, -10, 0, 0, -162, -24, -30, -162, 24, 30, 26, 8, -26, -8, 0, -8, 0.48f),
                    true, true, 0, 0
            );
        }
        float lift = 0.04f + hitIdx * 0.075f;
        boolean right = (hitIdx % 2 == 0);
        return right
                ? new StrikeStep(
                        CharacterPose.deg(10, -20, 20, -26, 6, -24, -42, 48, -44, 24, -24, -28, 8, 28, -8, 24, 14, lift - 0.06f),
                        CharacterPose.deg(-16, 24, -4, 30, -6, -152, -22, -30, -94, -24, 28, 26, 8, -26, -8, -26, -4, lift + 0.06f),
                        true, false, 24, -26)
                : new StrikeStep(
                        CharacterPose.deg(10, 20, 20, 26, -6, -44, -24, 24, -24, 42, -48, 28, 8, -28, -8, -24, 14, lift - 0.06f),
                        CharacterPose.deg(-16, -24, -4, -30, 6, -94, 24, -28, -152, 22, 30, -26, 8, 26, -8, 26, -4, lift + 0.06f),
                        false, true, -24, 26);
    }

    private static StrikeStep buildTempestDanceStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(0, -28, 18, 32, 0, -22, 0, 82, -22, 0, -82, -30, 12, 30, -12, 720, 18, 0.16f),
                    CharacterPose.deg(10, 28, 24, -32, 0, -24, 0, 78, -24, 0, -78, 32, 12, -32, -12, 1080, 22, 0.08f),
                    true, true, 720, 1080
            );
        }
        float spinStart = hitIdx * 105.0f;
        float spinEnd = spinStart + 105.0f;
        return switch (hitIdx % 4) {
            case 0 -> new StrikeStep(
                    CharacterPose.deg(-4, -28, 16, 32, -4, -142, -26, -36, -48, 28, -24, -28, 10, 28, -10, spinStart, 14, 0.08f),
                    CharacterPose.deg(6, 28, 18, -32, 4, -26, -44, 52, -92, 26, -28, 30, 10, -28, -10, spinEnd, 18, 0.12f),
                    true, false, spinStart, spinEnd
            );
            case 1 -> new StrikeStep(
                    CharacterPose.deg(-4, 28, 16, -32, 4, -48, -28, 24, -142, 26, 36, 28, 10, -28, -10, spinStart, 14, 0.10f),
                    CharacterPose.deg(6, -28, 18, 32, -4, -92, -26, 28, -26, 44, -52, -30, 10, 28, -10, spinEnd, 18, 0.14f),
                    false, true, spinStart, spinEnd
            );
            case 2 -> new StrikeStep(
                    CharacterPose.deg(0, -24, 18, 28, 0, -20, 0, 82, -20, 0, -82, -28, 12, 28, -12, spinStart, 16, 0.12f),
                    CharacterPose.deg(0, 24, 18, -28, 0, -22, 0, 80, -22, 0, -80, 28, 12, -28, -12, spinEnd, 18, 0.18f),
                    true, true, spinStart, spinEnd
            );
            default -> new StrikeStep(
                    CharacterPose.deg(-4, 0, 12, 0, 0, -142, -24, -36, -142, 24, 36, 28, 10, -28, -10, spinStart, 12, 0.12f),
                    CharacterPose.deg(8, 0, 24, 0, 0, -28, -42, 48, -28, 42, -48, -28, 10, 28, -10, spinEnd, 20, 0.14f),
                    true, true, spinStart, spinEnd
            );
        };
    }

    private static StrikeStep buildFinalBurstStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(-20, 0, -12, 0, 0, -168, -26, -34, -168, 26, 34, -34, 10, 34, -10, 0, -10, 0.44f),
                    CharacterPose.deg(18, 0, 34, 0, 0, -24, -44, 52, -24, 44, -52, 42, 10, -38, -10, 0, 28, 0.0f),
                    true, true, 0, 0
            );
        }
        return switch (hitIdx) {
            case 0 -> new StrikeStep(
                    CharacterPose.deg(0, -34, 16, 38, 0, -20, 0, 82, -52, 26, -20, -26, 10, 26, -10, -46, 16, 0.04f),
                    CharacterPose.deg(0, 34, 18, -38, 0, -24, 0, 74, -44, 18, -24, 28, 10, -28, -10, 50, 18, 0.06f),
                    true, false, -46, 50
            );
            case 1 -> new StrikeStep(
                    CharacterPose.deg(0, 34, 16, -38, 0, -44, -18, 24, -20, 0, -82, 26, 10, -26, -10, 46, 16, 0.04f),
                    CharacterPose.deg(0, -34, 18, 38, 0, -48, -26, 20, -24, 0, -74, -28, 10, 28, -10, -50, 18, 0.06f),
                    false, true, 46, -50
            );
            default -> new StrikeStep(
                    CharacterPose.deg(12, 0, 22, 0, 0, -24, -38, 46, -24, 38, -46, -32, 10, 32, -10, 0, 16, 0.04f),
                    CharacterPose.deg(-18, 0, -10, 0, 0, -158, -24, -30, -158, 24, 30, 24, 8, -26, -8, 0, -8, 0.36f),
                    true, true, 0, 0
            );
        };
    }

    /**
     * Authentic Kirito Dual Blades choreography fallback:
     * Rapid alternating right/left diagonal & horizontal cuts, mid-combo 360-degree twin spins,
     * and an iconic leaping Twin-X Cross Finisher on the final strike!
     */
    private static StrikeStep buildDualBladesFlurryStep(int hitIdx, int totalHits, boolean isFinal) {
        if (isFinal) {
            // Iconic Kirito leaping Twin-X Cross Cleave finisher!
            return new StrikeStep(
                    CharacterPose.deg(-14, 0, -8, 0, 0, -118, -26, 28, -118, 26, -28, -34, 10, 34, -10, 0, -10, 0.46f),
                    CharacterPose.deg(18, 0, 34, 0, 0, -32, 34, 48, -32, -34, -48, 40, 10, -38, -10, 0, 28, 0.0f),
                    true, true, 0, 0
            );
        }

        int pattern = hitIdx % 6;
        return switch (pattern) {
            // 0: Right hand high-to-low diagonal slash (left blade coiled at hip)
            case 0 -> new StrikeStep(
                    CharacterPose.deg(-8, -28, 16, 34, -4, -148, -26, -36, -38, 24, -22, -28, 8, 28, -8, -36, 14, 0.04f),
                    CharacterPose.deg(8, 30, 20, -36, 6, -26, -46, 52, -48, 20, -26, 30, 8, -28, -8, 38, 18, 0.06f),
                    true, false, -36, 38
            );
            // 1: Left hand counter high-to-low diagonal slash (right blade retracted low)
            case 1 -> new StrikeStep(
                    CharacterPose.deg(-8, 28, 16, -34, 4, -38, -24, 22, -148, 26, 36, 28, 8, -28, -8, 36, 14, 0.04f),
                    CharacterPose.deg(8, -30, 20, 36, -6, -48, -20, 26, -26, 46, -52, -30, 8, 28, -8, -38, 18, 0.06f),
                    false, true, 36, -38
            );
            // 2: Right hand blazing horizontal rip
            case 2 -> new StrikeStep(
                    CharacterPose.deg(0, -34, 18, 38, 0, -20, 0, 82, -52, 26, -20, -26, 10, 26, -10, -48, 16, 0.05f),
                    CharacterPose.deg(0, 34, 18, -38, 0, -24, 0, 74, -44, 18, -24, 28, 10, -28, -10, 52, 18, 0.06f),
                    true, false, -48, 52
            );
            // 3: Left hand rising diagonal cut
            case 3 -> new StrikeStep(
                    CharacterPose.deg(10, 22, 20, -28, 6, -44, -24, 24, -24, 42, -48, 30, 8, -30, -8, 30, 16, -0.04f),
                    CharacterPose.deg(-14, -24, -6, 30, -6, -94, 24, -28, -152, 22, 30, -28, 8, 30, -8, -32, -2, 0.18f),
                    false, true, 30, -32
            );
            // 4: Twin 360-degree Cyclone Spin Slash (BOTH blades blazing!)
            case 4 -> new StrikeStep(
                    CharacterPose.deg(0, -24, 18, 28, 0, -22, 0, 82, -22, 0, -82, -28, 12, 28, -12, 0, 16, 0.14f),
                    CharacterPose.deg(0, 24, 18, -28, 0, -22, 0, 82, -22, 0, -82, 28, 12, -28, -12, 360, 18, 0.18f),
                    true, true, 0, 360
            );
            // 5: Twin X-Slash
            default -> new StrikeStep(
                    CharacterPose.deg(-4, 0, 12, 0, 0, -142, -26, -38, -142, 26, 38, -30, 10, 30, -10, 0, 12, 0.06f),
                    CharacterPose.deg(10, 0, 24, 0, 0, -28, -42, 48, -28, 42, -48, 32, 10, -32, -10, 0, 22, 0.06f),
                    true, true, 0, 0
            );
        };
    }

    /**
     * 4-hit Horizontal Square (Горизонтальный квадрат):
     *   1) Draw back right -> horizontal slash right-to-left
     *   2) Backhand horizontal slash left-to-right
     *   3) Clockwise 360-deg spin in low crouched stance -> 3rd horizontal slash left-to-right
     *   4) Lunging horizontal finish right-to-left at upper-chest height, drawing a glowing square of light.
     */
    private static StrikeStep buildSquareComboStep(int hitIdx, boolean isFinal) {
        return switch (hitIdx % 4) {
            case 0 -> new StrikeStep(
                    CharacterPose.deg(2, -32, 12, 36, -4, -18, 0, 84, -44, 24, -18, -26, 8, 28, -8, -58, 12, 0.0f),
                    CharacterPose.deg(2, 34, 16, -36, 4, -26, 0, 74, 34, -22, -28, 28, 8, -28, -8, 54, 16, 0.02f),
                    true, false, -58, 54
            );
            case 1 -> new StrikeStep(
                    CharacterPose.deg(4, 34, 16, -36, 4, -14, 0, 66, 30, -20, -24, 28, 8, -28, -8, 54, 14, -0.04f),
                    CharacterPose.deg(4, -34, 20, 38, -6, -16, 0, 86, -40, 26, -22, -30, 8, 30, -8, -54, 18, -0.06f),
                    true, false, 54, -54
            );
            case 2 -> new StrikeStep(
                    CharacterPose.deg(6, -24, 22, 24, -6, -20, 0, 74, -48, 30, -24, -34, 10, 34, -10, -54, 20, -0.14f),
                    CharacterPose.deg(4, -28, 22, 36, -6, -18, 0, 84, -42, 28, -24, 32, 10, -32, -10, -408, 22, -0.14f),
                    true, false, -54, -408
            );
            default -> new StrikeStep(
                    CharacterPose.deg(2, -30, 16, 36, -4, -32, 0, 84, -44, 26, -20, -30, 8, 30, -8, -408, 16, isFinal ? -0.02f : 0.0f),
                    CharacterPose.deg(0, 36, 20, -38, 6, -42, 0, 76, 38, -24, -30, 38, 8, -36, -8, -298, 22, 0.04f),
                    true, false, -408, -298
            );
        };
    }

    /** Multi-hit single-blade SAO combos (3/7/8/10 hits: Sharp Nail, Deadly Sins, Howling Octave, Nova Ascension). */
    private static StrikeStep buildSingleBladeComboStep(int hitIdx, int totalHits, boolean isFinal) {
        int completedSpins = (hitIdx / 5) + ((hitIdx % 5 >= 4) ? 1 : 0);
        float spinBase = completedSpins * 360.0f;
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(-22, -10, -16, -16, 0, -178, -14, 18, -135, 24, -18, -34, 8, 30, -8, spinBase, -12, 0.44f),
                    CharacterPose.deg(18, 24, 34, 34, 8, -8, 48, -42, 44, -26, -32, 40, 8, -36, -8, spinBase + 32f, 28, 0.0f),
                    true, false, spinBase, spinBase + 32f
            );
        }
        return switch (hitIdx % 5) {
            case 0 -> new StrikeStep(
                    CharacterPose.deg(-8, -34, 14, -40, -6, -154, -42, 48, -34, 26, -20, -28, 8, 26, -8, spinBase - 36f, 12, 0.04f),
                    CharacterPose.deg(10, 38, 22, 46, 8, -16, 62, -52, 38, -24, -30, 32, 8, -30, -8, spinBase + 42f, 18, 0.06f),
                    true, false, spinBase - 36f, spinBase + 42f
            );
            case 1 -> new StrikeStep(
                    CharacterPose.deg(8, 38, 18, 44, 6, -22, 62, -54, 34, -22, -28, 30, 8, -28, -8, spinBase + 40f, 16, 0.04f),
                    CharacterPose.deg(-12, -38, 12, -46, -8, -142, -58, 66, -38, 30, -24, -28, 8, 30, -8, spinBase - 44f, 14, 0.12f),
                    true, false, spinBase + 40f, spinBase - 44f
            );
            case 2 -> new StrikeStep(
                    CharacterPose.deg(0, -46, 18, -52, 0, -90, -78, 84, -30, 28, -24, -28, 10, 28, -10, spinBase - 52f, 16, 0.06f),
                    CharacterPose.deg(0, 48, 20, 56, 0, -86, 78, -78, 38, -28, -34, 32, 10, -30, -10, spinBase + 56f, 18, 0.08f),
                    true, false, spinBase - 52f, spinBase + 56f
            );
            case 3 -> new StrikeStep(
                    CharacterPose.deg(4, -28, 18, -34, 0, -90, -58, 80, -34, 28, -24, -28, 10, 28, -10, spinBase, 16, 0.14f),
                    CharacterPose.deg(4, 30, 18, 36, 0, -86, 66, -74, 34, -26, -32, 30, 10, -28, -10, spinBase + 360f, 18, 0.20f),
                    true, false, spinBase, spinBase + 360f
            );
            default -> new StrikeStep(
                    CharacterPose.deg(14, -18, 26, -26, 6, 38, -20, 24, -22, 18, -18, -34, 8, 32, -8, spinBase - 22f, 20, -0.06f),
                    CharacterPose.deg(-20, 18, -12, 24, -6, -172, 24, -20, 34, -22, -28, 28, 6, -30, -6, spinBase + 22f, -8, 0.34f),
                    true, false, spinBase - 22f, spinBase + 22f
            );
        };
    }

    private static StrikeStep buildQuadruplePainStep(int hitIdx, boolean isFinal) {
        // 4 точных выпада крестом вперёд: верх-лево -> верх-право -> низ-лево -> финальный центр
        float pitch = switch (hitIdx % 4) {
            case 0, 1 -> -94f;
            case 2 -> -80f;
            default -> -88f;
        };
        float yaw = switch (hitIdx % 4) {
            case 0, 2 -> 6f;
            case 1 -> -6f;
            default -> 0f;
        };
        float roll = switch (hitIdx % 4) {
            case 0, 2 -> 14f;
            case 1 -> -4f;
            default -> 6f;
        };
        float lunge = isFinal ? 16f : 11f;
        return new StrikeStep(
                CharacterPose.deg(0, 16, 6, -40, 0, -54, 4, 8, 30, -4, -24, -22, 4, 24, -30, 0, 8, 0.0f),
                CharacterPose.deg(-1, 12, lunge, -38, 0, pitch, yaw, roll, 36, -8, -32, -32, 4, 32, -32, 6, lunge, isFinal ? 0.03f : 0.01f),
                true, false, 0, 6
        );
    }

    /**
     * Star Splash (Звёздный всплеск) — по en.namu.wiki все 8 ударов — стремительные уколы рапирой строго вперёд!
     *   0..2: 3 быстрых укола в грудь (лево / центр / право)
     *   3..4: 2 быстрых укола в нижнюю зону
     *   5..6: 2 диагональных укола по верхним точкам звезды
     *   7:    финальный мощный пробивающий выпад в центр!
     */
    private static StrikeStep buildStarSplashStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(2, 16, 12, -42, 0, -48, 4, 8, 34, -4, -28, -28, 4, 28, -32, 0, 14, 0.04f),
                    CharacterPose.deg(2, 12, 22, -36, 0, -88, 0, 6, 44, -10, -38, -42, 4, 42, -36, 6, 26, -0.04f),
                    true, false, 0, 6
            );
        }
        return switch (hitIdx) {
            // 0..2: 3 rapid chest thrusts forward
            case 0, 1, 2 -> {
                float chestYaw = switch (hitIdx) {
                    case 0 -> 8f;
                    case 1 -> 0f;
                    default -> -8f;
                };
                float chestRoll = switch (hitIdx) {
                    case 0 -> 14f;
                    case 1 -> 4f;
                    default -> -6f;
                };
                yield new StrikeStep(
                        CharacterPose.deg(0, 16, 8, -40, 0, -52, 4, 8, 30, -4, -26, -24, 4, 24, -30, 0, 9, 0.0f),
                        CharacterPose.deg(0, 12, 12, -38, 0, -88, chestYaw, chestRoll, 34, -8, -32, -30, 4, 30, -32, 6, 13, 0.01f),
                        true, false, 0, 6
                );
            }
            // 3..4: 2 rapid lower thrusts forward
            case 3, 4 -> {
                float legYaw = (hitIdx == 3) ? 7f : -7f;
                float legRoll = (hitIdx == 3) ? 12f : -4f;
                yield new StrikeStep(
                        CharacterPose.deg(4, 16, 12, -40, 0, -48, 4, 8, 30, -4, -26, -28, 4, 28, -32, 0, 14, -0.04f),
                        CharacterPose.deg(6, 12, 18, -38, 0, -76, legYaw, legRoll, 34, -8, -32, -34, 4, 34, -34, 6, 18, -0.06f),
                        true, false, 0, 6
                );
            }
            // 5..6: 2 high-speed upper-point forward thrusts
            default -> {
                float highYaw = (hitIdx == 5) ? 9f : -9f;
                float highRoll = (hitIdx == 5) ? 14f : -6f;
                yield new StrikeStep(
                        CharacterPose.deg(0, 14, 10, -40, 0, -50, 4, 8, 30, -4, -26, -26, 4, 26, -30, 0, 10, 0.0f),
                        CharacterPose.deg(-2, 12, 16, -36, 0, -94, highYaw, highRoll, 36, -8, -32, -32, 4, 32, -32, 6, 16, 0.04f),
                        true, false, 0, 6
                );
            }
        };
    }

    /**
     * Poised Asuna-style rapid needle-point rapier flurry (Star Splash, Triangular, Crucifixion, Neutron).
     * Holds a steady, graceful fencing silhouette while the right sword arm snaps precisely across
     * geometric star/cross points in front of the target without chaotic body twisting.
     */
    private static StrikeStep buildRapierFlurryStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(0, 18, 8, -14, 0, -56, -8, 8, 28, -12, -28, -24, 4, 26, -6, -18, 9, 0.0f),
                    CharacterPose.deg(0, 18, 14, -14, 0, -92, 10, 0, 38, -14, -36, -36, 4, 38, -6, -18, 16, 0.03f),
                    true, false, -18, -18
            );
        }

        // Geometric target pattern (upper-left, lower-right, upper-right, lower-left, high-center, low-center)
        float targetPitch = switch (hitIdx % 6) {
            case 0, 2 -> -98f;
            case 1, 3 -> -84f;
            case 4 -> -102f;
            default -> -82f;
        };
        float targetYaw = switch (hitIdx % 6) {
            case 0, 3 -> 16f;
            case 1, 2 -> 2f;
            default -> 9f;
        };

        return new StrikeStep(
                CharacterPose.deg(0, 18, 9, -14, 0, -60, 4, 6, 28, -12, -28, -24, 4, 26, -6, -18, 9, 0.0f),
                CharacterPose.deg(0, 18, 11, -14, 0, targetPitch, targetYaw, 0, 32, -12, -32, -28, 4, 30, -6, -18, 12, 0.01f),
                true, false, -18, -18
        );
    }

    /** Martial arts rapid punches + spinning high kick (Embracer, Flash Hit, Wild Dance, Meteor Break). */
    private static StrikeStep buildMartialArtsStep(int hitIdx, boolean isFinal) {
        if (isFinal) {
            return new StrikeStep(
                    CharacterPose.deg(-12, -26, 14, -36, -10, -70, 32, 34, -70, -32, -34, -98, 20, 28, -10, 0, 14, 0.34f),
                    CharacterPose.deg(12, 42, 28, 50, 0, -102, 14, 6, 48, -26, -40, 44, 8, -40, -8, 360, 26, 0.0f),
                    true, true, 0, 360
            );
        }
        boolean leftPunch = (hitIdx % 2 == 1);
        if (leftPunch) {
            return new StrikeStep(
                    CharacterPose.deg(4, 24, 18, 32, 0, -40, 20, 24, -32, -26, -24, 28, 6, -26, -6, 24, 16, 0.04f),
                    CharacterPose.deg(4, -36, 20, -44, 0, -26, 24, 28, -106, -18, -6, -34, 6, 34, -6, -36, 20, 0.08f),
                    false, true, 24, -36
            );
        }
        return new StrikeStep(
                CharacterPose.deg(4, -24, 18, -32, 0, -32, 26, 24, -40, -20, -24, -28, 6, 26, -6, -24, 16, 0.04f),
                CharacterPose.deg(4, 36, 20, 44, 0, -106, 18, 6, -26, -24, -28, 34, 6, -34, -6, 36, 20, 0.08f),
                true, false, -24, 36
        );
    }

    /** Dynamic anatomical elbow/knee/spine flexion held during SKILL_EXECUTION so attacks stay athletic, never stiff. */
    public static WeaponStanceRegistry.LimbBends resolveExecutionBends(
            @Nullable String animationId,
            @Nullable WeaponCategory category
    ) {
        if ("martial_suigetsu".equals(animationId)
                || "martial_moon_wheel".equals(animationId)
                || "martial_gengetsu".equals(animationId)) {
            return new WeaponStanceRegistry.LimbBends(4.0f, -38.0f, -44.0f, 14.0f, 22.0f);
        }
        if (category == WeaponCategory.MARTIAL_ARTS) {
            return new WeaponStanceRegistry.LimbBends(5.0f, -20.0f, -46.0f, 20.0f, 20.0f);
        }
        if (category == WeaponCategory.RAPIER) {
            return new WeaponStanceRegistry.LimbBends(3.0f, -12.0f, -36.0f, 22.0f, 12.0f);
        }
        if (category == WeaponCategory.DAGGER) {
            return new WeaponStanceRegistry.LimbBends(6.0f, -22.0f, -36.0f, 18.0f, 18.0f);
        }
        if (category == WeaponCategory.DUAL_BLADES) {
            return new WeaponStanceRegistry.LimbBends(6.0f, -16.0f, -16.0f, 18.0f, 18.0f);
        }
        if (category == WeaponCategory.TWO_HANDED_SWORD || category == WeaponCategory.TWO_HANDED_BATTLE_AXE) {
            return new WeaponStanceRegistry.LimbBends(5.0f, -14.0f, -18.0f, 18.0f, 18.0f);
        }
        return new WeaponStanceRegistry.LimbBends(4.0f, -14.0f, -28.0f, 16.0f, 16.0f);
    }

    private static CharacterPose createZanshinHoldPose(CharacterPose impact) {
        // Settle spin cleanly to nearest full turn (multiple of 360) so character faces forward naturally
        float snappedSpin = Math.round(impact.bodySpinDeg() / 360.0f) * 360.0f;
        float spinDelta = impact.bodySpinDeg() - snappedSpin;
        float relaxedSpin = snappedSpin + spinDelta * 0.65f;
        return new CharacterPose(
                impact.headX() * 0.85f, impact.headY() * 0.78f,
                impact.bodyX() * 0.88f, impact.bodyY() * 0.82f, impact.bodyZ() * 0.80f,
                impact.rightArmX() * 0.94f, impact.rightArmY() * 0.90f, impact.rightArmZ() * 0.88f,
                impact.leftArmX() * 0.92f, impact.leftArmY() * 0.88f, impact.leftArmZ() * 0.86f,
                impact.rightLegX() * 0.85f, impact.rightLegY() * 0.85f, impact.rightLegZ() * 0.85f,
                impact.leftLegX() * 0.85f, impact.leftLegY() * 0.85f, impact.leftLegZ() * 0.85f,
                relaxedSpin,
                impact.bodyLeanDeg() * 0.72f,
                0.0f
        );
    }

    private static CharacterPose addFollowThroughDrift(CharacterPose base, float factor) {
        return new CharacterPose(
                base.headX(), base.headY(),
                base.bodyX() + factor * 0.12f, base.bodyY(), base.bodyZ(),
                base.rightArmX() + factor * 0.18f, base.rightArmY() + factor * 0.12f, base.rightArmZ(),
                base.leftArmX() + factor * 0.14f, base.leftArmY() - factor * 0.12f, base.leftArmZ(),
                base.rightLegX(), base.rightLegY(), base.rightLegZ(),
                base.leftLegX(), base.leftLegY(), base.leftLegZ(),
                base.bodySpinDeg(),
                base.bodyLeanDeg(),
                base.verticalLift()
        );
    }
}
