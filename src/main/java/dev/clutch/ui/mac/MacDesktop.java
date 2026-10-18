package dev.clutch.ui.mac;

import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.menu.MenuPreferences;
import dev.clutch.ui.menu.MenuTheme;
import dev.clutch.utils.misc.Oq;
import dev.clutch.utils.render.et;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.render.vs;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

/**
 * The macOS desktop: window chrome (traffic lights + centred title), wallpaper
 * with a vignette and a soft blur, the clock, the music widget, the unified
 * user tile and the navigable screens (Now Playing, Launchpad, Settings,
 * Modules, Servers, Control Center, context menu).
 */
@Environment(EnvType.CLIENT)
public final class MacDesktop {
    private static final MacDesktop INSTANCE = new MacDesktop();

    /** Launcher callbacks extracted from the vanilla title screen. */
    public static final class Content {
        public Runnable singleplayer;
        public Runnable multiplayer;
        public Runnable realms;
        public Runnable mods;
        public Runnable options;
        public Runnable quit;
        public Runnable appearance;
        public Runnable language;
        public Runnable accessibility;
        public Runnable credits;
        public String singleplayerLabel = "Play";
        public String multiplayerLabel = "Multiplayer";
        public String realmsLabel = "Realms";

        public boolean anyGame() {
            return singleplayer != null || multiplayer != null || realms != null;
        }
    }

    private final MacClock clock = new MacClock();
    private final MacNotifications notifications = new MacNotifications();
    private final MacMusic music = new MacMusic();
    private final MacLaunchPanel launch = new MacLaunchPanel();
    private final MacDrawer drawer = new MacDrawer();
    private final MacNowPlaying nowPlaying = new MacNowPlaying();
    private final MacLaunchpad launchpad = new MacLaunchpad();
    private final MacContextMenu contextMenu = new MacContextMenu();
    private final MacSettings settings = new MacSettings();
    private final MacModules modules = new MacModules();
    private final MacServers servers = new MacServers();

    private boolean initialized;
    private boolean renderFailed;
    private Content content;
    private Screen screen;

    private MacItem dragTarget;
    private double pressX;
    private double pressY;
    private boolean pressedMusic;
    private boolean draggingWindow;
    private boolean titleHover;
    private boolean pressDown;

    private boolean exiting;
    private Runnable exitAction;
    private long exitAt;
    private final MacMotion exitMotion = new MacMotion(0.0F);

    /** Fades the desktop out, then runs {@code action} (launch, quit, navigate). */
    private Runnable wrap(Runnable action) {
        if (action == null) return null;
        return () -> {
            if (exiting) return;
            exiting = true;
            exitAction = action;
            exitAt = System.nanoTime() + 200_000_000L;
            MacSound.launch();
        };
    }

    private final MacMotion titleFade = new MacMotion(1.0F);

    private MacDesktop() {
    }

    public static MacDesktop get() {
        return INSTANCE;
    }

