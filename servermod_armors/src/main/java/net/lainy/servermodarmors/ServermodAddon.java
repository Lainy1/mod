package net.lainy.servermodarmors;

import net.lainy.servermodarmors.client.renderer.CustomCuriosArmorRenderer;
import net.lainy.servermodarmors.compat.WildfireGenderCompat;
import net.lainy.servermodarmors.init.ModCreativeTabs;
import net.lainy.servermodarmors.init.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import top.theillusivec4.curios.api.SlotTypeMessage;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@Mod(ServermodAddon.MOD_ID)
public class ServermodAddon {
    public static final String MOD_ID = "servermod_armors";

    public ServermodAddon() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModCreativeTabs.register(modEventBus);
        ModItems.register(modEventBus);

        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::setupClient); // <-- Подключаем клиентскую настройку

        MinecraftForge.EVENT_BUS.register(this);
        WildfireGenderCompat.register();
        
        // Убираем старый CuriosArmorRenderer, так как теперь используем официальный реестр Curios!
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            InterModComms.sendTo("curios", SlotTypeMessage.REGISTER_TYPE, () ->
                new SlotTypeMessage.Builder("head")
                    .size(1)
                    .icon(new ResourceLocation("minecraft:item/empty_armor_slot_helmet"))
                    .build()
            );
            InterModComms.sendTo("curios", SlotTypeMessage.REGISTER_TYPE, () ->
                new SlotTypeMessage.Builder("chest")
                    .size(1)
                    .icon(new ResourceLocation("minecraft:item/empty_armor_slot_chestplate"))
                    .build()
            );
            InterModComms.sendTo("curios", SlotTypeMessage.REGISTER_TYPE, () ->
                new SlotTypeMessage.Builder("feet")
                    .size(1)
                    .icon(new ResourceLocation("minecraft:item/empty_armor_slot_boots"))
                    .build()
            );
        });
    }

    // Метод регистрации 3D-рендереров для слотов Curios
    private void setupClient(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Шлем (противогаз) в слот head
            CuriosRendererRegistry.register(
                ModItems.epsilon_gasmask.get(), 
                () -> new CustomCuriosArmorRenderer("epsilongasmask")
            );
            
            // Жилет в слот chest
            CuriosRendererRegistry.register(
                ModItems.epsilon_armor.get(), 
                () -> new CustomCuriosArmorRenderer("epsilonarmor")
            );

            // Баллон в слот chest
            CuriosRendererRegistry.register(
                ModItems.epsilon_balloon.get(), 
                () -> new CustomCuriosArmorRenderer("epsilonballoon", 1.2F)
            );

            CuriosRendererRegistry.register(ModItems.cakes_bandolier.get(), () -> new CustomCuriosArmorRenderer("bandolier", "models/armor/bandolier"));
            CuriosRendererRegistry.register(ModItems.cakes_captain_hat.get(), () -> new CustomCuriosArmorRenderer("captain_hat", "models/armor/captain_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_cowboy_hat.get(), () -> new CustomCuriosArmorRenderer("cowboy_hat", "models/armor/cowboy_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_holstered_belt.get(), () -> new CustomCuriosArmorRenderer("holstered_belt", "models/armor/holstered_belt"));
            CuriosRendererRegistry.register(ModItems.cakes_horns.get(), () -> new CustomCuriosArmorRenderer("horns", "models/armor/horns"));
            CuriosRendererRegistry.register(ModItems.cakes_sombrero.get(), () -> new CustomCuriosArmorRenderer("sombrero", "models/armor/sombrero"));
            CuriosRendererRegistry.register(ModItems.cakes_top_hat.get(), () -> new CustomCuriosArmorRenderer("top_hat", "models/armor/top_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_wizards_hat.get(), () -> new CustomCuriosArmorRenderer("wizards_hat", "models/armor/wizards_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_straw_hat.get(), () -> new CustomCuriosArmorRenderer("straw_hat", "models/armor/straw_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_arrow_quiver.get(), () -> new CustomCuriosArmorRenderer("arrow_quiver", "models/armor/arrow_quiver"));
            CuriosRendererRegistry.register(ModItems.cakes_dragon_skull.get(), () -> new CustomCuriosArmorRenderer("dragon_skull", "models/armor/dragon_skull"));
            CuriosRendererRegistry.register(ModItems.cakes_pirate_hat.get(), () -> new CustomCuriosArmorRenderer("pirate_hat", "models/armor/pirate_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_skull.get(), () -> new CustomCuriosArmorRenderer("skull", "models/armor/skull"));
            CuriosRendererRegistry.register(ModItems.cakes_wings.get(), () -> new CustomCuriosArmorRenderer("wings", "models/armor/wings"));
            CuriosRendererRegistry.register(ModItems.cakes_cakeman_plushie.get(), () -> new CustomCuriosArmorRenderer("cakeman_plushie", "models/armor/cakeman_plushie"));
            CuriosRendererRegistry.register(ModItems.cakes_kasa_hat.get(), () -> new CustomCuriosArmorRenderer("kasa_hat", "models/armor/kasa_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_sheathed_katana.get(), () -> new CustomCuriosArmorRenderer("sheathed_katana", "models/armor/sheathed_katana"));
             CuriosRendererRegistry.register(ModItems.cakes_top_hat_hat.get(), () -> new CustomCuriosArmorRenderer("top_hat_hat", "models/armor/top_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_hermes_boots.get(), () -> new CustomCuriosArmorRenderer("hermes_boots", "models/armor/hermes_boots"));
            CuriosRendererRegistry.register(ModItems.cakes_pumpkin_hat.get(), () -> new CustomCuriosArmorRenderer("pumpkin_hat", "models/armor/pumpkin_hat"));
            CuriosRendererRegistry.register(ModItems.cakes_pickelhaube.get(), () -> new CustomCuriosArmorRenderer("pickelhaube", "models/armor/pickelhaube"));
            CuriosRendererRegistry.register(ModItems.cakes_crown.get(), () -> new CustomCuriosArmorRenderer("crown", "models/armor/crown"));
        });
    }
}
