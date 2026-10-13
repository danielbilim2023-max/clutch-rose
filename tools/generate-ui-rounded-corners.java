import java.awt.image.BufferedImage;
import java.nio.file.Path;
import javax.imageio.ImageIO;

/** Generates four alpha-antialiased circle quadrants for DrawContext nine-slice surfaces. */
public class GenerateUiRoundedCorners {
    private static final int TILE = 64;
    private static final int SAMPLES = 8;

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("Expected output PNG path");
        BufferedImage image = new BufferedImage(TILE * 2, TILE * 2, BufferedImage.TYPE_INT_ARGB);
        for (int cornerY = 0; cornerY < 2; cornerY++) {
            for (int cornerX = 0; cornerX < 2; cornerX++) {
                double centerX = cornerX == 0 ? TILE : 0;
                double centerY = cornerY == 0 ? TILE : 0;
                for (int y = 0; y < TILE; y++) {
                    for (int x = 0; x < TILE; x++) {
                        int covered = 0;
                        for (int sy = 0; sy < SAMPLES; sy++) {
                            for (int sx = 0; sx < SAMPLES; sx++) {
                                double px = x + (sx + 0.5) / SAMPLES;
                                double py = y + (sy + 0.5) / SAMPLES;
                                double dx = px - centerX;
                                double dy = py - centerY;
                                if (dx * dx + dy * dy <= TILE * TILE) covered++;
                            }
                        }
                        int alpha = (covered * 255 + SAMPLES * SAMPLES / 2) / (SAMPLES * SAMPLES);
                        image.setRGB(cornerX * TILE + x, cornerY * TILE + y, alpha << 24 | 0xFFFFFF);
                    }
                }
            }
        }
        ImageIO.write(image, "png", Path.of(args[0]).toFile());
    }
}
