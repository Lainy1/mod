package net.lainy.servermod_weapons.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

public class TotemItem extends Item {
    private final MobEffectInstance[] effects;
    private final int cooldown;

    public TotemItem(Properties properties, MobEffectInstance[] effects, int cooldown) {
        super(properties);
        this.effects = effects;
        this.cooldown = cooldown;
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return false;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide && entity instanceof LivingEntity living && living.getHealth() <= 0.1F) {
            // Check if totem effect already applied (using a custom tag)
            if (!living.hasEffect(MobEffects.REGENERATION) || living.getEffect(MobEffects.REGENERATION).getDuration() < 100) {
                living.addEffect(new MobEffectInstance(MobEffects.REGENERATION, cooldown * 20, 0, false, false));
                if (effects != null) {
                    for (MobEffectInstance effect : effects) {
                        living.addEffect(new MobEffectInstance(effect.getEffect(), effect.getDuration(), effect.getAmplifier(), false, false));
                    }
                }
                if (living instanceof Player player && !player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                stack.setDamageValue(0);
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }
}