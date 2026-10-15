# Reproducible NASA Image Library wallpaper import. Assets are real source photos,
# constrained to 6K so they remain useful on 4K/ultrawide displays without 16K VRAM costs.
param([int]$MaxEdge = 6144, [long]$JpegQuality = 96)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$projectRoot = Split-Path (Split-Path $PSScriptRoot -Parent) -Parent
$mediaRoot = Join-Path $projectRoot 'src/main/resources/assets/client/ui/media'
$taskTemp = Join-Path ([System.IO.Path]::GetTempPath()) 'clutch-ui-media'
New-Item -ItemType Directory -Force $taskTemp, (Join-Path $mediaRoot 'backgrounds'), (Join-Path $mediaRoot 'thumbnails') | Out-Null
$photos = @(
    @{id='carina'; nasa='carina_nebula'; title='Cosmic Cliffs'; credit='NASA / ESA / CSA / STScI'},
    @{id='milky_way'; nasa='PIA12348'; title='Milky Way'; credit='NASA / JPL-Caltech / ESA / CXC / STScI'},
    @{id='orion'; nasa='PIA14106'; title='Orion'; credit='NASA / JPL-Caltech'},
    @{id='andromeda'; nasa='PIA04921'; title='Andromeda'; credit='NASA / JPL / Caltech'},
    @{id='jupiter'; nasa='PIA21984'; title='Jovian Clouds'; credit='Kevin M. Gill (CC BY 4.0) / NASA / JPL-Caltech / SwRI / MSSS'; licenseUrl='https://creativecommons.org/licenses/by/4.0/'},
    @{id='moon'; nasa='jsc2011e118360'; title='Lunar Horizon'; credit='NASA / Apollo 15'},
    @{id='saturn'; nasa='PIA06193'; title='Saturn'; credit='NASA / JPL / Space Science Institute'},
    @{id='aurora'; nasa='iss058e005282'; title='Aurora'; credit='NASA'},
    @{id='dunes'; nasa='PIA19962'; title='Scandia Dunes'; credit='NASA / JPL-Caltech / University of Arizona'},
    @{id='winds'; nasa='PIA21934'; title='Martian Winds'; credit='NASA / JPL-Caltech / University of Arizona'},
    @{id='earth'; nasa='GSFC_20171208_Archive_e001386'; title='Blue Marble'; credit='NASA / NOAA / Suomi NPP'},
    @{id='bubble'; nasa='GSFC_20171208_Archive_e000383'; title='Bubble Nebula'; credit='NASA / ESA / Hubble Heritage Team (STScI/AURA)'},
    @{id='lagoon'; nasa='GSFC_20171208_Archive_e001955'; title='Lagoon'; credit='NASA / ESA / STScI'},
    @{id='deep_field'; nasa='PIA12110'; title='Deep Field'; credit='NASA / ESA / S. Beckwith (STScI) / HUDF Team'}
)
$codec = [System.Drawing.Imaging.ImageCodecInfo]::GetImageEncoders() | Where-Object MimeType -EQ 'image/jpeg'
$catalog = @()
foreach ($photo in $photos) {
    $meta = Invoke-RestMethod ('https://images-api.nasa.gov/asset/' + $photo.nasa)
    $source = @($meta.collection.items | Where-Object href -Match '~orig\.(jpg|png)$')[0].href -replace '^http:', 'https:'
    if (-not $source) { throw ('No original JPG/PNG for ' + $photo.nasa) }
    $ext = [System.IO.Path]::GetExtension($source)
    $original = Join-Path $taskTemp ($photo.id + $ext)
    if (-not (Test-Path -LiteralPath $original)) { Invoke-WebRequest -Uri $source -OutFile $original }
    $image = [System.Drawing.Image]::FromFile($original)
    try {
        $scale = [Math]::Min(1.0, $MaxEdge / [double][Math]::Max($image.Width, $image.Height))
        $width = [int][Math]::Round($image.Width * $scale)
        $height = [int][Math]::Round($image.Height * $scale)
        foreach ($thumb in @($false, $true)) {
            $ratio = if ($thumb) { [Math]::Min(1.0, 480.0 / [Math]::Max($width, $height)) } else { 1.0 }
            $w = [int][Math]::Round($width * $ratio)
            $h = [int][Math]::Round($height * $ratio)
            $bitmap = New-Object System.Drawing.Bitmap($w, $h)
            $graphics = [System.Drawing.Graphics]::FromImage($bitmap)
            try {
                $graphics.CompositingQuality = [System.Drawing.Drawing2D.CompositingQuality]::HighQuality
                $graphics.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
                $graphics.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
                $graphics.DrawImage($image, 0, 0, $w, $h)
                $parameters = New-Object System.Drawing.Imaging.EncoderParameters(1)
                $quality = if ($thumb) { [long]86 } else { $JpegQuality }
                $parameters.Param[0] = New-Object System.Drawing.Imaging.EncoderParameter([System.Drawing.Imaging.Encoder]::Quality, $quality)
                $folder = if ($thumb) { 'thumbnails' } else { 'backgrounds' }
                $extension = if ($thumb) { '.png' } else { '.jpg' }
                $outPath = Join-Path (Join-Path $mediaRoot $folder) ($photo.id + $extension)
                if ($thumb) { $bitmap.Save($outPath, [System.Drawing.Imaging.ImageFormat]::Png) }
                else { $bitmap.Save($outPath, $codec, $parameters) }
                $parameters.Dispose()
            } finally { $graphics.Dispose(); $bitmap.Dispose() }
        }
        $outPath = Join-Path (Join-Path $mediaRoot 'backgrounds') ($photo.id + '.jpg')
        $license = if ($photo.licenseUrl) { $photo.licenseUrl } else { 'https://www.nasa.gov/nasa-brand-center/images-and-media/' }
        $entry = [ordered]@{id=$photo.id; title=$photo.title; credit=$photo.credit; licenseUrl=$license; nasaId=$photo.nasa; sourceUrl=$source; width=$width; height=$height; bytes=(Get-Item -LiteralPath $outPath).Length; sha256=(Get-FileHash -LiteralPath $outPath -Algorithm SHA256).Hash.ToLowerInvariant()}
        $catalog += $entry
        Write-Output ($photo.id + ': ' + $width + 'x' + $height + ' / ' + $entry.bytes + ' bytes')
    } finally { $image.Dispose() }
}
Get-ChildItem -LiteralPath (Join-Path $mediaRoot 'thumbnails') -Filter '*.jpg' | Remove-Item -Force
$manifest = $catalog | ConvertTo-Json -Depth 6
[System.IO.File]::WriteAllText((Join-Path $mediaRoot 'catalog.json'), $manifest, (New-Object System.Text.UTF8Encoding($false)))
$total = ($catalog | ForEach-Object { $_['bytes'] } | Measure-Object -Sum).Sum
Write-Output ('Wallpaper total: ' + $total + ' bytes (' + [Math]::Round($total / 1MB, 2) + ' MiB)')
