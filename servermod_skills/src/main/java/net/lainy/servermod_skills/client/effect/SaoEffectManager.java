package net.lainy.servermod_skills.client.effect;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Client-side 3D SAO effect manager storing:
 *  - SAOHitSparks: flat luminous Aincrad geometric shards (triangles & rhombi/diamonds)
 *    bursting outward from struck targets with crisp spin and fade.
 *  - SAOPreMotionSparks: heavy luminous charge embers converging onto the blade during PRE_MOTION
 *    (e.g., Amber-Gold 0xF59E0B & Deep Crimson 0xDC2626 sparks for Two-Handed Sword skills).
 */
@OnlyIn(Dist.CLIENT)
public final class SaoEffectManager {
    public static final int SHAPE_TRIANGLE = 0;
    public static final int SHAPE_DIAMOND = 1;

    private static final int MAX_HIT_SHARDS = 240;
    private static final int MAX_CHARGE_SPARKS = 140;

    public static final class HitShard {
        public final double originX, originY, originZ;
        public final double vx, vy, vz;
        public final float size;
        public final float r, g, b;
        public final int shape;
        public final float initYaw, initPitch, spinSpeed;
        public final long createdNanos;
        public final long lifetimeNanos;

        public HitShard(
                double originX, double originY, double originZ,
                double vx, double vy, double vz,
                float size, float r, float g, float b,
                int shape, float initYaw, float initPitch, float spinSpeed,
                long createdNanos, long lifetimeNanos
        ) {
            this.originX = originX;
            this.originY = originY;
            this.originZ = originZ;
            this.vx = vx;
            this.vy = vy;
            this.vz = vz;
            this.size = size;
            this.r = r;
            this.g = g;
            this.b = b;
            this.shape = shape;
            this.initYaw = initYaw;
            this.initPitch = initPitch;
            this.spinSpeed = spinSpeed;
            this.createdNanos = createdNanos;
            this.lifetimeNanos = lifetimeNanos;
        }
    }

    public static final class ChargeSpark {
        public final double startX, startY, startZ;
        public final double targetX, targetY, targetZ;
        public final float size;
        public final float r, g, b;
        public final long createdNanos;
        public final long lifetimeNanos;

        public ChargeSpark(
                double startX, double startY, double startZ,
                double targetX, double targetY, double targetZ,
                float size, float r, float g, float b,
                long createdNanos, long lifetimeNanos
        ) {
            this.startX = startX;
            this.startY = startY;
            this.startZ = startZ;
            this.targetX = targetX;
            this.targetY = targetY;
            this.targetZ = targetZ;
            this.size = size;
            this.r = r;
            this.g = g;
            this.b = b;
            this.createdNanos = createdNanos;
            this.lifetimeNanos = lifetimeNanos;
        }
    }

    public record ShockwaveRing(
            double x, double y, double z,
            float maxRadius,
            int primaryHex, int rimHex,
            long createdNanos, long lifetimeNanos
    ) {}

    public record HexBarrier(
            double x, double y, double z,
            float yawDeg, float radius,
            int colorHex,
            long createdNanos, long lifetimeNanos
    ) {}

    public record EclipseSphere(
            double x, double y, double z,
            float maxRadius,
            long createdNanos, long lifetimeNanos
    ) {}

    private static final List<HitShard> HIT_SHARDS = new ArrayList<>();
    private static final List<ChargeSpark> CHARGE_SPARKS = new ArrayList<>();
    private static final List<ShockwaveRing> SHOCKWAVES = new ArrayList<>();
    private static final List<HexBarrier> HEX_BARRIERS = new ArrayList<>();
    private static final List<EclipseSphere> ECLIPSE_SPHERES = new ArrayList<>();
    private static final Random RNG = new Random();

    private SaoEffectManager() {
    }

    /**
     * Spawns Aincrad-style 3D flat luminous triangles & diamonds exploding from a strike impact point.
     */
    public static void spawnHitShards(double x, double y, double z, int colorHex, int count, boolean heavy) {
        float r = ((colorHex >> 16) & 0xFF) / 255.0f;
        float g = ((colorHex >> 8) & 0xFF) / 255.0f;
        float b = (colorHex & 0xFF) / 255.0f;
        long now = System.nanoTime();

        int spawnCount = Mth.clamp(count, 6, 26);
        for (int i = 0; i < spawnCount; i++) {
            double theta = RNG.nextDouble() * Math.PI * 2.0;
            double phi = (RNG.nextDouble() - 0.35) * Math.PI * 0.85;
            double speed = (heavy ? 3.2 : 2.3) + RNG.nextDouble() * (heavy ? 3.4 : 2.4);
            double vx = Math.cos(theta) * Math.cos(phi) * speed;
            double vy = Math.sin(phi) * speed + 0.45;
            double vz = Math.sin(theta) * Math.cos(phi) * speed;

            float size = (heavy ? 0.14f : 0.10f) + RNG.nextFloat() * (heavy ? 0.13f : 0.09f);
            int shape = (i % 2 == 0) ? SHAPE_DIAMOND : SHAPE_TRIANGLE;
            float initYaw = RNG.nextFloat() * Mth.TWO_PI;
            float initPitch = RNG.nextFloat() * Mth.TWO_PI;
            float spinSpeed = (RNG.nextBoolean() ? 1f : -1f) * (5.0f + RNG.nextFloat() * 7.5f);
            long lifeNanos = (long) ((0.30 + RNG.nextDouble() * 0.24) * 1_000_000_000.0);

            if (HIT_SHARDS.size() >= MAX_HIT_SHARDS) {
                HIT_SHARDS.remove(0);
            }
            HIT_SHARDS.add(new HitShard(
                    x, y, z, vx, vy, vz, size, r, g, b, shape,
                    initYaw, initPitch, spinSpeed, now, lifeNanos
            ));
        }
    }

