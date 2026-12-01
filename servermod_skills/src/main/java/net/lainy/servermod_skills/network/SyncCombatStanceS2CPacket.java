package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.client.ClientPacketHandlers;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Broadcasts a player's bare-handed Martial Arts combat stance state to tracking clients.
 */
public class SyncCombatStanceS2CPacket {
    private final int entityId;
    private final boolean enabled;

    public SyncCombatStanceS2CPacket(int entityId, boolean enabled) {
        this.entityId = entityId;
        this.enabled = enabled;
    }

    public SyncCombatStanceS2CPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readInt();
        this.enabled = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(this.entityId);
        buf.writeBoolean(this.enabled);
    }

    public void handle(Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                ClientPacketHandlers.handleSyncCombatStance(this.entityId, this.enabled)
        ));
        ctx.setPacketHandled(true);
    }
}
