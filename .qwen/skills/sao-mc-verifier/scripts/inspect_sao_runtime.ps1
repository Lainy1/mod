param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod"
)

$ErrorActionPreference = "SilentlyContinue"

$skillsDir = Join-Path $ModRoot "servermod_skills"
$latestLog = Join-Path $skillsDir "run\logs\latest.log"

Write-Host "=== 1. Loaded Runtime Mods & Errors (latest.log) ==="
if (Test-Path $latestLog) {
    $lines = Get-Content $latestLog
    Write-Host "Log file: $latestLog ($($lines.Count) lines, updated $((Get-Item $latestLog).LastWriteTime))"

    $modLines = $lines | Select-String -Pattern 'ModLauncher|Loading \d+ mods|Mod List:|Wildfire|servermod|geckolib|curios|smoothplayeranimations' | Select-Object -First 40
    if ($modLines) {
        Write-Host "`n-- Key Mod Init Lines --"
        $modLines | ForEach-Object { $_.Line } | Out-String | Write-Host
    }

    $errors = $lines | Select-String -Pattern '\[(Render|Server|main|modloading-worker[^]]*)/(ERROR|FATAL)\]|MixinApplyError|Unable to load model|FileNotFoundException|Missing texture' | Select-Object -First 40
    if ($errors) {
        Write-Host "`n-- Errors / Resource Warnings Found ($($errors.Count)) --"
        $errors | ForEach-Object { $_.Line } | Out-String | Write-Host
    } else {
        Write-Host "`n-- Errors / Resource Warnings: NONE --"
    }
} else {
    Write-Warning "latest.log not found at $latestLog"
}

Write-Host "`n=== 2. SAO Asset & Animation Inventory ==="
$skillsRes = Join-Path $skillsDir "src\main\resources\assets\servermod_skills"
$weaponsRes = Join-Path $ModRoot "servermod_weapons\src\main\resources\assets\servermod_weapons"
$armorsRes = Join-Path $ModRoot "servermod_armors\src\main\resources\assets\servermod_armors"

foreach ($pair in @(
    @{ Name = "servermod_skills"; Path = $skillsRes },
    @{ Name = "servermod_weapons"; Path = $weaponsRes },
    @{ Name = "servermod_armors"; Path = $armorsRes }
)) {
    if (Test-Path $pair.Path) {
        $geo = (Get-ChildItem -Path $pair.Path -Recurse -Filter "*.geo.json" -File).Count
        $anim = (Get-ChildItem -Path $pair.Path -Recurse -Filter "*.animation.json" -File).Count
        $tex = (Get-ChildItem -Path $pair.Path -Recurse -Filter "*.png" -File).Count
        Write-Host ("{0,-18} | geo: {1,3} | anim: {2,3} | textures: {3,4}" -f $pair.Name, $geo, $anim, $tex)
    }
}

Write-Host "`n=== 3. Active Jars in servermod_skills\libs ==="
Get-ChildItem -Path (Join-Path $skillsDir "libs") -Filter "*.jar" -File |
    Select-Object Name, @{N='SizeKB';E={[math]::Round($_.Length/1KB,1)}}, LastWriteTime |
    Format-Table -AutoSize | Out-String | Write-Host
