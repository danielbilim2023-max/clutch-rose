package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * The desktop's complete vector icon set — 200 glyphs drawn from primitives so
 * every icon is monoline, weight-consistent and crisp at any size (SF Symbols
 * style). This replaces the sprite atlas for all chrome, list rows, toolbars,
 * status items and app tiles.
 *
 * <p>All glyphs are centred on {@code (cx, cy)} inside a {@code size} square and
 * stroke at {@code weight} (default {@code size/14}).</p>
 */
@Environment(EnvType.CLIENT)
public final class MacGlyphs {
    private MacGlyphs() {}

    public static final int NONE = -1;

    // --- System / status -----------------------------------------------------
    public static final int WIFI = 0;
    public static final int WIFI_OFF = 1;
    public static final int BATTERY = 2;
    public static final int BATTERY_LOW = 3;
    public static final int BATTERY_CHARGE = 4;
    public static final int BLUETOOTH = 5;
    public static final int VOLUME_OFF = 6;
    public static final int VOLUME_LOW = 7;
    public static final int VOLUME_HIGH = 8;
    public static final int BRIGHTNESS = 9;
    public static final int SUN = 10;
    public static final int MOON = 11;
    public static final int POWER = 12;
    public static final int LOCK = 13;
    public static final int UNLOCK = 14;
    public static final int KEY = 15;
    public static final int SHIELD = 16;
    public static final int SHIELD_CHECK = 17;
    public static final int BELL = 18;
    public static final int BELL_OFF = 19;
    public static final int ALARM = 20;
    public static final int AIRPLANE = 21;
    public static final int SIGNAL = 22;
    public static final int THERMOMETER = 23;
    public static final int FAN = 24;

    // --- Media ---------------------------------------------------------------
    public static final int PLAY = 25;
    public static final int PAUSE = 26;
    public static final int STOP = 27;
    public static final int RECORD = 28;
    public static final int NEXT = 29;
    public static final int PREVIOUS = 30;
    public static final int SHUFFLE = 31;
    public static final int REPEAT = 32;
    public static final int REPEAT_ONE = 33;
    public static final int EJECT = 34;
    public static final int HEADPHONES = 35;
    public static final int MIC = 36;
    public static final int MIC_OFF = 37;
    public static final int RADIO = 38;
    public static final int QUEUE = 39;
    public static final int EQUALISER = 40;
    public static final int SPEAKER = 41;
    public static final int FILM = 42;
    public static final int TV = 43;
    public static final int CAMERA = 44;
    public static final int VIDEO = 45;
    public static final int AIRPLAY = 46;
    public static final int CAST = 47;
    public static final int WAVEFORM = 48;
    public static final int SLIDERS = 49;

    // --- Files ---------------------------------------------------------------
    public static final int FOLDER = 50;
    public static final int FOLDER_OPEN = 51;
    public static final int FILE = 52;
    public static final int DOCUMENT = 53;
    public static final int IMAGE = 54;
    public static final int DOWNLOAD = 55;
    public static final int UPLOAD = 56;
    public static final int SAVE = 57;
    public static final int TRASH = 58;
    public static final int ARCHIVE = 59;
    public static final int COPY = 60;
    public static final int PASTE = 61;
    public static final int SCISSORS = 62;
    public static final int LINK = 63;
    public static final int UNLINK = 64;
    public static final int PRINTER = 65;
    public static final int DISK = 66;
    public static final int DRIVE = 67;
    public static final int CLIPBOARD = 68;
    public static final int BOOKMARK = 69;

    // --- Interface -----------------------------------------------------------
    public static final int CLOSE = 70;
    public static final int MINIMISE = 71;
    public static final int MAXIMISE = 72;
    public static final int CHEVRON_UP = 73;
    public static final int CHEVRON_DOWN = 74;
    public static final int CHEVRON_LEFT = 75;
    public static final int CHEVRON_RIGHT = 76;
    public static final int ARROW_UP = 77;
    public static final int ARROW_DOWN = 78;
    public static final int ARROW_LEFT = 79;
    public static final int ARROW_RIGHT = 80;
    public static final int PLUS = 81;
    public static final int MINUS = 82;
    public static final int CHECK = 83;
    public static final int INFO = 84;
    public static final int QUESTION = 85;
    public static final int WARNING = 86;
    public static final int GEAR = 87;
    public static final int GEAR_ALT = 88;
    public static final int GRID = 89;
    public static final int LIST_VIEW = 90;
    public static final int COLUMNS = 91;
    public static final int SIDEBAR = 92;
    public static final int ELLIPSIS = 93;
    public static final int ELLIPSIS_V = 94;
    public static final int DRAG = 95;
    public static final int EXPAND = 96;
    public static final int REFRESH = 97;
    public static final int SEARCH = 98;
    public static final int FILTER = 99;
    public static final int SORT = 100;
    public static final int STAR = 101;
    public static final int STAR_FILLED = 102;
    public static final int HEART = 103;
    public static final int HEART_FILLED = 104;
    public static final int EYE = 105;
    public static final int EYE_OFF = 106;
    public static final int EDIT = 107;
    public static final int ERASER = 108;
    public static final int UNDO = 109;
    public static final int REDO = 110;
    public static final int CROP = 111;
    public static final int PALETTE = 112;
    public static final int TEXT = 113;
    public static final int BOLD = 114;
    public static final int ITALIC = 115;
    public static final int UNDERLINE = 116;
    public static final int ALIGN_LEFT = 117;
    public static final int ALIGN_CENTER = 118;
    public static final int ALIGN_RIGHT = 119;
    public static final int TOGGLE_ON = 120;
    public static final int TOGGLE_OFF = 121;
    public static final int TABS = 122;
    public static final int WINDOW = 123;
    public static final int FULLSCREEN = 124;
    public static final int ZOOM_IN = 125;
    public static final int ZOOM_OUT = 126;
    public static final int CURSOR = 127;
    public static final int TOOLTIP = 128;
    public static final int SPINNER = 129;

    // --- Apps ----------------------------------------------------------------
    public static final int GLOBE = 130;
    public static final int MAP = 131;
    public static final int COMPASS = 132;
    public static final int NAVIGATION = 133;
    public static final int LOCATION = 134;
    public static final int HOME = 135;
    public static final int BUILDING = 136;
    public static final int BRIEFCASE = 137;
    public static final int CART = 138;
    public static final int BAG = 139;
    public static final int GIFT = 140;
    public static final int WALLET = 141;
    public static final int CREDIT_CARD = 142;
    public static final int RECEIPT = 143;
    public static final int CALENDAR = 144;
    public static final int CLOCK = 145;
    public static final int TIMER = 146;
    public static final int STOPWATCH = 147;
    public static final int MUSIC = 148;
    public static final int PIANO = 149;
    public static final int MOVIE = 150;
    public static final int NEWS = 151;
    public static final int WEATHER = 152;
    public static final int TERMINAL = 153;
    public static final int CODE = 154;
    public static final int BUG = 155;
    public static final int BRANCH = 156;
    public static final int COMMIT = 157;
    public static final int DATABASE = 158;
    public static final int SERVER = 159;
    public static final int CLOUD = 160;
    public static final int CLOUD_UP = 161;
    public static final int CLOUD_DOWN = 162;
    public static final int LAPTOP = 163;
    public static final int DESKTOP = 164;
    public static final int MOBILE = 165;
    public static final int KEYBOARD = 166;
    public static final int MOUSE = 167;
    public static final int GAMEPAD = 168;
    public static final int JOYSTICK = 169;

    // --- People --------------------------------------------------------------
    public static final int PERSON = 170;
    public static final int PERSON_ADD = 171;
    public static final int PEOPLE = 172;
    public static final int CHAT = 173;
    public static final int MAIL = 174;
    public static final int SEND = 175;
    public static final int PHONE = 176;
    public static final int AT = 177;
    public static final int HANDSHAKE = 178;
    public static final int CROWN = 179;

    // --- Nature / misc -------------------------------------------------------
    public static final int MOUNTAIN = 180;
    public static final int WAVE = 181;
    public static final int DROPLET = 182;
    public static final int SNOWFLAKE = 183;
    public static final int FIRE = 184;
    public static final int BOLT = 185;
    public static final int WIND = 186;
    public static final int TREE = 187;
    public static final int LEAF = 188;
    public static final int FLOWER = 189;
    public static final int SPARKLE = 190;
    public static final int MAGIC = 191;
    public static final int GEM = 192;
    public static final int CUBE = 193;
    public static final int LAYERS = 194;
    public static final int PACKAGE = 195;
    public static final int ROCKET = 196;
    public static final int PLANE = 197;
    public static final int CAR = 198;
    public static final int SHIP = 199;
    public static final int TROPHY = 200;
    public static final int MEDAL = 201;
    public static final int FLAG = 202;
    public static final int DICE = 203;
    public static final int TARGET = 204;
    public static final int CROSSHAIR = 205;
    public static final int HEXAGON = 206;
    public static final int CIRCLE = 207;
    public static final int SQUARE = 208;
    public static final int TRIANGLE = 209;
    public static final int DIAMOND = 210;

    public static final int COUNT = 211;

    private static final String[] NAMES = new String[COUNT];

    static {
        String[] names = {
            "wifi", "wifi_off", "battery", "battery_low", "battery_charge", "bluetooth", "volume_off", "volume_low",
            "volume_high", "brightness", "sun", "moon", "power", "lock", "unlock", "key", "shield", "shield_check",
            "bell", "bell_off", "alarm", "airplane", "signal", "thermometer", "fan",
            "play", "pause", "stop", "record", "next", "previous", "shuffle", "repeat", "repeat_one", "eject",
            "headphones", "mic", "mic_off", "radio", "queue", "equaliser", "speaker", "film", "tv", "camera",
            "video", "airplay", "cast", "waveform", "sliders",
            "folder", "folder_open", "file", "document", "image", "download", "upload", "save", "trash", "archive",
            "copy", "paste", "scissors", "link", "unlink", "printer", "disk", "drive", "clipboard", "bookmark",
            "close", "minimise", "maximise", "chevron_up", "chevron_down", "chevron_left", "chevron_right",
            "arrow_up", "arrow_down", "arrow_left", "arrow_right", "plus", "minus", "check", "info", "question",
            "warning", "gear", "gear_alt", "grid", "list", "columns", "sidebar", "ellipsis", "ellipsis_v", "drag",
            "expand", "refresh", "search", "filter", "sort", "star", "star_filled", "heart", "heart_filled", "eye",
            "eye_off", "edit", "eraser", "undo", "redo", "crop", "palette", "text", "bold", "italic", "underline",
            "align_left", "align_center", "align_right", "toggle_on", "toggle_off", "tabs", "window", "fullscreen",
            "zoom_in", "zoom_out", "cursor", "tooltip", "spinner",
            "globe", "map", "compass", "navigation", "location", "home", "building", "briefcase", "cart", "bag",
            "gift", "wallet", "credit_card", "receipt", "calendar", "clock", "timer", "stopwatch", "music", "piano",
            "movie", "news", "weather", "terminal", "code", "bug", "branch", "commit", "database", "server", "cloud",
            "cloud_up", "cloud_down", "laptop", "desktop", "mobile", "keyboard", "mouse", "gamepad", "joystick",
            "person", "person_add", "people", "chat", "mail", "send", "phone", "at", "handshake", "crown",
            "mountain", "wave", "droplet", "snowflake", "fire", "bolt", "wind", "tree", "leaf", "flower", "sparkle",
            "magic", "gem", "cube", "layers", "package", "rocket", "plane", "car", "ship", "trophy", "medal", "flag",
            "dice", "target", "crosshair", "hexagon", "circle", "square", "triangle", "diamond"
        };
        System.arraycopy(names, 0, NAMES, 0, Math.min(names.length, NAMES.length));
    }

    public static String name(int glyph) {
        return glyph >= 0 && glyph < NAMES.length && NAMES[glyph] != null ? NAMES[glyph] : "unknown";
    }

    public static void draw(DrawContext ctx, int glyph, float cx, float cy, float size, int color) {
        draw(ctx, glyph, cx, cy, size, color, Math.max(1.0F, size / 14.0F));
    }

