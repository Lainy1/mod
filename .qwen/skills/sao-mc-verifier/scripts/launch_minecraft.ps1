param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod",
    [int]$WaitSeconds = 90,
    [switch]$Restart,
    [switch]$SkipSync
)

$ErrorActionPreference = "Stop"

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$skillsDir = Join-Path $ModRoot "servermod_skills"
$gradlew = Join-Path $skillsDir "gradlew.bat"
$logsDir = Join-Path $skillsDir "run\logs"
$latestLog = Join-Path $logsDir "latest.log"

if (-not (Test-Path $gradlew)) {
    throw "gradlew.bat not found at $gradlew"
}

if (-not $SkipSync) {
    & (Join-Path $scriptDir "sync_mods.ps1") -ModRoot $ModRoot
}

# Ensure Java 17
if ([string]::IsNullOrWhiteSpace($env:JAVA_HOME) -or -not (Test-Path (Join-Path $env:JAVA_HOME "bin\java.exe"))) {
    if (Test-Path "C:\Program Files\Java\jdk-17\bin\java.exe") {
        $env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
    }
}

# Check for existing runClient Java process (safe in sandboxed environments)
$existingMc = @()
try {
    $existingMc = Get-CimInstance Win32_Process -Filter "Name='java.exe' OR Name='javaw.exe'" -ErrorAction Stop |
        Where-Object { $_.CommandLine -match 'forgeclientuserdev' -or $_.CommandLine -match 'servermod_skills' } |
        ForEach-Object { $_.ProcessId }
} catch {
    $existingMc = Get-Process -Name java, javaw -ErrorAction SilentlyContinue |
        Where-Object { $_.MainWindowTitle -like "*Minecraft*" } |
        ForEach-Object { $_.Id }
}

if ($existingMc -and $existingMc.Count -gt 0) {
    if ($Restart) {
        Write-Host "Stopping existing Minecraft client process(es)..."
        foreach ($procId in $existingMc) {
            Stop-Process -Id $procId -Force -ErrorAction SilentlyContinue
        }
        Start-Sleep -Seconds 2
    } else {
        Write-Host "Minecraft client already running (PID: $($existingMc -join ', ')). Use -Restart to relaunch with newly synced mods."
        exit 0
    }
}

if (-not (Test-Path $logsDir)) {
    New-Item -ItemType Directory -Path $logsDir -Force | Out-Null
}

$stdoutLog = Join-Path $logsDir "launch_stdout.log"
$stderrLog = Join-Path $logsDir "launch_stderr.log"
$launchStart = Get-Date

Write-Host "Starting Minecraft Forge client via gradlew.bat runClient..."
$proc = Start-Process -FilePath "cmd.exe" `
    -ArgumentList "/c", "`"$gradlew`" runClient" `
    -WorkingDirectory $skillsDir `
    -RedirectStandardOutput $stdoutLog `
    -RedirectStandardError $stderrLog `
    -PassThru

$ready = $false
$crashed = $false
$deadline = (Get-Date).AddSeconds($WaitSeconds)

while ((Get-Date) -lt $deadline) {
    Start-Sleep -Seconds 2

    if ($proc.HasExited) {
        $crashed = $true
        break
    }

    if (Test-Path $latestLog) {
        $logItem = Get-Item $latestLog
        if ($logItem.LastWriteTime -ge $launchStart.AddSeconds(-2)) {
            $tail = Get-Content $latestLog -Tail 80 -ErrorAction SilentlyContinue
            $joined = $tail -join "`n"
            if ($joined -match 'Sound engine started|Narrator library|Created: \d+x\d+x\d+ minecraft:textures/atlas|OpenAL initialized|ServerPlayer|Dev joined|Dev \u043f\u0440\u0438\u0441\u043e\u0435\u0434\u0438\u043d\u0438\u043b\u0441\u044f') {
                $ready = $true
                break
            }
            if ($joined -match 'Minecraft Crash Report|FATAL ERROR|A fatal error has been detected|Exception in thread "main"') {
                $crashed = $true
                break
            }
        }
    }
}

Write-Host "Launcher wrapper PID: $($proc.Id) | Exited: $($proc.HasExited) | Ready: $ready | Crashed: $crashed"

if (Test-Path $latestLog) {
    Write-Host "`n--- latest.log (last 35 lines) ---"
    Get-Content $latestLog -Tail 35 | Out-String | Write-Host
}

if ($crashed) {
    if (Test-Path $stderrLog) {
        Write-Host "`n--- launch_stderr.log ---"
        Get-Content $stderrLog -Tail 30 | Out-String | Write-Host
    }
    if (Test-Path $stdoutLog) {
        Write-Host "`n--- launch_stdout.log (tail) ---"
        Get-Content $stdoutLog -Tail 30 | Out-String | Write-Host
    }
    exit 1
}

if (-not $ready) {
    Write-Warning "Minecraft did not finish client initialization within $WaitSeconds seconds (it may still be loading). Check latest.log."
}
