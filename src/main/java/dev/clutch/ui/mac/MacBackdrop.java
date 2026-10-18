package dev.clutch.ui.mac;

import dev.clutch.ui.media.MenuMedia;
import dev.clutch.ui.menu.MenuPreferences;
import dev.clutch.ui.menu.MenuSkyRenderer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Desktop wallpaper layer.
 *
 * <p>The wallpaper is drawn through Clutch's immediate engine so the glass
 * pass can blur the live framebuffer; {@code MacDesktop} captures the blur
 * right after this layer, then paints the scrim over everything so the whole
 * desktop is darkened consistently. Ambient motion adds a slow Ken Burns drift
 * with pointer parallax.</p>
 */
@Environment(EnvType.CLIENT)
public final class MacBackdrop {
    private static boolean wallpaperMode;
    private static MacWallpaper.Mode procedural;

    private MacBackdrop() {}

    /** Draws only the wallpaper. The scrim is applied later. */
    public static void render(DrawContext ctx, int width, int height, float pointerX, float pointerY) {
        if (procedural != null) {
            wallpaperMode = false;
            MacWallpaper.draw(ctx, procedural, width, height, 1.0F);
            return;
        }
        wallpaperMode = false;
        boolean sky = MenuPreferences.shaderSky() && MenuSkyRenderer.render(width, height);
        if (!sky) {
            wallpaperMode = true;
            MenuMedia.drawCoverImmediate(width, height, 1.0F, pointerX, pointerY);
        }
    }

    /** Switches to a procedural animated wallpaper ({@code null} = photographs). */
    public static void setProcedural(MacWallpaper.Mode mode) {
        procedural = mode;
    }

    public static MacWallpaper.Mode procedural() {
        return procedural;
    }

    /** Cycles through the procedural wallpaper modes. */
    public static void cycleProcedural() {
        procedural = MacWallpaper.byIndex(MacWallpaper.indexOf(procedural) + 1);
    }

    /** Cycles within the current family (photos list or procedural modes). */
    public static void cycleWithinFamily(boolean forward) {
        if (procedural != null) {
            procedural = MacWallpaper.byIndex(MacWallpaper.indexOf(procedural) + (forward ? 1 : -1));
        } else {
            select(index() + (forward ? 1 : -1));
        }
    }

    public static String currentTitle() {
        return procedural != null ? procedural.title() : title();
    }

    public static boolean wallpaperMode() {
        return wallpaperMode;
    }

    public static void cycle() {
        MenuMedia.cycle();
    }

    public static String title() {
        return MenuMedia.selected().title();
    }

    public static String credit() {
        return MenuMedia.selected().credit();
    }

    public static String sourceUrl() {
        return MenuMedia.selected().sourceUrl();
    }

    public static int index() {
        return MenuMedia.selectedIndex();
    }

    public static int count() {
        return MenuMedia.wallpapers().size();
    }

    public static void select(int index) {
        MenuMedia.setSelected(index);
    }
}
