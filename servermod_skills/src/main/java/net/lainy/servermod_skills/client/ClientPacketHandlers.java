package net.lainy.servermod_skills.client;

import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.client.effect.SaoEffectManager;
import net.lainy.servermod_skills.network.SpawnSlashEffectS2CPacket;
import net.lainy.servermod_skills.particle.SlashParticleOptions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/**
 * Клиентский обработчик всех S2C-пакетов. Изолирован под @OnlyIn(Dist.CLIENT),
 * чтобы на выделенном сервере (Dedicated Server) не загружались клиентские классы.
 */
@OnlyIn(Dist.CLIENT)
public final class ClientPacketHandlers {
    private ClientPacketHandlers() {
    }

    public static void handlePlaySkillAnim(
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
        PlayerAnimationManager.startAnimation(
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
        );
    }

    public static void handleSyncCombatStance(int entityId, boolean enabled) {
        WeaponStanceManager.setBareHandStanceEnabled(entityId, enabled);
    }

    public static void handleSyncPlayerSkills(CompoundTag data) {
        if (data != null) {
            ClientSkillsCache.updateFromNbt(data);
        }
    }

    public static void handleSpawnSlashEffect(
            double x, double y, double z,
            float yaw, int colorHex, float radius,
            boolean defensiveRing, int hitNumber, int effectType
    ) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }

        if (effectType == SpawnSlashEffectS2CPacket.TYPE_SHOCKWAVE) {
            SaoEffectManager.spawnShockwave(x, y, z, colorHex, radius, hitNumber > 0 ? hitNumber : 0xFFFFFF);
            return;
        }
        if (effectType == SpawnSlashEffectS2CPacket.TYPE_HEX_BARRIER) {
            SaoEffectManager.spawnHexBarrier(x, y, z, yaw, colorHex, radius);
            SaoEffectManager.spawnHitShards(x, y, z, colorHex, 14, true);
            return;
        }
        if (effectType == SpawnSlashEffectS2CPacket.TYPE_ECLIPSE_SPHERE) {
            SaoEffectManager.spawnEclipseSphere(x, y, z, radius);
            SaoEffectManager.spawnHitShards(x, y, z, 0x40FFF2, 26, true);
            SaoEffectManager.spawnHitShards(x, y, z, 0x00A2FF, 22, true);
            return;
        }

        float r = ((colorHex >> 16) & 0xFF) / 255.0f;
        float g = ((colorHex >> 8) & 0xFF) / 255.0f;
        float b = (colorHex & 0xFF) / 255.0f;

        if (defensiveRing) {
            SlashParticleOptions ringOpts = new SlashParticleOptions(r, g, b, 1.25f);
            int segments = 32;
            for (int i = 0; i < segments; i++) {
                double angle = ((double) i / segments) * Math.PI * 2.0;
                double wx = x + Math.cos(angle) * radius;
                double wz = z + Math.sin(angle) * radius;
                double wy = y + Math.sin(angle * 2.0) * 0.18;
                level.addParticle(ringOpts, wx, wy, wz, 0.0, 0.02, 0.0);
            }
            return;
        }

        SaoEffectManager.spawnHitShards(x, y, z, colorHex, Math.min(22, 10 + hitNumber * 2), radius >= 1.35f);

        SlashParticleOptions sparkOpts = new SlashParticleOptions(r, g, b, Math.min(1.6f, 0.75f + radius * 0.2f));
        int count = Math.min(20, 8 + hitNumber);
        for (int i = 0; i < count; i++) {
            double vx = (level.random.nextDouble() - 0.5) * 0.42;
            double vy = (level.random.nextDouble() - 0.25) * 0.36;
            double vz = (level.random.nextDouble() - 0.5) * 0.42;
            level.addParticle(sparkOpts, x, y, z, vx, vy, vz);
            if (i % 2 == 0) {
                level.addParticle(ParticleTypes.CRIT, x, y, z, vx * 1.35, vy * 1.35, vz * 1.35);
            }
            if (i % 4 == 0) {
                level.addParticle(ParticleTypes.END_ROD, x, y, z, vx * 0.8, vy * 0.8 + 0.04, vz * 0.8);
            }
        }
    }
}
