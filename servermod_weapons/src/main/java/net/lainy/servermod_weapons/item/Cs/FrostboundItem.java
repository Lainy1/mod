package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class FrostboundItem extends GeoSwordItem {
    public FrostboundItem() {
        super(Tiers.NETHERITE, 13, -2.6F, new Item.Properties().stacksTo(1));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<FrostboundItem>(new DefaultedItemGeoModel<FrostboundItem>(new ResourceLocation("servermod_weapons", "frostbound")) {
            @Override
            public ResourceLocation getAnimationResource(FrostboundItem object) {
                return new ResourceLocation("servermod_weapons", "animations/weapon.animation.json");
            }
        });
    }
}