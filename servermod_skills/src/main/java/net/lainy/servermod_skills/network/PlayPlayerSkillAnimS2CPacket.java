package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.client.ClientPacketHandlers;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Broadcasts exact hit-synchronized SAO character animation timing and Slash Trail metadata
 * (windup, hitCount, hitInterval, smooth recovery tail, trail color, and blade length) to clients.
 */
public class PlayPlayerSkillAnimS2CPacket {
    private static final int[] EMPTY_TICKS = new int[0];

    private final int playerEntityId;
    private final String animationId;
    private final int windupTicks;
    private final int hitCount;
    private final int hitIntervalTicks;
    private final int recoveryTicks;
    private final boolean dualWielding;
    private final int trailColorHex;
    private final int secondaryColorHex;
    private final float bladeLength;
    private final int[] hitTicks;

    public PlayPlayerSkillAnimS2CPacket(
            int playerEntityId,
            String animationId,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            int trailColorHex,
            float bladeLength
    ) {
        this(playerEntityId, animationId, windupTicks, hitCount, hitIntervalTicks, recoveryTicks,
                dualWielding, trailColorHex, 0xFFFFFF, bladeLength, EMPTY_TICKS);
    }

    public PlayPlayerSkillAnimS2CPacket(
            int playerEntityId,
            String animationId,
            int windupTicks,
            int hitCount,
            int hitIntervalTicks,
            int recoveryTicks,
            boolean dualWielding,
            int trailColorHex,
            int secondaryColorHex,
            float bladeLength,
            int[] hitTicks
    ) {
        this.playerEntityId = playerEntityId;
        this.animationId = animationId;
        this.windupTicks = windupTicks;
        this.hitCount = hitCount;
        this.hitIntervalTicks = hitIntervalTicks;
        this.recoveryTicks = recoveryTicks;
        this.dualWielding = dualWielding;
        this.trailColorHex = trailColorHex;
        this.secondaryColorHex = secondaryColorHex;
        this.bladeLength = bladeLength;
        this.hitTicks = hitTicks != null ? hitTicks : EMPTY_TICKS;
    }

    public PlayPlayerSkillAnimS2CPacket(FriendlyByteBuf buf) {
        this.playerEntityId = buf.readInt();
        this.animationId = buf.readUtf(64);
        this.windupTicks = buf.readInt();
        this.hitCount = buf.readInt();
        this.hitIntervalTicks = buf.readInt();
        this.recoveryTicks = buf.readInt();
        this.dualWielding = buf.readBoolean();
        this.trailColorHex = buf.readInt();
        this.secondaryColorHex = buf.readInt();
        this.bladeLength = buf.readFloat();
        int len = Math.max(0, Math.min(64, buf.readVarInt()));
        this.hitTicks = new int[len];
        for (int i = 0; i < len; i++) {
            this.hitTicks[i] = buf.readVarInt();
        }
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(playerEntityId);
        buf.writeUtf(animationId, 64);
        buf.writeInt(windupTicks);
        buf.writeInt(hitCount);
        buf.writeInt(hitIntervalTicks);
        buf.writeInt(recoveryTicks);
        buf.writeBoolean(dualWielding);
        buf.writeInt(trailColorHex);
        buf.writeInt(secondaryColorHex);
        buf.writeFloat(bladeLength);
        buf.writeVarInt(hitTicks.length);
        for (int t : hitTicks) {
            buf.writeVarInt(t);
        }
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                ClientPacketHandlers.handlePlaySkillAnim(
                        playerEntityId,
                        animationId,
                        windupTicks,
                        hitCount,
                        hitIntervalTicks,
                        recoveryTicks,
                        dualWielding,
                        trailColorHex,
                        secondaryColorHex,
                        bladeLength,
                        hitTicks
                )
        ));
        ctx.setPacketHandled(true);
        return true;
    }
}
