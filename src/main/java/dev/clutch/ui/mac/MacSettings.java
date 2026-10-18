package dev.clutch.ui.mac;

import dev.clutch.Client;
import dev.clutch.module.impl.render.ClickGui;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.menu.MenuPreferences;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

/**
 * System Settings, laid out like macOS System Settings: a frosted sidebar of
 * sections and a content pane built from grouped inset cards. Every control is
 * wired to a live preference.
 */
public final class MacSettings extends MacScreen {
    private record Section(String label, String blurb, GuiIcons.Icon icon, int tint) {}

    private static final class Row {
        static final int TOGGLE = 0;
        static final int SLIDER = 1;
        static final int BUTTON = 2;
        static final int INFO = 3;

        final int kind;
        final String label;
        final String detail;
        String value;
        final java.util.function.BooleanSupplier getter;
        final java.util.function.Consumer<Boolean> boolSet;
        final java.util.function.Consumer<Float> floatSet;
        final float min;
        final float max;
        final int action;

        float x;
        float y;
        float w;
        float h;

        Row(int kind, String label, String detail, String value, java.util.function.BooleanSupplier getter,
            java.util.function.Consumer<Boolean> boolSet, java.util.function.Consumer<Float> floatSet,
            float min, float max, int action) {
            this.kind = kind;
            this.label = label;
            this.detail = detail;
            this.value = value;
            this.getter = getter;
            this.boolSet = boolSet;
            this.floatSet = floatSet;
            this.min = min;
            this.max = max;
            this.action = action;
        }

        static Row toggle(String label, String detail, java.util.function.BooleanSupplier getter,
                          java.util.function.Consumer<Boolean> set) {
            return new Row(TOGGLE, label, detail, null, getter, set, null, 0, 1, 0);
        }

        static Row slider(String label, java.util.function.Consumer<Float> set, float min, float max) {
            return new Row(SLIDER, label, null, null, null, null, set, min, max, 0);
        }

        static Row button(String label, int action) {
            return new Row(BUTTON, label, null, null, null, null, null, 0, 1, action);
        }

        static Row info(String label, String value) {
            return new Row(INFO, label, null, value, null, null, null, 0, 1, 0);
        }
    }

    private static final Section[] SECTIONS = {
        new Section("General", "Wallpaper, motion and sound behaviour", GuiIcons.Icon.SETTINGS, MacStyle.GRAY),
        new Section("Graphics", "Renderer and interface animation", GuiIcons.Icon.RENDER, MacStyle.PURPLE),
        new Section("Audio", "Interface tones and output volume", GuiIcons.Icon.SOUND, MacStyle.PINK),
        new Section("Controls", "Keybinds currently in use", GuiIcons.Icon.KEYBINDS, MacStyle.ORANGE),
        new Section("Account", "Signed-in profile on this device", GuiIcons.Icon.PLAYER, MacStyle.ACCENT),
        new Section("About", "Build and design information", GuiIcons.Icon.INFO, MacStyle.TEAL),
    };

    private final MacMotion[] toggleMotions = new MacMotion[12];
    private final List<Row> rows = new ArrayList<>();
    private final MacMotion contentSlide = new MacMotion(1.0F);
    private int selected = -1;
    private int draggingRow = -1;
    private float lastMouseY;

    public MacSettings() {
        for (int i = 0; i < toggleMotions.length; i++) toggleMotions[i] = new MacMotion();
    }

    private static ClickGui clickGui() {
        try {
            return Client.get().moduleManager().get(ClickGui.class);
        } catch (Throwable error) { MacLog.once("MacSettings", error);
            return null;
        }
    }

