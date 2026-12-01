package net.lainy.servermod_skills.client.anim;

import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.EnumMap;
import java.util.Map;

/**
 * Каноничная система 9 боевых стоек Sword Art Online для GeckoLib 4 + SmoothPlayerAnimations 2.1.0.
 *
 * Система координат (проверено по байткоду PartRetarget / ExternalBlend / RigPlayerModel):
 *   - Pitch (X): (+) отведение/наклон назад (для ног: назад; для торса: наклон вперёд), (-) подъём вперёд
 *   - Yaw   (Y): ось +Y в ModelPart направлена вниз -> mcY < 0 поворачивает ВЛЕВО, mcY > 0 поворачивает ВПРАВО
 *   - Roll  (Z): (+) отведение правой / приведение левой к центру, (-) отведение левой / приведение правой
 *
 * Сгибы суставов (SPA ExternalPose.bend[0..5], ось 0 = X):
 *   - spineBendDeg  (bend[0]): (+) сгибает позвоночник вперёд
 *   - right/leftElbowDeg (bend[2/3]): (-) анатомическое сгибание локтя вперёд/вверх
 *   - right/leftKneeDeg  (bend[4/5]): (+) анатомическое сгибание колена назад
 *
 * Направление клинка handheld-предмета в ItemInHandLayer (в плоскости YZ модели при yRot=0, zRot=0):
 *   vec_blade = (0, sin(armX_eff - (rotX - 10°)), -cos(armX_eff - (rotX - 10°))),
 *   где armX_eff = arm.xRot + elbowBend.
 *   θ = armX_eff - (rotX - 10°):
 *     0°   -> строго вперёд (-Z),
 *    -90°  -> строго вверх (-Y),
 *    +90°  -> строго вниз (+Y),
 *    ±180° -> строго назад (+Z).
 */
@OnlyIn(Dist.CLIENT)
public final class WeaponStanceRegistry {

    public record ItemTransform(
            float translateX, float translateY, float translateZ,
            float rotXDeg, float rotYDeg, float rotZDeg
    ) {
        public static final ItemTransform IDENTITY = new ItemTransform(0f, 0f, 0f, 0f, 0f, 0f);

        public static ItemTransform lerp(ItemTransform a, ItemTransform b, float t) {
            float c = Math.max(0f, Math.min(1f, t));
            return new ItemTransform(
                    a.translateX + (b.translateX - a.translateX) * c,
                    a.translateY + (b.translateY - a.translateY) * c,
                    a.translateZ + (b.translateZ - a.translateZ) * c,
                    a.rotXDeg + (b.rotXDeg - a.rotXDeg) * c,
                    a.rotYDeg + (b.rotYDeg - a.rotYDeg) * c,
                    a.rotZDeg + (b.rotZDeg - a.rotZDeg) * c
            );
        }
    }

    public record PivotOffsets(
            float headY,
            float bodyY,
            float armY,
            float rightLegY, float rightLegZ,
            float leftLegY,  float leftLegZ
    ) {
        public static final PivotOffsets ZERO = new PivotOffsets(0f, 0f, 0f, 0f, 0f, 0f, 0f);

        public static PivotOffsets lerp(PivotOffsets a, PivotOffsets b, float t) {
            float c = Math.max(0f, Math.min(1f, t));
            return new PivotOffsets(
                    a.headY + (b.headY - a.headY) * c,
                    a.bodyY + (b.bodyY - a.bodyY) * c,
                    a.armY + (b.armY - a.armY) * c,
                    a.rightLegY + (b.rightLegY - a.rightLegY) * c,
                    a.rightLegZ + (b.rightLegZ - a.rightLegZ) * c,
                    a.leftLegY + (b.leftLegY - a.leftLegY) * c,
                    a.leftLegZ + (b.leftLegZ - a.leftLegZ) * c
            );
        }
    }

