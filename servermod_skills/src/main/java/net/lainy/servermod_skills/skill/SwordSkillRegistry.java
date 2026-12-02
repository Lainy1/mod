package net.lainy.servermod_skills.skill;

import net.lainy.servermod_skills.weapon.WeaponCategory;

import java.util.*;

/**
 * Registers canonical Sword Art Online Sword Skills across all 9 weapon categories
 * strictly aligned with en.namu.wiki Sword Art Online / Skill List.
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
        // 1. ОДНОРУЧНЫЙ МЕЧ (One-Handed Straight Sword) — 9 канонических навыков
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
                "vorpal_strike", WeaponCategory.ONE_HANDED_SWORD, 1, false,
                2.85f, 115, 15, "one_hand_vorpal_strike",
                0xDC2626, 0xFCA5A5, 1.75f, 6.0, 75f, 3, 52,
                6, 14,
                new int[]{8},
                new float[]{2.85f}
        ));
        register(new SwordSkill(
                "savage_fulcrum", WeaponCategory.ONE_HANDED_SWORD, 3, false,
                1.25f, 105, 20, "one_hand_savage_fulcrum",
                0x67E8F9, 0xECFEFF, 0.65f, 4.2, 145f, 3, 48,
                4, 9,
                new int[]{5, 9, 13},
                new float[]{1.05f, 1.15f, 1.55f}
        ));
        register(new SwordSkill(
                "nova_ascension", WeaponCategory.ONE_HANDED_SWORD, 10, false,
                0.62f, 220, 30, "one_hand_nova_ascension",
                0x38BDF8, 0xE0F2FE, 1.00f, 4.3, 150f, 3, 96,
                5, 12,
                new int[]{6, 9, 12, 15, 18, 21, 24, 27, 30, 34},
                new float[]{0.50f, 0.52f, 0.54f, 0.56f, 0.58f, 0.60f, 0.64f, 0.68f, 0.75f, 1.25f}
        ));

        // =========================================================================
        // 2. ИЗОГНУТЫЙ МЕЧ (One-Handed Curved Sword) — 4 канонических навыка
        // =========================================================================
        register(new SwordSkill(
                "reaver", WeaponCategory.CURVED_SWORD, 1, false,
                1.75f, 55, 1, "curved_reaver",
                0xFACC15, 0xF97316, 1.20f, 4.4, 145f, 3, 24,
                4, 7,
                new int[]{6},
                new float[]{1.75f}
        ));
        register(new SwordSkill(
                "fell_crescent", WeaponCategory.CURVED_SWORD, 1, false,
                2.25f, 85, 6, "curved_fell_crescent",
                0xF59E0B, 0xFEF08A, 1.65f, 4.6, 155f, 3, 38,
                4, 8,
                new int[]{7},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "slashing_ray", WeaponCategory.CURVED_SWORD, 1, false,
                2.35f, 90, 12, "curved_slashing_ray",
                0xFB923C, 0xFEF08A, 0.85f, 4.5, 110f, 3, 40,
                5, 8,
                new int[]{8},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "treble_scythe", WeaponCategory.CURVED_SWORD, 3, false,
                1.10f, 105, 18, "curved_treble_scythe",
                0xEF4444, 0xFB923C, 0.90f, 4.6, 360f, 3, 48,
                4, 9,
                new int[]{5, 9, 13},
                new float[]{0.95f, 1.10f, 1.45f}
        ));

        // =========================================================================
        // 3. ДВУРУЧНАЯ БОЕВАЯ СЕКИРА (Two-Handed Axe) — 5 канонических навыков
        // =========================================================================
        register(new SwordSkill(
                "volcano", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.35f, 85, 1, "axe_volcano",
                0xEF4444, 0xF97316, 0.65f, 4.7, 135f, 4, 38,
                6, 9,
                new int[]{9},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "whirlwind", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.45f, 95, 6, "axe_whirlwind",
                0x22C55E, 0xBBF7D0, 0.55f, 5.0, 360f, 4, 44,
                5, 9,
                new int[]{8},
                new float[]{2.45f}
        ));
        register(new SwordSkill(
                "fierce_shock", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.55f, 105, 12, "axe_fierce_shock",
                0xF97316, 0xFEF08A, 0.85f, 4.8, 105f, 4, 46,
                6, 9,
                new int[]{9},
                new float[]{2.55f}
        ));
        register(new SwordSkill(
                "rockfang", WeaponCategory.TWO_HANDED_BATTLE_AXE, 1, false,
                2.65f, 115, 18, "axe_rockfang",
                0xDC2626, 0xFACC15, 0.45f, 5.2, 360f, 4, 48,
                7, 10,
                new int[]{11},
                new float[]{2.65f}
        ));
        register(new SwordSkill(
                "rising_cross", WeaponCategory.TWO_HANDED_BATTLE_AXE, 2, false,
                1.55f, 120, 24, "axe_rising_cross",
                0xB91C1C, 0xFDBA74, 0.80f, 4.8, 150f, 4, 54,
                5, 10,
                new int[]{7, 12},
                new float[]{1.30f, 1.80f}
        ));

        // =========================================================================
        // 4. ДВУРУЧНЫЙ МЕЧ (Two-Handed Sword) — 5 канонических навыков
        // =========================================================================
        register(new SwordSkill(
                "cascade", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.45f, 90, 1, "greatsword_cascade",
                0xF59E0B, 0xFDE047, 0.55f, 5.0, 100f, 4, 40,
                6, 9,
                new int[]{9},
                new float[]{2.45f}
        ));
        register(new SwordSkill(
                "back_rush", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.20f, 80, 6, "greatsword_back_rush",
                0x38BDF8, 0xE0F2FE, 0.70f, 4.9, 180f, 4, 38,
                5, 8,
                new int[]{8},
                new float[]{2.20f}
        ));
        register(new SwordSkill(
                "cyclone", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.50f, 100, 12, "greatsword_cyclone",
                0x38BDF8, 0xBAE6FD, 0.85f, 5.2, 360f, 4, 44,
                5, 9,
                new int[]{8},
                new float[]{2.50f}
        ));
        register(new SwordSkill(
                "avalanche", WeaponCategory.TWO_HANDED_SWORD, 1, false,
                2.85f, 115, 18, "greatsword_avalanche",
                0xDC2626, 0xFCA5A5, 0.90f, 5.1, 110f, 4, 50,
                6, 10,
                new int[]{10},
                new float[]{2.85f}
        ));
        register(new SwordSkill(
                "brutal_fang", WeaponCategory.TWO_HANDED_SWORD, 4, false,
                1.05f, 130, 24, "greatsword_brutal_fang",
                0xF97316, 0xDC2626, 0.75f, 5.0, 165f, 4, 58,
                5, 10,
                new int[]{6, 10, 14, 18},
                new float[]{0.85f, 0.95f, 1.05f, 1.45f}
        ));

        // =========================================================================
        // 5. РАПИРА (Rapier) — 7 канонических навыков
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
                "oblique", WeaponCategory.RAPIER, 1, false,
                1.80f, 55, 4, "rapier_oblique",
                0xF9A8D4, 0xFFFFFF, 0.85f, 4.6, 55f, 2, 26,
                3, 7,
                new int[]{5},
                new float[]{1.80f}
        ));
        register(new SwordSkill(
                "quadruple_pain", WeaponCategory.RAPIER, 4, false,
                1.05f, 95, 8, "rapier_quadruple_pain",
                0xF472B6, 0xFDF2F8, 0.80f, 4.8, 75f, 2, 46,
                3, 8,
                new int[]{5, 7, 9, 12},
                new float[]{0.90f, 0.95f, 1.00f, 1.40f}
        ));
        register(new SwordSkill(
                "folium", WeaponCategory.RAPIER, 1, false,
                1.90f, 65, 12, "rapier_folium",
                0xFB7185, 0xFDE047, 1.05f, 4.9, 95f, 2, 32,
                4, 7,
                new int[]{6},
                new float[]{1.90f}
        ));
        register(new SwordSkill(
                "flashing_penetrator", WeaponCategory.RAPIER, 1, false,
                2.95f, 115, 16, "rapier_flashing_penetrator",
                0x38BDF8, 0xA5F3FC, 1.75f, 5.8, 60f, 2, 56,
                5, 12,
                new int[]{7},
                new float[]{2.95f}
        ));
        register(new SwordSkill(
                "crucifixion", WeaponCategory.RAPIER, 6, false,
                0.95f, 130, 20, "rapier_crucifixion",
                0xF472B6, 0xFFFFFF, 0.85f, 4.9, 80f, 2, 60,
                4, 9,
                new int[]{5, 7, 9, 11, 13, 16},
                new float[]{0.80f, 0.85f, 0.90f, 0.95f, 1.00f, 1.35f}
        ));
        register(new SwordSkill(
                "star_splash", WeaponCategory.RAPIER, 8, false,
                0.88f, 155, 24, "rapier_star_splash",
                0xF43F5E, 0xFFE4E6, 0.90f, 5.0, 85f, 2, 74,
                4, 9,
                new int[]{5, 7, 9, 11, 13, 15, 17, 20},
                new float[]{0.72f, 0.72f, 0.76f, 0.76f, 0.82f, 0.82f, 0.88f, 1.45f}
        ));

        // =========================================================================
        // 6. КИНЖАЛ (Dagger) — 5 канонических навыков
        // =========================================================================
        register(new SwordSkill(
                "rapid_bite", WeaponCategory.DAGGER, 1, false,
                1.65f, 32, 1, "dagger_rapid_bite",
                0x10B981, 0xA7F3D0, 1.25f, 3.8, 70f, 2, 22,
                3, 6,
                new int[]{5},
                new float[]{1.65f}
        ));
        register(new SwordSkill(
                "incision", WeaponCategory.DAGGER, 1, false,
                1.85f, 50, 6, "dagger_incision",
                0x059669, 0x6EE7B7, 0.95f, 3.8, 135f, 2, 28,
                3, 7,
                new int[]{6},
                new float[]{1.85f}
        ));
        register(new SwordSkill(
                "pad_edge", WeaponCategory.DAGGER, 2, false,
                1.25f, 58, 10, "dagger_pad_edge",
                0x34D399, 0xD1FAE5, 0.80f, 3.7, 120f, 2, 32,
                3, 7,
                new int[]{4, 8},
                new float[]{1.10f, 1.40f}
        ));
        register(new SwordSkill(
                "rising_helix", WeaponCategory.DAGGER, 1, false,
                2.15f, 70, 15, "dagger_rising_helix",
                0x6EE7B7, 0xFFFFFF, 1.15f, 4.2, 145f, 2, 38,
                4, 7,
                new int[]{6},
                new float[]{2.15f}
        ));
        register(new SwordSkill(
                "trend_edge", WeaponCategory.DAGGER, 4, false,
                1.05f, 95, 20, "dagger_trend_edge",
                0x047857, 0x34D399, 1.00f, 4.0, 130f, 2, 48,
                4, 8,
                new int[]{5, 8, 11, 15},
                new float[]{0.85f, 0.95f, 1.05f, 1.40f}
        ));

        // =========================================================================
        // 7. БОЕВЫЕ ИСКУССТВА (Martial Arts) — 5 канонических навыков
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
                "suigetsu", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.25f, 64, 6, "martial_suigetsu",
                0xFB923C, 0x38BDF8, 0.76f, 4.0, 360f, 2, 36,
                4, 8,
                new int[]{7},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "moon_wheel", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.35f, 72, 10, "martial_moon_wheel",
                0xF97316, 0xFDE047, 0.82f, 3.8, 120f, 2, 38,
                4, 8,
                new int[]{7},
                new float[]{2.35f}
        ));
        register(new SwordSkill(
                "gengetsu", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.60f, 84, 15, "martial_gengetsu",
                0xEA580C, 0xFACC15, 1.05f, 4.1, 125f, 2, 44,
                5, 9,
                new int[]{8},
                new float[]{2.60f}
        ));
        register(new SwordSkill(
                "embracer", WeaponCategory.MARTIAL_ARTS, 1, false,
                2.75f, 92, 20, "martial_embracer",
                0xF59E0B, 0xFFFFFF, 1.12f, 3.9, 85f, 2, 52,
                5, 9,
                new int[]{8},
                new float[]{2.75f}
        ));

        // =========================================================================
        // 8. КАТАНА (Katana) — 5 канонических навыков
        // =========================================================================
        register(new SwordSkill(
                "tsujikaze", WeaponCategory.KATANA, 1, false,
                1.95f, 46, 1, "katana_tsujikaze",
                0x38BDF8, 0xECFEFF, 1.65f, 4.8, 145f, 2, 28,
                4, 7,
                new int[]{6},
                new float[]{1.95f}
        ));
        register(new SwordSkill(
                "tsumujiguruma", WeaponCategory.KATANA, 1, false,
                2.05f, 65, 6, "katana_tsumujiguruma",
                0x22D3EE, 0xECFEFF, 0.92f, 4.9, 360f, 2, 34,
                5, 14,
                new int[]{8},
                new float[]{2.05f}
        ));
        register(new SwordSkill(
                "ukifune", WeaponCategory.KATANA, 1, false,
                2.25f, 70, 11, "katana_ukifune",
                0xEC4899, 0xFBCFE8, 1.05f, 4.7, 170f, 2, 40,
                4, 8,
                new int[]{7},
                new float[]{2.25f}
        ));
        register(new SwordSkill(
                "hiogi", WeaponCategory.KATANA, 3, false,
                1.15f, 88, 16, "katana_hiogi",
                0xF43F5E, 0xE0F2FE, 1.10f, 4.8, 135f, 2, 46,
                3, 8,
                new int[]{5, 8, 12},
                new float[]{0.95f, 1.05f, 1.45f}
        ));
        register(new SwordSkill(
                "iai", WeaponCategory.KATANA, 1, false,
                2.95f, 105, 22, "katana_iai",
                0xFFFFFF, 0xE11D48, 1.48f, 5.2, 125f, 2, 58,
                5, 9,
                new int[]{8},
                new float[]{2.95f}
        ));

        // =========================================================================
        // 9. ДВА КЛИНКА (Dual Blades — строго по en.namu.wiki)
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
                "end_revolver", WeaponCategory.DUAL_BLADES, 2, false,
                1.40f, 75, 4, "dual_end_revolver",
                0x00A2FF, 0x40FFF2, 0.90f, 4.0, 360f, 3, 36,
                4, 7,
                new int[]{5, 9},
                new float[]{1.30f, 1.50f}
        ));
        register(new SwordSkill(
                "countless_spike", WeaponCategory.DUAL_BLADES, 4, false,
                1.05f, 110, 8, "dual_countless_spike",
                0x22D3EE, 0xFFFFFF, 0.95f, 4.0, 155f, 3, 50,
                4, 8,
                new int[]{5, 8, 11, 14},
                new float[]{0.85f, 0.95f, 1.05f, 1.35f}
        ));
        register(new SwordSkill(
                "depth_impact", WeaponCategory.DUAL_BLADES, 5, false,
                0.95f, 130, 12, "dual_depth_impact",
                0x38BDF8, 0x67E8F9, 1.05f, 4.1, 145f, 3, 60,
                4, 9,
                new int[]{5, 8, 11, 14, 17},
                new float[]{0.80f, 0.85f, 0.90f, 1.00f, 1.30f}
        ));
        register(new SwordSkill(
                "locus_hexadra", WeaponCategory.DUAL_BLADES, 7, false,
                0.78f, 165, 16, "dual_locus_hexadra",
                0x00A2FF, 0x40FFF2, 0.90f, 4.0, 180f, 3, 76,
                4, 9,
                new int[]{5, 8, 11, 14, 17, 20, 24},
                new float[]{0.62f, 0.66f, 0.70f, 0.74f, 0.78f, 0.85f, 1.15f}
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
                "crimson_splash", WeaponCategory.DUAL_BLADES, 8, false,
                0.72f, 190, 26, "dual_crimson_splash",
                0xF43F5E, 0xFDA4AF, 1.10f, 4.3, 110f, 3, 86,
                4, 9,
                new int[]{5, 7, 9, 11, 13, 15, 17, 20},
                new float[]{0.58f, 0.60f, 0.64f, 0.68f, 0.72f, 0.76f, 0.84f, 1.20f}
        ));
        register(new SwordSkill(
                "inferno_raid", WeaponCategory.DUAL_BLADES, 9, false,
                0.68f, 220, 32, "dual_inferno_raid",
                0xF97316, 0xFEF08A, 1.15f, 4.3, 360f, 3, 98,
                5, 10,
                new int[]{6, 9, 12, 15, 18, 21, 24, 27, 31},
                new float[]{0.55f, 0.58f, 0.60f, 0.64f, 0.68f, 0.72f, 0.78f, 0.85f, 1.25f}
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
