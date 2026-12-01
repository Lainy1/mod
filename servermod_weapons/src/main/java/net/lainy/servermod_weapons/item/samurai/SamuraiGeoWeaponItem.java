package net.lainy.servermod_weapons.item.samurai;

import net.lainy.servermod_weapons.ServermodWeapons;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class SamuraiGeoWeaponItem extends SwordItem implements GeoItem {
    private static final ResourceLocation EMPTY_ANIMATION =
            new ResourceLocation(ServermodWeapons.MOD_ID, "animations/samurai/weapon_empty.animation.json");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ResourceLocation modelLocation;
    private final ResourceLocation textureLocation;

    public SamuraiGeoWeaponItem(Tier tier, int attackDamageModifier, float attackSpeedModifier,
                                Item.Properties properties, String geoName, String textureName) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.modelLocation = new ResourceLocation(ServermodWeapons.MOD_ID, "geo/samurai/" + geoName + ".geo.json");
        this.textureLocation = new ResourceLocation(ServermodWeapons.MOD_ID, "textures/weapon/samurai/" + textureName + ".png");
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = new GeoItemRenderer<>(new GeoModel<SamuraiGeoWeaponItem>() {
                        @Override
                        public ResourceLocation getModelResource(SamuraiGeoWeaponItem animatable) {
                            return animatable.modelLocation;
                        }

                        @Override
                        public ResourceLocation getTextureResource(SamuraiGeoWeaponItem animatable) {
                            return animatable.textureLocation;
                        }

                        @Override
                        public ResourceLocation getAnimationResource(SamuraiGeoWeaponItem animatable) {
                            return EMPTY_ANIMATION;
                        }
                    });
                }
                return this.renderer;
            }
        });
    }
}
