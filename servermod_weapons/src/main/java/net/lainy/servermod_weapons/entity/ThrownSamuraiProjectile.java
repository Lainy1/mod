package net.lainy.servermod_weapons.entity;

import net.lainy.servermod_weapons.init.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ThrownSamuraiProjectile extends ThrowableItemProjectile {
    private float damage = 5.0F;

    public ThrownSamuraiProjectile(EntityType<? extends ThrownSamuraiProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public ThrownSamuraiProjectile(Level level, LivingEntity shooter, ItemStack stack, float damage) {
        super(ModEntityTypes.THROWN_SAMURAI_PROJECTILE.get(), shooter, level);
        this.setItem(stack.copyWithCount(1));
        this.damage = damage;
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.item_shuriken.get();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), this.damage);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Damage", this.damage);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Damage")) {
            this.damage = tag.getFloat("Damage");
        }
    }
}
