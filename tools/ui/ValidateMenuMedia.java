import java.awt.Font;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

/** Validates the native decoder used by MenuMedia and MC-compatible thumbnail signatures. */
public final class ValidateMenuMedia {
    public static void main(String[] args) throws Exception {
        Path root = Path.of(args.length == 0 ? "src/main/resources/assets/client" : args[0]);
        int count = 0;
        long photoBytes = 0;
        for (String directory : new String[]{"backgrounds", "thumbnails"}) {
            try (var paths = Files.list(root.resolve("ui/media/" + directory))) {
                for (Path path : paths.filter(file -> !file.toString().endsWith(".mcmeta")).sorted().toList()) {
                    byte[] data = Files.readAllBytes(path);
                    boolean thumbnail = directory.equals("thumbnails");
                    if (thumbnail && (data[0] != (byte)137 || data[1] != 'P' || data[2] != 'N' || data[3] != 'G')) {
                        throw new IllegalStateException("Minecraft NativeImage thumbnail must be PNG: " + path);
                    }
                    ByteBuffer encoded = MemoryUtil.memAlloc(data.length);
                    try (MemoryStack stack = MemoryStack.stackPush()) {
                        encoded.put(data).flip();
                        var width = stack.mallocInt(1);
                        var height = stack.mallocInt(1);
                        var channels = stack.mallocInt(1);
                        ByteBuffer pixels = STBImage.stbi_load_from_memory(encoded, width, height, channels, 4);
                        if (pixels == null) throw new IllegalStateException(path + ": " + STBImage.stbi_failure_reason());
                        try {
                            if (pixels.remaining() != width.get(0) * height.get(0) * 4) throw new IllegalStateException("RGBA size mismatch");
                            if (thumbnail && Math.max(width.get(0), height.get(0)) > 480) throw new IllegalStateException("Oversized gallery thumbnail");
                            System.out.printf("%s: %dx%d RGBA native decode OK%n", path.getFileName(), width.get(0), height.get(0));
                        } finally { STBImage.stbi_image_free(pixels); }
                    } finally { MemoryUtil.memFree(encoded); }
                    if (!thumbnail) photoBytes += data.length;
                    count++;
                }
            }
        }
        if (photoBytes < 25L * 1024 * 1024) throw new IllegalStateException("Requested photo content minimum not reached");
        for (String weight : new String[]{"regular", "semibold"}) {
            Path path = root.resolve("font/inter_" + weight + ".ttf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, path.toFile());
            for (int codepoint = 32; codepoint < 127; codepoint++) {
                if (!font.canDisplay(codepoint)) throw new IllegalStateException("Font missing ASCII " + codepoint);
            }
            System.out.println(font.getFontName() + ": all printable ASCII covered");
        }
        System.out.printf("Validated %d images, %d original JPEG bytes; native image ownership released per image%n", count, photoBytes);
    }
}
