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

public class ModelRougegear<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("relda", "model_rougegear"), "main");
    public final ModelPart body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;

    public ModelRougegear(ModelPart root) {
        this.body = root.getChild("body");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 25).addBox(-4.5f, -0.5f, -2.5f, 9.0f, 15.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(14, 1).addBox(-5.0f, -5.25f, 0.0f, 6.0f, 9.5f, -0.5f, new CubeDeformation(-1.0f)), PartPose.offsetAndRotation((float)1.693f, (float)8.2419f, (float)-2.25f, (float)0.123f, (float)0.025f, (float)0.175f));
        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 0).addBox(-4.5f, -5.25f, 0.0f, 5.0f, 9.5f, 0.0f, new CubeDeformation(-1.0f)), PartPose.offsetAndRotation((float)3.4154f, (float)11.2192f, (float)-2.25f, (float)0.0418f, (float)0.0013f, (float)0.3775f));
        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(2, 0).addBox(-1.5f, -1.75f, -0.5f, 2.0f, 3.5f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-2.0f, (float)5.25f, (float)-3.0f, (float)-0.1308f, (float)0.0038f, (float)0.0435f));
        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(7, 1).addBox(-1.0f, -1.0f, -0.5f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-2.5f, (float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)-0.3054f));
        PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 17).addBox(-5.75f, 2.5f, -3.0f, 9.5f, 2.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)5.1607f, (float)8.109f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.9163f));
        PartDefinition body_r2 = body.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(0, 17).addBox(-1.25f, 2.5f, -3.0f, 7.0f, 2.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-0.25f, (float)-1.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.1345f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 46).addBox(-1.5f, -2.5f, -2.5f, 5.0f, 5.5f, 5.0f, new CubeDeformation(0.0f)).texOffs(43, 46).addBox(-1.5f, 6.0f, -2.5f, 5.0f, 5.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 46).addBox(-3.5f, -2.5f, -2.5f, 5.0f, 5.5f, 5.0f, new CubeDeformation(0.0f)).texOffs(45, 35).addBox(-4.0f, 6.0f, -2.5f, 5.0f, 5.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