    private void selectSection(int index) {
        if (index == selected) return;
        selected = index;
        contentSlide.jump(0.0F);
        rows.clear();
        ClickGui gui = clickGui();
        switch (index) {
            case 0 -> {
                rows.add(Row.toggle("Shader sky", "Animated sky instead of a photo wallpaper",
                    MenuPreferences::shaderSky, MenuPreferences::setShaderSky));
                rows.add(Row.toggle("Ambient motion", "Slow drift with pointer parallax",
                    MenuPreferences::ambientMotion, MenuPreferences::setAmbientMotion));
                rows.add(Row.toggle("Background blur", "Frosted translucency behind every panel",
                    MenuPreferences::blur, MenuPreferences::setBlur));
                rows.add(Row.toggle("Reduce motion", "Minimise animation across the interface",
                    MenuPreferences::reducedMotion, MenuPreferences::setReducedMotion));
                rows.add(Row.button("Wallpaper", 1));
            }
            case 1 -> {
                rows.add(Row.toggle("Smooth animations", "Animated transitions and hover easing",
                    () -> gui != null && gui.smoothAnimations != null && gui.smoothAnimations.getValue(),
                    v -> { ClickGui g = clickGui(); if (g != null && g.smoothAnimations != null) g.smoothAnimations.set(v); }));
                rows.add(Row.toggle("Single category", "Show one module category at a time",
                    () -> gui != null && gui.singleCategory != null && gui.singleCategory.getValue(),
                    v -> { ClickGui g = clickGui(); if (g != null && g.singleCategory != null) g.singleCategory.set(v); }));
                rows.add(Row.info("Renderer", "OpenGL 3.3"));
                rows.add(Row.info("Glass", "Blur \u00B7 lens \u00B7 rim Fresnel \u00B7 tint"));
                rows.add(Row.info("Corners", "SDF, per-corner radii"));
                rows.add(Row.info("Transitions", "220 ms push / dissolve"));
            }
            case 2 -> {
                rows.add(Row.toggle("Interface sounds", "Quiet macOS-style system tones",
                    () -> gui != null && gui.sound != null && gui.sound.getValue(),
                    v -> { ClickGui g = clickGui(); if (g != null && g.sound != null) g.sound.set(v); }));
                rows.add(Row.slider("Interface volume",
                    v -> { ClickGui g = clickGui(); if (g != null && g.soundVolume != null) g.soundVolume.set(v); },
                    0.0F, 100.0F));
                MinecraftClient client = MinecraftClient.getInstance();
                int master = Math.round(client.options.getSoundVolume(net.minecraft.sound.SoundCategory.MASTER) * 100.0F);
                rows.add(Row.info("Master volume", master + "%"));
                rows.add(Row.info("Clip limit", "6 concurrent tones"));
            }
            case 3 -> {
                rows.add(Row.info("Open ClickGUI", keyName(clickGui() == null ? -1 : clickGui().getKey())));
                int shown = 0;
                for (var module : Client.get().moduleManager().values()) {
                    if (shown >= 7) break;
                    if (module.getKey() <= 0 || module.isHidden()) continue;
                    rows.add(Row.info(module.getName(), keyName(module.getKey())));
                    shown++;
                }
                if (shown == 0) rows.add(Row.info("Keybinds", "None bound yet"));
                rows.add(Row.info("Editing", "Open the ClickGUI to rebind"));
            }
            case 4 -> {
                String name = "Dev";
                String uuid = "";
                try {
                    var session = MinecraftClient.getInstance().getSession();
                    if (session != null) {
                        if (session.getUsername() != null) name = session.getUsername();
                        if (session.getUuidOrNull() != null) uuid = session.getUuidOrNull().toString();
                    }
                } catch (RuntimeException error) { MacLog.once("MacSettings", error); }
                rows.add(Row.info("Name", name));
                rows.add(Row.info("Account", "Microsoft"));
                rows.add(Row.info("UUID", uuid.length() > 20 ? uuid.substring(0, 20) + "\u2026" : uuid));
                rows.add(Row.info("Security", "No password is requested in-game"));
            }
            default -> {
                rows.add(Row.info("Client", "Clutch"));
                rows.add(Row.info("Version", "1.0.0"));
                rows.add(Row.info("Minecraft", "1.21.11"));
                rows.add(Row.info("Loader", "Fabric"));
                rows.add(Row.info("Interface", "macOS Sonoma design language"));
                rows.add(Row.info("Wallpapers", MacBackdrop.count() + " bundled"));
            }
        }
    }