    // --- Local shorthands ----------------------------------------------------
    private static void line(DrawContext ctx, float x1, float y1, float x2, float y2, float th, int color) {
        MacIcons.line(ctx, x1, y1, x2, y2, th, color);
    }

    private static void rr(DrawContext ctx, float x, float y, float w, float h, float r, int color) {
        MacCanvas.roundRect(ctx, x, y, w, h, r, color);
    }

    private static void ci(DrawContext ctx, float cx, float cy, float r, int color) {
        MacCanvas.circle(ctx, cx, cy, r, color);
    }

    private static void ring(DrawContext ctx, float cx, float cy, float r, float th, int color) {
        MacPaths.outlineCircle(ctx, cx, cy, r, th, color);
    }

    private static void arc(DrawContext ctx, float cx, float cy, float r, float a0, float a1, float th, int color) {
        MacPaths.arc(ctx, cx, cy, r, a0, a1, th, color);
    }

    private static void fillp(DrawContext ctx, float x, float y, float size, float[] pts, int color) {
        MacPaths.fill(ctx, x, y, size, pts, color);
    }

    private static void dots(DrawContext ctx, float cx, float cy, float gap, float r, int color, int count,
                             boolean vertical) {
        float start = -gap * (count - 1) * 0.5F;
        for (int i = 0; i < count; i++) {
            float o = start + i * gap;
            ci(ctx, vertical ? cx : cx + o, vertical ? cy + o : cy, r, color);
        }
    }

    private static void caret(DrawContext ctx, float cx, float cy, float size, float th, int color, int dir) {
        float h = size * 0.32F;
        float w = size * 0.34F;
        switch (dir) {
            case 0 -> { line(ctx, cx - w, cy + h, cx, cy - h, th, color); line(ctx, cx, cy - h, cx + w, cy + h, th, color); }
            case 1 -> { line(ctx, cx - w, cy - h, cx, cy + h, th, color); line(ctx, cx, cy + h, cx + w, cy - h, th, color); }
            case 2 -> { line(ctx, cx + h, cy - w, cx - h, cy, th, color); line(ctx, cx - h, cy, cx + h, cy + w, th, color); }
            default -> { line(ctx, cx - h, cy - w, cx + h, cy, th, color); line(ctx, cx + h, cy, cx - h, cy + w, th, color); }
        }
    }

    private static void arrow(DrawContext ctx, float cx, float cy, float size, float th, int color, int dir) {
        float a = size * 0.34F;
        float tipX = cx;
        float tipY = cy;
        switch (dir) {
            case 0 -> tipY = cy - a;
            case 1 -> tipY = cy + a;
            case 2 -> tipX = cx - a;
            default -> tipX = cx + a;
        }
        float tailX = cx - (tipX - cx) * 0.85F;
        float tailY = cy - (tipY - cy) * 0.85F;
        line(ctx, tailX, tailY, tipX, tipY, th, color);
        float wing = size * 0.20F;
        if (dir == 0 || dir == 1) {
            float s = dir == 0 ? 1.0F : -1.0F;
            line(ctx, tipX, tipY, tipX - wing, tipY + wing * s, th, color);
            line(ctx, tipX, tipY, tipX + wing, tipY + wing * s, th, color);
        } else {
            float s = dir == 2 ? 1.0F : -1.0F;
            line(ctx, tipX, tipY, tipX + wing * s, tipY - wing, th, color);
            line(ctx, tipX, tipY, tipX + wing * s, tipY + wing, th, color);
        }
    }

    private static void triangle(DrawContext ctx, float cx, float cy, float size, int color, boolean right) {
        float[] pts = right
            ? new float[]{0.28F, 0.20F, 0.78F, 0.50F, 0.28F, 0.80F}
            : new float[]{0.72F, 0.20F, 0.22F, 0.50F, 0.72F, 0.80F};
        fillp(ctx, cx - size * 0.5F, cy - size * 0.5F, size, pts, color);
    }

    private static void bars(DrawContext ctx, float cx, float cy, float size, float th, int color, float... heights) {
        int n = heights.length;
        float gap = size * 0.16F;
        float total = n * th + (n - 1) * gap;
        float x = cx - total * 0.5F + th * 0.5F;
        for (int i = 0; i < n; i++) {
            float h = size * heights[i];
            rr(ctx, x - th * 0.5F, cy + size * 0.5F - h, th, h, th * 0.5F, color);
            x += th + gap;
        }
    }

