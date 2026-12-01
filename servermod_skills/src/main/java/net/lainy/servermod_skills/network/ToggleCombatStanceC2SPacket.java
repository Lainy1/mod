package net.lainy.servermod_skills.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Sent from client when toggling bare-handed Martial Arts combat stance [V] so nearby players see the stance.
 */
public class ToggleCombatStanceC2SPacket {
    private final boolean enabled;

    public ToggleCombatStanceC2SPacket(boolean enabled) {
        this.enabled = enabled;
    }

    public ToggleCombatStanceC2SPacket(FriendlyByteBuf buf) {
        this.enabled = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(this.enabled);
    }

    public void handle(Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer sender = ctx.getSender();
            if (sender != null) {
                ModNetwork.sendToTrackingAndSelf(sender, new SyncCombatStanceS2CPacket(sender.getId(), this.enabled));
            }
        });
        ctx.setPacketHandled(true);
    }
}