    private static String keyName(int key) {
        if (key <= 0 || key == GLFW.GLFW_KEY_UNKNOWN) return "Not bound";
        try {
            String name = GLFW.glfwGetKeyName(key, 0);
            if (name != null && !name.isBlank()) return name.toUpperCase();
        } catch (Throwable error) { MacLog.once("MacSettings", error); }
        return switch (key) {
            case GLFW.GLFW_KEY_ESCAPE -> "Esc";
            case GLFW.GLFW_KEY_TAB -> "Tab";
            case GLFW.GLFW_KEY_SPACE -> "Space";
            case GLFW.GLFW_KEY_ENTER -> "Return";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "Left Shift";
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "Right Shift";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "Left Control";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "Right Control";
            case GLFW.GLFW_KEY_LEFT_ALT -> "Left Option";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "Right Option";
            case GLFW.GLFW_KEY_UP -> "Up Arrow";
            case GLFW.GLFW_KEY_DOWN -> "Down Arrow";
            case GLFW.GLFW_KEY_LEFT -> "Left Arrow";
            case GLFW.GLFW_KEY_RIGHT -> "Right Arrow";
            default -> key >= GLFW.GLFW_KEY_F1 && key <= GLFW.GLFW_KEY_F25
                ? "F" + (key - GLFW.GLFW_KEY_F1 + 1) : "Key " + key;
        };
    }