    /**
     * Emits luminous gathering sparks converging onto the weapon blade during PRE_MOTION.
     */
    public static void emitPreMotionSparks(
            Vec3 hilt,
            Vec3 tip,
            float waveProgress,
            int primaryHex,
            int secondaryHex,
            boolean heavy
    ) {
        long now = System.nanoTime();
        int count = heavy ? 3 : 2;
        for (int i = 0; i < count; i++) {
            float along = Mth.clamp(waveProgress + (RNG.nextFloat() - 0.5f) * 0.35f, 0.05f, 0.98f);
            Vec3 target = hilt.lerp(tip, along);
            double radius = (heavy ? 0.55 : 0.38) + RNG.nextDouble() * (heavy ? 0.45 : 0.25);
            double a = RNG.nextDouble() * Math.PI * 2.0;
            double b = (RNG.nextDouble() - 0.5) * Math.PI;
            double sx = target.x + Math.cos(a) * Math.cos(b) * radius;
            double sy = target.y + Math.sin(b) * radius;
            double sz = target.z + Math.sin(a) * Math.cos(b) * radius;

            int hex = (i % 2 == 0) ? primaryHex : secondaryHex;
            float r = ((hex >> 16) & 0xFF) / 255.0f;
            float g = ((hex >> 8) & 0xFF) / 255.0f;
            float bl = (hex & 0xFF) / 255.0f;

            float size = heavy ? (0.075f + RNG.nextFloat() * 0.055f) : (0.045f + RNG.nextFloat() * 0.035f);
            long lifeNanos = (long) ((0.16 + RNG.nextDouble() * 0.12) * 1_000_000_000.0);

            if (CHARGE_SPARKS.size() >= MAX_CHARGE_SPARKS) {
                CHARGE_SPARKS.remove(0);
            }
            CHARGE_SPARKS.add(new ChargeSpark(
                    sx, sy, sz, target.x, target.y, target.z,
                    size, r, g, bl, now, lifeNanos
            ));
        }
    }

    public static List<HitShard> getAndPruneHitShards(long nowNanos) {
        Iterator<HitShard> it = HIT_SHARDS.iterator();
        while (it.hasNext()) {
            HitShard shard = it.next();
            if (nowNanos - shard.createdNanos >= shard.lifetimeNanos) {
                it.remove();
            }
        }
        return HIT_SHARDS;
    }

    public static List<ChargeSpark> getAndPruneChargeSparks(long nowNanos) {
        Iterator<ChargeSpark> it = CHARGE_SPARKS.iterator();
        while (it.hasNext()) {
            ChargeSpark spark = it.next();
            if (nowNanos - spark.createdNanos >= spark.lifetimeNanos) {
                it.remove();
            }
        }
        return CHARGE_SPARKS;
    }

    public static void spawnShockwave(double x, double y, double z, int primaryHex, float maxRadius, int rimHex) {
        if (SHOCKWAVES.size() >= 24) {
            SHOCKWAVES.remove(0);
        }
        SHOCKWAVES.add(new ShockwaveRing(x, y, z, Math.max(0.8f, maxRadius), primaryHex, rimHex,
                System.nanoTime(), 320_000_000L));
    }

    public static void spawnHexBarrier(double x, double y, double z, float yawDeg, int colorHex, float radius) {
        if (HEX_BARRIERS.size() >= 16) {
            HEX_BARRIERS.remove(0);
        }
        HEX_BARRIERS.add(new HexBarrier(x, y, z, yawDeg, Math.max(0.75f, radius), colorHex,
                System.nanoTime(), 280_000_000L));
    }

    public static void spawnEclipseSphere(double x, double y, double z, float maxRadius) {
        if (ECLIPSE_SPHERES.size() >= 8) {
            ECLIPSE_SPHERES.remove(0);
        }
        ECLIPSE_SPHERES.add(new EclipseSphere(x, y, z, Math.max(1.8f, maxRadius),
                System.nanoTime(), 400_000_000L));
    }

    public static List<ShockwaveRing> getAndPruneShockwaves(long nowNanos) {
        SHOCKWAVES.removeIf(s -> nowNanos - s.createdNanos() >= s.lifetimeNanos());
        return SHOCKWAVES;
    }

    public static List<HexBarrier> getAndPruneHexBarriers(long nowNanos) {
        HEX_BARRIERS.removeIf(b -> nowNanos - b.createdNanos() >= b.lifetimeNanos());
        return HEX_BARRIERS;
    }

    public static List<EclipseSphere> getAndPruneEclipseSpheres(long nowNanos) {
        ECLIPSE_SPHERES.removeIf(e -> nowNanos - e.createdNanos() >= e.lifetimeNanos());
        return ECLIPSE_SPHERES;
    }

    public static void clearAll() {
        HIT_SHARDS.clear();
        CHARGE_SPARKS.clear();
        SHOCKWAVES.clear();
        HEX_BARRIERS.clear();
        ECLIPSE_SPHERES.clear();
    }
}
