package net.lainy.servermod_weapons.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class IronSmithhammerItem extends GeoSmithhammerItem {
    public IronSmithhammerItem() {
        super(Tiers.IRON, 6, -3.2F, new Item.Properties());
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<IronSmithhammerItem>(new DefaultedItemGeoModel<IronSmithhammerItem>(new ResourceLocation("servermod_weapons", "smithhammer/iron_smithhammer")) {
            @Override
            public ResourceLocation getAnimationResource(IronSmithhammerItem object) {
                return new ResourceLocation("servermod_weapons", "animations/smithhammer/smithhammer.animation.json");
            }
        });
    }
}