    public record LimbBends(
            float spineBendDeg,
            float rightElbowDeg,
            float leftElbowDeg,
            float rightKneeDeg,
            float leftKneeDeg
    ) {
        public static final LimbBends ZERO = new LimbBends(0f, 0f, 0f, 0f, 0f);

        public static LimbBends lerp(LimbBends a, LimbBends b, float t) {
            float c = Math.max(0f, Math.min(1f, t));
            return new LimbBends(
                    a.spineBendDeg + (b.spineBendDeg - a.spineBendDeg) * c,
                    a.rightElbowDeg + (b.rightElbowDeg - a.rightElbowDeg) * c,
                    a.leftElbowDeg + (b.leftElbowDeg - a.leftElbowDeg) * c,
                    a.rightKneeDeg + (b.rightKneeDeg - a.rightKneeDeg) * c,
                    a.leftKneeDeg + (b.leftKneeDeg - a.leftKneeDeg) * c
            );
        }
    }

    /** Динамика входа, 1.8s цикла дыхания, ходьбы, спринта и pre-motion навыков. */
    public record StanceDynamics(
            float stanceEnterSec,
            float breathPeriodSec,
            float breathChestArmDeg,
            float breathElbowDeg,
            float breathKneeDeg,
            float walkSwayDeg,
            float sprintArmPitchDeg,
            float sprintArmYawDeg,
            float sprintArmRollDeg,
            ItemTransform sprintItemOffset,
            ItemTransform sprintOffItemOffset,
            int   preMotionPrimaryHex,
            int   preMotionSecondaryHex,
            float preMotionSpineBonusDeg,
            float preMotionPullbackPx,
            float walkItemLiftY,
            float walkArmPitchLiftDeg,
            float breathMainArmStabilize,
            boolean antiPhaseArmsBreath,
            float sprintBodyPitchBonusDeg,
            float sprintLeftArmPitchDeg,
            float sprintLeftArmYawDeg,
            float sprintLeftArmRollDeg
    ) {
        public static final StanceDynamics DEFAULT = new StanceDynamics(
                0.28f, 1.80f, 1.1f, 1.0f, 0.6f,
                2.0f, 10.0f, -6.0f, 6.0f,
                ItemTransform.IDENTITY, ItemTransform.IDENTITY,
                0x38BDF8, 0xE0F2FE, 3.0f, 2.5f,
                0f, 0f, 0f, false, 6.0f,
                8.0f, -4.0f, -4.0f
        );
    }

    public record WeaponStance(
            WeaponCategory category,
            CharacterPose pose,
            PivotOffsets pivots,
            LimbBends bends,
            ItemTransform mainHandItem,
            ItemTransform offHandItem,
            ItemTransform fpMainHand,
            ItemTransform fpOffHand,
            boolean twoHanded,
            boolean sheathedAtWaist,
            float breathAmplitude,
            float walkArmRetention,
            StanceDynamics dynamics
    ) {}

    private static final Map<WeaponCategory, WeaponStance> STANCES = new EnumMap<>(WeaponCategory.class);

