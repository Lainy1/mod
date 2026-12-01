package net.lainy.servermod_skills.particle;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;

import java.util.Locale;

public record SlashParticleOptions(float r, float g, float b, float scale) implements ParticleOptions {
    public static final Codec<SlashParticleOptions> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("r").forGetter(SlashParticleOptions::r),
                    Codec.FLOAT.fieldOf("g").forGetter(SlashParticleOptions::g),
                    Codec.FLOAT.fieldOf("b").forGetter(SlashParticleOptions::b),
                    Codec.FLOAT.fieldOf("scale").forGetter(SlashParticleOptions::scale)
            ).apply(instance, SlashParticleOptions::new)
    );

    public static final Deserializer<SlashParticleOptions> DESERIALIZER = new Deserializer<>() {
        @Override
        public SlashParticleOptions fromCommand(ParticleType<SlashParticleOptions> type, StringReader reader)
                throws CommandSyntaxException {
            reader.expect(' ');
            float r = reader.readFloat();
            reader.expect(' ');
            float g = reader.readFloat();
            reader.expect(' ');
            float b = reader.readFloat();
            reader.expect(' ');
            float scale = reader.readFloat();
            return new SlashParticleOptions(r, g, b, scale);
        }

        @Override
        public SlashParticleOptions fromNetwork(ParticleType<SlashParticleOptions> type, FriendlyByteBuf buf) {
            return new SlashParticleOptions(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
        }
    };

    @Override
    public ParticleType<?> getType() {
        return ModParticles.SAO_SLASH_TRAIL.get();
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf buf) {
        buf.writeFloat(r);
        buf.writeFloat(g);
        buf.writeFloat(b);
        buf.writeFloat(scale);
    }

    @Override
    public String writeToString() {
        return String.format(Locale.ROOT, "servermod_skills:sao_slash_trail %.2f %.2f %.2f %.2f", r, g, b, scale);
    }
}
