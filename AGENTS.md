# Project Context: SAO ServerMod Suite (Minecraft Forge 1.20.1)

This file provides full project context, build/sync/launch commands, and verification rules so that both **Antigravity** and **Qwen** agents can work seamlessly on the same codebase in `C:\Users\admin\antigravity\servermod_skills\mod`.

## 1. Environment & Platform
- **Workspace Root**: `C:\Users\admin\antigravity\servermod_skills\mod`
- **Minecraft Version**: `1.20.1`
- **Forge Version**: `47.3.0`
- **Mappings**: `official` (`1.20.1`)
- **Java**: JDK 17 (`C:/Program Files/Java/jdk-17`)
- **OS**: Windows (PowerShell)

## 2. Subprojects
1. **`servermod_skills`** (`mod_id=servermod_skills`, `version=1.0.0`, `group=net.lainy.servermod_skills`)
   - Sword Art Online (SAO) inspired Sword Skills, GeckoLib `4.8.4` animations, hit particles, per-weapon mastery leveling, passive skill tree, and stances.
   - Also serves as the **client host project** for `gradlew runClient`.
   - Compiled directly from `sourceSets.main` during `runClient`.
2. **`servermod_armors`** (`mod_id=servermod_armors`, `version=2.2.0`, `group=net.lainy.servermodarmors`)
   - Addon for ServerMod with custom SAO armor and decorations.
   - Built jar output: `servermod_armors\build\libs\servermodarmors-*.jar`
3. **`servermod_weapons`** (`mod_id=servermod_weapons`, `version=2.2.0`)
   - Weapon addon for ServerMod.
   - Built jar output: `servermod_weapons\build\libs\servermod_weapons-*.jar`

## 3. Dependencies & Specifications (`docs\`)
- **Dependency Jars (`docs\а\`)**:
  - `curios-forge-5.14.1-1.20.1.jar`
  - `female-gender-mod-forge-1.20.1-3.1.jar`
  - `geckolib-forge-1.20.1-4.8.4.jar`
  - `servermod-2.2.0-forge-1.20.1.jar`
  - `SmoothPlayerAnimations_Forge_1.20.1_2.1.0.jar`
- **Design & Animation Specs (`docs\`)**:
  - `docs\sao_stances_geckolib_spa.txt`
  - `docs\sao_skills_full_spec_geckolib_spa.txt`
- **SAO Anime Canon Reference**:
  - `C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\references\sao_anime_canon.md`

## 4. Build, Sync, Launch & Verification Workflow

### Building
Run `.\gradlew.bat build` inside the modified subproject (`servermod_skills`, `servermod_armors`, or `servermod_weapons`).

### Mandatory Post-Build Pipeline
Whenever `gradlew build` (or `reobfJar`) succeeds, run the SAO verification pipeline:

1. **Sync jars into `servermod_skills\libs\`** (copies deps from `docs\а\` + latest built jars from `servermod_armors\build\libs\` and `servermod_weapons\build\libs\`):
   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\sync_mods.ps1"
   ```
2. **Launch Minecraft Forge 1.20.1 (`runClient`)**:
   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\launch_minecraft.ps1" -WaitSeconds 90
   ```
   (Pass `-Restart` if an older `runClient` Java process is already running.)
3. **Inspect Runtime & Capture Screenshots**:
   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\inspect_sao_runtime.ps1"
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\verify_showcase.ps1"
   ```
   Or capture a single frame with `capture_minecraft.ps1`.
   Verify in `latest.log` that all expected mods (`servermod_skills`, `servermod_armors`, `servermod_weapons`, `servermod`, `geckolib`, `smoothplayeranimations`, `curios`, `wildfire_gender`) loaded with zero `ERROR`, `FATAL`, `Mixin`, `ClassNotFoundException`, or missing `.geo.json` / `.animation.json` / `.png` errors.
4. **Score SAO Anime Similarity (0–100%)**:
   - **Stances & Silhouettes (25%)**: 9 classes matching Aincrad/ALO poses, Dual Blades strict `Elucidator` + `Dark Repulser` X-cross & low sprint, Katana hip `saya`, no vanilla snap.
   - **Sword Skills & Hit Tempo (25%)**: Canon hit counts (*Starburst Stream* 16 hits, *The Eclipse* 27 hits, *Horizontal Square* 4 hits, *Star Splash* 8 hits, *Vorpal Strike* glowing lunge), `t = 0.0s` pose continuity.
   - **Weapons & Armor Models/Textures (20%)**: `Elucidator`, `Dark Repulser`, `Liberator` + shield, SAO armor/coat silhouettes & proportions.
   - **SAO VFX, Trails & Audio (15%)**: Canon Sword Skill activation flash/aura, blade arc trails (`sao_slash_trail`), impact particles/sounds.
   - **UI & HUD Polish (15%)**: Aincrad-style geometric HUD/Skill Tree/cooldowns, clean localization, zero overlapping or unrendered elements.
5. **Close-and-Fix Gate (`< 100%`)**:
   If similarity is below `100%`, close Minecraft immediately:
   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\stop_minecraft.ps1"
   ```
   Then fix the concrete code/animation/model/texture/VFX/UI discrepancies, rebuild, and re-verify.

## 5. Collaboration Notes (Antigravity + Qwen)
- Keep all source files in `C:\Users\admin\antigravity\servermod_skills\mod` (do not duplicate the directory).
- Preserve existing comments and docstrings unrelated to your changes.
- Both `QWEN.md` and `AGENTS.md` in the workspace root mirror these instructions; keep them in sync if project conventions change.
