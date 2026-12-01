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

public class KingArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "king_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone;
    public final ModelPart Body;
    public final ModelPart bone7;
    public final ModelPart bone6;
    public final ModelPart bone3;
    public final ModelPart bone5;
    public final ModelPart bone2;
    public final ModelPart bone4;
    public final ModelPart RightArm;
    public final ModelPart bone9;
    public final ModelPart LeftArm;
    public final ModelPart bone8;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart bone11;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;
    public final ModelPart bone10;

    public KingArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone = this.Head.getChild("bone");
        this.Body = root.getChild("Body");
        this.bone7 = this.Body.getChild("bone7");
        this.bone6 = this.Body.getChild("bone6");
        this.bone3 = this.Body.getChild("bone3");
        this.bone5 = this.bone3.getChild("bone5");
        this.bone2 = this.Body.getChild("bone2");
        this.bone4 = this.bone2.getChild("bone4");
        this.RightArm = root.getChild("RightArm");
        this.bone9 = this.RightArm.getChild("bone9");
        this.LeftArm = root.getChild("LeftArm");
        this.bone8 = this.LeftArm.getChild("bone8");
        this.RightLeg = root.getChild("RightLeg");
        this.RightLeg2 = root.getChild("RightLeg2");
        this.bone11 = this.RightLeg2.getChild("bone11");
        this.LeftLeg = root.getChild("LeftLeg");
        this.LeftLeg2 = root.getChild("LeftLeg2");
        this.bone10 = this.LeftLeg2.getChild("bone10");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 21).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5099999904632568F)).texOffs(0, 0).addBox(-4.5F, -11.5F, -4.5F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, -6.400000095367432F));
        PartDefinition part3 = part2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(52, 16).addBox(-5.099999904632568F, -14.949999809265137F, 0.20000000298023224F, 5.0F, 15.0F, 1.0F, new CubeDeformation(0.10000000149011612F)).texOffs(20, 37).addBox(-5.0F, -8.949999809265137F, 0.20000000298023224F, 5.0F, 9.0F, 1.0F, new CubeDeformation(-0.009999999776482582F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.10000000149011612F, 0.0F, 0.305400013923645F, 0.0F));
        PartDefinition part4 = part2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(56, 48).addBox(0.0F, -8.949999809265137F, 0.20000000298023224F, 5.0F, 9.0F, 1.0F, new CubeDeformation(-0.009999999776482582F)).texOffs(44, 47).addBox(0.10000000149011612F, -14.949999809265137F, 0.20000000298023224F, 5.0F, 15.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.10000000149011612F, 0.0F, -0.305400013923645F, 0.0F));
        PartDefinition part5 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(36, 0).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).texOffs(100, 0).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part6 = part5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(1, 1).addBox(-1.5F, -1.5F, 0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5F, 1.0F, 0.0F, 0.0F, -0.7853999733924866F));
        PartDefinition part7 = part5.addOrReplaceChild("BodyLayer_r1", CubeListBuilder.create().texOffs(104, 25).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -2.5F, 1.745300054550171F, 0.0F, 0.0F));
        PartDefinition part8 = part5.addOrReplaceChild("BodyLayer_r2", CubeListBuilder.create().texOffs(110, 83).addBox(-4.5F, -3.0F, 0.0F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 2.5F, -0.6108999848365784F, 0.0F, 0.0F));
        PartDefinition part9 = part5.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(88, 114).addBox(-2.0F, 0.5F, -3.700000047683716F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(0.0F, 12.0F, 2.0F, 0.26179999113082886F, 0.0F, 0.0F));
        PartDefinition part10 = part9.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(19, 118).addBox(0.3278999924659729F, -1.7599999904632568F, -1.5547000169754028F, -1.0F, 1.0F, 1.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(5.0F, 1.0F, -4.0F, -0.16850000619888306F, 0.9052000045776367F, -0.4747999906539917F));
        PartDefinition part11 = part9.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(18, 118).mirror().addBox(0.8295999765396118F, 1.205899953842163F, -2.759999990463257F, -1.0F, 8.0F, 2.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 0.0F, -4.0F, 0.0F, -0.9162999987602234F, 0.26179999113082886F));
        PartDefinition part12 = part9.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(104, 114).addBox(0.0F, 0.5F, -3.700000047683716F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.26179999113082886F));
        PartDefinition part13 = part9.addOrReplaceChild("Body_r4", CubeListBuilder.create().texOffs(19, 118).mirror().addBox(0.6721000075340271F, -1.8659000396728516F, -1.5547000169754028F, -1.0F, 1.0F, 1.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 1.0F, -4.0F, -0.2614000141620636F, -0.8439000248908997F, 0.5932000279426575F));
        PartDefinition part14 = part9.addOrReplaceChild("Body_r5", CubeListBuilder.create().texOffs(104, 114).mirror().addBox(-4.0F, 0.5F, -3.700000047683716F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.550000011920929F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.26179999113082886F));
        PartDefinition part15 = part9.addOrReplaceChild("Body_r6", CubeListBuilder.create().texOffs(18, 118).addBox(0.1703999936580658F, 1.205899953842163F, -2.759999990463257F, -1.0F, 8.0F, 2.0F, new CubeDeformation(0.550000011920929F)), PartPose.offsetAndRotation(5.0F, 0.0F, -4.0F, 0.0F, 0.9162999987602234F, -0.26179999113082886F));
        PartDefinition part16 = part5.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(8, 121).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)), PartPose.offsetAndRotation(0.0F, 12.0F, -2.200000047683716F, -0.13089999556541443F, 0.0F, 0.0F));
        PartDefinition part17 = part16.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 124).addBox(-2.0F, -2.0F, -0.20000000298023224F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, 0.20000000298023224F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part18 = part5.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(32, 23).addBox(0.0F, -8.0F, 0.0F, 0.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.0F, 2.0F, 0.0F, 0.13089999556541443F, 0.13089999556541443F));
        PartDefinition part19 = part18.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 36).addBox(0.0F, -12.0F, -3.0F, 0.0F, 15.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.0F, 3.0F, 0.0F, 0.13089999556541443F, 0.0F));
        PartDefinition part20 = part18.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(56, 42).addBox(-4.0F, -6.0F, 3.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(120, 120).addBox(-2.0F, -6.0F, 3.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 6.0F, 0.0F));
        PartDefinition part21 = part5.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 23).addBox(0.0F, -8.0F, 0.0F, 0.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.0F, 2.0F, 0.0F, -0.13089999556541443F, -0.13089999556541443F));
        PartDefinition part22 = part21.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 36).addBox(0.0F, -12.0F, -3.0F, 0.0F, 15.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.0F, 3.0F, 0.0F, -0.13089999556541443F, 0.0F));
        PartDefinition part23 = part21.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(56, 42).addBox(-4.0F, -6.0F, 3.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(120, 120).addBox(-2.0F, -6.0F, 3.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));
        PartDefinition part24 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(30, 112).mirror().addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.27000001072883606F)).mirror(false), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part25 = part24.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(58, 108).mirror().addBox(0.5F, -4.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(74, 108).mirror().addBox(-5.5F, 0.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(102, 102).mirror().addBox(-4.5F, -3.5F, -4.5F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.0F, 0.0F, -0.305400013923645F));
        PartDefinition part26 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(46, 112).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.27000001072883606F)), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part27 = part26.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(62, 116).addBox(-1.5F, -3.5F, -4.5F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(58, 108).addBox(-1.5F, -4.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(74, 108).addBox(4.5F, 0.5F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.0F, 0.0F, 0.305400013923645F));
        PartDefinition part28 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(112, 86).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25999999046325684F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part29 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(96, 86).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part30 = part29.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.20000000298023224F, 9.600000381469727F, -2.0F, 0.6545000076293945F, 0.0F, 0.0F));
        PartDefinition part31 = part30.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(101, 76).addBox(-0.2928999960422516F, -0.2928999960422516F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4000000059604645F, 0.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part32 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(112, 86).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25999999046325684F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part33 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(96, 86).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part34 = part33.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 9.600000381469727F, -2.0F, 0.6545000076293945F, 0.0F, 0.0F));
        PartDefinition part35 = part34.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(114, 76).addBox(-0.2928999960422516F, -0.2928999960422516F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4000000059604645F, 0.0F, 0.0F, 0.0F, 0.7853999733924866F));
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
        this.bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone9.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone11.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
