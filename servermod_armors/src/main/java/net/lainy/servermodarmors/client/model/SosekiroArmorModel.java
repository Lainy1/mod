package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.SosekiroArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SosekiroArmorModel extends GeoModel<SosekiroArmorItem> {
    @Override
    public ResourceLocation getModelResource(SosekiroArmorItem object) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/so_sekiro.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SosekiroArmorItem object) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/so_sekiro.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SosekiroArmorItem animatable) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "animations/so_sekiro.animation.json");
    }
}

