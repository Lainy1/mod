param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod",
    [switch]$SkipSync
)

$ErrorActionPreference = "Stop"

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$skillsDir = Join-Path $ModRoot "servermod_skills"
$gradlew = Join-Path $skillsDir "gradlew.bat"
$showcaseDir = Join-Path $skillsDir "run\screenshots\verify_showcase"

if (-not (Test-Path $gradlew)) {
    throw "gradlew.bat not found at $gradlew"
}

if (-not $SkipSync) {
    & (Join-Path $scriptDir "sync_mods.ps1") -ModRoot $ModRoot
}

if (Test-Path $showcaseDir) {
    Get-ChildItem -Path $showcaseDir -Filter "*.png" -ErrorAction SilentlyContinue | Remove-Item -Force
} else {
    New-Item -ItemType Directory -Path $showcaseDir -Force | Out-Null
}

# Ensure Java 17
if ([string]::IsNullOrWhiteSpace($env:JAVA_HOME) -or -not (Test-Path (Join-Path $env:JAVA_HOME "bin\java.exe"))) {
    if (Test-Path "C:\Program Files\Java\jdk-17\bin\java.exe") {
        $env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
    }
}

Write-Host "Running automated SAO visual showcase (SAO_VERIFY_SHOWCASE=1)..."
$prevFlag = $env:SAO_VERIFY_SHOWCASE
$env:SAO_VERIFY_SHOWCASE = "1"
try {
    Push-Location $skillsDir
    & $gradlew runClient
    $ec = $LASTEXITCODE
} finally {
    Pop-Location
    $env:SAO_VERIFY_SHOWCASE = $prevFlag
}

$shots = Get-ChildItem -Path $showcaseDir -Filter "*.png" -File -ErrorAction SilentlyContinue | Sort-Object Name
Write-Host "`nShowcase exit code: $ec | Captured screenshots: $($shots.Count)"
$shots | Select-Object Name, Length, LastWriteTime | Format-Table -AutoSize | Out-String | Write-Host

if ($shots.Count -eq 0) {
    throw "No showcase screenshots were generated in $showcaseDir"
}
