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

public class CoifArmorModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "coif_armor"), "main");
    public final ModelPart Head;

    public CoifArmorModel(ModelPart root) {
        this.Head = root.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(26, 49).addBox(-4.5F, -8.88230037689209F, -4.647500038146973F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(33, 40).mirror().addBox(-4.667799949645996F, -0.3165000081062317F, -4.573200225830078F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, -0.07419999688863754F, 0.0F, 0.0F, 0.08730000257492065F));
        PartDefinition part3 = part1.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(26, 55).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.20200000703334808F, 1.970900058746338F, 0.1046999990940094F, 0.0F, 0.0F));
        PartDefinition part4 = part1.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(26, 55).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5020999908447266F, -4.029099941253662F, -0.1046999990940094F, 0.0F, 0.0F));
        PartDefinition part5 = part1.addOrReplaceChild("head_r4", CubeListBuilder.create().texOffs(37, 48).addBox(-4.5F, -0.3012999892234802F, 3.739500045776367F, 9.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.7195000648498535F, -0.1404999941587448F, 0.10040000081062317F, 0.0F, 0.0F));
        PartDefinition part6 = part1.addOrReplaceChild("head_r5", CubeListBuilder.create().texOffs(33, 40).addBox(3.667799949645996F, -0.3165000081062317F, -4.573200225830078F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, -0.07419999688863754F, 0.0F, 0.0F, -0.08730000257492065F));
        PartDefinition part7 = part1.addOrReplaceChild("head_r6", CubeListBuilder.create().texOffs(33, 53).addBox(-4.5F, -0.3012999892234802F, -4.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, -0.07419999688863754F, -0.2093999981880188F, 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
