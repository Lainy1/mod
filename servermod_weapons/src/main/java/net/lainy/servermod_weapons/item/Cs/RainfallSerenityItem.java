package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class RainfallSerenityItem extends GeoBowItem {
    public RainfallSerenityItem() {
        super(new Item.Properties().stacksTo(1).durability(384));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<RainfallSerenityItem>(new DefaultedItemGeoModel<RainfallSerenityItem>(new ResourceLocation("servermod_weapons", "rainfall_serenity")) {
            @Override
            public ResourceLocation getAnimationResource(RainfallSerenityItem object) {
                return new ResourceLocation("servermod_weapons", "animations/rainfall_turret.animation.json");
            }
        });
    }
}