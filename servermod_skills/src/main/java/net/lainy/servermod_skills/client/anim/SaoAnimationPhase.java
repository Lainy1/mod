package net.lainy.servermod_skills.client.anim;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/**
 * Canonical Sword Art Online animation state-machine phases coordinated between
 * SmoothPlayerAnimations (SPA 2.x) and GeckoLib 4.
 *
 * Layer priority (highest to lowest):
 *   SKILL_EXECUTION > PRE_MOTION > POST_MOTION > STANCE_ENTER / KATANA_SHEATHE > MOVE_BLENDED > IDLE_STANCE > NONE
 */
@OnlyIn(Dist.CLIENT)
public enum SaoAnimationPhase {
    NONE(0, false, false),
    IDLE_STANCE(1, false, false),
    MOVE_BLENDED(2, false, false),
    STANCE_ENTER(3, false, false),
    KATANA_SHEATHE(3, false, false),
    POST_MOTION(4, true, false),
    PRE_MOTION(5, true, true),
    SKILL_EXECUTION(6, true, true);

    private final int priority;
    private final boolean fullBodySkillControl;
    private final boolean bladeGlowActive;

    SaoAnimationPhase(int priority, boolean fullBodySkillControl, boolean bladeGlowActive) {
        this.priority = priority;
        this.fullBodySkillControl = fullBodySkillControl;
        this.bladeGlowActive = bladeGlowActive;
    }

    public int getPriority() {
        return priority;
    }

    /** True when a Sword Skill holds full-body control before smoothly blending back to SPA. */
    public boolean isFullBodySkillControl() {
        return fullBodySkillControl;
    }

    /** True during PRE_MOTION and SKILL_EXECUTION when GeckoLib AutoGlowing blade emission is active. */
    public boolean isBladeGlowActive() {
        return bladeGlowActive;
    }
}
