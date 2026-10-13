# Download official Inter 4.1 and msdf-atlas-gen 1.4 releases to TEMP first.
# The generated atlases use the existing Clutch MTSDF renderer; no HUD font changes.
$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path (Split-Path $PSScriptRoot -Parent) -Parent
$taskTemp = Join-Path ([System.IO.Path]::GetTempPath()) 'clutch-ui-media'
$generator = Join-Path $taskTemp 'msdf/msdf-atlas-gen/msdf-atlas-gen.exe'
$fonts = Join-Path $taskTemp 'inter/extras/ttf'
$outDir = Join-Path $projectRoot 'src/main/resources/assets/client/fonts'
$menuFonts = Join-Path $projectRoot 'src/main/resources/assets/client/font'
$chars = '[0x20,0x7e],[0xa0,0xff],[0x400,0x4ff],0x2022,0x2026,0x2014,0x2013,0x2715,0x2190,0x2191,0x2192,0x2193,0x2212,0xfffd'
foreach ($font in @(@{name='inter_regular';file='Inter-Regular.ttf'},@{name='inter_semibold';file='Inter-SemiBold.ttf'})) {
    $source = Join-Path $fonts $font.file
    Copy-Item -LiteralPath $source -Destination (Join-Path $menuFonts ($font.name + '.ttf')) -Force
    & $generator -font $source -chars $chars -type mtsdf -size 64 -pxrange 12 -square4 -yorigin bottom -nokerning -threads 4 -imageout (Join-Path $outDir ($font.name+'.png')) -json (Join-Path $outDir ($font.name+'.json'))
    if ($LASTEXITCODE -ne 0) { throw ('Atlas generation failed for ' + $font.name) }
}
Copy-Item -LiteralPath (Join-Path $taskTemp 'inter/LICENSE.txt') -Destination (Join-Path $projectRoot 'src/main/resources/assets/client/ui/media/fonts/OFL.txt') -Force
