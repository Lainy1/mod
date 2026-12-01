package net.lainy.servermod_weapons.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class NetheriteSmithhammerItem extends GeoSmithhammerItem {
    public NetheriteSmithhammerItem() {
        super(Tiers.NETHERITE, 10, -3.0F, new Item.Properties().fireResistant());
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<NetheriteSmithhammerItem>(new DefaultedItemGeoModel<NetheriteSmithhammerItem>(new ResourceLocation("servermod_weapons", "smithhammer/netherite_smithhammer")) {
            @Override
            public ResourceLocation getAnimationResource(NetheriteSmithhammerItem object) {
                return new ResourceLocation("servermod_weapons", "animations/smithhammer/smithhammer.animation.json");
            }
        });
    }
}