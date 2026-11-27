# Builds a renamed Moon Client jar and decompiled source tree from the subagent mappings.
$ErrorActionPreference = 'Stop'
$base = Split-Path -Parent $PSScriptRoot
$jar = 'C:\Users\user\AppData\Roaming\.minecraft\moon\installs\4.1.0-0ea928f529b5\client.jar'
$jdk = 'C:\Program Files\Java\jdk-27\bin'
$vf = 'C:\Users\user\.gradle\caches\modules-2\files-2.1\org.vineflower\vineflower\1.12.0\85570609a0a5941a7d2918b6260b209de810f66f\vineflower-1.12.0.jar'
$asmRoot = 'C:\Users\user\.gradle\caches\modules-2\files-2.1\org.ow2.asm'
$jars = @()
foreach ($m in @('asm','asm-tree','asm-commons','asm-analysis','asm-util')) {
    $jars += (Get-ChildItem "$asmRoot\$m\9.10.1" -Recurse -File -Filter '*.jar' | Select-Object -First 1 -ExpandProperty FullName)
}

python -I (Join-Path $PSScriptRoot 'merge_maps.py')
python -I (Join-Path $PSScriptRoot 'merge_members.py') --methods
python -I (Join-Path $PSScriptRoot 'fix_overrides.py')
python -I (Join-Path $PSScriptRoot 'expand_members.py')
python -I (Join-Path $PSScriptRoot 'fix_overrides.py') (Join-Path $base 'members-expanded.txt') (Join-Path $base 'members-expanded.txt')
$mapping = Join-Path $base 'mapping-merged.json'
$members = Join-Path $base 'members-expanded.txt'
$renamedJar = Join-Path $base 'client-renamed.jar'
$classpath = (($jars + (Join-Path $PSScriptRoot 'classes')) -join ';')
if (Test-Path $members) {
    & "$jdk\java.exe" -cp $classpath RemapMoon $jar $mapping $renamedJar $members
} else {
    & "$jdk\java.exe" -cp $classpath RemapMoon $jar $mapping $renamedJar
}
if ($LASTEXITCODE -ne 0) { throw 'RemapMoon failed' }

$srcOut = Join-Path $base 'src-renamed'
if (Test-Path $srcOut) { Remove-Item -LiteralPath $srcOut -Recurse -Force }
New-Item -ItemType Directory -Force $srcOut | Out-Null
& "$jdk\java.exe" -Xmx4G -jar $vf --folder --skip-extra-files --thread-count=10 --decompile-preview=true $renamedJar $srcOut *> (Join-Path $base 'vineflower-renamed.log')
if ($LASTEXITCODE -ne 0) { throw 'Vineflower failed' }
Write-Host "Renamed jar: $renamedJar"
Write-Host "Renamed source: $srcOut"
