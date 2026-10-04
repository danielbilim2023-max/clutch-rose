/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.TextureFormat
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.class_1011
 *  net.minecraft.class_1011$class_1012
 */
package kr;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import kr.AtlasTexture;
import kr.EnumSetting;
import kr.GlBatch;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonEnum;
import kr.KryptonPlus;
import kr.RenderContext;
import kr.Vec2;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;

public class CustomBackground {
    public static final Option NONE = new Option("", "None", 0);
    public static Path dir;
    private static List<Option> options;
    private static final Map<String, AtlasTexture> textures;
    private static final Map<String, Long> failedFiles;

    public static void init() {
        dir = FabricLoader.getInstance().getGameDir().resolve("backgrounds");
        try {
            Files.createDirectories(dir, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            // empty catch block
        }
        CustomBackground.rescan();
    }

    public static synchronized void rescan() {
        ArrayList<Option> list = new ArrayList<Option>();
        list.add(NONE);
        if (dir != null && Files.isDirectory(dir, new LinkOption[0])) {
            ArrayList<String> names = new ArrayList<String>();
            try (DirectoryStream<Path> ds2 = Files.newDirectoryStream(dir);){
                for (Path p : ds2) {
                    String n = p.getFileName().toString();
                    String low = n.toLowerCase(Locale.ROOT);
                    if (!low.endsWith(".png") && !low.endsWith(".jpg") && !low.endsWith(".jpeg")) continue;
                    names.add(n);
                }
            }
            catch (IOException ds2) {
                // empty catch block
            }
            names.sort(String.CASE_INSENSITIVE_ORDER);
            int i = 1;
            for (String n : names) {
                int dot = n.lastIndexOf(46);
                String label = dot > 0 ? n.substring(0, dot) : n;
                list.add(new Option(n, label, i++));
            }
        }
        options = list;
        CustomBackground.syncSetting();
    }

    public static synchronized void syncSetting() {
        EnumSetting s = KryptonPlus.bgSetting;
        if (s != null) {
            Object e;
            String selected = null;
            if (s.dy >= 0 && s.dy < s.qoq.size() && (e = s.qoq.get(s.dy)) instanceof Option) {
                Option o = (Option)e;
                selected = o.file;
            }
            s.qoq = new ArrayList<Option>(options);
            int idx = 0;
            if (selected != null && !selected.isEmpty()) {
                for (int i = 0; i < s.qoq.size(); ++i) {
                    Object e2 = s.qoq.get(i);
                    if (!(e2 instanceof Option)) continue;
                    Option o = (Option)e2;
                    if (!selected.equals(o.file)) continue;
                    idx = i;
                    break;
                }
            }
            if (s.dy < 0 || s.dy >= s.qoq.size()) {
                s.dy = idx;
            }
            s.jkm = s.dy;
        }
    }

    public static synchronized List<Option> getOptions() {
        return options;
    }

    public static Option current() {
        EnumSetting s = KryptonPlus.bgSetting;
        if (s == null) {
            return null;
        }
        try {
            KryptonEnum e = s.ew();
            if (e instanceof Option) {
                Option o = (Option)e;
                if (!o.file.isEmpty()) {
                    return o;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static AtlasTexture texture(Option o) {
        AtlasTexture atlasTexture;
        block21: {
            if (o == null || o.file.isEmpty()) {
                return null;
            }
            AtlasTexture t2 = textures.get(o.file);
            if (t2 != null) {
                return t2;
            }
            Path p = dir.resolve(o.file);
            if (!Files.isRegularFile(p, new LinkOption[0])) {
                return null;
            }
            try {
                long mtime = Files.getLastModifiedTime(p, new LinkOption[0]).toMillis();
                Long failedAt = failedFiles.get(o.file);
                if (failedAt != null && failedAt == mtime) {
                    return null;
                }
                failedFiles.remove(o.file);
            }
            catch (IOException mtime) {
                // empty catch block
            }
            InputStream in = Files.newInputStream(p, new OpenOption[0]);
            try {
                try (class_1011 img = CustomBackground.readImage(in);){
                    AtlasTexture nt = new AtlasTexture(img.method_4307(), img.method_4323(), TextureFormat.RGBA8, FilterMode.LINEAR, FilterMode.LINEAR);
                    nt.uploadFrom(img);
                    t2 = nt;
                }
                textures.put(o.file, t2);
                textures.keySet().removeIf(k -> !Files.isRegularFile(dir.resolve((String)k), new LinkOption[0]));
                atlasTexture = t2;
                if (in == null) break block21;
            }
            catch (Throwable img) {
                try {
                    if (in != null) {
                        try {
                            in.close();
                        }
                        catch (Throwable throwable) {
                            img.addSuppressed(throwable);
                        }
                    }
                    throw img;
                }
                catch (Throwable e) {
                    try {
                        long mtime = Files.getLastModifiedTime(p, new LinkOption[0]).toMillis();
                        if (failedFiles.putIfAbsent(o.file, mtime) == null) {
                            System.err.println("[Krypton] failed to load background " + o.file + ": " + String.valueOf(e));
                        }
                    }
                    catch (IOException ignored) {
                        System.err.println("[Krypton] failed to load background " + o.file + ": " + String.valueOf(e));
                    }
                    return null;
                }
            }
            in.close();
        }
        return atlasTexture;
    }

    public static class_1011 readImage(InputStream in) throws IOException {
        byte[] data = in.readAllBytes();
        try {
            return class_1011.method_4309((InputStream)new ByteArrayInputStream(data));
        }
        catch (IOException pngFail) {
            BufferedImage bi = ImageIO.read(new ByteArrayInputStream(data));
            if (bi == null) {
                throw pngFail;
            }
            class_1011 img = new class_1011(class_1011.class_1012.field_4997, bi.getWidth(), bi.getHeight(), false);
            for (int y = 0; y < bi.getHeight(); ++y) {
                for (int x = 0; x < bi.getWidth(); ++x) {
                    img.method_61941(x, y, bi.getRGB(x, y));
                }
            }
            return img;
        }
    }

    public static void render(RenderContext ctx) {
        Option o = CustomBackground.current();
        if (o == null) {
            return;
        }
        AtlasTexture t2 = CustomBackground.texture(o);
        if (t2 == null) {
            return;
        }
        double w = KryptonClient.lr.method_22683().method_4489();
        double h = KryptonClient.lr.method_22683().method_4506();
        double tw = t2.qxv();
        double th = t2.nb();
        double scale = Math.max(w / tw, h / th);
        double dw = tw * scale;
        double dh = th * scale;
        double x0 = (w - dw) / 2.0;
        double y0 = (h - dh) / 2.0;
        double u0 = Math.max(0.0, -x0 / dw);
        double v0 = Math.max(0.0, -y0 / dh);
        double u1 = Math.min(1.0, (w - x0) / dw);
        double v1 = Math.min(1.0, (h - y0) / dh);
        double dx0 = Math.max(0.0, x0);
        double dy0 = Math.max(0.0, y0);
        double dx1 = Math.min(w, x0 + dw);
        double dy1 = Math.min(h, y0 + dh);
        boolean wasBatching = GlBatch.so.bsw();
        if (wasBatching) {
            GlBatch.so.svl();
        }
        GlBatch.tug.ceb();
        Vec2 uv = new Vec2(1.0, 1.0);
        uv.oqw = u0;
        uv.dtj = v0;
        uv.lpa = u1;
        uv.xqgr = v1;
        GlBatch.tug.rfi(dx0, dy0, dx1 - dx0, dy1 - dy0, uv, KryptonColor.olz);
        GlBatch.tug.kli(t2.method_71659(), t2.method_75484());
        if (wasBatching) {
            GlBatch.so.mxl();
        }
    }

    static {
        options = new ArrayList<Option>(List.of(NONE));
        textures = new ConcurrentHashMap<String, AtlasTexture>();
        failedFiles = new ConcurrentHashMap<String, Long>();
        CustomBackground.init();
    }

    public static class Option
    implements KryptonEnum {
        public final String file;
        private final String label;
        private final int ord;

        public Option(String file, String label, int ord) {
            this.file = file;
            this.label = label;
            this.ord = ord;
        }

        @Override
        public String name() {
            return this.label;
        }

        @Override
        public int ordinal() {
            return this.ord;
        }

        public String toString() {
            return this.name();
        }
    }
}

