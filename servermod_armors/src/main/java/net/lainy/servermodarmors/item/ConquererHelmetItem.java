package net.lainy.servermodarmors.item;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.client.model.ConquererHelmetModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.Map;
import java.util.function.Consumer;

public class ConquererHelmetItem extends ArmorItem {
    public ConquererHelmetItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return ServermodAddon.MOD_ID + ":textures/entities/conquerer_helmet.png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private HumanoidModel<?> armorModel;

            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity living, ItemStack stack,
                                                                   EquipmentSlot slot, HumanoidModel<?> defaultModel) {
                if (this.armorModel == null) {
                    ModelPart root = Minecraft.getInstance().getEntityModels()
                            .bakeLayer(ConquererHelmetModel.LAYER_LOCATION);
                    ConquererHelmetModel<?> model = new ConquererHelmetModel<>(root);
                    ModelPart empty = new ModelPart(Collections.emptyList(), Collections.emptyMap());
                    this.armorModel = new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                            "head", model.bipedHead,
                            "hat", empty,
                            "body", empty,
                            "right_arm", empty,
                            "left_arm", empty,
                            "right_leg", empty,
                            "left_leg", empty
                    )));
                }
                this.armorModel.crouching = defaultModel.crouching;
                this.armorModel.riding = defaultModel.riding;
                this.armorModel.young = defaultModel.young;
                this.armorModel.leftArmPose = defaultModel.leftArmPose;
                this.armorModel.rightArmPose = defaultModel.rightArmPose;
                return this.armorModel;
            }
        });
    }
}
