package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.DoomItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DoomModel extends GeoModel<DoomItem> {
    @Override
    public ResourceLocation getModelResource(DoomItem object) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/doom.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DoomItem object) {
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/doom.png");
    }

    @Override
    public ResourceLocation getAnimationResource(DoomItem animatable) {
        return null;
    }
}

