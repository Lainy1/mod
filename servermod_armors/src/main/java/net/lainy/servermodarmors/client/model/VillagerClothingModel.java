package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class VillagerClothingModel<T extends LivingEntity> extends HumanoidModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(ServermodAddon.MOD_ID, "villager_clothing"), "main");

    public final ModelPart hatRim;

    public VillagerClothingModel(ModelPart root) {
        super(root);
        this.hatRim = this.head.getChild("hat_rim");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(new CubeDeformation(0.25F), 0.0F);
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.getChild("head");
        head.addOrReplaceChild("hat_rim",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .addBox(-8.0F, -8.0F, -5.0F, 16.0F, 16.0F, 0.0F, CubeDeformation.NONE),
                PartPose.rotation(-((float) Math.PI / 2.0F), 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setAllVisible(boolean visible) {
        super.setAllVisible(visible);
        this.hatRim.visible = visible;
    }
}
