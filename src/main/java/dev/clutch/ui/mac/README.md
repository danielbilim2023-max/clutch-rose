# macOS desktop UI — inactive, self-contained

**Status: DISABLED.** The macOS-style launcher (desktop, glass screens, widgets,
wallpapers, sounds) is fully present in this folder but not wired into the client.
The vanilla Minecraft title screen and all vanilla screens render normally.

Everything here compiles on its own. **No file outside this folder references it
any more** — verified by grep for `dev.clutch.ui.mac` across `src/main/java`.

---

## Delete it (one command, clean)

```
rmdir /s /q src\main\java\dev\clutch\ui\mac
```

Then delete the four commented lines marked `MAC-UI` in
`src/main/java/dev/clutch/mixin/GameRenderMixin.java`
(search for `MAC-UI`) and rebuild. Nothing else needs touching.

That is the whole removal: one folder plus one commented block.

---

## What is in the folder

| Group | Files |
|---|---|
| Core engine | `MacCanvas`, `MacPaths`, `MacGlyphs`, `MacStyle`, `MacType`, `MacAnim`, `MacMotion`, `MacNoise`, `MacGlassKit`, `MacChart`, `MacIcons8`(removed) |
| Desktop | `MacDesktop`, `MacDesktopScreen`, `MacItem`, `MacBackdrop`, `MacWallpaper`, `MacWindow`, `MacCursor`, `MacSound`, `MacSoundBank`, `MacInput` |
| Widgets | `MacClock`, `MacMusic`, `MacLaunchPanel`, `MacNotifications`, `MacDrawer`, `MacLaunchpad`, `MacContextMenu`, `MacNowPlaying`, `MacIcons`, `MacApp`, `MacLog` |
| Screens | `MacGlassScreen`, `MacVanillaWrapper`, `MacPauseScreen`, `MacDeathScreen`, `MacProgressScreen`, `MacSettings`, `MacModules`, `MacServers`, `MacSpotlight`, `MacGalleryScreen`, `MacAboutScreen`, `MacDiagnosticsScreen`, `MacShortcutSheet`, `MacNotificationCentre`, `MacScreen`, `MacScreens`, `MacDesktopWidgets`(removed) |
| Mixin | `MacScreenSwapMixin` (moved here so it dies with the folder; **not** registered in `clutch.mixins.json`) |

## Re-enable it (3 edits)

1. `src/main/resources/clutch.mixins.json` → add to `"client"`:
   `"dev.clutch.ui.mac.MacScreenSwapMixin"` — note the package changed when the
   mixin moved, so the mixin config `package` entry (`dev.clutch.mixin`) no longer
   covers it; use the fully-qualified name.
2. `src/main/java/dev/clutch/mixin/GameRenderMixin.java` → uncomment the four
   `MAC-UI` lines inside `afterGuiRender` (they draw any `MacRenderable` screen
   through the immediate glass engine).
3. Re-create a title-screen hook that swaps `TitleScreen` for
   `MacDesktopScreen` (the previous one, `MenuTitleMixin`, was deleted). It only
   needs: harvest the vanilla `ButtonWidget`s into a `MacDesktop.Content`, then
   `client.setScreen(new MacDesktopScreen(content))` from the render phase.

## Shared code that is NOT in this folder (leave it in place)

These were improved while building the macOS UI and are used by the rest of the
client, so they are intentionally outside the folder:

- `utils/render/vr.java` — `glassFull(...)`, the full-parameter liquid-glass draw.
- `utils/render/shader/nu.java` — glass shader: tint mix no longer capped at 42%,
  rim Fresnel softened.
- `utils/misc/GuiAudio.java` — sample-name regex now accepts `ui/` (this fixed
  every `ui/*` sound being silently rejected client-wide).
- `utils/misc/Tq.java` — `Tq.ui(name, volume, pitch)` public tone API.
- `ui/media/MenuMedia.java` — 23-wallpaper catalogue (9 new landscape photos),
  landscape default, edge overscan.
- `resources/assets/client/sound/ui/mac_*.wav` — 24 synthesised system tones
  (delete these too if you remove the folder; nothing else plays them).
