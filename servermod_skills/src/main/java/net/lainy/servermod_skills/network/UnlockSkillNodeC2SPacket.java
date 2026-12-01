package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.rpg.PassiveAttributeHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class UnlockSkillNodeC2SPacket {
    private final String nodeId;

    public UnlockSkillNodeC2SPacket(String nodeId) {
        this.nodeId = nodeId;
    }

    public UnlockSkillNodeC2SPacket(FriendlyByteBuf buf) {
        this.nodeId = buf.readUtf(64);
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUtf(nodeId, 64);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null) {
                return;
            }
            player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
                if (data.unlockNode(nodeId)) {
                    PassiveAttributeHandler.applyPassiveModifiers(player);
                    PlayerSkillsCapability.syncToClient(player);
                }
            });
        });
        ctx.setPacketHandled(true);
        return true;
    }
}