    // --- Drawing -------------------------------------------------------------
    public static void draw(DrawContext ctx, int glyph, float cx, float cy, float size, int color, float weight) {
        if (glyph < 0 || (color >>> 24) == 0) return;
        float th = Math.max(0.9F, weight);
        float h = size * 0.5F;
        switch (glyph) {
            // --- System ---
            case WIFI -> MacPaths.waves(ctx, cx, cy - size * 0.06F, size * 0.94F, th, color, 3);
            case WIFI_OFF -> {
                MacPaths.waves(ctx, cx, cy - size * 0.06F, size * 0.94F, th, color, 3);
                line(ctx, cx - h, cy + h, cx + h, cy - h, th * 1.3F, color);
            }
            case BATTERY -> {
                rr(ctx, cx - h * 0.94F, cy - h * 0.44F, size * 0.84F, size * 0.44F, th, color);
                rr(ctx, cx - h * 0.80F, cy - h * 0.28F, size * 0.52F, size * 0.26F, th * 0.6F, color);
                rr(ctx, cx + h * 0.84F, cy - h * 0.16F, size * 0.09F, size * 0.16F, th * 0.5F, color);
            }
            case BATTERY_LOW -> {
                rr(ctx, cx - h * 0.94F, cy - h * 0.44F, size * 0.84F, size * 0.44F, th, color);
                rr(ctx, cx - h * 0.80F, cy - h * 0.28F, size * 0.18F, size * 0.26F, th * 0.6F, color);
                rr(ctx, cx + h * 0.84F, cy - h * 0.16F, size * 0.09F, size * 0.16F, th * 0.5F, color);
            }
            case BATTERY_CHARGE -> {
                rr(ctx, cx - h * 0.94F, cy - h * 0.44F, size * 0.84F, size * 0.44F, th, color);
                line(ctx, cx + h * 0.02F, cy - h * 0.40F, cx - h * 0.22F, cy + h * 0.02F, th * 0.9F, color);
                line(ctx, cx - h * 0.22F, cy + h * 0.02F, cx + h * 0.10F, cy + h * 0.02F, th * 0.9F, color);
                line(ctx, cx + h * 0.10F, cy + h * 0.02F, cx - h * 0.10F, cy + h * 0.36F, th * 0.9F, color);
            }
            case BLUETOOTH -> {
                line(ctx, cx, cy - h * 0.86F, cx, cy + h * 0.86F, th, color);
                line(ctx, cx, cy - h * 0.86F, cx + h * 0.52F, cy - h * 0.36F, th, color);
                line(ctx, cx + h * 0.52F, cy - h * 0.36F, cx - h * 0.50F, cy + h * 0.34F, th, color);
                line(ctx, cx, cy + h * 0.86F, cx + h * 0.52F, cy + h * 0.36F, th, color);
                line(ctx, cx + h * 0.52F, cy + h * 0.36F, cx - h * 0.50F, cy - h * 0.34F, th, color);
            }
            case VOLUME_OFF, VOLUME_LOW, VOLUME_HIGH -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.14F, 0.34F, 0.36F, 0.34F, 0.58F, 0.18F, 0.58F, 0.82F, 0.36F, 0.66F, 0.14F, 0.66F}, color);
                if (glyph == VOLUME_OFF) {
                    line(ctx, cx + h * 0.10F, cy - h * 0.26F, cx + h * 0.62F, cy + h * 0.26F, th, color);
                    line(ctx, cx + h * 0.62F, cy - h * 0.26F, cx + h * 0.10F, cy + h * 0.26F, th, color);
                } else {
                    arc(ctx, cx + h * 0.10F, cy, h * 0.42F, -55.0F, 55.0F, th, color);
                    if (glyph == VOLUME_HIGH) arc(ctx, cx + h * 0.10F, cy, h * 0.72F, -55.0F, 55.0F, th, color);
                }
            }
            case BRIGHTNESS -> {
                ci(ctx, cx, cy, h * 0.34F, color);
                for (int i = 0; i < 8; i++) {
                    double a = Math.toRadians(i * 45.0);
                    float x1 = cx + (float) Math.cos(a) * h * 0.56F;
                    float y1 = cy + (float) Math.sin(a) * h * 0.56F;
                    float x2 = cx + (float) Math.cos(a) * h * 0.86F;
                    float y2 = cy + (float) Math.sin(a) * h * 0.86F;
                    line(ctx, x1, y1, x2, y2, th, color);
                }
            }
            case SUN -> {
                ci(ctx, cx, cy, h * 0.38F, color);
                for (int i = 0; i < 8; i++) {
                    double a = Math.toRadians(i * 45.0 + 22.5);
                    line(ctx, cx + (float) Math.cos(a) * h * 0.62F, cy + (float) Math.sin(a) * h * 0.62F,
                        cx + (float) Math.cos(a) * h * 0.94F, cy + (float) Math.sin(a) * h * 0.94F, th, color);
                }
            }
            case MOON -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.30F, 0.0F, 0.66F, 0.14F, 0.84F, 0.50F, 0.66F, 0.86F, 0.30F, 1.0F, 0.46F, 0.72F, 0.46F, 0.28F}, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.64F, 0.06F, 0.92F, 0.30F, 0.96F, 0.62F, 0.72F, 0.90F, 0.66F, 0.62F, 0.74F, 0.32F}, color);
            }
            case POWER -> {
                arc(ctx, cx, cy + h * 0.06F, h * 0.66F, -55.0F, 235.0F, th, color);
                line(ctx, cx, cy - h * 0.84F, cx, cy - h * 0.10F, th, color);
            }
            case LOCK -> {
                rr(ctx, cx - h * 0.68F, cy - h * 0.10F, size * 0.68F, size * 0.62F, h * 0.20F, color);
                arc(ctx, cx, cy - h * 0.14F, h * 0.40F, 180.0F, 360.0F, th, color);
            }
            case UNLOCK -> {
                rr(ctx, cx - h * 0.68F, cy - h * 0.10F, size * 0.68F, size * 0.62F, h * 0.20F, color);
                arc(ctx, cx + h * 0.34F, cy - h * 0.30F, h * 0.40F, 180.0F, 300.0F, th, color);
            }
            case KEY -> {
                ring(ctx, cx - h * 0.40F, cy - h * 0.34F, h * 0.36F, th, color);
                line(ctx, cx - h * 0.14F, cy - h * 0.08F, cx + h * 0.76F, cy + h * 0.82F, th, color);
                line(ctx, cx + h * 0.34F, cy + h * 0.40F, cx + h * 0.56F, cy + h * 0.18F, th, color);
                line(ctx, cx + h * 0.56F, cy + h * 0.62F, cx + h * 0.76F, cy + h * 0.42F, th, color);
            }
            case SHIELD, SHIELD_CHECK -> {
                MacPaths.shield(ctx, cx - h * 0.72F, cy - h * 0.88F, size * 0.72F, size * 0.86F, color);
                if (glyph == SHIELD_CHECK) {
                    line(ctx, cx - h * 0.30F, cy - h * 0.02F, cx - h * 0.08F, cy + h * 0.24F, th * 1.2F, 0xFF000000 | (color & 0xFFFFFF));
                    line(ctx, cx - h * 0.08F, cy + h * 0.24F, cx + h * 0.34F, cy - h * 0.28F, th * 1.2F, 0xFF000000 | (color & 0xFFFFFF));
                }
            }
            case BELL, BELL_OFF -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.28F, 0.62F, 0.34F, 0.30F, 0.50F, 0.18F, 0.66F, 0.30F, 0.72F, 0.62F, 0.82F, 0.70F, 0.18F, 0.70F, 0.28F, 0.62F}, color);
                ci(ctx, cx, cy + h * 0.86F, h * 0.12F, color);
                if (glyph == BELL_OFF) line(ctx, cx - h, cy + h, cx + h, cy - h, th * 1.3F, color);
            }
            case ALARM -> {
                ring(ctx, cx, cy, h * 0.66F, th, color);
                MacPaths.clockHands(ctx, cx, cy, h * 0.66F, th, color, 300.0F, 60.0F);
                line(ctx, cx - h * 0.86F, cy - h * 0.70F, cx - h * 0.50F, cy - h * 0.94F, th, color);
                line(ctx, cx + h * 0.86F, cy - h * 0.70F, cx + h * 0.50F, cy - h * 0.94F, th, color);
            }
            case AIRPLANE -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.60F, 0.36F, 0.94F, 0.56F, 0.94F, 0.66F, 0.60F, 0.56F, 0.56F, 0.78F, 0.70F, 0.90F, 0.70F, 0.96F, 0.50F, 0.92F, 0.30F, 0.96F, 0.30F, 0.90F, 0.44F, 0.78F, 0.40F, 0.56F, 0.06F, 0.66F, 0.06F, 0.56F, 0.40F, 0.36F}, color);
            }
            case SIGNAL -> bars(ctx, cx, cy, size, th, color, 0.24F, 0.46F, 0.68F, 0.92F);
            case THERMOMETER -> {
                rr(ctx, cx - h * 0.2F, cy - h * 0.9F, h * 0.4F, size * 0.72F, h * 0.2F, color);
                ci(ctx, cx, cy + h * 0.62F, h * 0.30F, color);
                rr(ctx, cx - h * 0.10F, cy - h * 0.30F, h * 0.20F, size * 0.5F, h * 0.10F, color);
            }
            case FAN -> {
                ci(ctx, cx, cy, h * 0.16F, color);
                for (int i = 0; i < 4; i++) {
                    double a = Math.toRadians(i * 90.0 + 40.0);
                    fillp(ctx, cx - h, cy - h, size, new float[]{
                        0.52F, 0.50F, 0.50F + (float) Math.cos(a) * 0.30F, 0.50F + (float) Math.sin(a) * 0.30F,
                        0.50F + (float) Math.cos(a + 0.9) * 0.40F, 0.50F + (float) Math.sin(a + 0.9) * 0.40F
                    }, color);
                }
            }

            // --- Media ---
            case PLAY -> triangle(ctx, cx, cy, size, color, true);
            case PAUSE -> {
                rr(ctx, cx - h * 0.52F, cy - h * 0.72F, h * 0.34F, size * 0.72F, th * 0.6F, color);
                rr(ctx, cx + h * 0.18F, cy - h * 0.72F, h * 0.34F, size * 0.72F, th * 0.6F, color);
            }
            case STOP -> rr(ctx, cx - h * 0.62F, cy - h * 0.62F, size * 0.62F, size * 0.62F, h * 0.14F, color);
            case RECORD -> ci(ctx, cx, cy, h * 0.62F, color);
            case NEXT, PREVIOUS -> {
                boolean forward = glyph == NEXT;
                float d = forward ? 1.0F : -1.0F;
                fillp(ctx, cx - h, cy - h, size, forward
                    ? new float[]{0.24F, 0.24F, 0.68F, 0.50F, 0.24F, 0.76F}
                    : new float[]{0.76F, 0.24F, 0.32F, 0.50F, 0.76F, 0.76F}, color);
                rr(ctx, cx + d * h * 0.52F - h * 0.09F, cy - h * 0.72F, h * 0.18F, size * 0.72F, th * 0.5F, color);
            }
            case SHUFFLE -> {
                line(ctx, cx - h * 0.86F, cy - h * 0.42F, cx + h * 0.86F, cy + h * 0.42F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.42F, cx + h * 0.86F, cy - h * 0.42F, th, color);
                caret(ctx, cx + h * 0.78F, cy - h * 0.48F, size * 0.5F, th, color, 3);
            }
            case REPEAT, REPEAT_ONE -> {
                arc(ctx, cx, cy, h * 0.64F, -60.0F, 240.0F, th, color);
                caret(ctx, cx - h * 0.62F, cy - h * 0.34F, size * 0.5F, th, color, 1);
                if (glyph == REPEAT_ONE) {
                    line(ctx, cx, cy - h * 0.24F, cx, cy + h * 0.22F, th, color);
                    line(ctx, cx - h * 0.16F, cy - h * 0.08F, cx, cy - h * 0.24F, th, color);
                }
            }
            case EJECT -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.16F, 0.82F, 0.54F, 0.18F, 0.54F}, color);
                rr(ctx, cx - h * 0.62F, cy + h * 0.56F, size * 0.62F, size * 0.16F, th * 0.5F, color);
            }
            case HEADPHONES -> {
                arc(ctx, cx, cy + h * 0.06F, h * 0.68F, 180.0F, 360.0F, th, color);
                rr(ctx, cx - h * 0.86F, cy - h * 0.06F, size * 0.26F, size * 0.58F, h * 0.16F, color);
                rr(ctx, cx + h * 0.60F, cy - h * 0.06F, size * 0.26F, size * 0.58F, h * 0.16F, color);
            }
            case MIC -> {
                rr(ctx, cx, cy - h * 0.62F, size * 0.28F, size * 0.66F, h * 0.16F, color);
                arc(ctx, cx, cy + h * 0.06F, h * 0.44F, 0.0F, 180.0F, th, color);
                line(ctx, cx, cy + h * 0.52F, cx, cy + h * 0.86F, th, color);
                line(ctx, cx - h * 0.30F, cy + h * 0.86F, cx + h * 0.30F, cy + h * 0.86F, th, color);
            }
            case MIC_OFF -> {
                rr(ctx, cx, cy - h * 0.62F, size * 0.28F, size * 0.66F, h * 0.16F, color);
                arc(ctx, cx, cy + h * 0.06F, h * 0.44F, 0.0F, 180.0F, th, color);
                line(ctx, cx - h, cy + h, cx + h, cy - h, th * 1.3F, color);
            }
            case RADIO -> {
                arc(ctx, cx, cy, h * 0.30F, -60.0F, 60.0F, th, color);
                arc(ctx, cx, cy, h * 0.62F, -55.0F, 55.0F, th, color);
                arc(ctx, cx, cy, h * 0.30F, 120.0F, 240.0F, th, color);
                arc(ctx, cx, cy, h * 0.62F, 125.0F, 235.0F, th, color);
                ci(ctx, cx, cy, h * 0.10F, color);
            }
            case QUEUE -> {
                bars(ctx, cx - h * 0.16F, cy, size * 0.86F, th, color, 0.30F, 0.52F, 0.74F);
                ci(ctx, cx - h * 0.74F, cy - h * 0.30F, h * 0.10F, color);
                ci(ctx, cx - h * 0.74F, cy + h * 0.02F, h * 0.10F, color);
                ci(ctx, cx - h * 0.74F, cy + h * 0.34F, h * 0.10F, color);
            }
            case EQUALISER -> bars(ctx, cx, cy, size, th * 0.8F, color, 0.30F, 0.72F, 0.46F, 0.88F, 0.36F);
            case SPEAKER -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.10F, 0.36F, 0.34F, 0.36F, 0.56F, 0.16F, 0.56F, 0.84F, 0.34F, 0.64F, 0.10F, 0.64F}, color);
                arc(ctx, cx + h * 0.10F, cy, h * 0.44F, -55.0F, 55.0F, th, color);
                arc(ctx, cx + h * 0.10F, cy, h * 0.74F, -50.0F, 50.0F, th, color);
            }
            case FILM, MOVIE -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.62F, size * 0.86F, size * 0.62F, h * 0.14F, color);
                for (int i = 0; i < 3; i++) {
                    ci(ctx, cx - h * 0.62F + i * h * 0.44F, cy - h * 0.46F, h * 0.08F, color);
                    ci(ctx, cx - h * 0.62F + i * h * 0.44F, cy + h * 0.46F, h * 0.08F, color);
                }
            }
            case TV -> {
                rr(ctx, cx - h * 0.92F, cy - h * 0.62F, size * 0.92F, size * 0.72F, h * 0.12F, color);
                line(ctx, cx, cy + h * 0.10F, cx, cy + h * 0.10F, th, color);
                line(ctx, cx - h * 0.36F, cy + h * 0.82F, cx + h * 0.36F, cy + h * 0.82F, th, color);
                line(ctx, cx - h * 0.10F, cy + h * 0.10F, cx - h * 0.36F, cy + h * 0.82F, th, color);
                line(ctx, cx + h * 0.10F, cy + h * 0.10F, cx + h * 0.36F, cy + h * 0.82F, th, color);
            }
            case CAMERA -> {
                rr(ctx, cx - h * 0.92F, cy - h * 0.52F, size * 0.92F, size * 0.72F, h * 0.18F, color);
                ring(ctx, cx, cy + h * 0.06F, h * 0.28F, th, color);
                rr(ctx, cx - h * 0.30F, cy - h * 0.76F, size * 0.30F, size * 0.18F, h * 0.06F, color);
            }
            case VIDEO -> {
                rr(ctx, cx - h * 0.92F, cy - h * 0.56F, size * 0.68F, size * 0.72F, h * 0.14F, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.72F, 0.40F, 1.0F, 0.26F, 1.0F, 0.74F, 0.72F, 0.60F}, color);
            }
            case AIRPLAY -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.66F, size * 0.86F, size * 0.62F, h * 0.12F, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.62F, 0.76F, 0.88F, 0.24F, 0.88F}, color);
            }
            case CAST -> {
                arc(ctx, cx - h * 0.60F, cy + h * 0.60F, h * 0.60F, 180.0F, 270.0F, th, color);
                arc(ctx, cx - h * 0.60F, cy + h * 0.60F, h * 0.94F, 180.0F, 270.0F, th, color);
                ci(ctx, cx - h * 0.60F, cy + h * 0.60F, th * 0.8F, color);
                line(ctx, cx - h * 0.40F, cy - h * 0.66F, cx + h * 0.86F, cy - h * 0.66F, th, color);
                line(ctx, cx + h * 0.86F, cy - h * 0.66F, cx + h * 0.86F, cy + h * 0.40F, th, color);
            }
            case WAVEFORM -> {
                line(ctx, cx - h * 0.92F, cy, cx - h * 0.60F, cy - h * 0.52F, th, color);
                line(ctx, cx - h * 0.60F, cy - h * 0.52F, cx - h * 0.28F, cy + h * 0.46F, th, color);
                line(ctx, cx - h * 0.28F, cy + h * 0.46F, cx + h * 0.04F, cy - h * 0.74F, th, color);
                line(ctx, cx + h * 0.04F, cy - h * 0.74F, cx + h * 0.36F, cy + h * 0.60F, th, color);
                line(ctx, cx + h * 0.36F, cy + h * 0.60F, cx + h * 0.64F, cy - h * 0.28F, th, color);
                line(ctx, cx + h * 0.64F, cy - h * 0.28F, cx + h * 0.92F, cy, th, color);
            }
            case SLIDERS -> {
                line(ctx, cx - h * 0.86F, cy - h * 0.44F, cx + h * 0.86F, cy - h * 0.44F, th, color);
                ci(ctx, cx - h * 0.20F, cy - h * 0.44F, h * 0.16F, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.44F, cx + h * 0.86F, cy + h * 0.44F, th, color);
                ci(ctx, cx + h * 0.34F, cy + h * 0.44F, h * 0.16F, color);
            }

            // --- Files ---
            case FOLDER, FOLDER_OPEN -> {
                if (glyph == FOLDER) {
                    fillp(ctx, cx - h, cy - h, size, new float[]{0.08F, 0.26F, 0.44F, 0.26F, 0.54F, 0.42F, 0.92F, 0.42F, 0.92F, 0.80F, 0.08F, 0.80F}, color);
                } else {
                    line(ctx, cx - h * 0.84F, cy + h * 0.60F, cx - h * 0.84F, cy - h * 0.20F, th, color);
                    line(ctx, cx - h * 0.84F, cy - h * 0.20F, cx - h * 0.30F, cy - h * 0.20F, th, color);
                    line(ctx, cx - h * 0.30F, cy - h * 0.20F, cx - h * 0.14F, cy - h * 0.44F, th, color);
                    line(ctx, cx - h * 0.14F, cy - h * 0.44F, cx + h * 0.62F, cy - h * 0.44F, th, color);
                    line(ctx, cx + h * 0.62F, cy - h * 0.44F, cx + h * 0.74F, cy - h * 0.20F, th, color);
                    line(ctx, cx + h * 0.74F, cy - h * 0.20F, cx + h * 0.86F, cy - h * 0.20F, th, color);
                    line(ctx, cx + h * 0.86F, cy - h * 0.20F, cx + h * 0.80F, cy + h * 0.60F, th, color);
                    line(ctx, cx + h * 0.80F, cy + h * 0.60F, cx - h * 0.84F, cy + h * 0.60F, th, color);
                }
            }
            case FILE, DOCUMENT -> {
                line(ctx, cx - h * 0.60F, cy - h * 0.86F, cx + h * 0.24F, cy - h * 0.86F, th, color);
                line(ctx, cx + h * 0.24F, cy - h * 0.86F, cx + h * 0.68F, cy - h * 0.40F, th, color);
                line(ctx, cx + h * 0.68F, cy - h * 0.40F, cx + h * 0.68F, cy + h * 0.86F, th, color);
                line(ctx, cx + h * 0.68F, cy + h * 0.86F, cx - h * 0.60F, cy + h * 0.86F, th, color);
                line(ctx, cx - h * 0.60F, cy + h * 0.86F, cx - h * 0.60F, cy - h * 0.86F, th, color);
                line(ctx, cx + h * 0.24F, cy - h * 0.86F, cx + h * 0.24F, cy - h * 0.40F, th, color);
                line(ctx, cx + h * 0.24F, cy - h * 0.40F, cx + h * 0.68F, cy - h * 0.40F, th, color);
                if (glyph == DOCUMENT) {
                    line(ctx, cx - h * 0.32F, cy + h * 0.10F, cx + h * 0.40F, cy + h * 0.10F, th * 0.8F, color);
                    line(ctx, cx - h * 0.32F, cy + h * 0.42F, cx + h * 0.40F, cy + h * 0.42F, th * 0.8F, color);
                    line(ctx, cx - h * 0.32F, cy + h * 0.74F, cx + h * 0.10F, cy + h * 0.74F, th * 0.8F, color);
                }
            }
            case IMAGE -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.72F, size * 0.86F, size * 0.72F, h * 0.14F, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.16F, 0.72F, 0.40F, 0.40F, 0.58F, 0.60F, 0.74F, 0.44F, 0.86F, 0.72F}, color);
                ci(ctx, cx + h * 0.42F, cy - h * 0.40F, h * 0.12F, color);
            }
            case DOWNLOAD -> {
                line(ctx, cx, cy - h * 0.86F, cx, cy + h * 0.24F, th, color);
                caret(ctx, cx, cy + h * 0.62F, size * 0.62F, th, color, 1);
                line(ctx, cx - h * 0.80F, cy + h * 0.88F, cx + h * 0.80F, cy + h * 0.88F, th, color);
            }
            case UPLOAD -> {
                line(ctx, cx, cy + h * 0.86F, cx, cy - h * 0.24F, th, color);
                caret(ctx, cx, cy - h * 0.62F, size * 0.62F, th, color, 0);
                line(ctx, cx - h * 0.80F, cy - h * 0.88F, cx + h * 0.80F, cy - h * 0.88F, th, color);
            }
            case SAVE -> {
                line(ctx, cx - h * 0.84F, cy - h * 0.20F, cx - h * 0.84F, cy + h * 0.84F, th, color);
                line(ctx, cx - h * 0.84F, cy + h * 0.84F, cx + h * 0.84F, cy + h * 0.84F, th, color);
                line(ctx, cx + h * 0.84F, cy + h * 0.84F, cx + h * 0.84F, cy - h * 0.44F, th, color);
                line(ctx, cx + h * 0.84F, cy - h * 0.44F, cx + h * 0.40F, cy - h * 0.86F, th, color);
                line(ctx, cx + h * 0.40F, cy - h * 0.86F, cx - h * 0.84F, cy - h * 0.86F, th, color);
                line(ctx, cx - h * 0.84F, cy - h * 0.86F, cx - h * 0.84F, cy - h * 0.20F, th, color);
                rr(ctx, cx - h * 0.46F, cy - h * 0.86F, size * 0.36F, size * 0.40F, h * 0.06F, color);
            }
            case TRASH -> {
                line(ctx, cx - h * 0.76F, cy - h * 0.56F, cx + h * 0.76F, cy - h * 0.56F, th, color);
                line(ctx, cx - h * 0.40F, cy - h * 0.56F, cx - h * 0.32F, cy - h * 0.86F, th, color);
                line(ctx, cx + h * 0.40F, cy - h * 0.56F, cx + h * 0.32F, cy - h * 0.86F, th, color);
                line(ctx, cx - h * 0.32F, cy - h * 0.86F, cx + h * 0.32F, cy - h * 0.86F, th, color);
                line(ctx, cx - h * 0.64F, cy - h * 0.56F, cx - h * 0.52F, cy + h * 0.86F, th, color);
                line(ctx, cx + h * 0.64F, cy - h * 0.56F, cx + h * 0.52F, cy + h * 0.86F, th, color);
                line(ctx, cx - h * 0.52F, cy + h * 0.86F, cx + h * 0.52F, cy + h * 0.86F, th, color);
            }
            case ARCHIVE -> {
                rr(ctx, cx - h * 0.80F, cy - h * 0.86F, size * 0.80F, size * 0.86F, h * 0.10F, color);
                rr(ctx, cx - h * 0.20F, cy - h * 0.86F, size * 0.22F, size * 0.30F, h * 0.06F, color);
                rr(ctx, cx - h * 0.20F, cy + h * 0.20F, size * 0.22F, size * 0.22F, h * 0.06F, color);
            }
            case COPY -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.86F, size * 0.60F, size * 0.60F, h * 0.12F, color);
                rr(ctx, cx - h * 0.10F, cy - h * 0.10F, size * 0.60F, size * 0.60F, h * 0.12F, color);
            }
            case PASTE -> {
                rr(ctx, cx - h * 0.72F, cy - h * 0.72F, size * 0.66F, size * 0.80F, h * 0.12F, color);
                rr(ctx, cx - h * 0.28F, cy - h * 0.94F, size * 0.28F, size * 0.24F, h * 0.08F, color);
            }
            case SCISSORS -> {
                line(ctx, cx - h * 0.62F, cy - h * 0.62F, cx + h * 0.62F, cy + h * 0.62F, th, color);
                line(ctx, cx + h * 0.62F, cy - h * 0.62F, cx - h * 0.62F, cy + h * 0.62F, th, color);
                ring(ctx, cx - h * 0.60F, cy + h * 0.72F, h * 0.24F, th, color);
                ring(ctx, cx + h * 0.60F, cy + h * 0.72F, h * 0.24F, th, color);
            }
            case LINK -> {
                arc(ctx, cx - h * 0.36F, cy, h * 0.42F, 40.0F, 320.0F, th, color);
                arc(ctx, cx + h * 0.36F, cy, h * 0.42F, 220.0F, 500.0F, th, color);
                line(ctx, cx - h * 0.24F, cy, cx + h * 0.24F, cy, th, color);
            }
            case UNLINK -> {
                arc(ctx, cx - h * 0.34F, cy, h * 0.36F, 90.0F, 270.0F, th, color);
                arc(ctx, cx + h * 0.34F, cy, h * 0.36F, 270.0F, 450.0F, th, color);
                line(ctx, cx - h * 0.18F, cy - h * 0.48F, cx + h * 0.18F, cy - h * 0.86F, th, color);
                line(ctx, cx - h * 0.18F, cy + h * 0.48F, cx + h * 0.18F, cy + h * 0.86F, th, color);
            }
            case PRINTER -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.18F, size * 0.86F, size * 0.52F, h * 0.12F, color);
                rr(ctx, cx - h * 0.60F, cy - h * 0.86F, size * 0.60F, size * 0.36F, h * 0.06F, color);
                rr(ctx, cx - h * 0.60F, cy + h * 0.34F, size * 0.60F, size * 0.48F, h * 0.06F, color);
            }
            case DISK, DRIVE -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.86F, size * 0.86F, size * 0.86F, h * 0.14F, color);
                rr(ctx, cx - h * 0.46F, cy - h * 0.86F, size * 0.46F, size * 0.36F, h * 0.05F, color);
                rr(ctx, cx - h * 0.58F, cy + h * 0.10F, size * 0.58F, size * 0.44F, h * 0.08F, color);
                if (glyph == DRIVE) ci(ctx, cx + h * 0.50F, cy + h * 0.60F, h * 0.10F, color);
            }
            case CLIPBOARD -> {
                rr(ctx, cx - h * 0.68F, cy - h * 0.76F, size * 0.68F, size * 0.84F, h * 0.12F, color);
                rr(ctx, cx - h * 0.26F, cy - h * 0.94F, size * 0.26F, size * 0.22F, h * 0.07F, color);
            }
            case BOOKMARK -> fillp(ctx, cx - h, cy - h, size, new float[]{0.26F, 0.08F, 0.74F, 0.08F, 0.74F, 0.94F, 0.50F, 0.70F, 0.26F, 0.94F}, color);

            // --- Interface ---
            case CLOSE -> {
                line(ctx, cx - h * 0.62F, cy - h * 0.62F, cx + h * 0.62F, cy + h * 0.62F, th, color);
                line(ctx, cx - h * 0.62F, cy + h * 0.62F, cx + h * 0.62F, cy - h * 0.62F, th, color);
            }
            case MINIMISE -> line(ctx, cx - h * 0.62F, cy, cx + h * 0.62F, cy, th, color);
            case MAXIMISE -> {
                line(ctx, cx - h * 0.58F, cy - h * 0.58F, cx + h * 0.58F, cy - h * 0.58F, th, color);
                line(ctx, cx + h * 0.58F, cy - h * 0.58F, cx + h * 0.58F, cy + h * 0.58F, th, color);
            }
            case CHEVRON_UP -> caret(ctx, cx, cy + h * 0.12F, size, th, color, 0);
            case CHEVRON_DOWN -> caret(ctx, cx, cy - h * 0.12F, size, th, color, 1);
            case CHEVRON_LEFT -> caret(ctx, cx + h * 0.12F, cy, size, th, color, 2);
            case CHEVRON_RIGHT -> caret(ctx, cx - h * 0.12F, cy, size, th, color, 3);
            case ARROW_UP -> arrow(ctx, cx, cy, size, th, color, 0);
            case ARROW_DOWN -> arrow(ctx, cx, cy, size, th, color, 1);
            case ARROW_LEFT -> arrow(ctx, cx, cy, size, th, color, 2);
            case ARROW_RIGHT -> arrow(ctx, cx, cy, size, th, color, 3);
            case PLUS -> MacPaths.cross(ctx, cx, cy, size * 0.78F, th, color, true, true);
            case MINUS -> MacPaths.cross(ctx, cx, cy, size * 0.78F, th, color, false, true);
            case CHECK -> {
                line(ctx, cx - h * 0.62F, cy + h * 0.06F, cx - h * 0.14F, cy + h * 0.52F, th * 1.15F, color);
                line(ctx, cx - h * 0.14F, cy + h * 0.52F, cx + h * 0.66F, cy - h * 0.52F, th * 1.15F, color);
            }
            case INFO, QUESTION, WARNING -> {
                ring(ctx, cx, cy, h * 0.86F, th, color);
                if (glyph == INFO) {
                    line(ctx, cx, cy - h * 0.24F, cx, cy + h * 0.52F, th, color);
                    ci(ctx, cx, cy - h * 0.54F, th * 0.8F, color);
                } else if (glyph == QUESTION) {
                    arc(ctx, cx, cy - h * 0.24F, h * 0.26F, 180.0F, 20.0F, th, color);
                    line(ctx, cx, cy + h * 0.06F, cx, cy + h * 0.24F, th, color);
                    ci(ctx, cx, cy + h * 0.54F, th * 0.8F, color);
                } else {
                    line(ctx, cx, cy - h * 0.48F, cx, cy + h * 0.14F, th, color);
                    ci(ctx, cx, cy + h * 0.50F, th * 0.8F, color);
                }
            }
            case GEAR, GEAR_ALT -> {
                ci(ctx, cx, cy, h * 0.26F, color);
                ring(ctx, cx, cy, h * 0.56F, th, color);
                int teeth = glyph == GEAR ? 8 : 6;
                for (int i = 0; i < teeth; i++) {
                    double a = Math.toRadians(i * (360.0 / teeth));
                    float x1 = cx + (float) Math.cos(a) * h * 0.54F;
                    float y1 = cy + (float) Math.sin(a) * h * 0.54F;
                    float x2 = cx + (float) Math.cos(a) * h * 0.86F;
                    float y2 = cy + (float) Math.sin(a) * h * 0.86F;
                    line(ctx, x1, y1, x2, y2, th * 1.6F, color);
                }
            }
            case GRID -> {
                for (int i = 0; i < 2; i++) {
                    for (int j = 0; j < 2; j++) {
                        rr(ctx, cx - h * 0.80F + i * h * 0.90F, cy - h * 0.80F + j * h * 0.90F,
                            h * 0.66F, h * 0.66F, h * 0.14F, color);
                    }
                }
            }
            case LIST_VIEW -> {
                for (int i = 0; i < 3; i++) {
                    float y = cy - h * 0.52F + i * h * 0.52F;
                    ci(ctx, cx - h * 0.68F, y, th * 0.85F, color);
                    line(ctx, cx - h * 0.34F, y, cx + h * 0.78F, y, th, color);
                }
            }
            case COLUMNS -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.62F, size * 0.24F, size * 0.62F, h * 0.08F, color);
                rr(ctx, cx - h * 0.34F, cy - h * 0.62F, size * 0.24F, size * 0.62F, h * 0.08F, color);
                rr(ctx, cx + h * 0.18F, cy - h * 0.62F, size * 0.24F, size * 0.62F, h * 0.08F, color);
            }
            case SIDEBAR -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.72F, size * 0.86F, size * 0.72F, h * 0.12F, color);
                rr(ctx, cx - h * 0.70F, cy - h * 0.56F, size * 0.24F, size * 0.56F, h * 0.06F, color);
            }
            case ELLIPSIS -> dots(ctx, cx, cy, size * 0.30F, th * 0.95F, color, 3, false);
            case ELLIPSIS_V -> dots(ctx, cx, cy, size * 0.30F, th * 0.95F, color, 3, true);
            case DRAG -> dots(ctx, cx, cy, size * 0.42F, th * 0.9F, color, 3, false);
            case EXPAND -> {
                line(ctx, cx - h * 0.70F, cy - h * 0.70F, cx - h * 0.24F, cy - h * 0.24F, th, color);
                line(ctx, cx - h * 0.70F, cy - h * 0.70F, cx - h * 0.70F, cy - h * 0.34F, th, color);
                line(ctx, cx - h * 0.70F, cy - h * 0.70F, cx - h * 0.34F, cy - h * 0.70F, th, color);
                line(ctx, cx + h * 0.70F, cy + h * 0.70F, cx + h * 0.24F, cy + h * 0.24F, th, color);
                line(ctx, cx + h * 0.70F, cy + h * 0.70F, cx + h * 0.70F, cy + h * 0.34F, th, color);
                line(ctx, cx + h * 0.70F, cy + h * 0.70F, cx + h * 0.34F, cy + h * 0.70F, th, color);
            }
            case REFRESH -> {
                arc(ctx, cx, cy, h * 0.70F, -40.0F, 250.0F, th, color);
                caret(ctx, cx + h * 0.58F, cy - h * 0.52F, size * 0.52F, th, color, 3);
            }
            case SEARCH -> {
                ring(ctx, cx - h * 0.14F, cy - h * 0.14F, h * 0.52F, th, color);
                line(ctx, cx + h * 0.24F, cy + h * 0.24F, cx + h * 0.76F, cy + h * 0.76F, th, color);
            }
            case FILTER -> {
                line(ctx, cx - h * 0.80F, cy - h * 0.54F, cx + h * 0.80F, cy - h * 0.54F, th, color);
                line(ctx, cx - h * 0.50F, cy - h * 0.02F, cx + h * 0.50F, cy - h * 0.02F, th, color);
                line(ctx, cx - h * 0.22F, cy + h * 0.50F, cx + h * 0.22F, cy + h * 0.50F, th, color);
            }
            case SORT -> {
                line(ctx, cx - h * 0.62F, cy - h * 0.62F, cx + h * 0.62F, cy - h * 0.62F, th, color);
                line(ctx, cx - h * 0.36F, cy - h * 0.06F, cx + h * 0.36F, cy - h * 0.06F, th, color);
                line(ctx, cx - h * 0.12F, cy + h * 0.50F, cx + h * 0.12F, cy + h * 0.50F, th, color);
            }
            case STAR -> MacPaths.star(ctx, cx, cy, h * 0.92F, 5, 0.44F, color);
            case STAR_FILLED -> {
                MacPaths.star(ctx, cx, cy, h * 0.92F, 5, 0.44F, color);
                ci(ctx, cx, cy, h * 0.16F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case HEART, HEART_FILLED -> {
                float[] pts = {0.50F, 0.92F, 0.12F, 0.52F, 0.06F, 0.28F, 0.24F, 0.10F, 0.50F, 0.26F,
                    0.76F, 0.10F, 0.94F, 0.28F, 0.88F, 0.52F};
                fillp(ctx, cx - h, cy - h, size, pts, color);
                if (glyph == HEART) {
                    fillp(ctx, cx - h * 0.42F, cy - h * 0.32F, size * 0.42F, new float[]{0.30F, 0.30F, 0.62F, 0.42F, 0.30F, 0.70F}, 0x00000000);
                }
            }
            case EYE -> {
                arc(ctx, cx, cy, h * 0.62F, 200.0F, 340.0F, th, color);
                arc(ctx, cx, cy, h * 0.62F, 20.0F, 160.0F, th, color);
                ci(ctx, cx, cy, h * 0.24F, color);
            }
            case EYE_OFF -> {
                arc(ctx, cx, cy, h * 0.62F, 200.0F, 340.0F, th, color);
                ci(ctx, cx, cy, h * 0.22F, color);
                line(ctx, cx - h, cy + h, cx + h, cy - h, th * 1.25F, color);
            }
            case EDIT -> {
                line(ctx, cx - h * 0.70F, cy + h * 0.70F, cx + h * 0.40F, cy - h * 0.70F, th * 1.5F, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.86F, cx - h * 0.50F, cy + h * 0.78F, th, color);
            }
            case ERASER -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.18F, 0.62F, 0.56F, 0.18F, 0.86F, 0.44F, 0.46F, 0.86F}, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.86F, cx + h * 0.86F, cy + h * 0.86F, th, color);
            }
            case UNDO, REDO -> {
                boolean back = glyph == UNDO;
                float d = back ? -1.0F : 1.0F;
                arc(ctx, cx, cy - h * 0.10F, h * 0.62F, back ? 200.0F : -20.0F, back ? 340.0F : 160.0F, th, color);
                caret(ctx, cx + d * h * 0.66F, cy - h * 0.42F, size * 0.5F, th, color, back ? 2 : 3);
            }
            case CROP -> {
                line(ctx, cx - h * 0.46F, cy - h * 0.92F, cx - h * 0.46F, cy + h * 0.46F, th, color);
                line(ctx, cx - h * 0.46F, cy + h * 0.46F, cx + h * 0.92F, cy + h * 0.46F, th, color);
                line(ctx, cx + h * 0.46F, cy - h * 0.92F, cx + h * 0.46F, cy + h * 0.92F, th * 0.7F, color);
                line(ctx, cx - h * 0.92F, cy - h * 0.46F, cx + h * 0.92F, cy - h * 0.46F, th * 0.7F, color);
            }
            case PALETTE -> {
                arc(ctx, cx, cy, h * 0.72F, -20.0F, 200.0F, th * 2.6F, color);
                ci(ctx, cx - h * 0.30F, cy - h * 0.34F, h * 0.11F, color);
                ci(ctx, cx + h * 0.10F, cy - h * 0.46F, h * 0.11F, color);
                ci(ctx, cx + h * 0.42F, cy - h * 0.10F, h * 0.11F, color);
                ci(ctx, cx - h * 0.10F, cy + h * 0.18F, h * 0.11F, color);
            }
            case TEXT -> {
                line(ctx, cx - h * 0.60F, cy - h * 0.62F, cx + h * 0.60F, cy - h * 0.62F, th, color);
                line(ctx, cx, cy - h * 0.62F, cx, cy + h * 0.62F, th, color);
            }
            case BOLD -> {
                line(ctx, cx - h * 0.30F, cy - h * 0.68F, cx - h * 0.30F, cy + h * 0.68F, th * 1.2F, color);
                arc(ctx, cx - h * 0.30F, cy - h * 0.36F, h * 0.32F, -90.0F, 90.0F, th * 1.1F, color);
                arc(ctx, cx - h * 0.30F, cy + h * 0.36F, h * 0.32F, -90.0F, 90.0F, th * 1.1F, color);
            }
            case ITALIC -> {
                line(ctx, cx - h * 0.36F, cy + h * 0.66F, cx + h * 0.30F, cy - h * 0.66F, th, color);
                line(ctx, cx - h * 0.62F, cy - h * 0.66F, cx + h * 0.30F, cy - h * 0.66F, th, color);
                line(ctx, cx - h * 0.30F, cy + h * 0.66F, cx + h * 0.62F, cy + h * 0.66F, th, color);
            }
            case UNDERLINE -> {
                line(ctx, cx - h * 0.46F, cy - h * 0.60F, cx - h * 0.46F, cy + h * 0.40F, th, color);
                line(ctx, cx - h * 0.46F, cy - h * 0.60F, cx + h * 0.46F, cy + h * 0.30F, th, color);
                line(ctx, cx + h * 0.46F, cy - h * 0.60F, cx + h * 0.46F, cy + h * 0.40F, th, color);
                line(ctx, cx - h * 0.66F, cy + h * 0.76F, cx + h * 0.66F, cy + h * 0.76F, th, color);
            }
            case ALIGN_LEFT, ALIGN_CENTER, ALIGN_RIGHT -> {
                for (int i = 0; i < 4; i++) {
                    float y = cy - h * 0.60F + i * h * 0.40F;
                    float len = (i == 3) ? size * 0.52F : size * 0.86F;
                    float x = switch (glyph) {
                        case ALIGN_CENTER -> cx - len * 0.5F;
                        case ALIGN_RIGHT -> cx + h * 0.86F - len;
                        default -> cx - h * 0.86F;
                    };
                    rr(ctx, x, y - th * 0.5F, len, th, th * 0.5F, color);
                }
            }
            case TOGGLE_ON, TOGGLE_OFF -> {
                float w = size * 0.94F;
                float hh = size * 0.52F;
                MacCanvas.roundRect(ctx, cx - w * 0.5F, cy - hh * 0.5F, w, hh, hh * 0.5F, color);
                if (glyph == TOGGLE_ON) {
                    ci(ctx, cx + w * 0.24F, cy, hh * 0.36F, 0xFF000000 | (color & 0xFFFFFF));
                } else {
                    ci(ctx, cx - w * 0.24F, cy, hh * 0.36F, 0xFF000000 | (color & 0xFFFFFF));
                }
            }
            case TABS -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.60F, size * 0.44F, size * 0.30F, h * 0.08F, color);
                rr(ctx, cx - h * 0.30F, cy - h * 0.36F, size * 0.44F, size * 0.76F, h * 0.10F, color);
            }
            case WINDOW -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.68F, size * 0.86F, size * 0.86F, h * 0.14F, color);
                line(ctx, cx - h * 0.86F, cy - h * 0.30F, cx + h * 0.86F, cy - h * 0.30F, th, color);
                ci(ctx, cx - h * 0.62F, cy - h * 0.48F, h * 0.07F, color);
            }
            case FULLSCREEN -> {
                line(ctx, cx - h * 0.76F, cy - h * 0.34F, cx - h * 0.76F, cy - h * 0.76F, th, color);
                line(ctx, cx - h * 0.76F, cy - h * 0.76F, cx - h * 0.34F, cy - h * 0.76F, th, color);
                line(ctx, cx + h * 0.76F, cy - h * 0.34F, cx + h * 0.76F, cy - h * 0.76F, th, color);
                line(ctx, cx + h * 0.76F, cy - h * 0.76F, cx + h * 0.34F, cy - h * 0.76F, th, color);
                line(ctx, cx - h * 0.76F, cy + h * 0.34F, cx - h * 0.76F, cy + h * 0.76F, th, color);
                line(ctx, cx - h * 0.76F, cy + h * 0.76F, cx - h * 0.34F, cy + h * 0.76F, th, color);
                line(ctx, cx + h * 0.76F, cy + h * 0.34F, cx + h * 0.76F, cy + h * 0.76F, th, color);
                line(ctx, cx + h * 0.76F, cy + h * 0.76F, cx + h * 0.34F, cy + h * 0.76F, th, color);
            }
            case ZOOM_IN, ZOOM_OUT -> {
                ring(ctx, cx - h * 0.14F, cy - h * 0.14F, h * 0.52F, th, color);
                line(ctx, cx + h * 0.24F, cy + h * 0.24F, cx + h * 0.76F, cy + h * 0.76F, th, color);
                MacPaths.cross(ctx, cx - h * 0.14F, cy - h * 0.14F, h * 0.44F, th, color, glyph == ZOOM_IN, true);
            }
            case CURSOR -> MacIcons.cursorArrow(ctx, cx - h * 0.42F, cy - h * 0.80F, size * 1.30F, color, 0x00000000);
            case TOOLTIP -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.14F, size * 0.86F, size * 0.52F, h * 0.12F, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.24F, 0.38F, 0.44F, 0.38F, 0.34F, 0.12F}, color);
            }
            case SPINNER -> {
                arc(ctx, cx, cy, h * 0.72F, -80.0F, 150.0F, th, color);
                arc(ctx, cx, cy, h * 0.72F, 100.0F, 240.0F, th, color);
            }

            // --- Apps ---
            case GLOBE -> {
                ring(ctx, cx, cy, h * 0.86F, th, color);
                line(ctx, cx - h * 0.86F, cy, cx + h * 0.86F, cy, th, color);
                arc(ctx, cx, cy, h * 0.86F, 0.0F, 180.0F, th, color);
                line(ctx, cx, cy - h * 0.86F, cx, cy + h * 0.86F, th, color);
            }
            case MAP -> {
                line(ctx, cx - h * 0.86F, cy - h * 0.56F, cx - h * 0.30F, cy - h * 0.76F, th, color);
                line(ctx, cx - h * 0.30F, cy - h * 0.76F, cx + h * 0.30F, cy - h * 0.52F, th, color);
                line(ctx, cx + h * 0.30F, cy - h * 0.52F, cx + h * 0.86F, cy - h * 0.72F, th, color);
                line(ctx, cx + h * 0.86F, cy - h * 0.72F, cx + h * 0.86F, cy + h * 0.60F, th, color);
                line(ctx, cx + h * 0.86F, cy + h * 0.60F, cx + h * 0.30F, cy + h * 0.80F, th, color);
                line(ctx, cx + h * 0.30F, cy + h * 0.80F, cx - h * 0.30F, cy + h * 0.56F, th, color);
                line(ctx, cx - h * 0.30F, cy + h * 0.56F, cx - h * 0.86F, cy + h * 0.76F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.76F, cx - h * 0.86F, cy - h * 0.56F, th, color);
                line(ctx, cx - h * 0.30F, cy - h * 0.76F, cx - h * 0.30F, cy + h * 0.56F, th * 0.7F, color);
                line(ctx, cx + h * 0.30F, cy - h * 0.52F, cx + h * 0.30F, cy + h * 0.80F, th * 0.7F, color);
            }
            case COMPASS, NAVIGATION -> {
                ring(ctx, cx, cy, h * 0.86F, th, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.66F, 0.30F, 0.44F, 0.62F, 0.34F, 0.70F, 0.56F, 0.38F}, color);
            }
            case LOCATION -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.86F, 0.44F, 0.50F, 0.96F, 0.14F, 0.44F}, color);
                ci(ctx, cx, cy - h * 0.36F, h * 0.18F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case HOME -> {
                line(ctx, cx - h * 0.86F, cy - h * 0.06F, cx, cy - h * 0.86F, th, color);
                line(ctx, cx, cy - h * 0.86F, cx + h * 0.86F, cy - h * 0.06F, th, color);
                line(ctx, cx - h * 0.62F, cy - h * 0.24F, cx - h * 0.62F, cy + h * 0.82F, th, color);
                line(ctx, cx + h * 0.62F, cy - h * 0.24F, cx + h * 0.62F, cy + h * 0.82F, th, color);
                line(ctx, cx - h * 0.62F, cy + h * 0.82F, cx + h * 0.62F, cy + h * 0.82F, th, color);
                rr(ctx, cx - h * 0.16F, cy + h * 0.24F, size * 0.32F, size * 0.58F, h * 0.06F, color);
            }
            case BUILDING -> {
                rr(ctx, cx - h * 0.66F, cy - h * 0.86F, size * 0.44F, size * 0.86F, h * 0.08F, color);
                rr(ctx, cx + h * 0.06F, cy - h * 0.44F, size * 0.44F, size * 0.44F, h * 0.08F, color);
                ci(ctx, cx - h * 0.44F, cy - h * 0.62F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                ci(ctx, cx - h * 0.44F, cy - h * 0.26F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                ci(ctx, cx + h * 0.30F, cy - h * 0.22F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case BRIEFCASE -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.46F, size * 0.86F, size * 0.72F, h * 0.14F, color);
                line(ctx, cx - h * 0.72F, cy - h * 0.46F, cx - h * 0.46F, cy - h * 0.80F, th, color);
                line(ctx, cx - h * 0.46F, cy - h * 0.80F, cx + h * 0.46F, cy - h * 0.80F, th, color);
                line(ctx, cx + h * 0.46F, cy - h * 0.80F, cx + h * 0.72F, cy - h * 0.46F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.06F, cx + h * 0.86F, cy + h * 0.06F, th * 0.7F, color);
            }
            case CART -> {
                line(ctx, cx - h * 0.92F, cy - h * 0.72F, cx - h * 0.60F, cy - h * 0.72F, th, color);
                line(ctx, cx - h * 0.60F, cy - h * 0.72F, cx - h * 0.24F, cy + h * 0.42F, th, color);
                line(ctx, cx - h * 0.24F, cy + h * 0.42F, cx + h * 0.66F, cy + h * 0.42F, th, color);
                line(ctx, cx + h * 0.66F, cy + h * 0.42F, cx + h * 0.88F, cy - h * 0.38F, th, color);
                line(ctx, cx - h * 0.44F, cy - h * 0.38F, cx + h * 0.88F, cy - h * 0.38F, th, color);
                ci(ctx, cx - h * 0.10F, cy + h * 0.78F, th * 0.9F, color);
                ci(ctx, cx + h * 0.56F, cy + h * 0.78F, th * 0.9F, color);
            }
            case BAG -> {
                line(ctx, cx - h * 0.80F, cy - h * 0.50F, cx + h * 0.80F, cy - h * 0.50F, th, color);
                line(ctx, cx - h * 0.80F, cy - h * 0.50F, cx - h * 0.62F, cy + h * 0.86F, th, color);
                line(ctx, cx + h * 0.80F, cy - h * 0.50F, cx + h * 0.62F, cy + h * 0.86F, th, color);
                line(ctx, cx - h * 0.62F, cy + h * 0.86F, cx + h * 0.62F, cy + h * 0.86F, th, color);
                arc(ctx, cx, cy - h * 0.50F, h * 0.40F, 180.0F, 360.0F, th, color);
            }
            case GIFT -> {
                rr(ctx, cx - h * 0.82F, cy - h * 0.36F, size * 0.82F, size * 0.66F, h * 0.10F, color);
                rr(ctx, cx - h * 0.92F, cy - h * 0.66F, size * 0.92F, size * 0.28F, h * 0.08F, color);
                line(ctx, cx, cy - h * 0.66F, cx, cy + h * 0.86F, th, color);
                arc(ctx, cx - h * 0.26F, cy - h * 0.66F, h * 0.26F, 180.0F, 360.0F, th, color);
                arc(ctx, cx + h * 0.26F, cy - h * 0.66F, h * 0.26F, 180.0F, 360.0F, th, color);
            }
            case WALLET, CREDIT_CARD, RECEIPT -> {
                rr(ctx, cx - h * 0.90F, cy - h * 0.56F, size * 0.90F, size * 0.62F, h * 0.14F, color);
                if (glyph == CREDIT_CARD) {
                    line(ctx, cx - h * 0.90F, cy - h * 0.20F, cx + h * 0.90F, cy - h * 0.20F, th * 0.9F, color);
                    rr(ctx, cx - h * 0.70F, cy + h * 0.14F, size * 0.30F, size * 0.12F, h * 0.04F, color);
                } else if (glyph == WALLET) {
                    rr(ctx, cx + h * 0.24F, cy - h * 0.16F, size * 0.66F, size * 0.36F, h * 0.08F, color);
                } else {
                    for (int i = 0; i < 3; i++) line(ctx, cx - h * 0.66F, cy - h * 0.30F + i * h * 0.22F,
                        cx + h * 0.66F, cy - h * 0.30F + i * h * 0.22F, th * 0.7F, color);
                }
            }
            case CALENDAR -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.66F, size * 0.86F, size * 0.86F, h * 0.14F, color);
                line(ctx, cx - h * 0.86F, cy - h * 0.30F, cx + h * 0.86F, cy - h * 0.30F, th, color);
                line(ctx, cx - h * 0.50F, cy - h * 0.90F, cx - h * 0.50F, cy - h * 0.54F, th, color);
                line(ctx, cx + h * 0.50F, cy - h * 0.90F, cx + h * 0.50F, cy - h * 0.54F, th, color);
                for (int i = 0; i < 2; i++) {
                    for (int j = 0; j < 3; j++) {
                        ci(ctx, cx - h * 0.40F + i * h * 0.80F, cy + h * 0.02F + j * h * 0.28F, h * 0.09F, color);
                    }
                }
            }
            case CLOCK -> {
                ring(ctx, cx, cy, h * 0.86F, th, color);
                MacPaths.clockHands(ctx, cx, cy, h * 0.86F, th * 1.1F, color, 300.0F, 60.0F);
            }
            case TIMER, STOPWATCH -> {
                ring(ctx, cx, cy + h * 0.06F, h * 0.78F, th, color);
                line(ctx, cx, cy + h * 0.06F, cx, cy - h * 0.36F, th, color);
                line(ctx, cx, cy + h * 0.06F, cx + h * 0.34F, cy + h * 0.06F, th, color);
                if (glyph == STOPWATCH) {
                    line(ctx, cx, cy - h * 0.92F, cx, cy - h * 0.72F, th, color);
                    line(ctx, cx + h * 0.50F, cy - h * 0.56F, cx + h * 0.68F, cy - h * 0.74F, th, color);
                } else {
                    line(ctx, cx - h * 0.34F, cy - h * 0.86F, cx + h * 0.34F, cy - h * 0.86F, th, color);
                }
            }
            case MUSIC -> {
                line(ctx, cx + h * 0.34F, cy - h * 0.86F, cx + h * 0.34F, cy + h * 0.30F, th, color);
                line(ctx, cx + h * 0.34F, cy - h * 0.86F, cx - h * 0.56F, cy - h * 0.58F, th, color);
                line(ctx, cx - h * 0.56F, cy - h * 0.58F, cx - h * 0.56F, cy + h * 0.44F, th, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.10F, 0.62F, 0.34F, 0.54F, 0.34F, 0.86F, 0.10F, 0.94F}, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.44F, 0.50F, 0.68F, 0.42F, 0.68F, 0.74F, 0.44F, 0.82F}, color);
            }
            case PIANO -> {
                rr(ctx, cx - h * 0.86F, cy - h * 0.66F, size * 0.86F, size * 0.86F, h * 0.10F, color);
                for (int i = 0; i < 4; i++) {
                    line(ctx, cx - h * 0.56F + i * h * 0.42F, cy - h * 0.66F, cx - h * 0.56F + i * h * 0.42F,
                        cy + h * 0.20F, th * 0.8F, color);
                }
            }
            case NEWS -> {
                rr(ctx, cx - h * 0.90F, cy - h * 0.64F, size * 0.90F, size * 0.76F, h * 0.12F, color);
                rr(ctx, cx - h * 0.62F, cy - h * 0.36F, size * 0.36F, size * 0.36F, h * 0.06F, color);
                for (int i = 0; i < 3; i++) line(ctx, cx - h * 0.16F, cy - h * 0.32F + i * h * 0.24F,
                    cx + h * 0.62F, cy - h * 0.32F + i * h * 0.24F, th * 0.7F, color);
            }
            case WEATHER -> {
                arc(ctx, cx + h * 0.10F, cy - h * 0.10F, h * 0.44F, 180.0F, 360.0F, th, color);
                arc(ctx, cx - h * 0.14F, cy - h * 0.26F, h * 0.30F, 180.0F, 340.0F, th, color);
                arc(ctx, cx + h * 0.46F, cy - h * 0.26F, h * 0.30F, 200.0F, 360.0F, th, color);
                line(ctx, cx - h * 0.40F, cy + h * 0.24F, cx + h * 0.66F, cy + h * 0.24F, th, color);
                for (int i = 0; i < 3; i++) line(ctx, cx - h * 0.24F + i * h * 0.34F, cy + h * 0.46F,
                    cx - h * 0.34F + i * h * 0.34F, cy + h * 0.86F, th * 0.8F, color);
            }
            case TERMINAL -> {
                rr(ctx, cx - h * 0.90F, cy - h * 0.70F, size * 0.90F, size * 0.82F, h * 0.14F, color);
                line(ctx, cx - h * 0.62F, cy - h * 0.30F, cx - h * 0.30F, cy - h * 0.02F, th, color);
                line(ctx, cx - h * 0.62F, cy + h * 0.26F, cx - h * 0.30F, cy - h * 0.02F, th, color);
                line(ctx, cx - h * 0.06F, cy + h * 0.34F, cx + h * 0.56F, cy + h * 0.34F, th, color);
            }
            case CODE -> {
                line(ctx, cx - h * 0.20F, cy - h * 0.86F, cx - h * 0.54F, cy + h * 0.86F, th, color);
                line(ctx, cx + h * 0.40F, cy - h * 0.86F, cx + h * 0.06F, cy + h * 0.86F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.00F, cx - h * 0.44F, cy + h * 0.36F, th, color);
                line(ctx, cx - h * 0.44F, cy + h * 0.36F, cx - h * 0.86F, cy + h * 0.72F, th, color);
            }
            case BUG -> {
                rr(ctx, cx - h * 0.44F, cy - h * 0.56F, size * 0.44F, size * 0.94F, h * 0.26F, color);
                line(ctx, cx - h * 0.44F, cy - h * 0.20F, cx - h * 0.92F, cy - h * 0.44F, th, color);
                line(ctx, cx - h * 0.44F, cy + h * 0.10F, cx - h * 0.92F, cy + h * 0.10F, th, color);
                line(ctx, cx - h * 0.44F, cy + h * 0.40F, cx - h * 0.92F, cy + h * 0.64F, th, color);
                line(ctx, cx + h * 0.44F, cy - h * 0.20F, cx + h * 0.92F, cy - h * 0.44F, th, color);
                line(ctx, cx + h * 0.44F, cy + h * 0.10F, cx + h * 0.92F, cy + h * 0.10F, th, color);
                line(ctx, cx + h * 0.44F, cy + h * 0.40F, cx + h * 0.92F, cy + h * 0.64F, th, color);
                line(ctx, cx - h * 0.20F, cy - h * 0.72F, cx - h * 0.04F, cy - h * 0.92F, th, color);
                line(ctx, cx + h * 0.20F, cy - h * 0.72F, cx + h * 0.04F, cy - h * 0.92F, th, color);
            }
            case BRANCH, COMMIT -> {
                ci(ctx, cx - h * 0.52F, cy - h * 0.56F, h * 0.16F, color);
                ci(ctx, cx - h * 0.52F, cy + h * 0.56F, h * 0.16F, color);
                ci(ctx, cx + h * 0.52F, cy - h * 0.10F, h * 0.16F, color);
                line(ctx, cx - h * 0.52F, cy - h * 0.40F, cx - h * 0.52F, cy + h * 0.40F, th, color);
                line(ctx, cx - h * 0.36F, cy - h * 0.56F, cx + h * 0.36F, cy - h * 0.16F, th, color);
            }
            case DATABASE, SERVER -> {
                if (glyph == DATABASE) {
                    for (int i = 0; i < 3; i++) {
                        MacPaths.arc(ctx, cx, cy - h * 0.52F + i * h * 0.52F, h * 0.62F, 0.0F, 180.0F, th, color);
                        line(ctx, cx - h * 0.62F, cy - h * 0.52F + i * h * 0.52F, cx - h * 0.62F,
                            cy - h * 0.52F + i * h * 0.52F + h * 0.30F, th, color);
                        line(ctx, cx + h * 0.62F, cy - h * 0.52F + i * h * 0.52F, cx + h * 0.62F,
                            cy - h * 0.52F + i * h * 0.52F + h * 0.30F, th, color);
                    }
                    MacPaths.arc(ctx, cx, cy + h * 0.52F, h * 0.62F, 0.0F, 180.0F, th, color);
                } else {
                    // Stroked server rack: three slim slabs with slots and LEDs.
                    for (int i = 0; i < 3; i++) {
                        float top = cy - h * 0.80F + i * h * 0.56F;
                        rr(ctx, cx - h * 0.62F, top, size * 0.62F, h * 0.40F, h * 0.10F, color);
                        MacCanvas.roundRect(ctx, cx - h * 0.46F, top + h * 0.12F, h * 0.32F, Math.max(1.0F, th * 0.7F),
                            th * 0.35F, 0xFF000000 | (color & 0xFFFFFF));
                        ci(ctx, cx + h * 0.40F, top + h * 0.20F, Math.max(0.9F, th * 0.55F), color);
                    }
                }
            }
            case CLOUD, CLOUD_UP, CLOUD_DOWN -> {
                arc(ctx, cx - h * 0.20F, cy - h * 0.06F, h * 0.38F, 180.0F, 360.0F, th, color);
                arc(ctx, cx + h * 0.30F, cy - h * 0.20F, h * 0.26F, 200.0F, 360.0F, th, color);
                arc(ctx, cx - h * 0.54F, cy - h * 0.20F, h * 0.24F, 180.0F, 340.0F, th, color);
                line(ctx, cx - h * 0.78F, cy - h * 0.06F, cx + h * 0.66F, cy - h * 0.06F, th, color);
                if (glyph != CLOUD) {
                    int dir = glyph == CLOUD_UP ? 0 : 1;
                    line(ctx, cx, cy + h * 0.24F, cx, cy + h * 0.86F, th, color);
                    caret(ctx, cx, cy + (dir == 0 ? h * 0.48F : h * 0.62F), size * 0.5F, th, color, dir);
                }
            }
            case LAPTOP, DESKTOP, MOBILE -> {
                if (glyph == MOBILE) {
                    rr(ctx, cx - h * 0.46F, cy - h * 0.90F, size * 0.46F, size * 0.90F, h * 0.18F, color);
                    line(ctx, cx - h * 0.14F, cy + h * 0.72F, cx + h * 0.14F, cy + h * 0.72F, th, color);
                } else if (glyph == LAPTOP) {
                    rr(ctx, cx - h * 0.70F, cy - h * 0.72F, size * 0.70F, size * 0.72F, h * 0.10F, color);
                    line(ctx, cx - h * 0.92F, cy + h * 0.52F, cx + h * 0.92F, cy + h * 0.52F, th, color);
                } else {
                    rr(ctx, cx - h * 0.84F, cy - h * 0.72F, size * 0.84F, size * 0.62F, h * 0.12F, color);
                    line(ctx, cx - h * 0.30F, cy + h * 0.62F, cx + h * 0.30F, cy + h * 0.62F, th, color);
                    line(ctx, cx, cy - h * 0.10F, cx, cy + h * 0.62F, th, color);
                }
            }
            case KEYBOARD -> {
                rr(ctx, cx - h * 0.94F, cy - h * 0.46F, size * 0.94F, size * 0.62F, h * 0.12F, color);
                for (int i = 0; i < 4; i++) ci(ctx, cx - h * 0.66F + i * h * 0.44F, cy - h * 0.20F, h * 0.07F, color);
                rr(ctx, cx - h * 0.44F, cy + h * 0.10F, size * 0.44F, size * 0.12F, h * 0.04F, color);
            }
            case MOUSE -> {
                rr(ctx, cx - h * 0.46F, cy - h * 0.86F, size * 0.46F, size * 0.86F, h * 0.22F, color);
                line(ctx, cx, cy - h * 0.86F, cx, cy - h * 0.24F, th, color);
                line(ctx, cx, cy - h * 0.24F, cx, cy + h * 0.86F, th * 0.7F, color);
            }
            case GAMEPAD, JOYSTICK -> {
                if (glyph == JOYSTICK) {
                    ci(ctx, cx, cy - h * 0.30F, h * 0.24F, color);
                    line(ctx, cx, cy - h * 0.06F, cx, cy + h * 0.46F, th * 1.4F, color);
                    rr(ctx, cx - h * 0.66F, cy + h * 0.46F, size * 0.66F, size * 0.28F, h * 0.12F, color);
                } else {
                    fillp(ctx, cx - h, cy - h, size, new float[]{0.04F, 0.52F, 0.16F, 0.20F, 0.40F, 0.20F, 0.52F, 0.40F, 0.68F, 0.40F, 0.80F, 0.20F, 0.96F, 0.20F, 0.98F, 0.60F, 0.84F, 0.80F, 0.70F, 0.68F, 0.30F, 0.68F, 0.16F, 0.80F}, color);
                    ci(ctx, cx - h * 0.34F, cy, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                    ci(ctx, cx + h * 0.34F, cy + h * 0.12F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                }
            }

            // --- People ---
            case PERSON, PERSON_ADD, PEOPLE -> {
                ci(ctx, cx - (glyph == PEOPLE ? h * 0.34F : 0.0F), cy - h * 0.42F, h * 0.26F, color);
                arc(ctx, cx - (glyph == PEOPLE ? h * 0.34F : 0.0F), cy + h * 0.62F, h * 0.52F, 180.0F, 360.0F, th * 1.4F, color);
                if (glyph == PEOPLE) {
                    ci(ctx, cx + h * 0.46F, cy - h * 0.30F, h * 0.20F, color);
                    arc(ctx, cx + h * 0.46F, cy + h * 0.62F, h * 0.40F, 200.0F, 340.0F, th * 1.1F, color);
                } else if (glyph == PERSON_ADD) {
                    MacPaths.cross(ctx, cx + h * 0.62F, cy - h * 0.42F, h * 0.52F, th, color, true, true);
                }
            }
            case CHAT -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.06F, 0.16F, 0.94F, 0.16F, 0.94F, 0.66F, 0.46F, 0.66F, 0.26F, 0.90F, 0.30F, 0.66F, 0.06F, 0.66F}, color);
                for (int i = 0; i < 3; i++) ci(ctx, cx - h * 0.36F + i * h * 0.36F, cy - h * 0.10F, h * 0.07F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case MAIL -> {
                rr(ctx, cx - h * 0.90F, cy - h * 0.52F, size * 0.90F, size * 0.64F, h * 0.12F, color);
                line(ctx, cx - h * 0.90F, cy - h * 0.52F, cx, cy + h * 0.10F, th, color);
                line(ctx, cx + h * 0.90F, cy - h * 0.52F, cx, cy + h * 0.10F, th, color);
            }
            case SEND -> fillp(ctx, cx - h, cy - h, size, new float[]{0.94F, 0.10F, 0.06F, 0.52F, 0.62F, 0.62F, 0.06F, 0.90F, 0.94F, 0.50F}, color);
            case PHONE -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.24F, 0.06F, 0.40F, 0.22F, 0.44F, 0.42F, 0.58F, 0.56F, 0.78F, 0.60F, 0.94F, 0.76F, 0.76F, 0.94F, 0.56F, 0.90F, 0.30F, 0.70F, 0.10F, 0.44F, 0.06F, 0.24F}, color);
            }
            case AT -> {
                ring(ctx, cx, cy, h * 0.76F, th, color);
                ring(ctx, cx, cy, h * 0.28F, th, color);
                line(ctx, cx + h * 0.28F, cy - h * 0.28F, cx + h * 0.28F, cy + h * 0.28F, th, color);
                line(ctx, cx + h * 0.28F, cy + h * 0.28F, cx + h * 0.52F, cy + h * 0.46F, th, color);
            }
            case HANDSHAKE -> {
                line(ctx, cx - h * 0.90F, cy - h * 0.10F, cx - h * 0.40F, cy - h * 0.50F, th, color);
                line(ctx, cx + h * 0.90F, cy - h * 0.10F, cx + h * 0.40F, cy - h * 0.50F, th, color);
                line(ctx, cx - h * 0.40F, cy - h * 0.50F, cx, cy - h * 0.16F, th, color);
                line(ctx, cx + h * 0.40F, cy - h * 0.50F, cx, cy - h * 0.16F, th, color);
                line(ctx, cx, cy - h * 0.16F, cx, cy + h * 0.70F, th, color);
            }
            case CROWN -> fillp(ctx, cx - h, cy - h, size, new float[]{0.06F, 0.30F, 0.24F, 0.78F, 0.50F, 0.44F, 0.76F, 0.78F, 0.94F, 0.30F, 0.86F, 0.86F, 0.14F, 0.86F}, color);

            // --- Nature / misc ---
            case MOUNTAIN -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.02F, 0.90F, 0.34F, 0.26F, 0.62F, 0.90F}, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.46F, 0.90F, 0.72F, 0.42F, 0.98F, 0.90F}, color);
            }
            case WAVE -> {
                arc(ctx, cx - h * 0.44F, cy - h * 0.28F, h * 0.44F, 200.0F, 340.0F, th, color);
                arc(ctx, cx + h * 0.44F, cy - h * 0.28F, h * 0.44F, 200.0F, 340.0F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.36F, cx + h * 0.86F, cy + h * 0.36F, th, color);
                line(ctx, cx - h * 0.86F, cy + h * 0.70F, cx + h * 0.86F, cy + h * 0.70F, th, color);
            }
            case DROPLET -> fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.86F, 0.56F, 0.50F, 0.96F, 0.14F, 0.56F}, color);
            case SNOWFLAKE -> {
                for (int i = 0; i < 3; i++) {
                    double a = Math.toRadians(i * 60.0);
                    float dx = (float) Math.cos(a) * h * 0.86F;
                    float dy = (float) Math.sin(a) * h * 0.86F;
                    line(ctx, cx - dx, cy - dy, cx + dx, cy + dy, th, color);
                    line(ctx, cx + dx * 0.55F, cy + dy * 0.55F, cx + dx * 0.55F - dy * 0.22F, cy + dy * 0.55F + dx * 0.22F, th * 0.8F, color);
                }
            }
            case FIRE -> fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.02F, 0.76F, 0.40F, 0.86F, 0.74F, 0.50F, 0.98F, 0.14F, 0.74F, 0.26F, 0.42F}, color);
            case BOLT -> fillp(ctx, cx - h, cy - h, size, new float[]{0.56F, 0.02F, 0.24F, 0.56F, 0.46F, 0.56F, 0.38F, 0.98F, 0.74F, 0.40F, 0.50F, 0.40F}, color);
            case WIND -> {
                for (int i = 0; i < 3; i++) {
                    float y = cy - h * 0.46F + i * h * 0.46F;
                    float len = size * (0.44F + i * 0.16F);
                    rr(ctx, cx - h * 0.80F, y - th * 0.5F, len, th, th * 0.5F, color);
                    arc(ctx, cx - h * 0.80F + len + h * 0.08F, y, h * 0.10F, -90.0F, 90.0F, th, color);
                }
            }
            case TREE -> {
                line(ctx, cx, cy - h * 0.10F, cx, cy + h * 0.86F, th * 1.2F, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.84F, 0.50F, 0.16F, 0.50F}, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.26F, 0.94F, 0.74F, 0.06F, 0.74F}, color);
            }
            case LEAF -> fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.86F, 0.24F, 0.92F, 0.56F, 0.50F, 0.96F, 0.10F, 0.60F, 0.16F, 0.28F}, color);
            case FLOWER -> {
                for (int i = 0; i < 5; i++) {
                    double a = Math.toRadians(i * 72.0 - 90.0);
                    ci(ctx, cx + (float) Math.cos(a) * h * 0.40F, cy + (float) Math.sin(a) * h * 0.40F, h * 0.24F, color);
                }
                ci(ctx, cx, cy, h * 0.18F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case SPARKLE, MAGIC -> {
                MacPaths.star(ctx, cx, cy, h * 0.94F, 4, 0.24F, color);
                if (glyph == MAGIC) {
                    ci(ctx, cx + h * 0.62F, cy - h * 0.62F, h * 0.12F, color);
                    ci(ctx, cx - h * 0.66F, cy + h * 0.44F, h * 0.09F, color);
                }
            }
            case GEM, DIAMOND -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.24F, 0.24F, 0.76F, 0.24F, 0.94F, 0.48F, 0.50F, 0.94F, 0.06F, 0.48F}, color);
                line(ctx, cx - h * 0.26F, cy - h * 0.52F, cx, cy - h * 0.06F, th * 0.7F, 0xFF000000 | (color & 0xFFFFFF));
                line(ctx, cx + h * 0.26F, cy - h * 0.52F, cx, cy - h * 0.06F, th * 0.7F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case CUBE -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.04F, 0.94F, 0.28F, 0.94F, 0.72F, 0.50F, 0.96F, 0.06F, 0.72F, 0.06F, 0.28F}, color);
                line(ctx, cx - h * 0.44F, cy - h * 0.22F, cx, cy + h * 0.02F, th * 0.7F, 0xFF000000 | (color & 0xFFFFFF));
                line(ctx, cx + h * 0.44F, cy - h * 0.22F, cx, cy + h * 0.02F, th * 0.7F, 0xFF000000 | (color & 0xFFFFFF));
                line(ctx, cx, cy + h * 0.02F, cx, cy + h * 0.46F, th * 0.7F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case LAYERS -> {
                for (int i = 0; i < 3; i++) {
                    fillp(ctx, cx - h, cy - h, size, new float[]{
                        0.50F, 0.10F + i * 0.30F, 0.94F, 0.30F + i * 0.30F, 0.50F, 0.50F + i * 0.30F, 0.06F, 0.30F + i * 0.30F
                    }, color);
                }
            }
            case PACKAGE -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.26F, 0.26F, 0.74F, 0.26F, 0.74F, 0.92F, 0.26F, 0.92F}, color);
                line(ctx, cx - h * 0.24F, cy - h * 0.24F, cx + h * 0.24F, cy - h * 0.24F, th, 0xFF000000 | (color & 0xFFFFFF));
            }
            case ROCKET -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.02F, 0.74F, 0.34F, 0.74F, 0.70F, 0.50F, 0.92F, 0.26F, 0.70F, 0.26F, 0.34F}, color);
                line(ctx, cx - h * 0.24F, cy + h * 0.20F, cx - h * 0.60F, cy + h * 0.66F, th, color);
                line(ctx, cx + h * 0.24F, cy + h * 0.20F, cx + h * 0.60F, cy + h * 0.66F, th, color);
                ci(ctx, cx, cy - h * 0.28F, h * 0.11F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case PLANE -> fillp(ctx, cx - h, cy - h, size, new float[]{0.94F, 0.50F, 0.50F, 0.20F, 0.34F, 0.20F, 0.46F, 0.50F, 0.06F, 0.76F, 0.30F, 0.80F, 0.50F, 0.62F, 0.94F, 0.50F}, color);
            case CAR -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.10F, 0.62F, 0.20F, 0.34F, 0.36F, 0.34F, 0.46F, 0.16F, 0.70F, 0.16F, 0.82F, 0.34F, 0.94F, 0.38F, 0.94F, 0.62F}, color);
                ci(ctx, cx - h * 0.48F, cy + h * 0.68F, h * 0.16F, color);
                ci(ctx, cx + h * 0.48F, cy + h * 0.68F, h * 0.16F, color);
            }
            case SHIP -> {
                fillp(ctx, cx - h, cy - h, size, new float[]{0.06F, 0.54F, 0.94F, 0.54F, 0.78F, 0.86F, 0.22F, 0.86F}, color);
                line(ctx, cx, cy - h * 0.86F, cx, cy + h * 0.44F, th, color);
                line(ctx, cx, cy - h * 0.80F, cx + h * 0.40F, cy + h * 0.30F, th, color);
            }
            case TROPHY, MEDAL -> {
                if (glyph == TROPHY) {
                    fillp(ctx, cx - h, cy - h, size, new float[]{0.24F, 0.10F, 0.76F, 0.10F, 0.70F, 0.56F, 0.50F, 0.72F, 0.30F, 0.56F}, color);
                    line(ctx, cx - h * 0.24F, cy + h * 0.16F, cx - h * 0.60F, cy - h * 0.14F, th, color);
                    line(ctx, cx + h * 0.24F, cy + h * 0.16F, cx + h * 0.60F, cy - h * 0.14F, th, color);
                    line(ctx, cx, cy + h * 0.72F, cx, cy + h * 0.90F, th, color);
                    line(ctx, cx - h * 0.30F, cy + h * 0.90F, cx + h * 0.30F, cy + h * 0.90F, th, color);
                } else {
                    ci(ctx, cx, cy - h * 0.30F, h * 0.50F, color);
                    MacPaths.star(ctx, cx, cy - h * 0.30F, h * 0.24F, 5, 0.45F, 0xFF000000 | (color & 0xFFFFFF));
                    line(ctx, cx - h * 0.24F, cy + h * 0.16F, cx - h * 0.40F, cy + h * 0.90F, th, color);
                    line(ctx, cx + h * 0.24F, cy + h * 0.16F, cx + h * 0.40F, cy + h * 0.90F, th, color);
                }
            }
            case FLAG -> {
                line(ctx, cx - h * 0.62F, cy - h * 0.90F, cx - h * 0.62F, cy + h * 0.90F, th, color);
                fillp(ctx, cx - h, cy - h, size, new float[]{0.62F, 0.10F, 0.94F, 0.30F, 0.62F, 0.52F}, color);
            }
            case DICE -> {
                rr(ctx, cx - h * 0.80F, cy - h * 0.80F, size * 0.80F, size * 0.80F, h * 0.20F, color);
                ci(ctx, cx - h * 0.36F, cy - h * 0.36F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                ci(ctx, cx + h * 0.36F, cy + h * 0.36F, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
                ci(ctx, cx, cy, h * 0.10F, 0xFF000000 | (color & 0xFFFFFF));
            }
            case TARGET, CROSSHAIR -> {
                ring(ctx, cx, cy, h * 0.80F, th, color);
                ci(ctx, cx, cy, h * 0.12F, color);
                if (glyph == CROSSHAIR) {
                    line(ctx, cx - h * 0.98F, cy, cx - h * 0.52F, cy, th, color);
                    line(ctx, cx + h * 0.52F, cy, cx + h * 0.98F, cy, th, color);
                    line(ctx, cx, cy - h * 0.98F, cx, cy - h * 0.52F, th, color);
                    line(ctx, cx, cy + h * 0.52F, cx, cy + h * 0.98F, th, color);
                } else {
                    ring(ctx, cx, cy, h * 0.48F, th * 0.8F, color);
                }
            }
            case HEXAGON -> MacPaths.polygon(ctx, cx, cy, h * 0.96F, 6, (float) Math.PI / 6.0F, color);
            case CIRCLE -> ci(ctx, cx, cy, h * 0.86F, color);
            case SQUARE -> rr(ctx, cx - h * 0.78F, cy - h * 0.78F, size * 0.78F, size * 0.78F, h * 0.16F, color);
            case TRIANGLE -> fillp(ctx, cx - h, cy - h, size, new float[]{0.50F, 0.06F, 0.94F, 0.90F, 0.06F, 0.90F}, color);
            default -> {
            }
        }
    }
}
