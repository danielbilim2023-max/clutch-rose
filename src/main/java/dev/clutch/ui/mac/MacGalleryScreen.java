package dev.clutch.ui.mac;

import dev.clutch.ui.media.MenuMedia;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/**
 * Wallpaper gallery: pick between the 20 procedural animated wallpapers and the
 * bundled photograph set. The screen's own backdrop always previews the current
 * selection live, so choosing is WYSIWYG.
 */
@Environment(EnvType.CLIENT)
public final class MacGalleryScreen extends MacGlassScreen {
    private int tab;
    private final List<MacGlassKit.Rect> rows = new ArrayList<>();
    private final List<Integer> rowIndex = new ArrayList<>();
    private final List<MacAnim.Channel> rowHover = new ArrayList<>();
    private float scroll;
    private float maxScroll;

    public MacGalleryScreen() {
        super(Text.literal("Wallpaper"));
        setWallpaperMode(MacBackdrop.procedural() == null ? MacWallpaper.Mode.MESH : MacBackdrop.procedural());
        if (MacBackdrop.procedural() == null) {
            tab = 1;
        }
    }

    @Override
    protected float windowWidth(float s) {
        return 820.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 520.0F * s;
    }

    private int rowCount() {
        return tab == 0 ? MacWallpaper.MODES.length : MenuMedia.wallpapers().size();
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        MacGlassKit.Rect content = contentRect(16.0F);
        int hovered = MacGlassKit.segmented(ctx,
            new MacGlassKit.Rect(content.x(), content.y(), 260.0F * scale, 30.0F * scale), scale, a,
            List.of("Procedural", "Photographs"), tab, mouseX, mouseY);
        MacType.drawRight(ctx, MacType.Role.CAPTION, rowCount() + " wallpapers", content.right(),
            content.y() + 9.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));

        MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), content.y() + 42.0F * scale, content.w(),
            content.h() - 96.0F * scale);
        MacGlassKit.card(ctx, list, scale, a * 0.9F, false);
        float rowH = 54.0F * scale;
        float contentH = rowCount() * rowH;
        maxScroll = Math.max(0.0F, contentH - list.h());
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);

        rows.clear();
        rowIndex.clear();
        while (rowHover.size() < rowCount()) rowHover.add(new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY));

        for (int i = 0; i < rowCount(); i++) {
            float y = list.y() + i * rowH - scroll;
            if (y + rowH < list.y() || y > list.bottom()) continue;
            MacGlassKit.Rect row = new MacGlassKit.Rect(list.x() + 6.0F * scale, y, list.w() - 12.0F * scale,
                rowH - 4.0F * scale);
            boolean hot = row.contains(mouseX, mouseY);
            MacAnim.Channel hover = rowHover.get(i);
            hover.update();
            hover.to(hot ? 1.0F : 0.0F, false);
            boolean selected = tab == 0
                ? MacBackdrop.procedural() == MacWallpaper.MODES[i]
                : MacBackdrop.procedural() == null && MacBackdrop.index() == i;
            if (selected) {
                MacCanvas.roundRect(ctx, row.x(), row.y(), row.w(), row.h(), MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.ACCENT_FILL, a * 0.55F));
            } else if (hover.value() > 0.01F) {
                MacCanvas.wash(ctx, row.x(), row.y(), row.w(), row.h(), MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.FILL_ROW_HOVER, a * hover.value()));
            }

            float swatchX = row.x() + 10.0F * scale;
            float swatchW = 72.0F * scale;
            float swatchH = row.h() - 14.0F * scale;
            float swatchY = row.cy() - swatchH * 0.5F;
            if (tab == 1) {
                MenuMedia.Wallpaper wallpaper = MenuMedia.wallpapers().get(i);
                MacCanvas.textureRounded(ctx, wallpaper.thumbnail(), swatchX, swatchY, swatchW, swatchH,
                    7.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
            } else {
                MacCanvas.verticalGradient(ctx, swatchX, swatchY, swatchW, swatchH, 7.0F * scale,
                    previewTop(i), previewBottom(i));
                MacCanvas.stroke(ctx, swatchX, swatchY, swatchW, swatchH, 7.0F * scale, 1.0F,
                    MacStyle.alpha(0x26FFFFFF, a));
            }

            String label = tab == 0 ? MacWallpaper.MODES[i].title() : MenuMedia.wallpapers().get(i).title();
            String sub = tab == 0 ? "Procedural \u00B7 animated" : MenuMedia.wallpapers().get(i).credit();
            float textX = swatchX + swatchW + 14.0F * scale;
            float textW = row.right() - 42.0F * scale - textX;
            MacType.draw(ctx, MacType.Role.LABEL, MacType.elide(MacType.Role.LABEL, label, textW, scale),
                textX, row.cy() - 17.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
            MacType.draw(ctx, MacType.Role.CAPTION, MacType.elide(MacType.Role.CAPTION, sub, textW, scale),
                textX, row.cy() + 1.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
            if (selected) {
                MacGlyphs.draw(ctx, MacGlyphs.CHECK, row.right() - 18.0F * scale, row.cy(), 15.0F * scale,
                    MacStyle.alpha(MacStyle.TEXT, a));
            }
            if (hot) MacSound.hover("gallery:" + tab + ":" + i);
            rows.add(row);
            rowIndex.add(i);
        }

        if (maxScroll > 0.5F) {
            MacGlassKit.scrollbar(ctx, new MacGlassKit.Rect(list.right() + 6.0F * scale, list.y(),
                4.0F * scale, list.h()), a, scroll, maxScroll, contentH, list.h());
        }

        // Footer: current selection + actions.
        MacGlassKit.divider(ctx, content.x(), list.bottom() + 12.0F * scale, content.w(), a);
        MacGlassKit.Rect use = new MacGlassKit.Rect(content.right() - 150.0F * scale,
            list.bottom() + 20.0F * scale, 150.0F * scale, 34.0F * scale);
        MacGlassKit.button(ctx, use, scale, a, "Set Wallpaper", true,
            use.contains(mouseX, mouseY) ? 1.0F : 0.0F, MacGlyphs.IMAGE);
        MacType.draw(ctx, MacType.Role.CAPTION, "Current: " + MacBackdrop.currentTitle(), content.x(),
            list.bottom() + 32.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));

        if (hovered >= 0 && hovered != tab) {
            tab = hovered;
            scroll = 0.0F;
            MacSound.switchControl();
        }
    }

    /** Static two-stop preview of a procedural mode (cheap swatch). */
    private static int previewTop(int mode) {
        return switch (mode % 10) {
            case 0 -> 0xFF0E1230;
            case 1 -> 0xFF040A1C;
            case 2 -> 0xFF05030F;
            case 3 -> 0xFF05060E;
            case 4 -> 0xFF02040C;
            case 5 -> 0xFF01030A;
            case 6 -> 0xFF04203A;
            case 7 -> 0xFF160B2E;
            case 8 -> 0xFF0A0618;
            default -> 0xFF100A1E;
        };
    }

    private static int previewBottom(int mode) {
        return switch (mode % 10) {
            case 0 -> 0xFF2A1440;
            case 1 -> 0xFF0A1430;
            case 2 -> 0xFF140A26;
            case 3 -> 0xFF0B0A1A;
            case 4 -> 0xFF0A0E22;
            case 5 -> 0xFF060A18;
            case 6 -> 0xFF0A1030;
            case 7 -> 0xFF2B0F3A;
            case 8 -> 0xFF1A0A28;
            default -> 0xFF241436;
        };
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (maxScroll <= 0.5F) return false;
        scroll = MacStyle.clamp(scroll - (float) vertical * 52.0F * scale, 0.0F, maxScroll);
        MacSound.scroll();
        return true;
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            MacGlassKit.Rect content = contentRect(16.0F);
            for (int i = 0; i < rows.size(); i++) {
                if (!rows.get(i).contains(click.x(), click.y())) continue;
                int index = rowIndex.get(i);
                if (tab == 0) {
                    MacBackdrop.setProcedural(MacWallpaper.MODES[index]);
                    setWallpaperMode(MacWallpaper.MODES[index]);
                } else {
                    MacBackdrop.setProcedural(null);
                    MacBackdrop.select(index);
                    setWallpaperMode(MacWallpaper.MODES[0]);
                }
                MacSound.select(index, Math.max(1, rowCount()));
                return true;
            }
            MacGlassKit.Rect use = new MacGlassKit.Rect(content.right() - 150.0F * scale,
                content.bottom() - 34.0F * scale, 150.0F * scale, 34.0F * scale);
            if (use.contains(click.x(), click.y())) {
                MacSound.success();
                close();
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
