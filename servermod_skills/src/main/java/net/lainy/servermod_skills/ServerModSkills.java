package net.lainy.servermod_skills;

import com.mojang.logging.LogUtils;
import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.command.ModCommands;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.particle.ModParticles;
import net.lainy.servermod_skills.rpg.PassiveAttributeHandler;
import net.lainy.servermod_skills.skill.SkillExecutionManager;
import net.lainy.servermod_skills.skill.SwordSkillRegistry;
import net.lainy.servermod_skills.skilltree.SkillTreeRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

@Mod(ServerModSkills.MOD_ID)
public class ServerModSkills {
    public static final String MOD_ID = "servermod_skills";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ServerModSkills() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        GeckoLib.initialize();

        ModParticles.register(modEventBus);

        SwordSkillRegistry.init();
        SkillTreeRegistry.init();

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(PlayerSkillsCapability.class);
        MinecraftForge.EVENT_BUS.register(PassiveAttributeHandler.class);
        MinecraftForge.EVENT_BUS.register(SkillExecutionManager.class);
        MinecraftForge.EVENT_BUS.register(ModCommands.class);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModNetwork.register();
            LOGGER.info("ServerMod Skills (by Lainy) initialized: {} sword skills across 9 weapon classes.",
                    SwordSkillRegistry.getAllSkills().size());
        });
    }
}
