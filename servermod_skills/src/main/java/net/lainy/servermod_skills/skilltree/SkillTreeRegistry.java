package net.lainy.servermod_skills.skilltree;

import java.util.*;

public final class SkillTreeRegistry {
    private static final Map<String, SkillTreeNode> NODES = new LinkedHashMap<>();

    private SkillTreeRegistry() {
    }

    public static void init() {
        if (!NODES.isEmpty()) {
            return;
        }
        // Branch 1: Offense (Натиск)
        register(new SkillTreeNode("keen_edge", "offense", 5, 1, null, 0, 0));
        register(new SkillTreeNode("executioner_strike", "offense", 4, 1, "keen_edge", 0, 1));
        register(new SkillTreeNode("astral_surge", "offense", 3, 2, "executioner_strike", 0, 2));

        // Branch 2: Tempo & Combo (Темп и комбо)
        register(new SkillTreeNode("swift_blade", "tempo", 5, 1, null, 1, 0));
        register(new SkillTreeNode("system_overclock", "tempo", 5, 1, "swift_blade", 1, 1));
        register(new SkillTreeNode("chain_resonance", "tempo", 5, 1, "system_overclock", 1, 2));

        // Branch 3: Sustain & Defense (Стойкость)
        register(new SkillTreeNode("crimson_siphon", "defense", 5, 1, null, 2, 0));
        register(new SkillTreeNode("iron_parry", "defense", 4, 1, "crimson_siphon", 2, 1));
        register(new SkillTreeNode("phantom_step", "defense", 3, 1, "iron_parry", 2, 2));

        // Branch 4: Blade Mastery & Dual Wield (Мастерство клинка)
        register(new SkillTreeNode("blade_focus", "mastery", 3, 1, null, 3, 0));
        register(new SkillTreeNode("dual_synchronization", "mastery", 5, 1, "blade_focus", 3, 1));
        register(new SkillTreeNode("aincrad_mastery", "mastery", 1, 3, "dual_synchronization", 3, 2));
    }

    private static void register(SkillTreeNode node) {
        NODES.put(node.id(), node);
    }

    public static Optional<SkillTreeNode> byId(String id) {
        return Optional.ofNullable(NODES.get(id));
    }

    public static Collection<SkillTreeNode> getAllNodes() {
        return Collections.unmodifiableCollection(NODES.values());
    }
}
