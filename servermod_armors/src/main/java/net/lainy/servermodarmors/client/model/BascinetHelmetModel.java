package net.lainy.servermodarmors.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lainy.servermodarmors.ServermodAddon;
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

public class BascinetHelmetModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "bascinet_helmet_armor"), "main");
    public final ModelPart Head;

    public BascinetHelmetModel(ModelPart root) {
        this.Head = root.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(24, 27).addBox(-5.0F, -1.0F, -4.0F, 5.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.22499999403953552F, -9.300000190734863F, -0.30000001192092896F, 0.09319999814033508F, 0.02319999970495701F, -0.24330000579357147F));
        PartDefinition part3 = part1.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(44, 75).addBox(-0.5F, -2.0F, -1.5F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.553500175476074F, -6.67579984664917F, 2.1879000663757324F, 0.0F, -0.0697999969124794F, 0.0F));
        PartDefinition part4 = part1.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(64, 58).addBox(-0.5F, -2.0F, -2.5F, 1.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.483799934387207F, -6.67579984664917F, -1.7325999736785889F, 0.0F, 0.0697999969124794F, 0.0F));
        PartDefinition part5 = part1.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(68, 30).addBox(-0.2660999894142151F, -4.490900039672852F, -1.0497000217437744F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.044199999421834946F, -4.976200103759766F, 4.710000038146973F, -3.0869998931884766F, 0.24070000648498535F, -3.1245999336242676F));
        PartDefinition part6 = part1.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(0, 89).addBox(-4.73390007019043F, -4.490900039672852F, -1.0497000217437744F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.044199999421834946F, -4.976200103759766F, 4.710000038146973F, -3.0869998931884766F, -0.24070000648498535F, 3.1245999336242676F));
        PartDefinition part7 = part1.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(0, 79).addBox(-0.2660999894142151F, -3.4909000396728516F, -1.0497000217437744F, 5.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.044199999421834946F, -5.176199913024902F, 4.710000038146973F, -3.0869998931884766F, 0.24070000648498535F, -3.1245999336242676F));
        PartDefinition part8 = part1.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(80, 0).addBox(-4.73390007019043F, -3.4909000396728516F, -1.0497000217437744F, 5.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.044199999421834946F, -5.176199913024902F, 4.710000038146973F, -3.0869998931884766F, -0.24070000648498535F, 3.1245999336242676F));
        PartDefinition part9 = part1.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(76, 58).addBox(-0.5F, -2.0F, -1.5F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.553500175476074F, -6.67579984664917F, 2.1879000663757324F, 0.0F, 0.0697999969124794F, 0.0F));
        PartDefinition part10 = part1.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(0, 65).addBox(-0.5F, -2.0F, -2.5F, 1.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.483799934387207F, -6.67579984664917F, -1.7325999736785889F, 0.0F, -0.0697999969124794F, 0.0F));
        PartDefinition part11 = part1.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(98, 11).addBox(-1.0F, -5.0F, -0.5F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8500000238418579F, -3.799999952316284F, -5.5F, -0.1656000018119812F, -0.2387000024318695F, 0.03550000116229057F));
        PartDefinition part12 = part1.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(98, 15).addBox(-4.0F, -5.0F, -0.5F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8500000238418579F, -3.799999952316284F, -5.5F, -0.1656000018119812F, 0.2387000024318695F, -0.03550000116229057F));
        PartDefinition part13 = part1.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(24, 16).addBox(0.0F, -1.0F, -4.0F, 5.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.22499999403953552F, -9.300000190734863F, -0.30000001192092896F, 0.09319999814033508F, -0.02319999970495701F, 0.24330000579357147F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
