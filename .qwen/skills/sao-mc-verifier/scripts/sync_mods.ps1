param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod",
    [string]$DepsDir = ""
)

$ErrorActionPreference = "Stop"

if ([string]::IsNullOrWhiteSpace($DepsDir)) {
    $DepsDir = Join-Path $ModRoot ("docs\" + [char]0x0430)
}

$skillsDir = Join-Path $ModRoot "servermod_skills"
$libsDir = Join-Path $skillsDir "libs"
$runModsDir = Join-Path $skillsDir "run\mods"

if (-not (Test-Path $libsDir)) {
    New-Item -ItemType Directory -Path $libsDir -Force | Out-Null
}

Write-Host "=== Syncing Dependencies & Updated Mods into $libsDir ==="

$synced = @()

# 1. Sync external dependency jars from docs\а
if (Test-Path $DepsDir) {
    $depJars = Get-ChildItem -Path $DepsDir -Filter "*.jar" -File
    foreach ($jar in $depJars) {
        $dest = Join-Path $libsDir $jar.Name
        Copy-Item -Path $jar.FullName -Destination $dest -Force
        $synced += [PSCustomObject]@{
            Source = "deps (docs\a)"
            File   = $jar.Name
            SizeKB = [math]::Round($jar.Length / 1KB, 1)
            Time   = $jar.LastWriteTime.ToString("yyyy-MM-dd HH:mm:ss")
        }
    }
} else {
    Write-Warning "Dependencies directory not found: $DepsDir"
}

# 2. Helper to pick newest main reobf jar from a subproject's build\libs
function Sync-SubprojectJar([string]$subprojectName) {
    $buildLibs = Join-Path $ModRoot "$subprojectName\build\libs"
    if (-not (Test-Path $buildLibs)) {
        Write-Warning "Build directory not found for $subprojectName : $buildLibs"
        return $null
    }
    $candidates = Get-ChildItem -Path $buildLibs -Filter "*.jar" -File |
        Where-Object { $_.Name -notmatch '-(sources|javadoc|dev|slim|plain)\.jar$' } |
        Sort-Object LastWriteTime -Descending
    if ($candidates.Count -eq 0) {
        Write-Warning "No built mod jar found in $buildLibs"
        return $null
    }
    $latest = $candidates[0]
    $dest = Join-Path $libsDir $latest.Name
    Copy-Item -Path $latest.FullName -Destination $dest -Force
    return [PSCustomObject]@{
        Source = "$subprojectName\build\libs"
        File   = $latest.Name
        SizeKB = [math]::Round($latest.Length / 1KB, 1)
        Time   = $latest.LastWriteTime.ToString("yyyy-MM-dd HH:mm:ss")
    }
}

foreach ($sub in @("servermod_armors", "servermod_weapons")) {
    $res = Sync-SubprojectJar $sub
    if ($null -ne $res) {
        $synced += $res
    }
}

# Check servermod_skills own build jar status (runClient loads sourceSets.main directly)
$skillsBuildLibs = Join-Path $skillsDir "build\libs"
if (Test-Path $skillsBuildLibs) {
    $skillsJars = Get-ChildItem -Path $skillsBuildLibs -Filter "*.jar" -File |
        Where-Object { $_.Name -notmatch '-(sources|javadoc|dev|slim|plain)\.jar$' } |
        Sort-Object LastWriteTime -Descending
    if ($skillsJars.Count -gt 0) {
        $sj = $skillsJars[0]
        Write-Host "Host mod (sourceSets.main + jar): $($sj.Name) ($([math]::Round($sj.Length / 1KB, 1)) KB, $($sj.LastWriteTime.ToString('yyyy-MM-dd HH:mm:ss')))"
    }
}

# Check run\mods for duplicate jars that could conflict with fg.deobf libs
if (Test-Path $runModsDir) {
    $dupJars = Get-ChildItem -Path $runModsDir -Filter "*.jar" -File -ErrorAction SilentlyContinue
    if ($dupJars.Count -gt 0) {
        Write-Warning "Found jars in run\mods\ that may conflict with libs\: $($dupJars.Name -join ', ')"
    }
}

Write-Host "`nSynced jars in servermod_skills\libs:"
$synced | Format-Table -AutoSize | Out-String | Write-Host

Write-Host "All jars currently in servermod_skills\libs:"
Get-ChildItem -Path $libsDir -Filter "*.jar" -File |
    Select-Object Name, @{N='SizeKB';E={[math]::Round($_.Length/1KB,1)}}, LastWriteTime |
    Format-Table -AutoSize | Out-String | Write-Host
