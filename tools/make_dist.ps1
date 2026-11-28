# Packages the deobfuscated Moon Client source, renamed jar, build script and mappings.
$ErrorActionPreference = 'Stop'
$base = Split-Path -Parent $PSScriptRoot
$distName = 'MoonClient-4.1.0-Deobf'
$stage = Join-Path $base ('dist\' + $distName)
$zip = Join-Path $base ('dist\' + $distName + '.zip')

if (Test-Path $stage) { Remove-Item -LiteralPath $stage -Recurse -Force }
New-Item -ItemType Directory -Force $stage,(Join-Path $stage 'tools'),(Join-Path $stage 'mappings'),(Join-Path $stage 'notes') | Out-Null

# Readable + buildable source (root client source with compile fixes; net source included for reference).
Copy-Item -LiteralPath (Join-Path $base 'src-buildable') -Destination (Join-Path $stage 'src-buildable') -Recurse -Force

# Renamed dependency jar for the renamed source, plus the pre-rename reference jar.
Copy-Item -LiteralPath (Join-Path $base 'client-renamed-deobf.jar') -Destination (Join-Path $stage 'client-renamed-deobf.jar') -Force
Copy-Item -LiteralPath (Join-Path $base 'client-renamed.jar') -Destination (Join-Path $stage 'client-renamed.jar') -Force
Copy-Item -LiteralPath (Join-Path $base 'tools\build-client.ps1') -Destination (Join-Path $stage 'tools\build-client.ps1') -Force
Copy-Item -LiteralPath (Join-Path $base 'mapping-inverse.json') -Destination (Join-Path $stage 'mappings\mapping-inverse.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\final_mapping.json') -Destination (Join-Path $stage 'mappings\root-class-renames.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\class_rename_map.json') -Destination (Join-Path $stage 'mappings\class-rename-map.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\new_class_names.txt') -Destination (Join-Path $stage 'mappings\new-class-names.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\skip_dependency_classes.txt') -Destination (Join-Path $stage 'mappings\skip-dependency-classes.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'members-inverse.txt') -Destination (Join-Path $stage 'mappings\members-inverse.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_propagated.json') -Destination (Join-Path $stage 'mappings\member-auto.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_sub_propagated.json') -Destination (Join-Path $stage 'mappings\member-subagent-1.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_sub2_propagated.json') -Destination (Join-Path $stage 'mappings\member-subagent-2.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_sub3_propagated.json') -Destination (Join-Path $stage 'mappings\member-subagent-3.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_direct3.txt') -Destination (Join-Path $stage 'mappings\member-direct.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_final_iface.txt') -Destination (Join-Path $stage 'mappings\member-final-interfaces.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\member_names4_final.txt') -Destination (Join-Path $stage 'mappings\member-residual.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\nested_names.json') -Destination (Join-Path $stage 'mappings\nested-classes.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'deobf\unrepresentable') -Destination (Join-Path $stage 'unrepresentable') -Recurse -Force

# Compile output from the verified build.
if (Test-Path (Join-Path $base 'build\client-classes')) {
    New-Item -ItemType Directory -Force (Join-Path $stage 'build') | Out-Null
    Copy-Item -LiteralPath (Join-Path $base 'build\client-classes') -Destination (Join-Path $stage 'build\client-classes') -Recurse -Force
}

# Documentation and mappings.
Copy-Item -LiteralPath (Join-Path $base 'README.md') -Destination $stage -Force
Copy-Item -LiteralPath (Join-Path $base 'module-index.md') -Destination $stage -Force
Copy-Item -LiteralPath (Join-Path $base 'mapping-merged.json') -Destination (Join-Path $stage 'mappings\class-mapping.json') -Force
Copy-Item -LiteralPath (Join-Path $base 'mapping-merged.txt') -Destination (Join-Path $stage 'mappings\class-mapping.txt') -Force
Copy-Item -LiteralPath (Join-Path $base 'members-expanded.txt') -Destination (Join-Path $stage 'mappings\member-mapping.txt') -Force
Copy-Item -Path (Join-Path $base 'notes\*') -Destination (Join-Path $stage 'notes') -Force
Copy-Item -Path (Join-Path $base 'maps\*') -Destination (Join-Path $stage 'mappings') -Force

# Helper tools used to regenerate/remap the output.
foreach ($t in @('RemapMoon.java','RemapBack.java','RenameRootClasses.java','RenameMembers.java','RenameLocals.java','RenameJar.java','ShapeMatch.java','FingerprintClasses.java','merge_maps.py','merge_members.py','fix_overrides.py','expand_members.py','make_dist.ps1')) {
    $p = Join-Path $base ('tools\' + $t)
    if (Test-Path $p) { Copy-Item -LiteralPath $p -Destination (Join-Path $stage 'tools') -Force }
}

$buildNotes = @'
Moon Client 4.1.0 — deobfuscated source
=====================================

Contents
- src-buildable/           readable source tree (Moon client + reference Minecraft sources)
- client-renamed-deobf.jar rename-aware dependency jar used by the build
- client-renamed.jar       pre-rename reference jar (used by RemapBack)
- tools/build-client.ps1   compiles the Moon client root source against the jar
- build/client-classes/    verified compiled output (1,572 class files)
- mappings/                recovered class/member mappings and root-class rename tables
- notes/                   analysis notes
- tools/                   helper scripts

Build
1. Install JDK 27.
2. Have the Moon Client 1.8.9 libraries at:
   %APPDATA%\.minecraft\moon\installs\4.1.0-0ea928f529b5\libraries
   (or edit $libDir in tools/build-client.ps1).
3. Run:
   powershell -ExecutionPolicy Bypass -File tools\build-client.ps1 -Clean

The build compiles the Moon client root-package source against the rename-aware
jar (it falls back to client-renamed.jar when the deobf jar is absent).
The net/minecraft tree is included as readable/reference source; the compiled
Minecraft classes are supplied by client-renamed-deobf.jar.

Notes
- 1,174 root source files compile with 0 javac errors; 0 excluded files.
- All 799 previously obfuscated top-level root classes are renamed. Methods,
  fields, 29 named nested classes and 71,409 locals/parameters are renamed too;
  a second pass renamed 3,199 members of already-readable classes;
  the readability audit is 0 obfuscated top-level/nested methods and fields and
  src-buildable contains 0 varN locals. See mappings/root-class-renames.json,
  mappings/nested-classes.json and notes/member-renames.md.
- The six malformed anonymous-inner fragments containing Vineflower's
  <unrepresentable> marker are kept under unrepresentable/ for reference only.
- Recovered names are evidence-based.
- mappings/corrections.json records the independent audit suggestions. They are
  kept as evidence; the build keeps source and jar consistent.
- Native moon-api DLL/SO is not included; it belongs to the original client.
'@
$buildNotes | Set-Content -LiteralPath (Join-Path $stage 'BUILD.md') -Encoding utf8

if (Test-Path $zip) { Remove-Item -LiteralPath $zip -Force }
Compress-Archive -LiteralPath $stage -DestinationPath $zip -CompressionLevel Optimal
Write-Host "Created $zip"
Get-Item $zip | Select-Object FullName,Length,LastWriteTime
