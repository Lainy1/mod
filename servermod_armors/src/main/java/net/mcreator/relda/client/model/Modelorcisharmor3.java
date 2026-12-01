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

public class Modelorcisharmor3<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("relda", "modelorcisharmor_3"), "main");
    public final ModelPart head;
    public final ModelPart body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;

    public Modelorcisharmor3(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(92, 110).addBox(-4.5f, -8.5f, -4.5f, 9.0f, 9.0f, 9.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition bone5 = head.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(48, 122).addBox(-3.5f, 1.5f, 2.0f, 7.0f, 1.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-11.5f, (float)5.5f, (float)2.8798f, (float)-0.8727f, (float)1.5708f));
        PartDefinition bone6 = head.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(48, 122).addBox(-3.5f, 2.0f, 2.0f, 7.0f, 1.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-4.5f, (float)-12.0f, (float)6.0f, (float)-2.8798f, (float)-0.8727f, (float)1.5708f));
        PartDefinition bone3 = head.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(70, 115).addBox(0.1123f, 1.3389f, -3.0912f, 1.0f, 3.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.5f, (float)-4.0f, (float)-3.5f, (float)0.2361f, (float)0.2614f, (float)-0.6837f));
        PartDefinition bone4 = head.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(70, 115).addBox(0.9787f, 0.4904f, -4.1387f, 1.0f, 3.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-2.0f, (float)-5.0f, (float)-2.5f, (float)0.1848f, (float)-0.2096f, (float)0.7851f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 18).addBox(-4.5f, -0.5f, -2.5f, 9.0f, 13.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 36).addBox(-1.5f, -2.5f, -2.5f, 5.0f, 13.0f, 5.0f, new CubeDeformation(-0.3f)), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition bone2 = left_arm.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(48, 21).addBox(1.0f, 5.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(15, 49).addBox(0.0f, 2.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(27, 49).addBox(0.0f, -0.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(27, 49).addBox(1.0f, -0.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(27, 49).addBox(1.0f, 8.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.5f, (float)-2.0f, (float)-0.5f, (float)0.0f, (float)0.0f, (float)0.1745f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(28, 18).addBox(-3.5f, -2.5f, -2.5f, 5.0f, 13.0f, 5.0f, new CubeDeformation(-0.3f)), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        PartDefinition bone = right_arm.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(42, 42).addBox(-3.0f, 5.0f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(43, 13).addBox(-2.0f, 2.5f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, 0.0f, -2.0f, 1.0f, 3.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.5f, (float)1.0f, (float)-0.5f, (float)0.0f, (float)0.0f, (float)-0.3491f));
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
