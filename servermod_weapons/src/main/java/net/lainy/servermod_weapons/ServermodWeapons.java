package net.lainy.servermod_weapons;

import net.lainy.servermod_weapons.client.ModClientEvents;
import net.lainy.servermod_weapons.init.ModCreativeTabs;
import net.lainy.servermod_weapons.init.ModItems;
import net.lainy.servermod_weapons.entity.ModEntityTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import software.bernie.geckolib.GeckoLib;

@SuppressWarnings({"null", "all"})
@net.minecraftforge.fml.common.Mod(ServermodWeapons.MOD_ID)
public class ServermodWeapons {
    public static final String MOD_ID = "servermod_weapons";

    public ServermodWeapons() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        GeckoLib.initialize();

        ModCreativeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModEntityTypes.register(modEventBus);

        // Register client-side event handlers
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            modEventBus.addListener(ModClientEvents::onRegisterEntityRenderers);
            modEventBus.addListener(ModClientEvents::onClientSetup);
        });
    }
}
