package net.lainy.servermod_weapons.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GoldenSmithhammerItem extends GeoSmithhammerItem {
    public GoldenSmithhammerItem() {
        super(Tiers.GOLD, 4, -3.2F, new Item.Properties());
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<GoldenSmithhammerItem>(new DefaultedItemGeoModel<GoldenSmithhammerItem>(new ResourceLocation("servermod_weapons", "smithhammer/golden_smithhammer")) {
            @Override
            public ResourceLocation getAnimationResource(GoldenSmithhammerItem object) {
                return new ResourceLocation("servermod_weapons", "animations/smithhammer/smithhammer.animation.json");
            }
        });
    }
}