package net.lainy.servermod_skills.capability;

import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.network.SyncPlayerSkillsS2CPacket;
import net.lainy.servermod_skills.rpg.PassiveAttributeHandler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class PlayerSkillsCapability {
    public static final Capability<PlayerSkillsData> PLAYER_SKILLS =
            CapabilityManager.get(new CapabilityToken<>() {});

    public static final ResourceLocation CAPABILITY_ID =
            new ResourceLocation(ServerModSkills.MOD_ID, "player_skills");

    private PlayerSkillsCapability() {
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(PlayerSkillsData.class);
    }

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player player) {
            if (!player.getCapability(PLAYER_SKILLS).isPresent()) {
                event.addCapability(CAPABILITY_ID, new PlayerSkillsProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();
        event.getOriginal().getCapability(PLAYER_SKILLS).ifPresent(oldData ->
                event.getEntity().getCapability(PLAYER_SKILLS).ifPresent(newData -> newData.copyFrom(oldData))
        );
        event.getOriginal().invalidateCaps();
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            PassiveAttributeHandler.applyPassiveModifiers(player);
            syncToClient(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            PassiveAttributeHandler.applyPassiveModifiers(player);
            syncToClient(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerChangeDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            syncToClient(player);
        }
    }

    public static void syncToClient(ServerPlayer player) {
        player.getCapability(PLAYER_SKILLS).ifPresent(data ->
                ModNetwork.sendToPlayer(new SyncPlayerSkillsS2CPacket(data.saveNBT()), player)
        );
    }
}
