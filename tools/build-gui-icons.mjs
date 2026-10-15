/**
 * Reproducible Tabler hover icon pipeline. Runtime uses one atlas, rather than
 * decoding GIFs or allocating a GPU texture for every animation frame.
 *
 * npm install --prefix <temporary-tool-dir> @resvg/resvg-js@2.6.2 pngjs@7.0.0 gifenc@1.0.3
 * node tools/build-gui-icons.mjs <temporary-tool-dir>/node_modules
 */
import fs from 'node:fs/promises';
import path from 'node:path';
import { createRequire } from 'node:module';
import { fileURLToPath } from 'node:url';

const require = createRequire(path.resolve(process.argv[2], 'package.json'));
const { Resvg } = require('@resvg/resvg-js');
const { PNG } = require('pngjs');
const { GIFEncoder } = require('gifenc');
const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const output = path.join(root, 'src/main/resources/assets/client/gui/icons');
const revision = 'v3.49.0';
const sharedMotion = 'palette';
const tile = 64, frames = 32, frameMillis = 30;
// Keep this order identical to GuiIcons.Icon. Four pieces of outer padding on
// every tile protect bilinear filtering from adjacent animation frames.
const icons = [
  ['COMBAT', 'swords'],
  ['MOVEMENT', 'run'],
  ['DONUT', 'circle-dashed'],
  ['PLAYER', 'user'],
  ['RENDER', 'eye'],
  ['MISC', 'cubes'],
  ['OPTIMIZATION', 'bolt'],
  ['SETTINGS', 'settings'],
  ['CONFIGS', 'folder'],
  ['THEMES', 'palette'],
  ['KEYBINDS', 'keyboard'],
  ['SEARCH', 'search'],
  ['CLOSE', 'x'],
  ['CHEVRON_LEFT', 'chevron-left'],
  ['CHEVRON_RIGHT', 'chevron-right'],
  ['CHEVRON_DOWN', 'chevron-down'],
  ['PLUS', 'plus'],
  ['CHECK', 'check'],
  ['TRASH', 'trash'],
  ['EDIT', 'pencil'],
  ['SAVE', 'device-floppy'],
  ['DOWNLOAD', 'download'],
  ['UPLOAD', 'upload'],
  ['WORLD', 'world'],
  ['SERVERS', 'server'],
  ['REALMS', 'planet'],
  ['LANGUAGE', 'language'],
  ['ACCESSIBILITY', 'accessible'],
  ['LOGOUT', 'logout'],
  ['REFRESH', 'refresh'],
  ['INFO', 'info-circle'],
  ['PLAY', 'player-play'],
  ['HOME', 'home'],
  ['SOUND', 'volume'],
  ['MUTE', 'volume-off'],
  ['LOCK', 'lock'],
  ['LINK', 'external-link'],
  ['COPY', 'copy'],
  ['GRID', 'layout-grid'],
  ['LIST', 'layout-list'],
  ['STAR', 'star'],
  ['MINUS', 'minus']
];

await fs.mkdir(path.join(output, 'source'), { recursive: true });
await fs.mkdir(path.join(output, 'animated'), { recursive: true });
const atlas = new PNG({ width: tile * frames, height: tile * icons.length });
const still = new PNG({ width: tile * 8, height: tile * Math.ceil(icons.length / 8) });

async function download(url) {
  const response = await fetch(url);
  if (!response.ok) throw new Error(`${response.status} downloading ${url}`);
  return response.text();
}

