package net.lainy.servermod_skills.client.anim;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ToolActions;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Управляет машиной состояний 9 боевых стоек SAO:
 *   STANCE_ENTER (0.25-0.35s, для Dual Blades 0.40s с X-скрестом)
 *   -> IDLE_STANCE (1.8s цикл дыхания)
 *   <-> MOVE_BLENDED (ходьба/бег с сохранением стойки верха / спринт-позой)
 *   <-> KATANA_SHEATHE (иайдо в ножнах / обнажение / Noto)
 *
 * Экспортирует точный StanceSnapshot для бесшовного старта любого навыка на t = 0.0s.
 */
@OnlyIn(Dist.CLIENT)
public final class WeaponStanceManager {
    private static final long BARE_HAND_COMBAT_LINGER_MS = 6000L;
    private static final long KATANA_DRAWN_LINGER_MS = 1800L;
    private static final float KATANA_NOTO_DURATION_SEC = 0.45f;
    private static final float KATANA_NOTO_SNAP_TIME_SEC = 0.34f;

    // Строгий канон Dual Blades: вход со скрещиванием клинков ровно 0.40s
    private static final float DUAL_ENTER_DURATION_SEC = 0.40f;
    private static final float DUAL_CROSS_IN_SEC = 0.09f;
    private static final float DUAL_CROSS_HOLD_END_SEC = 0.24f;

    private static final float DEG_TO_RAD = (float) (Math.PI / 180.0);

    /** Зафиксированный снимок стойки для бесшовной стыковки с кадром t = 0.0s навыка. */
    public record StanceSnapshot(
            CharacterPose pose,
            WeaponStanceRegistry.LimbBends bends,
            WeaponStanceRegistry.PivotOffsets pivots,
            WeaponStanceRegistry.ItemTransform mainItem,
            WeaponStanceRegistry.ItemTransform offItem,
            boolean katanaSheathed
    ) {}

    public record SampledStance(
            WeaponStanceRegistry.WeaponStance stance,
            SaoAnimationPhase phase,
            float upperWeight,
            float leftArmWeight,
            float lowerWeight,
            float itemWeight,
            float sheathWeight,
            float walkWeight,
            float sprintWeight,
            float breathSine,
            float breathOffset,
            float breathElbowDeltaDeg,
            float breathKneeDeltaDeg,
            float dualCrossMix,
            float katanaNotoMix,
            boolean katanaSheathed,
            float katanaDrawnMix,
            CharacterPose resolvedPose,
            WeaponStanceRegistry.LimbBends resolvedBends,
            WeaponStanceRegistry.ItemTransform resolvedMainItem,
            WeaponStanceRegistry.ItemTransform resolvedOffItem
    ) {}

    private static final class PlayerStanceState {
        @Nullable WeaponCategory displayedCategory;
        float blendWeight = 0f;
        float walkBlend = 0f;
        float sprintBlend = 0f;
        long lastFrameNanos = 0L;
        long bareHandCombatUntilMs = 0L;

        // Вход Dual Blades 0.40s с X-скрестом
        float dualEnterElapsedSec = 0f;
        boolean dualCrossSoundPlayed = false;

        // Иайдо / Noto катаны
        boolean katanaDrawn = false;
        long katanaDrawnUntilMs = 0L;
        boolean katanaNotoActive = false;
        float katanaNotoElapsedSec = 0f;
        boolean katanaNotoClickPlayed = false;
        float katanaDrawnBlend = 0f;
    }

    private static final Map<Integer, PlayerStanceState> STATES = new HashMap<>();
    private static final Set<Integer> BARE_HAND_STANCE_ENABLED = new HashSet<>();

    private WeaponStanceManager() {
    }

    public static void setBareHandStanceEnabled(int entityId, boolean enabled) {
        if (enabled) {
            BARE_HAND_STANCE_ENABLED.add(entityId);
        } else {
            BARE_HAND_STANCE_ENABLED.remove(entityId);
        }
    }

    public static boolean isBareHandStanceEnabled(int entityId) {
        return BARE_HAND_STANCE_ENABLED.contains(entityId);
    }

