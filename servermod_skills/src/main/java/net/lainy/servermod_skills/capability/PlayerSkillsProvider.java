package net.lainy.servermod_skills.capability;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlayerSkillsProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    private PlayerSkillsData data;
    private final LazyOptional<PlayerSkillsData> optional = LazyOptional.of(this::getOrCreate);

    private PlayerSkillsData getOrCreate() {
        if (this.data == null) {
            this.data = new PlayerSkillsData();
        }
        return this.data;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == PlayerSkillsCapability.PLAYER_SKILLS) {
            return optional.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        return getOrCreate().saveNBT();
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        getOrCreate().loadNBT(nbt);
    }
}