    /** Desktop space is framebuffer pixels / 2 (same as the ClickGUI). */
    public static float spaceScale() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return 1.0F;
        int scaled = Math.max(1, client.getWindow().getScaledWidth());
        return (client.getWindow().getFramebufferWidth() * 0.5F) / scaled;
    }

    public static int spaceWidth() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return 0;
        return Math.max(1, Math.round(client.getWindow().getFramebufferWidth() * 0.5F));
    }

    public static int spaceHeight() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return 0;
        return Math.max(1, Math.round(client.getWindow().getFramebufferHeight() * 0.5F));
    }

    public void initialize(Content content, Screen screen) {
        this.content = content;
        this.screen = screen;
        if (content == null) return;

        // Every action that leaves the desktop fades the UI out first.
        content.singleplayer = wrap(content.singleplayer);
        content.multiplayer = wrap(content.multiplayer);
        content.realms = wrap(content.realms);
        content.mods = wrap(content.mods);
        content.options = wrap(content.options);
        content.quit = wrap(content.quit);
        content.appearance = wrap(content.appearance);
        content.language = wrap(content.language);
        content.accessibility = wrap(content.accessibility);
        content.credits = wrap(content.credits);
        exiting = false;
        exitMotion.jump(0.0F);

        MacApp primary = content.singleplayer != null
            ? new MacApp("Play", "Load a world", GuiIcons.Icon.PLAY, MacStyle.ACCENT, content.singleplayer, true)
            : content.multiplayer != null
                ? new MacApp("Play", "Join a server", GuiIcons.Icon.SERVERS, MacStyle.ACCENT, content.multiplayer, true)
                : null;
        MacApp secondary = content.singleplayer != null && content.multiplayer != null
            ? new MacApp("Multiplayer", "Join a server", GuiIcons.Icon.SERVERS, MacStyle.PURPLE, content.multiplayer, false)
            : content.realms != null && primary != null
                ? new MacApp(content.realmsLabel, "Realms", GuiIcons.Icon.REALMS, MacStyle.TEAL, content.realms, false)
                : null;
        launch.setActions(primary, secondary);
        launch.setOptions(buildLaunchOptions(content));
        launch.refresh();
        drawer.setAppearanceAction(content.appearance);
        drawer.reset();
        contextMenu.setEntries(buildContextMenu(content));
        launchpad.setEntries(buildLaunchpad(content));
        nowPlaying.bind(music, this::closeNowPlaying);
        launchpad.bind(this::closeLaunchpad,
            (width, height, mouseX, mouseY) -> MacBackdrop.render(null, (int) width, (int) height, mouseX, mouseY));
        music.setExpandAction(this::openNowPlaying);
        settings.bind(this::closeSettings);
        modules.bind(this::closeModules);
        servers.bind(this::closeServers);
        servers.setParent(screen);
        buildOptionsEntries();
        armReveals();
        initialized = true;
    }

    private List<MacLaunchPanel.Option> buildLaunchOptions(Content c) {
        List<MacLaunchPanel.Option> options = new ArrayList<>();
        options.add(new MacLaunchPanel.Option("Settings\u2026", this::openSettings));
        options.add(new MacLaunchPanel.Option("Modules\u2026", this::openModules));
        options.add(new MacLaunchPanel.Option("Servers\u2026", this::openServers));
        options.add(new MacLaunchPanel.Option("Wallpaper\u2026", this::openGallery));
        options.add(new MacLaunchPanel.Option("About\u2026", this::openAbout));
        options.add(new MacLaunchPanel.Option("Spotlight\u2026", this::openSpotlight));
        options.add(new MacLaunchPanel.Option("Shortcuts\u2026", this::openShortcuts));
        options.add(new MacLaunchPanel.Option("Diagnostics\u2026", this::openDiagnostics));
        options.add(new MacLaunchPanel.Option("Notifications\u2026", this::openNotificationCentre));
        if (c.appearance != null) options.add(new MacLaunchPanel.Option("Appearance\u2026", c.appearance));
        return options;
    }

    private void buildOptionsEntries() {
        // Retained for parity with the context menu construction below.
    }

    private void armReveals() {
        clock.armReveal(0);
        music.armReveal(1);
        launch.armReveal(2);
        notifications.armReveal(3);
        drawer.armReveal(4);
    }

    public void refreshProfile() {
        launch.refresh();
    }

    // --- Actions -------------------------------------------------------------

    private static void notify(String title, String body) {
        Oq.send(title + " \u2014 " + body, Oq.Qq.INFO);
    }

    private List<MacContextMenu.Entry> buildContextMenu(Content c) {
        List<MacContextMenu.Entry> entries = new ArrayList<>();
        entries.add(MacContextMenu.Entry.item("Settings\u2026", this::openSettings));
        entries.add(MacContextMenu.Entry.item("Modules\u2026", this::openModules));
        entries.add(MacContextMenu.Entry.item("Servers\u2026", this::openServers));
        entries.add(MacContextMenu.Entry.item("Wallpaper Gallery\u2026", this::openGallery));
        entries.add(MacContextMenu.Entry.item("About Clutch\u2026", this::openAbout));
        entries.add(MacContextMenu.Entry.item("Diagnostics\u2026", this::openDiagnostics));
        entries.add(MacContextMenu.Entry.item("Shortcuts\u2026", this::openShortcuts));
        entries.add(MacContextMenu.Entry.divider());
        entries.add(MacContextMenu.Entry.item("Next Wallpaper", "Procedural \u00B7 photo", () -> {
            MacBackdrop.cycleWithinFamily(true);
            notify("Wallpaper", MacBackdrop.currentTitle());
        }));
        entries.add(MacContextMenu.Entry.item("Previous Wallpaper", null, () -> {
            MacBackdrop.cycleWithinFamily(false);
            notify("Wallpaper", MacBackdrop.currentTitle());
        }));
        entries.add(MacContextMenu.Entry.item(
            MacBackdrop.procedural() == null ? "Procedural Wallpapers" : "Photographs", this::toggleWallpaperFamily));
        entries.add(MacContextMenu.Entry.item("Shuffle Wallpaper", () -> {
            MacBackdrop.cycle();
            notify("Wallpaper", MacBackdrop.title());
        }));
        entries.add(MacContextMenu.Entry.divider());
        if (c.appearance != null) entries.add(MacContextMenu.Entry.item("Appearance\u2026", "Preference", c.appearance));
        if (c.language != null) entries.add(MacContextMenu.Entry.item("Language\u2026", c.language));
        if (c.accessibility != null) entries.add(MacContextMenu.Entry.item("Accessibility\u2026", c.accessibility));
        if (c.mods != null) entries.add(MacContextMenu.Entry.item("Mods\u2026", c.mods));
        entries.add(MacContextMenu.Entry.divider());
        entries.add(MacContextMenu.Entry.item("Photo Credit", () -> notify("Photo", MacBackdrop.credit())));
        if (c.credits != null) entries.add(MacContextMenu.Entry.item("Credits", c.credits));
        if (c.quit != null) {
            entries.add(MacContextMenu.Entry.divider());
            entries.add(MacContextMenu.Entry.item("Quit Clutch", c.quit));
        }
        return entries;
    }

    /** Opens the wallpaper gallery as a real glass screen. */
    public void openGallery() {
        closeScreens();
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacGalleryScreen());
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }

    /** Opens the about sheet as a real glass screen. */
    public void openAbout() {
        closeScreens();
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacAboutScreen());
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }

    /** Opens the diagnostics dashboard. */
    public void openDiagnostics() {
        closeScreens();
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacDiagnosticsScreen());
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }

    /** Opens the keyboard shortcut reference. */
    public void openShortcuts() {
        closeScreens();
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacShortcutSheet());
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }

    /** Opens the Spotlight command palette. */
    public void openSpotlight() {
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacSpotlight(client.currentScreen));
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }

    /** Opens the Notification Centre. */
    public void openNotificationCentre() {
        MacSound.open();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null) client.setScreen(new MacNotificationCentre());
        } catch (Throwable error) { MacLog.once("MacDesktop", error); }
    }


    /** Swaps between the procedural and photographic wallpaper families. */
    public void toggleWallpaperFamily() {
        if (MacBackdrop.procedural() == null) {
            MacBackdrop.setProcedural(MacWallpaper.Mode.MESH);
            MacGlassScreen.setWallpaperMode(MacWallpaper.Mode.MESH);
        } else {
            MacBackdrop.setProcedural(null);
        }
        MacSound.switchControl();
    }

    private List<MacLaunchpad.Entry> buildLaunchpad(Content c) {
        List<MacLaunchpad.Entry> entries = new ArrayList<>();
        if (c.singleplayer != null) entries.add(new MacLaunchpad.Entry("Play", GuiIcons.Icon.PLAY, MacStyle.ACCENT, c.singleplayer));
        if (c.multiplayer != null) entries.add(new MacLaunchpad.Entry("Multiplayer", GuiIcons.Icon.SERVERS, MacStyle.PURPLE, c.multiplayer));
        if (c.realms != null) entries.add(new MacLaunchpad.Entry("Realms", GuiIcons.Icon.REALMS, MacStyle.TEAL, c.realms));
        entries.add(new MacLaunchpad.Entry("Servers", GuiIcons.Icon.SERVERS, MacStyle.ACCENT, this::openServers));
        entries.add(new MacLaunchpad.Entry("Modules", GuiIcons.Icon.OPTIMIZATION, MacStyle.ORANGE, this::openModules));
        entries.add(new MacLaunchpad.Entry("Settings", GuiIcons.Icon.SETTINGS, MacStyle.GRAY, this::openSettings));
        if (c.appearance != null) entries.add(new MacLaunchpad.Entry("Appearance", GuiIcons.Icon.THEMES, MacStyle.PINK, c.appearance));
        if (c.language != null) entries.add(new MacLaunchpad.Entry("Language", GuiIcons.Icon.LANGUAGE, 0xFF5E5CE6, c.language));
        if (c.accessibility != null) entries.add(new MacLaunchpad.Entry("Accessibility", GuiIcons.Icon.ACCESSIBILITY, MacStyle.SUCCESS, c.accessibility));
        if (c.credits != null) entries.add(new MacLaunchpad.Entry("Credits", GuiIcons.Icon.INFO, MacStyle.GRAY, c.credits));
        if (c.quit != null) entries.add(new MacLaunchpad.Entry("Quit", GuiIcons.Icon.LOGOUT, MacStyle.ERROR, c.quit));
        return entries;
    }

    // --- Overlay state -------------------------------------------------------

    public void openNowPlaying() {
        contextMenu.close();
        closeScreens();
        nowPlaying.openView();
    }

    public void closeNowPlaying() {
        nowPlaying.closeView();
    }

    public void openLaunchpad() {
        contextMenu.close();
        closeScreens();
        launchpad.openView();
    }

    public void closeLaunchpad() {
        launchpad.closeView();
    }

    public void openSettings() {
        contextMenu.close();
        nowPlaying.closeView();
        launchpad.closeView();
        settings.openScreen();
        MacSound.open();
    }

    public void closeSettings() {
        settings.closeScreen();
    }

    public void openModules() {
        contextMenu.close();
        nowPlaying.closeView();
        launchpad.closeView();
        modules.openScreen();
        MacSound.open();
    }

    public void closeModules() {
        modules.closeScreen();
    }

    public void openServers() {
        contextMenu.close();
        nowPlaying.closeView();
        launchpad.closeView();
        servers.openScreen();
        MacSound.open();
    }

    public void closeServers() {
        servers.closeScreen();
    }

    private void closeScreens() {
        settings.closeScreen();
        modules.closeScreen();
        servers.closeScreen();
    }

    private boolean screenOpen() {
        return settings.isOpen() || modules.isOpen() || servers.isOpen();
    }

    // --- Render --------------------------------------------------------------

    public void render(DrawContext ctx, int mouseX, int mouseY, float delta, int width, int height) {
        if (!initialized) return;
        boolean began = false;
        try {
            us.beginOverlay();
            began = true;
            renderDesktop(ctx, mouseX, mouseY, width, height);
        } catch (Throwable error) {
            if (!renderFailed) {
                renderFailed = true;
                org.slf4j.LoggerFactory.getLogger("clutch-desktop")
                    .error("Desktop render failed", error);
            }
        } finally {
            if (began) {
                try {
                    us.endOverlay();
                } catch (Throwable error) { MacLog.once("MacDesktop", error); }
            }
        }
    }

    private void renderDesktop(DrawContext ctx, int mouseX, int mouseY, int width, int height) {
        renderScene(ctx, mouseX, mouseY, width, height);
        // The software cursor is always drawn last so it sits on top of everything.
        MacCursor.draw(ctx, mouseX, mouseY, 1.0F, pressDown);
    }

    private void renderScene(DrawContext ctx, int mouseX, int mouseY, int width, int height) {
        float s = MacStyle.clamp(Math.min(width / 1180.0F, height / 660.0F), 0.42F, 2.4F);
        float alpha = 0.72F + 0.28F * MenuTheme.progress(screen);
        if (exiting) {
            float e = exitMotion.approach(1.0F, 22.0F);
            s *= 1.0F - 0.04F * e;
            alpha *= 1.0F - MacStyle.clamp01(e * 1.05F);
            if (System.nanoTime() >= exitAt && e >= 0.92F) {
                Runnable action = exitAction;
                exitAction = null;
                exiting = false;
                if (action != null) action.run();
                return;
            }
        }
        float titleH = MacStyle.TITLEBAR_HEIGHT * s;

        nowPlaying.layout(0, 0, width, height, s);
        launchpad.layout(0, 0, width, height, s);
        settings.layout(0, 0, width, height, s);
        modules.layout(0, 0, width, height, s);
        servers.layout(0, 0, width, height, s);

        // --- Layout (macOS lock-screen proportions) ---
        float clockW = 360.0F * s;
        float clockH = 118.0F * s;
        clock.layout((width - clockW) * 0.5F, titleH + 10.0F * s, clockW, clockH, s);

        float launchW = Math.min(292.0F * s, width - 62.0F * s);
        float launchH = 214.0F * s;
        float launchY = height - launchH - 26.0F * s;

        float musicW = Math.min(300.0F * s, width - 62.0F * s);
        float musicH = 60.0F * s;
        // Centre the pill in the band between the clock and the user tile so the
        // three never collide, however short the window is.
        float bandTop = clock.y + clock.h + 4.0F * s;
        float bandBottom = launchY - 6.0F * s;
        float musicY = bandTop + Math.max(0.0F, bandBottom - bandTop - musicH) * 0.62F;
        if (musicY + musicH > bandBottom) musicY = Math.max(bandTop, bandBottom - musicH);
        music.layout((width - musicW) * 0.5F, musicY, musicW, musicH, s);
        launch.layout((width - launchW) * 0.5F, launchY, launchW, launchH, s);

        notifications.layout(0, titleH + 12.0F * s, width, height * 0.4F, s);
        float tabD = 32.0F * s;
        drawer.layout(width - tabD - 14.0F * s, height * 0.5F - tabD * 0.5F, tabD, tabD, s);
        contextMenu.layout(0, 0, width, height, s);

        clock.tick(mouseX, mouseY);
        music.tick(mouseX, mouseY);
        launch.tick(mouseX, mouseY);
        notifications.tick(mouseX, mouseY);
        drawer.tick(mouseX, mouseY);

        clock.tickReveal();
        music.tickReveal();
        launch.tickReveal();
        notifications.tickReveal();
        drawer.tickReveal();

        // Full-screen overlays take over the frame entirely.
        if (nowPlaying.isOpen()) {
            nowPlaying.render(ctx, mouseX, mouseY, alpha);
            updateCursor(mouseX, mouseY);
            return;
        }
        if (launchpad.isOpen()) {
            launchpad.render(ctx, mouseX, mouseY, alpha);
            updateCursor(mouseX, mouseY);
            return;
        }

        // 1. Wallpaper. 2. Capture. 3. Soft blur over the wallpaper only.
        MacBackdrop.render(ctx, width, height, mouseX, mouseY);
        et.capture(2);
        if (MenuPreferences.blur()) {
            // Plain, gentle blur over the wallpaper (no lens warp), translucent
            // so the photo keeps some bite behind the UI.
            vr.glassFull(0.0F, 0.0F, width, height, 0.45F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
                0.0F, 0.0F, 0.0F, 0.0F);
        }
        // Prime the blur pipeline so frosted panels land under the tints.
        vr.glassFull(-8.0F, -8.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        // 4. Vignette + components.
        MacCanvas.vignette(ctx, width, height, alpha);

        if (screenOpen()) {
            if (settings.isOpen()) settings.render(ctx, mouseX, mouseY, alpha);
            if (modules.isOpen()) modules.render(ctx, mouseX, mouseY, alpha);
            if (servers.isOpen()) servers.render(ctx, mouseX, mouseY, alpha);
            updateCursor(mouseX, mouseY);
            return;
        }

        if (drawer.modal() || contextMenu.isOpen()) {
            MacCanvas.fill(ctx, 0, 0, width, height, MacStyle.alpha(0x26000000, alpha));
        }

        clock.render(ctx, mouseX, mouseY, alpha);
        music.render(ctx, mouseX, mouseY, alpha);
        launch.render(ctx, mouseX, mouseY, alpha);
        notifications.render(ctx, mouseX, mouseY, alpha);
        drawer.render(ctx, mouseX, mouseY, alpha);
        contextMenu.render(ctx, mouseX, mouseY, alpha);

        drawWindowChrome(ctx, mouseX, mouseY, width, s, alpha);
        updateCursor(mouseX, mouseY);
    }


    /** Traffic lights (top-left) and the centred window title. */
    private void drawWindowChrome(DrawContext ctx, float mouseX, float mouseY, float width, float s, float alpha) {
        float d = MacStyle.LIGHT_DIAMETER * s;
        float gap = MacStyle.LIGHT_GAP * s;
        float cy = (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * s;
        float cx = MacStyle.LIGHT_LEFT * s + d * 0.5F;
        int[] colors = {MacStyle.LIGHT_RED, MacStyle.LIGHT_YELLOW, MacStyle.LIGHT_GREEN};
        boolean overTitleBar = mouseY <= MacStyle.TITLEBAR_HEIGHT * s;
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            boolean hot = overTitleBar && Math.hypot(mouseX - x, mouseY - cy) <= d * 0.72F;
            MacIcons.trafficLight(ctx, x, cy, d, colors[i], alpha * 0.96F);
            if (hot) {
                MacIcons.windowGlyph(ctx, i, x, cy, d * 0.60F, MacStyle.alpha(0x77000000, alpha));
            }
        }
        MacCanvas.textCentered(ctx, "Clutch Client", width * 0.5F, (MacStyle.TITLEBAR_HEIGHT * 0.5F - 6.0F) * s,
            MacStyle.FONT_WINDOW_TITLE * s, MacStyle.alpha(MacStyle.TEXT_60, alpha), false);
    }

    private boolean overTrafficLight(float mouseX, float mouseY, float s, int[] outIndex) {
        float d = MacStyle.LIGHT_DIAMETER * s;
        float gap = MacStyle.LIGHT_GAP * s;
        float cy = (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * s;
        float cx = MacStyle.LIGHT_LEFT * s + d * 0.5F;
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            if (Math.hypot(mouseX - x, mouseY - cy) <= d * 0.75F) {
                if (outIndex != null) outIndex[0] = i;
                return true;
            }
        }
        return false;
    }

    private void updateCursor(float mouseX, float mouseY) {
        int kind = MacCursor.ARROW;
        if (modules.isOpen()) {
            kind = modules.isOverSearch(mouseX, mouseY) ? MacCursor.IBEAM : MacCursor.HAND;
        } else if (screenOpen() || drawer.modal() || contextMenu.isOpen() || nowPlaying.isOpen()
            || launchpad.isOpen()) {
            kind = MacCursor.HAND;
        } else if (drawer.contains(mouseX, mouseY) || launch.contains(mouseX, mouseY)
            || music.contains(mouseX, mouseY) || notifications.contains(mouseX, mouseY)) {
            kind = MacCursor.HAND;
        }
        MacCursor.setKind(kind);
    }

    /** Draws the software cursor last so it always sits on top. */
    private void finishCursor(DrawContext ctx, float mouseX, float mouseY) {
        MacCursor.draw(ctx, mouseX, mouseY, 1.0F, pressDown);
    }
    // --- Input ---------------------------------------------------------------

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!initialized || exiting) return false;
        MacSound.clearHover();
        pressDown = true;
        float s = MacStyle.clamp(Math.min(spaceWidth() / 1000.0F, spaceHeight() / 560.0F), 0.62F, 2.6F);

        if (nowPlaying.isOpen()) return nowPlaying.mouseClicked(mouseX, mouseY, button);
        if (launchpad.isOpen()) return launchpad.mouseClicked(mouseX, mouseY, button);
        if (contextMenu.isOpen()) return contextMenu.mouseClicked(mouseX, mouseY, button);

        if (settings.isOpen()) return settings.mouseClicked(mouseX, mouseY, button);
        if (modules.isOpen()) return modules.mouseClicked(mouseX, mouseY, button);
        if (servers.isOpen()) return servers.mouseClicked(mouseX, mouseY, button);

        // Window chrome: traffic lights, then title-bar drag.
        if (mouseY <= MacStyle.TITLEBAR_HEIGHT * s) {
            int[] index = new int[]{-1};
            if (overTrafficLight((float) mouseX, (float) mouseY, s, index)) {
                MacSound.click();
                switch (index[0]) {
                    case 0 -> MacWindow.close();
                    case 1 -> MacWindow.minimize();
                    default -> MacWindow.zoom();
                }
                return true;
            }
            if (button == 0) {
                draggingWindow = true;
                MacWindow.beginDrag();
                return true;
            }
        }

        if (button == 1) {
            contextMenu.openAt((float) mouseX, (float) mouseY);
            return true;
        }
        if (drawer.modal()) return drawer.mouseClicked(mouseX, mouseY, button);
        if (drawer.mouseClicked(mouseX, mouseY, button)) return true;

        pressX = mouseX;
        pressY = mouseY;
        pressedMusic = false;

        if (launch.mouseClicked(mouseX, mouseY, button)) {
            dragTarget = launch.isDragging() ? launch : null;
            return true;
        }
        if (music.mouseClicked(mouseX, mouseY, button)) {
            dragTarget = music.isDragging() ? music : null;
            pressedMusic = dragTarget != null;
            return true;
        }
        if (clock.mouseClicked(mouseX, mouseY, button)) {
            dragTarget = clock.isDragging() ? clock : null;
            return true;
        }
        if (notifications.mouseClicked(mouseX, mouseY, button)) return true;
        return false;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (!initialized) return false;
        pressDown = false;
        if (draggingWindow) {
            draggingWindow = false;
            MacWindow.endDrag();
            return true;
        }
        if (nowPlaying.isOpen()) {
            endDrag();
            return nowPlaying.mouseReleased(mouseX, mouseY, button);
        }
        if (launchpad.isOpen() || contextMenu.isOpen()) {
            endDrag();
            return false;
        }
        if (settings.isOpen()) return settings.mouseReleased(mouseX, mouseY, button);
        if (modules.isOpen()) return modules.mouseReleased(mouseX, mouseY, button);
        if (servers.isOpen()) return servers.mouseReleased(mouseX, mouseY, button);

        boolean musicTap = pressedMusic && dragTarget == music
            && Math.hypot(mouseX - pressX, mouseY - pressY) < 5.0;
        boolean handled = dragTarget != null;
        endDrag();
        if (musicTap) {
            openNowPlaying();
            return true;
        }
        drawer.mouseReleased(mouseX, mouseY, button);
        launch.mouseReleased(mouseX, mouseY, button);
        music.mouseReleased(mouseX, mouseY, button);
        clock.mouseReleased(mouseX, mouseY, button);
        return handled;
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (!initialized) return false;
        if (draggingWindow) {
            MacWindow.drag();
            return true;
        }
        if (settings.isOpen()) return settings.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        if (modules.isOpen()) return modules.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        if (servers.isOpen()) return servers.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        if (dragTarget != null) {
            dragTarget.dragBy(mouseX, mouseY);
            return true;
        }
        return false;
    }

    private void endDrag() {
        if (dragTarget != null) dragTarget.endDrag();
        dragTarget = null;
        pressedMusic = false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (!initialized) return false;
        if (modules.isOpen()) return modules.mouseScrolled(mouseX, mouseY, horizontal, vertical);
        if (servers.isOpen()) return servers.mouseScrolled(mouseX, mouseY, horizontal, vertical);
        if (drawer.modal() || nowPlaying.isOpen() || launchpad.isOpen() || contextMenu.isOpen()) return false;
        if (notifications.contains(mouseX, mouseY) && Math.abs(vertical) > 0.0) {
            MacSound.scroll();
            return true;
        }
        return false;
    }

    public boolean charTyped(String value) {
        if (!initialized) return false;
        if (modules.isOpen()) {
            modules.charTyped(value);
            return true;
        }
        return false;
    }

    /** Updates the title-bar hover flag (called from the render pass). */
    public void setTitleHover(boolean value) {
        this.titleHover = value;
    }


    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!initialized) return false;
        if (nowPlaying.isOpen()) return nowPlaying.keyPressed(keyCode);
        if (launchpad.isOpen()) return launchpad.keyPressed(keyCode);
        if (contextMenu.isOpen()) return contextMenu.keyPressed(keyCode);
        if (settings.isOpen()) return settings.keyPressed(keyCode);
        if (modules.isOpen()) return modules.keyPressed(keyCode);
        if (servers.isOpen()) return servers.keyPressed(keyCode);
        if (keyCode == 256) {
            if (drawer.isOpen()) {
                drawer.closeDrawer();
                return true;
            }
        }
        // Control + Space opens Spotlight, like Command + Space on macOS.
        if (keyCode == 32 && (modifiers & 0x0002) != 0) {
            openSpotlight();
            return true;
        }
        if (keyCode == 78 && (modifiers & 0x0002) != 0) {
            openNotificationCentre();
            return true;
        }
        return false;
    }

    /** Restores the native window frame when the desktop goes away. */
    public void onScreenRemoved() {
        MacWindow.endDrag();
        MacWindow.setFrameless(false);
        MacWindow.setCursorHidden(false);
        MacWindow.setCursor(MacWindow.CURSOR_ARROW);
        MacCursor.reset();
        pressDown = false;
    }
}
