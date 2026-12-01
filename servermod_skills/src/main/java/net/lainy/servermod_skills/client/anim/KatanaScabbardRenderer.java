package net.lainy.servermod_skills.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.lainy.servermod_skills.ServerModSkills;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/**
 * Renders a sleek 3D dark-lacquered Japanese Katana Scabbard (Saya / Ножны) mounted cleanly
 * at the player's waist belt, optionally including the seated gold Tsuba (handguard) and
 * wrapped Tsuka (hilt) when the katana is sheathed in the Iaijutsu waist stance.
 *
 * When the player swings or activates a Katana Sword Skill, the hilt/tsuba disappears from
 * the waist while the empty scabbard remains strapped to the hip and the real katana renders
 * drawn in the player's hand — zero blade/scabbard misalignment for any katana model.
 */
@OnlyIn(Dist.CLIENT)
public final class KatanaScabbardRenderer {
    private static final ResourceLocation SAYA_TEXTURE =
            new ResourceLocation(ServerModSkills.MOD_ID, "textures/entity/katana_saya.png");

    private KatanaScabbardRenderer() {
    }

    /**
     * Renders the waist-mounted saya (and seated hilt when sheathed) in player body space
     * (after body.translateAndRotate(poseStack), where +Y is down, +X is left hip, +Z is back).
     */
    public static void renderWaistScabbard(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            boolean leftHanded,
            boolean sheathed
    ) {
        float side = leftHanded ? -1.0f : 1.0f;

        poseStack.pushPose();
        // Anchor snugly at the hip belt (left hip for right-handed players, right hip for left-handed)
        poseStack.translate(0.30f * side, 0.56f, -0.14f);
        // Natural samurai iaijutsu carry angle (22-25 deg): hilt forward & raised, scabbard extending backward & down
        poseStack.mulPose(Axis.XP.rotationDegrees(-22.0f));
        // Angle slightly outward toward the back so the scabbard clears the leg cleanly while moving
        poseStack.mulPose(Axis.YP.rotationDegrees(-7.0f * side));

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(SAYA_TEXTURE));

        // 1) Upper half of dark-lacquered Saya (z = 0.00 -> +0.44)
        renderSegment(poseStack, vc, packedLight, 0.0f, 0.0f, 0.0f, 0.0f, (mat, norm) -> {
            // Main lacquered sheath body
            drawBox(vc, mat, norm, packedLight, -0.024f, -0.036f, 0.00f, 0.024f, 0.036f, 0.46f, 0.0f, 0.0f, 0.5f, 0.65f);
            // Koiguchi (gold-rimmed scabbard mouth collar at z = -0.02 .. +0.04)
            drawBox(vc, mat, norm, packedLight, -0.029f, -0.042f, -0.02f, 0.029f, 0.042f, 0.045f, 0.5f, 0.0f, 1.0f, 0.35f);
            // Sageo crimson silk cord wrap & belt tie around upper third (z = 0.14 .. 0.27)
            drawBox(vc, mat, norm, packedLight, -0.031f, -0.044f, 0.14f, 0.031f, 0.044f, 0.27f, 0.5f, 0.35f, 1.0f, 0.70f);
            // Subtle belt attachment strap connecting scabbard to waist
            drawBox(vc, mat, norm, packedLight, -0.042f * side, -0.052f, 0.17f, 0.012f * side, 0.015f, 0.24f, 0.0f, 0.0f, 0.5f, 0.35f);
        });

        // 2) Lower gently curved half of Saya + gold Kojiri end cap (z = 0.44 -> +0.86)
        renderSegment(poseStack, vc, packedLight, 0.0f, 0.0f, 0.44f, 4.5f, (mat, norm) -> {
            drawBox(vc, mat, norm, packedLight, -0.022f, -0.034f, 0.00f, 0.022f, 0.034f, 0.40f, 0.0f, 0.35f, 0.5f, 1.0f);
            // Kojiri (gold end cap at the tip of the scabbard)
            drawBox(vc, mat, norm, packedLight, -0.025f, -0.037f, 0.36f, 0.025f, 0.037f, 0.43f, 0.5f, 0.70f, 1.0f, 1.0f);
        });

        // 3) When sheathed: draw the gold Tsuba (handguard) and wrapped Tsuka (hilt) seated cleanly in front of the mouth
        if (sheathed) {
            renderSegment(poseStack, vc, packedLight, 0.0f, 0.0f, -0.02f, -3.0f, (mat, norm) -> {
                // Tsuba (oval gold handguard right at the scabbard mouth)
                drawBox(vc, mat, norm, packedLight, -0.058f, -0.072f, -0.028f, 0.058f, 0.072f, 0.002f, 0.5f, 0.0f, 1.0f, 0.35f);
                // Fuchi (gold hilt collar)
                drawBox(vc, mat, norm, packedLight, -0.026f, -0.038f, -0.055f, 0.026f, 0.038f, -0.026f, 0.5f, 0.70f, 1.0f, 1.0f);
                // Tsuka (wrapped dark katana hilt protruding forward into the gripping hand)
                drawBox(vc, mat, norm, packedLight, -0.023f, -0.034f, -0.265f, 0.023f, 0.034f, -0.052f, 0.0f, 0.0f, 0.5f, 1.0f);
                // Crimson diamond-wrap accents along the hilt
                drawBox(vc, mat, norm, packedLight, -0.025f, -0.020f, -0.235f, 0.025f, 0.020f, -0.075f, 0.5f, 0.35f, 1.0f, 0.70f);
                // Kashira (gold pommel cap at the end of the hilt)
                drawBox(vc, mat, norm, packedLight, -0.026f, -0.037f, -0.295f, 0.026f, 0.037f, -0.262f, 0.5f, 0.0f, 1.0f, 0.35f);
            });
        }

