package net.lainy.servermod_skills.skill;

import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.capability.PlayerSkillsData;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.network.PlayPlayerSkillAnimS2CPacket;
import net.lainy.servermod_skills.network.SpawnSlashEffectS2CPacket;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.*;

/**
 * Server-side SAO Sword Skill execution engine.
 * Synchronizes exact Startup / Active-Combo / Finisher / Recovery phases,
 * GeckoLib 4 weapon triggers, vanilla swingProgress blocking, per-skill combat effects
 * (Uppercut launch, Vorpal/Penetrator/Armor Piercer shield & armor pierce, Sonic Leap dash,
 * Spinning Shield projectile deflection, Cross Block parry flash, combo hit-stun & finisher knockback),
 * blade-following 3D Slash Trails, and Mastery XP rewards.
 */
public final class SkillExecutionManager {
    private static final Map<UUID, ActiveSkillExecution> ACTIVE_EXECUTIONS = new HashMap<>();
    private static final Map<UUID, ActiveGuardState> DEFENSIVE_GUARDS = new HashMap<>();

    private SkillExecutionManager() {
    }

    public static boolean tryExecuteActiveSkill(ServerPlayer player) {
        WeaponCategory activeCategory = WeaponCategory.resolveActiveCategory(player);
        if (activeCategory == null) {
            player.displayClientMessage(Component.translatable("message.servermod_skills.no_weapon"), true);
            return false;
        }
        // Строгий канон «Двух клинков»: только elucidator в MAIN_HAND + dark_repulser в OFF_HAND
        if (activeCategory == WeaponCategory.DUAL_BLADES && !WeaponCategory.isDualBladesEquipped(player)) {
            player.displayClientMessage(Component.translatable("message.servermod_skills.no_weapon"), true);
            return false;
        }

        if (ACTIVE_EXECUTIONS.containsKey(player.getUUID())) {
            return false;
        }

        return player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).map(data -> {
            List<SwordSkill> categorySkills = SwordSkillRegistry.getSkillsForCategory(activeCategory);
            if (categorySkills.isEmpty()) {
                return false;
            }

            int selectedIndex = Math.floorMod(data.getSelectedSkillIndex(activeCategory), categorySkills.size());
            SwordSkill skill = categorySkills.get(selectedIndex);

            int masteryLevel = data.getMasteryLevel(activeCategory);
            if (masteryLevel < skill.requiredMasteryLevel()) {
                player.displayClientMessage(
                        Component.translatable("message.servermod_skills.mastery_required",
                                skill.requiredMasteryLevel(), activeCategory.getDisplayName())
                                .withStyle(ChatFormatting.RED),
                        true
                );
                return false;
            }

            long nowTick = player.level().getGameTime();
            if (data.isOnCooldown(skill.id(), nowTick)) {
                long remainingTicks = data.getRemainingCooldown(skill.id(), nowTick);
                player.displayClientMessage(
                        Component.translatable("message.servermod_skills.on_cooldown",
                                String.format(Locale.ROOT, "%.1f", remainingTicks / 20.0))
                                .withStyle(ChatFormatting.YELLOW),
                        true
                );
                return false;
            }

            float cooldownReduction = data.getCooldownReductionBonus();
            int finalCooldown = Math.max(10, Math.round(skill.cooldownTicks() * (1.0f - cooldownReduction)));
            data.setCooldown(skill.id(), nowTick + finalCooldown);

            // Suppress vanilla swingProgress immediately so attacks never disrupt the SAO skill animation
            suppressVanillaSwing(player);

            ServerLevel level = player.serverLevel();

            int windupTicks = resolveWindupTicks(activeCategory, skill);
            int hitIntervalTicks = Math.max(1, skill.hitIntervalTicks());
            int recoveryTicks = resolveRecoveryTicks(activeCategory, skill);
            float bladeLength = resolveBladeLength(activeCategory);

            if (skill.defensive()) {
                boolean isSpinningShield = "spinning_shield".equals(skill.id());
                boolean isCrossBlock = "cross_block".equals(skill.id());
                int guardDuration = isCrossBlock
                        ? 22
                        : ((isSpinningShield ? 28 : 24) + data.getNodeRank("iron_parry") * 8);
                int activeGuardTicks = isCrossBlock ? 16 : Math.max(14, guardDuration - 6);
                int guardWindup = skill.preMotionTicks() > 0 ? skill.preMotionTicks() : 2;
                int guardRecovery = skill.postMotionTicks() > 0 ? skill.postMotionTicks() : 4;
                DEFENSIVE_GUARDS.put(player.getUUID(), new ActiveGuardState(
                        skill, activeCategory, player.getInventory().selected, guardDuration
                ));
                ModNetwork.sendToTrackingAndSelf(player, new PlayPlayerSkillAnimS2CPacket(
                        player.getId(),
                        skill.animationTrigger(),
                        guardWindup,
                        1,
                        activeGuardTicks,
                        guardRecovery,
                        activeCategory == WeaponCategory.DUAL_BLADES,
                        skill.trailColorHex(),
                        skill.secondaryColorHex(),
                        bladeLength,
                        skill.hitTicks()
                ));
                level.playSound(null, player.blockPosition(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 1.0f, 1.35f);
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getEyeY() - 0.35, player.getZ(),
                        player.getYRot(), 0.0f, skill.trailColorHex(), 2.1f, true, 0
                ));
                awardMasteryXp(player, data, activeCategory, skill.masteryXpReward());
                PlayerSkillsCapability.syncToClient(player);
                return true;
            }

            // Broadcast exact hit-synced animation & blade Slash Trail parameters
            ModNetwork.sendToTrackingAndSelf(player, new PlayPlayerSkillAnimS2CPacket(
                    player.getId(),
                    skill.animationTrigger(),
                    windupTicks,
                    Math.max(1, skill.hitCount()),
                    hitIntervalTicks,
                    recoveryTicks,
                    activeCategory == WeaponCategory.DUAL_BLADES,
                    skill.trailColorHex(),
                    skill.secondaryColorHex(),
                    bladeLength,
                    skill.hitTicks()
            ));

            // SAO System Assist pre-motion sound & lunge burst
            level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.55f, 1.65f);
            if ("starburst_stream".equals(skill.id())) {
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getY() + 0.05, player.getZ(),
                        player.getYRot(), 0f, 0x00A2FF, 2.8f, false, 0x40FFF2,
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else if ("the_eclipse".equals(skill.id())) {
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getY() + 0.05, player.getZ(),
                        player.getYRot(), 0f, 0x101840, 3.2f, false, 0xE0FFFF,
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else if ("vorpal_strike".equals(skill.id())) {
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getEyeY() - 0.35, player.getZ(),
                        player.getYRot(), player.getXRot(), skill.trailColorHex(), 2.6f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            }
            float lungeBonus = 1.0f + data.getNodeRank("phantom_step") * 0.10f;
            if ("sonic_leap".equals(skill.id()) || "sonic_charge".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.34, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.85f, 1.45f);
            } else if ("rage_spike".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.06, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.85f, 1.60f);
            } else if ("shadow_stitch".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                Vec3 side = new Vec3(-horiz.z, 0.0, horiz.x);
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(
                        (horiz.x * 0.80 + side.x * 0.52) * speed,
                        0.12,
                        (horiz.z * 0.80 + side.z * 0.52) * speed
                );
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.75f, 1.75f);
            } else if ("flash_dagger".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.14, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.75f, 1.80f);
            } else if ("backstab_edge".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                Vec3 flankSide = new Vec3(horiz.z, 0.0, -horiz.x);
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(
                        (horiz.x * 0.82 + flankSide.x * 0.54) * speed,
                        0.14,
                        (horiz.z * 0.82 + flankSide.z * 0.54) * speed
                );
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.85f, 1.55f);
            } else if ("rising_dragon".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.38, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_STRONG, SoundSource.PLAYERS, 0.85f, 1.35f);
            } else if ("meteor_kick".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.46, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_STRONG, SoundSource.PLAYERS, 0.90f, 1.15f);
            } else if ("crescent_moon".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.36, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.85f, 1.35f);
            } else if ("phantom_cut".equals(skill.id()) || "void_edge".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.10, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.80f, 1.85f);
            } else if ("flashing_penetrator".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.16, horiz.z * speed);
                player.hurtMarked = true;
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getEyeY() - 0.35, player.getZ(),
                        player.getYRot(), player.getXRot(), skill.trailColorHex(), 2.4f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.90f, 1.85f);
            } else if ("sonic_blade".equals(skill.id())) {
                Vec3 look = player.getLookAngle();
                Vec3 horiz = new Vec3(look.x, 0.0, look.z);
                if (horiz.lengthSqr() > 1e-4) {
                    horiz = horiz.normalize();
                }
                double speed = skill.lungeVelocity() * lungeBonus;
                player.setDeltaMovement(horiz.x * speed, 0.12, horiz.z * speed);
                player.hurtMarked = true;
                level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 0.90f, 1.65f);
            } else if (skill.lungeVelocity() > 0.05f) {
                Vec3 look = player.getLookAngle();
                Vec3 dash = new Vec3(look.x, Math.max(0.04, look.y * 0.30), look.z)
                        .normalize()
                        .scale(skill.lungeVelocity() * lungeBonus);
                player.setDeltaMovement(dash);
                player.hurtMarked = true;
            }

            ACTIVE_EXECUTIONS.put(player.getUUID(), new ActiveSkillExecution(
                    skill, activeCategory, player.getInventory().selected, windupTicks, hitIntervalTicks, recoveryTicks
            ));
            player.displayClientMessage(skill.getDisplayName().copy().withStyle(ChatFormatting.AQUA), true);
            PlayerSkillsCapability.syncToClient(player);
            return true;
        }).orElse(false);
    }

    private static void suppressVanillaSwing(ServerPlayer player) {
        player.swinging = false;
        player.swingTime = 0;
        player.attackAnim = 0.0F;
        player.oAttackAnim = 0.0F;
    }

    private static int resolveWindupTicks(WeaponCategory category, SwordSkill skill) {
        if (skill.preMotionTicks() > 0) {
            return skill.preMotionTicks();
        }
        // Spec Section 1.4: PRE_MOTION = 0.20-0.35s (4-7 ticks)
        // Spec Section 2.1: Two-Handed Sword Pre-Motion = exact 0.30s (6 ticks)
        if (category == WeaponCategory.TWO_HANDED_SWORD) {
            return 6;
        }
        return switch (skill.id()) {
            case "flash_hit", "rapid_bite" -> 4;
            case "vorpal_strike", "reaver", "whirlwind", "zetsu_kuu" -> 6;
            default -> switch (category) {
                case TWO_HANDED_BATTLE_AXE -> 6;
                case RAPIER, DAGGER, MARTIAL_ARTS, DUAL_BLADES -> 4;
                case KATANA -> 5;
                default -> 5;
            };
        };
    }

    private static int resolveRecoveryTicks(WeaponCategory category, SwordSkill skill) {
        if (skill.postMotionTicks() > 0) {
            return skill.postMotionTicks();
        }
        // Spec Section 1.4: POST_MOTION Zanshin hold (0.15-0.25s) + smooth SPA handback (0.20-0.25s) = 8-9 ticks
        if (category == WeaponCategory.TWO_HANDED_SWORD || category == WeaponCategory.TWO_HANDED_BATTLE_AXE) {
            return 9;
        }
        return skill.hitCount() >= 8 ? 9 : 8;
    }

    private static float resolveBladeLength(WeaponCategory category) {
        return switch (category) {
            case TWO_HANDED_SWORD -> 1.85f;
            case TWO_HANDED_BATTLE_AXE -> 1.70f;
            case KATANA, CURVED_SWORD -> 1.48f;
            case RAPIER -> 1.45f;
            case ONE_HANDED_SWORD, DUAL_BLADES -> 1.32f;
            case DAGGER -> 0.85f;
            case MARTIAL_ARTS -> 0.72f;
        };
    }

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (ACTIVE_EXECUTIONS.containsKey(player.getUUID()) || DEFENSIVE_GUARDS.containsKey(player.getUUID())) {
            event.setCanceled(true);
            suppressVanillaSwing(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
            return;
        }

        UUID uuid = player.getUUID();
        ActiveGuardState guard = DEFENSIVE_GUARDS.get(uuid);
        if (guard != null) {
            if (player.getInventory().selected != guard.initialHotbarSlot
                    || WeaponCategory.resolveActiveCategory(player) != guard.category) {
                DEFENSIVE_GUARDS.remove(uuid);
                cancelClientAnimation(player);
                return;
            }
            suppressVanillaSwing(player);
            guard.elapsedTicks++;
            if ("spinning_shield".equals(guard.skill.id())) {
                deflectNearbyProjectiles(player);
            }
            guard.ticksLeft--;
            if (guard.ticksLeft <= 0) {
                DEFENSIVE_GUARDS.remove(uuid);
            }
        }

        ActiveSkillExecution exec = ACTIVE_EXECUTIONS.get(uuid);
        if (exec == null) {
            return;
        }

        // Safe Interruption: cancel immediately if hotbar slot changed or required weapon (e.g. Elucidator/Dark Repulser) was unequipped
        if (player.getInventory().selected != exec.initialHotbarSlot
                || WeaponCategory.resolveActiveCategory(player) != exec.category) {
            ACTIVE_EXECUTIONS.remove(uuid);
            cancelClientAnimation(player);
            return;
        }

        // Continuously block vanilla swingProgress while the Sword Skill executes
        suppressVanillaSwing(player);

        exec.elapsedTicks++;
        SwordSkill skill = exec.skill;

        // Fire each hit on the exact tick (supporting irregular hitTicks[] like 30t/31t in Starburst Stream & 5 waves in The Eclipse)
        while (exec.hitsExecuted < skill.hitCount() && exec.elapsedTicks >= exec.nextHitTick) {
            performSingleSkillHit(player, exec);
            exec.hitsExecuted++;
            exec.nextHitTick = (exec.hitsExecuted < skill.hitCount())
                    ? skill.getHitTick(exec.hitsExecuted, exec.windupTicks)
                    : Integer.MAX_VALUE;
        }

        // Allow re-triggering once all hits land and POST_MOTION blend window opens
        int lastHitTick = skill.getHitTick(Math.max(0, skill.hitCount() - 1), exec.windupTicks);
        int lockoutEndTick = lastHitTick + 4;
        if (exec.hitsExecuted >= skill.hitCount() && exec.elapsedTicks >= lockoutEndTick) {
            ACTIVE_EXECUTIONS.remove(uuid);
        }
    }

    private static void cancelClientAnimation(ServerPlayer player) {
        ModNetwork.sendToTrackingAndSelf(player, new PlayPlayerSkillAnimS2CPacket(
                player.getId(), "CANCEL", 1, 1, 1, 4, false, 0xFFFFFF, 1.0f
        ));
    }

    /**
     * Spinning Shield deflects incoming projectiles around the spinning luminous disc.
     */
    private static void deflectNearbyProjectiles(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        AABB guardBox = player.getBoundingBox().inflate(2.6, 1.5, 2.6);
        List<Projectile> projectiles = level.getEntitiesOfClass(Projectile.class, guardBox,
                p -> p.isAlive() && p.getOwner() != player && !p.onGround());
        for (Projectile proj : projectiles) {
            Vec3 away = proj.position().subtract(player.position().add(0.0, 1.0, 0.0));
            if (away.lengthSqr() < 1e-4) {
                away = player.getLookAngle();
            }
            Vec3 reflected = away.normalize().scale(Math.max(0.85, proj.getDeltaMovement().length() * 1.15));
            proj.setDeltaMovement(reflected);
            proj.setOwner(player);
            proj.hurtMarked = true;
            level.playSound(null, player.blockPosition(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 0.7f, 1.65f);
        }
    }

    private static void performSingleSkillHit(ServerPlayer player, ActiveSkillExecution exec) {
        ServerLevel level = player.serverLevel();
        SwordSkill skill = exec.skill;
        int hitNumber = exec.hitsExecuted + 1;
        boolean isFinalHit = hitNumber == skill.hitCount();
        String skillId = skill.id();

        // Per-skill & per-wave movement impulses so multi-hit flurries match anime choreography
        Vec3 look = player.getLookAngle();
        Vec3 horizLook = new Vec3(look.x, 0.0, look.z);
        if (horizLook.lengthSqr() > 1e-4) {
            horizLook = horizLook.normalize();
        }
        if ("double_circular".equals(skillId) && hitNumber == 1) {
            player.setDeltaMovement(horizLook.x * 1.15, Math.max(0.05, player.getDeltaMovement().y), horizLook.z * 1.15);
            player.hurtMarked = true;
        } else if ("starburst_stream".equals(skillId)) {
            if (hitNumber == 1) {
                player.setDeltaMovement(horizLook.x * 0.95, 0.06, horizLook.z * 0.95);
                player.hurtMarked = true;
            } else if (hitNumber == 3) {
                player.setDeltaMovement(horizLook.x * 0.48, 0.28, horizLook.z * 0.48);
                player.hurtMarked = true;
            } else if (hitNumber == 15) {
                player.setDeltaMovement(horizLook.x * 0.25, 0.36, horizLook.z * 0.25);
                player.hurtMarked = true;
            } else if (hitNumber == 16) {
                player.setDeltaMovement(horizLook.x * 0.85, -0.24, horizLook.z * 0.85);
                player.hurtMarked = true;
                Vec3 impactPos = player.position().add(horizLook.scale(1.6));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.2, impactPos.z,
                        player.getYRot(), 0f, 0x00A2FF, 3.6f, false, 0x40FFF2,
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else {
                player.setDeltaMovement(horizLook.x * 0.22, player.getDeltaMovement().y * 0.5, horizLook.z * 0.22);
                player.hurtMarked = true;
            }
        } else if ("the_eclipse".equals(skillId)) {
            if (hitNumber >= 20 && hitNumber <= 25) {
                player.setDeltaMovement(horizLook.x * 0.26, hitNumber == 20 ? 0.30 : 0.08, horizLook.z * 0.26);
                player.hurtMarked = true;
            } else if (isFinalHit) {
                player.setDeltaMovement(horizLook.x * 1.35, 0.06, horizLook.z * 1.35);
                player.hurtMarked = true;
                Vec3 spherePos = player.position().add(horizLook.scale(2.4)).add(0.0, 1.0, 0.0);
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        spherePos.x, spherePos.y, spherePos.z,
                        player.getYRot(), 0f, 0x101840, 4.0f, false, 27,
                        SpawnSlashEffectS2CPacket.TYPE_ECLIPSE_SPHERE
                ));
                level.playSound(null, player.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0f, 0.85f);
            } else if (hitNumber >= 6 && hitNumber <= 13) {
                Vec3 side = new Vec3(-horizLook.z, 0.0, horizLook.x).scale((hitNumber % 2 == 0) ? 0.22 : -0.22);
                player.setDeltaMovement(horizLook.x * 0.22 + side.x, player.getDeltaMovement().y * 0.5, horizLook.z * 0.22 + side.z);
                player.hurtMarked = true;
            } else {
                player.setDeltaMovement(horizLook.x * 0.24, player.getDeltaMovement().y * 0.5, horizLook.z * 0.24);
                player.hurtMarked = true;
            }
        } else if ("rage_spike".equals(skillId)) {
            player.setDeltaMovement(horizLook.x * 0.55, 0.04, horizLook.z * 0.55);
            player.hurtMarked = true;
            Vec3 impactPos = player.position().add(horizLook.scale(1.9));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.95, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.6f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.65f, 1.65f);
        } else if ("meteor_break".equals(skillId)) {
            player.setDeltaMovement(horizLook.x * 0.85, 0.24, horizLook.z * 0.85);
            player.hurtMarked = true;
            Vec3 impactPos = player.position().add(horizLook.scale(1.9));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.90, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.8f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.85f, 1.35f);
        } else if ("crimson_arc".equals(skillId)) {
            if (hitNumber == 1) {
                player.setDeltaMovement(horizLook.x * 0.35, 0.26, horizLook.z * 0.35);
                player.hurtMarked = true;
            } else {
                Vec3 impactPos = player.position().add(horizLook.scale(1.8));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.15, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 2.5f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            }
        } else if ("earthquake".equals(skillId) || "earthshaker".equals(skillId)) {
            player.setDeltaMovement(horizLook.x * 0.25, -0.45, horizLook.z * 0.25);
            player.hurtMarked = true;
            Vec3 impactPos = player.position().add(horizLook.scale(2.0));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.06, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 3.6f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.90f, 0.75f);
        } else if ("dragon_fang".equals(skillId)) {
            if (hitNumber == 1) {
                player.setDeltaMovement(horizLook.x * 0.45, 0.30, horizLook.z * 0.45);
                player.hurtMarked = true;
            } else {
                Vec3 impactPos = player.position().add(horizLook.scale(1.9));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.12, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 2.6f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            }
        } else if ("avalanche".equals(skillId) || "iron_breaker".equals(skillId) || "guillotine".equals(skillId) || "whirlwind_cleave".equals(skillId)) {
            Vec3 impactPos = "whirlwind_cleave".equals(skillId) ? player.position() : player.position().add(horizLook.scale(1.9));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.10, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), "whirlwind_cleave".equals(skillId) ? 3.5f : 2.8f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.75f, 0.95f);
        } else if ("tempest_edge".equals(skillId)) {
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    player.getX(), player.getY() + 0.14, player.getZ(),
                    player.getYRot(), 0f, skill.trailColorHex(), 3.2f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("flashing_penetrator".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(2.2));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.1, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.8f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            // Sonic-boom comet wake blows away surrounding bystanders along the dash path
            AABB wakeBox = player.getBoundingBox().inflate(3.2, 1.5, 3.2);
            for (LivingEntity bystander : level.getEntitiesOfClass(LivingEntity.class, wakeBox,
                    e -> e != player && e.isAlive() && !e.isAlliedTo(player))) {
                Vec3 away = bystander.position().subtract(player.position());
                Vec3 horizAway = new Vec3(away.x, 0.0, away.z);
                if (horizAway.lengthSqr() > 1e-4) {
                    horizAway = horizAway.normalize();
                    bystander.setDeltaMovement(horizAway.x * 0.95, 0.30, horizAway.z * 0.95);
                    bystander.hurtMarked = true;
                }
            }
            level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.65f, 1.85f);
        } else if ("star_splash".equals(skillId)) {
            if (isFinalHit) {
                Vec3 impactPos = player.position().add(horizLook.scale(2.0));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 1.0, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 3.0f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else {
                player.setDeltaMovement(horizLook.x * 0.24, player.getDeltaMovement().y * 0.5, horizLook.z * 0.24);
                player.hurtMarked = true;
            }
        } else if ("flash_dagger".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.8));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.0, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.5f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.55f, 1.95f);
        } else if ("shadow_stitch".equals(skillId)) {
            if (isFinalHit) {
                Vec3 impactPos = player.position().add(horizLook.scale(1.7));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.14, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 2.2f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            }
        } else if ("backstab_edge".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.8));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.85, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.6f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("flash_strike".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.6));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.05, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 1.9f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("rising_dragon".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.7));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.15, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.4f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.55f, 1.45f);
        } else if ("cyclone_kick".equals(skillId)) {
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    player.getX(), player.getY() + 0.85, player.getZ(),
                    player.getYRot(), 0f, skill.trailColorHex(), 2.9f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("meteor_kick".equals(skillId)) {
            player.setDeltaMovement(horizLook.x * 0.38, -0.48, horizLook.z * 0.38);
            player.hurtMarked = true;
            Vec3 impactPos = player.position().add(horizLook.scale(1.8));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.08, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 3.2f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.80f, 1.15f);
        } else if ("palm_breaker".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.9));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.95, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 3.4f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.85f, 0.85f);
        } else if ("flash_draw".equals(skillId) || "phantom_cut".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(2.0));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.05, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.5f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("gale_slash".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(2.1));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.0, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.8f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if ("crescent_moon".equals(skillId)) {
            player.setDeltaMovement(horizLook.x * 0.28, -0.32, horizLook.z * 0.28);
            player.hurtMarked = true;
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    player.getX(), player.getY() + 0.14, player.getZ(),
                    player.getYRot(), 0f, skill.trailColorHex(), 3.2f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.65f, 1.35f);
        } else if ("void_edge".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(2.2));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 1.05, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 3.2f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
            level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.70f, 1.75f);
        } else if ("cross_slash".equals(skillId) || "sonic_blade".equals(skillId)) {
            if (isFinalHit) {
                Vec3 impactPos = player.position().add(horizLook.scale(1.9));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 1.0, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 2.6f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            }
        } else if ("nova_ascension".equals(skillId)) {
            if (hitNumber == 5) {
                player.setDeltaMovement(horizLook.x * 0.25, 0.34, horizLook.z * 0.25);
                player.hurtMarked = true;
            } else if (isFinalHit) {
                Vec3 impactPos = player.position().add(horizLook.scale(1.9));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 1.2, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 3.2f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else {
                player.setDeltaMovement(horizLook.x * 0.24, 0.12, horizLook.z * 0.24);
                player.hurtMarked = true;
            }
        } else if ("tempest_dance".equals(skillId)) {
            if (isFinalHit) {
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        player.getX(), player.getY() + 0.2, player.getZ(),
                        player.getYRot(), 0f, skill.trailColorHex(), 3.3f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
            } else {
                player.setDeltaMovement(horizLook.x * 0.24, player.getDeltaMovement().y * 0.5, horizLook.z * 0.24);
                player.hurtMarked = true;
            }
        } else if ("soul_divider".equals(skillId)) {
            if (isFinalHit) {
                Vec3 impactPos = player.position().add(horizLook.scale(2.0));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.12, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 3.4f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
                level.playSound(null, player.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.85f, 0.90f);
            }
        } else if ("final_burst".equals(skillId)) {
            if (hitNumber == 3) {
                player.setDeltaMovement(horizLook.x * 0.30, 0.34, horizLook.z * 0.30);
                player.hurtMarked = true;
            } else if (isFinalHit) {
                player.setDeltaMovement(horizLook.x * 0.95, 0.04, horizLook.z * 0.95);
                player.hurtMarked = true;
                Vec3 impactPos = player.position().add(horizLook.scale(2.1));
                ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                        impactPos.x, player.getY() + 0.65, impactPos.z,
                        player.getYRot(), 0f, skill.trailColorHex(), 3.8f, false, skill.secondaryColorHex(),
                        SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
                ));
                level.playSound(null, player.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 0.95f, 1.05f);
            } else {
                player.setDeltaMovement(horizLook.x * 0.26, player.getDeltaMovement().y * 0.5, horizLook.z * 0.26);
                player.hurtMarked = true;
            }
        } else if ("sonic_leap".equals(skillId)) {
            Vec3 impactPos = player.position().add(horizLook.scale(1.6));
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    impactPos.x, player.getY() + 0.15, impactPos.z,
                    player.getYRot(), 0f, skill.trailColorHex(), 2.4f, false, skill.secondaryColorHex(),
                    SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE
            ));
        } else if (skill.hitCount() >= 3 && hitNumber > 1) {
            player.setDeltaMovement(look.x * 0.24, player.getDeltaMovement().y * 0.5, look.z * 0.24);
            player.hurtMarked = true;
        }

        float pitch = 1.05f + Math.min(0.65f, hitNumber * 0.032f);
        level.playSound(null, player.blockPosition(),
                isFinalHit ? SoundEvents.PLAYER_ATTACK_CRIT : SoundEvents.PLAYER_ATTACK_SWEEP,
                SoundSource.PLAYERS, isFinalHit ? 1.0f : 0.85f, pitch);

        boolean armorPiercing = "vorpal_strike".equals(skillId)
                || "flashing_penetrator".equals(skillId)
                || "needle_thrust".equals(skillId)
                || "armor_piercer".equals(skillId)
                || "backstab_edge".equals(skillId)
                || "palm_breaker".equals(skillId)
                || "void_edge".equals(skillId)
                || "soul_divider".equals(skillId)
                || (isFinalHit && "final_burst".equals(skillId))
                || "shatter_impact".equals(skillId)
                || "iron_breaker".equals(skillId)
                || "guillotine".equals(skillId)
                || (isFinalHit && "the_eclipse".equals(skillId));
        boolean comboHoldStun = "embracer".equals(skillId)
                || "shadow_stitch".equals(skillId)
                || "crescent_moon".equals(skillId)
                || "star_splash".equals(skillId)
                || "quadruple_pain".equals(skillId)
                || "howling_octave".equals(skillId)
                || "nova_ascension".equals(skillId)
                || "tempest_dance".equals(skillId)
                || "final_burst".equals(skillId)
                || "starburst_stream".equals(skillId)
                || "the_eclipse".equals(skillId);

        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            double reachBonus = 1.0 + data.getNodeRank("phantom_step") * 0.10;
            double reach = skill.range() * reachBonus;
            double baseAttack = player.getAttributeValue(Attributes.ATTACK_DAMAGE);
            float masteryBonus = 1.0f + (data.getMasteryLevel(exec.category) - 1) * 0.015f;
            float comboBonus = 1.0f + (hitNumber - 1) * (0.04f + data.getComboDamageBonus() * 0.02f);
            float dualBonus = exec.category == WeaponCategory.DUAL_BLADES
                    ? 1.0f + data.getNodeRank("dual_synchronization") * 0.12f : 1.0f;
            float capstoneBonus = 1.0f + data.getNodeRank("aincrad_mastery") * 0.10f;

            float hitWeight = skill.getHitDamageMultiplier(exec.hitsExecuted);
            float damage = (float) (baseAttack * hitWeight
                    * masteryBonus * comboBonus * dualBonus * capstoneBonus);

            boolean isCrit = player.getRandom().nextFloat() < data.getCritChanceBonus();
            if (isCrit) {
                damage *= (1.5f + data.getCritDamageBonus());
            }

            if (isFinalHit && skill.hitCount() >= 4 && data.getNodeRank("astral_surge") > 0) {
                damage *= (1.0f + data.getNodeRank("astral_surge") * 0.25f);
            }

            Vec3 eyePos = player.getEyePosition();
            Vec3 lookVec = player.getLookAngle().normalize();
            double cosHalfArc = Math.cos(Math.toRadians(skill.arcDegrees() * 0.5));

            AABB box = player.getBoundingBox().inflate(reach, 2.2, reach);
            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, box,
                    e -> e != player && e.isAlive() && !e.isAlliedTo(player));

            boolean landedAnyHit = false;
            float slashRoll = (hitNumber % 2 == 0 ? -38.0f : 38.0f);
            int shardColor = isCrit ? 0xFACC15
                    : (exec.category == WeaponCategory.DUAL_BLADES && (hitNumber % 2 == 0)
                    ? skill.secondaryColorHex()
                    : skill.trailColorHex());
            for (LivingEntity target : targets) {
                Vec3 toTarget = target.position().add(0, target.getBbHeight() * 0.5, 0).subtract(eyePos);
                if (toTarget.length() > reach) {
                    continue;
                }
                if (skill.arcDegrees() < 350f && toTarget.normalize().dot(lookVec) < cosHalfArc) {
                    continue;
                }

                // Shield break & armor piercing for Vorpal Strike, Flashing Penetrator, Armor Piercer, and The Eclipse finisher
                if (armorPiercing && target instanceof Player targetPlayer && targetPlayer.isBlocking()) {
                    targetPlayer.disableShield(true);
                    level.playSound(null, target.blockPosition(), SoundEvents.SHIELD_BREAK, SoundSource.PLAYERS, 0.9f, 1.15f);
                }

                // Clear i-frames so every synchronized sword strike in multi-hit combos lands cleanly
                target.invulnerableTime = 0;
                Vec3 preHitVel = target.getDeltaMovement();
                float hitDamage = damage;
                if ("backstab_edge".equals(skillId)) {
                    Vec3 targetLook = target.getLookAngle();
                    Vec3 targetHoriz = new Vec3(targetLook.x, 0.0, targetLook.z);
                    Vec3 playerHoriz = new Vec3(lookVec.x, 0.0, lookVec.z);
                    if (targetHoriz.lengthSqr() > 1e-4 && playerHoriz.lengthSqr() > 1e-4
                            && targetHoriz.normalize().dot(playerHoriz.normalize()) > 0.15) {
                        hitDamage *= 1.30f;
                    }
                }
                float physicalPortion = armorPiercing ? hitDamage * 0.65f : hitDamage;
                boolean hurt = target.hurt(player.damageSources().playerAttack(player), physicalPortion);
                if (armorPiercing && target.isAlive()) {
                    target.invulnerableTime = 0;
                    hurt |= target.hurt(player.damageSources().indirectMagic(player, player), hitDamage * 0.35f);
                }

                if (hurt) {
                    landedAnyHit = true;
                    float lifesteal = data.getLifestealBonus();
                    if (lifesteal > 0f) {
                        player.heal(damage * lifesteal);
                    }

                    // Soft Lock-In on intermediate hits of multi-hit combos (dampens knockback by 85% + gently centers target)
                    if (!isFinalHit && skill.hitCount() >= 4) {
                        Vec3 postVel = target.getDeltaMovement();
                        Vec3 dampVel = new Vec3(
                                Mth.lerp(0.85, postVel.x, preHitVel.x),
                                Math.min(0.12, postVel.y),
                                Mth.lerp(0.85, postVel.z, preHitVel.z)
                        );
                        Vec3 anchor = player.position().add(lookVec.x * 2.2, 0.0, lookVec.z * 2.2);
                        Vec3 pull = anchor.subtract(target.position());
                        double dist = pull.horizontalDistance();
                        if (dist > 0.6 && dist < 4.0) {
                            Vec3 normPull = new Vec3(pull.x, 0.0, pull.z).normalize().scale(0.10);
                            dampVel = dampVel.add(normPull);
                        }
                        target.setDeltaMovement(dampVel);
                        target.hurtMarked = true;
                    }

                    // Per-skill impulse & status choreography from SAO specification
                    applySpecialSkillEffects(player, target, skillId, isFinalHit, comboHoldStun, hitNumber);

                    // Impact spark burst directly on struck enemy
                    ModNetwork.sendToTrackingAndSelf(target, new SpawnSlashEffectS2CPacket(
                            target.getX(), target.getY() + target.getBbHeight() * 0.55, target.getZ(),
                            player.getYRot(), slashRoll,
                            isFinalHit && !isCrit ? 0xFFFBEB : shardColor,
                            isFinalHit ? 1.45f : 1.15f,
                            isFinalHit && ("zetsu_kuu".equals(skillId) || "void_edge".equals(skillId) || "lightning_fall".equals(skillId) || "avalanche".equals(skillId)),
                            hitNumber
                    ));
                }
            }

            if (landedAnyHit || isFinalHit) {
                int xpPerTick = Math.max(2, skill.masteryXpReward() / Math.max(1, skill.hitCount()));
                awardMasteryXp(player, data, exec.category, xpPerTick);
                data.incrementCombo(level.getGameTime());
                PlayerSkillsCapability.syncToClient(player);
            }
        });
    }

    private static void applySpecialSkillEffects(
            ServerPlayer player,
            LivingEntity target,
            String skillId,
            boolean isFinalHit,
            boolean comboHoldStun,
            int hitNumber
    ) {
        Vec3 pushDir = target.position().subtract(player.position());
        Vec3 horizPush = new Vec3(pushDir.x, 0.0, pushDir.z);
        if (horizPush.lengthSqr() < 1e-4) {
            Vec3 look = player.getLookAngle();
            horizPush = new Vec3(look.x, 0.0, look.z);
        }
        if (horizPush.lengthSqr() > 1e-4) {
            horizPush = horizPush.normalize();
        }

        // Uppercut, Rising Dragon & Gale Slash (Ukifune): positive Y vertical launch
        if ("uppercut".equals(skillId) || "rising_dragon".equals(skillId) || "gale_slash".equals(skillId)) {
            Vec3 v = target.getDeltaMovement();
            double lift = "rising_dragon".equals(skillId) ? 0.56 : ("gale_slash".equals(skillId) ? 0.72 : 0.52);
            target.setDeltaMovement(v.x * 0.45 + horizPush.x * 0.25, Math.max("gale_slash".equals(skillId) ? 0.78 : 0.56, v.y + lift), v.z * 0.45 + horizPush.z * 0.25);
            target.hurtMarked = true;
            return;
        }

        // Starburst Stream hit 15 upward launch & The Eclipse wave 4 lift
        if (("starburst_stream".equals(skillId) && hitNumber == 15)
                || ("the_eclipse".equals(skillId) && hitNumber >= 20 && hitNumber <= 25)) {
            Vec3 v = target.getDeltaMovement();
            target.setDeltaMovement(v.x * 0.35, hitNumber == 15 ? 0.42 : 0.16, v.z * 0.35);
            target.hurtMarked = true;
            return;
        }

        // Combo stun/lock during multi-hit flurries, Shadow Stitch pin, Crescent Moon landing stun & Embracer grab
        if (comboHoldStun && (!isFinalHit || "embracer".equals(skillId) || "shadow_stitch".equals(skillId) || "crescent_moon".equals(skillId))) {
            int slowTicks = ("embracer".equals(skillId) || "shadow_stitch".equals(skillId) || "crescent_moon".equals(skillId)) ? 24 : 10;
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, slowTicks, 3, false, false, false));
            if (!isFinalHit) {
                return;
            }
        }

        // Strong finisher knockback for heavy / radial / ultimate finishes
        if (isFinalHit) {
            double kb = switch (skillId) {
                case "palm_breaker", "final_burst", "whirlwind_cleave" -> 1.55;
                case "whirlwind", "earthquake", "earthshaker", "whirling_edge", "titans_hand", "tempest_edge", "cyclone", "cyclone_kick", "savage_fulcrum", "nova_ascension", "tempest_dance", "soul_divider", "starburst_stream", "the_eclipse" -> 1.15;
                case "back_rush", "avalanche", "guillotine", "dragon_fang", "iron_breaker", "shatter_impact", "lightning_fall", "meteor_break", "meteor_kick", "rage_spike", "sonic_leap", "crimson_arc", "sonic_blade" -> 0.92;
                case "slant", "vertical", "horizontal_square", "sharp_nail", "vorpal_strike", "crescent_slash", "viper_fang", "flashing_penetrator", "star_splash", "pierce_fang", "flash_dagger", "backstab_edge", "flash_draw", "crescent_moon", "phantom_cut", "gale_slash", "void_edge", "zetsu_kuu", "cross_slash" -> 0.65;
                case "double_circular", "quadruple_pain", "linear", "needle_thrust", "quick_thrust", "shadow_stitch", "twin_fang", "flash_strike" -> 0.45;
                default -> 0.0;
            };
            if (kb > 0.0) {
                target.setDeltaMovement(horizPush.x * kb, Math.max(0.26, kb * 0.28), horizPush.z * kb);
                target.hurtMarked = true;
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerHurtWhileGuarding(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ActiveGuardState guard = DEFENSIVE_GUARDS.get(player.getUUID());
        if (guard == null) {
            return;
        }
        // Spinning Shield blocks physical, fire & frost breath, but is ineffective against lightning & poison/magic per SAO canon
        boolean isCrossBlockSkill = "cross_block".equals(guard.skill.id());
        if (!isCrossBlockSkill && (event.getSource().is(net.minecraft.tags.DamageTypeTags.IS_LIGHTNING)
                || event.getSource().is(net.minecraft.world.damagesource.DamageTypes.MAGIC))) {
            return;
        }
        // Check frontal 160-deg sector for Cross Block / Spinning Shield
        if (event.getSource().getSourcePosition() != null) {
            Vec3 toSource = event.getSource().getSourcePosition().subtract(player.position());
            Vec3 horiz = new Vec3(toSource.x, 0.0, toSource.z);
            Vec3 look = new Vec3(player.getLookAngle().x, 0.0, player.getLookAngle().z);
            if (horiz.lengthSqr() > 1e-4 && look.lengthSqr() > 1e-4) {
                double cosHalf = Math.cos(Math.toRadians(80.0));
                if (horiz.normalize().dot(look.normalize()) < cosHalf) {
                    return;
                }
            }
        }

        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            float rawAmount = event.getAmount();
            boolean isCrossBlock = "cross_block".equals(guard.skill.id());
            boolean perfectParry = isCrossBlock && guard.elapsedTicks >= 2 && guard.elapsedTicks <= 7;

            if (perfectParry) {
                event.setAmount(0.0f);
                event.setCanceled(true);
                player.setDeltaMovement(Vec3.ZERO);
                player.hurtMarked = true;

                // 40% cooldown refund on Perfect Cross Block Parry
                long nowTick = player.level().getGameTime();
                long rem = data.getRemainingCooldown(guard.skill.id(), nowTick);
                if (rem > 0L) {
                    data.setCooldown(guard.skill.id(), nowTick + Math.round(rem * 0.60));
                    PlayerSkillsCapability.syncToClient(player);
                }

                if (event.getSource().getEntity() instanceof LivingEntity attacker) {
                    attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 16, 4, false, false, true));
                    attacker.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 16, 1, false, false, true));
                    Vec3 away = attacker.position().subtract(player.position());
                    Vec3 horizAway = new Vec3(away.x, 0.0, away.z);
                    if (horizAway.lengthSqr() > 1e-4) {
                        horizAway = horizAway.normalize();
                        attacker.setDeltaMovement(horizAway.x * 0.65, 0.22, horizAway.z * 0.65);
                        attacker.hurtMarked = true;
                    }
                    float reflected = Math.max(2.0f, rawAmount * (0.25f + data.getNodeRank("iron_parry") * 0.12f));
                    attacker.hurt(player.damageSources().thorns(player), reflected);
                }
            } else {
                float baseBlock = isCrossBlock ? 0.85f : 0.55f;
                float blockRatio = Mth.clamp(baseBlock + data.getNodeRank("iron_parry") * 0.08f, baseBlock, 0.94f);
                float reflected = event.getAmount() * (0.20f + data.getNodeRank("iron_parry") * 0.12f);
                event.setAmount(event.getAmount() * (1.0f - blockRatio));

                if (isCrossBlock) {
                    Vec3 back = player.getLookAngle();
                    Vec3 slide = new Vec3(-back.x, 0.0, -back.z);
                    if (slide.lengthSqr() > 1e-4) {
                        slide = slide.normalize().scale(0.32);
                        player.setDeltaMovement(slide.x, player.getDeltaMovement().y, slide.z);
                        player.hurtMarked = true;
                    }
                }

                if (event.getSource().getEntity() instanceof LivingEntity attacker) {
                    attacker.hurt(player.damageSources().thorns(player), reflected);
                }
            }

            Vec3 look = player.getLookAngle().normalize();
            Vec3 shieldPos = player.position().add(look.scale(0.85)).add(0.0, 1.15, 0.0);
            ModNetwork.sendToTrackingAndSelf(player, new SpawnSlashEffectS2CPacket(
                    shieldPos.x, shieldPos.y, shieldPos.z,
                    player.getYRot(), 0.0f, guard.skill.trailColorHex(),
                    isCrossBlock ? 1.25f : 1.6f, !isCrossBlock, perfectParry ? 2 : 1,
                    isCrossBlock ? SpawnSlashEffectS2CPacket.TYPE_HEX_BARRIER : SpawnSlashEffectS2CPacket.TYPE_DEFAULT
            ));
            player.serverLevel().playSound(null, player.blockPosition(),
                    SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, perfectParry ? 0.75f : 0.48f, perfectParry ? 1.95f : 1.65f);
        });
    }

    private static void awardMasteryXp(ServerPlayer player, PlayerSkillsData data, WeaponCategory category, int baseXp) {
        int scaledXp = Math.round(baseXp * data.getMasteryXpMultiplier());
        boolean leveledUp = data.addMasteryXp(category, scaledXp);
        if (leveledUp) {
            player.serverLevel().playSound(null, player.blockPosition(),
                    SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.9f, 1.25f);
            player.displayClientMessage(
                    Component.translatable("message.servermod_skills.mastery_levelup",
                            category.getDisplayName(), data.getMasteryLevel(category))
                            .withStyle(ChatFormatting.GOLD),
                    false
            );
        }
    }

    private static final class ActiveGuardState {
        final SwordSkill skill;
        final WeaponCategory category;
        final int initialHotbarSlot;
        int ticksLeft;
        int elapsedTicks = 0;

        ActiveGuardState(SwordSkill skill, WeaponCategory category, int initialHotbarSlot, int ticksLeft) {
            this.skill = skill;
            this.category = category;
            this.initialHotbarSlot = initialHotbarSlot;
            this.ticksLeft = ticksLeft;
        }
    }

    private static final class ActiveSkillExecution {
        final SwordSkill skill;
        final WeaponCategory category;
        final int initialHotbarSlot;
        final int windupTicks;
        final int hitIntervalTicks;
        final int recoveryTicks;
        int elapsedTicks = 0;
        int hitsExecuted = 0;
        int nextHitTick;

        ActiveSkillExecution(
                SwordSkill skill,
                WeaponCategory category,
                int initialHotbarSlot,
                int windupTicks,
                int hitIntervalTicks,
                int recoveryTicks
        ) {
            this.skill = skill;
            this.category = category;
            this.initialHotbarSlot = initialHotbarSlot;
            this.windupTicks = windupTicks;
            this.hitIntervalTicks = hitIntervalTicks;
            this.recoveryTicks = recoveryTicks;
            this.nextHitTick = skill.getHitTick(0, windupTicks);
        }
    }
}
