<#
.SYNOPSIS
    Compile the Moon Client 4.1.0 root client source (src-buildable) against
    client-renamed.jar + the Moon runtime libraries.

.DESCRIPTION
    Only the default-package root sources are compiled. The net/minecraft,
    org/lwjgl and paulscode source trees are intentionally NOT compiled: those
    classes are supplied by client-renamed.jar and the libraries.

    Files containing Vineflower's "<unrepresentable>" marker are skipped
    (anonymous-class limitation). They are listed by this script.

.PARAMETER OutDir
    Output directory for .class files. Default: <repo>/build/client-classes

.PARAMETER Clean
    Delete OutDir before compiling.

.EXAMPLE
    powershell -ExecutionPolicy Bypass -File tools\build-client.ps1
#>
[CmdletBinding()]
param(
    [string]$OutDir = "",
    [switch]$Clean,
    [string]$ClientJar = ""
)

$ErrorActionPreference = 'Stop'

$root        = Split-Path -Parent $PSScriptRoot
$srcDir      = Join-Path $root 'src-buildable'
if ([string]::IsNullOrWhiteSpace($ClientJar)) {
    $deobfJar = Join-Path $root 'client-renamed-deobf.jar'
    if (Test-Path $deobfJar) {
        $clientJar = $deobfJar
    } else {
        $clientJar = Join-Path $root 'client-renamed.jar'
    }
} else {
    $clientJar = $ClientJar
}
$libDir      = (Join-Path $env:APPDATA '.minecraft\moon\installs\4.1.0-0ea928f529b5\libraries')
$jdkBin      = 'C:\Program Files\Java\jdk-27\bin'
$javac       = Join-Path $jdkBin 'javac.exe'

if ([string]::IsNullOrWhiteSpace($OutDir)) {
    $OutDir = Join-Path $root 'build\client-classes'
}

foreach ($required in @($srcDir, $clientJar, $libDir, $javac)) {
    if (-not (Test-Path -LiteralPath $required)) {
        throw "Required path not found: $required"
    }
}

if ($Clean -and (Test-Path -LiteralPath $OutDir)) {
    Remove-Item -LiteralPath $OutDir -Recurse -Force
}
New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

$libs = Get-ChildItem -LiteralPath $libDir -Recurse -Filter *.jar -File |
        ForEach-Object { $_.FullName }

# The launcher libraries also contain native-only jars; having them on the
# compile classpath is harmless and keeps this script independent of OS.
$classpath = (@($clientJar) + @($libs)) -join ';'

$allRootSources = Get-ChildItem -LiteralPath $srcDir -Filter *.java -File
$excluded = New-Object System.Collections.Generic.List[string]
$sources  = New-Object System.Collections.Generic.List[string]

foreach ($file in $allRootSources) {
    $text = [System.IO.File]::ReadAllText($file.FullName)
    if ($text.Contains('<unrepresentable>')) {
        $excluded.Add($file.Name)
    } else {
        $sources.Add($file.FullName)
    }
}

if ($sources.Count -eq 0) {
    throw "No compilable root sources found in $srcDir"
}

# javac @argfiles are not recursive and treat backslashes as escapes, so the
# argument file is generated flat with forward slashes and no BOM.
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
$argFile   = Join-Path $OutDir 'javac-args.txt'

$lines = New-Object System.Collections.Generic.List[string]
$lines.Add('-proc:none')
$lines.Add('-Xmaxerrs')
$lines.Add('10000')
$lines.Add('-encoding')
$lines.Add('UTF-8')
$lines.Add('-cp')
$lines.Add(($classpath -replace '\\', '/'))
$lines.Add('-d')
$lines.Add(($OutDir -replace '\\', '/'))
foreach ($src in $sources) {
    $lines.Add(($src -replace '\\', '/'))
}

[System.IO.File]::WriteAllLines($argFile, $lines, $utf8NoBom)

Write-Host "Moon Client root source build"
Write-Host "  sources : $($sources.Count) (excluded $($excluded.Count) unrepresentable)"
Write-Host "  classpath: client-renamed.jar + $($libs.Count) library jars"
Write-Host "  output  : $OutDir"
Write-Host ""

if ($excluded.Count -gt 0) {
    Write-Host "Excluded (Vineflower <unrepresentable>):"
    foreach ($name in ($excluded | Sort-Object)) {
        Write-Host "  - $name"
    }
    Write-Host ""
}

& $javac "@$argFile"
$exitCode = $LASTEXITCODE

Write-Host ""
if ($exitCode -eq 0) {
    $classCount = (Get-ChildItem -LiteralPath $OutDir -Recurse -Filter *.class -File).Count
    Write-Host "BUILD OK: $classCount class files written to $OutDir"
} else {
    Write-Host "BUILD FAILED: javac exit code $exitCode"
}
exit $exitCode