function animatedSvg(source, motion, f) {
  const t = f / (frames - 1);
  const clamp = value => Math.max(0, Math.min(1, value));
  const smooth = value => { const x = clamp(value); return x * x * (3 - 2 * x); };
  const bump = (center, width) => {
    const x = Math.max(0, 1 - Math.abs(t - center) / width);
    return x * x * (3 - 2 * x);
  };
  const travel = (from, to) => smooth((t - from) / (to - from)) * (1 - smooth((t - to) / 0.11));
  const phase = smooth(t / 0.74);
  const attack = bump(0.31, 0.2);
  const rebound = bump(0.53, 0.2);
  let dx = 0, dy = 0, angle = 0, sx = 1, sy = 1;
  let behind = '', front = '';
  const mark = (path, opacity, width = 0.9) =>
    `<path d="${path}" opacity="${clamp(opacity).toFixed(3)}" stroke-width="${width}"/>`;
  const dot = (cx, cy, radius, opacity) =>
    `<circle cx="${cx}" cy="${cy}" r="${radius}" opacity="${clamp(opacity).toFixed(3)}" fill="#ffffff" stroke="none"/>`;
  switch (motion) {
    case 'clash':
      dx = 1.0 * attack - 0.4 * rebound; angle = -14 * attack + 5 * rebound; sx += 0.07 * attack;
      behind = mark('M6 19L18 7', travel(0.15, 0.46), 1.15) + dot(18, 7, 1.5, bump(0.39, 0.1));
      front = mark('M17 4v3m-1.5-1.5h3m-9 12v2.5m-1.25-1.25h2.5', bump(0.39, 0.12));
      break;
    case 'stride':
      dx = 0.6 * Math.sin(2 * Math.PI * t) * Math.sin(Math.PI * t); dy = -0.9 * Math.abs(Math.sin(2 * Math.PI * t));
      angle = -5 * Math.sin(2 * Math.PI * t); behind = dot(5, 20, 0.8, bump(0.38, 0.13)) + dot(3, 18, 0.65, bump(0.48, 0.13));
      break;
    case 'orbit':
      angle = 360 * phase; front = dot(21, 6, 1.15, Math.sin(Math.PI * clamp(t / 0.74))); break;
    case 'breathe':
      sy += 0.09 * Math.sin(Math.PI * phase); sx += 0.035 * Math.sin(Math.PI * phase); dy = -0.45 * Math.sin(Math.PI * phase);
      behind = `<circle cx="12" cy="12" r="9" opacity="${(0.35 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.7"/>`;
      break;
    case 'focus':
      sx += 0.1 * attack; angle = -3 * attack; behind = mark('M5 8V5h3M16 5h3v3M19 16v3h-3M8 19H5v-3', attack);
      front = mark(`M${7 + 8 * phase} 8v8`, 0.65 * Math.sin(Math.PI * phase), 0.75); break;
    case 'assemble':
      sy += 0.12 * attack; sx += 0.07 * attack; dy = -0.8 * attack + 0.55 * rebound; angle = 5 * attack - 2 * rebound;
      behind = dot(5, 7, 1, bump(0.24, 0.13)) + dot(19, 17, 1, bump(0.36, 0.13)) + dot(7, 20, 0.75, bump(0.48, 0.13));
      break;
    case 'surge':
      dy = -1.5 * attack + 0.35 * rebound; sx += 0.12 * attack; sy += 0.08 * attack; angle = -8 * attack;
      behind = mark('M5 17l3-2 1.3 2 3-6 1.5 2 4-5', travel(0.16, 0.47), 1.1);
      front = dot(19, 6, 1, bump(0.4, 0.12)) + dot(5, 10, 0.7, bump(0.34, 0.12)); break;
    case 'gear': angle = -28 * Math.sin(Math.PI * phase); front = dot(12, 12, 1.1, bump(0.72, 0.15)); break;
    case 'unfold':
      dy = 0.45 * attack; sy += 0.08 * attack; angle = -4 * attack;
      front = `<path d="M8 9h9v9H8z" opacity="${(0.8 * travel(0.14, 0.47)).toFixed(3)}" fill="none" stroke-width="0.85"/>`;
      break;
    case 'palette':
      angle = 11 * Math.sin(2 * Math.PI * phase); sx += 0.04 * attack;
      front = dot(19, 6, 1.15, bump(0.36, 0.15)) + dot(5, 19, 0.8, bump(0.49, 0.13)); break;
    case 'keytap':
      sy -= 0.09 * attack; dy = 0.65 * attack; front = mark('M16 8v2.5', attack, 1.15) + dot(16, 6.5, 0.7, attack); break;
    case 'scan':
      sx += 0.06 * attack; angle = -4 * attack;
      front = mark(`M${6 + phase * 10} 8l2 2`, 0.85 * Math.sin(Math.PI * phase), 0.75) + mark('M17 17l3 3', attack, 1.3); break;
    case 'dismiss':
      dx = 1.1 * attack; angle = 9 * attack; sx -= 0.1 * attack; sy -= 0.1 * attack;
      front = mark('M5 5l14 14M19 5L5 19', 0.55 * attack, 0.7); break;
    case 'nudge-left': dx = -1.1 * attack; angle = -4 * attack; break;
    case 'nudge-right': dx = 1.1 * attack; angle = 4 * attack; break;
    case 'nudge-down': dy = 1.1 * attack; angle = 4 * attack; break;
    case 'add':
      sx += 0.1 * attack; sy += 0.1 * attack;
      front = `<circle cx="12" cy="12" r="${(5 + 4 * phase).toFixed(2)}" opacity="${(0.72 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.75"/>`;
      break;
    case 'confirm':
      sx += 0.08 * attack; angle = -5 * attack; front = dot(19, 6, 1.1, bump(0.43, 0.12)); break;
    case 'erase':
      angle = 10 * attack - 6 * rebound; dx = 0.5 * attack;
      front = mark('M7 7l-2-2m12 2 2-2M8 18l-1 2m9-2 1 2', attack, 0.85); break;
    case 'write':
      dx = 0.8 * Math.sin(4 * Math.PI * t) * Math.sin(Math.PI * t); dy = 0.65 * attack; angle = -14 * attack;
      front = mark(`M5 20q${5 + 6 * phase} -${2 + 3 * phase} 14 -${1 + 3 * phase}`, 0.85 * Math.sin(Math.PI * phase), 0.8); break;
    case 'save':
      sy -= 0.07 * attack; dy = 0.5 * attack;
      front = mark(`M${5 + 12 * phase} 6v3`, 0.9 * Math.sin(Math.PI * phase), 0.8); break;
    case 'download':
      dy = 1.05 * attack - 0.3 * rebound; front = mark('M5 20h14', 0.7 * bump(0.5, 0.2), 0.85); break;
    case 'upload':
      dy = -1.05 * attack + 0.3 * rebound;
      front = mark('M5 6h14', 0.65 * bump(0.44, 0.16), 0.85) + dot(18, 6, 0.8, bump(0.36, 0.12)); break;
    case 'globe':
      sx = 0.34 + 0.66 * Math.abs(Math.cos(Math.PI * phase));
      front = `<ellipse cx="12" cy="12" rx="${(7.4 + 1.2 * Math.sin(Math.PI * phase)).toFixed(2)}" ry="9" opacity="${(0.8 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.65"/>`;
      break;
    case 'server':
      dy = -0.3 * attack; front = dot(17, 8, 0.8, bump(0.25, 0.11)) + dot(17, 12, 0.8, bump(0.38, 0.11)) + dot(17, 16, 0.8, bump(0.51, 0.11));
      break;
    case 'planet':
      angle = -10 * attack + 360 * phase;
      front = dot(20, 9, 0.95, Math.sin(Math.PI * phase)); break;
    case 'language':
      dy = -0.55 * attack + 0.35 * rebound; sx += 0.04 * attack;
      front = mark('M7 20h10', 0.75 * bump(0.46, 0.17), 0.75); break;
    case 'access':
      angle = -6 * Math.sin(Math.PI * phase); sx += 0.07 * attack;
      front = mark('M4 8l-1.5-1.5m17 1.5L21 6.5M12 3V1.5', bump(0.38, 0.16)); break;
    case 'logout':
      dx = 1.1 * attack - 0.3 * rebound;
      behind = mark('M4 12h7m-2.5-2.5L11 12l-2.5 2.5', travel(0.14, 0.42), 0.8); break;
    case 'refresh': angle = -360 * phase; break;
    case 'notice':
      sx += 0.07 * attack; sy += 0.07 * attack;
      front = `<circle cx="12" cy="12" r="${(4.5 + 4 * phase).toFixed(2)}" opacity="${(0.7 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.75"/>`;
      break;
    case 'play': dx = 1.1 * attack; sx += 0.05 * attack; break;
    case 'home':
      dy = -0.75 * attack + 0.25 * rebound; sy += 0.045 * attack;
      front = mark('M18 4v3m-1.5-1.5h3', bump(0.38, 0.15), 0.8); break;
    case 'sound':
      front = `<path d="M18 9q${(3 + phase).toFixed(2)} 3 0 6" opacity="${(0.95 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.8"/>`;
      break;
    case 'mute': angle = -8 * attack; front = mark('M17 7l4 4m0-4-4 4', bump(0.38, 0.14), 0.8); break;
    case 'lock':
      dy = 0.7 * attack; sy -= 0.06 * attack;
      front = `<circle cx="12" cy="13" r="${(2 + 1.2 * attack).toFixed(2)}" opacity="${(0.8 * attack).toFixed(3)}" fill="none" stroke-width="0.7"/>`;
      break;
    case 'link':
      angle = -8 * attack + 5 * rebound; dx = 0.45 * Math.sin(2 * Math.PI * phase);
      front = dot(19, 6, 0.9, bump(0.4, 0.13)); break;
    case 'copy':
      dx = -0.7 * attack; dy = -0.35 * attack;
      behind = `<path d="M6 8V5h8l4 4v9h-3" opacity="${(0.72 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.8"/>`;
      break;
    case 'grid':
      angle = -3 * attack; sx += 0.035 * attack;
      front = `<rect x="${(4 + 8 * phase).toFixed(2)}" y="${(4 + 8 * phase).toFixed(2)}" width="4" height="4" rx="0.8" opacity="${(0.78 * Math.sin(Math.PI * phase)).toFixed(3)}" fill="none" stroke-width="0.75"/>`;
      break;
    case 'list':
      front = mark(`M9 ${7 + 4 * phase}h9`, 0.95 * Math.sin(Math.PI * phase), 0.85); break;
    case 'star':
      angle = 22 * attack - 7 * rebound; sx += 0.08 * attack; sy += 0.08 * attack;
      front = mark('M12 2v3m-1.5-1.5h3M21 12h-2', bump(0.39, 0.14)); break;
    case 'minus': sx += 0.12 * attack; sy -= 0.04 * attack; break;
    default: throw new Error(`Unknown motion ${motion}`);
  }
  const inner = source.replace(/^[\s\S]*?<svg\b[^>]*>/, '').replace(/<\/svg>[\s\S]*$/, '')
    .replace(/currentColor/g, '#ffffff');
  return `<svg xmlns="http://www.w3.org/2000/svg" width="${tile}" height="${tile}" viewBox="-2 -2 28 28" fill="none" stroke="#ffffff" stroke-width="1.65" stroke-linecap="round" stroke-linejoin="round">${behind}<g transform="translate(${12 + dx} ${12 + dy}) rotate(${angle}) scale(${sx} ${sy}) translate(-12 -12)">${inner}</g>${front}</svg>`;
}

