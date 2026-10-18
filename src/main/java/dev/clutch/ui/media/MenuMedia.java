package dev.clutch.ui.media;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.clutch.ui.menu.MenuPreferences;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.loader.api.FabricLoader;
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
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

/** Licensed menu photo library with thumbnail-first loading and one full-resolution texture. */
public final class MenuMedia {
    private static final Logger LOG = LoggerFactory.getLogger("Clutch/MenuMedia");
    private static final String ROOT = "ui/media/";
    private static final List<Wallpaper> WALLPAPERS = readCatalog();
    private static final Path PREFERENCES = FabricLoader.getInstance().getConfigDir().resolve("clutch-ui.properties");
    private static final AtomicLong GENERATION = new AtomicLong();
    private static final ThreadPoolExecutor DECODER = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS,
        new ArrayBlockingQueue<>(1), runnable -> {
            Thread thread = new Thread(runnable, "Clutch menu image decoder");
            thread.setDaemon(true);
            return thread;
        }, new ThreadPoolExecutor.DiscardOldestPolicy());
    private static int selectedIndex = readSelection();
    private static String requestedId;
    private static int requestedFrameWidth;
    private static int requestedFrameHeight;
    private static Loaded current;
    private static Loaded previous;
    private static long transitionStart;
    private static boolean saveWarning;

    static {
        DECODER.allowCoreThreadTimeOut(true);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.world != null && client.currentScreen == null && (current != null || requestedId != null)) releaseTextures();
        });
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            @Override
            public Identifier getFabricId() {
                return Identifier.of("client", "menu_media");
            }

            @Override
            public void reload(ResourceManager manager) {
                // Invalidate a worker immediately; perform GPU destruction on the client thread.
                GENERATION.incrementAndGet();
                MinecraftClient.getInstance().execute(MenuMedia::releaseTextures);
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            GENERATION.incrementAndGet();
            DECODER.shutdownNow();
            releaseTextures();
        });
    }

    private MenuMedia() {
    }

    public record Wallpaper(String id, String title, String credit, String sourceUrl, int width, int height) {
        public Identifier texture() {
            return Identifier.of("client", ROOT + "backgrounds/" + id + ".jpg");
        }

        public Identifier thumbnail() {
            return Identifier.of("client", ROOT + "thumbnails/" + id + ".png");
        }

        public double aspectRatio() {
            return (double) width / height;
        }
    }

    private record Loaded(Wallpaper wallpaper, Identifier texture, int width, int height) {
    }

    private static final class PhotoTexture extends NativeImageBackedTexture {
        private PhotoTexture(Supplier<String> label, NativeImage image) {
            super(label, image);
            this.sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        }
    }

    public static List<Wallpaper> wallpapers() {
        return WALLPAPERS;
    }

    public static Wallpaper selected() {
        return WALLPAPERS.get(selectedIndex);
    }

    public static int selectedIndex() {
        return selectedIndex;
    }

    public static void setSelected(int index) {
        int bounded = Math.floorMod(index, WALLPAPERS.size());
        if (selectedIndex == bounded) return;
        selectedIndex = bounded;
        MenuPreferences.setShaderSky(false);
        request(selected());
        Properties properties = new Properties();
        properties.setProperty("wallpaper", selected().id());
        try {
            Files.createDirectories(PREFERENCES.getParent());
            try (var output = Files.newOutputStream(PREFERENCES)) {
                properties.store(output, "Clutch menu appearance");
            }
        } catch (Exception error) {
            if (!saveWarning) {
                saveWarning = true;
                LOG.warn("Cannot save menu appearance: {}", error.toString());
            }
        }
    }

    public static void cycle() {
        setSelected(selectedIndex + 1);
    }

    /** Preserves the image's aspect ratio by cropping its center, never stretching it. */
    public static void drawCover(DrawContext context, int width, int height, float alpha) {
        if (width <= 0 || height <= 0 || alpha <= 0) return;
        Wallpaper selected = selected();
        request(selected);
        long now = System.nanoTime();
        if (current == null) {
            drawScene(context, selected.thumbnail(), selected.width(), selected.height(), width, height, alpha);
            return;
        }
        float progress = MenuPreferences.reducedMotion() ? 1 : Math.min(1.0F, (now - transitionStart) / 400_000_000.0F);
        float eased = progress * progress * (3.0F - 2.0F * progress);
        if (eased < 1) {
            if (previous != null) {
                drawScene(context, previous.texture(), previous.width(), previous.height(), width, height, alpha);
            } else {
                drawScene(context, current.wallpaper().thumbnail(), current.wallpaper().width(), current.wallpaper().height(),
                    width, height, alpha);
            }
        }
        drawScene(context, current.texture(), current.width(), current.height(), width, height, alpha * eased);
        if (progress >= 1 && previous != null) {
            destroy(previous);
            previous = null;
        }
    }

    private static void drawScene(DrawContext context, Identifier texture, int sourceWidth, int sourceHeight,
                                  int width, int height, float alpha) {
        if (!MenuPreferences.ambientMotion()) {
            drawCover(context, texture, sourceWidth, sourceHeight, 0, 0, width, height, alpha);
            return;
        }
        int padding = Math.max(2, (int) Math.ceil(Math.max(width, height) * 0.018));
        double time = System.nanoTime() / 1_000_000_000.0;
        float dx = (float) Math.sin(time / 34.0) * padding * .68F;
        float dy = (float) Math.sin(time / 47.0) * padding * .50F;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(dx, dy);
        drawCover(context, texture, sourceWidth, sourceHeight, -padding, -padding, width + padding * 2, height + padding * 2, alpha);
        context.getMatrices().popMatrix();
    }

    /** Gallery-friendly cover helper; source dimensions may be any matching aspect ratio. */
    public static void drawCover(DrawContext context, Identifier texture, int sourceWidth, int sourceHeight,
                                 int x, int y, int width, int height, float alpha) {
        if (sourceWidth <= 0 || sourceHeight <= 0 || width <= 0 || height <= 0 || alpha <= 0) return;
        double scale = Math.max((double) width / sourceWidth, (double) height / sourceHeight);
        int regionWidth = Math.max(1, Math.min(sourceWidth, (int) Math.round(width / scale)));
        int regionHeight = Math.max(1, Math.min(sourceHeight, (int) Math.round(height / scale)));
        float u = (sourceWidth - regionWidth) * 0.5F;
        float v = (sourceHeight - regionHeight) * 0.5F;
        int color = Math.round(Math.max(0, Math.min(1, alpha)) * 255) << 24 | 0xFFFFFF;
        context.drawTexture(RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, width, height,
            regionWidth, regionHeight, sourceWidth, sourceHeight, color);
    }

    /**
     * Immediate-engine cover draw for the desktop title screen. Uses the same
     * cover framing, crossfade bookkeeping and ambient Ken Burns motion as the
     * DrawContext path, but renders through Clutch's 2D engine so the glass
     * pass can blur the result. {@code pointerX/Y} add a subtle parallax.
     */
    public static void drawCoverImmediate(float width, float height, float alpha, float pointerX, float pointerY) {
        if (width <= 0.0F || height <= 0.0F || alpha <= 0.0F) return;
        // Overscan slightly so rounding differences between the logical canvas and
        // the framebuffer can never leave an uncovered strip at the edges.
        float pad = Math.max(4.0F, Math.max(width, height) * 0.02F);
        width += pad * 2.0F;
        height += pad * 2.0F;
        Wallpaper selected = selected();
        request(selected);
        long now = System.nanoTime();
        if (current == null) {
            drawSceneImmediate(selected.thumbnail(), selected.width(), selected.height(), width, height, alpha, pointerX, pointerY);
            return;
        }
        float progress = MenuPreferences.reducedMotion() ? 1 : Math.min(1.0F, (now - transitionStart) / 400_000_000.0F);
        float eased = progress * progress * (3.0F - 2.0F * progress);
        if (eased < 1) {
            if (previous != null) {
                drawSceneImmediate(previous.texture(), previous.width(), previous.height(), width, height, alpha, pointerX, pointerY);
            } else {
                drawSceneImmediate(current.wallpaper().thumbnail(), current.wallpaper().width(), current.wallpaper().height(),
                    width, height, alpha, pointerX, pointerY);
            }
        }
        drawSceneImmediate(current.texture(), current.width(), current.height(), width, height, alpha * eased, pointerX, pointerY);
        if (progress >= 1 && previous != null) {
            destroy(previous);
            previous = null;
        }
    }

    private static void drawSceneImmediate(Identifier texture, int sourceWidth, int sourceHeight,
                                           float width, float height, float alpha, float pointerX, float pointerY) {
        boolean ambient = MenuPreferences.ambientMotion();
        float margin = ambient ? Math.max(3.0F, Math.max(width, height) * 0.022F) : 0.0F;
        float dx = 0.0F;
        float dy = 0.0F;
        if (ambient) {
            double time = System.nanoTime() / 1_000_000_000.0;
            dx = (float) Math.sin(time / 34.0) * margin;
            dy = (float) Math.sin(time / 47.0) * margin;
            float nx = (pointerX / Math.max(1.0F, width) - 0.5F) * 2.0F;
            float ny = (pointerY / Math.max(1.0F, height) - 0.5F) * 2.0F;
            dx -= nx * margin * 0.9F;
            dy -= ny * margin * 0.9F;
        }
        coverImmediate(texture, sourceWidth, sourceHeight,
            dx - margin, dy - margin, width + margin * 2.0F, height + margin * 2.0F, alpha);
    }

    private static void coverImmediate(Identifier texture, int sourceWidth, int sourceHeight,
                                       float x, float y, float width, float height, float alpha) {
        if (texture == null || sourceWidth <= 0 || sourceHeight <= 0 || width <= 0.0F || height <= 0.0F || alpha <= 0.0F) return;
        double scale = Math.max((double) width / sourceWidth, (double) height / sourceHeight);
        float regionWidth = (float) Math.max(1, Math.min(sourceWidth, Math.round(width / scale)));
        float regionHeight = (float) Math.max(1, Math.min(sourceHeight, Math.round(height / scale)));
        float u0 = (sourceWidth - regionWidth) * 0.5F / sourceWidth;
        float v0 = (sourceHeight - regionHeight) * 0.5F / sourceHeight;
        float u1 = u0 + regionWidth / sourceWidth;
        float v1 = v0 + regionHeight / sourceHeight;
        int a = Math.round(Math.max(0.0F, Math.min(1.0F, alpha)) * 255.0F);
        int color = (a << 24) | 0xFFFFFF;
        dev.clutch.utils.render.vr.texture(texture, x, y, width, height, u0, v0, u1, v1, color, 1.0F, 0.0F);
    }

    /** Call when returning to gameplay; gallery thumbnails remain tiny resource-managed textures. */
    public static void releaseTextures() {
        GENERATION.incrementAndGet();
        requestedId = null;
        destroy(previous);
        destroy(current);
        previous = null;
        current = null;
    }

    private static void request(Wallpaper wallpaper) {
        MinecraftClient client = MinecraftClient.getInstance();
        int displayWidth = Math.max(1, client.getWindow().getFramebufferWidth());
        int displayHeight = Math.max(1, client.getWindow().getFramebufferHeight());
        boolean needsMoreResolution = displayWidth > requestedFrameWidth * 1.25 || displayHeight > requestedFrameHeight * 1.25;
        if ((wallpaper.id().equals(requestedId) && !needsMoreResolution) || DECODER.isShutdown()) return;
        requestedId = wallpaper.id();
        requestedFrameWidth = displayWidth;
        requestedFrameHeight = displayHeight;
        long generation = GENERATION.incrementAndGet();
        // A single replaceable queued job prevents scrolling the gallery from decoding every photo.
        try {
        DECODER.execute(() -> {
            if (GENERATION.get() != generation || Thread.currentThread().isInterrupted()) return;
            NativeImage decoded = null;
            try (InputStream input = client.getResourceManager().getResourceOrThrow(wallpaper.texture()).getInputStream()) {
                decoded = readJpeg(input);
                // Each GPU photo is capped to 64 MiB. Full 6K source detail stays available
                // where the screen aspect ratio benefits from it; gallery images use thumbnails.
                double cover = Math.max((double) displayWidth / decoded.getWidth(), (double) displayHeight / decoded.getHeight());
                double scale = Math.min(1.0, cover * 1.1);
                scale = Math.min(scale, 6144.0 / Math.max(decoded.getWidth(), decoded.getHeight()));
                scale = Math.min(scale, Math.sqrt(16_777_216.0 / ((double) decoded.getWidth() * decoded.getHeight())));
                if (scale < 0.95) {
                    NativeImage scaled = new NativeImage(NativeImage.Format.RGBA,
                        Math.max(1, (int) Math.ceil(decoded.getWidth() * scale)),
                        Math.max(1, (int) Math.ceil(decoded.getHeight() * scale)), false);
                    decoded.resizeSubRectTo(0, 0, decoded.getWidth(), decoded.getHeight(), scaled);
                    decoded.close();
                    decoded = scaled;
                }
                NativeImage ready = decoded;
                decoded = null;
                if (GENERATION.get() != generation || DECODER.isShutdown()) {
                    ready.close();
                    return;
                }
                client.execute(() -> upload(client, wallpaper, ready, generation));
            } catch (Exception error) {
                LOG.warn("Could not decode menu photo {}: {}", wallpaper.id(), error.toString());
            } finally {
                if (decoded != null) decoded.close();
            }
        });
        } catch (RejectedExecutionException stopping) {
            if (GENERATION.get() == generation) requestedId = null;
        }
    }

    /** Minecraft 1.21.11 NativeImage.read enforces PNG, while source photos are JPEG. */
    private static NativeImage readJpeg(InputStream input) throws IOException {
        int maximumBytes = 32 * 1024 * 1024;
        byte[] encoded = input.readNBytes(maximumBytes + 1);
        if (encoded.length == 0 || encoded.length > maximumBytes) throw new IOException("Photo exceeds decode bounds");
        ByteBuffer source = MemoryUtil.memAlloc(encoded.length);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            source.put(encoded).flip();
            var width = stack.mallocInt(1);
            var height = stack.mallocInt(1);
            var channels = stack.mallocInt(1);
            if (!STBImage.stbi_info_from_memory(source, width, height, channels)) {
                throw new IOException("Cannot read photo header: " + STBImage.stbi_failure_reason());
            }
            if (width.get(0) <= 0 || height.get(0) <= 0 || width.get(0) > 8192 || height.get(0) > 8192
                || (long) width.get(0) * height.get(0) > 40_000_000L) {
                throw new IOException("Photo dimensions exceed decode bounds");
            }
            ByteBuffer pixels = STBImage.stbi_load_from_memory(source, width, height, channels, 4);
            if (pixels == null) throw new IOException("Cannot decode photo: " + STBImage.stbi_failure_reason());
            try {
                // isStbImage=true transfers ownership to NativeImage.close() / stbi_image_free.
                return new NativeImage(NativeImage.Format.RGBA, width.get(0), height.get(0), true, MemoryUtil.memAddress(pixels));
            } catch (Throwable error) {
                STBImage.stbi_image_free(pixels);
                throw error;
            }
        } finally {
            MemoryUtil.memFree(source);
        }
    }

    private static void upload(MinecraftClient client, Wallpaper wallpaper, NativeImage image, long generation) {
        if (GENERATION.get() != generation || DECODER.isShutdown()) {
            image.close();
            return;
        }
        Identifier texture = Identifier.of("client", "ui_runtime/wallpaper/" + wallpaper.id() + "_" + generation);
        try {
            int width = image.getWidth();
            int height = image.getHeight();
            NativeImageBackedTexture uploaded = new PhotoTexture(() -> "Clutch menu / " + wallpaper.title(), image);
            client.getTextureManager().registerTexture(texture, uploaded);
            // upload() copied pixels to the GPU; retain no duplicate native CPU photo buffer.
            uploaded.setImage(null);
            destroy(previous);
            previous = current;
            current = new Loaded(wallpaper, texture, width, height);
            transitionStart = System.nanoTime();
        } catch (Exception error) {
            image.close();
            LOG.warn("Could not upload menu photo {}: {}", wallpaper.id(), error.toString());
        }
    }

    private static void destroy(Loaded texture) {
        if (texture != null) MinecraftClient.getInstance().getTextureManager().destroyTexture(texture.texture());
    }

    private static List<Wallpaper> readCatalog() {
        try (InputStream input = MenuMedia.class.getResourceAsStream("/assets/client/" + ROOT + "catalog.json")) {
            if (input == null) throw new IllegalStateException("Menu media catalog is missing");
            List<Wallpaper> result = new ArrayList<>();
            var array = JsonParser.parseReader(new InputStreamReader(input, StandardCharsets.UTF_8)).getAsJsonArray();
            for (JsonElement element : array) {
                var json = element.getAsJsonObject();
                String id = json.get("id").getAsString();
                int width = json.get("width").getAsInt();
                int height = json.get("height").getAsInt();
                if (!id.matches("[a-z0-9_]+") || width <= 0 || height <= 0) continue;
                result.add(new Wallpaper(id, json.get("title").getAsString(), json.get("credit").getAsString(),
                    json.get("sourceUrl").getAsString(), width, height));
            }
            if (result.isEmpty()) throw new IllegalStateException("Menu media catalog is empty");
            return List.copyOf(result);
        } catch (Exception error) {
            LOG.warn("Using fallback menu photo: {}", error.toString());
            return List.of(new Wallpaper("carina", "Cosmic Cliffs", "NASA / ESA / CSA / STScI", "https://images.nasa.gov", 2000, 1158));
        }
    }

    private static int readSelection() {
        try (var input = Files.newInputStream(PREFERENCES)) {
            Properties properties = new Properties();
            properties.load(input);
            String id = properties.getProperty("wallpaper", "yosemite");
            for (int index = 0; index < WALLPAPERS.size(); index++) {
                if (WALLPAPERS.get(index).id().equals(id)) return index;
            }
        } catch (Exception ignored) {
            // First run has no preferences file.
        }
        // Prefer a landscape over the deep-space set for the initial impression.
        for (int index = 0; index < WALLPAPERS.size(); index++) {
            if (WALLPAPERS.get(index).id().equals("yosemite")) return index;
        }
        return 0;
    }
}
