package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.skill.SkillExecutionManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class UseSwordSkillC2SPacket {
    public UseSwordSkillC2SPacket() {
    }

    public UseSwordSkillC2SPacket(FriendlyByteBuf buf) {
    }

    public void toBytes(FriendlyByteBuf buf) {
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player != null) {
                SkillExecutionManager.tryExecuteActiveSkill(player);
            }
        });
        ctx.setPacketHandled(true);
        return true;
    }
}
