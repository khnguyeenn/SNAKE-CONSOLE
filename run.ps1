$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
& chcp 65001 > $null
$sourceRoot = 'src\main\java\vn\edu\epu\snake'
$sourceFiles = @(
    "$sourceRoot\Direction.java",
    "$sourceRoot\GameState.java",
    "$sourceRoot\ConsoleInput.java",
    "$sourceRoot\ConsoleRenderer.java",
    "$sourceRoot\ScoreBoard.java",
    "$sourceRoot\SnakeGame.java"
)
New-Item -ItemType Directory -Force -Path 'out' | Out-Null
& javac --release 17 -encoding UTF-8 -d out $sourceFiles
if ($LASTEXITCODE -ne 0) { Write-Host 'Compilation failed. Read the errors above.'; Read-Host 'Press Enter to close'; exit $LASTEXITCODE }

# Java's standard Console input is line-buffered on Windows. This small bridge
# reads each physical key immediately and forwards a command line to the game.
$java = (Get-Command java.exe -ErrorAction Stop).Source
$startInfo = [System.Diagnostics.ProcessStartInfo]::new()
$startInfo.FileName = $java
$startInfo.Arguments = '-Dfile.encoding=UTF-8 -cp out vn.edu.epu.snake.SnakeGame'
$startInfo.WorkingDirectory = $PSScriptRoot
$startInfo.UseShellExecute = $false
$startInfo.RedirectStandardInput = $true
$startInfo.RedirectStandardOutput = $false
$startInfo.RedirectStandardError = $false
$startInfo.CreateNoWindow = $false
# Enable Windows virtual-terminal processing so Java can redraw in place without cls flicker.
if (-not ('SnakeConsole.Native' -as [type])) {
    Add-Type -TypeDefinition @"
using System;
using System.Runtime.InteropServices;
namespace SnakeConsole {
    public static class Native {
        [DllImport("kernel32.dll", SetLastError=true)] public static extern IntPtr GetStdHandle(int id);
        [DllImport("kernel32.dll", SetLastError=true)] public static extern bool GetConsoleMode(IntPtr handle, out uint mode);
        [DllImport("kernel32.dll", SetLastError=true)] public static extern bool SetConsoleMode(IntPtr handle, uint mode);
    }
}
"@
}
$consoleHandle = [SnakeConsole.Native]::GetStdHandle(-11)
[uint32]$consoleMode = 0
if ([SnakeConsole.Native]::GetConsoleMode($consoleHandle, [ref]$consoleMode)) {
    if (-not [SnakeConsole.Native]::SetConsoleMode($consoleHandle, ($consoleMode -bor 4))) {
        throw 'Khong the bat che do ve ANSI cua Console.'
    }
} else {
    throw 'Khong truy cap duoc Console de bat che do ve ANSI.'
}
$game = [System.Diagnostics.Process]::Start($startInfo)
$keyCommands = @{
    W = 'W'; UpArrow = 'W'
    A = 'A'; LeftArrow = 'A'
    S = 'S'; DownArrow = 'S'
    D = 'D'; RightArrow = 'D'
    Q = 'Q'; Y = 'Y'; N = 'N'
}

try {
    while (-not $game.HasExited) {
        $hasKey = $false
        try {
            $hasKey = [Console]::KeyAvailable
        }
        catch {
            Write-Host "`nKhong doc duoc ban phim truc tiep. Hay chay run.bat trong Windows Terminal hoac cua so Console thong thuong."
            break
        }
        if (-not $hasKey) {
            Start-Sleep -Milliseconds 10
            continue
        }

        $key = [Console]::ReadKey($true).Key.ToString()

        if ($keyCommands.ContainsKey($key)) {
            $command = $keyCommands[$key]
            $game.StandardInput.WriteLine($command)
            $game.StandardInput.Flush()
        }
    }
}
finally {
    if (-not $game.HasExited) {
        $game.StandardInput.Close()
        $game.WaitForExit()
    }
    $exitCode = $game.ExitCode
    $game.Dispose()
}

exit $exitCode
