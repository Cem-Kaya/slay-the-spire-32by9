$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$artifactName = "Cem32by9CompatibilityMod"
$srcDir = Join-Path $root "src\\main\\java"
$resDir = Join-Path $root "src\\main\\resources"
$buildDir = Join-Path $root "build"
$classesDir = Join-Path $buildDir "classes"
$distDir = Join-Path $root "dist"
$manifestPath = Join-Path $buildDir "MANIFEST.MF"
$jarPath = Join-Path $distDir "$artifactName.jar"

$gameJar = Join-Path (Split-Path $root -Parent) "desktop-1.0.jar"
$mtsJar = Join-Path $root "deps\\ModTheSpire\\ModTheSpire.jar"

$requiredFiles = @($gameJar, $mtsJar)
foreach ($file in $requiredFiles) {
    if (-not (Test-Path $file)) {
        throw "Missing required dependency: $file"
    }
}

if (Test-Path $classesDir) {
    Remove-Item -Recurse -Force $classesDir
}
New-Item -ItemType Directory -Force -Path $classesDir, $distDir | Out-Null
Get-ChildItem -Path $distDir -Filter *.jar -ErrorAction SilentlyContinue | Remove-Item -Force

$sources = Get-ChildItem -Path $srcDir -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
if (-not $sources) {
    throw "No Java source files found under $srcDir"
}

$classpath = @($gameJar, $mtsJar) -join ";"

& javac --release 8 -cp $classpath -d $classesDir $sources
if ($LASTEXITCODE -ne 0) {
    throw "javac failed with exit code $LASTEXITCODE"
}

if (Test-Path $resDir) {
    Copy-Item -Path (Join-Path $resDir "*") -Destination $classesDir -Recurse -Force
}

@"
Manifest-Version: 1.0
Created-By: 32 by 9 Compatibility Mod build.ps1

"@ | Set-Content -Encoding ASCII $manifestPath

Push-Location $classesDir
try {
    & jar cfm $jarPath $manifestPath .
    if ($LASTEXITCODE -ne 0) {
        throw "jar failed with exit code $LASTEXITCODE"
    }
} finally {
    Pop-Location
}

Write-Host "Built $jarPath"
