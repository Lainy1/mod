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

public class TwilightMarksmanHelmetModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "twilight_marksman_helmet"), "main");
    public final ModelPart Head;
    public final ModelPart bone;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;
    public final ModelPart bb_main;

    public TwilightMarksmanHelmetModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone = this.Head.getChild("bone");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.RightLeg2 = root.getChild("RightLeg2");
        this.LeftLeg = root.getChild("LeftLeg");
        this.LeftLeg2 = root.getChild("LeftLeg2");
        this.bb_main = root.getChild("bb_main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5249999761581421F)).texOffs(0, 32).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.75F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -1.0F, -8.5F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.009999999776482582F)).texOffs(46, 0).mirror().addBox(-8.0F, -1.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.009999999776482582F)).mirror(false).texOffs(46, 0).addBox(4.0F, -1.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.13089999556541443F, 0.0F, 0.0F));
        PartDefinition part3 = part2.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(46, 9).addBox(-4.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -4.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part4 = part2.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(46, 9).mirror().addBox(0.0F, 0.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, -1.0F, -4.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part5 = part2.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(0, 48).mirror().addBox(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, -1.0F, 4.0F, 0.0F, 0.3490999937057495F, 0.0F));
        PartDefinition part6 = part2.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(0, 48).addBox(-4.0F, 0.0F, 0.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -1.0F, 4.0F, 0.0F, -0.3490999937057495F, 0.0F));
        PartDefinition part7 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(32, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).texOffs(32, 48).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.4000000059604645F)).texOffs(56, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(80, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.6000000238418579F)).texOffs(56, 48).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.550000011920929F)).texOffs(32, 64).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.6499999761581421F)).texOffs(56, 64).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.6000000238418579F)).texOffs(32, 80).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.699999988079071F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part8 = part7.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(112, 0).mirror().addBox(-4.0F, 1.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.6499999761581421F)).mirror(false), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.26179999113082886F));
        PartDefinition part9 = part7.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(112, 0).addBox(0.0F, 1.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.6000000238418579F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, -0.26179999113082886F));
        PartDefinition part10 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(112, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4749999940395355F)).texOffs(96, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5249999761581421F)).texOffs(80, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.550000011920929F)).texOffs(0, 121).addBox(-4.0F, -3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part11 = part10.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(20, 121).addBox(-4.0F, -2.0F, -1.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part12 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(112, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4749999940395355F)).mirror(false).texOffs(96, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5249999761581421F)).mirror(false).texOffs(80, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.550000011920929F)).mirror(false).texOffs(0, 121).mirror().addBox(-1.0F, -3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part13 = part12.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 121).mirror().addBox(0.0F, -2.0F, -1.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.20000000298023224F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.0F, 0.0F, 0.3490999937057495F));
        PartDefinition part14 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(112, 95).mirror().addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part15 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(96, 101).mirror().addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.44999998807907104F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part16 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(112, 95).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).texOffs(112, 78).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part17 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(112, 67).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part18 = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(32, 16).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
