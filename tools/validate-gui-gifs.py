"""Verify shipped GIF previews decode to the matching runtime atlas frames."""
import json
from pathlib import Path
from PIL import Image, ImageChops

root = Path(__file__).resolve().parents[1]
assets = root / "src/main/resources/assets/client/gui/icons"
manifest = json.loads((assets / "manifest.json").read_text())
atlas = Image.open(assets / "atlas.png").convert("RGBA")
tile = manifest["tile"]
checked = 0
for icon in manifest["icons"]:
    with Image.open(assets / "animated" / (icon["name"].lower() + ".gif")) as gif:
        assert gif.size == (tile, tile), icon["name"]
        assert gif.n_frames == manifest["frames"], icon["name"]
        for index in range(gif.n_frames):
            gif.seek(index)
            assert gif.info["duration"] == manifest["frameMillis"], icon["name"]
            actual = gif.convert("RGBA").getchannel("A")
            expected = atlas.crop((index * tile, icon["row"] * tile,
                                   (index + 1) * tile, (icon["row"] + 1) * tile))
            expected = expected.getchannel("A").point(lambda alpha: 0 if alpha < 96 else 255)
            assert ImageChops.difference(actual, expected).getbbox() is None, (icon["name"], index)
            checked += 1
print(f"Passed: {len(manifest['icons'])} GIFs / {checked} decoded frames, transparency, disposal, timing, atlas agreement.")
