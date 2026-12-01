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

public class ModelWolf_hide_set<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("relda", "model_wolf_hide_set"), "main");
    public final ModelPart head;
    public final ModelPart body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;

    public ModelWolf_hide_set(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(19, 98).addBox(-4.5f, -9.5f, -4.5f, 9.0f, 4.0f, 9.0f, new CubeDeformation(0.0f)).texOffs(0, 111).addBox(-5.0f, -5.5f, -1.0f, 10.0f, 6.0f, 6.0f, new CubeDeformation(0.0f)).texOffs(46, 102).addBox(-2.5f, -8.0f, -6.5f, 5.0f, 3.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(0, 107).addBox(-2.0f, -7.5f, -8.5f, 4.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(46, 97).addBox(-2.0f, -5.5f, -8.0f, 4.0f, 1.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(26, 111).addBox(-4.25f, -13.5f, 0.0f, 3.0f, 4.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(34, 111).addBox(1.25f, -13.5f, 0.0f, 3.0f, 4.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(0, 111).addBox(-5.0f, -1.0f, -3.0f, 1.0f, 3.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(0, 111).addBox(4.0f, -1.0f, -3.0f, 1.0f, 3.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0436f, (float)0.0f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5f, -0.5f, -2.5f, 9.0f, 16.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(28, 0).addBox(-5.0f, -0.75f, -2.75f, 10.0f, 5.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 25).addBox(-1.5f, -2.5f, -2.5f, 5.0f, 10.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(42, 40).addBox(-1.0f, -2.75f, -2.75f, 5.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 37).addBox(-3.5f, -2.5f, -2.5f, 5.0f, 10.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(20, 40).addBox(-4.0f, -2.75f, -2.75f, 5.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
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
