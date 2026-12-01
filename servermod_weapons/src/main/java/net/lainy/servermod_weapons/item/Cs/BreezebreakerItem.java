package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class BreezebreakerItem extends GeoSwordItem {
    public BreezebreakerItem() {
        super(Tiers.NETHERITE, 10, -2.0F, new Item.Properties().stacksTo(1));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<BreezebreakerItem>(new DefaultedItemGeoModel<BreezebreakerItem>(new ResourceLocation("servermod_weapons", "breezebreaker")) {
            @Override
            public ResourceLocation getAnimationResource(BreezebreakerItem object) {
                return new ResourceLocation("servermod_weapons", "animations/weapon.animation.json");
            }
        });
    }
}