package dev.clutch.ui.mac;

import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

/**
 * The screen router that gives <em>every</em> Minecraft screen the macOS glass
 * treatment. Vanilla screens are wrapped by {@link MacVanillaWrapper} (their
 * controls re-rendered inside our frosted window with input mapped back), while
 * the important ones — the pause menu and the death screen — are replaced by
 * fully custom glass screens.
 *
 * <p>Screens we must not touch are left alone: our own, the title screen, mod
 * screens and the transient loading/connecting screens.</p>
 */
@Environment(EnvType.CLIENT)
public final class MacScreens {
    private MacScreens() {}

    private static boolean replacing;
    private static int replacedThisSession;

    /** Screens whose content is drawn in their own {@code render}. */
    private static boolean needsFullRender(Screen screen) {
        return screen instanceof HandledScreen
            || screen instanceof DisconnectedScreen
            || screen instanceof ChatScreen;
    }

    /** Transient progress screens: replacing them risks breaking connection flows. */
    private static boolean isTransient(String simple) {
        String name = simple.toLowerCase(Locale.ROOT);
        return name.contains("loading") || name.contains("progress") || name.contains("downloading")
            || name.contains("connect") || name.contains("receiving") || name.contains("dimension")
            || name.contains("splash") || name.contains("saving") || name.contains("datapack")
            || name.contains("resourcepackload")
            // Editors that hold widget state created in init(): swapping them out
            // would leave the vanilla instance half-removed if anything threw.
            || name.contains("addserver") || name.contains("directconnect");
    }

    /**
     * True for the main menu and anything derived from it. Checked by type (not
     * by class name) so modded/subclassed title screens are covered too — the
     * router must never wrap one, because {@code MenuTitleMixin} needs the
     * original {@code TitleScreen} instance to harvest its callbacks and swap in
     * the macOS desktop.
     */
    private static boolean isTitleLike(Screen screen) {
        for (Class<?> type = screen.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
            String name = type.getSimpleName();
            if (name.equals("TitleScreen") || name.endsWith("TitleScreen") || name.contains("MainMenu")) {
                return true;
            }
            if (type == net.minecraft.client.gui.screen.TitleScreen.class) return true;
        }
        return false;
    }

    /** True when this screen should be routed through our glass shell. */
    public static boolean shouldReplace(Screen screen) {
        if (screen == null || screen instanceof MacRenderable) return false;
        String className = screen.getClass().getName();
        if (!className.startsWith("net.minecraft.")) return false;
        String simple = screen.getClass().getSimpleName();
        if (simple.equals("SplashOverlayScreen")) return false;
        if (isTitleLike(screen)) return false;
        if (isTransient(simple)) return false;
        // Nothing to theme: wrapping an empty screen only adds risk.
        try {
            if (screen.children().isEmpty()) return false;
        } catch (Throwable error) { MacLog.once("MacScreens", error);
            return false;
        }
        return true;
    }

    /** Maps a vanilla screen onto our glass equivalent. */
    public static Screen route(Screen screen) {
        if (!shouldReplace(screen)) return screen;
        try {
            if (screen instanceof GameMenuScreen) {
                return new MacPauseScreen();
            }
            if (screen instanceof DeathScreen) {
                return new MacDeathScreen(null, false);
            }
            return new MacVanillaWrapper(screen).fullRender(needsFullRender(screen));
        } catch (Throwable error) {
            return screen;
        }
    }

    /** Called from the {@code setScreen} hook once vanilla has initialised the screen. */
    public static void afterScreenSet(MinecraftClient client, Screen screen) {
        if (replacing || client == null || screen == null) return;
        Screen routed = route(screen);
        if (routed == screen) return;
        replacing = true;
        boolean swapped = false;
        try {
            client.setScreen(routed);
            swapped = true;
            replacedThisSession++;
        } catch (Throwable error) { MacLog.once("MacScreens", error);
            // Keep the vanilla screen if anything goes wrong.
        } finally {
            replacing = false;
        }
        if (!swapped) {
            // The swap failed after the original had been removed, so make sure it
            // is usable again rather than rendering with null widgets.
            try {
                if (client.currentScreen == screen) {
                    screen.init(client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight());
                } else {
                    client.setScreen(screen);
                }
            } catch (Throwable error) { MacLog.once("MacScreens", error); }
        }
    }

    public static int replacedCount() {
        return replacedThisSession;
    }

    /** Opens our custom options hub inside the desktop's own screen stack. */
    public static Screen wrap(Screen screen) {
        return new MacVanillaWrapper(screen);
    }
}
