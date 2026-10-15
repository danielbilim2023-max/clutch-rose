param(
    [Parameter(Mandatory=$true)][int]$ProcessId,
    [ValidateSet('Capture','Click','Move','Key','Close')][string]$Action = 'Capture',
    [int]$X = 0,
    [int]$Y = 0,
    [int]$Key = 0,
    [string]$OutputPath
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
Add-Type @'
using System;
using System.Runtime.InteropServices;
public static class ClutchUiWindow {
    [StructLayout(LayoutKind.Sequential)] public struct Rect { public int Left, Top, Right, Bottom; }
    [StructLayout(LayoutKind.Sequential)] public struct Point { public int X, Y; }
    [DllImport("user32.dll")] public static extern bool GetClientRect(IntPtr window, out Rect rect);
    [DllImport("user32.dll")] public static extern bool ClientToScreen(IntPtr window, ref Point point);
    [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr window);
    [DllImport("user32.dll")] public static extern bool SetCursorPos(int x, int y);
    [DllImport("user32.dll")] public static extern void mouse_event(uint flags, uint x, uint y, uint data, UIntPtr extra);
    [DllImport("user32.dll")] public static extern void keybd_event(byte key, byte scan, uint flags, UIntPtr extra);
    [DllImport("user32.dll")] public static extern bool PostMessage(IntPtr window, uint message, IntPtr wparam, IntPtr lparam);
    [DllImport("user32.dll")] public static extern bool SetProcessDPIAware();
}
'@
[ClutchUiWindow]::SetProcessDPIAware() | Out-Null
$targetProcess = Get-Process -Id $ProcessId
if ($targetProcess.ProcessName -notmatch '^javaw?$' -or $targetProcess.MainWindowTitle -notmatch 'Minecraft|Clutch') {
    throw 'Target must be the explicitly selected Minecraft Java window.'
}
$window = $targetProcess.MainWindowHandle
$rect = New-Object ClutchUiWindow+Rect
$origin = New-Object ClutchUiWindow+Point
[ClutchUiWindow]::GetClientRect($window, [ref]$rect) | Out-Null
[ClutchUiWindow]::ClientToScreen($window, [ref]$origin) | Out-Null
$width = $rect.Right - $rect.Left
$height = $rect.Bottom - $rect.Top
if ($Action -eq 'Capture') {
    [ClutchUiWindow]::SetForegroundWindow($window) | Out-Null
    Start-Sleep -Milliseconds 250
    if (!$OutputPath) { throw 'Capture needs an explicit output path.' }
    $destination = [IO.Path]::GetFullPath($OutputPath)
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
    $bitmap = New-Object Drawing.Bitmap $width,$height
    $graphics = [Drawing.Graphics]::FromImage($bitmap)
    try {
        $graphics.CopyFromScreen($origin.X, $origin.Y, 0, 0, $bitmap.Size)
        $bitmap.Save($destination, [Drawing.Imaging.ImageFormat]::Png)
    } finally { $graphics.Dispose(); $bitmap.Dispose() }
    Write-Output "$width x $height -> $destination"
} elseif ($Action -eq 'Move' -or $Action -eq 'Click') {
    if ($X -lt 0 -or $Y -lt 0 -or $X -ge $width -or $Y -ge $height) { throw 'Coordinates outside Minecraft.' }
    [ClutchUiWindow]::SetForegroundWindow($window) | Out-Null
    [ClutchUiWindow]::SetCursorPos($origin.X + $X, $origin.Y + $Y) | Out-Null
    if ($Action -eq 'Click') {
        Start-Sleep -Milliseconds 120
        [ClutchUiWindow]::mouse_event(2,0,0,0,[UIntPtr]::Zero)
        [ClutchUiWindow]::mouse_event(4,0,0,0,[UIntPtr]::Zero)
    }
} elseif ($Action -eq 'Key') {
    [ClutchUiWindow]::SetForegroundWindow($window) | Out-Null
    [ClutchUiWindow]::keybd_event([byte]$Key,0,0,[UIntPtr]::Zero)
    Start-Sleep -Milliseconds 80
    [ClutchUiWindow]::keybd_event([byte]$Key,0,2,[UIntPtr]::Zero)
} elseif ($Action -eq 'Close') {
    [ClutchUiWindow]::PostMessage($window,16,[IntPtr]::Zero,[IntPtr]::Zero) | Out-Null
}
