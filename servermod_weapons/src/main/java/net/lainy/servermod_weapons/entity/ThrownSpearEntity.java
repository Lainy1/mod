package net.lainy.servermod_weapons.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;

import java.util.List;

public class ThrownSpearEntity extends Entity {
    private final ItemStack spearStack;
    private int lifetime = 0;
    private LivingEntity owner;

    public ThrownSpearEntity(EntityType<? extends ThrownSpearEntity> type, Level level) {
        super(type, level);
        this.spearStack = ItemStack.EMPTY;
    }

    public ThrownSpearEntity(EntityType<? extends ThrownSpearEntity> type, Level level, LivingEntity shooter, ItemStack stack) {
        super(type, level);
        this.spearStack = stack.copy();
        this.owner = shooter;
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        this.setDeltaMovement(shooter.getLookAngle().x * 0.8, shooter.getLookAngle().y * 0.8, shooter.getLookAngle().z * 0.8);
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(net.minecraft.nbt.CompoundTag nbt) {
    }

    @Override
    protected void addAdditionalSaveData(net.minecraft.nbt.CompoundTag nbt) {
    }

    public LivingEntity getOwner() {
        return this.owner;
    }

    public ItemStack getItem() {
        return this.spearStack;
    }

    @Override
    public void tick() {
        super.tick();
        lifetime++;

        Vec3 movement = this.getDeltaMovement();
        Vec3 pos = this.position();
        Vec3 newPos = pos.add(movement);

        // Check for block collisions at the new position
        BlockPos blockPos = new BlockPos((int) newPos.x, (int) newPos.y, (int) newPos.z);
        BlockState blockState = this.level().getBlockState(blockPos);
        VoxelShape shape = blockState.getCollisionShape(this.level(), blockPos, CollisionContext.of(this));
        
        boolean hitBlock = !shape.isEmpty();
        if (hitBlock) {
            BlockHitResult hitResult = new BlockHitResult(newPos, Direction.DOWN, blockPos, false);
            this.onHitBlock(hitResult);
        } else {
            this.setPos(newPos);

            List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.5));
            for (LivingEntity entity : entities) {
                if (entity != this.getOwner() || lifetime > 5) {
                    this.onHitEntity(new EntityHitResult(entity));
                    break;
                }
            }
        }

        if (lifetime > 600) {
            if (!this.level().isClientSide() && !this.spearStack.isEmpty()) {
                ItemEntity entity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.spearStack.copy());
                entity.setPickUpDelay(0);
                this.level().addFreshEntity(entity);
            }
            this.discard();
        }
    }

    public void onHitBlock(BlockHitResult result) {
        if (!this.level().isClientSide() && !this.spearStack.isEmpty()) {
            ItemEntity entity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.spearStack.copy());
            entity.setPickUpDelay(0);
            this.level().addFreshEntity(entity);
        }
        this.discard();
    }

    public void onHitEntity(EntityHitResult result) {
        if (result.getEntity() != null) {
            result.getEntity().hurt(damageSources().generic(), 4.0f);
        }
        if (!this.level().isClientSide() && !this.spearStack.isEmpty()) {
            ItemEntity entity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.spearStack.copy());
            entity.setPickUpDelay(0);
            this.level().addFreshEntity(entity);
        }
        this.discard();
    }
}
