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

public class ShishakHelmetModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "shishak_helmet_armor"), "main");
    public final ModelPart Head;

    public ShishakHelmetModel(ModelPart root) {
        this.Head = root.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(40, 49).addBox(-0.4968999922275543F, -9.300399780273438F, -4.447500228881836F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(89, 0).addBox(0.003100000089034438F, -13.000399589538574F, -1.4474999904632568F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 46).addBox(4.331600189208984F, -4.969699859619141F, -4.447500228881836F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 64).addBox(-4.5F, -4.969699859619141F, 4.530700206756592F, 9.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(20, 49).addBox(-5.331600189208984F, -4.969699859619141F, -4.447500228881836F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(4, 88).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.199999809265137F, -4.269700050354004F, -4.529099941253662F, 0.28360000252723694F, 0.0F, 0.3926999866962433F));
        PartDefinition part3 = part1.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(20, 81).addBox(-1.5F, -0.3012999892234802F, -4.739500045776367F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.100000023841858F, -5.002200126647949F, -0.44920000433921814F, 0.0F, 0.0F, -0.12219999730587006F));
        PartDefinition part4 = part1.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(24, 26).addBox(-4.5F, -1.2800999879837036F, -4.573299884796143F, 4.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.10909999907016754F, -8.07960033416748F, 0.1257999986410141F, 0.0F, 0.0F, -0.1046999990940094F));
        PartDefinition part5 = part1.addOrReplaceChild("head_r4", CubeListBuilder.create().texOffs(20, 36).addBox(3.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, 0.0F, 0.0F, -0.2093999981880188F));
        PartDefinition part6 = part1.addOrReplaceChild("head_r5", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.199999809265137F, -4.269700050354004F, -4.529099941253662F, 0.28360000252723694F, 0.0F, -0.3926999866962433F));
        PartDefinition part7 = part1.addOrReplaceChild("head_r6", CubeListBuilder.create().texOffs(20, 32).addBox(0.5F, -0.3012999892234802F, -4.739500045776367F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.100000023841858F, -5.002200126647949F, -0.44920000433921814F, 0.0F, 0.0F, 0.12219999730587006F));
        PartDefinition part8 = part1.addOrReplaceChild("head_r7", CubeListBuilder.create().texOffs(24, 81).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.926000118255615F, -5.163300037384033F, -0.08730000257492065F, 0.0F, 0.0F));
        PartDefinition part9 = part1.addOrReplaceChild("head_r8", CubeListBuilder.create().texOffs(52, 0).addBox(-4.5F, -0.3012999892234802F, -4.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.2093999981880188F, 0.0F, 0.0F));
        PartDefinition part10 = part1.addOrReplaceChild("head_r9", CubeListBuilder.create().texOffs(86, 0).addBox(0.0F, -2.0F, -1.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003100000089034438F, -11.000399589538574F, 0.05249999836087227F, 0.0F, 1.5707999467849731F, 0.0F));
        PartDefinition part11 = part1.addOrReplaceChild("head_r10", CubeListBuilder.create().texOffs(24, 16).addBox(0.5F, -1.2800999879837036F, -4.573299884796143F, 4.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.10909999907016754F, -8.07960033416748F, 0.1257999986410141F, 0.0F, 0.0F, 0.1046999990940094F));
        PartDefinition part12 = part1.addOrReplaceChild("head_r11", CubeListBuilder.create().texOffs(52, 5).addBox(-4.5F, -0.3012999892234802F, 3.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, 0.2093999981880188F, 0.0F, 0.0F));
        PartDefinition part13 = part1.addOrReplaceChild("head_r12", CubeListBuilder.create().texOffs(40, 36).addBox(-4.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, 0.0F, 0.0F, 0.2093999981880188F));
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
