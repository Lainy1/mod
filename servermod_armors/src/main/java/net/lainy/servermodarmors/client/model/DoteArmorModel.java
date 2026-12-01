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

public class DoteArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "dote_armor"), "main");
    public final ModelPart Head;
    public final ModelPart bone2;
    public final ModelPart bone;
    public final ModelPart Body;
    public final ModelPart bone3;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart RightLeg2;
    public final ModelPart LeftLeg;
    public final ModelPart LeftLeg2;

    public DoteArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
        this.bone2 = this.Head.getChild("bone2");
        this.bone = this.Head.getChild("bone");
        this.Body = root.getChild("Body");
        this.bone3 = this.Body.getChild("bone3");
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
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5199999809265137F)).texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.75F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 56).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(24, 54).addBox(-2.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -2.9000000953674316F, -5.0F, -0.3490999937057495F, 0.0F, 0.0F));
        PartDefinition part3 = part1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(36, 59).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9000000953674316F, -5.5F, -0.3490999937057495F, 0.0F, 0.0F));
        PartDefinition part4 = part1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(56, 9).addBox(-4.5F, -2.0F, 0.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6000000238418579F, -4.550000190734863F, 0.305400013923645F, 0.0F, 0.0F));
        PartDefinition part5 = part1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 30).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9000000953674316F, -4.550000190734863F, -0.305400013923645F, 0.0F, 0.0F));
        PartDefinition part6 = part1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 74).mirror().addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 8.0F, new CubeDeformation(0.574999988079071F)).mirror(false).texOffs(0, 89).mirror().addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 8.0F, new CubeDeformation(0.5F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.3926999866962433F));
        PartDefinition part7 = part1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 74).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 8.0F, new CubeDeformation(0.574999988079071F)).texOffs(0, 89).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 8.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(5.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.3926999866962433F));
        PartDefinition part8 = part1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -6.5F, -5.5F, 0.0F, -0.3490999937057495F, 0.0F));
        PartDefinition part9 = part8.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(24, 50).addBox(-0.5F, -5.0F, -3.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 60).addBox(-0.5F, -2.0F, -3.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5235999822616577F, 0.0F, 0.0F));
        PartDefinition part10 = part1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -6.5F, -5.5F, 0.0F, 0.3490999937057495F, 0.0F));
        PartDefinition part11 = part10.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(24, 50).addBox(-0.5F, -5.0F, -3.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 60).addBox(-0.5F, -2.0F, -3.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5235999822616577F, 0.0F, 0.0F));
        PartDefinition part12 = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(0, 32).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(69, 6).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.2750000059604645F)).texOffs(3, 2).addBox(5.0F, 13.0F, 3.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part13 = part12.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(71, 0).addBox(0.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(63, 0).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 11.0F, 3.0F, -0.13089999556541443F, -0.3926999866962433F, 2.661600112915039F));
        PartDefinition part14 = part12.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 103).mirror().addBox(0.5F, -1.0F, -0.10000000149011612F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 12.0F, -2.5F, -0.12780000269412994F, -0.028300000354647636F, -0.21639999747276306F));
        PartDefinition part15 = part12.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 103).addBox(-2.5F, -1.0F, -0.10000000149011612F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, -2.5F, -0.12780000269412994F, 0.028300000354647636F, 0.21639999747276306F));
        PartDefinition part16 = part12.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 67).addBox(-3.5F, 0.0F, 0.15000000596046448F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)), PartPose.offsetAndRotation(0.0F, 12.0F, 2.5F, 0.13089999556541443F, 0.0F, 0.0F));
        PartDefinition part17 = part12.addOrReplaceChild("BodyLayer_r1", CubeListBuilder.create().texOffs(44, 47).addBox(0.5F, 0.5F, -2.5F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.07500000298023224F)), PartPose.offsetAndRotation(-5.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.26179999113082886F));
        PartDefinition part18 = part12.addOrReplaceChild("BodyLayer_r2", CubeListBuilder.create().texOffs(28, 48).addBox(0.5F, 0.5F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.17499999701976776F)), PartPose.offsetAndRotation(-5.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.3490999937057495F));
        PartDefinition part19 = part12.addOrReplaceChild("BodyLayer_r3", CubeListBuilder.create().texOffs(44, 47).mirror().addBox(-4.5F, 0.5F, -2.5F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.07500000298023224F)).mirror(false), PartPose.offsetAndRotation(5.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.26179999113082886F));
        PartDefinition part20 = part12.addOrReplaceChild("BodyLayer_r4", CubeListBuilder.create().texOffs(28, 48).mirror().addBox(-3.5F, 0.5F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.17499999701976776F)).mirror(false), PartPose.offsetAndRotation(5.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.3490999937057495F));
        PartDefinition part21 = part12.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(12, 60).addBox(-2.5F, -1.0F, -0.10000000149011612F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.012500000186264515F)), PartPose.offsetAndRotation(0.0F, 12.0F, -2.5F, -0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part22 = part21.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(56, 11).addBox(-2.0F, -2.0F, 0.4000000059604645F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, -0.5F, 0.0F, 0.0F, 0.7853999733924866F));
        PartDefinition part23 = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(32, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.35249999165534973F)).texOffs(0, 50).addBox(0.0F, -4.0F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.2524999976158142F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition part24 = part23.addOrReplaceChild("LeftArmLayer_r1", CubeListBuilder.create().texOffs(56, 0).addBox(-2.0F, 0.0F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.2216999530792236F));
        PartDefinition part25 = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(28, 32).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.35249999165534973F)).texOffs(12, 50).addBox(-1.0F, -4.0F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.2524999976158142F)), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition part26 = part25.addOrReplaceChild("LeftArmLayer_r2", CubeListBuilder.create().texOffs(24, 59).addBox(-2.0F, -4.0F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.9198999404907227F));
        PartDefinition part27 = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(44, 32).addBox(-2.0999999046325684F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.3499999940395355F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part28 = partdefinition.addOrReplaceChild("RightLeg2", CubeListBuilder.create().texOffs(48, 24).addBox(-2.0999999046325684F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.36500000953674316F)).texOffs(48, 16).addBox(-2.5999999046325684F, 9.5F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part29 = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(44, 32).mirror().addBox(-1.899999976158142F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.3499999940395355F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        PartDefinition part30 = partdefinition.addOrReplaceChild("LeftLeg2", CubeListBuilder.create().texOffs(48, 24).mirror().addBox(-1.899999976158142F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.36500000953674316F)).mirror(false).texOffs(48, 16).mirror().addBox(-2.4000000953674316F, 9.5F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.899999976158142F, 12.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
