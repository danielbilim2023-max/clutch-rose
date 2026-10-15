/** Validate generated icon content and atlas/Java enum agreement. */
import fs from 'node:fs/promises';
import path from 'node:path';
import { createRequire } from 'node:module';
import { fileURLToPath } from 'node:url';
const require = createRequire(path.resolve(process.argv[2], 'package.json'));
const { PNG } = require('pngjs');
const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const output = path.join(root, 'src/main/resources/assets/client/gui/icons');
const manifest = JSON.parse(await fs.readFile(path.join(output, 'manifest.json'), 'utf8'));
const atlas = PNG.sync.read(await fs.readFile(path.join(output, 'atlas.png')));
const still = PNG.sync.read(await fs.readFile(path.join(output, 'still.png')));
const java = await fs.readFile(path.join(root, 'src/main/java/dev/clutch/ui/icon/GuiIcons.java'), 'utf8');
const names = java.match(/public enum Icon\s*\{([^}]+)\}/)[1].split(',').map(value => value.trim());
function check(value, message) { if (!value) throw new Error(message); }
check(JSON.stringify(names) === JSON.stringify(manifest.icons.map(icon => icon.name)), 'Java icon order differs from atlas');
check(atlas.width === manifest.width && atlas.height === manifest.height, 'Atlas size differs from manifest');
const { tile, frames } = manifest;
check(manifest.icons.every(icon => icon.motion === 'palette'),
  'Every icon must use the exact Themes icon motion choreography');
let count = 0;
for (const icon of manifest.icons) {
  let changed = false;
  for (let f = 0; f < frames; f++) {
    let coverage = 0;
    for (let y = 0; y < tile; y++) for (let x = 0; x < tile; x++) {
      const i = ((icon.row * tile + y) * atlas.width + f * tile + x) * 4;
      const first = ((icon.row * tile + y) * atlas.width + x) * 4;
      const alpha = atlas.data[i + 3];
      if (alpha) {
        coverage++;
        check(x >= 2 && x < tile - 2 && y >= 2 && y < tile - 2, `${icon.name} frame ${f} touches atlas tile edge`);
        check(atlas.data[i] === 255 && atlas.data[i + 1] === 255 && atlas.data[i + 2] === 255, `${icon.name} contains a nonwhite visible pixel`);
      }
      if (f > 0 && alpha !== atlas.data[first + 3]) changed = true;
      if (f === frames - 1) check(alpha === atlas.data[first + 3], `${icon.name} animation does not settle to original pose`);
      if (f === 0) {
        const s = ((Math.floor(icon.row / 8) * tile + y) * still.width + icon.row % 8 * tile + x) * 4;
        check(alpha === still.data[s + 3], `${icon.name} fallback does not match idle animation`);
      }
    }
    check(coverage > 50, `${icon.name} frame ${f} is blank`);
    count++;
  }
  check(changed, `${icon.name} has no animated pixels`);
  const gif = await fs.readFile(path.join(output, 'animated', `${icon.name.toLowerCase()}.gif`));
  check(gif.subarray(0, 6).toString() === 'GIF89a', `${icon.name} GIF header invalid`);
}
console.log(`Passed: ${manifest.icons.length} icons / ${count} frames; shared Themes motion, enum order, tintability, padding, animation seam, nonblank frames, static fallbacks, GIF headers.`);
