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

public class SantaHatModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(ServermodAddon.MOD_ID, "santa_hat"), "main");

    public final ModelPart hat;

    public SantaHatModel(ModelPart root) {
        this.hat = root.getChild("hat");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition hat = partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition hat1 = hat.addOrReplaceChild("hat1",
                CubeListBuilder.create().texOffs(0, 55).addBox(-4.0F, -0.5F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.85F)),
                PartPose.offsetAndRotation(0.0F, -7.18F, 0.0F, -0.1309F, 0.0F, 0.0F));
        PartDefinition hat2 = hat1.addOrReplaceChild("hat2",
                CubeListBuilder.create().texOffs(32, 53).addBox(-3.5F, -2.98F, -3.5957F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));
        PartDefinition hat3 = hat2.addOrReplaceChild("hat3",
                CubeListBuilder.create().texOffs(0, 46).addBox(-1.5F, -3.1768F, -3.6768F, 5.0F, 4.0F, 5.0F),
                PartPose.offsetAndRotation(-1.0F, -2.0F, 0.5F, -0.3927F, 0.0F, 0.0F));
        PartDefinition hat4 = hat3.addOrReplaceChild("hat4",
                CubeListBuilder.create().texOffs(24, 53).addBox(0.5F, -3.0957F, -3.731F, 3.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(-1.0F, -2.25F, 0.75F, -0.3927F, 0.0F, 0.0F));
        hat4.addOrReplaceChild("hat5",
                CubeListBuilder.create().texOffs(20, 45).addBox(-2.2441F, -4.0541F, -2.0F, 4.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(2.0F, -1.0F, -2.0F, -1.5708F, -1.3963F, 1.5708F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.hat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
