---
name: sao-mc-verifier
description: >-
  Syncs updated ServerMod jars (servermod_skills, servermod_armors, servermod_weapons)
  and dependency jars from docs\а into servermod_skills\libs, launches Minecraft Forge 1.20.1
  via runClient after gradlew build, captures runtime logs and screenshots, and verifies
  animations, stances, weapons, armors, VFX, and UI against Sword Art Online anime canon.
  If similarity is below 100%, closes Minecraft and edits the mod code to improve anime fidelity.
  Use automatically after any gradlew build or whenever asked to launch/test/verify SAO similarity.
---

# SAO Minecraft Mod Verifier

Run this workflow immediately after any successful `gradlew build` in `C:\Users\admin\antigravity\servermod_skills\mod` (or any subproject: `servermod_skills`, `servermod_armors`, `servermod_weapons`), or whenever the user asks to launch and check the mods against **Sword Art Online**.

## Paths

- **Workspace root**: `C:\Users\admin\antigravity\servermod_skills\mod`
- **Dependencies folder**: `C:\Users\admin\antigravity\servermod_skills\mod\docs\а`
- **Client host project**: `C:\Users\admin\antigravity\servermod_skills\mod\servermod_skills`
- **Updated subproject jars**:
  - `servermod_armors\build\libs\servermodarmors-*.jar`
  - `servermod_weapons\build\libs\servermod_weapons-*.jar`
  - `servermod_skills` (compiled directly from `sourceSets.main` during `runClient`)
- **Plugin scripts** (`C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts`):
  - [sync_mods.ps1](./scripts/sync_mods.ps1)
  - [launch_minecraft.ps1](./scripts/launch_minecraft.ps1)
  - [verify_showcase.ps1](./scripts/verify_showcase.ps1)
  - [capture_minecraft.ps1](./scripts/capture_minecraft.ps1)
  - [inspect_sao_runtime.ps1](./scripts/inspect_sao_runtime.ps1)
  - [stop_minecraft.ps1](./scripts/stop_minecraft.ps1)
- **Canon reference**: [sao_anime_canon.md](./references/sao_anime_canon.md)

## Workflow

### Step 1: Sync Updated Mods and Dependencies

Run `sync_mods.ps1` to copy all dependency jars from `docs\а` and the latest built jars from `servermod_armors\build\libs` and `servermod_weapons\build\libs` into `servermod_skills\libs\`:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\sync_mods.ps1"
```

Verify the output confirms:
- All dependency jars from `docs\а` (`curios`, `female-gender-mod`, `geckolib`, `servermod`, `SmoothPlayerAnimations`) are present in `servermod_skills\libs\`.
- Updated `servermodarmors-*.jar` and `servermod_weapons-*.jar` match the newest builds in their `build\libs\` folders.
- `servermod_skills\run\mods\` has no duplicate conflicting jars.

### Step 2: Launch Minecraft (`runClient`)

Launch Minecraft Forge 1.20.1 from `servermod_skills` with all synced mods and dependencies:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\launch_minecraft.ps1" -WaitSeconds 90
```

- Pass `-Restart` if an older `runClient` Java process is already running and you just rebuilt a mod.
- Follow sandbox rules: try sandboxed first; if Windows GUI / OpenGL window creation / Gradle daemon is blocked by the sandbox, re-run with `BypassSandbox: true` (keeping `toolSummary` identical).
- Confirm Forge initialized (`latest.log` shows all mods loaded and client reached title screen / game ready).

### Step 3: Capture Visuals and Inspect Runtime

