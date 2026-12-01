package net.lainy.servermodarmors.item; 
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CustomArmorModel extends GeoModel<CustomGeoArmorItem> {
    private final String modelName;
    private final String texturePath;

    public CustomArmorModel(String modelName) {
        this(modelName, "item/" + modelName);
    }

    public CustomArmorModel(String modelName, String texturePath) {
        this.modelName = modelName;
        this.texturePath = texturePath;
    }

    @Override
    public ResourceLocation getModelResource(CustomGeoArmorItem animatable) {
        return new ResourceLocation("servermod_armors", "geo/" + this.modelName + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CustomGeoArmorItem animatable) {
        return new ResourceLocation("servermod_armors", "textures/" + this.texturePath + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(CustomGeoArmorItem animatable) {
        return new ResourceLocation("servermod_armors", "animations/empty.animation.json");
    }

    @Override
    public RenderType getRenderType(CustomGeoArmorItem animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(getTextureResource(animatable));
    }
}
