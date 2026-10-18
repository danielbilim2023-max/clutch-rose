package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Semantic sound bus for the desktop. Every event maps to a short, quiet
 * macOS-style system tone from {@link MacSoundBank}; global volume and mute
 * preferences still apply because playback is routed through the client's GUI
 * audio layer.
 */
@Environment(EnvType.CLIENT)
public final class MacSound {
    private MacSound() {}

    private static long lastHover;
    private static String hoveredKey;

    /** Rising hover; only fires when the pointer enters a new control. */
    public static void hover(String key) {
        if (key == null || key.equals(hoveredKey)) return;
        hoveredKey = key;
        long now = System.nanoTime();
        if (now - lastHover < 55_000_000L) return;
        lastHover = now;
        MacSoundBank.hover();
    }

    public static void clearHover() {
        hoveredKey = null;
    }

    public static void click() { MacSoundBank.click(); }
    public static void press() { MacSoundBank.press(); }
    public static void open() { MacSoundBank.open(); }
    public static void close() { MacSoundBank.close(); }
    public static void launch() { MacSoundBank.launch(); }
    public static void deny() { MacSoundBank.error(); }
    public static void softError() { MacSoundBank.softError(); }
    public static void notifyTone() { MacSoundBank.notifyTone(); }
    public static void success() { MacSoundBank.success(); }
    public static void alert() { MacSoundBank.alert(); }
    public static void send() { MacSoundBank.send(); }
    public static void receive() { MacSoundBank.receive(); }
    public static void switchControl() { MacSoundBank.switchControl(); }
    public static void check() { MacSoundBank.check(); }
    public static void slider() { MacSoundBank.slider(); }
    public static void minimise() { MacSoundBank.minimise(); }
    public static void maximise() { MacSoundBank.maximise(); }
    public static void page() { MacSoundBank.page(); }
    public static void beep() { MacSoundBank.beep(); }
    public static void chime() { MacSoundBank.chime(); }
    public static void drag() { MacSoundBank.drag(); }
    public static void scroll() { MacSoundBank.scroll(); }
    public static void type() { MacSoundBank.type(); }
    public static void toggle(boolean on) { MacSoundBank.toggle(on); }
    public static void select(int index, int total) { MacSoundBank.select(index, total); }
    public static void setVolume(double percent) { MacSoundBank.setMaster((float) (percent / 100.0)); }
}
