package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public abstract class GeoBabylonSwordItem extends SwordItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String animationPath;
    private final String modelPath;

    public GeoBabylonSwordItem(Tiers tier, int attackDamageModifier, float attackSpeedModifier, Item.Properties properties, String modelPath, String animationPath) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.modelPath = modelPath;
        this.animationPath = animationPath;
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
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = createRenderer();
                }
                return this.renderer;
            }
        });
    }

    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new software.bernie.geckolib.renderer.GeoItemRenderer<GeoBabylonSwordItem>(
            new software.bernie.geckolib.model.DefaultedItemGeoModel<GeoBabylonSwordItem>(
                new net.minecraft.resources.ResourceLocation("servermod_weapons", modelPath)
            ) {
                @Override
                public net.minecraft.resources.ResourceLocation getAnimationResource(GeoBabylonSwordItem object) {
                    return new net.minecraft.resources.ResourceLocation("servermod_weapons", animationPath);
                }
            }
        );
    }
}