package dev.clutch.ui.mac;

import dev.clutch.utils.misc.Oq;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/**
 * Notification Centre: every queued notification as a glass row with its app
 * chip, title, body, relative age and a dismiss control, plus group filters and
 * a clear-all action. Replaces the concept of vanilla toasts with a proper
 * macOS-style centre.
 */
@Environment(EnvType.CLIENT)
public final class MacNotificationCentre extends MacGlassScreen {
    private static boolean doNotDisturb;

    private record Group(String label, Oq.Qq type) {}

    private static final Group[] GROUPS = {
        new Group("All", null),
        new Group("Modules", Oq.Qq.MODULE),
        new Group("Effects", Oq.Qq.EFFECT),
        new Group("Warnings", Oq.Qq.WARNING)
    };

    private int group;
    private final List<MacGlassKit.Rect> rows = new ArrayList<>();
    private final List<Oq.Pq> rowEntries = new ArrayList<>();
    private final List<MacAnim.Channel> rowHover = new ArrayList<>();
    private final List<Long> seenAt = new ArrayList<>();
    private float scroll;
    private float maxScroll;
    private final MacAnim.Channel clearHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private final MacAnim.Channel dndHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private final MacMotion dndMotion = new MacMotion();

    public MacNotificationCentre() {
        super(Text.literal("Notification Centre"));
        setWallpaperMode(MacWallpaper.Mode.BOKEH);
    }

    public static boolean doNotDisturb() {
        return doNotDisturb;
    }

    @Override
    protected float windowWidth(float s) {
        return 660.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 470.0F * s;
    }

    private List<Oq.Pq> visible() {
        List<Oq.Pq> out = new ArrayList<>();
        synchronized (Oq.entries()) {
            for (Oq.Pq entry : Oq.entries()) {
                if (entry.removing) continue;
                Group active = GROUPS[group];
                if (active.type() != null && entry.type != active.type()) continue;
                out.add(entry);
            }
        }
        return out;
    }

    private static int tint(Oq.Qq type) {
        return switch (type) {
            case WARNING -> MacStyle.ORANGE;
            case MODULE -> MacStyle.PURPLE;
            case EFFECT -> MacStyle.SUCCESS;
            default -> MacStyle.ACCENT;
        };
    }

    private static String[] titleBody(Oq.Pq entry) {
        String text = entry.text == null ? "" : entry.text;
        if (text.contains(" \u2014 ")) {
            String[] parts = text.split(" \u2014 ", 2);
            return new String[]{parts[0], parts[1]};
        }
        String title = switch (entry.type) {
            case WARNING -> "Warning";
            case EFFECT -> "Effect";
            case MODULE -> "Module";
            default -> "Notification";
        };
        return new String[]{title, text};
    }

    private String age(int index) {
        if (index >= seenAt.size()) return "now";
        long seconds = Math.max(0L, (System.currentTimeMillis() - seenAt.get(index)) / 1000L);
        if (seconds < 45) return "now";
        if (seconds < 3600) return (seconds / 60) + "m ago";
        return (seconds / 3600) + "h ago";
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        MacGlassKit.Rect content = contentRect(16.0F);
        List<Oq.Pq> entries = visible();
        while (seenAt.size() < entries.size()) seenAt.add(System.currentTimeMillis());

        MacType.draw(ctx, MacType.Role.TITLE, "Notifications", content.x(), content.y(), scale,
            MacStyle.alpha(MacStyle.TEXT, a));
        MacType.draw(ctx, MacType.Role.CAPTION, entries.size() + " waiting", content.x(),
            content.y() + 26.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));

