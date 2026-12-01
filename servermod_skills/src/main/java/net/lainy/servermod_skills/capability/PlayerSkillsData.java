package net.lainy.servermod_skills.capability;

import net.lainy.servermod_skills.skilltree.SkillTreeNode;
import net.lainy.servermod_skills.skilltree.SkillTreeRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.nbt.CompoundTag;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * Stores per-player Weapon Mastery (independent per weapon class),
 * Skill Points, Passive Skill Tree node ranks, selected active skills, and cooldowns.
 */
public class PlayerSkillsData {
    public static final int MAX_MASTERY_LEVEL = 100;

    private final EnumMap<WeaponCategory, Integer> masteryLevels = new EnumMap<>(WeaponCategory.class);
    private final EnumMap<WeaponCategory, Integer> masteryXp = new EnumMap<>(WeaponCategory.class);
    private final EnumMap<WeaponCategory, Integer> selectedSkillIndex = new EnumMap<>(WeaponCategory.class);
    private final Map<String, Integer> unlockedNodes = new HashMap<>();
    private final Map<String, Long> skillCooldownEndTick = new HashMap<>();

    private int skillPoints = 1;
    private int comboCounter = 0;
    private long lastComboTick = 0L;

    public PlayerSkillsData() {
        for (WeaponCategory category : WeaponCategory.values()) {
            masteryLevels.put(category, 1);
            masteryXp.put(category, 0);
            selectedSkillIndex.put(category, 0);
        }
    }

    public int getMasteryLevel(WeaponCategory category) {
        return masteryLevels.getOrDefault(category, 1);
    }

    public int getMasteryXp(WeaponCategory category) {
        return masteryXp.getOrDefault(category, 0);
    }

    public static int getXpRequiredForNextLevel(int currentLevel) {
        return 100 + (currentLevel - 1) * 45 + (currentLevel * currentLevel * 3);
    }

    /**
     * Adds mastery XP to a specific weapon category.
     * Grants +1 Skill Point on every level-up.
     */
    public boolean addMasteryXp(WeaponCategory category, int amount) {
        if (amount <= 0) {
            return false;
        }
        int level = getMasteryLevel(category);
        if (level >= MAX_MASTERY_LEVEL) {
            return false;
        }
        int xp = getMasteryXp(category) + amount;
        boolean leveledUp = false;
        while (level < MAX_MASTERY_LEVEL && xp >= getXpRequiredForNextLevel(level)) {
            xp -= getXpRequiredForNextLevel(level);
            level++;
            skillPoints++;
            leveledUp = true;
        }
        masteryLevels.put(category, level);
        masteryXp.put(category, xp);
        return leveledUp;
    }

    public int getSkillPoints() {
        return skillPoints;
    }

    public int getNodeRank(String nodeId) {
        return unlockedNodes.getOrDefault(nodeId, 0);
    }

    public Map<String, Integer> getAllNodeRanks() {
        return unlockedNodes;
    }

    public boolean canUnlockNode(String nodeId) {
        SkillTreeNode node = SkillTreeRegistry.byId(nodeId).orElse(null);
        if (node == null || skillPoints < node.pointCost()) {
            return false;
        }
        int currentRank = getNodeRank(nodeId);
        if (currentRank >= node.maxRank()) {
            return false;
        }
        if (node.prerequisiteId() != null && getNodeRank(node.prerequisiteId()) <= 0) {
            return false;
        }
        return true;
    }

    public boolean unlockNode(String nodeId) {
        if (!canUnlockNode(nodeId)) {
            return false;
        }
        SkillTreeNode node = SkillTreeRegistry.byId(nodeId).orElseThrow();
        skillPoints -= node.pointCost();
        unlockedNodes.put(nodeId, getNodeRank(nodeId) + 1);
        return true;
    }

    public int getSelectedSkillIndex(WeaponCategory category) {
        return selectedSkillIndex.getOrDefault(category, 0);
    }

    public void setSelectedSkillIndex(WeaponCategory category, int index) {
        selectedSkillIndex.put(category, Math.max(0, index));
    }

    public boolean isOnCooldown(String skillId, long currentTick) {
        return skillCooldownEndTick.getOrDefault(skillId, 0L) > currentTick;
    }

    public long getRemainingCooldown(String skillId, long currentTick) {
        return Math.max(0L, skillCooldownEndTick.getOrDefault(skillId, 0L) - currentTick);
    }

    public void setCooldown(String skillId, long endTick) {
        skillCooldownEndTick.put(skillId, endTick);
    }

    public void incrementCombo(long gameTime) {
        if (gameTime - lastComboTick > 80L) {
            comboCounter = 1;
        } else {
            comboCounter = Math.min(50, comboCounter + 1);
        }
        lastComboTick = gameTime;
    }

    public int getComboCounter(long gameTime) {
        return (gameTime - lastComboTick > 80L) ? 0 : comboCounter;
    }

    // Derived passive RPG bonuses from Skill Tree
    public double getAttackSpeedBonus() {
        return getNodeRank("swift_blade") * 0.04;
    }

