# GUI and shader sky update

The supplied Clutch PvP JAR was inspected for sky options and shader behavior. The update adds Nebula and Stratus while retaining the existing sky modes. Density, brightness, star visibility, twinkle, parallax, cloud hiding, celestial-body hiding and End rendering use the current Minecraft sky frame pass.

The Settings page now groups layout, motion, glass and interaction controls into cards. Text drawing, measurement and hit testing share the selected GUI font. Scrollbar tracks follow each page's list viewport. The keyboard page distinguishes left and right modifiers. Config directory listings are cached for one second and refreshed after changes.

Menu audio uses a dedicated worker, bounded event queue, bounded decoded-sample cache and at most six active clips. It drops stale feedback and releases audio lines after playback. The interface-sound toggle and volume apply to all menu feedback.

## Fonts and animation

The live font selector offers the bundled SF Pro and Aeonik atlases. Aeonik has one available weight and a smaller symbol set; standalone icon glyphs continue using their icon fonts. This does not change HUD fonts.

Additional font families researched in the official Google Fonts repository:

| Family | Available variants | Source |
| --- | --- | --- |
| Inter | Variable weight and optical size; upright and italic | [Inter](https://github.com/google/fonts/tree/main/ofl/inter) |
| Manrope | Variable weight, upright | [Manrope](https://github.com/google/fonts/tree/main/ofl/manrope) |
| IBM Plex Sans | Variable weight and width; upright and italic | [IBM Plex Sans](https://github.com/google/fonts/tree/main/ofl/ibmplexsans) |

All three sources declare the SIL Open Font License. These external families were researched, not bundled: the menu renders MTSDF atlases and the repository does not contain its atlas generator.

Navigation icons animate through code. No remote media or GIF decoding is used for these icons. The existing GIF utility decodes synchronously and allocates one texture per frame, so it was not connected to the navigation path.

## Validation

- Gradle build and diff whitespace checks passed.
- New sky vertex/fragment shaders compiled and linked in a hidden OpenGL context on the NVIDIA GeForce RTX 5060. The shader uniform block is 112 bytes, matching the Java upload buffer.
- Mixin targets were checked against Minecraft 1.21.11 and the generated refmap.
- All 22 menu audio samples decoded and converted to 48 kHz PCM. Pitch/volume checks covered 132 combinations, including zero-volume silence and frame alignment. No audio device was opened for this check.

Minecraft visual and interaction testing remains necessary before calling the client production-ready. Check all sky modes in the Overworld and End, Blur re-enabling at the same resolution, normal and spatial menu input, both GUI fonts at different scales, and actual sound output on the selected audio device.