// Limit concurrent remote requests to keep the build reproducible and polite.
const sources = new Map();
for (let offset = 0; offset < icons.length; offset += 6) {
  await Promise.all(icons.slice(offset, offset + 6).map(async ([name, slug]) => {
    if (slug === 'cubes') {
      const raster = PNG.sync.read(await fs.readFile(path.join(output, 'source', 'cubes.png')));
      for (let i = 0; i < raster.data.length; i += 4) {
        const alpha = raster.data[i + 3];
        raster.data[i] = raster.data[i + 1] = raster.data[i + 2] = 255;
        if (alpha === 0) raster.data[i] = raster.data[i + 1] = raster.data[i + 2] = 0;
      }
      const data = PNG.sync.write(raster).toString('base64');
      sources.set(name, `<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><image x="3" y="3" width="18" height="18" preserveAspectRatio="none" href="data:image/png;base64,${data}"/></svg>`);
      return;
    }
    const url = `https://raw.githubusercontent.com/tabler/tabler-icons/${revision}/icons/outline/${slug}.svg`;
    let source;
    try { source = await fs.readFile(path.join(output, 'source', `${slug}.svg`), 'utf8'); }
    catch { source = await download(url); }
    if (!source.includes('<svg') || !source.includes('viewBox="0 0 24 24"')) throw new Error(`Invalid source ${slug}`);
    await fs.writeFile(path.join(output, 'source', `${slug}.svg`), source);
    sources.set(name, source);
  }));
}

