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

public class TwilightMarksmanArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "twilight_marksman_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone;
    public final ModelPart Body;
    public final ModelPart bone2;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;
    public final ModelPart bb_main;

    public TwilightMarksmanArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone = this.Head.getChild("bone");
        this.Body = root.getChild("Body");
        this.bone2 = this.Body.getChild("bone2");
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
        PartDefinition part8 = part7.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 14.0F, 4.75F, 0.1745000034570694F, 0.0F, 0.0F));
        PartDefinition part9 = part8.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(126, 60).mirror().addBox(0.6721000075340271F, -1.8659000396728516F, -1.5547000169754028F, -1.0F, 1.0F, 1.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(-5.0F, -1.0F, -6.75F, -0.2614000141620636F, -0.8439000248908997F, 0.5932000279426575F));
        PartDefinition part10 = part8.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(125, 61).mirror().addBox(0.8295999765396118F, 1.205899953842163F, -2.759999990463257F, -1.0F, 8.0F, 2.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(-5.0F, -2.0F, -6.75F, 0.0F, -0.9162999987602234F, 0.26179999113082886F));
        PartDefinition part11 = part8.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(112, 0).mirror().addBox(-4.0F, 0.5F, -3.700000047683716F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(0.0F, -2.0F, -2.75F, 0.0F, 0.0F, 0.26179999113082886F));
        PartDefinition part12 = part8.addOrReplaceChild("Body_r4", CubeListBuilder.create().texOffs(126, 60).addBox(0.3278999924659729F, -1.7599999904632568F, -1.5547000169754028F, -1.0F, 1.0F, 1.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(5.0F, -1.0F, -6.75F, -0.16850000619888306F, 0.9052000045776367F, -0.4747999906539917F));
        PartDefinition part13 = part8.addOrReplaceChild("Body_r5", CubeListBuilder.create().texOffs(125, 61).addBox(0.1703999936580658F, 1.205899953842163F, -2.759999990463257F, -1.0F, 8.0F, 2.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(5.0F, -2.0F, -6.75F, 0.0F, 0.9162999987602234F, -0.26179999113082886F));
        PartDefinition part14 = part8.addOrReplaceChild("Body_r6", CubeListBuilder.create().texOffs(112, 0).addBox(0.0F, 0.5F, -3.700000047683716F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(0.0F, -2.0F, -2.75F, 0.0F, 0.0F, -0.26179999113082886F));
        PartDefinition part15 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(112, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4749999940395355F)).texOffs(96, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5249999761581421F)).texOffs(80, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.550000011920929F)).texOffs(0, 121).addBox(-4.0F, -3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part16 = part15.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(20, 121).addBox(-4.0F, -2.0F, -1.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part17 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(112, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4749999940395355F)).mirror(false).texOffs(96, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5249999761581421F)).mirror(false).texOffs(80, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.550000011920929F)).mirror(false).texOffs(0, 121).mirror().addBox(-1.0F, -3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part18 = part17.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 121).mirror().addBox(0.0F, -2.0F, -1.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.20000000298023224F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.0F, 0.0F, 0.3490999937057495F));
        PartDefinition part19 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(112, 95).mirror().addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part20 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(96, 101).mirror().addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.44999998807907104F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part21 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(112, 95).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).texOffs(112, 78).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part22 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(112, 67).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part23 = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(32, 16).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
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
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