    public static void triggerBareHandCombatLinger(int entityId) {
        PlayerStanceState state = STATES.computeIfAbsent(entityId, id -> new PlayerStanceState());
        state.bareHandCombatUntilMs = System.currentTimeMillis() + BARE_HAND_COMBAT_LINGER_MS;
    }

    public static void notifyKatanaCombatAction(int entityId) {
        PlayerStanceState state = STATES.computeIfAbsent(entityId, id -> new PlayerStanceState());
        state.katanaDrawn = true;
        state.katanaDrawnUntilMs = System.currentTimeMillis() + KATANA_DRAWN_LINGER_MS;
        state.katanaNotoActive = false;
        state.katanaNotoElapsedSec = 0f;
        state.katanaNotoClickPlayed = false;
    }

    public static void clearAll() {
        STATES.clear();
        BARE_HAND_STANCE_ENABLED.clear();
    }

    public static void pruneDisconnected() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            clearAll();
            return;
        }
        STATES.keySet().removeIf(id -> mc.level.getEntity(id) == null);
        BARE_HAND_STANCE_ENABLED.removeIf(id -> mc.level.getEntity(id) == null);
    }

    /** Возвращает true, когда нужно подавить ванильные idle/walk/swing анимации игрока. */
    public static boolean shouldSuppressVanilla(Player player) {
        if (player == null) {
            return false;
        }
        if (PlayerAnimationManager.isPlaying(player.getId())) {
            return true;
        }
        PlayerStanceState state = STATES.get(player.getId());
        if (state != null && state.displayedCategory != null && state.blendWeight > 0.20f
                && resolveDesiredStanceCategory(player) != null) {
            return true;
        }
        return false;
    }

    public static SaoAnimationPhase getActivePhase(Player player, float partialTick) {
        if (player == null) {
            return SaoAnimationPhase.NONE;
        }
        CharacterPose.SampledPose skill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
        if (skill != null && skill.blendWeight() > 0.001f) {
            return skill.phase();
        }
        SampledStance stance = peekStance(player, partialTick);
        return stance != null ? stance.phase() : SaoAnimationPhase.NONE;
    }

    @Nullable
    public static WeaponCategory resolveDesiredStanceCategory(Player player) {
        if (player == null || !player.isAlive() || player.isSpectator()) {
            return null;
        }
        if (player.isSwimming() || player.isFallFlying() || player.isSleeping()
                || player.isPassenger() || player.onClimbable() || player.isVisuallyCrawling()
                || player.getPose() == Pose.SWIMMING || player.getPose() == Pose.FALL_FLYING
                || player.getPose() == Pose.SLEEPING || player.getPose() == Pose.SPIN_ATTACK) {
            return null;
        }
        if (player.isUsingItem()) {
            return null;
        }
        if (PlayerAnimationManager.isPlaying(player.getId())) {
            return null;
        }

        // resolveActiveCategory уже гарантирует строгое условие Dual Blades:
        // MAIN_HAND == servermod_weapons:elucidator && OFF_HAND == servermod_weapons:dark_repulser
        WeaponCategory active = WeaponCategory.resolveActiveCategory(player);
        if (active == null) {
            return null;
        }

        if (active == WeaponCategory.MARTIAL_ARTS && player.getMainHandItem().isEmpty()) {
            boolean toggled = BARE_HAND_STANCE_ENABLED.contains(player.getId());
            PlayerStanceState state = STATES.get(player.getId());
            boolean recentCombat = state != null && System.currentTimeMillis() < state.bareHandCombatUntilMs;
            if (!toggled && !recentCombat) {
                return null;
            }
        }

        return active;
    }

    @Nullable
    public static SampledStance sampleStance(Player player, float partialTick) {
        PlayerStanceState state = STATES.computeIfAbsent(player.getId(), id -> new PlayerStanceState());
        long nowNanos = System.nanoTime();
        float dt = state.lastFrameNanos == 0L
                ? 0.016f
                : Mth.clamp((nowNanos - state.lastFrameNanos) / 1_000_000_000.0f, 0.001f, 0.1f);
        state.lastFrameNanos = nowNanos;

        long nowMs = System.currentTimeMillis();
        float attackAnim = player.getAttackAnim(partialTick);
        if (attackAnim > 0.02f && player.getMainHandItem().isEmpty()
                && WeaponCategory.resolveActiveCategory(player) == WeaponCategory.MARTIAL_ARTS) {
            state.bareHandCombatUntilMs = nowMs + BARE_HAND_COMBAT_LINGER_MS;
        }

        // При активном навыке сохраняем состояние стойки для бесшовного возврата на POST_MOTION
        if (PlayerAnimationManager.isPlaying(player.getId())) {
            WeaponCategory skillCat = WeaponCategory.resolveActiveCategory(player);
            if (skillCat != null) {
                state.displayedCategory = skillCat;
                state.blendWeight = 1.0f;
                if (skillCat == WeaponCategory.DUAL_BLADES) {
                    state.dualEnterElapsedSec = DUAL_ENTER_DURATION_SEC;
                    state.dualCrossSoundPlayed = true;
                } else if (skillCat == WeaponCategory.KATANA) {
                    CharacterPose.SampledPose skillPose = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
                    if (skillPose != null && (skillPose.phase() != SaoAnimationPhase.PRE_MOTION || skillPose.preMotionProgress() >= 0.78f)) {
                        state.katanaDrawn = true;
                        state.katanaDrawnUntilMs = nowMs + KATANA_DRAWN_LINGER_MS;
                        state.katanaNotoActive = false;
                        state.katanaNotoElapsedSec = 0f;
                        state.katanaDrawnBlend = 1.0f;
                    }
                }
            }
            return null;
        }

        WeaponCategory desired = resolveDesiredStanceCategory(player);
        WeaponStanceRegistry.WeaponStance targetStance = desired != null ? WeaponStanceRegistry.get(desired) : null;
        float enterDuration = desired == WeaponCategory.DUAL_BLADES
                ? 0.08f
                : (targetStance != null ? Math.max(0.25f, targetStance.dynamics().stanceEnterSec()) : 0.28f);
        float enterRate = 1.0f / enterDuration;

        if (desired == null) {
            state.blendWeight = Math.max(0f, state.blendWeight - dt * 4.2f);
            if (state.blendWeight <= 0.001f) {
                state.displayedCategory = null;
                state.walkBlend = 0f;
                state.sprintBlend = 0f;
                resetCategorySubstates(state);
                return null;
            }
        } else if (state.displayedCategory == null) {
            state.displayedCategory = desired;
            onCategoryEntered(state, desired);
            state.blendWeight = Math.min(1f, state.blendWeight + dt * enterRate);
        } else if (state.displayedCategory != desired) {
            float switchRate = (desired == WeaponCategory.DUAL_BLADES) ? 16.0f : 8.5f;
            state.blendWeight = Math.max(0f, state.blendWeight - dt * switchRate);
            if (state.blendWeight <= 0.10f) {
                state.displayedCategory = desired;
                onCategoryEntered(state, desired);
            }
        } else {
            state.blendWeight = Math.min(1f, state.blendWeight + dt * enterRate);
        }

        if (state.displayedCategory == null || state.blendWeight <= 0.001f) {
            return null;
        }

        WeaponStanceRegistry.WeaponStance stance = WeaponStanceRegistry.get(state.displayedCategory);
        if (stance == null) {
            return null;
        }

        // Каноничный вход Dual Blades 0.40s (ТОЛЬКО если активна пара elucidator + dark_repulser)
        if (state.displayedCategory == WeaponCategory.DUAL_BLADES) {
            if (!WeaponCategory.isDualBladesEquipped(player)) {
                state.displayedCategory = WeaponCategory.resolveActiveCategory(player);
                resetCategorySubstates(state);
                return null;
            }
            state.dualEnterElapsedSec = Math.min(1.0f, state.dualEnterElapsedSec + dt);
            if (state.dualEnterElapsedSec >= 0.02f && !state.dualCrossSoundPlayed && player.level().isClientSide) {
                player.level().playLocalSound(
                        player.getX(), player.getY(), player.getZ(),
                        SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.50f, 1.85f, false
                );
                player.level().playLocalSound(
                        player.getX(), player.getY(), player.getZ(),
                        SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 0.30f, 1.60f, false
                );
                state.dualCrossSoundPlayed = true;
            }
        }

        // Иайдо катаны: обнажение при атаке/навыке + удержание + Noto возврат в ножны 0.45s
        if (state.displayedCategory == WeaponCategory.KATANA) {
            if (attackAnim > 0.01f || player.swinging) {
                state.katanaDrawn = true;
                state.katanaDrawnUntilMs = nowMs + KATANA_DRAWN_LINGER_MS;
                state.katanaNotoActive = false;
                state.katanaNotoElapsedSec = 0f;
                state.katanaNotoClickPlayed = false;
            } else if (state.katanaDrawn && nowMs >= state.katanaDrawnUntilMs) {
                state.katanaDrawn = false;
                state.katanaNotoActive = true;
                state.katanaNotoElapsedSec = 0f;
                state.katanaNotoClickPlayed = false;
            } else if (state.katanaNotoActive) {
                state.katanaNotoElapsedSec += dt;
                if (state.katanaNotoElapsedSec >= KATANA_NOTO_SNAP_TIME_SEC
                        && !state.katanaNotoClickPlayed
                        && player.level().isClientSide) {
                    player.level().playLocalSound(
                            player.getX(), player.getY(), player.getZ(),
                            SoundEvents.CHAIN_PLACE, SoundSource.PLAYERS, 0.45f, 1.80f, false
                    );
                    state.katanaNotoClickPlayed = true;
                }
                if (state.katanaNotoElapsedSec >= KATANA_NOTO_DURATION_SEC) {
                    state.katanaNotoActive = false;
                    state.katanaNotoElapsedSec = 0f;
                }
            }
            float targetDrawnBlend = state.katanaDrawn ? 1.0f : 0.0f;
            state.katanaDrawnBlend = Mth.approach(state.katanaDrawnBlend, targetDrawnBlend, dt * 8.0f);
        }

        // Плавное определение ходьбы/бега и спринта
        float horizSpeed = (float) player.getDeltaMovement().horizontalDistance();
        float targetWalk = Mth.clamp((horizSpeed - 0.012f) * 9.0f, 0f, 1f);
        state.walkBlend = Mth.approach(state.walkBlend, targetWalk, dt * 7.0f);

        boolean canSprintPose = state.displayedCategory != WeaponCategory.DUAL_BLADES
                || WeaponCategory.isDualBladesEquipped(player);
        float targetSprint = (canSprintPose && player.isSprinting() && horizSpeed > 0.06f) ? 1.0f : 0.0f;
        state.sprintBlend = Mth.approach(state.sprintBlend, targetSprint, dt * 5.5f);

        return buildSample(player, partialTick, state, stance);
    }

    /**
     * Экспортирует точную текущую позу стойки в момент активации навыка (t = 0.0s),
     * чтобы исключить любые рывки и сброс в ваниль.
     */
    @Nullable
    public static StanceSnapshot captureStanceSnapshot(Player player, float partialTick) {
        if (player == null) {
            return null;
        }
        PlayerStanceState state = STATES.get(player.getId());
        WeaponCategory cat = (state != null && state.displayedCategory != null)
                ? state.displayedCategory
                : WeaponCategory.resolveActiveCategory(player);
        if (cat == null) {
            return null;
        }
        WeaponStanceRegistry.WeaponStance stance = WeaponStanceRegistry.get(cat);
        if (stance == null) {
            return null;
        }
        if (state != null && state.blendWeight > 0.001f) {
            SampledStance sample = buildSample(player, partialTick, state, stance);
            return new StanceSnapshot(
                    sample.resolvedPose(),
                    sample.resolvedBends(),
                    stance.pivots(),
                    sample.resolvedMainItem(),
                    sample.resolvedOffItem(),
                    sample.katanaSheathed()
            );
        }
        return new StanceSnapshot(
                stance.pose(),
                stance.bends(),
                stance.pivots(),
                stance.mainHandItem(),
                stance.offHandItem(),
                stance.sheathedAtWaist()
        );
    }

    private static void onCategoryEntered(PlayerStanceState state, WeaponCategory category) {
        resetCategorySubstates(state);
        if (category == WeaponCategory.DUAL_BLADES) {
            state.dualEnterElapsedSec = 0f;
            state.dualCrossSoundPlayed = false;
        }
    }

    private static void resetCategorySubstates(PlayerStanceState state) {
        state.dualEnterElapsedSec = 0f;
        state.dualCrossSoundPlayed = false;
        state.katanaDrawn = false;
        state.katanaDrawnUntilMs = 0L;
        state.katanaNotoActive = false;
        state.katanaNotoElapsedSec = 0f;
        state.katanaNotoClickPlayed = false;
        state.katanaDrawnBlend = 0f;
    }

    @Nullable
    public static SampledStance peekStance(Player player, float partialTick) {
        PlayerStanceState state = STATES.get(player.getId());
        if (state == null || state.displayedCategory == null || state.blendWeight <= 0.001f) {
            return null;
        }
        if (PlayerAnimationManager.isPlaying(player.getId()) || player.isUsingItem()) {
            return null;
        }
        WeaponStanceRegistry.WeaponStance stance = WeaponStanceRegistry.get(state.displayedCategory);
        if (stance == null) {
            return null;
        }
        return buildSample(player, partialTick, state, stance);
    }

    private static SampledStance buildSample(
            Player player,
            float partialTick,
            PlayerStanceState state,
            WeaponStanceRegistry.WeaponStance stance
    ) {
        WeaponStanceRegistry.StanceDynamics dyn = stance.dynamics();

        float baseWeight = CharacterPose.easeInOutSine(state.blendWeight);
        float walkEased = CharacterPose.applyEasing(state.walkBlend, CharacterPose.Easing.EASE_IN_OUT_CUBIC);
        float sprintEased = CharacterPose.easeInOutSine(state.sprintBlend);

        float airFactor = player.onGround() ? 1.0f : 0.25f;
        float crouchFactor = player.isCrouching() ? 0.35f : 1.0f;

        // Верхняя часть тела держит стойку (100% от baseWeight), подавляя ванильную болтанку рук при ходьбе;
        // нижняя часть тела уступает анимации ходьбы/бега SPA или ванили при движении.
        float upperWeight = baseWeight * Mth.lerp(walkEased, 1.0f, stance.walkArmRetention());
        float lowerWeight = baseWeight * (1.0f - walkEased * 0.96f) * airFactor * crouchFactor;

        boolean hasOffhandItem = !player.getOffhandItem().isEmpty();
        float leftArmWeight = upperWeight;
        if (hasOffhandItem
                && stance.category() != WeaponCategory.DUAL_BLADES
                && stance.category() != WeaponCategory.DAGGER
                && stance.category() != WeaponCategory.MARTIAL_ARTS) {
            leftArmWeight = stance.twoHanded() ? upperWeight * 0.15f : upperWeight * 0.20f;
        }

        // Каноничный вход Dual Blades 0.40s: 0.00..0.09s заход, 0.09..0.24s удержание X-скреста, 0.24..0.40s разведение
        float dualCrossMix = 0f;
        boolean dualEntering = false;
        if (stance.category() == WeaponCategory.DUAL_BLADES && state.dualEnterElapsedSec < DUAL_ENTER_DURATION_SEC) {
            dualEntering = true;
            float t = state.dualEnterElapsedSec;
            if (t < DUAL_CROSS_IN_SEC) {
                dualCrossMix = CharacterPose.applyEasing(t / DUAL_CROSS_IN_SEC, CharacterPose.Easing.COIL);
            } else if (t < DUAL_CROSS_HOLD_END_SEC) {
                dualCrossMix = 1.0f;
            } else {
                float spreadT = (t - DUAL_CROSS_HOLD_END_SEC) / (DUAL_ENTER_DURATION_SEC - DUAL_CROSS_HOLD_END_SEC);
                dualCrossMix = 1.0f - CharacterPose.applyEasing(spreadT, CharacterPose.Easing.EASE_IN_OUT_SINE);
            }
        }

        // Катана: ножны vs обнажена vs Noto
        boolean katanaSheathed = false;
        float katanaNotoMix = 0f;
        float katanaDrawnMix = 0f;
        float sheathWeight = 0f;
        if (stance.sheathedAtWaist()) {
            if (state.katanaNotoActive) {
                float notoNorm = Mth.clamp(state.katanaNotoElapsedSec / KATANA_NOTO_DURATION_SEC, 0f, 1f);
                katanaNotoMix = Mth.sin(notoNorm * Mth.PI);
                katanaSheathed = state.katanaNotoElapsedSec >= KATANA_NOTO_SNAP_TIME_SEC;
                sheathWeight = katanaSheathed ? baseWeight : 0f;
            } else if (state.katanaDrawn) {
                katanaSheathed = false;
                katanaDrawnMix = state.katanaDrawnBlend;
                sheathWeight = 0f;
            } else {
                katanaSheathed = baseWeight > 0.35f;
                sheathWeight = baseWeight;
            }
        }

        float itemWeight = baseWeight;

        // Живой цикл дыхания (1.8s)
        float timeSec = (player.tickCount + partialTick) / 20.0f;
        float period = Math.max(0.8f, dyn.breathPeriodSec());
        float breathSine = Mth.sin((timeSec / period) * Mth.TWO_PI);
        float breathScale = baseWeight * (1.0f - walkEased * 0.40f) * (1.0f - dualCrossMix);
        float breathOffsetRad = breathSine * (dyn.breathChestArmDeg() * DEG_TO_RAD) * breathScale;
        float breathElbowDeltaDeg = breathSine * dyn.breathElbowDeg() * breathScale;
        float breathKneeDeltaDeg = breathSine * dyn.breathKneeDeg() * baseWeight * (1.0f - walkEased);

        // Вычисляем итоговую каноничную позу (включая cross/noto/drawn, дыхание и спринт)
        CharacterPose basePose = stance.pose();
        WeaponStanceRegistry.LimbBends baseBends = stance.bends();
        WeaponStanceRegistry.ItemTransform mainItem = stance.mainHandItem();
        WeaponStanceRegistry.ItemTransform offItem = stance.offHandItem();

        if (dualCrossMix > 0.001f) {
            basePose = CharacterPose.lerp(basePose, WeaponStanceRegistry.DUAL_BLADES_CROSS_POSE, dualCrossMix, CharacterPose.Easing.HOLD);
            baseBends = WeaponStanceRegistry.LimbBends.lerp(baseBends, WeaponStanceRegistry.DUAL_BLADES_CROSS_BENDS, dualCrossMix);
            mainItem = WeaponStanceRegistry.ItemTransform.lerp(mainItem, WeaponStanceRegistry.DUAL_BLADES_CROSS_MAIN_ITEM, dualCrossMix);
            offItem = WeaponStanceRegistry.ItemTransform.lerp(offItem, WeaponStanceRegistry.DUAL_BLADES_CROSS_OFF_ITEM, dualCrossMix);
        } else if (stance.category() == WeaponCategory.KATANA) {
            if (katanaNotoMix > 0.001f) {
                CharacterPose fromPose = katanaSheathed ? basePose : WeaponStanceRegistry.KATANA_DRAWN_READY_POSE;
                WeaponStanceRegistry.LimbBends fromBends = katanaSheathed ? baseBends : WeaponStanceRegistry.KATANA_DRAWN_READY_BENDS;
                basePose = CharacterPose.lerp(fromPose, WeaponStanceRegistry.KATANA_NOTO_POSE, katanaNotoMix, CharacterPose.Easing.EASE_IN_OUT_SINE);
                baseBends = WeaponStanceRegistry.LimbBends.lerp(fromBends, WeaponStanceRegistry.KATANA_NOTO_BENDS, katanaNotoMix);
            } else if (katanaDrawnMix > 0.001f) {
                basePose = CharacterPose.lerp(basePose, WeaponStanceRegistry.KATANA_DRAWN_READY_POSE, katanaDrawnMix, CharacterPose.Easing.EASE_IN_OUT_SINE);
                baseBends = WeaponStanceRegistry.LimbBends.lerp(baseBends, WeaponStanceRegistry.KATANA_DRAWN_READY_BENDS, katanaDrawnMix);
            }
        }

        // Выравнивание щита в левой руке (напр. Освободитель + щит): рука чуть отведена наружу,
        // а сам щит вынесен наружу/вперёд от предплечья, чтобы не тонул в руке
        ItemStack offStack = player.getOffhandItem();
        if (!offStack.isEmpty()
                && offItem == WeaponStanceRegistry.ItemTransform.IDENTITY
                && (offStack.getItem() instanceof ShieldItem || offStack.canPerformAction(ToolActions.SHIELD_BLOCK))) {
            basePose = new CharacterPose(
                    basePose.headX(), basePose.headY(),
                    basePose.bodyX(), basePose.bodyY(), basePose.bodyZ(),
                    basePose.rightArmX(), basePose.rightArmY(), basePose.rightArmZ(),
                    -36f * DEG_TO_RAD, 10f * DEG_TO_RAD, 14f * DEG_TO_RAD,
                    basePose.rightLegX(), basePose.rightLegY(), basePose.rightLegZ(),
                    basePose.leftLegX(), basePose.leftLegY(), basePose.leftLegZ(),
                    basePose.bodySpinDeg(), basePose.bodyLeanDeg(), basePose.verticalLift()
            );
            offItem = new WeaponStanceRegistry.ItemTransform(0.14f, 0.03f, 0.03f, 0f, 10f, 0f);
        }

        // Накладываем дыхание и спринт на итоговую позу (единая точка расчёта)
        float walkLiftRad = dyn.walkArmPitchLiftDeg() * DEG_TO_RAD * walkEased;
        float sprintBodyPitchRad = dyn.sprintBodyPitchBonusDeg() * DEG_TO_RAD * sprintEased;
        float sprintPitchRad = dyn.sprintArmPitchDeg() * DEG_TO_RAD * sprintEased;
        float sprintYawRad = dyn.sprintArmYawDeg() * DEG_TO_RAD * sprintEased;
        float sprintRollRad = dyn.sprintArmRollDeg() * DEG_TO_RAD * sprintEased;
        float sprintLeftPitchRad = dyn.sprintLeftArmPitchDeg() * DEG_TO_RAD * sprintEased;
        float sprintLeftYawRad = dyn.sprintLeftArmYawDeg() * DEG_TO_RAD * sprintEased;
        float sprintLeftRollRad = dyn.sprintLeftArmRollDeg() * DEG_TO_RAD * sprintEased;

        float mainBreathRad = dyn.antiPhaseArmsBreath()
                ? +breathOffsetRad
                : -breathOffsetRad * (1.0f - dyn.breathMainArmStabilize());
        float offBreathRad = -breathOffsetRad;

        CharacterPose resolvedPose = new CharacterPose(
                basePose.headX(), basePose.headY(),
                basePose.bodyX() + breathOffsetRad + sprintBodyPitchRad,
                basePose.bodyY(),
                basePose.bodyZ(),
                basePose.rightArmX() + mainBreathRad + walkLiftRad + sprintPitchRad,
                basePose.rightArmY() + sprintYawRad,
                basePose.rightArmZ() + sprintRollRad + breathOffsetRad * 0.25f,
                basePose.leftArmX() + offBreathRad + walkLiftRad * 0.85f + sprintLeftPitchRad,
                basePose.leftArmY() + sprintLeftYawRad,
                basePose.leftArmZ() + sprintLeftRollRad - breathOffsetRad * 0.25f,
                basePose.rightLegX(), basePose.rightLegY(), basePose.rightLegZ(),
                basePose.leftLegX(), basePose.leftLegY(), basePose.leftLegZ(),
                basePose.bodySpinDeg(),
                basePose.bodyLeanDeg(),
                basePose.verticalLift()
        );

        // При спринте Кирито локти чуть распрямляются, чтобы клинки уходили чисто назад
        float dualSprintElbowRelax = (stance.category() == WeaponCategory.DUAL_BLADES) ? sprintEased * 16.0f : 0f;
        WeaponStanceRegistry.LimbBends resolvedBends = new WeaponStanceRegistry.LimbBends(
                baseBends.spineBendDeg(),
                baseBends.rightElbowDeg() - breathElbowDeltaDeg + dualSprintElbowRelax,
                baseBends.leftElbowDeg() - breathElbowDeltaDeg + dualSprintElbowRelax * 0.6f,
                baseBends.rightKneeDeg() + breathKneeDeltaDeg,
                baseBends.leftKneeDeg() + breathKneeDeltaDeg
        );

        WeaponStanceRegistry.ItemTransform sprintMain = dyn.sprintItemOffset();
        WeaponStanceRegistry.ItemTransform sprintOff = dyn.sprintOffItemOffset();
        float walkLiftY = dyn.walkItemLiftY() * walkEased;

        WeaponStanceRegistry.ItemTransform resolvedMainItem = new WeaponStanceRegistry.ItemTransform(
                mainItem.translateX() + sprintMain.translateX() * sprintEased,
                mainItem.translateY() + sprintMain.translateY() * sprintEased + walkLiftY,
                mainItem.translateZ() + sprintMain.translateZ() * sprintEased,
                mainItem.rotXDeg() + sprintMain.rotXDeg() * sprintEased,
                mainItem.rotYDeg() + sprintMain.rotYDeg() * sprintEased,
                mainItem.rotZDeg() + sprintMain.rotZDeg() * sprintEased
        );
        WeaponStanceRegistry.ItemTransform resolvedOffItem = new WeaponStanceRegistry.ItemTransform(
                offItem.translateX() + sprintOff.translateX() * sprintEased,
                offItem.translateY() + sprintOff.translateY() * sprintEased,
                offItem.translateZ() + sprintOff.translateZ() * sprintEased,
                offItem.rotXDeg() + sprintOff.rotXDeg() * sprintEased,
                offItem.rotYDeg() + sprintOff.rotYDeg() * sprintEased,
                offItem.rotZDeg() + sprintOff.rotZDeg() * sprintEased
        );

        SaoAnimationPhase phase;
        if (state.katanaNotoActive) {
            phase = SaoAnimationPhase.KATANA_SHEATHE;
        } else if (state.blendWeight < 0.98f || dualEntering) {
            phase = SaoAnimationPhase.STANCE_ENTER;
        } else if (walkEased > 0.12f) {
            phase = SaoAnimationPhase.MOVE_BLENDED;
        } else {
            phase = SaoAnimationPhase.IDLE_STANCE;
        }

        return new SampledStance(
                stance,
                phase,
                upperWeight,
                leftArmWeight,
                lowerWeight,
                itemWeight,
                sheathWeight,
                walkEased,
                sprintEased,
                breathSine,
                breathOffsetRad,
                breathElbowDeltaDeg,
                breathKneeDeltaDeg,
                dualCrossMix,
                katanaNotoMix,
                katanaSheathed,
                katanaDrawnMix,
                resolvedPose,
                resolvedBends,
                resolvedMainItem,
                resolvedOffItem
        );
    }

    public static boolean isMainArm(Player player, HumanoidArm arm) {
        return player.getMainArm() == arm;
    }

    public static boolean isKatanaSheathed(Player player, float partialTick) {
        if (player == null || WeaponCategory.resolveActiveCategory(player) != WeaponCategory.KATANA) {
            return false;
        }
        CharacterPose.SampledPose skill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
        if (skill != null && skill.blendWeight() > 0.001f) {
            if (skill.phase() == SaoAnimationPhase.PRE_MOTION && skill.preMotionProgress() < 0.78f) {
                PlayerAnimationManager.ActivePlayerAnim activeAnim = PlayerAnimationManager.getActiveAnim(player.getId());
                boolean isIaiDrawSkill = activeAnim != null
                        && ("katana_tsujikaze".equals(activeAnim.animationId())
                        || "katana_iai".equals(activeAnim.animationId())
                        || "katana_draw".equals(activeAnim.animationId()));
                boolean wasSheathed = activeAnim == null
                        || activeAnim.startSnapshot() == null
                        || activeAnim.startSnapshot().katanaSheathed();
                if (wasSheathed || isIaiDrawSkill) {
                    return true;
                }
            }
            PlayerStanceState state = STATES.computeIfAbsent(player.getId(), id -> new PlayerStanceState());
            state.katanaDrawn = true;
            state.katanaDrawnUntilMs = System.currentTimeMillis() + KATANA_DRAWN_LINGER_MS;
            state.katanaNotoActive = false;
            return false;
        }
        SampledStance sampled = peekStance(player, partialTick);
        return sampled != null && sampled.katanaSheathed();
    }
}
