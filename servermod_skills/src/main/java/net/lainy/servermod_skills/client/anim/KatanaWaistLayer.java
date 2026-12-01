package net.lainy.servermod_skills.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/**
 * Player render layer that mounts a 3D Katana Scabbard (Saya / Ножны) cleanly on the player's
 * waist whenever a Katana weapon is held — showing the seated hilt + tsuba when sheathed in
 * the Iaijutsu stance, and leaving the empty scabbard at the hip while slashing or using skills.
 *
 * Attaches via body.translateAndRotate(poseStack), syncing seamlessly with SmoothPlayerAnimations.
 */
@OnlyIn(Dist.CLIENT)
public class KatanaWaistLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public KatanaWaistLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            AbstractClientPlayer player,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (player.isInvisible() || player.isSpectator() || !player.isAlive()) {
            return;
        }
        if (WeaponCategory.resolveActiveCategory(player) != WeaponCategory.KATANA) {
            return;
        }

        boolean sheathed = WeaponStanceManager.isKatanaSheathed(player, partialTick);
        boolean leftHanded = player.getMainArm() == HumanoidArm.LEFT;

        poseStack.pushPose();
        this.getParentModel().body.translateAndRotate(poseStack);
        KatanaScabbardRenderer.renderWaistScabbard(poseStack, buffer, packedLight, leftHanded, sheathed);
        poseStack.popPose();
    }
}
