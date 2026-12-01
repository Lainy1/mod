package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.DoomModel;
import net.lainy.servermodarmors.item.DoomItem;
import net.minecraft.client.model.HumanoidModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class DoomRenderer extends GeoArmorRenderer<DoomItem> {
    public DoomRenderer() {
        super(new DoomModel());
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

        // Передаем правильную анимацию шагов на ботинки
        if (rightBoot != null) {
            rightBoot.updateRotation(baseModel.leftLeg.xRot, baseModel.leftLeg.yRot, baseModel.leftLeg.zRot);
        }

        if (leftBoot != null) {
            leftBoot.updateRotation(baseModel.rightLeg.xRot, baseModel.rightLeg.yRot, baseModel.rightLeg.zRot);
        }
    }
}
