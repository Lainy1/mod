package net.lainy.servermod_weapons.item.samurai;

import net.lainy.servermod_weapons.entity.ThrownSamuraiProjectile;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;

public class KunaiWeaponItem extends SwordItem {
    private final float throwDamage;

    public KunaiWeaponItem(Tier tier, int attackDamageModifier, float attackSpeedModifier,
                           Item.Properties properties, float throwDamage) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.throwDamage = throwDamage;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 0.7F, 1.3F);
        if (!level.isClientSide) {
            ThrownSamuraiProjectile projectile = new ThrownSamuraiProjectile(level, player, stack, this.throwDamage);
            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 2.2F, 0.8F);
            level.addFreshEntity(projectile);
            if (!player.getAbilities().instabuild) {
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            }
        }
        player.getCooldowns().addCooldown(this, 20);
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
