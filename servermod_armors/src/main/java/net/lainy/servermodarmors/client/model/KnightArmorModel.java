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

public class KnightArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "knight_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone;
    public final ModelPart bone2;
    public final ModelPart bone3;
    public final ModelPart bone5;
    public final ModelPart bone4;
    public final ModelPart bone6;
    public final ModelPart bone7;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart bone9;
    public final ModelPart bone8;
    public final ModelPart LeftArm;
    public final ModelPart bone10;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg2;

    public KnightArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone = this.Head.getChild("bone");
        this.bone2 = this.bone.getChild("bone2");
        this.bone3 = this.Head.getChild("bone3");
        this.bone5 = this.bone3.getChild("bone5");
        this.bone4 = this.bone3.getChild("bone4");
        this.bone6 = this.Head.getChild("bone6");
        this.bone7 = this.bone6.getChild("bone7");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.bone9 = this.RightArm.getChild("bone9");
        this.bone8 = this.bone9.getChild("bone8");
        this.LeftArm = root.getChild("LeftArm");
        this.bone10 = this.LeftArm.getChild("bone10");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.RightLeg2 = root.getChild("RightLeg2");
        this.LeftLeg2 = root.getChild("LeftLeg2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 18).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5299999713897705F)).texOffs(0, 0).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.17499999701976776F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, -5.5F, 0.0F));
        PartDefinition part3 = part2.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(80, 30).addBox(0.0F, 0.0F, -5.5F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part4 = part2.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(80, 30).mirror().addBox(0.0F, 0.0F, -5.5F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3926999866962433F));
        PartDefinition part5 = part2.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5707999467849731F, 0.0F));
        PartDefinition part6 = part5.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(40, 75).addBox(0.0F, -5.400000095367432F, -1.414199948310852F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 5.0F, -5.5F, -0.26179999113082886F, -0.7418000102043152F, 0.3926999866962433F));
        PartDefinition part7 = part5.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(40, 75).addBox(0.0F, -5.400000095367432F, -1.414199948310852F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 5.0F, 5.5F, 0.2793000042438507F, 0.7418000102043152F, 0.3926999866962433F));
        PartDefinition part8 = part5.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(66, 84).addBox(0.0F, 0.0F, -4.5F, 0.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part9 = part1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -5.0F));
        PartDefinition part10 = part9.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.47999998927116394F, 0.0F, 0.0F));
        PartDefinition part11 = part10.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(64, 12).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.43630000948905945F, 0.0F));
        PartDefinition part12 = part10.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(74, 12).addBox(0.0F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.43630000948905945F, 0.0F));
        PartDefinition part13 = part9.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.47999998927116394F, 0.0F, 0.0F));
        PartDefinition part14 = part13.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(60, 30).addBox(-5.0F, 0.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.43630000948905945F, 0.0F));
        PartDefinition part15 = part13.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(70, 30).addBox(0.0F, 0.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.43630000948905945F, 0.0F));
        PartDefinition part16 = part1.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(1.0F, -7.5F, 1.0F));
        PartDefinition part17 = part16.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 54).addBox(0.0F, -10.0F, -2.0F, 0.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.3926999866962433F, 0.3926999866962433F, -0.3926999866962433F));
        PartDefinition part18 = part16.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3926999866962433F, -0.3926999866962433F, 0.3926999866962433F));
        PartDefinition part19 = part18.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 34).addBox(0.0F, -10.0F, -2.0F, 0.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.43630000948905945F, 0.43630000948905945F, -0.43630000948905945F));
        PartDefinition part20 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(32, 18).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.10000000149011612F)).texOffs(80, 45).addBox(-4.5F, 12.5F, -2.5F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)).texOffs(40, 90).addBox(-4.5F, 12.5F, -2.75F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(90, 0).addBox(-4.5F, 12.5F, 2.5F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.02500000037252903F)).texOffs(36, 0).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(24, 36).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(52, 36).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.3499999940395355F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part21 = part20.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(86, 78).addBox(-2.875F, -2.825000047683716F, 0.5F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(86, 24).addBox(-2.875F, -2.825000047683716F, -4.5F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.0F, 2.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part22 = part20.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(86, 66).addBox(-5.0F, 0.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(84, 84).mirror().addBox(-5.0F, 0.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.02500000037252903F)).mirror(false), PartPose.offsetAndRotation(0.5F, 12.5F, 0.0F, 0.0F, 0.0F, 0.3490999937057495F));
        PartDefinition part23 = part20.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(86, 12).addBox(1.0F, 0.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(84, 84).addBox(1.0F, 0.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.02500000037252903F)), PartPose.offsetAndRotation(-0.5F, 12.5F, 0.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part24 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(46, 54).addBox(-3.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.05000000074505806F)).texOffs(0, 56).mirror().addBox(-3.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.05000000074505806F)).mirror(false), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part25 = part24.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, -4).addBox(0.0F, -2.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 10.5F, 0.0F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part26 = part24.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(60, 18).addBox(-3.5F, -2.5F, -4.5F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(92, 52).addBox(1.5F, -3.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(16, 93).addBox(-4.5F, 1.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 92).addBox(-6.5F, -2.5F, -3.5F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-1.0F, -2.0F, 1.0F, 0.0F, 0.0F, -0.13089999556541443F));
        PartDefinition part27 = part26.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(90, 7).addBox(-0.5F, 3.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(20, 56).addBox(-0.5F, -0.5F, 2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(20, 62).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.305400013923645F));
        PartDefinition part28 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(46, 54).mirror().addBox(-1.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.05000000074505806F)).mirror(false).texOffs(0, 56).addBox(-1.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part29 = part28.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, -4).addBox(0.0F, -2.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 10.5F, 0.0F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part30 = part28.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(64, 0).addBox(-3.5F, -2.5F, -4.5F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(66, 54).addBox(-3.5F, -2.5F, -4.5F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.125F)).texOffs(92, 52).addBox(1.5F, -3.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(16, 93).addBox(-4.5F, 1.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -2.0F, -1.0F, 0.0F, 3.1415998935699463F, 0.13089999556541443F));
        PartDefinition part31 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(66, 66).addBox(-2.5999999046325684F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.20000000298023224F)).texOffs(46, 72).addBox(-2.5999999046325684F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.17499999701976776F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part32 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(66, 66).mirror().addBox(-2.4000000953674316F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.20000000298023224F)).mirror(false).texOffs(46, 72).mirror().addBox(-2.4000000953674316F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.17499999701976776F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part33 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(0, 74).addBox(-2.5999999046325684F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.15000000596046448F)).texOffs(20, 75).addBox(-2.5999999046325684F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.125F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part34 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(0, 74).mirror().addBox(-2.4000000953674316F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(-0.15000000596046448F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone9.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