for (const [row, [name, slug]] of icons.entries()) {
  const gif = GIFEncoder();
  for (let f = 0; f < frames; f++) {
    const image = PNG.sync.read(new Resvg(animatedSvg(sources.get(name), sharedMotion, f)).render().asPng());
    PNG.bitblt(image, atlas, 0, 0, tile, tile, f * tile, row * tile);
    if (f === 0) PNG.bitblt(image, still, 0, 0, tile, tile, row % 8 * tile, Math.floor(row / 8) * tile);
    // The atlas retains full alpha antialiasing. GIF is an export/preview format;
    // transparent preview edges use GIF's standard one-bit transparency.
    const indexed = new Uint8Array(tile * tile);
    for (let i = 0; i < indexed.length; i++) indexed[i] = image.data[i * 4 + 3] < 96 ? 0 : 1;
    gif.writeFrame(indexed, tile, tile, { palette: [[0, 0, 0], [255, 255, 255]],
      delay: frameMillis, transparent: true, transparentIndex: 0, dispose: 2 });
  }
  gif.finish();
  await fs.writeFile(path.join(output, 'animated', `${name.toLowerCase()}.gif`), gif.bytes());
  console.log(`Rendered ${name} (${slug}, shared ${sharedMotion} motion)`);
}
await fs.writeFile(path.join(output, 'atlas.png'), PNG.sync.write(atlas));
await fs.writeFile(path.join(output, 'still.png'), PNG.sync.write(still));
await fs.writeFile(path.join(output, 'manifest.json'), JSON.stringify({
  library: 'Tabler Icons', revision, license: 'MIT', animationStyle: 'shared-theme-icon-motion-v1',
  customSources: { MISC: 'user-supplied cubes.png' }, tile, frames, frameMillis,
  width: atlas.width, height: atlas.height, icons: icons.map(([name, slug], row) => ({ name, slug, motion: sharedMotion, row }))
}, null, 2) + '\n');
const license = await download(`https://raw.githubusercontent.com/tabler/tabler-icons/${revision}/LICENSE`);
await fs.writeFile(path.join(output, 'LICENSE-Tabler.txt'), license);
console.log(`Atlas: ${atlas.width} x ${atlas.height}; ${icons.length} icons, ${icons.length * frames} frames.`);
