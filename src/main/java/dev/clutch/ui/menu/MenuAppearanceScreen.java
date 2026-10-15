package dev.clutch.ui.menu;

import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.icon.GuiIcons.Icon;
import dev.clutch.ui.icon.GuiIcons.Motion;
import dev.clutch.ui.media.MenuMedia;
import dev.clutch.ui.media.MenuMedia.Wallpaper;
import dev.clutch.utils.misc.Tq;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ContainerWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

/** Real, keyboard-navigable wallpaper gallery and accessibility preferences. */
public final class MenuAppearanceScreen extends Screen {
    private final Screen parent;
    private boolean interfacePage;
    private WallpaperGrid gallery;

    public MenuAppearanceScreen(Screen parent) {
        super(MenuTheme.text("Appearance"));
        this.parent = parent;
    }

    @Override protected void init() {
        int center = this.width / 2;
        this.addDrawableChild(ButtonWidget.builder(MenuTheme.text("Wallpapers"), button -> this.showPage(false))
            .dimensions(center - 125, 44, 122, 23).build());
        this.addDrawableChild(ButtonWidget.builder(MenuTheme.text("Interface"), button -> this.showPage(true))
            .dimensions(center + 3, 44, 122, 23).build());
        if (!this.interfacePage) {
            this.gallery = this.addDrawableChild(new WallpaperGrid(30, 76, this.width - 60, Math.max(30, this.height - 122)));
        } else {
            this.gallery = null;
            int rowHeight = this.height < 300 ? 26 : 42;
            int contentWidth = Math.min(390, this.width - 64);
            int left = center - contentWidth / 2;
            int top = this.height < 300 ? 71 : 81;
            this.addPreference("Reduce motion", "Use still icons and immediate transitions.", left, top, contentWidth,
                MenuPreferences.reducedMotion(), MenuPreferences::setReducedMotion);
            this.addPreference("Ambient motion", "Allow the slow wallpaper drift.", left, top + rowHeight, contentWidth,
                MenuPreferences.ambientMotion(), MenuPreferences::setAmbientMotion);
            this.addPreference("Frosted background", "Use Minecraft's menu blur behind glass.", left, top + rowHeight * 2, contentWidth,
                MenuPreferences.blur(), MenuPreferences::setBlur);
            this.addPreference("Interface sounds", "Soft feedback for buttons and navigation.", left, top + rowHeight * 3, contentWidth,
                MenuPreferences.sounds(), MenuPreferences::setSounds);
            this.addPreference("Shader-sky background", "Use the animated Clutch sky shader in menus.", left, top + rowHeight * 4,
                contentWidth, MenuPreferences.shaderSky(), MenuPreferences::setShaderSky);
        }
        this.addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> this.close())
            .dimensions(center - 60, this.height - 34, 120, 23).build());
    }

    private void addPreference(String label, String description, int x, int y, int width, boolean value,
                               java.util.function.Consumer<Boolean> setter) {
        final boolean[] current = {value};
        ButtonWidget button = ButtonWidget.builder(MenuTheme.text(label + "   " + (value ? "On" : "Off")), widget -> {
            current[0] = !current[0];
            setter.accept(current[0]);
            widget.setMessage(MenuTheme.text(label + "   " + (current[0] ? "On" : "Off")));
        }).dimensions(x, y, width, 24).tooltip(Tooltip.of(MenuTheme.text(description))).build();
        this.addDrawableChild(button);
    }

    private void showPage(boolean preferences) {
        if (this.interfacePage == preferences) return;
        this.interfacePage = preferences;
        this.clearAndInit();
    }

    @Override public void close() { this.client.setScreen(this.parent); }

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawCenteredTextWithShadow(this.textRenderer, MenuTheme.bold("Appearance"), this.width / 2, 21, MenuTheme.TEXT);
        super.render(context, mouseX, mouseY, delta);
        if (!this.interfacePage) {
            context.drawText(this.textRenderer, MenuTheme.text("Select a scene. Your choice is saved automatically."), 31,
                this.height - 44, MenuTheme.SECONDARY, false);
        }
    }

    private static final class WallpaperGrid extends ContainerWidget {
        private final List<WallpaperTile> tiles = new ArrayList<>();
        private final int columns;
        private final int tileWidth;
        private final int tileHeight;

        WallpaperGrid(int x, int y, int width, int height) {
            super(x, y, width, height, MenuTheme.text("Wallpapers"));
            this.columns = Math.max(2, Math.min(4, (width - 12) / 138));
            this.tileWidth = (width - 14 - (columns - 1) * 8) / columns;
            int preferredTileHeight = Math.max(82, Math.round(tileWidth * 0.52F) + 28);
            this.tileHeight = Math.min(preferredTileHeight, Math.max(82, height - 12));
            List<Wallpaper> wallpapers = MenuMedia.wallpapers();
            for (int i = 0; i < wallpapers.size(); i++) this.tiles.add(new WallpaperTile(i, wallpapers.get(i), this.tileWidth, this.tileHeight));
            this.positionTiles();
        }

        private void positionTiles() {
            for (int i = 0; i < this.tiles.size(); i++) {
                WallpaperTile tile = this.tiles.get(i);
                tile.setX(this.getX() + 3 + i % this.columns * (this.tileWidth + 8));
                tile.setY(this.getY() + 3 + i / this.columns * (this.tileHeight + 8) - (int)this.getScrollY());
            }
        }

        @Override public List<? extends Element> children() { return this.tiles; }
        @Override protected int getContentsHeightWithPadding() {
            return (this.tiles.size() + this.columns - 1) / this.columns * (this.tileHeight + 8) + 3;
        }
        @Override protected double getDeltaYPerScroll() { return 32; }

        @Override public void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
            this.positionTiles();
            context.enableScissor(this.getX(), this.getY(), this.getRight() - 8, this.getBottom());
            for (WallpaperTile tile : this.tiles) {
                if (tile.getBottom() >= this.getY() && tile.getY() <= this.getBottom()) tile.render(context, mouseX, mouseY, delta);
            }
            context.disableScissor();
            this.drawScrollbar(context, mouseX, mouseY);
        }

        @Override public boolean mouseClicked(Click click, boolean doubled) {
            if (!this.isMouseOver(click.x(), click.y())) return false;
            this.positionTiles();
            if (this.checkScrollbarDragged(click)) return true;
            return super.mouseClicked(click, doubled);
        }

        @Override public void setFocused(Element focused) {
            super.setFocused(focused);
            if (focused instanceof WallpaperTile tile) {
                int top = tile.getY(), bottom = tile.getBottom();
                if (top < this.getY()) this.setScrollY(this.getScrollY() + top - this.getY());
                else if (bottom > this.getBottom()) this.setScrollY(this.getScrollY() + bottom - this.getBottom());
                this.positionTiles();
            }
        }

        @Override protected void appendClickableNarrations(NarrationMessageBuilder builder) {
            builder.put(NarrationPart.TITLE, this.getMessage());
            Element focused = this.getFocused();
            if (focused instanceof WallpaperTile tile) tile.appendNarrations(builder);
        }
    }

    private static final class WallpaperTile extends ClickableWidget {
        private final int index;
        private final Wallpaper wallpaper;
        private final Text creditLabel;
        private final Motion iconMotion = new Motion();
        private final MenuMotion hover = new MenuMotion();

        WallpaperTile(int index, Wallpaper wallpaper, int width, int height) {
            super(0, 0, width, height, MenuTheme.text(wallpaper.title()));
            this.index = index;
            this.wallpaper = wallpaper;
            this.creditLabel = fitCredit(wallpaper.credit(), width - 32);
            this.setTooltip(Tooltip.of(MenuTheme.text(wallpaper.title() + " / " + wallpaper.credit())));
        }

        private static Text fitCredit(String credit, int maxWidth) {
            TextRenderer renderer = MinecraftClient.getInstance().textRenderer;
            if (renderer.getWidth(MenuTheme.text(credit)) <= maxWidth) return MenuTheme.text(credit);
            for (int end = credit.length() - 1; end > 0; end--) {
                if (!Character.isWhitespace(credit.charAt(end))) continue;
                Text candidate = MenuTheme.text(credit.substring(0, end).stripTrailing() + "...");
                if (renderer.getWidth(candidate) <= maxWidth) return candidate;
            }
            String candidate = "";
            for (int end = 1; end < credit.length(); end++) {
                Text next = MenuTheme.text(credit.substring(0, end) + "...");
                if (renderer.getWidth(next) > maxWidth) break;
                candidate = credit.substring(0, end);
            }
            return MenuTheme.text(candidate.stripTrailing() + "...");
        }

        @Override protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
            boolean selected = MenuMedia.selectedIndex() == this.index;
            float hover = this.hover.towards(this.isSelected());
            MenuTheme.roundRect(context, this.getX(), this.getY(), this.width, this.height, 8,
                selected ? 0xD1D9E7FF : MenuTheme.blend(0x48A0AFC5, 0xA0C8D8F1, hover));
            MenuTheme.roundRect(context, this.getX() + 1, this.getY() + 1, this.width - 2, this.height - 2, 7, 0xEA1C2432);
            int imageHeight = this.height - 39;
            context.enableScissor(this.getX() + 3, this.getY() + 3, this.getRight() - 3, this.getY() + imageHeight);
            MenuMedia.drawCover(context, this.wallpaper.thumbnail(), this.wallpaper.width(), this.wallpaper.height(),
                this.getX() + 3, this.getY() + 3, this.width - 6, imageHeight - 3, 1);
            context.disableScissor();
            MinecraftClient client = MinecraftClient.getInstance();
            context.enableScissor(this.getX() + 7, this.getY() + imageHeight, this.getRight() - (selected ? 25 : 7), this.getBottom());
            context.drawText(client.textRenderer, this.getMessage(), this.getX() + 7, this.getBottom() - 29, MenuTheme.TEXT, false);
            context.drawText(client.textRenderer, this.creditLabel, this.getX() + 7,
                this.getBottom() - 17, MenuTheme.MUTED, false);
            context.disableScissor();
            if (selected) GuiIcons.draw(context, Icon.CHECK, this.getRight() - 21, this.getBottom() - 18, 14,
                MenuTheme.TEXT, this.iconMotion, this.isSelected(), !MenuPreferences.reducedMotion());
            if (this.isHovered()) context.setCursor(StandardCursors.POINTING_HAND);
        }

        @Override public void onClick(Click click, boolean doubled) { this.select(); }
        @Override public boolean keyPressed(KeyInput input) {
            if (input.isEnterOrSpace() && this.active) {
                this.select();
                this.playDownSound(MinecraftClient.getInstance().getSoundManager());
                return true;
            }
            return false;
        }
        private void select() {
            MenuMedia.setSelected(this.index);
        }
        @Override protected void appendClickableNarrations(NarrationMessageBuilder builder) {
            this.appendDefaultNarrations(builder);
            if (MenuMedia.selectedIndex() == this.index) builder.put(NarrationPart.HINT, MenuTheme.text("Selected wallpaper"));
        }
    }
}
