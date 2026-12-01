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

public class SpangenhelmModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(ServermodAddon.MOD_ID, "spangenhelm_armor"), "main");
    public final ModelPart Head;

    public SpangenhelmModel(ModelPart root) {
        this.Head = root.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition part1 = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition part2 = part1.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(24, 40).addBox(3.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021299999207258224F, -0.0044999998062849045F, -0.2093999981880188F));
        PartDefinition part3 = part1.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(60, 40).addBox(-4.5F, -0.3012999892234802F, -4.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.2312999963760376F, 0.0F, 0.0F));
        PartDefinition part4 = part1.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -1.2800999879837036F, -4.573299884796143F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021800000220537186F, 0.0F, 0.0F));
        PartDefinition part5 = part1.addOrReplaceChild("head_r4", CubeListBuilder.create().texOffs(60, 45).addBox(-4.5F, -0.3012999892234802F, 3.739500045776367F, 9.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, 0.1876000016927719F, 0.0F, 0.0F));
        PartDefinition part6 = part1.addOrReplaceChild("head_r5", CubeListBuilder.create().texOffs(0, 42).addBox(-4.667799949645996F, -0.3165000081062317F, -4.573299884796143F, 1.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.602200031280518F, 0.1257999986410141F, -0.021299999207258224F, 0.0044999998062849045F, 0.2093999981880188F));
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