    private float rowHeight(Row row) {
        return switch (row.kind) {
            case Row.TOGGLE -> 52.0F * scale;
            case Row.SLIDER -> 58.0F * scale;
            case Row.BUTTON -> 46.0F * scale;
            default -> 40.0F * scale;
        };
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        lastMouseY = mouseY;
        if (selected < 0) selectSection(0);
        float winW = Math.min(w - 48.0F * scale, 800.0F * scale);
        float winH = Math.min(h - 48.0F * scale, 500.0F * scale);
        float a = frame(ctx, mouseX, mouseY, alpha, winW, winH, "Settings");
        if (a <= 0.004F) return;

        float sidebarW = 200.0F * scale;
        float rowH = 34.0F * scale;
        float top = winY + 46.0F * scale;
        float sx = winX + 12.0F * scale;

        MacCanvas.fill(ctx, winX + sidebarW, winY + 34.0F * scale, 1.0F, winH - 46.0F * scale,
            MacStyle.alpha(0x14FFFFFF, a));

        for (int i = 0; i < SECTIONS.length; i++) {
            Section section = SECTIONS[i];
            float ry = top + i * (rowH + 4.0F * scale);
            boolean hot = inside(mouseX, mouseY, sx, ry, sidebarW - 22.0F * scale, rowH);
            boolean active = i == selected;
            if (active) {
                MacCanvas.roundRect(ctx, sx, ry, sidebarW - 22.0F * scale, rowH, MacStyle.RADIUS_BUTTON * scale,
                    MacStyle.alpha(MacStyle.ACCENT_FILL, a));
            } else if (hot) {
                MacCanvas.wash(ctx, sx, ry, sidebarW - 22.0F * scale, rowH, MacStyle.RADIUS_BUTTON * scale,
                    MacStyle.alpha(MacStyle.FILL_ROW_HOVER, a));
            }
            float tile = 22.0F * scale;
            MacCanvas.roundRect(ctx, sx + 6.0F * scale, ry + (rowH - tile) * 0.5F, tile, tile, 6.0F * scale,
                MacStyle.alpha(section.tint(), a));
            MacIcons.atlasCentered(ctx, section.icon(), sx + 6.0F * scale + tile * 0.5F, ry + rowH * 0.5F,
                14.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
            MacCanvas.text(ctx, section.label(), sx + 34.0F * scale,
                ry + rowH * 0.5F - MacStyle.FONT_BODY * 0.60F * scale, MacStyle.FONT_BODY * scale,
                MacStyle.alpha(active ? MacStyle.TEXT : MacStyle.TEXT_80, a), false);
        }

        // --- Content pane -----------------------------------------------------
        float cx = winX + sidebarW + 24.0F * scale;
        float cw = winW - sidebarW - 48.0F * scale;
        float slide = (1.0F - contentSlide.value()) * 16.0F * scale;
        float cy = winY + 40.0F * scale;
        Section active = SECTIONS[selected];
        MacCanvas.roundRect(ctx, cx, cy, 28.0F * scale, 28.0F * scale, 8.0F * scale,
            MacStyle.alpha(active.tint(), a));
        MacIcons.atlasCentered(ctx, active.icon(), cx + 14.0F * scale, cy + 14.0F * scale, 17.0F * scale,
            MacStyle.alpha(0xFFFFFFFF, a));
        MacCanvas.text(ctx, active.label(), cx + 38.0F * scale, cy - 1.0F * scale,
            MacStyle.FONT_PANEL_TITLE * scale, MacStyle.alpha(MacStyle.TEXT, a), false);
        MacCanvas.textFitted(ctx, active.blurb(), cx + 38.0F * scale, cy + 24.0F * scale, cw - 38.0F * scale,
            MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_50, a), false);
        cy += 58.0F * scale + slide;

        float inset = 10.0F * scale;
        float totalH = 0.0F;
        for (Row row : rows) totalH += rowHeight(row);
        MacCanvas.glass(ctx, cx, cy, cw, totalH, MacStyle.RADIUS_CARD * scale, MacStyle.GLASS_CARD, a * 0.92F, false);

        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            row.x = cx + inset;
            row.y = cy;
            row.w = cw - inset * 2.0F;
            row.h = rowHeight(row);
            drawRow(ctx, row, i, mouseX, a);
            if (i < rows.size() - 1) {
                MacCanvas.fill(ctx, row.x, cy + row.h - 1.0F, row.w, 1.0F, MacStyle.alpha(0x12FFFFFF, a));
            }
            cy += row.h;
        }
    }

    private void drawRow(DrawContext ctx, Row row, int index, float mouseX, float alpha) {
        boolean hot = inside(mouseX, lastMouseY, row.x, row.y, row.w, row.h);
        switch (row.kind) {
            case Row.TOGGLE -> {
                if (hot) {
                    MacCanvas.wash(ctx, row.x - 2.0F * scale, row.y, row.w + 4.0F * scale, row.h,
                        MacStyle.RADIUS_BUTTON * scale, MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
                }
                MacCanvas.text(ctx, row.label, row.x, row.y + 11.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT, alpha), false);
                if (row.detail != null) {
                    MacCanvas.textFitted(ctx, row.detail, row.x, row.y + 29.0F * scale, row.w - 56.0F * scale,
                        MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_50, alpha), false);
                }
                boolean on = row.getter != null && row.getter.getAsBoolean();
                toggle(ctx, row.x + row.w - 40.0F * scale, row.y + (row.h - 24.0F * scale) * 0.5F, on, alpha,
                    toggleMotions[index % toggleMotions.length]);
            }
            case Row.SLIDER -> {
                ClickGui gui = clickGui();
                float value = gui != null && gui.soundVolume != null ? gui.soundVolume.getValue() : 65.0F;
                MacCanvas.text(ctx, row.label, row.x, row.y + 10.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT, alpha), false);
                MacCanvas.textRight(ctx, Math.round(value) + "%", row.x + row.w, row.y + 10.0F * scale,
                    MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT_60, alpha), false);
                float trackY = row.y + 40.0F * scale;
                MacCanvas.roundRect(ctx, row.x, trackY, row.w, 4.0F * scale, 2.0F * scale,
                    MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, alpha));
                float f = MacStyle.clamp01((value - row.min) / Math.max(0.0001F, row.max - row.min));
                MacCanvas.roundRect(ctx, row.x, trackY, row.w * f, 4.0F * scale, 2.0F * scale,
                    MacStyle.alpha(MacStyle.ACCENT, alpha));
                MacCanvas.circle(ctx, row.x + row.w * f, trackY + 2.0F * scale, 7.0F * scale,
                    MacStyle.alpha(0xFFFFFFFF, alpha));
            }
            case Row.BUTTON -> {
                if (hot) {
                    MacCanvas.wash(ctx, row.x - 2.0F * scale, row.y, row.w + 4.0F * scale, row.h,
                        MacStyle.RADIUS_BUTTON * scale, MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
                }
                MacCanvas.text(ctx, row.label, row.x, row.y + 15.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT, alpha), false);
                MacCanvas.textRight(ctx, row.value == null ? MacBackdrop.title() : row.value,
                    row.x + row.w - 84.0F * scale, row.y + 15.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT_50, alpha), false);
                float bw = 32.0F * scale;
                float bh = 30.0F * scale;
                float by = row.y + (row.h - bh) * 0.5F;
                glassArrow(ctx, row.x + row.w - bw * 2.0F - 6.0F * scale, by, bw, bh, alpha, false);
                glassArrow(ctx, row.x + row.w - bw, by, bw, bh, alpha, true);
            }
            default -> {
                MacCanvas.text(ctx, row.label, row.x, row.y + 12.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT, alpha), false);
                MacCanvas.textRight(ctx, row.value, row.x + row.w, row.y + 12.0F * scale, MacStyle.FONT_BODY * scale,
                    MacStyle.alpha(MacStyle.TEXT_50, alpha), false);
            }
        }
    }

    private void glassArrow(DrawContext ctx, float x, float y, float w, float h, float alpha, boolean right) {
        MacCanvas.glassButton(ctx, x, y, w, h, MacStyle.RADIUS_BUTTON * scale, MacStyle.FILL_BUTTON, alpha);
        MacIcons.chevronHorizontal(ctx, x + w * 0.5F, y + h * 0.5F, 11.0F * scale, 1.6F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), right);
    }

    private static boolean inside(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // --- Input ---------------------------------------------------------------

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        super.mouseClicked(mouseX, mouseY, button);
        float sidebarW = 200.0F * scale;
        float rowH = 34.0F * scale;
        float top = winY + 46.0F * scale;
        float sx = winX + 12.0F * scale;
        for (int i = 0; i < SECTIONS.length; i++) {
            float ry = top + i * (rowH + 4.0F * scale);
            if (inside(mouseX, mouseY, sx, ry, sidebarW - 22.0F * scale, rowH)) {
                selectSection(i);
                MacSound.click();
                return true;
            }
        }
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (!inside(mouseX, mouseY, row.x, row.y, row.w, row.h)) continue;
            switch (row.kind) {
                case Row.TOGGLE -> {
                    if (row.getter != null && row.boolSet != null) {
                        boolean next = !row.getter.getAsBoolean();
                        row.boolSet.accept(next);
                        MacSound.toggle(next);
                    }
                    return true;
                }
                case Row.SLIDER -> {
                    draggingRow = i;
                    updateSlider(row, mouseX);
                    return true;
                }
                case Row.BUTTON -> {
                    float bw = 32.0F * scale;
                    boolean left = mouseX < row.x + row.w - bw - 6.0F * scale;
                    MacSound.select(left ? 0 : 1, 2);
                    if (left) MacBackdrop.select(MacBackdrop.index() - 1);
                    else MacBackdrop.select(MacBackdrop.index() + 1);
                    rows.get(i).value = MacBackdrop.title();
                    return true;
                }
                default -> {
                    return true;
                }
            }
        }
        return true;
    }

    private void updateSlider(Row row, double mouseX) {
        if (row.floatSet == null) return;
        float f = MacStyle.clamp01((float) ((mouseX - row.x) / Math.max(1.0F, row.w)));
        float value = row.min + (row.max - row.min) * f;
        row.floatSet.accept((float) Math.round(value));
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingRow >= 0 && draggingRow < rows.size()) {
            updateSlider(rows.get(draggingRow), mouseX);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean was = draggingRow >= 0;
        draggingRow = -1;
        return was;
    }
}
