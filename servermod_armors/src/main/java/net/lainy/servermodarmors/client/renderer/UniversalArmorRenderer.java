package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.UniversalArmorModel;
import net.lainy.servermodarmors.item.UniversalArmorItem;
import net.minecraft.client.model.HumanoidModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class UniversalArmorRenderer extends GeoArmorRenderer<UniversalArmorItem> {
    public UniversalArmorRenderer() {
        super(new UniversalArmorModel());
    }

    @Override
    protected void applyBaseTransformations(HumanoidModel<?> baseModel) {
        super.applyBaseTransformations(baseModel);

        GeoBone rightBoot = this.getGeoModel().getBone("armorRightBoot").orElse(null);
        GeoBone leftBoot = this.getGeoModel().getBone("armorLeftBoot").orElse(null);

        // When SmoothPlayerAnimations (spa_packs) GeoArmorBend is active, super.applyBaseTransformations
        // intentionally leaves all GeoBones in rest pose (0,0,0) so vertex-skinning bends boots cleanly.
        if (net.minecraftforge.fml.ModList.get().isLoaded("spa_packs")
                && (rightBoot == null || (rightBoot.getRotX() == 0.0F && rightBoot.getRotY() == 0.0F && rightBoot.getRotZ() == 0.0F))
                && (leftBoot == null || (leftBoot.getRotX() == 0.0F && leftBoot.getRotY() == 0.0F && leftBoot.getRotZ() == 0.0F))) {
            return;
        }

        // Передаем ПРАВОМУ ботинку анимацию ЛЕВОЙ ноги (исправляем отзеркаливание)
        if (rightBoot != null) {
            rightBoot.updateRotation(baseModel.leftLeg.xRot, baseModel.leftLeg.yRot, baseModel.leftLeg.zRot);
        }

        // Передаем ЛЕВОМУ ботинку анимацию ПРАВОЙ ноги
        if (leftBoot != null) {
            leftBoot.updateRotation(baseModel.rightLeg.xRot, baseModel.rightLeg.yRot, baseModel.rightLeg.zRot);
        }
    }
}
