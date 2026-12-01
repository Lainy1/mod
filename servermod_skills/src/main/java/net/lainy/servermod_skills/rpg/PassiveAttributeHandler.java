package net.lainy.servermod_skills.rpg;

import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.UUID;

/**
 * Applies passive Skill Tree bonuses to player attributes and normal melee combat,
 * and grants Weapon Mastery XP on standard weapon hits.
 */
public final class PassiveAttributeHandler {
    private static final UUID ATTACK_SPEED_MODIFIER_ID = UUID.fromString("92f0b531-2081-41c0-8c88-3f4a07152e11");
    private static final UUID KNOCKBACK_RES_MODIFIER_ID = UUID.fromString("65c4d218-f941-4d7f-b628-4d91a54ce602");

    private PassiveAttributeHandler() {
    }

    public static void applyPassiveModifiers(ServerPlayer player) {
        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            AttributeInstance attackSpeed = player.getAttribute(Attributes.ATTACK_SPEED);
            if (attackSpeed != null) {
                attackSpeed.removeModifier(ATTACK_SPEED_MODIFIER_ID);
                double bonus = data.getAttackSpeedBonus();
                if (bonus > 0.0) {
                    attackSpeed.addPermanentModifier(new AttributeModifier(
                            ATTACK_SPEED_MODIFIER_ID,
                            "servermod_skills_swift_blade",
                            bonus,
                            AttributeModifier.Operation.MULTIPLY_TOTAL
                    ));
                }
            }

            AttributeInstance kbRes = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
            if (kbRes != null) {
                kbRes.removeModifier(KNOCKBACK_RES_MODIFIER_ID);
                double kbBonus = data.getNodeRank("phantom_step") * 0.12;
                if (kbBonus > 0.0) {
                    kbRes.addPermanentModifier(new AttributeModifier(
                            KNOCKBACK_RES_MODIFIER_ID,
                            "servermod_skills_phantom_step",
                            kbBonus,
                            AttributeModifier.Operation.ADDITION
                    ));
                }
            }
        });
    }

    @SubscribeEvent
    public static void onMeleeHit(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }
        WeaponCategory category = WeaponCategory.resolveActiveCategory(player);
        if (category == null) {
            return;
        }

        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            long gameTime = player.level().getGameTime();
            data.incrementCombo(gameTime);

            float damage = event.getAmount();
            float masteryBonus = 1.0f + (data.getMasteryLevel(category) - 1) * 0.01f;
            float comboMultiplier = 1.0f + Math.min(10, data.getComboCounter(gameTime)) * (data.getComboDamageBonus() * 0.05f);
            damage *= masteryBonus * comboMultiplier;

            if (player.getRandom().nextFloat() < data.getCritChanceBonus()) {
                damage *= (1.4f + data.getCritDamageBonus());
            }

            event.setAmount(damage);

            float lifesteal = data.getLifestealBonus();
            if (lifesteal > 0f) {
                player.heal(damage * lifesteal);
            }

            int xpGain = Math.max(4, Math.round(8 * data.getMasteryXpMultiplier()));
            data.addMasteryXp(category, xpGain);
            PlayerSkillsCapability.syncToClient(player);
        });
    }
}
