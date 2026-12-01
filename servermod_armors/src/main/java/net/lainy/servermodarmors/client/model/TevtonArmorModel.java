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

public class TevtonArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "tevton_armor"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart LeftArm;
    public final ModelPart RightArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart Leftboot;
    public final ModelPart Rightboot;

    public TevtonArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.LeftArm = root.getChild("LeftArm");
        this.RightArm = root.getChild("RightArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.Leftboot = root.getChild("Leftboot");
        this.Rightboot = root.getChild("Rightboot");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(30, 85).addBox(-1.0F, -4.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.20000000298023224F)).texOffs(44, 79).addBox(-1.1172000169754028F, -4.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(0.5586000084877014F, -3.6946001052856445F, 5.068999767303467F, -0.026200000196695328F, 0.0F, 0.0F));
        PartDefinition part3 = part1.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(80, 45).addBox(-1.0F, -4.5F, -0.5F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(1.7237999439239502F, -3.7019999027252197F, 4.771900177001953F, -0.0348999984562397F, 0.23559999465942383F, 0.0F));
        PartDefinition part4 = part1.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(68, 84).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(-2.0F, -3.174999952316284F, -4.175000190734863F, 0.0348999984562397F, 0.23559999465942383F, 0.0F));
        PartDefinition part5 = part1.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(32, 79).addBox(-2.0F, -4.5F, -0.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(3.9412999153137207F, -4.218299865722656F, -2.0959999561309814F, -0.30309998989105225F, -1.3969999551773071F, 0.3075000047683716F));
        PartDefinition part6 = part1.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(80, 59).addBox(-2.0F, -1.5F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(4.008299827575684F, -2.552799940109253F, -2.048099994659424F, 0.6557999849319458F, -1.3720999956130981F, -0.6654999852180481F));
        PartDefinition part7 = part1.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(80, 83).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(2.0F, -5.175000190734863F, -4.175000190734863F, -0.08730000257492065F, -0.23559999465942383F, 0.0F));
        PartDefinition part8 = part1.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(20, 83).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(2.0F, -3.174999952316284F, -4.175000190734863F, 0.0348999984562397F, -0.23559999465942383F, 0.0F));
        PartDefinition part9 = part1.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(80, 78).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(-3.8922998905181885F, -2.791100025177002F, 2.6754000186920166F, -0.07259999960660934F, -1.3344999551773071F, 0.07460000365972519F));
        PartDefinition part10 = part1.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(84, 22).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(-3.973299980163574F, -4.843500137329102F, 2.675299882888794F, -0.29339998960494995F, -1.3336000442504883F, 0.30140000581741333F));
        PartDefinition part11 = part1.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(80, 54).addBox(-3.0F, -1.5F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(-4.008299827575684F, -2.552799940109253F, -2.048099994659424F, 0.6557999849319458F, 1.3720999956130981F, 0.6654999852180481F));
        PartDefinition part12 = part1.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(16, 27).addBox(-2.0F, -4.5F, -0.5F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(-1.7237999439239502F, -3.7019999027252197F, 4.771900177001953F, -0.0348999984562397F, -0.23559999465942383F, 0.0F));
        PartDefinition part13 = part1.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(86, 9).addBox(1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.20000000298023224F)), PartPose.offsetAndRotation(-1.712499976158142F, -4.160399913787842F, -4.690999984741211F, 0.0348999984562397F, 0.23559999465942383F, 0.0F));
        PartDefinition part14 = part1.addOrReplaceChild("Head_r13", CubeListBuilder.create().texOffs(86, 5).addBox(1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.20000000298023224F)), PartPose.offsetAndRotation(-1.712499976158142F, -4.360400199890137F, -4.690999984741211F, 0.0348999984562397F, 0.23559999465942383F, 0.0F));
        PartDefinition part15 = part1.addOrReplaceChild("Head_r14", CubeListBuilder.create().texOffs(74, 35).addBox(-2.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.246799945831299F, -4.350100040435791F, -4.346099853515625F, 0.0F, 0.23559999465942383F, 0.0F));
        PartDefinition part16 = part1.addOrReplaceChild("Head_r15", CubeListBuilder.create().texOffs(86, 7).addBox(-2.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.20000000298023224F)), PartPose.offsetAndRotation(1.712499976158142F, -4.360400199890137F, -4.690999984741211F, 0.0348999984562397F, -0.23559999465942383F, 0.0F));
        PartDefinition part17 = part1.addOrReplaceChild("Head_r16", CubeListBuilder.create().texOffs(86, 3).addBox(-2.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.20000000298023224F)), PartPose.offsetAndRotation(1.712499976158142F, -4.160399913787842F, -4.690999984741211F, 0.0348999984562397F, -0.23559999465942383F, 0.0F));
        PartDefinition part18 = part1.addOrReplaceChild("Head_r17", CubeListBuilder.create().texOffs(34, 85).addBox(-2.0F, 2.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(1.6483999490737915F, -2.9361000061035156F, -4.200799942016602F, 0.05869999900460243F, -0.23090000450611115F, -0.10300000011920929F));
        PartDefinition part19 = part1.addOrReplaceChild("Head_r18", CubeListBuilder.create().texOffs(80, 64).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(3.8922998905181885F, -2.791100025177002F, 2.6754000186920166F, -0.07259999960660934F, 1.3344999551773071F, -0.07460000365972519F));
        PartDefinition part20 = part1.addOrReplaceChild("Head_r19", CubeListBuilder.create().texOffs(70, 35).addBox(1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.246799945831299F, -4.350100040435791F, -4.346099853515625F, 0.0F, -0.23559999465942383F, 0.0F));
        PartDefinition part21 = part1.addOrReplaceChild("Head_r20", CubeListBuilder.create().texOffs(0, 83).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(3.9482998847961426F, -4.843500137329102F, 2.675299882888794F, -0.29339998960494995F, 1.3336000442504883F, -0.30140000581741333F));
        PartDefinition part22 = part1.addOrReplaceChild("Head_r21", CubeListBuilder.create().texOffs(68, 78).addBox(-3.0F, -4.5F, -0.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.10000000149011612F)), PartPose.offsetAndRotation(-3.9412999153137207F, -4.218299865722656F, -2.0959999561309814F, -0.30309998989105225F, 1.3969999551773071F, -0.3075000047683716F));
        PartDefinition part23 = part1.addOrReplaceChild("Head_r22", CubeListBuilder.create().texOffs(10, 83).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(-2.0F, -5.175000190734863F, -4.175000190734863F, -0.08730000257492065F, 0.23559999465942383F, 0.0F));
        PartDefinition part24 = part1.addOrReplaceChild("Head_r23", CubeListBuilder.create().texOffs(84, 75).addBox(-2.0F, 2.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(-1.6483999490737915F, -2.9361000061035156F, -4.200799942016602F, 0.05869999900460243F, 0.23090000450611115F, 0.10300000011920929F));
        PartDefinition part25 = part1.addOrReplaceChild("Head_r24", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -0.9013000130653381F, -4.960700035095215F, 8.0F, 2.0F, 9.0F, new CubeDeformation(-0.15000000596046448F)), PartPose.offsetAndRotation(0.0F, -8.293399810791016F, 1.0061999559402466F, -0.06539999693632126F, 0.0F, 0.0F));
        PartDefinition part26 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 11).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part27 = part26.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.830199956893921F, -0.5857999920845032F, 0.31470000743865967F, 0.035100001841783524F, 0.23720000684261322F, -0.9175000190734863F));
        PartDefinition part28 = part26.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.268699884414673F, 0.6347000002861023F, 0.625F, 0.05530000105500221F, 0.012799999676644802F, -0.226500004529953F));
        PartDefinition part29 = part26.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.0F, 0.625F, 0.05640000104904175F, -0.005900000222027302F, 0.10459999740123749F));
        PartDefinition part30 = part26.addOrReplaceChild("Body_r4", CubeListBuilder.create().texOffs(111, 9).addBox(0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8422999382019043F, 0.2320999950170517F, 0.625F, 0.04729999974370003F, -0.031300000846385956F, 0.583899974822998F));
        PartDefinition part31 = part26.addOrReplaceChild("Body_r5", CubeListBuilder.create().texOffs(111, 9).addBox(-0.5F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.278600215911865F, -0.7968000173568726F, 0.27630001306533813F, 0.03460000082850456F, -0.16740000247955322F, 0.9200000166893005F));
        PartDefinition part32 = part26.addOrReplaceChild("Body_r6", CubeListBuilder.create().texOffs(111, 9).addBox(-0.5F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.229700088500977F, -0.75F, -0.6334999799728394F, 0.0F, 0.15710000693798065F, 0.925000011920929F));
        PartDefinition part33 = part26.addOrReplaceChild("Body_r7", CubeListBuilder.create().texOffs(48, 38).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9247999787330627F, 15.0516996383667F, 2.0F, 0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part34 = part26.addOrReplaceChild("Body_r8", CubeListBuilder.create().texOffs(40, 23).addBox(-3.0F, -6.0F, -2.5F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 15.0F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part35 = part26.addOrReplaceChild("Body_r9", CubeListBuilder.create().texOffs(14, 55).addBox(-2.0F, -6.0F, -2.5F, 3.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4000000953674316F, 14.899999618530273F, 2.0F, 0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part36 = part26.addOrReplaceChild("Body_r10", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 15.0F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part37 = part26.addOrReplaceChild("Body_r11", CubeListBuilder.create().texOffs(26, 55).addBox(-1.0F, -6.0F, -2.5F, 3.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4000000953674316F, 14.899999618530273F, 2.0F, 0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part38 = part26.addOrReplaceChild("Body_r12", CubeListBuilder.create().texOffs(78, 35).addBox(-4.0F, -6.0F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.02500000037252903F, 6.0F, -2.075000047683716F, -0.052400000393390656F, 0.08730000257492065F, 0.0F));
        PartDefinition part39 = part26.addOrReplaceChild("Body_r13", CubeListBuilder.create().texOffs(84, 69).addBox(-4.0F, -3.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.015799999237060547F, 11.977100372314453F, -1.8659000396728516F, 0.1225999966263771F, 0.0868000015616417F, 0.009100000374019146F));
        PartDefinition part40 = part26.addOrReplaceChild("Body_r14", CubeListBuilder.create().texOffs(24, 17).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(0.0F, 9.774999618530273F, -0.07500000298023224F, 0.0F, 0.0F, 0.06539999693632126F));
        PartDefinition part41 = part26.addOrReplaceChild("Body_r15", CubeListBuilder.create().texOffs(24, 11).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(0.0F, 11.0F, -0.02500000037252903F, 0.0F, 0.0F, -0.0697999969124794F));
        PartDefinition part42 = part26.addOrReplaceChild("Body_r16", CubeListBuilder.create().texOffs(0, 66).addBox(0.0F, -3.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.015799999237060547F, 11.977100372314453F, -1.8659000396728516F, 0.1225999966263771F, -0.0868000015616417F, -0.009100000374019146F));
        PartDefinition part43 = part26.addOrReplaceChild("Body_r17", CubeListBuilder.create().texOffs(68, 0).addBox(-4.0F, -3.0F, -0.5F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 9.975899696350098F, 1.8686000108718872F, -0.12219999730587006F, 0.0F, 0.0F));
        PartDefinition part44 = part26.addOrReplaceChild("Body_r18", CubeListBuilder.create().texOffs(38, 66).addBox(-4.0F, -3.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 3.0F, 2.0250000953674316F, 0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part45 = part26.addOrReplaceChild("Body_r19", CubeListBuilder.create().texOffs(38, 55).addBox(0.0F, -6.0F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 6.0F, -2.075000047683716F, -0.052400000393390656F, -0.08730000257492065F, 0.0F));
        PartDefinition part46 = part26.addOrReplaceChild("Body_r20", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.953399896621704F, -0.7763000130653381F, -0.7495999932289124F, 0.0F, -0.1046999990940094F, -0.925000011920929F));
        PartDefinition part47 = part26.addOrReplaceChild("Body_r21", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.268699884414673F, 0.6347000002861023F, -1.0F, 0.0F, 0.0F, -0.22689999639987946F));
        PartDefinition part48 = part26.addOrReplaceChild("Body_r22", CubeListBuilder.create().texOffs(111, 9).addBox(0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8422999382019043F, 0.2320999950170517F, -1.0F, 0.0F, 0.0F, 0.5846999883651733F));
        PartDefinition part49 = part26.addOrReplaceChild("Body_r23", CubeListBuilder.create().texOffs(111, 9).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.0F, -1.0F, 0.0F, 0.0F, 0.1046999990940094F));
        PartDefinition part50 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(105, 7).addBox(-1.0F, -1.850000023841858F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.15000000596046448F)).texOffs(0, 27).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part51 = part50.addOrReplaceChild("LeftArm_r1", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offsetAndRotation(1.0F, 6.5F, -0.10000000149011612F, -0.030500000342726707F, 0.0F, 0.0F));
        PartDefinition part52 = part50.addOrReplaceChild("LeftArm_r2", CubeListBuilder.create().texOffs(10, 66).mirror().addBox(-0.21320000290870667F, -1.5F, -0.4101000130176544F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.692500114440918F, 3.049999952316284F, -2.7674999237060547F, -2.855799913406372F, 0.9334999918937683F, 3.107800006866455F));
        PartDefinition part53 = part50.addOrReplaceChild("LeftArm_r3", CubeListBuilder.create().texOffs(10, 66).mirror().addBox(-0.21279999613761902F, -1.5F, 0.4092999994754791F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.692500114440918F, 3.049999952316284F, -2.7674999237060547F, -0.16850000619888306F, 0.0066999997943639755F, -0.2667999863624573F));
        PartDefinition part54 = part50.addOrReplaceChild("LeftArm_r4", CubeListBuilder.create().texOffs(105, 25).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(0.9077000021934509F, -1.8698999881744385F, 0.0F, 0.0F, 0.0F, 0.23559999465942383F));
        PartDefinition part55 = part50.addOrReplaceChild("LeftArm_r5", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(1.2000000476837158F, 10.298100471496582F, -0.22210000455379486F, -0.03020000085234642F, -0.004800000227987766F, -0.15700000524520874F));
        PartDefinition part56 = part50.addOrReplaceChild("LeftArm_r6", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, -1.5F, -2.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(-1.600000023841858F, 10.698100090026855F, -0.3221000134944916F, -0.15039999783039093F, -1.3660000562667847F, 0.20839999616146088F));
        PartDefinition part57 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(24, 23).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(105, 7).addBox(-3.0F, -1.850000023841858F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part58 = part57.addOrReplaceChild("RightArm_r1", CubeListBuilder.create().texOffs(10, 66).addBox(-1.7871999740600586F, -1.5F, 0.4092999994754791F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.692500114440918F, 3.049999952316284F, -2.7674999237060547F, -0.16850000619888306F, -0.0066999997943639755F, 0.2667999863624573F));
        PartDefinition part59 = part57.addOrReplaceChild("RightArm_r2", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offsetAndRotation(-1.0F, 6.5F, -0.10000000149011612F, -0.030500000342726707F, 0.0F, 0.0F));
        PartDefinition part60 = part57.addOrReplaceChild("RightArm_r3", CubeListBuilder.create().texOffs(10, 66).addBox(-1.7868000268936157F, -1.5F, -0.4101000130176544F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.692500114440918F, 3.049999952316284F, -2.7674999237060547F, -2.855799913406372F, -0.9334999918937683F, -3.107800006866455F));
        PartDefinition part61 = part57.addOrReplaceChild("RightArm_r4", CubeListBuilder.create().texOffs(106, 25).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(-0.9077000021934509F, -1.8698999881744385F, 0.0F, 0.0F, 0.0F, -0.23559999465942383F));
        PartDefinition part62 = part57.addOrReplaceChild("RightArm_r5", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(-1.2000000476837158F, 10.298100471496582F, -0.22210000455379486F, -0.03020000085234642F, 0.004800000227987766F, 0.15700000524520874F));
        PartDefinition part63 = part57.addOrReplaceChild("RightArm_r6", CubeListBuilder.create().texOffs(105, 7).addBox(-1.0F, -1.5F, -2.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(1.600000023841858F, 10.698100090026855F, -0.3221000134944916F, -0.15039999783039093F, 1.3660000562667847F, -0.20839999616146088F));
        PartDefinition part64 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part65 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(105, 7).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part66 = partdefinition.addOrReplaceChild("Leftboot", CubeListBuilder.create().texOffs(111, 18).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part67 = part66.addOrReplaceChild("LeftLeg_r1", CubeListBuilder.create().texOffs(116, 39).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offsetAndRotation(0.10000000149011612F, 11.5F, -2.200000047683716F, 0.0F, -0.09160000085830688F, 0.0F));
        PartDefinition part68 = partdefinition.addOrReplaceChild("Rightboot", CubeListBuilder.create().texOffs(111, 18).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part69 = part68.addOrReplaceChild("RightLeg_r1", CubeListBuilder.create().texOffs(116, 39).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.22499999403953552F)), PartPose.offsetAndRotation(-0.10000000149011612F, 11.5F, -2.200000047683716F, 0.0F, 0.09160000085830688F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Leftboot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Rightboot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
