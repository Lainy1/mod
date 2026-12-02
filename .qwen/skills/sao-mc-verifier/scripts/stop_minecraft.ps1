param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod"
)

$ErrorActionPreference = "SilentlyContinue"

$targetIds = @()
try {
    $targetIds = @(Get-CimInstance Win32_Process -Filter "Name='java.exe' OR Name='javaw.exe'" -ErrorAction Stop |
        Where-Object {
            $_.CommandLine -match 'forgeclientuserdev' -or
            $_.CommandLine -match 'servermod_skills' -or
            $_.CommandLine -match 'net\.minecraftforge'
        } | ForEach-Object { $_.ProcessId })
} catch {
    $targetIds = @()
}

if (-not $targetIds -or $targetIds.Count -eq 0) {
    $mcProcs = Get-Process -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowTitle -like "*Minecraft*" -or ($_.ProcessName -match '^java' -and $_.MainWindowTitle -ne "") }
    if (-not $mcProcs) {
        Write-Host "No running Minecraft Forge client process found."
        exit 0
    }
    foreach ($p in $mcProcs) {
        Write-Host "Closing Minecraft process PID $($p.Id) ($($p.MainWindowTitle))..."
        $p.CloseMainWindow() | Out-Null
        Start-Sleep -Seconds 2
        if (-not $p.HasExited) {
            Stop-Process -Id $p.Id -Force
        }
    }
    Write-Host "Minecraft closed."
    exit 0
}

foreach ($pidVal in $targetIds) {
    Write-Host "Stopping Minecraft/Gradle client PID $pidVal..."
    $p = Get-Process -Id $pidVal -ErrorAction SilentlyContinue
    if ($p -and $p.MainWindowHandle -ne [IntPtr]::Zero) {
        $p.CloseMainWindow() | Out-Null
        Start-Sleep -Seconds 2
    }
    if (Get-Process -Id $pidVal -ErrorAction SilentlyContinue) {
        Stop-Process -Id $pidVal -Force
    }
}

Write-Host "All Minecraft client processes stopped."
