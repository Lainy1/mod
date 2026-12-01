package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.client.ClientPacketHandlers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncPlayerSkillsS2CPacket {
    private final CompoundTag data;

    public SyncPlayerSkillsS2CPacket(CompoundTag data) {
        this.data = data;
    }

    public SyncPlayerSkillsS2CPacket(FriendlyByteBuf buf) {
        this.data = buf.readNbt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeNbt(data);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                ClientPacketHandlers.handleSyncPlayerSkills(data)
        ));
        ctx.setPacketHandled(true);
        return true;
    }
}