    static {
        // =====================================================================
        // СТОЙКА 1: ОДНОРУЧНЫЙ МЕЧ (Kirito's Classic Aincrad Guard)
        // Правая рука отведена назад-наружу с согнутым локтем (~40°), клинок
        // направлен назад-вниз; левая рука перед торсом; левая нога слегка вперёд.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.ONE_HANDED_SWORD,
                CharacterPose.degFull(
                        // Голова: лёгкий собранный наклон
                        -2, 0,
                        // Корпус: повёрнут ~22° влево (mcY = -22), наклон вперёд 5°
                        5, -22, 0,
                        // Правая рука: естественно отведена чуть вперёд-наружу (-16°, +16°), клинок направлен вперёд-вниз-наружу
                        -16, 4, 16,
                        // Левая рука: перед поясом/торсом для баланса
                        -42, 16, -6,
                        // Правая нога: сзади (+14°), левая нога: слегка вперёд (-12°)
                        14, 8, 3,
                        -12, -4, -3,
                        0, 0, 0.0f
                ),
                new PivotOffsets(0.8f, 0.8f, 0.8f, 0.0f, 0.40f, 0.0f, -0.35f),
                // Спина +4°, правый локоть -26°, левый локоть -42°, колени +12°/+12°
                new LimbBends(4.0f, -26.0f, -42.0f, 12.0f, 12.0f),
                // Рукоять утоплена в кулак до самой гарды (без пустого зазора под пальцами), клинок вперёд-вниз-наружу
                new ItemTransform(0.0f, -0.11f, -0.07f, -32f, -6f, 8f),
                ItemTransform.IDENTITY,
                // Первое лицо: рукоять справа-снизу, лезвие отведено назад-вправо
                new ItemTransform(0.06f, -0.08f, 0.04f, 14f, -8f, 6f),
                ItemTransform.IDENTITY,
                false, false,
                0.02094f,
                1.0f,
                new StanceDynamics(
                        0.28f, 1.80f, 1.2f, 1.2f, 0.7f,
                        2.2f,
                        // Спринт: наклон корпуса +7° (итого 12°), правый клинок назад-выше земли
                        12.0f, -4.0f, 8.0f,
                        new ItemTransform(0.02f, 0.02f, 0.02f, -10f, -4f, 4f),
                        ItemTransform.IDENTITY,
                        0x38D9FF, 0x1E7BFF,
                        4.0f, 3.0f,
                        0f, 0f, 0.25f, false,
                        7.0f,
                        18.0f, -6.0f, -6.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 2: ИЗОГНУТЫЙ МЕЧ (Klein's Aggressor Guard)
        // Широкая низкая стойка (колени 20°), торс ~25° с наклоном ~8°,
        // изогнутый клинок поднят диагонально вверх через правое плечо.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.CURVED_SWORD,
                CharacterPose.degFull(
                        -3, 0,
                        8, -25, 0,
                        // Правая рука: приподнята вперёд-наружу в агрессивном хвате
                        -54, -4, 16,
                        // Левая рука: подхватывает/балансирует спереди
                        -36, 22, -12,
                        // Широкая низкая стойка
                        -14, -8, 7,
                        14, 10, -8,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.6f, 1.6f, 1.6f, 0.0f, -0.45f, 0.0f, 0.45f),
                new LimbBends(7.0f, -26.0f, -32.0f, 20.0f, 20.0f),
                // Рукоять плотно в кулаке (ty=-0.025), лезвие диагонально вперёд-вверх
                new ItemTransform(0.0f, -0.025f, -0.01f, -34f, 8f, -12f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.04f, 0.02f, -0.10f, -36f, 14f, -12f),
                ItemTransform.IDENTITY,
                true, false,
                0.02269f,
                1.0f,
                new StanceDynamics(
                        0.30f, 1.80f, 1.4f, 1.3f, 0.9f,
                        2.6f,
                        // Спринт: низкий атакующий прогиб, клинок готов по диагональной линии
                        14.0f, -10.0f, 8.0f,
                        new ItemTransform(0.03f, -0.02f, 0.02f, 12f, -8f, 8f),
                        ItemTransform.IDENTITY,
                        0xFF6B2B, 0xF59E0B,
                        4.5f, 3.0f,
                        0f, 0f, 0f, false,
                        9.0f,
                        12.0f, -8.0f, -6.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 3: ДВУРУЧНАЯ БОЕВАЯ СЕКИРА (Agil's Heavy Vanguard Guard)
        // Широкая тяжёлая стойка (колени 20°), обе руки держат длинное древко,
        // тяжёлое лезвие поднято высоко над левой/передне-левой линией плеча.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.TWO_HANDED_BATTLE_AXE,
                CharacterPose.degFull(
                        -2, 0,
                        // Корпус: широкая прямая осанка, лёгкий наклон вперёд ~6°, разворот -16°
                        6, -16, 0,
                        // Правая рука (верхний хват): тянется к передне-левому плечу
                        -54, -22, 0,
                        // Левая рука (нижний хват на древке): чётко схватывает нижнюю часть рукояти
                        -42, 34, -14,
                        // Широкая устойчивая база (колени ~20°)
                        14, 10, 7,
                        -14, -8, -7,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.7f, 1.7f, 1.7f, 0.0f, 0.45f, 0.0f, -0.45f),
                new LimbBends(6.0f, -34.0f, -34.0f, 20.0f, 20.0f),
                // Древко проходит ровно сквозь оба кулака перед грудью
                new ItemTransform(-0.025f, -0.055f, 0.0f, -14f, -6f, 18f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.10f, 0.06f, -0.08f, -46f, 14f, 12f),
                ItemTransform.IDENTITY,
                true, false,
                0.02793f,
                1.0f,
                new StanceDynamics(
                        0.32f, 1.80f, 1.6f, 1.5f, 1.0f,
                        3.0f,
                        // Спринт: древко отведено назад через плечо
                        26.0f, -10.0f, 8.0f,
                        new ItemTransform(0.04f, -0.02f, 0.04f, 24f, -10f, -10f),
                        ItemTransform.IDENTITY,
                        0xFF6B1A, 0xDC2626,
                        6.0f, 3.5f,
                        0f, 0f, 0f, false,
                        6.0f,
                        22.0f, -8.0f, -6.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 4: ДВУРУЧНЫЙ МЕЧ (Heavy Greatsword Guard)
        // Обе руки на рукояти у/над правым плечом, клинок под 40–50° назад-вверх.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.TWO_HANDED_SWORD,
                CharacterPose.degFull(
                        -2, 0,
                        4, -18, 0,
                        // Правая рука (верхний хват у гарды): чуть внутрь перед правым плечом
                        -60, -16, 4,
                        // Левая рука (нижний хват на рукояти): поперёк груди вплотную под правым кулаком
                        -46, 38, -14,
                        // Устойчивая широкая база
                        16, 10, 4,
                        -14, -4, -4,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.5f, 1.5f, 1.5f, 0.0f, 0.50f, 0.0f, -0.50f),
                new LimbBends(5.0f, -30.0f, -36.0f, 18.0f, 18.0f),
                // Двуручный диагональный хват в обоих кулаках (клинок не лежит на плече/рукаве)
                new ItemTransform(0.0f, -0.03f, 0.0f, 20f, 6f, -16f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.08f, 0.04f, -0.06f, -36f, 14f, -8f),
                ItemTransform.IDENTITY,
                true, false,
                0.02618f,
                1.0f,
                new StanceDynamics(
                        0.32f, 1.80f, 1.5f, 1.6f, 0.8f,
                        2.8f,
                        // Спринт: диагональ вдоль корпуса/плеча, наклон вперёд
                        20.0f, -12.0f, 12.0f,
                        new ItemTransform(0.04f, -0.03f, 0.03f, 16f, -12f, 10f),
                        ItemTransform.IDENTITY,
                        0xF59E0B, 0xDC2626,
                        5.0f, 4.0f,
                        0f, 0f, 0f, false,
                        8.0f,
                        16.0f, -8.0f, -6.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 5: РАПИРА (Asuna "The Flash" Thrust Guard)
        // Фехтовальный профиль (~40°), ведущая нога вперёд (колено 15°),
        // рука с рапирой вытянута вперёд (локоть ~16°), остриё прямо в цель;
        // свободная рука отведена назад-вверх для баланса.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.RAPIER,
                CharacterPose.degFull(
                        -1, 0,
                        // Боковой фехтовальный профиль 40° влево
                        2, -40, 0,
                        // Правая рука: фехтовальный полусогнутый вынос (без залома кисти 90°)
                        -64, 8, 4,
                        // Левая рука: назад и чуть вверх для противовеса
                        32, -4, -22,
                        // Ведущая нога (правая) вперёд, задняя развёрнута для выпада
                        -22, 4, 4,
                        18, -32, -6,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.2f, 1.2f, 1.2f, -0.10f, -0.80f, 0.08f, 0.85f),
                new LimbBends(2.0f, -12.0f, -45.0f, 15.0f, 18.0f),
                // Гарда и рукоять точно в кулаке (ty=-0.025, tz=-0.01), остриё ровно вперёд на уровне груди
                new ItemTransform(0.0f, -0.025f, -0.01f, -75f, 4f, 0f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.02f, -0.01f, -0.18f, -42f, 8f, -2f),
                ItemTransform.IDENTITY,
                false, false,
                0.01396f,
                1.0f,
                new StanceDynamics(
                        0.25f, 1.80f, 0.9f, 0.7f, 1.2f,
                        1.4f,
                        // Спринт: быстрое сближение, остриё держится на линии атаки
                        8.0f, -4.0f, 4.0f,
                        new ItemTransform(0.02f, -0.02f, 0.02f, 6f, -4f, 2f),
                        ItemTransform.IDENTITY,
                        0xFFE4F2, 0xD8B4FE,
                        2.0f, 3.0f,
                        0f, 0f, 0.92f, false,
                        6.0f,
                        8.0f, -4.0f, -4.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 6: КИНЖАЛ (Silica's Agile Skirmisher Guard)
        // Компактная присевшая осанка (~8°), колени ~15°. Кинжал у бедра/рёбер,
        // лезвие вперёд-вверх; свободная рука поднята на линии груди/защиты.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.DAGGER,
                CharacterPose.degFull(
                        -4, 0,
                        8, -12, 0,
                        // Правая рука (кинжал): у пояса, локоть собран, клинок выведен вперёд от кулака
                        -32, -4, 12,
                        // Левая рука: у груди для защиты и баланса
                        -54, 20, -8,
                        -14, -4, 6,
                        16, 6, -6,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.6f, 1.6f, 1.6f, -0.2f, -0.50f, -0.1f, 0.60f),
                new LimbBends(8.0f, -34.0f, -46.0f, 15.0f, 15.0f),
                // Клинок направлен вперёд от кулака без перекоса в сторону/на предплечье
                new ItemTransform(0.0f, -0.03f, -0.01f, -38f, 6f, -4f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.04f, -0.06f, -0.08f, -18f, 10f, -6f),
                ItemTransform.IDENTITY,
                false, false,
                0.02094f,
                1.0f,
                new StanceDynamics(
                        0.25f, 1.80f, 1.2f, 1.4f, 1.6f,
                        1.8f,
                        // Спринт: кинжал прижат ближе к телу
                        10.0f, -6.0f, 4.0f,
                        new ItemTransform(0.0f, -0.01f, 0.02f, 6f, -4f, 2f),
                        ItemTransform.IDENTITY,
                        0x10B981, 0xE9D5FF,
                        4.0f, 2.0f,
                        0f, 0f, 0f, false,
                        8.0f,
                        10.0f, -4.0f, -4.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 7: БОЕВЫЕ ИСКУССТВА (Unarmed / Hand-to-Hand Combat Guard)
        // Разнесённая стойка, колени 18°, торс скручен ~20°, подбородок прижат.
        // Передний кулак на уровне груди/подбородка (локоть ~65°), задний у челюсти.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.MARTIAL_ARTS,
                CharacterPose.degFull(
                        4, 0,
                        6, -20, 0,
                        // Передний (правый) кулак: локоть ~66°
                        -48, -12, 6,
                        // Задний (левый) кулак: прижат ближе к челюсти/рёбрам
                        -62, 16, -8,
                        -16, -6, 4,
                        16, -28, -5,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.3f, 1.3f, 1.3f, -0.15f, -0.55f, 0.08f, 0.70f),
                new LimbBends(6.0f, -66.0f, -88.0f, 18.0f, 18.0f),
                new ItemTransform(0f, 0f, 0f, -16f, 6f, -8f),
                new ItemTransform(0f, 0f, 0f, -16f, -6f, 8f),
                new ItemTransform(-0.06f, 0.02f, -0.08f, -16f, 14f, -12f),
                new ItemTransform(0.06f, 0.06f, -0.04f, -14f, -14f, 12f),
                false, false,
                0.02443f,
                1.0f,
                new StanceDynamics(
                        0.25f, 1.80f, 1.4f, 1.6f, 1.5f,
                        2.0f,
                        4.0f, -4.0f, 4.0f,
                        ItemTransform.IDENTITY, ItemTransform.IDENTITY,
                        0x38BDF8, 0xF59E0B,
                        4.0f, 1.8f,
                        0f, 0f, 0f, false,
                        6.0f,
                        4.0f, -3.0f, -3.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 8: КАТАНА (Iaido / Katana + Waist Scabbard Guard)
        // Ножны (saya) на левом поясе (-27°), левая рука придерживает устье ножен,
        // правая рука на рукояти (tsuka) готова к молниеносному иайдо-выходу.
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.KATANA,
                CharacterPose.degFull(
                        0, 0,
                        5, 12, 0,
                        // Правая рука: тянется через пояс к рукояти ножен на левом бедре
                        -26, -34, 6,
                        // Левая рука: у левого бедра придерживает устье ножен (koiguchi)
                        -34, 28, -10,
                        // Правая нога назад (+10°), левая слегка вперёд (-10°)
                        10, 4, 3,
                        -10, -4, -3,
                        0, 0, 0.0f
                ),
                new PivotOffsets(1.0f, 1.0f, 1.0f, 0.0f, 0.30f, 0.0f, -0.30f),
                new LimbBends(5.0f, -48.0f, -32.0f, 15.0f, 15.0f),
                // Обнажённый хват в кулаке (используется после атаки до вложения Noto)
                new ItemTransform(0.0f, -0.03f, -0.01f, -64f, 8f, -4f),
                ItemTransform.IDENTITY,
                new ItemTransform(-0.04f, -0.02f, -0.14f, -32f, 10f, -4f),
                ItemTransform.IDENTITY,
                true, true,
                0.01396f,
                1.0f,
                new StanceDynamics(
                        0.30f, 1.80f, 0.8f, 0.35f, 0.35f,
                        1.0f,
                        // Спринт: ножны/клинок аккуратно прижаты сбоку
                        6.0f, -4.0f, 2.0f,
                        ItemTransform.IDENTITY, ItemTransform.IDENTITY,
                        0xF8FAFC, 0xE11D48,
                        3.5f, 2.5f,
                        0f, 0f, 0f, false,
                        5.0f,
                        4.0f, -2.0f, -2.0f
                )
        ));

        // =====================================================================
        // СТОЙКА 9: ДВА КЛИНКА (Kirito's Dual-Wielding Unique Skill)
        // СТРОГО: MAIN_HAND = servermod_weapons:elucidator,
        //         OFF_HAND  = servermod_weapons:dark_repulser.
        // Вход 0.40s с X-скрестом перед грудью.
        // Elucidator (правая) оттянут назад-наружу у бедра; Dark Repulser (левая)
        // выведен вперёд-наружу; при спринте Кирито оба клинка аэродинамически назад!
        // =====================================================================
        register(new WeaponStance(
                WeaponCategory.DUAL_BLADES,
                CharacterPose.degFull(
                        -4, 0,
                        // Корпус: наклон вперёд 10°, правое плечо отведено назад (mcY = +22)
                        10, 22, 0,
                        // Правая рука (Elucidator): естественно отведена (+28°) наружу, без залома кисти
                        28, 10, 16,
                        // Левая рука (Dark Repulser): вперёд-наружу с согнутым локтем
                        -56, 16, -10,
                        // Низкая хищная стойка
                        20, 10, 4,
                        -18, -4, -4,
                        0, 0, 0.0f
                ),
                new PivotOffsets(2.0f, 2.0f, 2.0f, -0.20f, 0.85f, 0.12f, -0.85f),
                new LimbBends(10.0f, -22.0f, -28.0f, 20.0f, 22.0f),
                // Elucidator: рукоять плотно в правом кулаке до гарды, клинок оттянут назад-наружу в сторону от ноги
                new ItemTransform(0.0f, -0.085f, -0.095f, -52f, 6f, -10f),
                // Dark Repulser: рукоять плотно в левом кулаке (ty=-0.025), клинок вперёд-вверх
                new ItemTransform(0.0f, -0.025f, -0.01f, -58f, -10f, 6f),
                // FP Elucidator (снизу-справа, отведён назад)
                new ItemTransform(0.08f, -0.12f, 0.06f, 16f, 14f, -12f),
                // FP Dark Repulser (слева, направлен к прицелу)
                new ItemTransform(0.06f, -0.04f, -0.14f, -28f, -12f, 8f),
                false, false,
                0.02793f,
                1.0f,
                new StanceDynamics(
                        // Вход со скрещиванием клинков 0.40s, цикл дыхания 1.80s
                        0.40f, 1.80f, 1.4f, 1.6f, 1.8f,
                        2.2f,
                        // Фирменный спринт Кирито: правая рука (Elucidator) ещё дальше назад (+14° -> +40°)
                        14.0f, -6.0f, 4.0f,
                        // Сдвиг Elucidator в спринте: параллельно назад вдоль бока
                        new ItemTransform(0.02f, 0.0f, 0.02f, -6f, -4f, 6f),
                        // Сдвиг Dark Repulser в спринте: с -62° до -130° (тоже ложится НАЗАД аэродинамически!)
                        new ItemTransform(0.0f, -0.04f, 0.06f, -68f, 16f, -10f),
                        0x0EA5E9, 0x67E8F9,
                        5.0f, 3.0f,
                        0f, 0f, 0f,
                        true,   // противофазное дыхание двух клинков
                        14.0f,  // низкий наклон Кирито в спринте (итого 24°)
                        // Левая рука (Dark Repulser) в спринте уходит с -62° на +34° назад!
                        96.0f, -18.0f, -12.0f
                )
        ));
    }

    // ── Специальные каноничные позы ─────────────────────────────────────────

    /** Поза X-скрещивания клинков перед грудью на входе в Dual Blades (0.40s). */
    public static final CharacterPose DUAL_BLADES_CROSS_POSE = CharacterPose.degFull(
            -4, 0,
            10, 0, 0,
            -78, -36, -18,
            -78, 36, 18,
            18, 8, 4,
            -18, -4, -4,
            0, 0, 0.0f
    );
    public static final LimbBends DUAL_BLADES_CROSS_BENDS =
            new LimbBends(8.0f, -38.0f, -38.0f, 18.0f, 22.0f);
    public static final ItemTransform DUAL_BLADES_CROSS_MAIN_ITEM =
            new ItemTransform(0.0f, -0.025f, -0.01f, -34f, -24f, 32f);
    public static final ItemTransform DUAL_BLADES_CROSS_OFF_ITEM =
            new ItemTransform(0.0f, -0.025f, -0.01f, -34f, 24f, -32f);

    /** Поза вложения катаны в ножны (Noto). */
    public static final CharacterPose KATANA_NOTO_POSE = CharacterPose.degFull(
            0, 0,
            6, 12, 0,
            -52, -22, 16,
            -28, 8, -6,
            8, 3, 3,
            -8, -3, -3,
            0, 0, 0.0f
    );
    public static final LimbBends KATANA_NOTO_BENDS =
            new LimbBends(6.0f, -38.0f, -30.0f, 15.0f, 15.0f);

    /** Обнажённая боевая стойка катаны (двуручный хват чудан-но-камаэ после атаки до Noto). */
    public static final CharacterPose KATANA_DRAWN_READY_POSE = CharacterPose.degFull(
            -2, 0,
            5, -14, 0,
            -58, 12, 4,
            -54, 28, -4,
            10, 4, 3,
            -12, -4, -3,
            0, 0, 0.0f
    );
    public static final LimbBends KATANA_DRAWN_READY_BENDS =
            new LimbBends(5.0f, -26.0f, -34.0f, 15.0f, 15.0f);

    private WeaponStanceRegistry() {
    }

    private static void register(WeaponStance stance) {
        STANCES.put(stance.category(), stance);
    }

    public static WeaponStance get(WeaponCategory category) {
        return STANCES.get(category);
    }
}
