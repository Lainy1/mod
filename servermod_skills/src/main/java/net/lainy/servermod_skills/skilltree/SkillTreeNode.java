package net.lainy.servermod_skills.skilltree;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public record SkillTreeNode(
        String id,
        String branch,
        int maxRank,
        int pointCost,
        @Nullable String prerequisiteId,
        int gridX,
        int gridY
) {
    public Component getDisplayName() {
        return Component.translatable("skilltree.servermod_skills." + id + ".name");
    }

    public Component getDescription() {
        return Component.translatable("skilltree.servermod_skills." + id + ".desc");
    }
}
