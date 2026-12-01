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

public class ColossusArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "colossus_armor"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart bone2;
    public final ModelPart bone3;
    public final ModelPart bone4;
    public final ModelPart bone;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart bone5;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;

    public ColossusArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.bone2 = this.Body.getChild("bone2");
        this.bone3 = this.Body.getChild("bone3");
        this.bone4 = this.Body.getChild("bone4");
        this.bone = this.Body.getChild("bone");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.bone5 = this.LeftArm.getChild("bone5");
        this.RightLeg = root.getChild("RightLeg");
        this.RightLeg2 = root.getChild("RightLeg2");
        this.LeftLeg = root.getChild("LeftLeg");
        this.LeftLeg2 = root.getChild("LeftLeg2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5199999809265137F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(0.07000000029802322F, -4.0F, -4.5F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.449999809265137F, -0.5199999809265137F, 0.0F, 0.0F, 0.0F, -0.47999998927116394F));
        PartDefinition part3 = part1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 34).addBox(-1.9299999475479126F, -4.0F, -4.5F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.550000190734863F, -0.5199999809265137F, 0.0F, 0.0F, 0.0F, 0.47999998927116394F));
        PartDefinition part4 = part1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(68, 36).mirror().addBox(0.0F, -4.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.5F, -4.0F, -3.5F, -0.26179999113082886F, -1.0908000469207764F, 0.08730000257492065F));
        PartDefinition part5 = part1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(22, 34).mirror().addBox(0.0F, -8.0F, 0.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.5F, -4.0F, -4.5F, -0.26179999113082886F, -0.7853999733924866F, 0.08730000257492065F));
        PartDefinition part6 = part1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(68, 36).addBox(-5.0F, -4.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -4.0F, -3.5F, -0.26179999113082886F, 1.0908000469207764F, -0.08730000257492065F));
        PartDefinition part7 = part1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(22, 34).addBox(-3.0F, -8.0F, 0.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -4.0F, -4.5F, -0.26179999113082886F, 0.7853999733924866F, -0.08730000257492065F));
        PartDefinition part8 = part1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -2.0F, 0.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, 1.5F, -1.1780999898910522F, 0.0F, 0.0F));
        PartDefinition part9 = part1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -2.0F, 0.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, -0.5F, -1.1780999898910522F, 0.0F, 0.0F));
        PartDefinition part10 = part1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -2.0F, 0.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, -2.5F, -1.1780999898910522F, 0.0F, 0.0F));
        PartDefinition part11 = part1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(64, 64).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, -4.5F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part12 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(28, 30).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(0, 16).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(32, 0).addBox(-4.5F, 8.5F, -2.5F, 9.0F, 4.0F, 5.0F, new CubeDeformation(0.44999998807907104F)).texOffs(54, 64).addBox(-2.5F, 12.0F, -2.5999999046325684F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)).texOffs(60, 0).addBox(-3.5F, 12.0F, 2.6500000953674316F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part13 = part12.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(68, 41).addBox(-2.0F, -2.0F, 0.4000000059604645F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.0F, -3.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part14 = part12.addOrReplaceChild("BodyLayer_r1", CubeListBuilder.create().texOffs(56, 9).addBox(0.5F, 0.5F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(-5.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.26179999113082886F));
        PartDefinition part15 = part12.addOrReplaceChild("BodyLayer_r2", CubeListBuilder.create().texOffs(58, 45).addBox(0.5F, 0.5F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.17499999701976776F)), PartPose.offsetAndRotation(-5.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.3490999937057495F));
        PartDefinition part16 = part12.addOrReplaceChild("BodyLayer_r3", CubeListBuilder.create().texOffs(56, 9).mirror().addBox(-4.5F, 0.5F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.07500000298023224F)).mirror(false), PartPose.offsetAndRotation(5.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.26179999113082886F));
        PartDefinition part17 = part12.addOrReplaceChild("BodyLayer_r4", CubeListBuilder.create().texOffs(58, 45).mirror().addBox(-3.5F, 0.5F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.17499999701976776F)).mirror(false), PartPose.offsetAndRotation(5.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part18 = part12.addOrReplaceChild("BodyLayer_r5", CubeListBuilder.create().texOffs(28, 16).addBox(-3.5F, -9.5F, -2.5F, 9.0F, 9.0F, 5.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offsetAndRotation(-1.0F, 9.0F, 0.0F, 0.11339999735355377F, 0.0F, 0.0F));
        PartDefinition part19 = part12.addOrReplaceChild("BodyLayer_r6", CubeListBuilder.create().texOffs(32, 13).addBox(-4.5F, -2.1050000190734863F, 0.125F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, 0.20069999992847443F, 0.0F, 0.0F));
        PartDefinition part20 = part12.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.0F, 2.0F, -0.3926999866962433F, 0.0F, 0.0F));
        PartDefinition part21 = part20.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(56, 21).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7853999733924866F));
        PartDefinition part22 = part12.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.3926999866962433F, 0.0F, 0.0F));
        PartDefinition part23 = part22.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(58, 56).addBox(-3.0F, -2.0F, -1.0F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7853999733924866F));
        PartDefinition part24 = part12.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0F, 2.0F, -0.3926999866962433F, 0.0F, 0.0F));
        PartDefinition part25 = part24.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(40, 62).addBox(-3.0F, -1.0F, -1.0F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7853999733924866F));
        PartDefinition part26 = part12.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(50, 13).addBox(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.10000000149011612F)).texOffs(50, 13).addBox(-0.5F, 0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.10000000149011612F)).texOffs(0, 63).addBox(-0.5F, 0.5F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(28, 68).addBox(-0.5F, -1.5F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(50, 13).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.10000000149011612F)).texOffs(50, 13).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(0.0F, 10.5F, -2.5F, 0.0F, 1.5707999467849731F, 0.0F));
        PartDefinition part27 = part26.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(124, 0).addBox(-0.4950000047683716F, -1.3949999809265137F, 0.004999999888241291F, 0.9900000095367432F, 1.3899999856948853F, 0.9900000095367432F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(0.0F, -0.5F, -1.5F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part28 = part26.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(123, 125).addBox(-0.4950000047683716F, -0.9950000047683716F, 0.004999999888241291F, 0.9900000095367432F, 0.9900000095367432F, 1.3899999856948853F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part29 = part26.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(123, 125).addBox(-0.4950000047683716F, -0.9950000047683716F, 0.004999999888241291F, 0.9900000095367432F, 0.9900000095367432F, 1.3899999856948853F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(0.0F, 1.5F, 0.5F, 0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part30 = part26.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(123, 125).addBox(-0.4950000047683716F, 0.004999999888241291F, 0.004999999888241291F, 0.9900000095367432F, 0.9900000095367432F, 1.3899999856948853F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(0.0F, -1.5F, 0.5F, -0.7853999733924866F, 0.0F, 0.0F));
        PartDefinition part31 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(42, 46).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.35249999165534973F)).texOffs(0, 47).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(16, 59).addBox(0.0F, -4.0F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.2524999976158142F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part32 = part31.addOrReplaceChild("LeftArmLayer_r1", CubeListBuilder.create().texOffs(16, 51).addBox(1.5F, -2.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 43).addBox(-0.5F, -2.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(16, 51).addBox(1.5F, -2.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 43).addBox(-0.5F, -2.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -1.25F, 0.0F, 0.0F, 0.0F, -0.7853999733924866F));
        PartDefinition part33 = part31.addOrReplaceChild("LeftArmLayer_r2", CubeListBuilder.create().texOffs(68, 30).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -1.25F, 0.0F, 0.0F, 0.0F, -0.3926999866962433F));
        PartDefinition part34 = part31.addOrReplaceChild("LeftArmLayer_r3", CubeListBuilder.create().texOffs(28, 59).addBox(-2.0F, 0.0F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.2216999530792236F));
        PartDefinition part35 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(42, 46).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.35249999165534973F)).mirror(false).texOffs(0, 47).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)).mirror(false).texOffs(16, 59).mirror().addBox(-1.0F, -4.0F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.2524999976158142F)).mirror(false), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part36 = part35.addOrReplaceChild("LeftArmLayer_r4", CubeListBuilder.create().texOffs(16, 51).mirror().addBox(-2.5F, -2.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(22, 43).mirror().addBox(-1.5F, -2.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(16, 51).mirror().addBox(-2.5F, -2.0F, -8.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(22, 43).mirror().addBox(-1.5F, -2.0F, -8.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, -1.25F, 5.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part37 = part35.addOrReplaceChild("LeftArmLayer_r5", CubeListBuilder.create().texOffs(68, 30).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, -1.25F, 0.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part38 = part35.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, 22.0F, 0.0F, 0.0F, 3.1415998935699463F, 0.0F));
        PartDefinition part39 = part38.addOrReplaceChild("LeftArmLayer_r6", CubeListBuilder.create().texOffs(28, 59).addBox(-23.443599700927734F, -2.4839999675750732F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2216999530792236F));
        PartDefinition part40 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(52, 30).addBox(-2.0999999046325684F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.3499999940395355F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part41 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(22, 46).addBox(-2.5999999046325684F, 4.5F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part42 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(52, 30).mirror().addBox(-1.899999976158142F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.3499999940395355F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part43 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(22, 46).mirror().addBox(-2.4000000953674316F, 4.5F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
