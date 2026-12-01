package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class PoltergeistItem extends GeoAxeItem {
    public PoltergeistItem() {
        super(Tiers.NETHERITE, 15, -3.2F, new Item.Properties().stacksTo(1));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<PoltergeistItem>(new DefaultedItemGeoModel<PoltergeistItem>(new ResourceLocation("servermod_weapons", "poltergeist")) {
            @Override
            public ResourceLocation getAnimationResource(PoltergeistItem object) {
                return new ResourceLocation("servermod_weapons", "animations/weapon.animation.json");
            }
        });
    }
}