param(
    [string]$ModRoot = "C:\Users\admin\antigravity\servermod_skills\mod",
    [string]$OutputPath = ""
)

$ErrorActionPreference = "Stop"

$screenshotsDir = Join-Path $ModRoot "servermod_skills\run\screenshots"
if (-not (Test-Path $screenshotsDir)) {
    New-Item -ItemType Directory -Path $screenshotsDir -Force | Out-Null
}

if ([string]::IsNullOrWhiteSpace($OutputPath)) {
    $stamp = (Get-Date).ToString("yyyyMMdd_HHmmss")
    $OutputPath = Join-Path $screenshotsDir "verify_$stamp.png"
}

Add-Type -AssemblyName System.Drawing
Add-Type @"
using System;
using System.Runtime.InteropServices;

public class WinCapture {
    [StructLayout(LayoutKind.Sequential)]
    public struct RECT {
        public int Left;
        public int Top;
        public int Right;
        public int Bottom;
    }

    [DllImport("user32.dll")]
    public static extern bool GetWindowRect(IntPtr hWnd, out RECT lpRect);

    [DllImport("user32.dll")]
    public static extern bool PrintWindow(IntPtr hWnd, IntPtr hdcBlt, uint nFlags);

    [DllImport("user32.dll")]
    public static extern bool IsIconic(IntPtr hWnd);

    [DllImport("user32.dll")]
    public static extern bool ShowWindow(IntPtr hWnd, int nCmdShow);

    [DllImport("user32.dll")]
    public static extern bool SetForegroundWindow(IntPtr hWnd);

    public delegate bool EnumWindowsProc(IntPtr hWnd, IntPtr lParam);

    [DllImport("user32.dll")]
    public static extern bool EnumWindows(EnumWindowsProc lpEnumFunc, IntPtr lParam);

    [DllImport("user32.dll")]
    public static extern bool IsWindowVisible(IntPtr hWnd);

    [DllImport("user32.dll", CharSet = CharSet.Unicode)]
    public static extern int GetWindowText(IntPtr hWnd, System.Text.StringBuilder text, int count);

    [DllImport("user32.dll")]
    public static extern uint GetWindowThreadProcessId(IntPtr hWnd, out uint lpdwProcessId);
}
"@

$mcProc = Get-Process | Where-Object {
    $_.MainWindowHandle -ne [IntPtr]::Zero -and
    ($_.MainWindowTitle -like "*Minecraft*" -or ($_.ProcessName -match '^java' -and $_.MainWindowTitle -ne ""))
} | Select-Object -First 1

$hwnd = [IntPtr]::Zero
$winTitle = ""
if ($mcProc) {
    $hwnd = $mcProc.MainWindowHandle
    $winTitle = $mcProc.MainWindowTitle
} else {
    $foundHwnd = [IntPtr]::Zero
    $foundTitle = ""
    [WinCapture+EnumWindowsProc]$cb = {
        param([IntPtr]$h, [IntPtr]$lp)
        if (-not [WinCapture]::IsWindowVisible($h)) { return $true }
        $sb = New-Object System.Text.StringBuilder 256
        [void][WinCapture]::GetWindowText($h, $sb, $sb.Capacity)
        $t = $sb.ToString()
        if ($t -like "*Minecraft*") {
            $script:foundHwnd = $h
            $script:foundTitle = $t
            return $false
        }
        return $true
    }
    [void][WinCapture]::EnumWindows($cb, [IntPtr]::Zero)
    $hwnd = $foundHwnd
    $winTitle = $foundTitle
}

if ($hwnd -eq [IntPtr]::Zero) {
    Write-Host "INFO: No visible Minecraft window handle accessible from this session (use verify_showcase.ps1 for automated in-world framebuffer PNGs)."
    $recent = Get-ChildItem -Path $screenshotsDir -Filter "*.png" -Recurse -File -ErrorAction SilentlyContinue |
        Sort-Object LastWriteTime -Descending | Select-Object -First 10
    if ($recent) {
        Write-Host "Existing recent screenshots in ${screenshotsDir}:"
        $recent | Select-Object FullName, LastWriteTime, Length | Format-Table -AutoSize | Out-String | Write-Host
    }
    exit 0
}
if ([WinCapture]::IsIconic($hwnd)) {
    [WinCapture]::ShowWindow($hwnd, 9) | Out-Null
    Start-Sleep -Milliseconds 300
}

$rect = New-Object WinCapture+RECT
[WinCapture]::GetWindowRect($hwnd, [ref]$rect) | Out-Null
$width = $rect.Right - $rect.Left
$height = $rect.Bottom - $rect.Top

if ($width -le 0 -or $height -le 0) {
    throw "Invalid Minecraft window bounds: ${width}x${height}"
}

$bmp = New-Object System.Drawing.Bitmap($width, $height, [System.Drawing.Imaging.PixelFormat]::Format32bppArgb)
$gfx = [System.Drawing.Graphics]::FromImage($bmp)
$hdc = $gfx.GetHdc()
# PW_RENDERFULLCONTENT = 2 captures hardware-accelerated / OpenGL DWM surfaces when possible
$ok = [WinCapture]::PrintWindow($hwnd, $hdc, 2)
$gfx.ReleaseHdc($hdc)

# Check if PrintWindow produced a non-black image; fallback to CopyFromScreen
$useScreenFallback = -not $ok
if ($ok) {
    $sample = $bmp.GetPixel([math]::Floor($width / 2), [math]::Floor($height / 2))
    if ($sample.R -eq 0 -and $sample.G -eq 0 -and $sample.B -eq 0) {
        $useScreenFallback = $true
    }
}

if ($useScreenFallback) {
    [WinCapture]::SetForegroundWindow($hwnd) | Out-Null
    Start-Sleep -Milliseconds 250
    $gfx.CopyFromScreen($rect.Left, $rect.Top, 0, 0, (New-Object System.Drawing.Size($width, $height)))
}

$gfx.Dispose()
$bmp.Save($OutputPath, [System.Drawing.Imaging.ImageFormat]::Png)
$bmp.Dispose()

Write-Host "Captured Minecraft window '$winTitle' (${width}x${height}) -> $OutputPath"

$recent = Get-ChildItem -Path $screenshotsDir -Filter "*.png" -File -ErrorAction SilentlyContinue |
    Sort-Object LastWriteTime -Descending | Select-Object -First 5
if ($recent) {
    Write-Host "`nRecent screenshots:"
    $recent | Select-Object FullName, LastWriteTime, Length | Format-Table -AutoSize | Out-String | Write-Host
}
