$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$artifactName = "Cem32by9CompatibilityMod"
$jarPath = Join-Path $root "dist\\$artifactName.jar"
$workshopDir = Join-Path $root "workshop"
$contentDir = Join-Path $workshopDir "content"
$workshopJar = Join-Path $contentDir "$artifactName.jar"
$templateJar = Join-Path (Split-Path $root -Parent) "mod-uploader.jar"

if (-not (Test-Path $jarPath)) {
    throw "Build output not found: $jarPath. Run .\\build.ps1 first."
}

New-Item -ItemType Directory -Force -Path $contentDir | Out-Null
Get-ChildItem -Path $contentDir -Filter *.jar -ErrorAction SilentlyContinue | Remove-Item -Force
Copy-Item -Force $jarPath $workshopJar

if (-not (Test-Path (Join-Path $workshopDir "image.jpg")) -and (Test-Path $templateJar)) {
    Push-Location $workshopDir
    try {
        & jar xf $templateJar image.jpg
    } finally {
        Pop-Location
    }
}

Write-Host "Staged Workshop content at $workshopJar"
