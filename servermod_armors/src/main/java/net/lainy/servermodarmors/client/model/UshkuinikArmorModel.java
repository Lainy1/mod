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

public class UshkuinikArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "ushkuinik_armor"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart LeftArm;
    public final ModelPart RightArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart Leftboot;
    public final ModelPart Rightboot;

    public UshkuinikArmorModel(ModelPart root) {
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
        PartDefinition part2 = part1.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(1, 113).addBox(-4.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4537000060081482F, -4.897900104522705F, 0.0007999999797903001F, 0.0F, 0.0F, -0.052400000393390656F));
        PartDefinition part3 = part1.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(1, 113).addBox(3.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4537000060081482F, -4.897900104522705F, 0.0007999999797903001F, 0.0F, 0.0F, 0.052400000393390656F));
        PartDefinition part4 = part1.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(24, 40).addBox(3.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021299999207258224F, -0.0044999998062849045F, -0.2093999981880188F));
        PartDefinition part5 = part1.addOrReplaceChild("head_r4", CubeListBuilder.create().texOffs(60, 40).addBox(-4.5F, -0.3012999892234802F, -4.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.2312999963760376F, 0.0F, 0.0F));
        PartDefinition part6 = part1.addOrReplaceChild("head_r5", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -1.2800999879837036F, -4.573299884796143F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021800000220537186F, 0.0F, 0.0F));
        PartDefinition part7 = part1.addOrReplaceChild("head_r6", CubeListBuilder.create().texOffs(1, 113).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.20200000703334808F, 1.970900058746338F, 0.1046999990940094F, 0.0F, 0.0F));
        PartDefinition part8 = part1.addOrReplaceChild("head_r7", CubeListBuilder.create().texOffs(1, 113).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5020999908447266F, -4.029099941253662F, -0.1046999990940094F, 0.0F, 0.0F));
        PartDefinition part9 = part1.addOrReplaceChild("head_r8", CubeListBuilder.create().texOffs(1, 113).addBox(-4.5F, -0.3012999892234802F, 3.739500045776367F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.916900157928467F, 0.4569999873638153F, -0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part10 = part1.addOrReplaceChild("head_r9", CubeListBuilder.create().texOffs(60, 45).addBox(-4.5F, -0.3012999892234802F, 3.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, 0.1876000016927719F, 0.0F, 0.0F));
        PartDefinition part11 = part1.addOrReplaceChild("head_r10", CubeListBuilder.create().texOffs(0, 42).addBox(-4.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021299999207258224F, 0.0044999998062849045F, 0.2093999981880188F));
        PartDefinition part12 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(38, 111).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part13 = part12.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.268699884414673F, 0.9347000122070312F, -1.0F, 0.0F, 0.0F, -0.22689999639987946F));
        PartDefinition part14 = part12.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.953399896621704F, -0.4763000011444092F, -0.7495999932289124F, 0.0F, -0.1046999990940094F, -0.925000011920929F));
        PartDefinition part15 = part12.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(46, 113).addBox(-0.5F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.229700088500977F, -0.44999998807907104F, -0.6334999799728394F, 0.0F, 0.15710000693798065F, 0.925000011920929F));
        PartDefinition part16 = part12.addOrReplaceChild("Body_r4", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2999999523162842F, -1.0F, 0.0F, 0.0F, 0.1046999990940094F));
        PartDefinition part17 = part12.addOrReplaceChild("Body_r5", CubeListBuilder.create().texOffs(46, 113).addBox(0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8422999382019043F, 0.5321000218391418F, -1.0F, 0.0F, 0.0F, 0.5846999883651733F));
        PartDefinition part18 = part12.addOrReplaceChild("Body_r6", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.830199956893921F, -0.38580000400543213F, 0.31470000743865967F, 0.035100001841783524F, 0.23720000684261322F, -0.9175000190734863F));
        PartDefinition part19 = part12.addOrReplaceChild("Body_r7", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.268699884414673F, 0.8346999883651733F, 0.625F, 0.05530000105500221F, 0.012799999676644802F, -0.226500004529953F));
        PartDefinition part20 = part12.addOrReplaceChild("Body_r8", CubeListBuilder.create().texOffs(46, 113).addBox(-2.5F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2000000476837158F, 0.625F, 0.05640000104904175F, -0.005900000222027302F, 0.10459999740123749F));
        PartDefinition part21 = part12.addOrReplaceChild("Body_r9", CubeListBuilder.create().texOffs(46, 113).addBox(-0.5F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.278600215911865F, -0.5968000292778015F, 0.27630001306533813F, 0.03460000082850456F, -0.16740000247955322F, 0.9200000166893005F));
        PartDefinition part22 = part12.addOrReplaceChild("Body_r10", CubeListBuilder.create().texOffs(46, 113).addBox(0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8422999382019043F, 0.43209999799728394F, 0.625F, 0.04729999974370003F, -0.031300000846385956F, 0.583899974822998F));
        PartDefinition part23 = part12.addOrReplaceChild("Body_r11", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -1.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.043699998408555984F, 5.637800216674805F, -2.0136001110076904F, 0.4772999882698059F, 0.07540000230073929F, 0.04399999976158142F));
        PartDefinition part24 = part12.addOrReplaceChild("Body_r12", CubeListBuilder.create().texOffs(20, 117).addBox(0.0F, -1.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.006300000008195639F, 5.637800216674805F, -2.0136001110076904F, 0.4772999882698059F, -0.07540000230073929F, -0.04399999976158142F));
        PartDefinition part25 = part12.addOrReplaceChild("Body_r13", CubeListBuilder.create().texOffs(20, 117).addBox(0.0F, -1.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 2.0F, -2.075000047683716F, -0.1356000006198883F, -0.08699999749660492F, 0.007199999876320362F));
        PartDefinition part26 = part12.addOrReplaceChild("Body_r14", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -1.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.02500000037252903F, 2.0F, -2.075000047683716F, -0.1356000006198883F, 0.08699999749660492F, -0.007199999876320362F));
        PartDefinition part27 = part12.addOrReplaceChild("Body_r15", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -1.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.02500000037252903F, 6.0F, -2.075000047683716F, -0.052400000393390656F, 0.08730000257492065F, 0.0F));
        PartDefinition part28 = part12.addOrReplaceChild("Body_r16", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -3.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(0.015799999237060547F, 11.977100372314453F, -1.8659000396728516F, 0.1225999966263771F, 0.0868000015616417F, 0.009100000374019146F));
        PartDefinition part29 = part12.addOrReplaceChild("Body_r17", CubeListBuilder.create().texOffs(20, 117).addBox(0.0F, -1.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 6.0F, -2.075000047683716F, -0.052400000393390656F, -0.08730000257492065F, 0.0F));
        PartDefinition part30 = part12.addOrReplaceChild("Body_r18", CubeListBuilder.create().texOffs(32, 98).addBox(-3.5F, 0.0F, -2.2750000953674316F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(-1.5F, 12.024999618530273F, -0.3499999940395355F, 0.0F, -0.14399999380111694F, -1.6929999589920044F));
        PartDefinition part31 = part12.addOrReplaceChild("Body_r19", CubeListBuilder.create().texOffs(36, 20).addBox(-1.5F, 0.0F, -2.2750000953674316F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(0.0F, 10.925000190734863F, -0.3499999940395355F, 0.0F, 0.0F, -0.0348999984562397F));
        PartDefinition part32 = part12.addOrReplaceChild("Body_r20", CubeListBuilder.create().texOffs(36, 14).addBox(-4.5F, 0.0F, -2.2750000953674316F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.02500000037252903F)), PartPose.offsetAndRotation(0.0F, 11.0F, -0.25F, 0.0F, 0.0F, -0.013100000098347664F));
        PartDefinition part33 = part12.addOrReplaceChild("Body_r21", CubeListBuilder.create().texOffs(0, 93).addBox(0.0F, -6.0F, -2.5F, 2.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(-0.9247999787330627F, 17.726699829101562F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part34 = part12.addOrReplaceChild("Body_r22", CubeListBuilder.create().texOffs(66, 74).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(-3.5F, 17.549999237060547F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part35 = part12.addOrReplaceChild("Body_r23", CubeListBuilder.create().texOffs(90, 51).addBox(-1.0F, -6.0F, -2.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(-3.4000000953674316F, 17.450000762939453F, 2.0F, 0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part36 = part12.addOrReplaceChild("Body_r24", CubeListBuilder.create().texOffs(76, 18).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(-0.9247999787330627F, 17.601699829101562F, 2.0F, 0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part37 = part12.addOrReplaceChild("Body_r25", CubeListBuilder.create().texOffs(90, 60).addBox(-2.0F, -6.0F, -2.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(3.4000000953674316F, 17.450000762939453F, 2.0F, 0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part38 = part12.addOrReplaceChild("Body_r26", CubeListBuilder.create().texOffs(76, 27).addBox(-3.0F, -6.0F, -2.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(-0.10000000149011612F)), PartPose.offsetAndRotation(3.5F, 17.549999237060547F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part39 = part12.addOrReplaceChild("Body_r27", CubeListBuilder.create().texOffs(1, 113).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 15.0F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part40 = part12.addOrReplaceChild("Body_r28", CubeListBuilder.create().texOffs(1, 113).addBox(-1.0F, -6.0F, -2.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4000000953674316F, 14.899999618530273F, 2.0F, 0.08730000257492065F, 0.0F, 0.08730000257492065F));
        PartDefinition part41 = part12.addOrReplaceChild("Body_r29", CubeListBuilder.create().texOffs(1, 113).addBox(0.0F, -6.0F, -2.5F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9247999787330627F, 15.1766996383667F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part42 = part12.addOrReplaceChild("Body_r30", CubeListBuilder.create().texOffs(1, 113).addBox(-1.0F, -6.0F, -2.5F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9247999787330627F, 15.0516996383667F, 2.0F, 0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part43 = part12.addOrReplaceChild("Body_r31", CubeListBuilder.create().texOffs(1, 113).addBox(-2.0F, -6.0F, -2.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4000000953674316F, 14.899999618530273F, 2.0F, 0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part44 = part12.addOrReplaceChild("Body_r32", CubeListBuilder.create().texOffs(1, 113).addBox(-3.0F, -6.0F, -2.5F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 15.0F, -0.10000000149011612F, -0.08730000257492065F, 0.0F, -0.08730000257492065F));
        PartDefinition part45 = part12.addOrReplaceChild("Body_r33", CubeListBuilder.create().texOffs(20, 117).addBox(0.0F, -3.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.015799999237060547F, 11.977100372314453F, -1.8659000396728516F, 0.1225999966263771F, -0.0868000015616417F, -0.009100000374019146F));
        PartDefinition part46 = part12.addOrReplaceChild("Body_r34", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -3.0F, -0.5F, 8.0F, 3.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 3.050299882888794F, 2.0803000926971436F, 0.2574000060558319F, 0.0F, 0.0F));
        PartDefinition part47 = part12.addOrReplaceChild("Body_r35", CubeListBuilder.create().texOffs(20, 117).addBox(-4.0F, -7.0F, -0.5F, 8.0F, 9.0F, 1.0F, new CubeDeformation(0.05000000074505806F)), PartPose.offsetAndRotation(-0.02500000037252903F, 9.981599807739258F, 1.7985999584197998F, -0.03929999843239784F, 0.0F, 0.0F));
        PartDefinition part48 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part49 = part48.addOrReplaceChild("LeftArm_r1", CubeListBuilder.create().texOffs(20, 117).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(0.7268000245094299F, -1.809000015258789F, -0.02500000037252903F, 0.0F, 0.0F, 0.23559999465942383F));
        PartDefinition part50 = part48.addOrReplaceChild("LeftArm_r2", CubeListBuilder.create().texOffs(20, 117).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(1.0556999444961548F, 1.3842999935150146F, -0.02500000037252903F, 0.0F, 0.0F, -0.06109999865293503F));
        PartDefinition part51 = part48.addOrReplaceChild("LeftArm_r3", CubeListBuilder.create().texOffs(90, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.32499998807907104F)), PartPose.offsetAndRotation(1.0F, 7.5F, 0.0F, 0.01889999955892563F, -0.004699999932199717F, 0.014499999582767487F));
        PartDefinition part52 = part48.addOrReplaceChild("LeftArm_r4", CubeListBuilder.create().texOffs(80, 74).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(1.0F, 6.800000190734863F, 0.0F, -0.0203000009059906F, -0.004699999932199717F, 0.014499999582767487F));
        PartDefinition part53 = part48.addOrReplaceChild("LeftArm_r5", CubeListBuilder.create().texOffs(78, 86).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(1.0F, 5.199999809265137F, 0.0F, -0.027000000700354576F, 0.04430000111460686F, -0.1307000070810318F));
        PartDefinition part54 = part48.addOrReplaceChild("LeftArm_r6", CubeListBuilder.create().texOffs(80, 40).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(1.0F, 4.0F, 0.0F, -0.004399999976158142F, 0.0348999984562397F, 0.0F));
        PartDefinition part55 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part56 = part55.addOrReplaceChild("RightArm_r1", CubeListBuilder.create().texOffs(20, 117).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(-0.7268000245094299F, -1.809000015258789F, -0.02500000037252903F, 0.0F, 0.0F, -0.23559999465942383F));
        PartDefinition part57 = part55.addOrReplaceChild("RightArm_r2", CubeListBuilder.create().texOffs(20, 117).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.30000001192092896F)), PartPose.offsetAndRotation(-1.0556999444961548F, 1.3842999935150146F, -0.02500000037252903F, 0.0F, 0.0F, 0.06109999865293503F));
        PartDefinition part58 = part55.addOrReplaceChild("RightArm_r3", CubeListBuilder.create().texOffs(0, 81).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-1.0F, 6.800000190734863F, 0.0F, -0.0203000009059906F, 0.004699999932199717F, -0.014499999582767487F));
        PartDefinition part59 = part55.addOrReplaceChild("RightArm_r4", CubeListBuilder.create().texOffs(0, 87).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-1.0F, 5.199999809265137F, 0.0F, -0.027000000700354576F, -0.04430000111460686F, 0.1307000070810318F));
        PartDefinition part60 = part55.addOrReplaceChild("RightArm_r5", CubeListBuilder.create().texOffs(80, 80).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.20000000298023224F)), PartPose.offsetAndRotation(-1.0F, 4.0F, 0.0F, -0.004399999976158142F, -0.0348999984562397F, 0.0F));
        PartDefinition part61 = part55.addOrReplaceChild("RightArm_r6", CubeListBuilder.create().texOffs(90, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.32499998807907104F)), PartPose.offsetAndRotation(-1.0F, 7.5F, 0.0F, 0.01889999955892563F, 0.004699999932199717F, -0.014499999582767487F));
        PartDefinition part62 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part63 = part62.addOrReplaceChild("RightLeg_r1", CubeListBuilder.create().texOffs(94, 33).addBox(0.0F, -1.5F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(-1.475000023841858F, 7.025000095367432F, 1.9500000476837158F, 0.0F, 0.0F, -0.6980999708175659F));
        PartDefinition part64 = part62.addOrReplaceChild("RightLeg_r2", CubeListBuilder.create().texOffs(94, 86).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(0.0F, 7.099999904632568F, 1.3250000476837158F, -0.7940999865531921F, 0.0F, 0.0F));
        PartDefinition part65 = part62.addOrReplaceChild("RightLeg_r3", CubeListBuilder.create().texOffs(96, 73).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(0.0F, 7.0F, -0.6000000238418579F, -0.6980999708175659F, 0.0F, 0.0F));
        PartDefinition part66 = part62.addOrReplaceChild("RightLeg_r4", CubeListBuilder.create().texOffs(90, 46).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.3499999940395355F)), PartPose.offsetAndRotation(0.0F, 7.25F, 0.0F, 0.0F, 0.0348999984562397F, 0.0348999984562397F));
        PartDefinition part67 = part62.addOrReplaceChild("RightLeg_r5", CubeListBuilder.create().texOffs(90, 92).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.02500000037252903F, 3.5999999046325684F, 2.200000047683716F, 0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part68 = part62.addOrReplaceChild("RightLeg_r6", CubeListBuilder.create().texOffs(78, 92).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.5999999046325684F, -0.30000001192092896F, -0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part69 = part62.addOrReplaceChild("RightLeg_r7", CubeListBuilder.create().texOffs(86, 8).addBox(-1.0F, -2.5F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2000000476837158F, 2.5F, 0.0F, 0.0F, 0.0F, -0.052400000393390656F));
        PartDefinition part70 = part62.addOrReplaceChild("RightLeg_r8", CubeListBuilder.create().texOffs(54, 82).addBox(-1.0F, -2.5F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2000000476837158F, 2.5F, 0.0F, 0.0F, 0.0F, 0.052400000393390656F));
        PartDefinition part71 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part72 = part71.addOrReplaceChild("LeftLeg_r1", CubeListBuilder.create().texOffs(20, 94).addBox(-2.0F, -1.5F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(1.475000023841858F, 7.025000095367432F, 1.9500000476837158F, 0.0F, 0.0F, 0.6980999708175659F));
        PartDefinition part73 = part71.addOrReplaceChild("LeftLeg_r2", CubeListBuilder.create().texOffs(90, 69).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(0.0F, 7.099999904632568F, 1.3250000476837158F, -0.7940999865531921F, 0.0F, 0.0F));
        PartDefinition part74 = part71.addOrReplaceChild("LeftLeg_r3", CubeListBuilder.create().texOffs(96, 39).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.15000000596046448F)), PartPose.offsetAndRotation(0.0F, 7.0F, -0.6000000238418579F, -0.6980999708175659F, 0.0F, 0.0F));
        PartDefinition part75 = part71.addOrReplaceChild("LeftLeg_r4", CubeListBuilder.create().texOffs(90, 28).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.3499999940395355F)), PartPose.offsetAndRotation(0.0F, 7.25F, 0.0F, 0.0F, -0.017500000074505806F, -0.017500000074505806F));
        PartDefinition part76 = part71.addOrReplaceChild("LeftLeg_r5", CubeListBuilder.create().texOffs(54, 92).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.02500000037252903F, 3.5999999046325684F, 2.200000047683716F, 0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part77 = part71.addOrReplaceChild("LeftLeg_r6", CubeListBuilder.create().texOffs(42, 92).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.5999999046325684F, -0.30000001192092896F, -0.052400000393390656F, 0.0F, 0.0F));
        PartDefinition part78 = part71.addOrReplaceChild("LeftLeg_r7", CubeListBuilder.create().texOffs(66, 83).addBox(-1.0F, -2.5F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2000000476837158F, 2.5F, 0.0F, 0.0F, 0.0F, 0.052400000393390656F));
        PartDefinition part79 = part71.addOrReplaceChild("LeftLeg_r8", CubeListBuilder.create().texOffs(42, 82).addBox(-1.0F, -2.5F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2000000476837158F, 2.5F, 0.0F, 0.0F, 0.0F, -0.052400000393390656F));
        PartDefinition part80 = partdefinition.addOrReplaceChild("Leftboot", CubeListBuilder.create().texOffs(0, 73).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part81 = part80.addOrReplaceChild("LeftLeg_r9", CubeListBuilder.create().texOffs(96, 43).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(0.10000000149011612F, 11.5F, -2.200000047683716F, 0.0F, -0.09160000085830688F, 0.0F));
        PartDefinition part82 = partdefinition.addOrReplaceChild("Rightboot", CubeListBuilder.create().texOffs(50, 74).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.125F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part83 = part82.addOrReplaceChild("RightLeg_r9", CubeListBuilder.create().texOffs(98, 15).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-0.10000000149011612F, 11.5F, -2.200000047683716F, 0.0F, 0.09160000085830688F, 0.0F));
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