Run both runtime inspection and visual capture (use `verify_showcase.ps1` to automatically open a flat world and capture 3rd-person framebuffer PNGs of all 9 stances + signature Sword Skills into `servermod_skills\run\screenshots\verify_showcase\`):

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\inspect_sao_runtime.ps1"
powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\verify_showcase.ps1"
```

1. **Inspect `inspect_sao_runtime.ps1` output**:
   - Verify all expected mods loaded (`servermod_skills`, `servermod_armors`, `servermod_weapons`, `servermod`, `geckolib`, `smoothplayeranimations`, `curios`, `wildfire_gender`).
   - Check for ANY `ERROR`, `FATAL`, `Mixin`, `ClassNotFoundException`, or missing `.geo.json` / `.animation.json` / `.png` resource errors.
2. **Visually inspect screenshots with `read_file`**:
   - Open the `.png` saved by `capture_minecraft.ps1` (and any recent screenshots in `servermod_skills\run\screenshots\`) using `read_file`.
   - Note what is actually visible in the screenshot (title screen, HUD, world, character pose, weapons, armor, VFX).
3. **Inspect relevant code/assets for SAO mechanics**:
   - Audit `.animation.json`, `.geo.json`, textures, shaders/particles/trails, and Java stance/skill/UI classes for the modified or tested SAO features.

### Step 4: Score Similarity Against Sword Art Online Anime (0–100%)

Score the mods honestly against [sao_anime_canon.md](./references/sao_anime_canon.md), `docs\sao_stances_geckolib_spa.txt`, and `docs\sao_skills_full_spec_geckolib_spa.txt` using the weighted rubric in `sao_anime_canon.md`:

- **Stances & Silhouettes (25%)**: 9 classes matching Aincrad/ALO poses, Dual Blades strict `Elucidator` + `Dark Repulser` X-cross & low sprint, Katana hip `saya`, no vanilla snap.
- **Sword Skills & Hit Tempo (25%)**: Canon hit counts (*Starburst Stream* 16 hits, *The Eclipse* 27 hits, *Horizontal Square* 4 hits, *Star Splash* 8 hits, *Vorpal Strike* glowing lunge), `t = 0.0s` pose continuity.
- **Weapons & Armor Models/Textures (20%)**: `Elucidator`, `Dark Repulser`, `Liberator` + shield, SAO armor/coat silhouettes & proportions.
- **SAO VFX, Trails & Audio (15%)**: Canon Sword Skill activation flash/aura, blade arc trails (`sao_slash_trail`), impact particles/sounds.
- **UI & HUD Polish (15%)**: Aincrad-style geometric HUD/Skill Tree/cooldowns, clean localization, zero overlapping or unrendered elements.

### Step 5: Mandatory `< 100%` Close-and-Improve Loop

If **Total SAO Similarity < 100%**:

1. **Close Minecraft immediately**:
   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File "C:\Users\admin\.gemini\config\plugins\sao-mc-verifier\skills\sao-mc-verifier\scripts\stop_minecraft.ps1"
   ```
2. **Fix the concrete gaps in code/assets**:
   - Modify the Java classes, `.animation.json` keyframes, `.geo.json` geometry, textures, particle/trail renderers, or GUI code in `servermod_skills` / `servermod_armors` / `servermod_weapons` to address the lowest-scoring canon criteria.
3. **Rebuild & Re-verify**:
   - Run `gradlew build` in the modified subproject(s), then re-run Steps 1–4 (`sync_mods.ps1` -> `launch_minecraft.ps1` -> `inspect_sao_runtime.ps1` + `capture_minecraft.ps1` -> re-score) until similarity is **>= 100%** (do not exceed 3 full edit-rebuild-relaunch cycles in one turn without reporting progress to the user if a gap requires human input or extensive asset creation).

### Step 6: Report Results

Deliver a concise report to the user in Russian covering:
- **Sync & Launch**: Exact jars synced (`docs\а` deps + updated `servermod_*` jars) and `runClient` status (or closed if `< 100%` and awaiting next fix).
- **Runtime Health**: Loaded mods and any log/mixin/asset errors.
- **SAO Similarity Score (X% / 100%)**: Breakdown by category, concrete evidence from screenshots/logs/code, and (if `< 100%` was hit) what code changes were made and re-tested to raise the score.
