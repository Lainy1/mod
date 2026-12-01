package net.lainy.servermod_skills.weapon;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public enum WeaponCategory {
    ONE_HANDED_SWORD("one_handed_sword", 0x38BDF8, true),
    CURVED_SWORD("curved_sword", 0xF59E0B, true),
    TWO_HANDED_BATTLE_AXE("two_handed_battle_axe", 0xEF4444, true),
    TWO_HANDED_SWORD("two_handed_sword", 0xA855F7, true),
    RAPIER("rapier", 0xEC4899, true),
    DAGGER("dagger", 0x10B981, true),
    MARTIAL_ARTS("martial_arts", 0xF97316, true),
    KATANA("katana", 0xE11D48, true),
    DUAL_BLADES("dual_blades", 0x22D3EE, false);

    public static final ResourceLocation ELUCIDATOR_ID =
            new ResourceLocation("servermod_weapons", "elucidator");
    public static final ResourceLocation DARK_REPULSER_ID =
            new ResourceLocation("servermod_weapons", "dark_repulser");

    /**
     * Item tags for the ordered Dual Blades pair:
     * - DUAL_BLADES_PRIMARY_TAG in MAIN_HAND (servermod_weapons:elucidator)
     * - DUAL_BLADES_SECONDARY_TAG in OFF_HAND (servermod_weapons:dark_repulser)
     */
    public static final TagKey<Item> DUAL_BLADES_PRIMARY_TAG =
            ItemTags.create(new ResourceLocation("servermod_skills", "dual_blades_primary"));
    public static final TagKey<Item> DUAL_BLADES_SECONDARY_TAG =
            ItemTags.create(new ResourceLocation("servermod_skills", "dual_blades_secondary"));

    /**
     * Strict hand-ordered pair of two designated swords that unlock Dual Blades ONLY when
     * mainHandSwordId is held in MAIN_HAND and offHandSwordId is held in OFF_HAND.
     */
    public record DualBladePair(ResourceLocation rightHandSwordId, ResourceLocation leftHandSwordId) {}

    private static final List<DualBladePair> REGISTERED_DUAL_BLADE_PAIRS = new ArrayList<>();

    static {
        // Elucidator (Вразумитель) in MAIN_HAND + Dark Repulser (Сокрушитель тьмы) in OFF_HAND
        registerDualBladePair(ELUCIDATOR_ID, DARK_REPULSER_ID);
    }

    /**
     * Explicit user-approved skill-class mapping for servermod_weapons (119 combat weapons).
     * All other servermod_weapons items (51 items marked as "other", including liberator_shield)
     * are intentionally omitted so classifyExternalWeapon returns null for them instead of
     * falling back to SwordItem/AxeItem.
     */
    private static final Map<String, WeaponCategory> SERVERMOD_WEAPONS_CATEGORIES = Map.ofEntries(
            // One-Handed Sword (23)
            Map.entry("behelit_sword", ONE_HANDED_SWORD),
            Map.entry("g2r", ONE_HANDED_SWORD),
            Map.entry("gaston_sword", ONE_HANDED_SWORD),
            Map.entry("lastgg", ONE_HANDED_SWORD),
            Map.entry("monster_horn", ONE_HANDED_SWORD),
            Map.entry("skelet2", ONE_HANDED_SWORD),
            Map.entry("skelet3", ONE_HANDED_SWORD),
            Map.entry("sylph_sword", ONE_HANDED_SWORD),
            Map.entry("klinok", ONE_HANDED_SWORD),
            Map.entry("swordyear", ONE_HANDED_SWORD),
            Map.entry("diamond_longsword", ONE_HANDED_SWORD),
            Map.entry("netherite_longsword", ONE_HANDED_SWORD),
            Map.entry("dragonsteel_longsword", ONE_HANDED_SWORD),
            Map.entry("bone_sword", ONE_HANDED_SWORD),
            Map.entry("holy_demonic_sword", ONE_HANDED_SWORD),
            Map.entry("iron_sword", ONE_HANDED_SWORD),
            Map.entry("elucidator", ONE_HANDED_SWORD),
            Map.entry("dark_repulser", ONE_HANDED_SWORD),
            Map.entry("blue_rose", ONE_HANDED_SWORD),
            Map.entry("kagemitsu_g4", ONE_HANDED_SWORD),
            Map.entry("night_sky", ONE_HANDED_SWORD),
            Map.entry("excalibur", ONE_HANDED_SWORD),
            Map.entry("liberator", ONE_HANDED_SWORD),

            // Curved Sword (12)
            Map.entry("2nd_duel_with_griffith", CURVED_SWORD),
            Map.entry("g1iffith_sword", CURVED_SWORD),
            Map.entry("griffith_sword", CURVED_SWORD),
            Map.entry("isidoro_cutlass", CURVED_SWORD),
            Map.entry("diamond_sickle", CURVED_SWORD),
            Map.entry("netherite_sickle", CURVED_SWORD),
            Map.entry("dragonsteel_sickle", CURVED_SWORD),
            Map.entry("sickles_of_envy", CURVED_SWORD),
            Map.entry("kamayari", CURVED_SWORD),
            Map.entry("kama", CURVED_SWORD),
            Map.entry("kamayari_netherite", CURVED_SWORD),
            Map.entry("kama_netherite", CURVED_SWORD),

            // Two-Handed Battle Axe (15)
            Map.entry("axe_of_the_gnomes", TWO_HANDED_BATTLE_AXE),
            Map.entry("bazuso_axe", TWO_HANDED_BATTLE_AXE),
            Map.entry("hammer_axe", TWO_HANDED_BATTLE_AXE),
            Map.entry("snake_lord", TWO_HANDED_BATTLE_AXE),
            Map.entry("zodd_axe", TWO_HANDED_BATTLE_AXE),
            Map.entry("ritta", TWO_HANDED_BATTLE_AXE),
            Map.entry("sek", TWO_HANDED_BATTLE_AXE),
            Map.entry("iron_smithhammer", TWO_HANDED_BATTLE_AXE),
            Map.entry("golden_smithhammer", TWO_HANDED_BATTLE_AXE),
            Map.entry("diamond_smithhammer", TWO_HANDED_BATTLE_AXE),
            Map.entry("netherite_smithhammer", TWO_HANDED_BATTLE_AXE),
            Map.entry("poltergeist", TWO_HANDED_BATTLE_AXE),
            Map.entry("halberd_of_pride", TWO_HANDED_BATTLE_AXE),
            Map.entry("iron_axe", TWO_HANDED_BATTLE_AXE),
            Map.entry("greataxe_of_gluttony", TWO_HANDED_BATTLE_AXE),

            // Two-Handed Sword (21)
            Map.entry("81_manga_chapters", TWO_HANDED_SWORD),
            Map.entry("duel_with_grifith", TWO_HANDED_SWORD),
            Map.entry("ds4", TWO_HANDED_SWORD),
            Map.entry("first_sword", TWO_HANDED_SWORD),
            Map.entry("g1r", TWO_HANDED_SWORD),
            Map.entry("gold_ages", TWO_HANDED_SWORD),
            Map.entry("skull_knight_sword", TWO_HANDED_SWORD),
            Map.entry("1997hkilling", TWO_HANDED_SWORD),
            Map.entry("first_zodd_sword", TWO_HANDED_SWORD),
            Map.entry("horse_killing", TWO_HANDED_SWORD),
            Map.entry("penultimate_zodd_sword", TWO_HANDED_SWORD),
            Map.entry("demonslayer", TWO_HANDED_SWORD),
            Map.entry("diamond_greatsword", TWO_HANDED_SWORD),
            Map.entry("netherite_greatsword", TWO_HANDED_SWORD),
            Map.entry("dragonsteel_greatsword", TWO_HANDED_SWORD),
            Map.entry("dragon_greatsword", TWO_HANDED_SWORD),
            Map.entry("greatsword", TWO_HANDED_SWORD),
            Map.entry("greatsword_of_wrath", TWO_HANDED_SWORD),
            Map.entry("iron_greatsword", TWO_HANDED_SWORD),
            Map.entry("stone_greatsword", TWO_HANDED_SWORD),
            Map.entry("great_sword", TWO_HANDED_SWORD),

            // Rapier (5)
            Map.entry("2ndcasca_sword", RAPIER),
            Map.entry("casca_sword", RAPIER),
            Map.entry("first_griffith_sword", RAPIER),
            Map.entry("serpico_sword", RAPIER),
            Map.entry("shining_light", RAPIER),

            // Dagger (16)
            Map.entry("sadg", DAGGER),
            Map.entry("silver_blade", DAGGER),
            Map.entry("klen", DAGGER),
            Map.entry("diamond_dagger", DAGGER),
            Map.entry("netherite_dagger", DAGGER),
            Map.entry("dragonsteel_dagger", DAGGER),
            Map.entry("sword_of_extermination", DAGGER),
            Map.entry("sword_shigemo", DAGGER),
            Map.entry("inverted_spear_of_heaven", DAGGER),
            Map.entry("crescentia", DAGGER),
            Map.entry("curved_dagger", DAGGER),
            Map.entry("daggers_of_greed", DAGGER),
            Map.entry("kunai", DAGGER),
            Map.entry("sai", DAGGER),
            Map.entry("kunai_netherite", DAGGER),
            Map.entry("sai_netherite", DAGGER),

            // Martial Arts (6)
            Map.entry("kosty", MARTIAL_ARTS),
            Map.entry("diamond_claws", MARTIAL_ARTS),
            Map.entry("netherite_claws", MARTIAL_ARTS),
            Map.entry("dragonsteel_claws", MARTIAL_ARTS),
            Map.entry("shuko", MARTIAL_ARTS),
            Map.entry("shuko_netherite", MARTIAL_ARTS),

            // Katana (21)
            Map.entry("katana_3", KATANA),
            Map.entry("diamond_tachi", KATANA),
            Map.entry("netherite_tachi", KATANA),
            Map.entry("dragonsteel_tachi", KATANA),
            Map.entry("sword_kusakabe", KATANA),
            Map.entry("sword_miwa_kasumi", KATANA),
            Map.entry("sword_okkotsu_yuta", KATANA),
            Map.entry("breezebreaker", KATANA),
            Map.entry("katana", KATANA),
            Map.entry("wakizashi", KATANA),
            Map.entry("nagamaki", KATANA),
            Map.entry("odachi", KATANA),
            Map.entry("katana_netherite", KATANA),
            Map.entry("wakizashi_netherite", KATANA),
            Map.entry("nagamaki_netherite", KATANA),
            Map.entry("odachi_netherite", KATANA),
            Map.entry("katana_oni", KATANA),
            Map.entry("katana_kitsune", KATANA),
            Map.entry("katana_kitsune_blue", KATANA),
            Map.entry("katana_akaname", KATANA),
            Map.entry("katana_jorogumo", KATANA)
    );

    private final String id;
    private final int defaultTrailColor;
    private final boolean hasDedicatedItem;

    WeaponCategory(String id, int defaultTrailColor, boolean hasDedicatedItem) {
        this.id = id;
        this.defaultTrailColor = defaultTrailColor;
        this.hasDedicatedItem = hasDedicatedItem;
    }

    public String getId() {
        return id;
    }

    public int getDefaultTrailColor() {
        return defaultTrailColor;
    }

    public boolean hasDedicatedItem() {
        return hasDedicatedItem;
    }

    public Component getDisplayName() {
        return Component.translatable("weapon_category.servermod_skills." + id);
    }

    public static Optional<WeaponCategory> byId(String id) {
        return Arrays.stream(values()).filter(c -> c.id.equals(id)).findFirst();
    }

    /**
     * Registers an ordered pair of two specific swords that activate Dual Blades ONLY when
     * rightHandSwordId is in the right hand and leftHandSwordId is in the left hand.
     */
    public static void registerDualBladePair(ResourceLocation rightHandSwordId, ResourceLocation leftHandSwordId) {
        if (rightHandSwordId == null || leftHandSwordId == null || rightHandSwordId.equals(leftHandSwordId)) {
            return;
        }
        DualBladePair pair = new DualBladePair(rightHandSwordId, leftHandSwordId);
        if (!REGISTERED_DUAL_BLADE_PAIRS.contains(pair)) {
            REGISTERED_DUAL_BLADE_PAIRS.add(pair);
        }
    }

    public static List<DualBladePair> getRegisteredDualBladePairs() {
        return Collections.unmodifiableList(REGISTERED_DUAL_BLADE_PAIRS);
    }

    /**
     * Returns true if this ItemStack is one of the designated swords belonging to a Dual Blades pair.
     */
    public static boolean isDualBladesDesignatedSword(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (stack.is(DUAL_BLADES_PRIMARY_TAG) || stack.is(DUAL_BLADES_SECONDARY_TAG)) {
            return true;
        }
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (key == null) {
            return false;
        }
        for (DualBladePair pair : REGISTERED_DUAL_BLADE_PAIRS) {
            if (pair.rightHandSwordId().equals(key) || pair.leftHandSwordId().equals(key)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether the MAIN_HAND and OFF_HAND items match the strict Kirito Dual Blades canon:
     * servermod_weapons:elucidator in MAIN_HAND and servermod_weapons:dark_repulser in OFF_HAND.
     * Swapped hands or any other one-handed swords do NOT activate Dual Blades.
     */
    public static boolean isValidDualBladesPair(ItemStack mainHand, ItemStack offHand) {
        if (mainHand.isEmpty() || offHand.isEmpty()) {
            return false;
        }
        ResourceLocation mainKey = ForgeRegistries.ITEMS.getKey(mainHand.getItem());
        ResourceLocation offKey = ForgeRegistries.ITEMS.getKey(offHand.getItem());
        return ELUCIDATOR_ID.equals(mainKey) && DARK_REPULSER_ID.equals(offKey);
    }

    /**
     * Strict check for Dual Blades canon on a player:
     * MAIN_HAND == servermod_weapons:elucidator AND OFF_HAND == servermod_weapons:dark_repulser.
     */
    public static boolean isDualBladesEquipped(Player player) {
        if (player == null) {
            return false;
        }
        return isValidDualBladesPair(player.getMainHandItem(), player.getOffhandItem());
    }

    /**
     * Classifies weapons from servermod_weapons (exact lookup) and vanilla/other modded items.
     */
    @Nullable
    public static WeaponCategory classifyExternalWeapon(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (key != null && "servermod_weapons".equals(key.getNamespace())) {
            // Exact lookup: items marked as "other" (e.g. liberator_shield, spears, staffs, etc.)
            // intentionally return null and never fall back to AxeItem / SwordItem classification.
            return SERVERMOD_WEAPONS_CATEGORIES.get(key.getPath());
        }
        if (stack.getItem() instanceof AxeItem) {
            return TWO_HANDED_BATTLE_AXE;
        }
        if (stack.getItem() instanceof SwordItem) {
            return ONE_HANDED_SWORD;
        }
        return null;
    }

    /**
     * Checks whether the given ItemStack counts as a One-Handed Sword.
     */
    public static boolean isOneHandedSword(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        return classifyExternalWeapon(stack) == ONE_HANDED_SWORD;
    }

    /**
     * Resolves the active WeaponCategory for the player.
     * Dual Blades activates ONLY when holding servermod_weapons:elucidator in MAIN_HAND
     * and servermod_weapons:dark_repulser in OFF_HAND.
     */
    @Nullable
    public static WeaponCategory resolveActiveCategory(Player player) {
        if (player == null) {
            return null;
        }
        if (isDualBladesEquipped(player)) {
            return DUAL_BLADES;
        }

        ItemStack mainHand = player.getMainHandItem();
        WeaponCategory ext = classifyExternalWeapon(mainHand);
        if (ext != null) {
            return ext;
        }

        if (mainHand.isEmpty()) {
            return MARTIAL_ARTS;
        }

        return null;
    }
}
