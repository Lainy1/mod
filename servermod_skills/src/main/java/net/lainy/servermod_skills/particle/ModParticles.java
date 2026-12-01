package net.lainy.servermod_skills.particle;

import com.mojang.serialization.Codec;
import net.lainy.servermod_skills.ServerModSkills;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, ServerModSkills.MOD_ID);

    public static final RegistryObject<ParticleType<SlashParticleOptions>> SAO_SLASH_TRAIL =
            PARTICLE_TYPES.register("sao_slash_trail", () -> new ParticleType<>(false, SlashParticleOptions.DESERIALIZER) {
                @Override
                public Codec<SlashParticleOptions> codec() {
                    return SlashParticleOptions.CODEC;
                }
            });

    private ModParticles() {
    }

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}
