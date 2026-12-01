package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.SamuraiGeoArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SamuraiGeoArmorModel extends GeoModel<SamuraiGeoArmorItem> {
    private static final ResourceLocation EMPTY_ANIMATION =
            new ResourceLocation(ServermodAddon.MOD_ID, "animations/samurai/armor_empty.animation.json");

    @Override
    public ResourceLocation getModelResource(SamuraiGeoArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/samurai/" + animatable.getGeoName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SamuraiGeoArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/samurai/" + animatable.getTextureName() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(SamuraiGeoArmorItem animatable) {
        return EMPTY_ANIMATION;
    }
}
