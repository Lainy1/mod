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

public class DoctorArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "doctor_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone;
    public final ModelPart Body;
    public final ModelPart bone11;
    public final ModelPart bone6;
    public final ModelPart bone9;
    public final ModelPart bone10;
    public final ModelPart bone5;
    public final ModelPart bone7;
    public final ModelPart bone8;
    public final ModelPart bone2;
    public final ModelPart bone3;
    public final ModelPart bone4;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;

    public DoctorArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone = this.Head.getChild("bone");
        this.Body = root.getChild("Body");
        this.bone11 = this.Body.getChild("bone11");
        this.bone6 = this.Body.getChild("bone6");
        this.bone9 = this.bone6.getChild("bone9");
        this.bone10 = this.bone6.getChild("bone10");
        this.bone5 = this.Body.getChild("bone5");
        this.bone7 = this.Body.getChild("bone7");
        this.bone8 = this.Body.getChild("bone8");
        this.bone2 = this.Body.getChild("bone2");
        this.bone3 = this.bone2.getChild("bone3");
        this.bone4 = this.bone2.getChild("bone4");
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
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 34).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.17499999701976776F)).texOffs(56, 60).addBox(-1.0F, -3.5F, -7.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 52).addBox(0.0F, -5.5F, -12.5F, 0.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(44, 62).addBox(-2.049999952316284F, 0.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.5F, -4.5F, 0.0F, -0.26179999113082886F, -0.13089999556541443F));
        PartDefinition part3 = part1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 9).addBox(0.05000000074505806F, 1.0F, -2.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(44, 62).mirror().addBox(0.05000000074505806F, 0.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, -1.5F, -4.5F, 0.0F, 0.26179999113082886F, 0.13089999556541443F));
        PartDefinition part4 = part1.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -1.0F, -8.5F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.009999999776482582F)).texOffs(46, 0).mirror().addBox(-8.0F, -1.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.009999999776482582F)).mirror(false).texOffs(46, 0).addBox(4.0F, -1.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.04360000044107437F, 0.0F, 0.0F));
        PartDefinition part5 = part4.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(16, 52).addBox(-4.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -4.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part6 = part4.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(16, 52).mirror().addBox(0.0F, 0.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, -1.0F, -4.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part7 = part4.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(60, 34).mirror().addBox(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, -1.0F, 4.0F, 0.0F, 0.3490999937057495F, 0.0F));
        PartDefinition part8 = part4.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(60, 34).addBox(-4.0F, 0.0F, 0.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -1.0F, 4.0F, 0.0F, -0.3490999937057495F, 0.0F));
        PartDefinition part9 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(36, 34).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.25999999046325684F)).texOffs(36, 16).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part10 = part9.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(102, 124).addBox(-0.5F, -0.5F, 2.299999952316284F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.600000381469727F, -5.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part11 = part9.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 4.0F, -2.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part12 = part9.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, -2.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part13 = part9.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 6.0F, -2.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part14 = part9.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(36, 62).mirror().addBox(-3.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.25F, -0.25F, 2.5999999046325684F, 0.0F, -0.04360000044107437F, 0.08730000257492065F));
        PartDefinition part15 = part9.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(36, 62).addBox(-1.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.25F, -0.25F, 2.5999999046325684F, 0.0F, 0.04360000044107437F, -0.08730000257492065F));
        PartDefinition part16 = part9.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(16, 69).mirror().addBox(-3.0F, 0.0F, 0.0F, 1.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(16, 64).mirror().addBox(-2.0F, 0.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.25F, -0.25F, -2.4000000953674316F, -0.08730000257492065F, 0.0F, 0.13089999556541443F));
        PartDefinition part17 = part9.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(16, 69).addBox(2.0F, 0.0F, 0.0F, 1.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(16, 64).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.25F, -0.25F, -2.4000000953674316F, -0.08730000257492065F, 0.0F, -0.13089999556541443F));
        PartDefinition part18 = part9.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(64, 15).addBox(-2.0F, -2.0F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(0.0F, 12.0F, -1.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part19 = part9.addOrReplaceChild("bone11", CubeListBuilder.create().texOffs(0, 121).addBox(-2.25F, 0.0F, 0.10000000149011612F, 4.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 11.75F, -2.4000000953674316F, -0.13089999556541443F, 0.0F, 0.0F));
        PartDefinition part20 = part19.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(8, 124).addBox(-2.0F, -2.0F, 0.10000000149011612F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.012500000186264515F)), PartPose.offsetAndRotation(-0.25F, 5.0F, 0.0F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part21 = part9.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(118, 0).addBox(-1.0F, 0.0F, -0.20000000298023224F, 5.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(110, 117).addBox(-1.0F, 0.0F, -0.20000000298023224F, 5.0F, 11.0F, 0.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(0.25F, 11.75F, 2.5999999046325684F, 0.305400013923645F, 0.08730000257492065F, -0.13089999556541443F));
        PartDefinition part22 = part21.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(124, 11).mirror().addBox(0.0F, 0.0F, 0.0F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 0.0F, -0.20000000298023224F, 0.0F, 1.309000015258789F, 0.0F));
        PartDefinition part23 = part21.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, -0.20000000298023224F));
        PartDefinition part24 = part23.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(124, 21).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.25F, 0.0F, -1.0F, -0.3490999937057495F, 1.2788000106811523F, -0.4706000089645386F));
        PartDefinition part25 = part23.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(124, 21).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.04360000044107437F, 1.309000015258789F, 0.0F));
        PartDefinition part26 = part21.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 0.0F, -2.200000047683716F, -0.26179999113082886F, 0.3926999866962433F, -0.305400013923645F));
        PartDefinition part27 = part26.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(124, 21).mirror().addBox(0.0F, 0.10000000149011612F, 0.3499999940395355F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.25F, 0.0F, -1.0F, -0.3490999937057495F, 1.2788000106811523F, -0.4706000089645386F));
        PartDefinition part28 = part26.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(124, 21).mirror().addBox(0.0F, 0.05000000074505806F, 0.4000000059604645F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.04360000044107437F, 1.309000015258789F, 0.0F));
        PartDefinition part29 = part9.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(118, 0).mirror().addBox(-4.0F, 0.0F, -0.20000000298023224F, 5.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(120, 113).mirror().addBox(-4.0F, 1.0F, -0.20000000298023224F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(120, 106).mirror().addBox(-4.0F, 1.0F, -0.20000000298023224F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.17499999701976776F)).mirror(false), PartPose.offsetAndRotation(-0.25F, 11.75F, 2.5999999046325684F, 0.305400013923645F, -0.08730000257492065F, 0.13089999556541443F));
        PartDefinition part30 = part29.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(124, 11).addBox(-2.0F, 0.0F, 0.0F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, -0.20000000298023224F, 0.0F, -1.309000015258789F, 0.0F));
        PartDefinition part31 = part9.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(114, 3).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(120, 120).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.25F, 11.75F, -2.25F, 0.0F, 0.0F, 0.21819999814033508F));
        PartDefinition part32 = part31.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(116, -1).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2654000520706177F, 0.0F));
        PartDefinition part33 = part9.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(114, 3).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.25F, 11.75F, -2.25F, 0.0F, 0.0F, -0.21819999814033508F));
        PartDefinition part34 = part33.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(124, 23).mirror().addBox(1.0F, -1.0F, -2.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.0F, 0.75F, -0.1745000034570694F, 1.5271999835968018F, 0.0F));
        PartDefinition part35 = part33.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(116, -1).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2654000520706177F, 0.0F));
        PartDefinition part36 = part9.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(56, 50).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)).texOffs(36, 50).addBox(-2.5F, -3.5F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 4.0F, 0.0F, 3.1415998935699463F, 0.08730000257492065F));
        PartDefinition part37 = part36.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(16, 59).addBox(-4.0F, -1.0F, -1.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(64, 19).addBox(-2.0F, -2.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(60, 47).addBox(-3.0F, -1.0F, 3.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(60, 47).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -3.0F, -1.0F));
        PartDefinition part38 = part37.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(22, 64).addBox(-1.75F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 4.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part39 = part37.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(22, 64).addBox(-1.75F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(-3.0F, 0.0F, -2.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part40 = part37.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(22, 64).addBox(-0.25F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(1.0F, 0.0F, 4.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part41 = part37.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(22, 64).addBox(-0.25F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(1.0F, 0.0F, -2.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part42 = part37.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(60, 38).addBox(0.0F, -3.0F, -2.5F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 2.0F, 0.8289999961853027F, -1.0471999645233154F, -0.3926999866962433F));
        PartDefinition part43 = part36.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(16, 59).addBox(-4.0F, -1.0F, -1.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(60, 47).addBox(-3.0F, -1.0F, 3.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(60, 47).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 4.0F, -1.0F));
        PartDefinition part44 = part43.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(22, 64).addBox(-1.75F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 4.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part45 = part43.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(22, 64).addBox(-1.75F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(-3.0F, 0.0F, -2.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part46 = part43.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(22, 64).addBox(-0.25F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(1.0F, 0.0F, 4.0F, 0.0F, 0.7853999733924866F, 0.0F));
        PartDefinition part47 = part43.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(22, 64).addBox(-0.25F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009999999776482582F)), PartPose.offsetAndRotation(1.0F, 0.0F, -2.0F, 0.0F, -0.7853999733924866F, 0.0F));
        PartDefinition part48 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(16, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2549999952316284F)).texOffs(32, 112).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.44999998807907104F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part49 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(16, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2549999952316284F)).mirror(false).texOffs(32, 112).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.44999998807907104F)).mirror(false), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part50 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(48, 112).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2549999952316284F)).mirror(false).texOffs(64, 112).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part51 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(48, 96).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.32499998807907104F)).mirror(false).texOffs(64, 96).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4000000059604645F)).mirror(false), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part52 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(48, 112).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2549999952316284F)).texOffs(64, 112).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part53 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(48, 96).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.32499998807907104F)).texOffs(64, 96).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4000000059604645F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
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
        this.bone11.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone9.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
