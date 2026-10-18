package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.AddServerScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;

/**
 * Server browser: a macOS list view of the saved multiplayer servers — favicon
 * bubble, name, address, a latency meter and the live player count. Rows lift on
 * hover, the header offers a refresh, and a filled tinted pill adds a server.
 */
public final class MacServers extends MacScreen {
    private final List<ServerInfo> servers = new ArrayList<>();
    private final List<float[]> rowHits = new ArrayList<>();
    private final List<MacMotion> rowHover = new ArrayList<>();
    private Screen parent;
    private float scroll;
    private float maxScroll;
    private float lastMouseY;
    private final MacMotion addHover = new MacMotion();
    private final MacMotion refreshHover = new MacMotion();
    private final MacMotion refreshSpin = new MacMotion();

    public void setParent(Screen parent) {
        this.parent = parent;
    }

    @Override
    public void openScreen() {
        super.openScreen();
        reload();
        scroll = 0.0F;
    }

    public void reload() {
        servers.clear();
        rowHover.clear();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            net.minecraft.client.option.ServerList list = new net.minecraft.client.option.ServerList(client);
            list.loadFile();
            for (int i = 0; i < list.size(); i++) {
                ServerInfo info = list.get(i);
                if (info != null) {
                    servers.add(info);
                    rowHover.add(new MacMotion());
                }
            }
        } catch (Throwable error) { MacLog.once("MacServers", error); }
    }

    private static int pingTint(ServerInfo info) {
        if (info.ping <= 0L) return MacStyle.GRAY;
        if (info.ping < 90L) return MacStyle.SUCCESS;
        if (info.ping < 220L) return MacStyle.WARNING;
        return MacStyle.ERROR;
    }

    private static int pingBars(ServerInfo info) {
        if (info.ping <= 0L) return 0;
        if (info.ping < 90L) return 3;
        if (info.ping < 220L) return 2;
        return 1;
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        lastMouseY = mouseY;
        float winW = Math.min(w - 48.0F * scale, 780.0F * scale);
        float winH = Math.min(h - 48.0F * scale, 520.0F * scale);
        float a = frame(ctx, mouseX, mouseY, alpha, winW, winH, "Servers");
        if (a <= 0.004F) return;

        float cx = winX + 22.0F * scale;
        float cw = winW - 44.0F * scale;
        float top = winY + 52.0F * scale;

        // Header: count + refresh.
        MacCanvas.text(ctx, servers.size() + (servers.size() == 1 ? " server" : " servers"), cx, top - 20.0F * scale,
            MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_50, a), false);
        float rb = 28.0F * scale;
        float rx = cx + cw - rb;
        float ry = top - 20.0F * scale - 2.0F * scale;
        boolean refreshHot = inside(mouseX, mouseY, rx, ry, rb, rb);
        refreshHover.towards(refreshHot);
        refreshSpin.approach(refreshHot ? 1.0F : 0.0F, 10.0F);
        MacCanvas.glassButton(ctx, rx, ry, rb, rb, rb * 0.5F,
            MacStyle.blend(0x1FFFFFFF, 0x3AFFFFFF, refreshHover.value()), a);
        MacIcons.atlasCentered(ctx, dev.clutch.ui.icon.GuiIcons.Icon.REFRESH, rx + rb * 0.5F, ry + rb * 0.5F,
            14.0F * scale, MacStyle.alpha(MacStyle.TEXT, a));

        float bottom = winY + winH - 66.0F * scale;
        float viewH = Math.max(1.0F, bottom - top);
        float rowH = 60.0F * scale;
        float contentH = servers.size() * rowH;
        maxScroll = Math.max(0.0F, contentH - viewH);
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);

        rowHits.clear();
        if (servers.isEmpty()) {
            MacCanvas.textCentered(ctx, "No saved servers yet", winX + winW * 0.5F, top + viewH * 0.36F,
                MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT_50, a), false);
            MacCanvas.textCentered(ctx, "Add one to get started", winX + winW * 0.5F, top + viewH * 0.36F + 20.0F * scale,
                MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_30, a), false);
        }
        for (int i = 0; i < servers.size(); i++) {
            ServerInfo info = servers.get(i);
            float baseY = top + i * rowH - scroll;
            if (baseY + rowH < top || baseY > top + viewH) continue;
            boolean hot = inside(mouseX, mouseY, cx, baseY, cw, rowH);
            rowHover.get(i).towards(hot);
            float lift = rowHover.get(i).value() * 2.0F * scale;
            float cardY = baseY - lift;
            MacCanvas.glass(ctx, cx, cardY, cw, rowH - 6.0F * scale, MacStyle.RADIUS_CARD * scale,
                MacStyle.GLASS_CARD, a * (hot ? 0.98F : 0.86F), false);
            if (hot) {
                MacCanvas.wash(ctx, cx, cardY, cw, rowH - 6.0F * scale, MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, a));
            }

            float tile = 38.0F * scale;
            float tileX = cx + 12.0F * scale;
            float tileY = cardY + (rowH - 6.0F * scale - tile) * 0.5F;
            int tint = new int[]{MacStyle.ACCENT, MacStyle.PURPLE, MacStyle.TEAL, MacStyle.ORANGE, MacStyle.PINK}[
                Math.floorMod(String.valueOf(info.name).hashCode(), 5)];
            MacCanvas.roundRect(ctx, tileX, tileY, tile, tile, 10.0F * scale, MacStyle.alpha(tint, a * 0.92F));
            String initial = info.name == null || info.name.isEmpty() ? "?" : info.name.substring(0, 1).toUpperCase();
            MacCanvas.textCentered(ctx, initial, tileX + tile * 0.5F, tileY + tile * 0.5F - MacStyle.FONT_BODY * 0.85F * scale,
                MacStyle.FONT_BODY * 1.5F * scale, MacStyle.alpha(MacStyle.TEXT, a), true);

            float textX = tileX + tile + 12.0F * scale;
            float rightW = 128.0F * scale;
            float textW = cx + cw - rightW - textX;
            MacCanvas.textFitted(ctx, String.valueOf(info.name), textX, cardY + 13.0F * scale, textW,
                MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT, a), true);
            MacCanvas.textFitted(ctx, String.valueOf(info.address), textX, cardY + 32.0F * scale, textW,
                MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_50, a), false);

            String players = info.playerCountLabel != null ? info.playerCountLabel.getString() : "";
            MacCanvas.textRight(ctx, players, cx + cw - 14.0F * scale, cardY + 13.0F * scale,
                MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_60, a), false);
            // Latency meter: three rising bars.
            int bars = pingBars(info);
            int pc = pingTint(info);
            float barX = cx + cw - 14.0F * scale - 30.0F * scale;
            float barBase = cardY + 36.0F * scale;
            for (int b = 0; b < 3; b++) {
                float h = (4.0F + b * 3.5F) * scale;
                MacCanvas.roundRect(ctx, barX + b * 6.0F * scale, barBase - h, 4.0F * scale, h, 1.6F * scale,
                    MacStyle.alpha(b < bars ? pc : 0x2EFFFFFF, a));
            }
            if (info.ping > 0L) {
                MacCanvas.textRight(ctx, info.ping + " ms", barX - 8.0F * scale, cardY + 30.0F * scale,
                    MacStyle.FONT_TINY * scale, MacStyle.alpha(MacStyle.TEXT_40, a), false);
            }
            if (hot) {
                MacIcons.chevronHorizontal(ctx, cx + cw - 10.0F * scale, cardY + (rowH - 6.0F * scale) * 0.5F,
                    11.0F * scale, 1.6F * scale, MacStyle.alpha(MacStyle.TEXT_50, a), true);
            }
            rowHits.add(new float[]{cx, cardY, cw, rowH - 6.0F * scale});
        }

        if (maxScroll > 0.5F) {
            float thumbH = Math.max(28.0F * scale, viewH * (viewH / Math.max(1.0F, contentH)));
            float thumbY = top + (viewH - thumbH) * (scroll / Math.max(1.0F, maxScroll));
            MacCanvas.roundRect(ctx, cx + cw + 4.0F * scale, top, 4.0F * scale, viewH, 2.0F * scale,
                MacStyle.alpha(0x1AFFFFFF, a));
            MacCanvas.roundRect(ctx, cx + cw + 4.0F * scale, thumbY, 4.0F * scale, thumbH, 2.0F * scale,
                MacStyle.alpha(0x59FFFFFF, a));
        }

        // Add server.
        float bw = 126.0F * scale;
        float bh = 36.0F * scale;
        float bx = winX + winW - 22.0F * scale - bw;
        float by = winY + winH - 48.0F * scale;
        boolean hot = inside(mouseX, mouseY, bx, by, bw, bh);
        addHover.towards(hot);
        MacCanvas.glassButton(ctx, bx, by, bw, bh, bh * 0.5F,
            MacStyle.alpha(MacStyle.ACCENT_FILL, 0.55F + 0.25F * addHover.value()), a);
        MacIcons.plus(ctx, bx + 21.0F * scale, by + bh * 0.5F, 14.0F * scale, MacStyle.alpha(MacStyle.TEXT, a));
        MacCanvas.text(ctx, "Add Server", bx + 34.0F * scale, by + bh * 0.5F - MacStyle.FONT_LABEL * 0.56F * scale,
            MacStyle.FONT_LABEL * scale, MacStyle.alpha(MacStyle.TEXT, a), true);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (maxScroll <= 0.5F) return false;
        scroll = MacStyle.clamp(scroll - (float) vertical * 48.0F * scale, 0.0F, maxScroll);
        MacSound.scroll();
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        super.mouseClicked(mouseX, mouseY, button);

        float winW = Math.min(w - 48.0F * scale, 780.0F * scale);
        float winH = Math.min(h - 48.0F * scale, 520.0F * scale);
        float cx = winX + 22.0F * scale;
        float cw = winW - 44.0F * scale;
        float top = winY + 52.0F * scale;

        float rb = 28.0F * scale;
        if (inside(mouseX, mouseY, cx + cw - rb, top - 22.0F * scale, rb, rb)) {
            MacSound.click();
            refreshSpin.jump(0.0F);
            reload();
            return true;
        }
        float bw = 126.0F * scale;
        float bh = 36.0F * scale;
        float bx = winX + winW - 22.0F * scale - bw;
        float by = winY + winH - 48.0F * scale;
        if (inside(mouseX, mouseY, bx, by, bw, bh)) {
            MacSound.click();
            MinecraftClient client = MinecraftClient.getInstance();
            try {
                client.setScreen(new AddServerScreen(parent, Text.literal("Add Server"), added -> reload(), null));
            } catch (Throwable error) { MacLog.once("MacServers", error); }
            return true;
        }
        for (int i = 0; i < rowHits.size(); i++) {
            float[] hit = rowHits.get(i);
            if (inside(mouseX, mouseY, hit[0], hit[1], hit[2], hit[3])) {
                MacSound.launch();
                join(servers.get(i));
                return true;
            }
        }
        return true;
    }

    private void join(ServerInfo info) {
        MinecraftClient client = MinecraftClient.getInstance();
        try {
            ConnectScreen.connect(parent, client, ServerAddress.parse(info.address), info, false, null);
        } catch (Throwable error) {
            try {
                client.setScreen(new net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen(parent));
            } catch (Throwable nested) { MacLog.once("MacServers.join.fallback", nested); }
        }
    }

    private static boolean inside(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }
}
