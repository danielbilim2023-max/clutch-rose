package dev.clutch.ui.menu;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Small shared menu preferences, persisted independently from module configs. */
public final class MenuPreferences {
    private static final Logger LOGGER = LoggerFactory.getLogger("Clutch/MenuPreferences");
    private static volatile boolean loaded;
    private static boolean reducedMotion;
    private static boolean ambientMotion = true;
    private static boolean sounds = true;
    private static boolean blur = true;
    private static boolean shaderSky = true;

    private MenuPreferences() {}
    public static boolean reducedMotion() { load(); return reducedMotion; }
    public static boolean ambientMotion() { load(); return ambientMotion && !reducedMotion; }
    public static boolean sounds() { load(); return sounds; }
    public static boolean blur() { load(); return blur; }
    public static boolean shaderSky() { load(); return shaderSky; }
    public static void setReducedMotion(boolean value) { load(); reducedMotion = value; save(); }
    public static void setAmbientMotion(boolean value) { load(); ambientMotion = value; save(); }
    public static void setSounds(boolean value) { load(); sounds = value; save(); }
    public static void setBlur(boolean value) { load(); blur = value; save(); }
    public static void setShaderSky(boolean value) { load(); shaderSky = value; save(); }

    private static Path path() {
        return MinecraftClient.getInstance().runDirectory.toPath().resolve("config/clutch-menu.properties");
    }

    private static void load() {
        // Fast, lock-free path: every icon/rect draw queries these values each
        // frame, so avoid taking the class monitor on the hot path.
        if (loaded) return;
        synchronized (MenuPreferences.class) {
            if (loaded) return;
            loaded = true;
            Path file = path();
            if (!Files.isRegularFile(file)) return;
            Properties values = new Properties();
            try (InputStream stream = Files.newInputStream(file)) {
                values.load(stream);
                reducedMotion = Boolean.parseBoolean(values.getProperty("reducedMotion", "false"));
                ambientMotion = Boolean.parseBoolean(values.getProperty("ambientMotion", "true"));
                sounds = Boolean.parseBoolean(values.getProperty("sounds", "true"));
                blur = Boolean.parseBoolean(values.getProperty("blur", "true"));
                shaderSky = Boolean.parseBoolean(values.getProperty("shaderSky", "true"));
            } catch (Exception error) {
                LOGGER.warn("Could not read menu preferences; using defaults", error);
            }
        }
    }

    private static synchronized void save() {
        Path file = path();
        Path temporary = null;
        try {
            Files.createDirectories(file.getParent());
            temporary = Files.createTempFile(file.getParent(), "clutch-ui-", ".tmp");
            Properties values = new Properties();
            values.setProperty("reducedMotion", Boolean.toString(reducedMotion));
            values.setProperty("ambientMotion", Boolean.toString(ambientMotion));
            values.setProperty("sounds", Boolean.toString(sounds));
            values.setProperty("blur", Boolean.toString(blur));
            values.setProperty("shaderSky", Boolean.toString(shaderSky));
            try (OutputStream stream = Files.newOutputStream(temporary)) {
                values.store(stream, "Clutch interface preferences");
            }
            try {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception error) {
            LOGGER.warn("Could not save menu preferences", error);
        } finally {
            if (temporary != null) {
                try { Files.deleteIfExists(temporary); } catch (Exception ignored) {}
            }
        }
    }
}
