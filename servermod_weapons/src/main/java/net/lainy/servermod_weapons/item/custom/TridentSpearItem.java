package net.lainy.servermod_weapons.item.custom;

import net.lainy.servermod_weapons.ServermodWeapons;
import net.lainy.servermod_weapons.entity.ThrownSpearEntity;
import net.lainy.servermod_weapons.entity.ModEntityTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class TridentSpearItem extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String modelPath;
    private final String animationPath;

    public TridentSpearItem(Item.Properties properties, String modelPath, String animationPath) {
        super(properties.stacksTo(1));
        this.modelPath = modelPath;
        this.animationPath = animationPath;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeCharged) {
        if (entityLiving instanceof Player player) {
            int useDuration = this.getUseDuration(stack);
            int charge = useDuration - timeCharged;
            float power = getPowerForTime(charge);
            if (power >= 1.0F && !level.isClientSide()) {
                ItemStack throwStack = stack.copy();
                throwStack.setCount(1);
                ThrownSpearEntity spear = new ThrownSpearEntity(ModEntityTypes.THROWN_SPEAR.get(), level, player, throwStack);
                spear.setPos(player.getX(), player.getEyeY() - 0.1, player.getZ());
                Vec3 look = player.getLookAngle();
                spear.setDeltaMovement(look.x * power * 1.5, look.y * power * 1.5, look.z * power * 1.5);
                level.addFreshEntity(spear);
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0f, 1.0f);
                stack.shrink(1);
            }
        }
    }

    public static float getPowerForTime(int charge) {
        float f = (float) charge / 20.0F;
        f = (f * f + f * 2.0F) / 3.0F;
        if (f > 1.0F) {
            f = 1.0F;
        }
        return f;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle", 0, state -> state.setAndContinue(RawAnimation.begin().thenLoop("idle"))));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new software.bernie.geckolib.renderer.GeoItemRenderer<TridentSpearItem>(
                    new software.bernie.geckolib.model.DefaultedItemGeoModel<TridentSpearItem>(
                        new net.minecraft.resources.ResourceLocation("servermod_weapons", modelPath)
                    ) {
                        @Override
                        public net.minecraft.resources.ResourceLocation getAnimationResource(TridentSpearItem object) {
                            return new net.minecraft.resources.ResourceLocation("servermod_weapons", animationPath);
                        }
                    }
                );
            }
        });
    }
}
