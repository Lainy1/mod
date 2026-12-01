package net.lainy.servermod_weapons.item;

import software.bernie.geckolib.model.GeoModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;

public class ReverseGunModel extends GeoModel<ReverseGunItem> {
    
    @Override
    public ResourceLocation getModelResource(ReverseGunItem object) {
        return new ResourceLocation("servermod_weapons", "geo/item/reversegun.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ReverseGunItem object) {
        return new ResourceLocation("servermod_weapons", "textures/item/reversegun.png");
    }

    @Override
    public ResourceLocation getAnimationResource(ReverseGunItem animatable) {
        // Заглушка, пока не сделаешь анимации вращения ротора
        return new ResourceLocation("servermod_weapons", "animations/reversegun.animation.json");
    }

    @Override
    public void setCustomAnimations(ReverseGunItem animatable, long instanceId, software.bernie.geckolib.core.animation.AnimationState<ReverseGunItem> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);
    }

    @Override
    public RenderType getRenderType(ReverseGunItem animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(getTextureResource(animatable));
    }
}