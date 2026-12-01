package net.lainy.servermod_weapons.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class DiamondSmithhammerItem extends GeoSmithhammerItem {
    public DiamondSmithhammerItem() {
        super(Tiers.DIAMOND, 8, -3.0F, new Item.Properties());
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<DiamondSmithhammerItem>(new DefaultedItemGeoModel<DiamondSmithhammerItem>(new ResourceLocation("servermod_weapons", "smithhammer/diamond_smithhammer")) {
            @Override
            public ResourceLocation getAnimationResource(DiamondSmithhammerItem object) {
                return new ResourceLocation("servermod_weapons", "animations/smithhammer/smithhammer.animation.json");
            }
        });
    }
}