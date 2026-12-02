# SAO Minecraft Build, Launch & Verification Rule

When working in the `servermod_skills` / `servermod_armors` / `servermod_weapons` workspace (`C:\Users\admin\antigravity\servermod_skills\mod`):

1. **Mandatory Post-Build Action (`gradlew build`)**:
   Whenever you run `gradlew build` (including `.\gradlew build`, `gradlew.bat build`, `./gradlew build`, or `gradlew.bat reobfJar`) and the build succeeds, you MUST immediately execute the `sao-mc-verifier` skill workflow before concluding your turn:
   - **Sync**: Run `sync_mods.ps1` from the `sao-mc-verifier` skill so `servermod_skills\libs\` receives all dependency jars from `C:\Users\admin\antigravity\servermod_skills\mod\docs\а` plus the newly built jars from `servermod_armors\build\libs\` and `servermod_weapons\build\libs\`.
   - **Launch Minecraft**: Run `launch_minecraft.ps1` to launch Forge 1.20.1 (`servermod_skills\gradlew.bat runClient`) with all updated mods and dependencies loaded. Wait until Forge finishes initialization and verify `latest.log` for mod loading and zero fatal/mixin/resource errors.
   - **SAO Anime Similarity Verification (0–100% Score)**: Run `inspect_sao_runtime.ps1` and `capture_minecraft.ps1` (when the client window is open), inspect the captured PNG screenshot(s) via `read_file`, and score the rendered visuals, stances, sword skills, VFX, weapons, armors, and UI against **Sword Art Online (SAO)** anime canon (see `references/sao_anime_canon.md` and `docs/sao_stances_geckolib_spa.txt` / `docs/sao_skills_full_spec_geckolib_spa.txt`).
2. **Mandatory `< 100%` Auto-Close & Code Fix Gate**:
   - If the evaluated similarity to the **Sword Art Online** anime is **below 100% (`< 100%`)**, you MUST:
     1. Immediately close Minecraft by running `stop_minecraft.ps1`.
     2. Edit the mod source code / animations / models / textures / VFX / UI (`servermod_skills`, `servermod_armors`, or `servermod_weapons`) to fix the concrete discrepancies and bring fidelity closer to SAO anime canon.
     3. Re-run `gradlew build` (which triggers sync -> launch -> re-verify) and repeat until similarity is **>= 100%** (or report an explicit blocker if an interactive in-game state or external asset requires user input).
3. **Never Skip Verification**:
   Do not consider a `gradlew build` task complete until Minecraft has been launched with all updated mods + dependencies and the SAO similarity score (>= 100%, or closed + fixed + re-verified) has been reported.
