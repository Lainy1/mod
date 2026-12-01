package net.lainy.servermod_skills.client;

import net.lainy.servermod_skills.capability.PlayerSkillsData;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ClientSkillsCache {
    private static final PlayerSkillsData CLIENT_DATA = new PlayerSkillsData();

    private ClientSkillsCache() {
    }

    public static void updateFromNbt(CompoundTag tag) {
        CLIENT_DATA.loadNBT(tag);
    }

    public static PlayerSkillsData get() {
        return CLIENT_DATA;
    }
}
