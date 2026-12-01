package net.lainy.servermodarmors.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lainy.servermodarmors.item.CustomArmorModel;
import net.lainy.servermodarmors.item.CustomGeoArmorItem;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class CustomCuriosArmorRenderer implements ICurioRenderer {
    private final GeoArmorRenderer<CustomGeoArmorItem> renderer;
    private final float scale;

    public CustomCuriosArmorRenderer(String modelName) {
        this(modelName, "item/" + modelName, 1.0F);
    }

    public CustomCuriosArmorRenderer(String modelName, float scale) {
        this(modelName, "item/" + modelName, scale);
    }

    public CustomCuriosArmorRenderer(String modelName, String texturePath) {
        this(modelName, texturePath, 1.0F);
    }

    public CustomCuriosArmorRenderer(String modelName, String texturePath, float scale) {
        this.renderer = new GeoArmorRenderer<>(new CustomArmorModel(modelName, texturePath));
        this.scale = scale;
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack stack,
            SlotContext slotContext,
            PoseStack matrixStack,
            RenderLayerParent<T, M> renderLayerParent,
            MultiBufferSource renderTypeBuffer,
            int light,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (!(stack.getItem() instanceof CustomGeoArmorItem item)) {
            return;
        }

        if (!(renderLayerParent.getModel() instanceof HumanoidModel<?> baseModel)) {
            return;
        }

        LivingEntity entity = slotContext.entity();
        EquipmentSlot slot = switch (slotContext.identifier()) {
            case "head" -> EquipmentSlot.HEAD;
            case "feet" -> EquipmentSlot.FEET;
            default -> EquipmentSlot.CHEST;
        };

        // 1. Подготавливаем рендерер GeckoLib (передаем реальную модель игрока вместо null!)
        this.renderer.prepForRender(entity, stack, slot, baseModel);

        // 2. Синхронизируем позу и повороты конечностей/головы с моделью игрока
        ICurioRenderer.followBodyRotations(entity, this.renderer);

        // 3. Получаем текстуру и буфер рендера
        ResourceLocation texture = this.renderer.getTextureLocation(item);
        RenderType renderType = this.renderer.getRenderType(item, texture, renderTypeBuffer, partialTicks);
        VertexConsumer buffer = renderTypeBuffer.getBuffer(renderType);

        // 4. Применяем масштаб к модели (для увеличения баллона и т.п.)
        if (this.scale != 1.0F) {
            matrixStack.pushPose();
            matrixStack.scale(this.scale, this.scale, this.scale);
        }

        // 5. Вызываем renderToBuffer (он сам применит повороты костей и вызовет defaultRender внутри)
        this.renderer.renderToBuffer(
                matrixStack,
                buffer,
                light,
                OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F
        );

        if (this.scale != 1.0F) {
            matrixStack.popPose();
        }
    }
}
