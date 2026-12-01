package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.resources.ResourceLocation;

public class CrescentiaItem extends GeoSwordItem {
    public CrescentiaItem() {
        super(Tiers.NETHERITE, 14, -2.8F, new Item.Properties().stacksTo(1));
    }

    @Override
    protected BlockEntityWithoutLevelRenderer createRenderer() {
        return new GeoItemRenderer<CrescentiaItem>(new DefaultedItemGeoModel<CrescentiaItem>(new ResourceLocation("servermod_weapons", "crescentia")) {
            @Override
            public ResourceLocation getAnimationResource(CrescentiaItem object) {
                return new ResourceLocation("servermod_weapons", "animations/crescentia_dragon.animation.json");
            }
        });
    }
}