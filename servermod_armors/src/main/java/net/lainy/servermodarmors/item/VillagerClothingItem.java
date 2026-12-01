package net.lainy.servermodarmors.item;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.compat.WildfireGenderCompat;
import net.lainy.servermodarmors.client.model.SantaHatModel;
import net.lainy.servermodarmors.client.model.VillagerClothingModel;
import net.lainy.servermodarmors.client.model.VillagerMaskModel;
import net.lainy.servermodarmors.client.model.WitchHatModel;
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

public class VillagerClothingItem extends ArmorItem {
    public enum ModelType {
        CLOTHING,
        WITCH_HAT,
        SANTA_HAT,
        MASK_64,
        MASK_128
    }

    private final String armorTexture;
    private final String genderTexture;
    private final ModelType modelType;

    public VillagerClothingItem(ArmorMaterial material, Type type, Properties properties, String clothingTextureName) {
        this(material, type, properties,
                ServermodAddon.MOD_ID + ":textures/entities/clothing/" + clothingTextureName + ".png",
                type == Type.CHESTPLATE
                        ? ServermodAddon.MOD_ID + ":textures/models/armor/gender/clothing_" + clothingTextureName + "_layer_1.png"
                        : null,
                ModelType.CLOTHING);
    }

    public VillagerClothingItem(ArmorMaterial material, Type type, Properties properties,
                                String armorTexture, ModelType modelType) {
        this(material, type, properties, armorTexture, null, modelType);
    }

    private VillagerClothingItem(ArmorMaterial material, Type type, Properties properties,
                                 String armorTexture, String genderTexture, ModelType modelType) {
        super(material, type, properties);
        this.armorTexture = armorTexture;
        this.genderTexture = genderTexture;
        this.modelType = modelType;
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        if (slot == EquipmentSlot.CHEST && type == null && this.genderTexture != null
                && WildfireGenderCompat.isCalledFromWildfireGender()) {
            return this.genderTexture;
        }
        return this.armorTexture;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private HumanoidModel<?> armorModel;

            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity living, ItemStack stack,
                                                                   EquipmentSlot slot, HumanoidModel<?> defaultModel) {
                if (this.armorModel == null) {
                    this.armorModel = buildModel(slot);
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

    private HumanoidModel<?> buildModel(EquipmentSlot slot) {
        ModelPart empty = new ModelPart(Collections.emptyList(), Collections.emptyMap());
        return switch (this.modelType) {
            case WITCH_HAT -> {
                ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(WitchHatModel.LAYER_LOCATION);
                yield new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                        "head", root.getChild("hat"),
                        "hat", empty,
                        "body", empty,
                        "right_arm", empty,
                        "left_arm", empty,
                        "right_leg", empty,
                        "left_leg", empty
                )));
            }
            case SANTA_HAT -> {
                ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(SantaHatModel.LAYER_LOCATION);
                yield new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                        "head", root.getChild("hat"),
                        "hat", empty,
                        "body", empty,
                        "right_arm", empty,
                        "left_arm", empty,
                        "right_leg", empty,
                        "left_leg", empty
                )));
            }
            case MASK_64 -> {
                ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(VillagerMaskModel.LAYER_LOCATION_64);
                yield new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                        "head", root.getChild("head"),
                        "hat", empty,
                        "body", empty,
                        "right_arm", empty,
                        "left_arm", empty,
                        "right_leg", empty,
                        "left_leg", empty
                )));
            }
            case MASK_128 -> {
                ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(VillagerMaskModel.LAYER_LOCATION_128);
                yield new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                        "head", root.getChild("head"),
                        "hat", empty,
                        "body", empty,
                        "right_arm", empty,
                        "left_arm", empty,
                        "right_leg", empty,
                        "left_leg", empty
                )));
            }
            case CLOTHING -> {
                ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(VillagerClothingModel.LAYER_LOCATION);
                yield new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of(
                        "head", slot == EquipmentSlot.HEAD ? root.getChild("head") : empty,
                        "hat", slot == EquipmentSlot.HEAD ? root.getChild("hat") : empty,
                        "body", slot == EquipmentSlot.CHEST ? root.getChild("body") : empty,
                        "right_arm", slot == EquipmentSlot.CHEST ? root.getChild("right_arm") : empty,
                        "left_arm", slot == EquipmentSlot.CHEST ? root.getChild("left_arm") : empty,
                        "right_leg", (slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET) ? root.getChild("right_leg") : empty,
                        "left_leg", (slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET) ? root.getChild("left_leg") : empty
                )));
            }
        };
    }
}
