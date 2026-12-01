package net.lainy.servermodarmors.item; // <-- Проверь, чтобы пакет совпадал с твоим модом!

import net.lainy.servermodarmors.ServermodAddon;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class CustomGeoArmorItem extends ArmorItem implements GeoItem, ICurioItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String modelName;
    private final String itemTexturePath;
    private final String armorTexturePath;
    private final boolean renderItemAsGeo;
    private final boolean curiosOnly;

    public CustomGeoArmorItem(ArmorMaterial material, Type type, Properties properties, String modelName) {
        this(material, type, properties, modelName, "item/" + modelName,
                "item/" + modelName, true, false);
    }

    public CustomGeoArmorItem(ArmorMaterial material, Type type, Properties properties, String modelName, boolean curiosOnly) {
        this(material, type, properties, modelName, "item/" + modelName,
                "item/" + modelName, true, curiosOnly);
    }

    public CustomGeoArmorItem(ArmorMaterial material, Type type, Properties properties,
                              String modelName, String armorTexturePath) {
        this(material, type, properties, modelName, "item/" + modelName,
                armorTexturePath, false, false);
    }

    public CustomGeoArmorItem(ArmorMaterial material, Type type, Properties properties,
                              String modelName, String armorTexturePath, boolean curiosOnly) {
        this(material, type, properties, modelName, "item/" + modelName,
                armorTexturePath, false, curiosOnly);
    }

    private CustomGeoArmorItem(ArmorMaterial material, Type type, Properties properties,
                               String modelName, String itemTexturePath, String armorTexturePath,
                               boolean renderItemAsGeo, boolean curiosOnly) {
        super(material, type, properties);
        this.modelName = modelName;
        this.itemTexturePath = itemTexturePath;
        this.armorTexturePath = armorTexturePath;
        this.renderItemAsGeo = renderItemAsGeo;
        this.curiosOnly = curiosOnly;
    }

    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        if (this.curiosOnly) {
            return null;
        }
        return super.getEquipmentSlot(stack);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        if (slot == EquipmentSlot.CHEST) {
            if (this.curiosOnly) {
                return ServermodAddon.MOD_ID + ":textures/models/armor/gender/empty_layer_1.png";
            }
            return ServermodAddon.MOD_ID + ":textures/models/armor/gender/geo_" + this.modelName + "_layer_1.png";
        }
        return super.getArmorTexture(stack, entity, slot, type);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private GeoArmorRenderer<CustomGeoArmorItem> armorRenderer;
            private GeoItemRenderer<CustomGeoArmorItem> itemRenderer;

            // Отрисовка НА ИГРОКЕ (в слоте шлема и нагрудника)
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                if (this.armorRenderer == null) {
                    this.armorRenderer = new GeoArmorRenderer<>(new CustomArmorModel(
                            CustomGeoArmorItem.this.modelName, CustomGeoArmorItem.this.armorTexturePath));
                }
                this.armorRenderer.prepForRender(livingEntity, itemStack, equipmentSlot, original);
                return this.armorRenderer;
            }

            // Отрисовка В РУКЕ и ИНВЕНТАРЕ (по настройкам из models/item/*.json)
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (!CustomGeoArmorItem.this.renderItemAsGeo) {
                    return null;
                }
                if (this.itemRenderer == null) {
                    this.itemRenderer = new GeoItemRenderer<>(new CustomArmorModel(
                            CustomGeoArmorItem.this.modelName, CustomGeoArmorItem.this.itemTexturePath));
                }
                return this.itemRenderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
