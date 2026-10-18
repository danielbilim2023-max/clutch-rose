package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * The desktop's own software cursor. The OS pointer is hidden while the desktop
 * is up and this draws a macOS-style arrow / open-hand / I-beam at the tracked
 * mouse position, with a small press squash so clicks feel physical.
 */
@Environment(EnvType.CLIENT)
public final class MacCursor {
    public static final int ARROW = 0;
    public static final int HAND = 1;
    public static final int IBEAM = 2;

    private static int kind = ARROW;
    private static final MacMotion press = new MacMotion(0.0F);

    private MacCursor() {}

    public static int kind() {
        return kind;
    }

    public static void setKind(int value) {
        kind = value;
    }

    public static void draw(DrawContext ctx, float x, float y, float scale, boolean down) {
        press.towards(down);
        float size = 19.0F * scale * (1.0F - 0.08F * press.value());
        int body = 0xFF0B0B0D;
        int outline = 0xFFFFFFFF;
        switch (kind) {
            case HAND -> MacIcons.cursorHand(ctx, x - size * 0.30F, y - size * 0.18F, size, body, outline);
            case IBEAM -> MacIcons.cursorIBeam(ctx, x - size * 0.42F, y - size * 0.52F, size, body, outline);
            default -> MacIcons.cursorArrow(ctx, x, y, size * 1.18F, body, outline);
        }
    }

    public static void reset() {
        kind = ARROW;
        press.jump(0.0F);
    }
}
