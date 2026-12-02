# Sword Art Online (SAO) Anime Canon Verification Checklist & 100% Rubric

Use this checklist alongside `C:\Users\admin\antigravity\servermod_skills\mod\docs\sao_stances_geckolib_spa.txt` and `docs\sao_skills_full_spec_geckolib_spa.txt` when verifying the mods in Minecraft.

## Scoring Rubric (Threshold: >= 100%)

Compute a concrete **0–100%** score across these 5 weighted categories. If **Total < 100%**, close Minecraft (`stop_minecraft.ps1`), fix the lowest-scoring discrepancies in code/assets, rebuild (`gradlew build`), and re-verify.

| Category | Weight | What counts for full points |
| --- | --- | --- |
| 1. Stances & Silhouettes | 25% | All 9 stances match SAO poses, smooth 0.25–0.35s blend, breathing loop, Katana `saya` on left hip, Dual Blades strict `elucidator`+`dark_repulser` X-cross entry & aerodynamic sprint, vanilla suppressed |
| 2. Sword Skills & Combo Tempo | 25% | Canon hit counts (*Starburst Stream* 16, *The Eclipse* 27, *Horizontal Square* 4, *Star Splash* 8), crisp `t=0.0s` handoff from stance, accurate blade trajectories & i-frame handling |
| 3. Weapons & Armor Models/Textures | 20% | `Elucidator` (obsidian/silver), `Dark Repulser` (aqua crystal), `Liberator` + shield, SAO armor/coat silhouettes, clean proportions, no clipping or Wildfire Gender Mod conflicts |
| 4. SAO VFX, Trails & Sound | 15% | Canon Sword Skill activation flash/aura (cyan/blue/gold/crimson), blade slash trails (`sao_slash_trail`) aligned to swing planes, impact bursts & sharp blade audio |
| 5. UI / HUD / Localization | 15% | Clean SAO Aincrad-style geometric HUD/Skill Tree, readable RU/EN text, no clipped or overlapping GUI elements, zero runtime texture/model errors |

## 1. Visual & Aesthetic Benchmarks (Anime Canon)

### Weapons (`servermod_weapons`)
- **Elucidator (`servermod_weapons:elucidator`)**:
  - Matte black/obsidian blade with metallic silver bevel along the edge, symmetrical dark angular crossguard with silver trim, straight longsword proportions.
  - Held in **right/main hand** during Dual Blades; blade edge aligned forward.
- **Dark Repulser (`servermod_weapons:dark_repulser`)**:
  - Pale aqua / seafoam-cyan crystalline blade with silver/teal crossguard and faceted diamond-like tip.
  - Held in **left/off-hand** during Dual Blades; paired cleanly with Elucidator without clipping into the forearm.
- **Liberator (`servermod_weapons:liberator` + `liberator_shield`)**:
  - Heathcliff's Knights of the Blood Oath cross-shaped shield (crimson/white/gold trim) and longsword.

### Armors (`servermod_armors`)
- Coat/cloak silhouettes should preserve clean shoulder/chest proportions, avoid Z-fighting or floating armor plates, and animate smoothly with `SmoothPlayerAnimations` limbs and `Wildfire's Female Gender Mod` compatibility.

## 2. Combat Stances (9 Classes — `servermod_skills`)

1. **One-Handed Sword (Kirito)**: Left foot forward, torso ~20–25 deg left-front, right sword arm cocked back-down-outward (elbow ~35–45 deg), left arm bent across mid-torso.
2. **Curved Sword (Klein)**: Wide grounded knee bend (~18–22 deg), curved blade diagonally upward across front-right shoulder line.
3. **Two-Handed Battle Axe (Agil)**: Broad heavy stance, both hands gripping long haft, axe head raised above left/front-left shoulder.
4. **Two-Handed Sword**: Two-handed grip near right shoulder, heavy blade angled ~40–50 deg back-upward.
5. **Rapier (Asuna "The Flash")**: Sideways fencing profile (~35–45 deg), sword arm extended toward chest/throat line, off-hand poised back-upward.
6. **Dagger (Silica)**: Compact springy crouch, dagger close to hip/rib line angled forward-upward, free hand near chest guard.
7. **Martial Arts**: Staggered fist-and-kick stance, lead fist at chest/chin guard height, rear fist tucked by jaw/ribs.
8. **Katana (Iaido)**: Waist scabbard (`saya`) on left hip angled ~25–35 deg downward-back; left hand steadies `koiguchi`, right hand on `tsuka`.
9. **Dual Blades (Kirito Unique Skill)**: Strict `servermod_weapons:elucidator` (`MAIN_HAND`) + `servermod_weapons:dark_repulser` (`OFF_HAND`); 0.40s X-cross entry; asymmetrical guard; low aerodynamic sprint.

## 3. Sword Skills & VFX/Trails (53 Skills)

- **Canon Activation Flash**: Brief cyan/blue/gold Sword Skill system glow on wind-up and crisp blade arc trails (`sao_slash_trail`) aligned to swing planes.
- **Canon Hit Counts & Rhythm**: *Horizontal Square* (4), *Vorpal Strike* (glowing piercing lunge), *Linear*/*Quadruple Pain*/*Star Splash* (1/4/8 rapid thrusts), *Starburst Stream* (16 alternating strikes + finisher), *The Eclipse* (27-hit barrage).
- **No Vanilla Snap**: `t = 0.0s` MUST match the stance pose, and vanilla arm-swing/idle stays suppressed.
