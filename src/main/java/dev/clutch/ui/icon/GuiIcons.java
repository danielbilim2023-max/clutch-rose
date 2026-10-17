package dev.clutch.ui.icon;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.render.vr;
import dev.clutch.module.Category;
import dev.clutch.ui.menu.MenuPreferences;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Theme-tinted Tabler artwork with hover playback. One texture contains every
 * frame, so hovering never starts a GIF decoder or creates another texture.
 * The small static sheet is visible while the animated sheet loads off-thread.
 */
@Environment(EnvType.CLIENT)
public final class GuiIcons {
    private static final Logger LOGGER = LoggerFactory.getLogger("client/GuiIcons");
    private static final Identifier ATLAS = Identifier.of("client", "gui/icons/atlas.png");
    private static final Identifier STILL = Identifier.of("client", "gui/icons/still.png");
    private static final int TILE = 64;
    private static final int FRAMES = 32;
    private static final long FRAME_NANOS = 50_000_000L;
    private static final long CYCLE_NANOS = FRAME_NANOS * FRAMES;
    private static final int WIDTH = TILE * FRAMES;
    private static final int ICON_COUNT = Icon.values().length;
    private static final int HEIGHT = TILE * ICON_COUNT;
    private static final int MAX_COMPRESSED_BYTES = 8 * 1024 * 1024;
    private static final Object LOCK = new Object();
    private static final ThreadPoolExecutor DECODER = new ThreadPoolExecutor(
        1, 1, 15, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), task -> {
            Thread thread = new Thread(task, "clutch-ui-icons");
            thread.setDaemon(true);
            return thread;
        }, new ThreadPoolExecutor.DiscardPolicy());

    private static volatile Identifier readyTexture;
    private static boolean initialized;
    private static boolean loading;
    private static boolean failed;
    private static boolean closed;
    private static int generation;
    private static NativeImage pendingImage;
    private static int pendingGeneration;

    private GuiIcons() { }

    /** Order matches the reproducible asset generator and manifest.json. */
    public enum Icon {
        COMBAT, MOVEMENT, DONUT, PLAYER, RENDER, MISC,
        OPTIMIZATION, SETTINGS, CONFIGS, THEMES, KEYBINDS,
        SEARCH, CLOSE, CHEVRON_LEFT, CHEVRON_RIGHT, CHEVRON_DOWN,
        PLUS, CHECK, TRASH, EDIT, SAVE, DOWNLOAD, UPLOAD,
        WORLD, SERVERS, REALMS, LANGUAGE, ACCESSIBILITY, LOGOUT,
        REFRESH, INFO, PLAY, HOME, SOUND, MUTE, LOCK, LINK, COPY, GRID, LIST, STAR, MINUS
    }

    public static Icon category(Category category) {
        if (category == null) return Icon.MISC;
        return switch (category) {
            case COMBAT -> Icon.COMBAT;
            case MOVEMENT -> Icon.MOVEMENT;
            case PLAYER -> Icon.DONUT;
            case RENDER -> Icon.RENDER;
            case OTHER -> Icon.MISC;
        };
    }

    /** Register once during client initialization, before the first resource reload. */
    public static void initialize() {
        synchronized (LOCK) {
            if (initialized) return;
            initialized = true;
            DECODER.allowCoreThreadTimeOut(true);
        }
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            @Override public Identifier getFabricId() {
                return Identifier.of("client", "animated_gui_icons");
            }
            @Override public void reload(ResourceManager manager) {
                MinecraftClient client = MinecraftClient.getInstance();
                client.execute(() -> {
                    release(client, false);
                    requestLoad(manager);
                });
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> release(client, true));
    }

    /** Draw inside Clutch's immediate GUI pass (normal and spatial ClickGUI). */
    public static void draw(Icon icon, float x, float y, float size, int argb,
                            Motion motion, boolean hovered, boolean animations) {
        if (!visible(icon, size, argb)) return;
        Sprite sprite = sprite(icon, motion, hovered, animations);
        vs.xs.texture(sprite.texture, x, y, size, size,
            sprite.u, sprite.v, sprite.u + sprite.du, sprite.v + sprite.dv, argb);
    }


    /** Stroke thickness / half-span / half-depth, as fractions of the icon box. */
    private static final float CHEVRON_STROKE = 0.15f;
    private static final float CHEVRON_HALF_SPAN = 0.31f;
    private static final float CHEVRON_HALF_DEPTH = 0.20f;

    private static final Identifier WHITE_PIXEL = Identifier.of("client", "gui/icons/white");
    private static boolean whitePixelReady;
    private static boolean whitePixelFailed;

    /**
     * Draw a clean vector chevron: a rounded "V" stroked as two antialiased
     * capsules (round caps and join) through the SDF texture pipeline — no bitmap
     * stamping, so the edges stay crisp at any GUI scale. The glyph points down at
     * {@code radians == 0} and rotates clockwise around its centre.
     */
    public static void drawChevron(float x, float y, float size, int argb, float radians) {
        if (!(size > 0.0f) || (argb >>> 24) <= 0) return;
        Identifier texture = whitePixel();
        if (texture == null) return;

        float stroke = Math.max(1.0f, size * CHEVRON_STROKE);
        float halfSpan = size * CHEVRON_HALF_SPAN;
        float halfDepth = size * CHEVRON_HALF_DEPTH;
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float cx = x + size * 0.5f;
        float cy = y + size * 0.5f;

        // Down-pointing V (upper-left -> vertex -> upper-right), rotated about the centre.
        float leftX = cx + rotateX(-halfSpan, -halfDepth, cos, sin);
        float leftY = cy + rotateY(-halfSpan, -halfDepth, cos, sin);
        float tipX = cx + rotateX(0.0f, halfDepth, cos, sin);
        float tipY = cy + rotateY(0.0f, halfDepth, cos, sin);
        float rightX = cx + rotateX(halfSpan, -halfDepth, cos, sin);
        float rightY = cy + rotateY(halfSpan, -halfDepth, cos, sin);

        capsule(texture, leftX, leftY, tipX, tipY, stroke, argb);
        capsule(texture, tipX, tipY, rightX, rightY, stroke, argb);
    }

    private static float rotateX(float px, float py, float cos, float sin) {
        return px * cos - py * sin;
    }

    private static float rotateY(float px, float py, float cos, float sin) {
        return px * sin + py * cos;
    }

    /** One round-capped stroke: a length x stroke capsule centred on the segment. */
    private static void capsule(Identifier texture, float x1, float y1, float x2, float y2, float stroke, int argb) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length < 0.001f) return;
        float midX = (x1 + x2) * 0.5f;
        float midY = (y1 + y2) * 0.5f;
        float radius = stroke * 0.5f;
        // vr/pt take degrees and pivot around the quad centre (pt converts to radians
        // for the shader, which feeds the value straight into cos()/sin()).
        float degrees = (float) Math.toDegrees(Math.atan2(dy, dx));
        vr.texture(texture, midX - length * 0.5f, midY - radius, length, stroke,
            0.0f, 0.0f, 1.0f, 1.0f, argb, 1.0f, radius, degrees, 0.0f);
    }

    /** A single opaque-white texel, the source for the SDF vector shapes. */
    private static Identifier whitePixel() {
        if (whitePixelReady) return WHITE_PIXEL;
        if (whitePixelFailed) return null;
        try {
            NativeImage image = new NativeImage(NativeImage.Format.RGBA, 1, 1, false);
            image.setColorArgb(0, 0, 0xFFFFFFFF);
            NativeImageBackedTexture texture = new NativeImageBackedTexture(() -> "Clutch white pixel", image);
            texture.upload();
            texture.setImage(null);
            MinecraftClient.getInstance().getTextureManager().registerTexture(WHITE_PIXEL, texture);
            whitePixelReady = true;
            return WHITE_PIXEL;
        } catch (RuntimeException exception) {
            whitePixelFailed = true;
            LOGGER.warn("White pixel texture unavailable; vector chevrons disabled", exception);
            return null;
        }
    }

    /** Draw during vanilla GUI extraction; matrix and scissor state are preserved. */
    public static void draw(DrawContext context, Icon icon, float x, float y, float size, int argb,
                            Motion motion, boolean hovered, boolean animations) {
        if (context == null || !visible(icon, size, argb)) return;
        Sprite sprite = sprite(icon, motion, hovered, animations);
        context.getMatrices().pushMatrix();
        try {
            context.getMatrices().translate(x, y);
            context.getMatrices().scale(size / TILE, size / TILE);
            context.drawTexture(RenderPipelines.GUI_TEXTURED, sprite.texture, 0, 0,
                sprite.pixelX, sprite.pixelY, TILE, TILE, TILE, TILE,
                sprite.width, sprite.height, argb);
        } finally {
            context.getMatrices().popMatrix();
        }
    }

    public static void drawStill(Icon icon, float x, float y, float size, int argb) {
        draw(icon, x, y, size, argb, null, false, false);
    }

    public static void drawStill(DrawContext context, Icon icon, float x, float y, float size, int argb) {
        draw(context, icon, x, y, size, argb, null, false, false);
    }

    private static boolean visible(Icon icon, float size, int argb) {
        return icon != null && Float.isFinite(size) && size > 0 && (argb >>> 24) != 0;
    }

    private static Sprite sprite(Icon icon, Motion motion, boolean hovered, boolean animations) {
        if (!initialized) initialize();
        Identifier texture = readyTexture;
        if (texture == null) {
            requestLoad(MinecraftClient.getInstance().getResourceManager());
            texture = readyTexture;
        }
        int frame = motion == null ? 0 : motion.frame(hovered, animations && !MenuPreferences.reducedMotion());
        if (texture != null) {
            return new Sprite(texture, frame * TILE, icon.ordinal() * TILE, WIDTH, HEIGHT);
        }
        return new Sprite(STILL, icon.ordinal() % 8 * TILE, icon.ordinal() / 8 * TILE,
            TILE * 8, TILE * ((ICON_COUNT + 7) / 8));
    }

    private static void requestLoad(ResourceManager manager) {
        final int token;
        synchronized (LOCK) {
            if (closed || loading || failed || readyTexture != null || manager == null) return;
            loading = true;
            token = generation;
        }
        DECODER.execute(() -> decode(manager, token));
    }

    private static void decode(ResourceManager manager, int token) {
        NativeImage decoded = null;
        try (InputStream stream = manager.open(ATLAS)) {
            byte[] bytes = stream.readNBytes(MAX_COMPRESSED_BYTES + 1);
            if (bytes.length > MAX_COMPRESSED_BYTES || bytes.length < 24
                || ByteBuffer.wrap(bytes).getLong() != 0x89504e470d0a1a0aL
                || ByteBuffer.wrap(bytes).getInt(16) != WIDTH
                || ByteBuffer.wrap(bytes).getInt(20) != HEIGHT) {
                throw new IOException("Animated icon atlas has invalid size or PNG header");
            }
            decoded = NativeImage.read(new ByteArrayInputStream(bytes));
            synchronized (LOCK) {
                if (closed || generation != token) return;
                if (pendingImage != null) pendingImage.close();
                pendingImage = decoded;
                pendingGeneration = token;
                decoded = null;
            }
            MinecraftClient.getInstance().execute(() -> upload(token));
        } catch (Exception exception) {
            synchronized (LOCK) {
                if (token == generation && !closed) {
                    failed = true;
                    loading = false;
                    LOGGER.warn("Animated icon atlas unavailable; static icons remain active", exception);
                }
            }
        } finally {
            if (decoded != null) decoded.close();
        }
    }

    private static void upload(int token) {
        final NativeImage image;
        synchronized (LOCK) {
            if (closed || generation != token || pendingGeneration != token) return;
            image = pendingImage;
            pendingImage = null;
        }
        if (image == null) return;
        NativeImageBackedTexture texture = null;
        try {
            Identifier id = Identifier.of("client", "gui/icons/runtime_" + token);
            texture = new IconTexture(image);
            texture.upload();
            // GPU storage is sufficient after upload; do not retain a second
            // twenty-megabyte native copy for the lifetime of the client.
            texture.setImage(null);
            MinecraftClient.getInstance().getTextureManager().registerTexture(id, texture);
            readyTexture = id;
            synchronized (LOCK) { loading = false; }
            LOGGER.info("Animated icons ready: {} icons, {} frames, one {}x{} texture",
                ICON_COUNT, ICON_COUNT * FRAMES, WIDTH, HEIGHT);
        } catch (RuntimeException exception) {
            if (texture != null) texture.close(); else image.close();
            synchronized (LOCK) { loading = false; failed = true; }
            LOGGER.warn("Animated icon upload failed; static icons remain active", exception);
        }
    }

    private static void release(MinecraftClient client, boolean stopping) {
        Identifier old;
        synchronized (LOCK) {
            generation++;
            closed = stopping;
            loading = false;
            failed = false;
            old = readyTexture;
            readyTexture = null;
            if (pendingImage != null) {
                pendingImage.close();
                pendingImage = null;
            }
            DECODER.getQueue().clear();
        }
        if (old != null) client.getTextureManager().destroyTexture(old);
        if (stopping) DECODER.shutdownNow();
    }

    private record Sprite(Identifier texture, int pixelX, int pixelY, int width, int height,
                          float u, float v, float du, float dv) {
        private Sprite(Identifier texture, int pixelX, int pixelY, int width, int height) {
            this(texture, pixelX, pixelY, width, height,
                (float) pixelX / width, (float) pixelY / height, (float) TILE / width, (float) TILE / height);
        }
    }

    private static final class IconTexture extends NativeImageBackedTexture {
        private IconTexture(NativeImage image) {
            super(() -> "Clutch animated GUI icons", image);
            sampler = RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE,
                FilterMode.LINEAR, FilterMode.LINEAR, false);
        }
    }

    /** Per-control state: starts on entry and returns to rest without an exit snap. */
    public static final class Motion {
        private boolean hovered;
        private long startedAt;
        private long finishAt;

        public int frame(boolean hover, boolean animations) {
            return frameAt(System.nanoTime(), hover, animations);
        }

        int frameAt(long now, boolean hover, boolean animations) {
            if (!animations) {
                reset();
                return 0;
            }
            if (hover && !hovered) {
                startedAt = now;
                finishAt = Long.MAX_VALUE;
            } else if (!hover && hovered) {
                long elapsed = Math.max(0, now - startedAt);
                finishAt = startedAt + (elapsed / CYCLE_NANOS + 1) * CYCLE_NANOS;
            }
            hovered = hover;
            if (!hover && (finishAt == 0 || now >= finishAt)) return 0;
            return (int) (Math.max(0, now - startedAt) / FRAME_NANOS % FRAMES);
        }

        public void reset() {
            hovered = false;
            startedAt = 0;
            finishAt = 0;
        }
    }
}
