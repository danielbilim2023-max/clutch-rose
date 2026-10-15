package dev.clutch.ui.icon;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.clutch.utils.render.vs;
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
    private static final long FRAME_NANOS = 30_000_000L;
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