    public float getCritChanceBonus() {
        return getNodeRank("keen_edge") * 0.05f;
    }

    public float getCritDamageBonus() {
        return getNodeRank("executioner_strike") * 0.20f;
    }

    public float getLifestealBonus() {
        return getNodeRank("crimson_siphon") * 0.03f;
    }

    public float getCooldownReductionBonus() {
        return Math.min(0.45f, getNodeRank("system_overclock") * 0.06f);
    }

    public float getComboDamageBonus() {
        return getNodeRank("chain_resonance") * 0.08f;
    }

    public float getMasteryXpMultiplier() {
        return 1.0f + getNodeRank("blade_focus") * 0.15f;
    }

    /** Temporary debug/test helper: grants Lv.100 Mastery for every weapon class and max rank for every passive node. */
    public void maximizeAll() {
        for (WeaponCategory category : WeaponCategory.values()) {
            masteryLevels.put(category, MAX_MASTERY_LEVEL);
            masteryXp.put(category, 0);
        }
        for (SkillTreeNode node : SkillTreeRegistry.getAllNodes()) {
            unlockedNodes.put(node.id(), node.maxRank());
        }
        skillCooldownEndTick.clear();
        skillPoints = 99;
    }

    /** Temporary debug/test helper: resets Mastery and Skill Tree back to fresh Lv.1 state. */
    public void resetAll() {
        for (WeaponCategory category : WeaponCategory.values()) {
            masteryLevels.put(category, 1);
            masteryXp.put(category, 0);
            selectedSkillIndex.put(category, 0);
        }
        unlockedNodes.clear();
        skillCooldownEndTick.clear();
        skillPoints = 1;
        comboCounter = 0;
    }

    public void setMasteryLevel(WeaponCategory category, int level) {
        int clamped = Math.max(1, Math.min(MAX_MASTERY_LEVEL, level));
        masteryLevels.put(category, clamped);
        masteryXp.put(category, 0);
    }

    public void copyFrom(PlayerSkillsData other) {
        this.masteryLevels.clear();
        this.masteryLevels.putAll(other.masteryLevels);
        this.masteryXp.clear();
        this.masteryXp.putAll(other.masteryXp);
        this.selectedSkillIndex.clear();
        this.selectedSkillIndex.putAll(other.selectedSkillIndex);
        this.unlockedNodes.clear();
        this.unlockedNodes.putAll(other.unlockedNodes);
        this.skillPoints = other.skillPoints;
        this.comboCounter = other.comboCounter;
        this.lastComboTick = other.lastComboTick;
    }

    public CompoundTag saveNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("SkillPoints", skillPoints);

        CompoundTag levelsTag = new CompoundTag();
        CompoundTag xpTag = new CompoundTag();
        CompoundTag selTag = new CompoundTag();
        for (WeaponCategory cat : WeaponCategory.values()) {
            levelsTag.putInt(cat.getId(), getMasteryLevel(cat));
            xpTag.putInt(cat.getId(), getMasteryXp(cat));
            selTag.putInt(cat.getId(), getSelectedSkillIndex(cat));
        }
        tag.put("MasteryLevels", levelsTag);
        tag.put("MasteryXp", xpTag);
        tag.put("SelectedSkills", selTag);

        CompoundTag nodesTag = new CompoundTag();
        for (Map.Entry<String, Integer> entry : unlockedNodes.entrySet()) {
            nodesTag.putInt(entry.getKey(), entry.getValue());
        }
        tag.put("UnlockedNodes", nodesTag);

        CompoundTag cdTag = new CompoundTag();
        for (Map.Entry<String, Long> entry : skillCooldownEndTick.entrySet()) {
            if (entry.getValue() > 0L) {
                cdTag.putLong(entry.getKey(), entry.getValue());
            }
        }
        tag.put("SkillCooldowns", cdTag);
        return tag;
    }

    public void loadNBT(CompoundTag tag) {
        skillPoints = tag.contains("SkillPoints") ? tag.getInt("SkillPoints") : 1;

        CompoundTag levelsTag = tag.getCompound("MasteryLevels");
        CompoundTag xpTag = tag.getCompound("MasteryXp");
        CompoundTag selTag = tag.getCompound("SelectedSkills");
        for (WeaponCategory cat : WeaponCategory.values()) {
            masteryLevels.put(cat, Math.max(1, levelsTag.getInt(cat.getId())));
            masteryXp.put(cat, Math.max(0, xpTag.getInt(cat.getId())));
            selectedSkillIndex.put(cat, Math.max(0, selTag.getInt(cat.getId())));
        }

        unlockedNodes.clear();
        CompoundTag nodesTag = tag.getCompound("UnlockedNodes");
        for (String key : nodesTag.getAllKeys()) {
            unlockedNodes.put(key, nodesTag.getInt(key));
        }

        skillCooldownEndTick.clear();
        CompoundTag cdTag = tag.getCompound("SkillCooldowns");
        for (String key : cdTag.getAllKeys()) {
            skillCooldownEndTick.put(key, cdTag.getLong(key));
        }
    }
}
