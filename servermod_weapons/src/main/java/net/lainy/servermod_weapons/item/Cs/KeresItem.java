package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class KeresItem extends GeoSwordItem {
    public KeresItem() {
        super(Tiers.NETHERITE, 18, -3.0F, new Item.Properties().stacksTo(1));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<KeresItem>(new DefaultedItemGeoModel<KeresItem>(new ResourceLocation("servermod_weapons", "keres")) {
            @Override
            public ResourceLocation getAnimationResource(KeresItem object) {
                return new ResourceLocation("servermod_weapons", "animations/keres_slash.animation.json");
            }
        });
    }
}