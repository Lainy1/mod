package net.lainy.servermod_skills.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

/**
 * Dynamic bone-attached wrist/fist kinetic aura layer for Martial Arts (Spec Section 1.2).
 * Binds directly to rightArm and leftArm ModelParts after SmoothPlayerAnimations bone
 * transforms so the luminous rings follow forearm motion in both CEM OFF and CEM ON modes.
 */
@OnlyIn(Dist.CLIENT)
public class MartialAuraLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public MartialAuraLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            AbstractClientPlayer player,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (player.isInvisible()) {
            return;
        }
        WeaponCategory cat = WeaponCategory.resolveActiveCategory(player);
        if (cat != WeaponCategory.MARTIAL_ARTS) {
            return;
        }

        boolean hasWeapon = !player.getMainHandItem().isEmpty();
        boolean stanceActive = hasWeapon
                || WeaponStanceManager.peekStance(player, partialTick) != null
                || WeaponStanceManager.isBareHandStanceEnabled(player.getId())
                || PlayerAnimationManager.isPlaying(player.getId());
        if (!stanceActive) {
            return;
        }

        CharacterPose.SampledPose skill = PlayerAnimationManager.sampleCurrentPose(player.getId(), partialTick);
        float intensity = 0.44f;
        int colorHex = 0x38BDF8;
        if (skill != null && skill.phase().isBladeGlowActive()) {
            intensity = 0.94f;
            PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(player.getId());
            if (anim != null) {
                colorHex = anim.trailColorHex();
            }
        } else if ((player.tickCount & 16) != 0) {
            colorHex = 0xF59E0B;
        }

        float r = ((colorHex >> 16) & 0xFF) / 255.0f;
        float g = ((colorHex >> 8) & 0xFF) / 255.0f;
        float b = (colorHex & 0xFF) / 255.0f;
        float pulse = 0.92f + 0.08f * Mth.sin(ageInTicks * 0.28f);

        renderWristAura(poseStack, bufferSource, getParentModel().rightArm, true, ageInTicks, r, g, b, intensity * pulse);
        renderWristAura(poseStack, bufferSource, getParentModel().leftArm, false, ageInTicks + 12f, r, g, b, intensity * pulse);
    }

    private static void renderWristAura(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            ModelPart arm,
            boolean rightSide,
            float time,
            float r, float g, float b, float alpha
    ) {
        poseStack.pushPose();
        arm.translateAndRotate(poseStack);
        // Position around the player's wrist/fist (arm extends along +Y to 10/16 blocks)
        poseStack.translate(rightSide ? -0.06f : 0.06f, 0.58f, 0.0f);

        VertexConsumer vc = bufferSource.getBuffer(RenderType.lightning());
        Matrix4f mat = poseStack.last().pose();

        int segments = 12;
        float radius = 0.16f + 0.02f * Mth.sin(time * 0.35f);
        float bandHeight = 0.055f;
        float spin = time * 0.14f * (rightSide ? 1f : -1f);

        for (int i = 0; i < segments; i++) {
            float a0 = spin + (i / (float) segments) * Mth.TWO_PI;
            float a1 = spin + ((i + 1) / (float) segments) * Mth.TWO_PI;
            float x0 = Mth.cos(a0) * radius;
            float z0 = Mth.sin(a0) * radius;
            float x1 = Mth.cos(a1) * radius;
            float z1 = Mth.sin(a1) * radius;

            vc.vertex(mat, x0, -bandHeight, z0).color(r, g, b, alpha * 0.25f).uv2(LightTexture.FULL_BRIGHT).endVertex();
            vc.vertex(mat, x1, -bandHeight, z1).color(r, g, b, alpha * 0.25f).uv2(LightTexture.FULL_BRIGHT).endVertex();
            vc.vertex(mat, x1, bandHeight, z1).color(1f, 0.92f, 0.78f, alpha * 0.78f).uv2(LightTexture.FULL_BRIGHT).endVertex();
            vc.vertex(mat, x0, bandHeight, z0).color(1f, 0.92f, 0.78f, alpha * 0.78f).uv2(LightTexture.FULL_BRIGHT).endVertex();
        }

        poseStack.popPose();
    }
}
