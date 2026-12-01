package net.lainy.servermod_skills.skill;

import net.lainy.servermod_skills.weapon.WeaponCategory;

import java.util.*;

/**
 * Registers all 53 Sword Art Online Sword Skills across all 9 weapon categories.
 */
public final class SwordSkillRegistry {
    private static final Map<String, SwordSkill> SKILLS_BY_ID = new LinkedHashMap<>();
    private static final Map<WeaponCategory, List<SwordSkill>> SKILLS_BY_CATEGORY = new EnumMap<>(WeaponCategory.class);

    private SwordSkillRegistry() {
    }

    public static void init() {
        if (!SKILLS_BY_ID.isEmpty()) {
            return;
        }
        for (WeaponCategory cat : WeaponCategory.values()) {
            SKILLS_BY_CATEGORY.put(cat, new ArrayList<>());
        }

        // =========================================================================
        // 1. ОДНОРУЧНЫЙ МЕЧ (One-Handed Sword) — 8 канонических навыков (Пачка 1)
        // =========================================================================
        register(new SwordSkill(
                "horizontal_square", WeaponCategory.ONE_HANDED_SWORD, 4, false,
                1.05f, 95, 1, "one_hand_horizontal_square",
                0x38BDF8, 0xBAE6FD, 0.50f, 4.0, 155f, 3, 42,
                4, 8,
                new int[]{5, 8, 11, 15},
                new float[]{0.85f, 0.90f, 0.95f, 1.35f}
        ));
        register(new SwordSkill(
                "vertical", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                1.55f, 48, 1, "one_hand_vertical",
                0x60A5FA, 0xDBEAFE, 0.45f, 3.7, 90f, 3, 20,
                5, 7,
                new int[]{7},
                new float[]{1.55f}
        ));
        register(new SwordSkill(
                "slant", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                1.40f, 42, 1, "one_hand_slant",
                0x38BDF8, 0xE0F2FE, 0.95f, 3.8, 115f, 3, 18,
                4, 6,
                new int[]{6},
                new float[]{1.40f}
        ));
        register(new SwordSkill(
                "sonic_leap", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                1.90f, 75, 5, "one_hand_sonic_leap",
                0x4ADE80, 0xDCFCE7, 1.45f, 4.5, 100f, 3, 30,
                4, 8,
                new int[]{7},
                new float[]{1.90f}
        ));
        register(new SwordSkill(
                "vorpal_strike", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                2.85f, 115, 15, "one_hand_vorpal_strike",
                0xF59E0B, 0xFEF08A, 1.75f, 6.0, 75f, 3, 52,
                6, 14,
                new int[]{8},
                new float[]{2.85f}
        ));
        register(new SwordSkill(
                "sharp_nail", WeaponCategory.ONE_HANDED_SWORD, 3, false,
                1.05f, 82, 8, "one_hand_sharp_nail",
                0xF43F5E, 0xFDA4AF, 0.75f, 4.0, 125f, 3, 38,
                4, 8,
                new int[]{5, 9, 13},
                new float[]{0.80f, 0.90f, 1.35f}
        ));
        register(new SwordSkill(
                "rage_spike", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                2.10f, 85, 10, "one_hand_rage_spike",
                0x38BDF8, 0xA855F7, 1.85f, 4.6, 85f, 3, 38,
                4, 8,
                new int[]{6},
                new float[]{2.10f}
        ));
        register(new SwordSkill(
                "savage_fulcrum", WeaponCategory.ONE_HANDED_SWORD, 3, false,
                1.25f, 105, 20, "one_hand_savage_fulcrum",
                0x67E8F9, 0xECFEFF, 0.65f, 4.2, 145f, 3, 48,
                4, 9,
                new int[]{5, 9, 13},
                new float[]{1.05f, 1.15f, 1.55f}
        ));

        // =========================================================================
        // 2. ИЗОГНУТЫЙ МЕЧ (Curved Sword) — 5 канонических навыков (Пачка 2)
        // =========================================================================
        register(new SwordSkill(
                "meteor_break", WeaponCategory.CURVED_SWORD, 1, false,
                2.25f, 85, 1, "curved_meteor_break",
                0xF59E0B, 0xFEF08A, 1.45f, 4.5, 145f, 3, 38,
                5, 8,
                new int[]{8},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "crescent_slash", WeaponCategory.CURVED_SWORD, 1, false,
                1.75f, 55, 1, "curved_crescent_slash",
                0xFACC15, 0xF97316, 1.40f, 4.5, 165f, 3, 24,
                4, 8,
                new int[]{6},
                new float[]{1.75f}
        ));
        register(new SwordSkill(
                "whirling_edge", WeaponCategory.CURVED_SWORD, 1, false,
                2.05f, 80, 6, "curved_whirling_edge",
                0xFB923C, 0xFEF08A, 0.60f, 4.5, 360f, 3, 36,
                5, 9,
                new int[]{8},
                new float[]{2.05f}
        ));
        register(new SwordSkill(
                "viper_fang", WeaponCategory.CURVED_SWORD, 1, false,
                1.65f, 50, 10, "curved_viper_fang",
                0xF59E0B, 0xFFFBEB, 1.25f, 4.6, 85f, 3, 28,
                3, 7,
                new int[]{5},
                new float[]{1.65f}
        ));
        register(new SwordSkill(
                "crimson_arc", WeaponCategory.CURVED_SWORD, 2, false,
                1.50f, 95, 16, "curved_crimson_arc",
                0xEF4444, 0xFB923C, 0.85f, 4.5, 160f, 3, 44,
                4, 9,
                new int[]{6, 11},
                new float[]{1.25f, 1.75f}
        ));

        // =========================================================================
        // 3. ДВУРУЧНАЯ БОЕВАЯ СЕКИРА (Two-Handed Battle Axe) — 5 канонических навыков (Пачка 3)
        // =========================================================================
        register(new SwordSkill(
                "avalanche", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.35f, 85, 1, "axe_avalanche",
                0xEF4444, 0xF97316, 0.55f, 4.7, 125f, 4, 38,
                6, 9,
                new int[]{9},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "earthquake", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.55f, 110, 6, "axe_earthquake",
                0xDC2626, 0xFACC15, 0.45f, 5.2, 360f, 4, 48,
                7, 10,
                new int[]{11},
                new float[]{2.55f}
        ));
        register(new SwordSkill(
                "whirlwind_cleave", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.45f, 95, 10, "axe_whirlwind_cleave",
                0x22D3EE, 0xECFEFF, 0.55f, 5.0, 360f, 4, 44,
                5, 9,
                new int[]{8},
                new float[]{2.45f}
        ));
        register(new SwordSkill(
                "shatter_impact", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.65f, 105, 16, "axe_shatter_impact",
                0xF97316, 0xFEF08A, 0.90f, 4.6, 95f, 4, 46,
                5, 9,
                new int[]{8},
                new float[]{2.65f}
        ));
        register(new SwordSkill(
                "iron_breaker", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.80f, 120, 22, "axe_iron_breaker",
                0xB91C1C, 0xFDBA74, 0.65f, 4.8, 115f, 4, 54,
                6, 10,
                new int[]{10},
                new float[]{2.80f}
        ));

        // =========================================================================
        // 4. ДВУРУЧНЫЙ МЕЧ (Two-Handed Sword) — 5 канонических навыков (Пачка 4)
        // =========================================================================
        register(new SwordSkill(
                "titans_hand", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.35f, 85, 1, "greatsword_titans_hand",
                0xF59E0B, 0xFDE047, 0.65f, 5.2, 175f, 4, 38,
                6, 9,
                new int[]{9},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "guillotine", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.70f, 105, 6, "greatsword_guillotine",
                0xDC2626, 0xFCA5A5, 0.55f, 4.8, 100f, 4, 46,
                6, 9,
                new int[]{10},
                new float[]{2.70f}
        ));
        register(new SwordSkill(
                "earthshaker", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.55f, 110, 12, "greatsword_earthshaker",
                0xEA580C, 0xFACC15, 0.50f, 5.3, 360f, 4, 48,
                7, 10,
                new int[]{11},
                new float[]{2.55f}
        ));
        register(new SwordSkill(
                "tempest_edge", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.20f, 80, 16, "greatsword_tempest_edge",
                0x38BDF8, 0xE0F2FE, 1.05f, 5.0, 220f, 4, 40,
                5, 9,
                new int[]{8},
                new float[]{2.20f}
        ));
        register(new SwordSkill(
                "dragon_fang", WeaponCategory.TWO_HANDED_SWORD, 2, false,
                1.60f, 115, 22, "greatsword_dragon_fang",
                0xF97316, 0xDC2626, 0.80f, 4.9, 145f, 4, 54,
                5, 9,
                new int[]{7, 13},
                new float[]{1.35f, 1.85f}
        ));

        // =========================================================================
        // 5. РАПИРА (Rapier) — 6 канонических навыков Асуны (Пачка 5)
        // =========================================================================
        register(new SwordSkill(
                "linear", WeaponCategory.RAPIER, 1, false,
                1.55f, 24, 1, "rapier_linear",
                0xEC4899, 0xFDF2F8, 0.95f, 4.7, 55f, 2, 22,
                3, 4,
                new int[]{5},
                new float[]{1.55f}
        ));
        register(new SwordSkill(
                "quadruple_pain", WeaponCategory.RAPIER, 4, false,
                1.05f, 95, 6, "rapier_quadruple_pain",
                0xF472B6, 0xFDF2F8, 0.80f, 4.8, 75f, 2, 46,
                3, 8,
                new int[]{5, 7, 9, 12},
                new float[]{0.90f, 0.95f, 1.00f, 1.40f}
        ));
        register(new SwordSkill(
                "flashing_penetrator", WeaponCategory.RAPIER, 1, false,
                2.95f, 115, 14, "rapier_flashing_penetrator",
                0x38BDF8, 0xA5F3FC, 1.75f, 5.8, 60f, 2, 56,
                5, 12,
                new int[]{7},
                new float[]{2.95f}
        ));
        register(new SwordSkill(
                "star_splash", WeaponCategory.RAPIER, 8, false,
                0.88f, 155, 24, "rapier_star_splash",
                0xF43F5E, 0xFFE4E6, 0.90f, 5.0, 85f, 2, 74,
                4, 9,
                new int[]{5, 7, 9, 11, 13, 15, 17, 20},
                new float[]{0.72f, 0.72f, 0.76f, 0.76f, 0.82f, 0.82f, 0.88f, 1.45f}
        ));
        register(new SwordSkill(
                "needle_thrust", WeaponCategory.RAPIER, 1, false,
                1.80f, 55, 4, "rapier_needle_thrust",
                0xF9A8D4, 0xFFFFFF, 0.75f, 4.8, 45f, 2, 26,
                3, 7,
                new int[]{5},
                new float[]{1.80f}
        ));
        register(new SwordSkill(
                "pierce_fang", WeaponCategory.RAPIER, 1, false,
                1.90f, 65, 10, "rapier_pierce_fang",
                0xFB7185, 0xFDE047, 1.05f, 4.9, 70f, 2, 32,
                4, 7,
                new int[]{6},
                new float[]{1.90f}
        ));

        // =========================================================================
        // 6. КИНЖАЛ (Dagger) — 5 канонических навыков (Пачка 6)
        // =========================================================================
        register(new SwordSkill(
                "quick_thrust", WeaponCategory.DAGGER, 1, false,
                1.65f, 32, 1, "dagger_quick_thrust",
                0x10B981, 0xA7F3D0, 0.72f, 3.6, 65f, 2, 20,
                3, 6,
                new int[]{5},
                new float[]{1.65f}
        ));
        register(new SwordSkill(
                "shadow_stitch", WeaponCategory.DAGGER, 2, false,
                1.15f, 55, 6, "dagger_shadow_stitch",
                0x059669, 0x6EE7B7, 0.92f, 3.8, 105f, 2, 32,
                3, 7,
                new int[]{5, 8},
                new float[]{0.95f, 1.35f}
        ));
        register(new SwordSkill(
                "twin_fang", WeaponCategory.DAGGER, 2, false,
                1.25f, 52, 10, "dagger_twin_fang",
                0x34D399, 0xD1FAE5, 0.78f, 3.7, 120f, 2, 30,
                3, 7,
                new int[]{4, 8},
                new float[]{1.10f, 1.40f}
        ));
        register(new SwordSkill(
                "flash_dagger", WeaponCategory.DAGGER, 1, false,
                2.05f, 68, 14, "dagger_flash_dagger",
                0x6EE7B7, 0xFFFFFF, 1.38f, 4.2, 135f, 2, 38,
                3, 7,
                new int[]{5},
                new float[]{2.05f}
        ));
        register(new SwordSkill(
                "backstab_edge", WeaponCategory.DAGGER, 1, false,
                2.55f, 85, 20, "dagger_backstab_edge",
                0x047857, 0x34D399, 1.15f, 4.0, 110f, 2, 48,
                4, 8,
                new int[]{7},
                new float[]{2.55f}
        ));

        // =========================================================================
        // 7. БОЕВЫЕ ИСКУССТВА (Martial Arts) — 5 канонических навыков (Пачка 7)
        // =========================================================================
        register(new SwordSkill(
                "flash_strike", WeaponCategory.MARTIAL_ARTS, 1, false,
                1.75f, 34, 1, "martial_flash_strike",
                0x38BDF8, 0xF59E0B, 0.88f, 3.5, 75f, 2, 22,
                2, 5,
                new int[]{3},
                new float[]{1.75f}
        ));
        register(new SwordSkill(
                "rising_dragon", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.10f, 56, 6, "martial_rising_dragon",
                0xF97316, 0xFDE047, 0.82f, 3.6, 90f, 2, 32,
                4, 8,
                new int[]{6},
                new float[]{2.10f}
        ));
        register(new SwordSkill(
                "cyclone_kick", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.25f, 64, 10, "martial_cyclone_kick",
                0xFB923C, 0x38BDF8, 0.76f, 4.0, 360f, 2, 36,
                4, 8,
                new int[]{7},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "meteor_kick", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.60f, 84, 15, "martial_meteor_kick",
                0xEA580C, 0xFACC15, 1.05f, 4.1, 125f, 2, 44,
                5, 9,
                new int[]{8},
                new float[]{2.60f}
        ));
        register(new SwordSkill(
                "palm_breaker", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.75f, 92, 20, "martial_palm_breaker",
                0xF59E0B, 0xFFFFFF, 1.12f, 3.9, 85f, 2, 52,
                5, 9,
                new int[]{8},
                new float[]{2.75f}
        ));

        // =========================================================================
        // 8. КАТАНА (Katana) — 5 канонических навыков (Пачка 8)
        // =========================================================================
        register(new SwordSkill(
                "flash_draw", WeaponCategory.KATANA, 1, false,
                1.95f, 46, 1, "katana_flash_draw",
                0x38BDF8, 0xECFEFF, 1.45f, 4.6, 145f, 2, 28,
                5, 8,
                new int[]{7},
                new float[]{1.95f}
        ));
        register(new SwordSkill(
                "crescent_moon", WeaponCategory.KATANA, 1, false,
                2.05f, 65, 6, "katana_crescent_moon",
                0x22D3EE, 0xECFEFF, 0.92f, 4.9, 360f, 2, 34,
                5, 14,
                new int[]{8},
                new float[]{2.05f}
        ));
        register(new SwordSkill(
                "phantom_cut", WeaponCategory.KATANA, 1, false,
                2.25f, 68, 11, "katana_phantom_cut",
                0xF43F5E, 0xE0F2FE, 1.42f, 4.8, 135f, 2, 40,
                3, 8,
                new int[]{5},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "gale_slash", WeaponCategory.KATANA, 1, false,
                2.35f, 72, 16, "katana_gale_slash",
                0xEC4899, 0xFBCFE8, 1.05f, 4.7, 190f, 2, 44,
                4, 8,
                new int[]{7},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "void_edge", WeaponCategory.KATANA, 1, false,
                2.95f, 105, 22, "katana_void_edge",
                0xFFFFFF, 0xE11D48, 1.48f, 5.2, 120f, 2, 58,
                5, 9,
                new int[]{8},
                new float[]{2.95f}
        ));

        // =========================================================================
        // 9. ДВА КЛИНКА (Dual Blades — все 9 канонических навыков, строго Elucidator + Dark Repulser)
        // =========================================================================
        register(new SwordSkill(
                "double_circular", WeaponCategory.DUAL_BLADES, 2, false,
                1.175f, 70, 1, "dual_double_circular",
                0x00A2FF, 0x40FFF2, 1.05f, 3.4, 175f, 4, 38,
                4, 5,
                new int[]{5, 10},
                new float[]{1.10f, 1.25f}
        ));
        register(new SwordSkill(
                "cross_slash", WeaponCategory.DUAL_BLADES, 2, false,
                1.45f, 60, 4, "dual_cross_slash",
                0x00A2FF, 0x40FFF2, 0.96f, 3.8, 145f, 2, 34,
                4, 7,
                new int[]{5, 6},
                new float[]{1.35f, 1.55f}
        ));
        register(new SwordSkill(
                "sonic_blade", WeaponCategory.DUAL_BLADES, 2, false,
                1.40f, 78, 8, "dual_sonic_blade",
                0x22D3EE, 0xFFFFFF, 1.60f, 4.3, 165f, 2, 40,
                3, 8,
                new int[]{5, 6},
                new float[]{1.35f, 1.45f}
        ));
        register(new SwordSkill(
                "nova_ascension", WeaponCategory.DUAL_BLADES, 6, false,
                0.85f, 135, 14, "dual_nova_ascension",
                0x38BDF8, 0x67E8F9, 0.90f, 3.9, 155f, 3, 68,
                4, 9,
                new int[]{5, 8, 11, 14, 17, 21},
                new float[]{0.68f, 0.72f, 0.76f, 0.82f, 0.90f, 1.35f}
        ));
        register(new SwordSkill(
                "tempest_dance", WeaponCategory.DUAL_BLADES, 8, false,
                0.62f, 175, 16, "dual_tempest_dance",
                0x00A2FF, 0x40FFF2, 0.85f, 4.0, 240f, 3, 82,
                4, 9,
                new int[]{5, 8, 11, 14, 17, 20, 23, 27},
                new float[]{0.50f, 0.52f, 0.55f, 0.58f, 0.60f, 0.62f, 0.70f, 1.10f}
        ));
        register(new SwordSkill(
                "starburst_stream", WeaponCategory.DUAL_BLADES, 16, false,
                0.44f, 360, 20, "dual_starburst_16",
                0x00A2FF, 0x40FFF2, 1.10f, 3.8, 150f, 3, 130,
                5, 10,
                new int[]{6, 9, 12, 15, 18, 21, 24, 27, 30, 33, 36, 39, 42, 45, 48, 53},
                new float[]{
                        0.35f, 0.35f, 0.35f, 0.35f,
                        0.38f, 0.38f, 0.38f, 0.38f, 0.38f, 0.38f,
                        0.42f, 0.42f, 0.42f, 0.42f,
                        0.65f, 1.15f
                }
        ));
        register(new SwordSkill(
                "soul_divider", WeaponCategory.DUAL_BLADES, 2, false,
                1.75f, 110, 26, "dual_soul_divider",
                0x0284C7, 0x67E8F9, 1.05f, 4.1, 140f, 2, 54,
                5, 9,
                new int[]{8, 9},
                new float[]{1.65f, 1.85f}
        ));
        register(new SwordSkill(
                "final_burst", WeaponCategory.DUAL_BLADES, 4, false,
                1.25f, 210, 32, "dual_final_burst",
                0x00A2FF, 0xFFFFFF, 1.25f, 4.3, 180f, 3, 96,
                5, 10,
                new int[]{6, 9, 13, 18},
                new float[]{0.85f, 0.90f, 1.15f, 2.25f}
        ));
        register(new SwordSkill(
                "the_eclipse", WeaponCategory.DUAL_BLADES, 27, false,
                0.34f, 600, 45, "dual_eclipse_27",
                0x00A2FF, 0x40FFF2, 1.20f, 4.2, 220f, 2, 220,
                7, 12,
                new int[]{
                        8, 10, 12, 14, 16,
                        18, 20, 22, 24, 26, 28, 30, 32,
                        34, 35, 39, 40, 44, 45,
                        48, 50, 52, 54, 56, 58,
                        63, 68
                },
                new float[]{
                        0.25f, 0.25f, 0.25f, 0.25f, 0.25f,
                        0.26f, 0.26f, 0.26f, 0.26f, 0.26f, 0.26f, 0.26f, 0.26f,
                        0.30f, 0.30f, 0.30f, 0.30f, 0.30f, 0.30f,
                        0.32f, 0.32f, 0.32f, 0.32f, 0.32f, 0.32f,
                        0.60f, 1.25f
                }
        ));
    }

    private static void register(SwordSkill skill) {
        SKILLS_BY_ID.put(skill.id(), skill);
        SKILLS_BY_CATEGORY.get(skill.category()).add(skill);
    }

    public static Optional<SwordSkill> byId(String id) {
        return Optional.ofNullable(SKILLS_BY_ID.get(id));
    }

    public static List<SwordSkill> getSkillsForCategory(WeaponCategory category) {
        return Collections.unmodifiableList(SKILLS_BY_CATEGORY.getOrDefault(category, List.of()));
    }

    public static Collection<SwordSkill> getAllSkills() {
        return Collections.unmodifiableCollection(SKILLS_BY_ID.values());
    }
}
