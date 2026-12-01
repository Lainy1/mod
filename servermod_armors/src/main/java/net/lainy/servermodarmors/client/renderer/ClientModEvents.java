package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.init.ModItems;
import net.lainy.servermodarmors.item.UniversalArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.lainy.servermodarmors.client.model.ConquererHelmetModel;
import net.lainy.servermodarmors.client.model.SantaHatModel;
import net.lainy.servermodarmors.client.model.VillagerClothingModel;
import net.lainy.servermodarmors.client.model.VillagerMaskModel;
import net.lainy.servermodarmors.client.model.WitchHatModel;
import net.lainy.servermodarmors.client.renderer.HeadItemRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@Mod.EventBusSubscriber(modid = ServermodAddon.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientModEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            registerGeoItem(ModItems.doom_boots.get(), EquipmentSlot.CHEST);

            // Р•СЃР»Рё РЅСѓР¶РЅРѕ РґР»СЏ РІС‚РѕСЂРѕРіРѕ РїСЂРµРґРјРµС‚Р° (brimstone):
            // CuriosRendererRegistry.register(ModItems.BRIMSTONE.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.brimstone.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.fox_hyper.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.fox.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.medic_mask.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.plague.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.n_vision.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.faradey.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.bandana.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.nimb.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.horns.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.headph.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.pensne.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.railman.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.ecto_goggles.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.resp.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.gas_mask_war.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.gas_resp.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.shlem.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.svar.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.barbarian_cape.get(), HeadItemRenderer::new);
            CuriosRendererRegistry.register(ModItems.gats_cape.get(), HeadItemRenderer::new);
        });
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ConquererHelmetModel.LAYER_LOCATION, ConquererHelmetModel::createBodyLayer);
        event.registerLayerDefinition(VillagerClothingModel.LAYER_LOCATION, VillagerClothingModel::createBodyLayer);
        event.registerLayerDefinition(WitchHatModel.LAYER_LOCATION, WitchHatModel::createBodyLayer);
        event.registerLayerDefinition(SantaHatModel.LAYER_LOCATION, SantaHatModel::createBodyLayer);
        event.registerLayerDefinition(VillagerMaskModel.LAYER_LOCATION_64, VillagerMaskModel::createBodyLayer64);
        event.registerLayerDefinition(VillagerMaskModel.LAYER_LOCATION_128, VillagerMaskModel::createBodyLayer128);
    }

    private static void registerGeoItem(net.minecraft.world.item.Item item, EquipmentSlot slot) {
        if (item instanceof GeoItem geoItem) {
            // Renderer is set in the item's initializeClient via IClientItemExtensions.getCustomRenderer()
        }
    }
}
