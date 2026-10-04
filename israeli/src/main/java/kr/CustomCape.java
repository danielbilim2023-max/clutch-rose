/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.class_1011
 *  net.minecraft.class_1043
 *  net.minecraft.class_1044
 *  net.minecraft.class_12079$class_12081
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 */
package kr;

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
import kr.CustomBackground;
import kr.EnumSetting;
import kr.KryptonClient;
import kr.KryptonEnum;
import kr.Module;
import kr.ModuleCategory;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_12079;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public class CustomCape
extends Module {
    public static final Option NONE = new Option("", "None", 0);
    public static Path dir;
    private static List<Option> options;
    private static final Map<String, class_2960> textures;
    private static final Map<String, Long> failedFiles;
    public static EnumSetting capeSetting;

    public CustomCape() {
        super("Custom Cape", "Wear an image from customcape as your cape", -1, ModuleCategory.RENDER);
        CustomCape.rescan();
        capeSetting = new EnumSetting<Option>("Cape", NONE, Option.class);
        CustomCape.syncSetting();
        this.addSettings(capeSetting);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        CustomCape.rescan();
    }

    public static void init() {
        dir = FabricLoader.getInstance().getGameDir().resolve("customcape");
        try {
            Files.createDirectories(dir, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            // empty catch block
        }
        CustomCape.rescan();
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
        CustomCape.syncSetting();
    }

    public static synchronized void syncSetting() {
        EnumSetting s = capeSetting;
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
        EnumSetting s = capeSetting;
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

    public static class_2960 textureId(Option o) {
        class_2960 class_29602;
        block18: {
            if (o == null || o.file.isEmpty()) {
                return null;
            }
            class_2960 id = textures.get(o.file);
            if (id != null) {
                return id;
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
                class_1011 img = CustomBackground.readImage(in);
                String safe = o.file.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9/._-]", "_");
                class_2960 nid = KryptonClient.ou("cape/" + safe);
                if (nid == null) {
                    throw new IOException("bad texture id for " + o.file);
                }
                CustomCape.thisMc().method_1531().method_4616(nid, (class_1044)new class_1043(() -> "krypton_cape", img));
                textures.put(o.file, nid);
                textures.keySet().removeIf(k -> !Files.isRegularFile(dir.resolve((String)k), new LinkOption[0]));
                class_29602 = nid;
                if (in == null) break block18;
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
                            System.err.println("[Krypton] failed to load cape " + o.file + ": " + String.valueOf(e));
                        }
                    }
                    catch (IOException ignored) {
                        System.err.println("[Krypton] failed to load cape " + o.file + ": " + String.valueOf(e));
                    }
                    return null;
                }
            }
            in.close();
        }
        return class_29602;
    }

    private static class_310 thisMc() {
        return KryptonClient.lr;
    }

    static {
        options = new ArrayList<Option>(List.of(NONE));
        textures = new ConcurrentHashMap<String, class_2960>();
        failedFiles = new ConcurrentHashMap<String, Long>();
        CustomCape.init();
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

    public static class CapeAsset
    implements class_12079.class_12081 {
        private final class_2960 path;

        public CapeAsset(class_2960 path) {
            this.path = path;
        }

        public class_2960 comp_3626() {
            return this.path;
        }

        public class_2960 comp_3627() {
            return this.path;
        }
    }
}

