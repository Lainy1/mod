package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.SmittenArmorItem;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SmittenArmorModel extends GeoModel<SmittenArmorItem> {
    @Override
    public ResourceLocation getModelResource(SmittenArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/smitten_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SmittenArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/smitten_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SmittenArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "animations/smitten_armor.animation.json");
    }

    @Override
    public RenderType getRenderType(SmittenArmorItem animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(getTextureResource(animatable));
    }
}
