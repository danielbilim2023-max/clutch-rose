package dev.clutch.ui.mac;

import dev.clutch.utils.misc.Tq;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * The desktop's sound bank: 24 synthesised macOS-style system tones with a
 * per-event voice limiter so rapid interaction never stacks into noise. All
 * playback routes through {@link Tq}, so the user's interface-sound and volume
 * preferences keep applying.
 */
@Environment(EnvType.CLIENT)
public final class MacSoundBank {
    private MacSoundBank() {}

    // --- Sample names --------------------------------------------------------
    public static final String CLICK = "mac_click";
    public static final String HOVER = "mac_hover";
    public static final String PRESS = "mac_press";
    public static final String TOGGLE_ON = "mac_toggle_on";
    public static final String TOGGLE_OFF = "mac_toggle_off";
    public static final String WHOOSH = "mac_whoosh";
    public static final String ERROR = "mac_error";
    public static final String ERROR_SOFT = "mac_error2";
    public static final String LAUNCH = "mac_launch";
    public static final String NOTIFY = "mac_notify";
    public static final String SUCCESS = "mac_success";
    public static final String ALERT = "mac_alert";
    public static final String SEND = "mac_send";
    public static final String RECEIVE = "mac_receive";
    public static final String SWITCH = "mac_switch";
    public static final String CHECK = "mac_check";
    public static final String SLIDER = "mac_slider";
    public static final String MINIMISE = "mac_minimize";
    public static final String MAXIMISE = "mac_maximize";
    public static final String PAGE = "mac_page";
    public static final String BEEP = "mac_beep";
    public static final String CHIME = "mac_chime";
    public static final String DRAG = "mac_drag";
    public static final String SCROLL = "mac_scroll";

    public static final String[] ALL = {
        CLICK, HOVER, PRESS, TOGGLE_ON, TOGGLE_OFF, WHOOSH, ERROR, ERROR_SOFT, LAUNCH, NOTIFY, SUCCESS, ALERT,
        SEND, RECEIVE, SWITCH, CHECK, SLIDER, MINIMISE, MAXIMISE, PAGE, BEEP, CHIME, DRAG, SCROLL
    };

    /** Rough per-sample duration in milliseconds, used for voice limiting. */
    private static float durationOf(String sample) {
        return switch (sample) {
            case CHIME -> 1100.0F;
            case ALERT, MINIMISE, MAXIMISE -> 280.0F;
            case SUCCESS -> 340.0F;
            case NOTIFY, WHOOSH, PAGE, TOGGLE_ON -> 240.0F;
            case LAUNCH -> 420.0F;
            default -> 120.0F;
        };
    }

    private static final long[] LAST_PLAYED = new long[ALL.length];
    private static float master = 1.0F;

    /** Scales every desktop tone (0..1). */
    public static void setMaster(float value) {
        master = MacStyle.clamp01(value);
    }

    public static float master() {
        return master;
    }

    /**
     * Plays a sample, rate-limited per sample name so machine-gun clicks collapse
     * into one voice.
     */
    public static void play(String sample, float volume, float pitch) {
        int index = indexOf(sample);
        long now = System.nanoTime();
        if (index >= 0) {
            long gap = (long) (durationOf(sample) * 0.42F * 1_000_000.0F);
            if (now - LAST_PLAYED[index] < gap) return;
            LAST_PLAYED[index] = now;
        }
        Tq.ui(sample, Math.min(1.0F, Math.max(0.0F, volume) * master), pitch);
    }

    private static int indexOf(String sample) {
        for (int i = 0; i < ALL.length; i++) {
            if (ALL[i].equals(sample)) return i;
        }
        return -1;
    }

    /** Random detune so repeats never sound mechanical. */
    public static float jitter(float amount) {
        return 1.0F + (float) (Math.random() * 2.0 * amount - amount);
    }

    // --- Semantic events -----------------------------------------------------

    public static void click() { play(CLICK, 0.75F, jitter(0.02F)); }
    public static void hover() { play(HOVER, 0.5F, jitter(0.04F)); }
    public static void press() { play(PRESS, 0.72F, jitter(0.02F)); }
    public static void toggle(boolean on) { play(on ? TOGGLE_ON : TOGGLE_OFF, 0.6F, jitter(0.01F)); }
    public static void open() { play(WHOOSH, 0.62F, 1.05F); }
    public static void close() { play(WHOOSH, 0.55F, 0.92F); }
    public static void launch() { play(LAUNCH, 0.55F, 1.0F); }
    public static void error() { play(ERROR, 0.6F, 1.0F); }
    public static void softError() { play(ERROR_SOFT, 0.55F, 1.0F); }
    public static void notifyTone() { play(NOTIFY, 0.6F, 1.0F); }
    public static void success() { play(SUCCESS, 0.55F, 1.0F); }
    public static void alert() { play(ALERT, 0.5F, 1.0F); }
    public static void send() { play(SEND, 0.5F, jitter(0.03F)); }
    public static void receive() { play(RECEIVE, 0.5F, jitter(0.03F)); }
    public static void switchControl() { play(SWITCH, 0.5F, jitter(0.04F)); }
    public static void check() { play(CHECK, 0.55F, jitter(0.02F)); }
    public static void slider() { play(SLIDER, 0.35F, jitter(0.05F)); }
    public static void minimise() { play(MINIMISE, 0.55F, 1.0F); }
    public static void maximise() { play(MAXIMISE, 0.55F, 1.0F); }
    public static void page() { play(PAGE, 0.45F, jitter(0.03F)); }
    public static void beep() { play(BEEP, 0.5F, 1.0F); }
    public static void chime() { play(CHIME, 0.5F, 1.0F); }
    public static void drag() { play(DRAG, 0.4F, jitter(0.05F)); }
    public static void scroll() { play(SCROLL, 0.4F, jitter(0.06F)); }
    public static void type() { play(CLICK, 0.35F, 1.22F); }

    /** Numeric picker tick whose pitch rises with the selection. */
    public static void select(int index, int total) {
        float ratio = total <= 1 ? 0.5F : index / (float) (total - 1);
        play(TOGGLE_ON, 0.5F, 0.95F + 0.14F * ratio);
    }
}
