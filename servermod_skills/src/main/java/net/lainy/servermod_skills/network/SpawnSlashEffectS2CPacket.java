package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.client.ClientPacketHandlers;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Spawns crisp SAO impact spark bursts on struck targets and glowing barrier rings
 * for defensive skills (while the continuous sword arc itself is rendered via 3D Slash Trails).
 */
public class SpawnSlashEffectS2CPacket {
    public static final int TYPE_DEFAULT = 0;
    public static final int TYPE_SHOCKWAVE = 1;
    public static final int TYPE_HEX_BARRIER = 2;
    public static final int TYPE_ECLIPSE_SPHERE = 3;

    private final double x;
    private final double y;
    private final double z;
    private final float yaw;
    private final float roll;
    private final int colorHex;
    private final float radius;
    private final boolean defensiveRing;
    private final int hitNumber;
    private final int effectType;

    public SpawnSlashEffectS2CPacket(double x, double y, double z, float yaw, float roll,
                                     int colorHex, float radius, boolean defensiveRing, int hitNumber) {
        this(x, y, z, yaw, roll, colorHex, radius, defensiveRing, hitNumber, TYPE_DEFAULT);
    }

    public SpawnSlashEffectS2CPacket(double x, double y, double z, float yaw, float roll,
                                     int colorHex, float radius, boolean defensiveRing, int hitNumber, int effectType) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.roll = roll;
        this.colorHex = colorHex;
        this.radius = radius;
        this.defensiveRing = defensiveRing;
        this.hitNumber = hitNumber;
        this.effectType = effectType;
    }

    public SpawnSlashEffectS2CPacket(FriendlyByteBuf buf) {
        this.x = buf.readDouble();
        this.y = buf.readDouble();
        this.z = buf.readDouble();
        this.yaw = buf.readFloat();
        this.roll = buf.readFloat();
        this.colorHex = buf.readInt();
        this.radius = buf.readFloat();
        this.defensiveRing = buf.readBoolean();
        this.hitNumber = buf.readInt();
        this.effectType = buf.readVarInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeDouble(x);
        buf.writeDouble(y);
        buf.writeDouble(z);
        buf.writeFloat(yaw);
        buf.writeFloat(roll);
        buf.writeInt(colorHex);
        buf.writeFloat(radius);
        buf.writeBoolean(defensiveRing);
        buf.writeInt(hitNumber);
        buf.writeVarInt(effectType);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                ClientPacketHandlers.handleSpawnSlashEffect(
                        x, y, z, yaw, colorHex, radius, defensiveRing, hitNumber, effectType
                )
        ));
        ctx.setPacketHandled(true);
        return true;
    }
}
