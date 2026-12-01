package net.lainy.servermod_weapons.item.samurai;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;

public class SpiritKatanaItem extends SwordItem {
    public enum SpiritType {
        ONI,
        KITSUNE,
        KITSUNE_BLUE,
        AKANAME,
        JOROGUMO
    }

    private final SpiritType spiritType;

    public SpiritKatanaItem(Tier tier, int attackDamageModifier, float attackSpeedModifier,
                            Item.Properties properties, SpiritType spiritType) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.spiritType = spiritType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            int cooldown;
            MobEffect buff;
            int duration;
            int amplifier;
            switch (this.spiritType) {
                case AKANAME -> {
                    cooldown = 400;
                    buff = MobEffects.REGENERATION;
                    duration = 200;
                    amplifier = 1;
                }
                case JOROGUMO -> {
                    cooldown = 600;
                    buff = MobEffects.MOVEMENT_SPEED;
                    duration = 400;
                    amplifier = 1;
                }
                default -> {
                    cooldown = 600;
                    buff = MobEffects.FIRE_RESISTANCE;
                    duration = 400;
                    amplifier = 0;
                }
            }
            player.addEffect(new MobEffectInstance(buff, duration, amplifier, false, false, true));
            player.getCooldowns().addCooldown(this, cooldown);
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        if (entity instanceof LivingEntity target && !player.level().isClientSide) {
            switch (this.spiritType) {
                case ONI -> {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1));
                    target.setSecondsOnFire(10);
                }
                case KITSUNE, KITSUNE_BLUE -> {
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 1));
                    target.setSecondsOnFire(10);
                }
                case AKANAME -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                case JOROGUMO -> {
                    target.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 1));
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1));
                }
            }
        }
        return super.onLeftClickEntity(stack, player, entity);
    }
}
