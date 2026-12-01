package net.lainy.servermod_skills.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SaoSlashParticle extends TextureSheetParticle {
    private final SpriteSet sprites;

    protected SaoSlashParticle(ClientLevel level, double x, double y, double z,
                               double vx, double vy, double vz,
                               SlashParticleOptions options, SpriteSet sprites) {
        super(level, x, y, z, vx, vy, vz);
        this.sprites = sprites;
        this.lifetime = 10 + level.random.nextInt(6);
        this.quadSize = 0.22f * options.scale();
        this.rCol = options.r();
        this.gCol = options.g();
        this.bCol = options.b();
        this.alpha = 0.95f;
        this.friction = 0.88f;
        this.gravity = 0.0f;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public void tick() {
        super.tick();
        this.alpha = Math.max(0.0f, 1.0f - ((float) this.age / (float) this.lifetime));
        this.quadSize *= 0.94f;
        this.setSpriteFromAge(this.sprites);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public int getLightColor(float partialTick) {
        return 0xF000F0; // Fullbright SAO light ribbon glow
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SlashParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SlashParticleOptions options, ClientLevel level,
                                       double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new SaoSlashParticle(level, x, y, z, vx, vy, vz, options, sprites);
        }
    }
}
