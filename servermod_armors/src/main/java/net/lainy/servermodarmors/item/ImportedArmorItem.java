package net.lainy.servermodarmors.item;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.compat.WildfireGenderCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class ImportedArmorItem extends ArmorItem {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String[] PART_NAMES = {
            "head", "body", "left_arm", "right_arm", "left_leg", "right_leg", "hat"
    };

    private final String modelClassName;
    private final String textureName;

    public ImportedArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
        String materialName = material.getName().replace("servermod_armors:", "");
        if (type == Type.HELMET && "nightingale_gear".equals(materialName)) {
            this.modelClassName = "net.mcreator.relda.client.model.Modelhood";
        } else if (type == Type.HELMET && "twilight_marksman".equals(materialName)) {
            this.modelClassName = "net.lainy.servermodarmors.client.model.TwilightMarksmanHelmetModel";
        } else if (type == Type.BOOTS && "milan".equals(materialName)) {
            this.modelClassName = "net.lainy.servermodarmors.client.model.MilanBootsArmorModel";
        } else {
            this.modelClassName = modelClassFor(materialName);
        }
        this.textureName = type == Type.HELMET && "nightingale_gear".equals(materialName)
                ? "thiefhood" : textureFor(materialName);
    }

    private static String modelClassFor(String material) {
        return switch (material) {
            case "dwarven_armor", "dwarven_gear_2", "dwarven_adventurer_gear" -> "net.mcreator.relda.client.model.ModelDwarfgear";
            case "blackplate", "platearmor", "greenplate", "redplate" -> "net.mcreator.relda.client.model.Modelplatearmor";
            case "platearmor_2", "battered_armor", "blue_knight_armor" -> "net.mcreator.relda.client.model.Modelplatearmor2";
            case "blackknightgear", "crusader_gear", "dark_gear" -> "net.mcreator.relda.client.model.Modelcrusader_gear";
            case "fox_hide_armor", "wolf_hide_armor", "snow_wolf_hide_armor", "orcish_hood" -> "net.mcreator.relda.client.model.ModelWolf_hide_set";
            case "gambeson" -> "net.mcreator.relda.client.model.Modelgambeson";
            case "ranger_gear", "hunter_gear", "traveler_gear", "elligant_malumclothes", "mystic_gear", "sorcerer_gear" -> "net.mcreator.relda.client.model.Modelwizardgear1";
            case "nightingale_gear" -> "net.mcreator.relda.client.model.ModelRougegear";
            case "darkhood", "theif_gear" -> "net.mcreator.relda.client.model.Modelhood";
            case "lannistersoildergear", "norman_gear", "vassal_knight_gear" -> "net.mcreator.relda.client.model.Modelnorman_gear";
            case "the_grey_wizard_gear" -> "net.mcreator.relda.client.model.Modelgandalfgear";
            case "old_wiz_gear" -> "net.mcreator.relda.client.model.Modelgandalfgear";
            case "orcish_armor", "orcish_infantry_armor" -> "net.mcreator.relda.client.model.Modelorcarmor1";
            case "orcishgear_3" -> "net.mcreator.relda.client.model.Modelorcisharmor3";
            case "hound_armor" -> "net.mcreator.relda.client.model.Modelhoundarmor";
            case "dote_armour" -> "net.lainy.servermodarmors.client.model.DoteArmorModel";
            case "conqueror_of_hearts" -> "net.lainy.servermodarmors.client.model.KnightArmorModel";
            case "colossus" -> "net.lainy.servermodarmors.client.model.ColossusArmorModel";
            case "ancient_overlord" -> "net.lainy.servermodarmors.client.model.KingArmorModel";
            case "harbinger_of_the_plague" -> "net.lainy.servermodarmors.client.model.DoctorArmorModel";
            case "stranger" -> "net.lainy.servermodarmors.client.model.StrangerArmorModel";
            case "twilight_marksman" -> "net.lainy.servermodarmors.client.model.TwilightMarksmanArmorModel";
            case "banicent" -> "net.lainy.servermodarmors.client.model.BascinetHelmetModel";
            case "clothes", "ushcuinik" -> "net.lainy.servermodarmors.client.model.UshkuinikArmorModel";
            case "cupol" -> "net.lainy.servermodarmors.client.model.SpangenhelmModel";
            case "gothc" -> "net.lainy.servermodarmors.client.model.GothicArmorModel";
            case "koif" -> "net.lainy.servermodarmors.client.model.CoifArmorModel";
            case "milan" -> "net.lainy.servermodarmors.client.model.MilanArmorModel";
            case "russ" -> "net.lainy.servermodarmors.client.model.RusArmorModel";
            case "shishac" -> "net.lainy.servermodarmors.client.model.ShishakHelmetModel";
            case "steganka" -> "net.lainy.servermodarmors.client.model.StegankaArmorModel";
            case "tevton" -> "net.lainy.servermodarmors.client.model.TevtonArmorModel";
            default -> null;
        };
    }

    private static String textureFor(String material) {
        return switch (material) {
            case "dwarven_armor" -> "dwarfarmor";
            case "dwarven_gear_2" -> "dwarfgear2";
            case "dwarven_adventurer_gear" -> "dwarfgear";
            case "blue_knight_armor" -> "blueknightarmor";
            case "blackplate" -> "boarknightplate";
            case "blackknightgear" -> "blackknight";
            case "crusader_gear" -> "crusader_outflit";
            case "platearmor" -> "platearmor";
            case "platearmor_2" -> "platearmor2";
            case "battered_armor" -> "oldarmor";
            case "orcish_armor", "orcish_infantry_armor" -> "orcisharmor";
            case "orcishgear_3" -> "orcisharmor3";
            case "fox_hide_armor" -> "foxhide";
            case "wolf_hide_armor" -> "wolfhide";
            case "snow_wolf_hide_armor" -> "blackhide";
            case "hound_armor" -> "houndarmor";
            case "dark_gear" -> "darklordarmor";
            case "darkhood" -> "darkhood";
            case "nightingale_gear" -> "thiefgear";
            case "ranger_gear" -> "rangergear";
            case "hunter_gear" -> "huntergear";
            case "traveler_gear" -> "travelergear";
            case "gambeson" -> "footsoilder";
            case "lannistersoildergear" -> "soilderlannister";
            case "norman_gear" -> "normanarmor";
            case "vassal_knight_gear" -> "vasselknightarmor";
            case "elligant_malumclothes" -> "gear";
            case "the_grey_wizard_gear" -> "gandalfgear";
            case "old_wiz_gear" -> "gandalfgear2";
            case "mystic_gear" -> "sorcerersoutfitnocape";
            case "sorcerer_gear" -> "sorcerersoutfit";
            case "greenplate" -> "battaninplate";
            case "redplate" -> "lannisterknight";
            case "orcish_hood" -> "orcsummoner";
            case "theif_gear" -> "thiefhood";
            case "dote_armour" -> "dotearmourtext1";
            case "conqueror_of_hearts" -> "knight";
            case "colossus" -> "colossusarmor";
            case "ancient_overlord" -> "king";
            case "harbinger_of_the_plague" -> "doctor";
            case "stranger" -> "stranger";
            case "twilight_marksman" -> "twilight_marksman2";
            case "banicent", "milan" -> "hungsgugel";
            case "clothes", "cupol", "ushcuinik" -> "ushkui";
            case "gothc" -> "gotch";
            case "koif" -> "colf";
            case "russ", "shishac" -> "russ";
            case "steganka" -> "stegg";
            case "tevton" -> "tevton";
            case "cakes" -> "cakes_armor";
            default -> "blank";
        };
    }

    @Override
    public String getArmorTexture(ItemStack stack, net.minecraft.world.entity.Entity entity,
                                  EquipmentSlot slot, String type) {
        if (slot == EquipmentSlot.CHEST && type == null && WildfireGenderCompat.isCalledFromWildfireGender()) {
            return ServermodAddon.MOD_ID + ":textures/models/armor/gender/imp_" + textureName + "_layer_1.png";
        }
        if (slot == EquipmentSlot.FEET) {
            if ("platearmor".equals(textureName)) {
                return ServermodAddon.MOD_ID + ":textures/entities/armoredboots.png";
            }
            if ("oldarmor".equals(textureName)) {
                return ServermodAddon.MOD_ID + ":textures/entities/sturdyboots.png";
            }
        }
        return ServermodAddon.MOD_ID + ":textures/entities/" + textureName + ".png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private HumanoidModel<?> model;
            private boolean modelAttempted;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack,
                                                            EquipmentSlot slot, HumanoidModel<?> original) {
                if (slot == EquipmentSlot.FEET && ("platearmor".equals(textureName)
                        || "oldarmor".equals(textureName))) {
                    return original;
                }
                HumanoidModel<?> armorModel = model;
                if (!modelAttempted) {
                    modelAttempted = true;
                    armorModel = model = createModel(modelClassName, slot);
                }
                if (armorModel != null) {
                    armorModel.crouching = original.crouching;
                    armorModel.riding = original.riding;
                    armorModel.young = original.young;
                    armorModel.leftArmPose = original.leftArmPose;
                    armorModel.rightArmPose = original.rightArmPose;
                }
                return armorModel == null ? original : armorModel;
            }

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return null;
            }
        });
    }

    private HumanoidModel<?> createModel(String className, EquipmentSlot slot) {
        if (className == null) {
            return null;
        }
        try {
            Class<?> modelClass = Class.forName(className, true, ImportedArmorItem.class.getClassLoader());
            Field layerField = modelClass.getField("LAYER_LOCATION");
            ModelPart root = Minecraft.getInstance().getEntityModels()
                    .bakeLayer((net.minecraft.client.model.geom.ModelLayerLocation) layerField.get(null));
            Constructor<?> constructor = modelClass.getConstructor(ModelPart.class);
            Object sourceModel = constructor.newInstance(root);

            boolean isolateSlot = className.startsWith("net.lainy.servermodarmors.client.model.");
            Map<String, ModelPart> parts = new HashMap<>();
            for (String partName : PART_NAMES) {
                if (isolateSlot && !isPartForSlot(slot, partName)) {
                    parts.put(partName, new ModelPart(new ArrayList<>(), Map.of()));
                    continue;
                }
                Field field = null;
                if (slot == EquipmentSlot.FEET && ("left_leg".equals(partName) || "right_leg".equals(partName))) {
                    try {
                        field = findPartField(modelClass, partName.replace("_leg", "_boot"));
                    } catch (NoSuchFieldException ignored) {
                    }
                    if (field == null) {
                        try {
                            field = findPartField(modelClass, partName + "2");
                        } catch (NoSuchFieldException ignored) {
                        }
                    }
                }
                if (field == null) {
                    try {
                        field = findPartField(modelClass, partName);
                    } catch (NoSuchFieldException ignored) {
                    }
                }
                parts.put(partName, field != null ? (ModelPart) field.get(sourceModel) : new ModelPart(new ArrayList<>(), Map.of()));
            }
            ModelPart humanoidRoot = new ModelPart(new ArrayList<>(), parts);
            return new HumanoidModel<>(humanoidRoot);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            LOGGER.error("Failed to create armor model {} for texture {}", className, textureName, exception);
            return null;
        }
    }

    private static boolean isPartForSlot(EquipmentSlot slot, String partName) {
        return switch (slot) {
            case HEAD -> "head".equals(partName);
            case CHEST -> "body".equals(partName) || "left_arm".equals(partName) || "right_arm".equals(partName);
            case LEGS, FEET -> "left_leg".equals(partName) || "right_leg".equals(partName);
            default -> false;
        };
    }

    private Field findPartField(Class<?> modelClass, String partName) throws NoSuchFieldException {
        String normalized = partName.replace("_", "");
        for (Field field : modelClass.getFields()) {
            if (field.getType() == ModelPart.class
                    && field.getName().replace("_", "").equalsIgnoreCase(normalized)) {
                return field;
            }
        }
        throw new NoSuchFieldException(partName);
    }
}
