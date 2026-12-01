package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.ServerModSkills;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL_VERSION = "1";
    private static SimpleChannel channel;
    private static int packetId = 0;

    private ModNetwork() {
    }

    private static int nextId() {
        return packetId++;
    }

    public static void register() {
        channel = NetworkRegistry.ChannelBuilder
                .named(new ResourceLocation(ServerModSkills.MOD_ID, "main"))
                .networkProtocolVersion(() -> PROTOCOL_VERSION)
                .clientAcceptedVersions(PROTOCOL_VERSION::equals)
                .serverAcceptedVersions(PROTOCOL_VERSION::equals)
                .simpleChannel();

        channel.messageBuilder(SyncPlayerSkillsS2CPacket.class, nextId(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(SyncPlayerSkillsS2CPacket::new)
                .encoder(SyncPlayerSkillsS2CPacket::toBytes)
                .consumerMainThread(SyncPlayerSkillsS2CPacket::handle)
                .add();

        channel.messageBuilder(UseSwordSkillC2SPacket.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(UseSwordSkillC2SPacket::new)
                .encoder(UseSwordSkillC2SPacket::toBytes)
                .consumerMainThread(UseSwordSkillC2SPacket::handle)
                .add();

        channel.messageBuilder(CycleSwordSkillC2SPacket.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(CycleSwordSkillC2SPacket::new)
                .encoder(CycleSwordSkillC2SPacket::toBytes)
                .consumerMainThread(CycleSwordSkillC2SPacket::handle)
                .add();

        channel.messageBuilder(UnlockSkillNodeC2SPacket.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(UnlockSkillNodeC2SPacket::new)
                .encoder(UnlockSkillNodeC2SPacket::toBytes)
                .consumerMainThread(UnlockSkillNodeC2SPacket::handle)
                .add();

        channel.messageBuilder(SpawnSlashEffectS2CPacket.class, nextId(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(SpawnSlashEffectS2CPacket::new)
                .encoder(SpawnSlashEffectS2CPacket::toBytes)
                .consumerMainThread(SpawnSlashEffectS2CPacket::handle)
                .add();

        channel.messageBuilder(PlayPlayerSkillAnimS2CPacket.class, nextId(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(PlayPlayerSkillAnimS2CPacket::new)
                .encoder(PlayPlayerSkillAnimS2CPacket::toBytes)
                .consumerMainThread(PlayPlayerSkillAnimS2CPacket::handle)
                .add();

        channel.messageBuilder(ToggleCombatStanceC2SPacket.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ToggleCombatStanceC2SPacket::new)
                .encoder(ToggleCombatStanceC2SPacket::toBytes)
                .consumerMainThread(ToggleCombatStanceC2SPacket::handle)
                .add();

        channel.messageBuilder(SyncCombatStanceS2CPacket.class, nextId(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(SyncCombatStanceS2CPacket::new)
                .encoder(SyncCombatStanceS2CPacket::toBytes)
                .consumerMainThread(SyncCombatStanceS2CPacket::handle)
                .add();
    }

    public static <MSG> void sendToServer(MSG message) {
        if (channel != null) {
            channel.sendToServer(message);
        }
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        if (channel != null) {
            channel.send(PacketDistributor.PLAYER.with(() -> player), message);
        }
    }

    public static <MSG> void sendToTrackingAndSelf(Entity entity, MSG message) {
        if (channel != null) {
            channel.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> entity), message);
        }
    }
}
