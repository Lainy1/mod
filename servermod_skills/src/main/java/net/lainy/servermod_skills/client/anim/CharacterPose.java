package net.lainy.servermod_skills.client.anim;

import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/**
 * Full-body humanoid character pose (bone Euler rotations in radians plus
 * whole-body spin, forward lunge lean, and leap elevation) with SAO-style
 * snapping strike easing, easeInOutSine / cubic interpolation, and smooth recovery blending.
 *
 * Coordinate convention mapping (SAO Spec Section 1.3 -> Minecraft ModelPart):
 *   - Pitch (X): Spec (+) forward lean / backward leg, (-) forward arm/leg raise -> mcX = +specPitch
 *   - Yaw   (Y): Spec (+) turn left, (-) turn right -> mcY = -specYaw (because Minecraft +Y points down)
 *   - Roll  (Z): Spec (+) tilt right / abduct right, (-) tilt left / adduct -> mcZ = +specRoll
 *   - Pelvis Y-offset (px): Spec (-) lower pelvis -> mcPivotY = -specYOffsetPx
 */
@OnlyIn(Dist.CLIENT)
public record CharacterPose(
        float headX, float headY,
        float bodyX, float bodyY, float bodyZ,
        float rightArmX, float rightArmY, float rightArmZ,
        float leftArmX, float leftArmY, float leftArmZ,
        float rightLegX, float rightLegY, float rightLegZ,
        float leftLegX, float leftLegY, float leftLegZ,
        float bodySpinDeg,
        float bodyLeanDeg,
        float verticalLift
) {
    public enum Easing {
        /** Fast tense snap into SAO pre-motion stance (easeOutCubic). */
        COIL,
        /** Explosive whip-fast Sword Art Online slash acceleration (easeOutQuart). */
        SNAP_STRIKE,
        /** Subtle living tension hold (SAO post-motion Zanshin). */
        HOLD,
        /** Silky quintic recovery back toward natural SPA stance. */
        SMOOTH_EXIT,
        /** Smooth sinusoidal interpolation for stance enter/exit & breathing transitions. */
        EASE_IN_OUT_SINE,
        /** Smooth cubic S-curve blending between stance and locomotion states. */
        EASE_IN_OUT_CUBIC
    }

    /**
     * Sampled animation frame including active SAO phase, blend weight (for smooth entry & exit
     * without abrupt snaps), pre-motion progress (for GeckoLib glow wave & cross glint),
     * dynamic spine bend bonus, and active slash-trail flags per hand.
     */
    public record SampledPose(
            CharacterPose pose,
            float blendWeight,
            boolean mainTrailActive,
            boolean offTrailActive,
            boolean isFinalStrike,
            SaoAnimationPhase phase,
            float preMotionProgress,
            float spineBendBonusDeg,
            float postReturnProgress
    ) {
        public SampledPose(
                CharacterPose pose,
                float blendWeight,
                boolean mainTrailActive,
                boolean offTrailActive,
                boolean isFinalStrike,
                SaoAnimationPhase phase,
                float preMotionProgress,
                float spineBendBonusDeg
        ) {
            this(pose, blendWeight, mainTrailActive, offTrailActive, isFinalStrike,
                    phase, preMotionProgress, spineBendBonusDeg, 0f);
        }

        public SampledPose(
                CharacterPose pose,
                float blendWeight,
                boolean mainTrailActive,
                boolean offTrailActive,
                boolean isFinalStrike
        ) {
            this(pose, blendWeight, mainTrailActive, offTrailActive, isFinalStrike,
                    (mainTrailActive || offTrailActive) ? SaoAnimationPhase.SKILL_EXECUTION : SaoAnimationPhase.POST_MOTION,
                    0f, 0f, 0f);
        }
    }

    public static final CharacterPose NEUTRAL = new CharacterPose(
            0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f
    );

    /** Backwards-compatible 18-parameter factory (leg yaw defaults to 0). */
    public static CharacterPose deg(
            float headX, float headY,
            float bodyX, float bodyY, float bodyZ,
            float rightArmX, float rightArmY, float rightArmZ,
            float leftArmX, float leftArmY, float leftArmZ,
            float rightLegX, float rightLegZ,
            float leftLegX, float leftLegZ,
            float bodySpinDeg,
            float bodyLeanDeg,
            float verticalLift
    ) {
        return degFull(
                headX, headY,
                bodyX, bodyY, bodyZ,
                rightArmX, rightArmY, rightArmZ,
                leftArmX, leftArmY, leftArmZ,
                rightLegX, 0f, rightLegZ,
                leftLegX, 0f, leftLegZ,
                bodySpinDeg, bodyLeanDeg, verticalLift
        );
    }

    /** Full 20-parameter factory including rightLegY and leftLegY (in Minecraft ModelPart degrees). */
    public static CharacterPose degFull(
            float headX, float headY,
            float bodyX, float bodyY, float bodyZ,
            float rightArmX, float rightArmY, float rightArmZ,
            float leftArmX, float leftArmY, float leftArmZ,
            float rightLegX, float rightLegY, float rightLegZ,
            float leftLegX, float leftLegY, float leftLegZ,
            float bodySpinDeg,
            float bodyLeanDeg,
            float verticalLift
    ) {
        final float d2r = (float) (Math.PI / 180.0);
        return new CharacterPose(
                headX * d2r, headY * d2r,
                bodyX * d2r, bodyY * d2r, bodyZ * d2r,
                rightArmX * d2r, rightArmY * d2r, rightArmZ * d2r,
                leftArmX * d2r, leftArmY * d2r, leftArmZ * d2r,
                rightLegX * d2r, rightLegY * d2r, rightLegZ * d2r,
                leftLegX * d2r, leftLegY * d2r, leftLegZ * d2r,
                bodySpinDeg,
                bodyLeanDeg,
                verticalLift
        );
    }

    public static CharacterPose lerp(CharacterPose a, CharacterPose b, float t, Easing easing) {
        float clamped = Mth.clamp(t, 0f, 1f);
        float e = applyEasing(clamped, easing);
        return new CharacterPose(
                Mth.lerp(e, a.headX, b.headX),
                Mth.lerp(e, a.headY, b.headY),
                Mth.lerp(e, a.bodyX, b.bodyX),
                Mth.lerp(e, a.bodyY, b.bodyY),
                Mth.lerp(e, a.bodyZ, b.bodyZ),
                Mth.lerp(e, a.rightArmX, b.rightArmX),
                Mth.lerp(e, a.rightArmY, b.rightArmY),
                Mth.lerp(e, a.rightArmZ, b.rightArmZ),
                Mth.lerp(e, a.leftArmX, b.leftArmX),
                Mth.lerp(e, a.leftArmY, b.leftArmY),
                Mth.lerp(e, a.leftArmZ, b.leftArmZ),
                Mth.lerp(e, a.rightLegX, b.rightLegX),
                Mth.lerp(e, a.rightLegY, b.rightLegY),
                Mth.lerp(e, a.rightLegZ, b.rightLegZ),
                Mth.lerp(e, a.leftLegX, b.leftLegX),
                Mth.lerp(e, a.leftLegY, b.leftLegY),
                Mth.lerp(e, a.leftLegZ, b.leftLegZ),
                Mth.lerp(e, a.bodySpinDeg, b.bodySpinDeg),
                Mth.lerp(e, a.bodyLeanDeg, b.bodyLeanDeg),
                Mth.lerp(e, a.verticalLift, b.verticalLift)
        );
    }

    public static float applyEasing(float x, Easing easing) {
        float t = Mth.clamp(x, 0f, 1f);
        return switch (easing) {
            case COIL -> {
                float inv = 1.0f - t;
                yield 1.0f - inv * inv * inv;
            }
            case SNAP_STRIKE -> {
                // Ultra-snappy anime whip: brief explosive launch then razor-sharp lock-in
                float inv = 1.0f - t;
                yield 1.0f - inv * inv * inv * inv;
            }
            case HOLD -> t;
            case SMOOTH_EXIT -> t * t * t * (t * (t * 6.0f - 15.0f) + 10.0f);
            case EASE_IN_OUT_SINE -> -(Mth.cos(Mth.PI * t) - 1.0f) * 0.5f;
            case EASE_IN_OUT_CUBIC -> t < 0.5f
                    ? 4.0f * t * t * t
                    : 1.0f - (float) Math.pow(-2.0 * t + 2.0, 3.0) * 0.5f;
        };
    }

    public static float smoothstep(float x) {
        float t = Mth.clamp(x, 0f, 1f);
        return t * t * (3.0f - 2.0f * t);
    }

    public static float easeInOutSine(float x) {
        return applyEasing(x, Easing.EASE_IN_OUT_SINE);
    }
}