        // Do-not-disturb switch.
        MacGlassKit.Rect dnd = new MacGlassKit.Rect(content.right() - 210.0F * scale, content.y(),
            210.0F * scale, 28.0F * scale);
        dndHover.update();
        dndHover.to(dnd.contains(mouseX, mouseY) ? 1.0F : 0.0F, false);
        MacType.draw(ctx, MacType.Role.CALLOUT, "Do Not Disturb", dnd.x(), dnd.y() + 5.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_70, a));
        MacGlassKit.toggleSwitch(ctx, dnd.right() - 42.0F * scale, dnd.y() + 2.0F * scale, scale, a,
            doNotDisturb, dndMotion);

        // Group chips.
        float chipX = content.x();
        float chipY = content.y() + 46.0F * scale;
        for (int i = 0; i < GROUPS.length; i++) {
            String label = GROUPS[i].label();
            float chipW = MacType.width(MacType.Role.CALLOUT, label, scale) + 24.0F * scale;
            MacGlassKit.Rect chip = new MacGlassKit.Rect(chipX, chipY, chipW, 26.0F * scale);
            MacGlassKit.chip(ctx, chip, scale, a, label, i == group, MacStyle.ACCENT,
                chip.contains(mouseX, mouseY) ? 1.0F : 0.0F);
            chipX += chipW + 7.0F * scale;
        }

        // Rows.
        MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), chipY + 38.0F * scale, content.w(),
            content.h() - 132.0F * scale);
        MacGlassKit.card(ctx, list, scale, a * 0.88F, false);
        float rowH = 58.0F * scale;
        float contentH = entries.size() * rowH;
        maxScroll = Math.max(0.0F, contentH - list.h());
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);
        rows.clear();
        rowEntries.clear();
        while (rowHover.size() < entries.size()) {
            rowHover.add(new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY));
        }
        if (entries.isEmpty()) {
            MacGlassKit.emptyState(ctx, content.cx(), list.y() + list.h() * 0.22F, scale, a, MacGlyphs.BELL,
                "You're all caught up", "New notifications will appear here");
        }
        for (int i = 0; i < entries.size(); i++) {
            Oq.Pq entry = entries.get(i);
            float y = list.y() + i * rowH - scroll;
            if (y + rowH < list.y() || y > list.bottom()) continue;
            MacGlassKit.Rect row = new MacGlassKit.Rect(list.x() + 6.0F * scale, y, list.w() - 12.0F * scale,
                rowH - 4.0F * scale);
            boolean hot = row.contains(mouseX, mouseY);
            MacAnim.Channel hover = rowHover.get(i);
            hover.update();
            hover.to(hot ? 1.0F : 0.0F, false);
            if (hover.value() > 0.01F) {
                MacCanvas.wash(ctx, row.x(), row.y(), row.w(), row.h(), MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.FILL_ROW_HOVER, a * hover.value()));
            }
            float chip = 32.0F * scale;
            MacCanvas.roundRect(ctx, row.x() + 10.0F * scale, row.cy() - chip * 0.5F, chip, chip, 9.0F * scale,
                MacStyle.alpha(tint(entry.type), a * 0.92F));
            if (entry.effectTexture != null) {
                MacCanvas.textureRounded(ctx, entry.effectTexture, row.x() + 10.0F * scale, row.cy() - chip * 0.5F,
                    chip, chip, 9.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
            } else {
                String glyph = entry.iconGlyph != null ? entry.iconGlyph : switch (entry.type) {
                    case WARNING -> "!";
                    case MODULE -> "\u25C6";
                    case EFFECT -> "\u2726";
                    default -> "i";
                };
                MacType.drawCentered(ctx, MacType.Role.BODY, glyph, row.x() + 10.0F * scale + chip * 0.5F,
                    row.cy() - 6.0F * scale, scale, MacStyle.alpha(0xFFFFFFFF, a));
            }
            String[] split = titleBody(entry);
            float textX = row.x() + 10.0F * scale + chip + 12.0F * scale;
            float textW = row.right() - 70.0F * scale - textX;
            MacType.draw(ctx, MacType.Role.BODY,
                MacType.elide(MacType.Role.BODY, split[0], textW, scale), textX,
                row.y() + 11.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
            MacType.draw(ctx, MacType.Role.CAPTION,
                MacType.elide(MacType.Role.CAPTION, split[1], textW, scale), textX,
                row.y() + 29.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
            MacType.drawRight(ctx, MacType.Role.FOOTNOTE, age(i), row.right() - 34.0F * scale,
                row.cy() - 5.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));
            MacGlyphs.draw(ctx, MacGlyphs.CLOSE, row.right() - 16.0F * scale, row.cy(), 13.0F * scale,
                MacStyle.alpha(hot ? MacStyle.TEXT_70 : MacStyle.TEXT_30, a));
            if (hot) MacSound.hover("centre:" + i);
            rows.add(row);
            rowEntries.add(entry);
        }
        if (maxScroll > 0.5F) {
            MacGlassKit.scrollbar(ctx, new MacGlassKit.Rect(list.right() + 6.0F * scale, list.y(),
                4.0F * scale, list.h()), a, scroll, maxScroll, contentH, list.h());
        }

        // Footer.
        MacGlassKit.divider(ctx, content.x(), list.bottom() + 12.0F * scale, content.w(), a);
        MacGlassKit.Rect clear = new MacGlassKit.Rect(content.right() - 140.0F * scale,
            list.bottom() + 20.0F * scale, 140.0F * scale, 32.0F * scale);
        clearHover.update();
        clearHover.to(clear.contains(mouseX, mouseY) ? 1.0F : 0.0F, false);
        MacGlassKit.button(ctx, clear, scale, a, "Clear All", false, clearHover.value(), MacGlyphs.TRASH);
        MacType.draw(ctx, MacType.Role.FOOTNOTE,
            doNotDisturb ? "Notifications are silenced" : "Notifications are active", content.x(),
            list.bottom() + 30.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (maxScroll <= 0.5F) return false;
        scroll = MacStyle.clamp(scroll - (float) vertical * 48.0F * scale, 0.0F, maxScroll);
        MacSound.scroll();
        return true;
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            MacGlassKit.Rect content = contentRect(16.0F);
            // Group chips.
            float chipX = content.x();
            float chipY = content.y() + 46.0F * scale;
            for (int i = 0; i < GROUPS.length; i++) {
                float chipW = MacType.width(MacType.Role.CALLOUT, GROUPS[i].label(), scale) + 24.0F * scale;
                if (new MacGlassKit.Rect(chipX, chipY, chipW, 26.0F * scale).contains(click.x(), click.y())) {
                    group = i;
                    scroll = 0.0F;
                    MacSound.click();
                    return true;
                }
                chipX += chipW + 7.0F * scale;
            }
            // Do not disturb.
            MacGlassKit.Rect dnd = new MacGlassKit.Rect(content.right() - 210.0F * scale, content.y(),
                210.0F * scale, 28.0F * scale);
            if (dnd.contains(click.x(), click.y())) {
                doNotDisturb = !doNotDisturb;
                MacSound.toggle(doNotDisturb);
                return true;
            }
            // Rows: right third dismisses, elsewhere selects.
            for (int i = 0; i < rows.size(); i++) {
                if (!rows.get(i).contains(click.x(), click.y())) continue;
                if (click.x() > rows.get(i).right() - 30.0F * scale) {
                    rowEntries.get(i).removing = true;
                    MacSound.close();
                } else {
                    MacSound.click();
                }
                return true;
            }
            // Clear all.
            MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), chipY + 38.0F * scale, content.w(),
                content.h() - 132.0F * scale);
            MacGlassKit.Rect clear = new MacGlassKit.Rect(content.right() - 140.0F * scale,
                list.bottom() + 20.0F * scale, 140.0F * scale, 32.0F * scale);
            if (clear.contains(click.x(), click.y())) {
                synchronized (Oq.entries()) {
                    for (Oq.Pq entry : Oq.entries()) entry.removing = true;
                }
                MacSound.page();
                return true;
            }
        }
        return true;
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        for (MacGlassKit.Rect row : rows) {
            if (row.contains(mouseX, mouseY)) return MacCursor.HAND;
        }
        return MacCursor.ARROW;
    }
}
