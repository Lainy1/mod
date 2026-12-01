package net.lainy.servermodarmors.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class HeadItemRenderer implements ICurioRenderer {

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
        matrixStack.pushPose();

        // 1. РџСЂРёРІСЏР·С‹РІР°РµРјСЃСЏ Рє РєРѕСЃС‚Рё РіРѕР»РѕРІС‹ (С‡С‚РѕР±С‹ РїСЂРµРґРјРµС‚ РґРІРёРіР°Р»СЃСЏ СЃ РіРѕР»РѕРІРѕР№)
        M model = renderLayerParent.getModel();
        if (model instanceof HumanoidModel) {
            ((HumanoidModel<?>) model).head.translateAndRotate(matrixStack);
        }

        // 2. Р’РђРќРР›Р¬РќР«Р• РўР РђРќРЎР¤РћР РњРђР¦РР (РўРѕС‡РЅР°СЏ РєРѕРїРёСЏ РёР· РєРѕРґР° Minecraft CustomHeadLayer)
        // Р‘РµР· СЌС‚РёС… С‚РѕС‡РЅС‹С… С†РёС„СЂ РѕР±С‹С‡РЅС‹Рµ РїСЂРµРґРјРµС‚С‹ РЅРµ РІСЃС‚Р°РЅСѓС‚ РЅР° РіРѕР»РѕРІСѓ РєР°Рє Р·Р°РґСѓРјР°РЅРѕ РІ Blockbench
        matrixStack.translate(0.0D, -0.25D, 0.0D);
        matrixStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        matrixStack.scale(0.625F, -0.625F, -0.625F); // РћР±СЂР°С‚Рё РІРЅРёРјР°РЅРёРµ РЅР° РјРёРЅСѓСЃС‹ - СЌС‚Рѕ РїРµСЂРµРІРѕСЂР°С‡РёРІР°РµС‚ РѕСЃРё РєР°Рє РЅСѓР¶РЅРѕ РёРіСЂРµ

        // 3. Р РµРЅРґРµСЂРёРј РєР°Рє РѕР±С‹С‡РЅС‹Р№ РїСЂРµРґРјРµС‚ РЅР° РіРѕР»РѕРІРµ
        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.HEAD,
                light,
                OverlayTexture.NO_OVERLAY,
                matrixStack,
                renderTypeBuffer,
                slotContext.entity().level(),
                slotContext.entity().getId()
        );

        matrixStack.popPose();
    }
}
