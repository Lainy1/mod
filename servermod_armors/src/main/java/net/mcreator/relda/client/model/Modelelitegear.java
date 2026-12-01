package net.mcreator.relda.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class Modelelitegear<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("relda", "modelelitegear"), "main");
    public final ModelPart head;
    public final ModelPart body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;

    public Modelelitegear(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(92, 110).addBox(-4.5f, -8.5f, -4.5f, 9.0f, 9.0f, 9.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create(), PartPose.offsetAndRotation((float)1.3312f, (float)-7.4612f, (float)-5.4748f, (float)-0.7273f, (float)-0.6898f, (float)0.1253f));
        PartDefinition cube_r1_r1 = cube_r1.addOrReplaceChild("cube_r1_r1", CubeListBuilder.create().texOffs(44, 123).addBox(-3.4189f, -2.1321f, 0.4131f, 6.0f, 5.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)-0.0119f, (float)0.0808f, (float)-0.1148f));
        PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create(), PartPose.offsetAndRotation((float)-4.0f, (float)-4.0f, (float)-4.5f, (float)-0.8146f, (float)0.6898f, (float)-0.1253f));
        PartDefinition cube_r2_r1 = cube_r2.addOrReplaceChild("cube_r2_r1", CubeListBuilder.create().texOffs(56, 123).addBox(-2.5811f, -2.1934f, 0.4778f, 6.0f, 5.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.9965f, (float)-3.0301f, (float)-1.298f, (float)-0.0122f, (float)-0.0905f, (float)0.1073f));
        PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create(), PartPose.offsetAndRotation((float)4.0f, (float)-1.5f, (float)-3.5f, (float)0.6771f, (float)-0.6516f, (float)-0.0668f));
        PartDefinition cube_r3_r1 = cube_r3.addOrReplaceChild("cube_r3_r1", CubeListBuilder.create().texOffs(80, 122).addBox(-3.3032f, -3.1604f, -0.3638f, 6.0f, 6.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.1516f, (float)-0.1245f, (float)0.3451f, (float)-0.2618f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create(), PartPose.offsetAndRotation((float)-4.0f, (float)-1.5f, (float)-3.5f, (float)0.6771f, (float)0.6516f, (float)0.0668f));
        PartDefinition cube_r4_r1 = cube_r4.addOrReplaceChild("cube_r4_r1", CubeListBuilder.create().texOffs(68, 122).addBox(-2.6968f, -3.1761f, -0.3564f, 6.0f, 6.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.1516f, (float)-0.1245f, (float)0.3451f, (float)-0.2182f, (float)0.0f, (float)0.0f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5f, -0.5f, -3.0f, 9.0f, 8.0f, 6.0f, new CubeDeformation(0.0f)).texOffs(30, 0).addBox(-4.5f, 7.0f, -3.0f, 9.0f, 3.0f, 6.0f, new CubeDeformation(-0.2f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r8 = body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(18, 23).addBox(-0.25f, -2.25f, 0.5f, 2.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.1924f, (float)14.6734f, (float)-4.569f, (float)-0.0835f, (float)0.045f, (float)-0.0058f));
        PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(16, 23).addBox(-1.5f, 0.5f, -0.45f, 2.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.75f, (float)8.5f, (float)-2.5f, (float)-0.2618f, (float)0.0f, (float)-0.1745f));
        PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(22, 23).addBox(-3.0f, -0.5f, -1.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.5f, (float)8.5f, (float)-2.5f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(50, 38).addBox(-4.25f, -0.25f, -3.0f, 4.5f, 10.5f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)4.25f, (float)9.25f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.1745f));
        PartDefinition body_r2 = body.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(71, 38).addBox(-0.25f, -0.25f, -3.0f, 4.5f, 10.5f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-4.25f, (float)9.25f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.1745f));
        PartDefinition body_r3 = body.addOrReplaceChild("body_r3", CubeListBuilder.create().texOffs(0, 48).addBox(-3.5f, -3.0f, -0.5f, 7.0f, 7.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)3.5f, (float)-3.0f, (float)-0.0436f, (float)0.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(34, 39).addBox(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.2f)).texOffs(0, 26).addBox(0.5f, 7.0f, -2.5f, 3.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition cube_r5 = left_arm.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(39, 18).addBox(-0.5f, 0.0f, -2.5f, 1.0f, 4.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.1309f));
        PartDefinition cube_r6 = left_arm.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(60, 8).addBox(-1.0f, -2.0f, -2.4f, 3.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)6.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition cube_r7 = left_arm.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 3).addBox(-1.5f, -1.5f, -0.5f, 3.0f, 3.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.2287f, (float)-0.0261f, (float)-2.7294f, (float)0.0253f, (float)-0.2309f, (float)0.8245f));
        PartDefinition cube_r9 = left_arm.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(34, 9).addBox(-5.0f, 0.0f, -3.0f, 5.0f, 3.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.5f, (float)-3.5f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(18, 39).addBox(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.2f)), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        PartDefinition cube_r10 = right_arm.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(39, 18).addBox(-1.2437f, -3.4319f, -2.5f, 1.0f, 4.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.7563f, (float)-1.0681f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-3.0107f));
        PartDefinition cube_r11 = right_arm.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(60, 0).addBox(-2.5932f, -1.2771f, -2.5f, 3.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.4068f, (float)5.7771f, (float)0.0062f, (float)3.1416f, (float)0.0f, (float)2.7489f));
        PartDefinition cube_r13 = right_arm.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 18).addBox(-0.5f, -1.5f, -2.5f, 3.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-3.0f, (float)8.5f, (float)0.0f));
        PartDefinition cube_r14 = right_arm.addOrReplaceChild("cube_r14", CubeListBuilder.create(), PartPose.offsetAndRotation((float)-1.2736f, (float)-2.299f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.0543f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
