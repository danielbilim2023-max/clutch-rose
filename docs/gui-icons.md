# Animated GUI icons

The ClickGUI and Minecraft menu controls share forty-two icons from the MIT-licensed
[Tabler Icons v3.49.0](https://github.com/tabler/tabler-icons/releases/tag/v3.49.0).
Downloaded, unmodified SVG sources and the upstream license are bundled in
`assets/client/gui/icons/source` and `LICENSE-Tabler.txt` respectively.

The artwork has been animated specifically for Clutch. Each icon has a 32-frame
hover sequence, generated at 64 pixels. Motion varies by purpose: search focuses,
navigation arrows move in their direction, the keyboard depresses, folders lift,
the optimization bolt pulses, and refresh turns. The animation eases back to its
original pose and leaves a short resting interval between loops. Every icon uses
the same white outline treatment, tinted with the active interface theme during
rendering. HUD icon resources and drawing are unchanged.

`animated/*.gif` are transparent GIF versions of these animations. The runtime
uses the matching full-alpha PNG atlas instead of GIF: every frame remains
antialiased, no GIF decompression takes place during interaction, and all forty-two
animations share one GPU texture. A small static sheet supplies the same icons
while the main sheet is being decoded asynchronously. There is one decoder
thread, a bounded one-task queue, an 8 MiB compressed-resource limit, and strict
atlas dimension checks. Resource reload and shutdown close stale images and
textures. The native CPU image is released after successful GPU upload. The GPU
atlas occupies about 21 MiB at its 2048 by 2688 RGBA dimensions.

Call `GuiIcons.initialize()` during client initialization. Keep a `GuiIcons.Motion`
per interactive control and use either `draw(...)` for Clutch's immediate GUI
pass or `draw(DrawContext, ...)` for Minecraft's extraction-based menus. The
`animations` argument honors reduced-motion preferences. `drawStill` is available
for decorative icons. Hover exit completes the current animation rather than
snapping immediately to the first frame.

Regenerate from the pinned upstream source using `tools/build-gui-icons.mjs`.
Its temporary development dependencies are resvg-js 2.6.2 (MPL-2.0), pngjs 7.0.0
(MIT), and gifenc 1.0.3 (MIT); they are build tools and are not bundled in Clutch.
The JSON manifest records the source slug, animation, row, timing, and dimensions.
