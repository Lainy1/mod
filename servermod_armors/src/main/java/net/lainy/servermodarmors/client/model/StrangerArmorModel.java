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

public class StrangerArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "stranger_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone4;
    public final ModelPart bone3;
    public final ModelPart bone;
    public final ModelPart bone2;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;

    public StrangerArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone4 = this.Head.getChild("bone4");
        this.bone3 = this.bone4.getChild("bone3");
        this.bone = this.bone4.getChild("bone");
        this.bone2 = this.bone4.getChild("bone2");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.RightLeg2 = root.getChild("RightLeg2");
        this.LeftLeg = root.getChild("LeftLeg");
        this.LeftLeg2 = root.getChild("LeftLeg2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)).texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.6000000238418579F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(44, 55).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition part3 = part2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(32, 24).addBox(-7.0F, -8.0F, 0.0F, 14.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 1.9198999404907227F, 0.0F, 0.0F));
        PartDefinition part4 = part2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5707999467849731F, 0.0F));
        PartDefinition part5 = part4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 40).addBox(-7.0F, -8.0F, 0.0F, 14.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 1.9198999404907227F, 0.0F, 0.0F));
        PartDefinition part6 = part2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1415998935699463F, 0.0F));
        PartDefinition part7 = part6.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(32, 16).addBox(-7.0F, -8.0F, 0.0F, 14.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 1.9198999404907227F, 0.0F, 0.0F));
        PartDefinition part8 = part2.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5707999467849731F, 0.0F));
        PartDefinition part9 = part8.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 32).addBox(-7.0F, -8.0F, 0.0F, 14.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 1.9198999404907227F, 0.0F, 0.0F));
        PartDefinition part10 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.3499999940395355F)).texOffs(44, 48).addBox(-4.0F, 12.699999809265137F, -2.0F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.3499999940395355F)).texOffs(0, 32).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.10000000149011612F)).texOffs(100, 0).addBox(-4.5F, 12.5F, -2.5F, 9.0F, 11.0F, 5.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part11 = part10.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(100, 80).addBox(-8.5F, 0.0F, -2.5F, 9.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 12.0F, 0.0F, 0.0F, 0.0F, -0.13089999556541443F));
        PartDefinition part12 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(28, 48).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part13 = part12.addOrReplaceChild("RightArm_r1", CubeListBuilder.create().texOffs(14, 50).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 7.0F, 5.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, 0.0F, 3.1415998935699463F, 0.3490999937057495F));
        PartDefinition part14 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(28, 48).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part15 = part14.addOrReplaceChild("RightArm_r2", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 7.0F, 5.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part16 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(103, 51).addBox(-2.5999999046325684F, 0.5F, -2.5F, 2.0F, 11.0F, 5.0F, new CubeDeformation(0.05000000074505806F)).texOffs(0, 112).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part17 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(112, 112).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3199999928474426F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part18 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(0, 112).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part19 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(112, 112).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3199999928474426F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