        poseStack.popPose();
    }

    /**
     * Renders the front mouth (Koiguchi), gold Tsuba, and wrapped Tsuka of the sheathed
     * katana in the lower-left corner of the First-Person screen (Spec Section 2.8).
     */
    public static void renderFirstPersonSheathedScabbard(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight
    ) {
        poseStack.pushPose();
        poseStack.translate(-0.46f, -0.44f, -0.58f);
        poseStack.mulPose(Axis.YP.rotationDegrees(32.0f));
        poseStack.mulPose(Axis.XP.rotationDegrees(18.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(-16.0f));

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(SAYA_TEXTURE));
        renderSegment(poseStack, vc, packedLight, 0.0f, 0.0f, 0.0f, 0.0f, (mat, norm) -> {
            drawBox(vc, mat, norm, packedLight, -0.024f, -0.036f, 0.00f, 0.024f, 0.036f, 0.34f, 0.0f, 0.0f, 0.5f, 0.65f);
            drawBox(vc, mat, norm, packedLight, -0.029f, -0.042f, -0.02f, 0.029f, 0.042f, 0.045f, 0.5f, 0.0f, 1.0f, 0.35f);
            drawBox(vc, mat, norm, packedLight, -0.058f, -0.072f, -0.048f, 0.058f, 0.072f, -0.018f, 0.5f, 0.0f, 1.0f, 0.35f);
            drawBox(vc, mat, norm, packedLight, -0.026f, -0.038f, -0.075f, 0.026f, 0.038f, -0.046f, 0.5f, 0.70f, 1.0f, 1.0f);
            drawBox(vc, mat, norm, packedLight, -0.023f, -0.034f, -0.285f, 0.023f, 0.034f, -0.072f, 0.0f, 0.0f, 0.5f, 1.0f);
            drawBox(vc, mat, norm, packedLight, -0.026f, -0.037f, -0.315f, 0.026f, 0.037f, -0.282f, 0.5f, 0.0f, 1.0f, 0.35f);
        });
        poseStack.popPose();
    }

    @FunctionalInterface
    private interface SegmentDrawer {
        void draw(Matrix4f mat, Matrix3f norm);
    }

    private static void renderSegment(
            PoseStack poseStack,
            VertexConsumer vc,
            int packedLight,
            float tx, float ty, float tz,
            float pitchDeg,
            SegmentDrawer drawer
    ) {
        poseStack.pushPose();
        if (tx != 0f || ty != 0f || tz != 0f) {
            poseStack.translate(tx, ty, tz);
        }
        if (pitchDeg != 0f) {
            poseStack.mulPose(Axis.XP.rotationDegrees(pitchDeg));
        }
        PoseStack.Pose entry = poseStack.last();
        drawer.draw(entry.pose(), entry.normal());
        poseStack.popPose();
    }

    private static void drawBox(
            VertexConsumer vc, Matrix4f mat, Matrix3f norm, int light,
            float x0, float y0, float z0,
            float x1, float y1, float z1,
            float u0, float v0, float u1, float v1
    ) {
        float minX = Math.min(x0, x1);
        float maxX = Math.max(x0, x1);
        float minY = Math.min(y0, y1);
        float maxY = Math.max(y0, y1);
        float minZ = Math.min(z0, z1);
        float maxZ = Math.max(z0, z1);

        // Front (+Z)
        quad(vc, mat, norm, light, minX, minY, maxZ, maxX, minY, maxZ, maxX, maxY, maxZ, minX, maxY, maxZ, 0, 0, 1, u0, v0, u1, v1);
        // Back (-Z)
        quad(vc, mat, norm, light, maxX, minY, minZ, minX, minY, minZ, minX, maxY, minZ, maxX, maxY, minZ, 0, 0, -1, u0, v0, u1, v1);
        // Right (+X)
        quad(vc, mat, norm, light, maxX, minY, maxZ, maxX, minY, minZ, maxX, maxY, minZ, maxX, maxY, maxZ, 1, 0, 0, u0, v0, u1, v1);
        // Left (-X)
        quad(vc, mat, norm, light, minX, minY, minZ, minX, minY, maxZ, minX, maxY, maxZ, minX, maxY, minZ, -1, 0, 0, u0, v0, u1, v1);
        // Top (+Y)
        quad(vc, mat, norm, light, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, maxY, minZ, minX, maxY, minZ, 0, 1, 0, u0, v0, u1, v1);
        // Bottom (-Y)
        quad(vc, mat, norm, light, minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, minX, minY, maxZ, 0, -1, 0, u0, v0, u1, v1);
    }

    private static void quad(
            VertexConsumer vc, Matrix4f mat, Matrix3f norm, int light,
            float x0, float y0, float z0,
            float x1, float y1, float z1,
            float x2, float y2, float z2,
            float x3, float y3, float z3,
            float nx, float ny, float nz,
            float u0, float v0, float u1, float v1
    ) {
        vertex(vc, mat, norm, light, x0, y0, z0, u0, v1, nx, ny, nz);
        vertex(vc, mat, norm, light, x1, y1, z1, u1, v1, nx, ny, nz);
        vertex(vc, mat, norm, light, x2, y2, z2, u1, v0, nx, ny, nz);
        vertex(vc, mat, norm, light, x3, y3, z3, u0, v0, nx, ny, nz);
    }

    private static void vertex(
            VertexConsumer vc, Matrix4f mat, Matrix3f norm, int light,
            float x, float y, float z, float u, float v,
            float nx, float ny, float nz
    ) {
        vc.vertex(mat, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(norm, nx, ny, nz)
                .endVertex();
    }
}
