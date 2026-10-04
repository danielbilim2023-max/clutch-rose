/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_156
 *  net.minecraft.class_156$class_158
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.stb.STBTTFontinfo
 *  org.lwjgl.stb.STBTruetype
 */
package kr;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kr.BuiltinFontSource;
import kr.FileFontSource;
import kr.FontDescriptor;
import kr.FontFamily;
import kr.FontSource;
import kr.FontStyle;
import net.minecraft.class_156;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;

public class FontScanner {
    public static byte[] txl(InputStream var0) {
        try {
            return var0.readAllBytes();
        }
        catch (Exception var3) {
            PrintStream var10000 = System.err;
            String var2 = var3.getMessage();
            StringBuilder var10001 = new StringBuilder();
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("Error reading from stream: ");
            var10000.println(var10001.append("Error reading from stream: ").append((Object)var2).toString());
            return new byte[0];
        }
    }

    public static FontDescriptor qa(File var0) {
        return FontScanner.fq(FontScanner.bt(var0));
    }

    public static FontDescriptor mfo(String var0) {
        return FontScanner.fq(FontScanner.aje(var0));
    }

    public static FontDescriptor fq(InputStream var0) {
        if (var0 == null) {
            return null;
        }
        byte[] var1 = FontScanner.txl(var0);
        if (var1.length < 5) {
            return null;
        }
        if (var1[0] == 0 && var1[1] == 1 && var1[2] == 0 && var1[3] == 0 && var1[4] == 0) {
            ByteBuffer var2 = BufferUtils.createByteBuffer((int)var1.length).put(var1).flip();
            STBTTFontinfo var3 = STBTTFontinfo.create();
            if (!STBTruetype.stbtt_InitFont((STBTTFontinfo)var3, (ByteBuffer)var2)) {
                return null;
            }
            ByteBuffer var4 = STBTruetype.stbtt_GetFontNameString((STBTTFontinfo)var3, (int)3, (int)1, (int)1033, (int)1);
            ByteBuffer var5 = STBTruetype.stbtt_GetFontNameString((STBTTFontinfo)var3, (int)3, (int)1, (int)1033, (int)2);
            return var5 != null && var4 != null ? new FontDescriptor(StandardCharsets.UTF_16.decode(var4).toString(), FontStyle.vro(StandardCharsets.UTF_16.decode(var5).toString())) : null;
        }
        return null;
    }

    public static Set<String> clw() {
        HashSet<String> var0 = new HashSet<String>();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("java.home");
        String var3 = System.getProperty("java.home");
        StringBuilder var7 = new StringBuilder().append((Object)var3);
        boolean var9 = false;
        StringBuilder var17 = new StringBuilder("/lib/fonts");
        var0.add(var7.append("/lib/fonts").toString());
        for (File var2 : FontScanner.wnh()) {
            if (!var2.exists()) continue;
            var0.add(var2.getAbsolutePath());
        }
        for (File var5 : FontScanner.glw()) {
            if (!var5.exists()) continue;
            var0.add(var5.getAbsolutePath());
        }
        return var0;
    }

    public static List<File> wnh() {
        return switch (class_156.method_668()) {
            case class_156.class_158.field_1133 -> {
                StringBuilder var25 = new StringBuilder("\u8171\u8174\u8179\u0174\u019e\u017f\u817e\u817d\u8179");
                for (int var12 = 0; var12 < 9; ++var12) {
                    int var49 = var25.charAt(var12) + 48 - 209 ^ 0xEA;
                    int var97 = (var49 & 0xFFC0) >> 6;
                    int var50 = (var49 & 0xFFC0) >> 6 | var49 << 10;
                    int var98 = (((var49 & 0xFFC0) >> 6 | var49 << 10) & 0xFE00) >> 9;
                    char var51 = (char)(((var97 | var49 << 10) & 0xFE00) >> 9 | ((var49 & 0xFFC0) >> 6 | var49 << 10) << 7);
                    var25.setCharAt(var12, (char)(var98 | var50 << 7));
                }
                String var0 = System.getProperty(var25.toString());
                StringBuilder var14 = new StringBuilder().append((Object)var0);
                StringBuilder var53 = new StringBuilder("\u0136\u0119\u010a\u010a\u011e\u00f9\u010e\u00f9\u0136\u0126\u0107\u00fb\u00f9\u0106\u0136\u0125\u0101\u00fb\u010c\u0107\u010b\u0107\u0100\u010e\u0136\u012f\u0101\u0108\u00fe\u0107\u010f\u010b\u0136\u0120\u0107\u0108\u010e\u010b");
                for (int var27 = 0; var27 < 38; ++var27) {
                    char var77 = var53.charAt(var27);
                    char var80 = (char)(((((((var77 & 0xFF80) >> 7 | var77 << 9) & 0xFFC0) >> 6 | ((var77 & 0xFF80) >> 7 | var77 << 9) << 10) & 0xFFF8) >> 3 | ((((var77 & 0xFF80) >> 7 | var77 << 9) & 0xFFC0) >> 6 | ((var77 & 0xFF80) >> 7 | var77 << 9) << 10) << 13) - 57 ^ 0xA1);
                    var53.setCharAt(var27, (char)(((((((var77 & 0xFF80) >> 7 | var77 << 9) & 0xFFC0) >> 6 | ((var77 & 0xFF80) >> 7 | var77 << 9) << 10) & 0xFFF8) >> 3 | ((((var77 & 0xFF80) >> 7 | var77 << 9) & 0xFFC0) >> 6 | ((var77 & 0xFF80) >> 7 | var77 << 9) << 10) << 13) - 57 ^ 0xA1));
                }
                File var6 = new File(var14.append(var53.toString()).toString());
                yield List.of(var6);
            }
            case class_156.class_158.field_1137 -> {
                StringBuilder var21 = new StringBuilder("\u80cb\u80ca\u80c3\u00ca\u00a8\u00c5\u80c8\u80c7\u80c3");
                for (int var9 = 0; var9 < 9; ++var9) {
                    int var40 = var21.charAt(var9);
                    int var92 = (var40 & 0xFFC0) >> 6;
                    int var41 = (var40 & 0xFFC0) >> 6 | var40 << 10;
                    int var93 = (((var40 & 0xFFC0) >> 6 | var40 << 10) & 0xFC00) >> 10;
                    var40 = (((var92 | var40 << 10) & 0xFC00) >> 10 | ((var40 & 0xFFC0) >> 6 | var40 << 10) << 6) - 145;
                    var92 = ((var93 | var41 << 6) - 145 & 0xFC00) >> 10;
                    int var43 = ((var93 | var41 << 6) - 145 & 0xFC00) >> 10 | var40 << 6;
                    int var95 = ((((var93 | var41 << 6) - 145 & 0xFC00) >> 10 | var40 << 6) & 0xFFE0) >> 5;
                    char var44 = (char)(((var92 | var40 << 6) & 0xFFE0) >> 5 | (((var93 | var41 << 6) - 145 & 0xFC00) >> 10 | var40 << 6) << 11);
                    var21.setCharAt(var9, (char)(var95 | var43 << 11));
                }
                String var1 = System.getProperty(var21.toString());
                StringBuilder var11 = new StringBuilder().append((Object)var1);
                StringBuilder var46 = new StringBuilder("\u0140\u01b4\u0228\u028c\u024c\u0288\u024c\u02e8\u0140\u019c\u0240\u023c\u0254\u0250\u0140");
                for (int var23 = 0; var23 < 15; ++var23) {
                    int var71 = (var46.charAt(var23) + 104 ^ 0x41) - 130 - 171;
                    char var72 = (char)((var71 & 0xFFFC) >> 2 | var71 << 14);
                    var46.setCharAt(var23, (char)((var71 & 0xFFFC) >> 2 | var71 << 14));
                }
                File var5 = new File(var11.append(var46.toString()).toString());
                yield List.of(var5);
            }
            default -> {
                StringBuilder var10003 = new StringBuilder("\u607b\u507b\ue07b\u587b\ub879\u887b\ub07b\ua07b\ue07b");
                for (int var10002 = 0; var10002 < 9; ++var10002) {
                    int var29 = var10003.charAt(var10002) ^ 0xD7 ^ 0xA8;
                    int var10006 = (var29 & 0xE000) >> 13;
                    int var30 = (var29 & 0xE000) >> 13 | var29 << 3;
                    int var82 = (((var29 & 0xE000) >> 13 | var29 << 3) & 0xC000) >> 14;
                    char var31 = (char)((((var10006 | var29 << 3) & 0xC000) >> 14 | ((var29 & 0xE000) >> 13 | var29 << 3) << 2) ^ 0xF9);
                    var10003.setCharAt(var10002, (char)((var82 | var30 << 2) ^ 0xF9));
                }
                String var2 = System.getProperty(var10003.toString());
                StringBuilder var8 = new StringBuilder().append((Object)var2);
                StringBuilder var33 = new StringBuilder("\u05ba\u059a\u0d5a\u0dba\u0c3a\u0bfa\u0d5a\u05ba\u0e3a\u0cda\u0bfa\u0e1a\u0c7a\u05ba\u0c9a\u0dba\u0d9a\u0e5a\u0e3a");
                for (int var16 = 0; var16 < 19; ++var16) {
                    int var57 = var33.charAt(var16) + 173 - 135;
                    char var60 = (char)((((((var57 & 0xFFFF) >> 0 | var57 << 16) & 0x8000) >> 15 | ((var57 & 0xFFFF) >> 0 | var57 << 16) << 1) & 0xFFC0) >> 6 | ((((var57 & 0xFFFF) >> 0 | var57 << 16) & 0x8000) >> 15 | ((var57 & 0xFFFF) >> 0 | var57 << 16) << 1) << 10);
                    var33.setCharAt(var16, (char)((((((var57 & 0xFFFF) >> 0 | var57 << 16) & 0x8000) >> 15 | ((var57 & 0xFFFF) >> 0 | var57 << 16) << 1) & 0xFFC0) >> 6 | ((((var57 & 0xFFFF) >> 0 | var57 << 16) & 0x8000) >> 15 | ((var57 & 0xFFFF) >> 0 | var57 << 16) << 1) << 10));
                }
                File var10000 = new File(var8.append(var33.toString()).toString());
                var33 = new StringBuilder("\uffcb\uffcd\ufffb\uffcc\u0010\ufff6\uffd1\ufff3\ufffb");
                for (int var18 = 0; var18 < 9; ++var18) {
                    var33.setCharAt(var18, (char)((var33.charAt(var18) + 87 + 135 ^ 0xEE) - 18 + 64));
                }
                String var3 = System.getProperty(var33.toString());
                var10003 = new StringBuilder().append((Object)var3);
                StringBuilder var64 = new StringBuilder("\u0500\u0504\u0424\u0400\u0404\u047c\u0470");
                for (int var37 = 0; var37 < 7; ++var37) {
                    char var87 = var64.charAt(var37);
                    char var90 = (char)(((((((var87 & 0xE000) >> 13 | var87 << 3) & 0xFFE0) >> 5 | ((var87 & 0xE000) >> 13 | var87 << 3) << 11) ^ 0x6D) - 254 & 0xFFFF) >> 0 | (((((var87 & 0xE000) >> 13 | var87 << 3) & 0xFFE0) >> 5 | ((var87 & 0xE000) >> 13 | var87 << 3) << 11) ^ 0x6D) - 254 << 16);
                    var64.setCharAt(var37, (char)(((((((var87 & 0xE000) >> 13 | var87 << 3) & 0xFFE0) >> 5 | ((var87 & 0xE000) >> 13 | var87 << 3) << 11) ^ 0x6D) - 254 & 0xFFFF) >> 0 | (((((var87 & 0xE000) >> 13 | var87 << 3) & 0xFFE0) >> 5 | ((var87 & 0xE000) >> 13 | var87 << 3) << 11) ^ 0x6D) - 254 << 16));
                }
                File var10001 = new File(var10003.append(var64.toString()).toString());
                yield List.of(var10000, var10001);
            }
        };
    }

    public static List<File> glw() {
        return switch (class_156.method_668()) {
            case class_156.class_158.field_1133 -> {
                boolean var7 = false;
                StringBuilder var13 = new StringBuilder("SystemRoot");
                String var0 = System.getenv("SystemRoot");
                StringBuilder var9 = new StringBuilder().append((Object)var0);
                boolean var15 = false;
                StringBuilder var31 = new StringBuilder("\\Fonts");
                File var3 = new File(var9.append("\\Fonts").toString());
                yield List.of(var3);
            }
            case class_156.class_158.field_1137 -> {
                boolean var5 = false;
                StringBuilder var11 = new StringBuilder("/System/Library/Fonts/");
                File var2 = new File("/System/Library/Fonts/");
                yield List.of(var2);
            }
            default -> {
                boolean var10002 = false;
                StringBuilder var10003 = new StringBuilder("/usr/share/fonts/");
                File var10000 = new File("/usr/share/fonts/");
                yield List.of(var10000);
            }
        };
    }

    public static void fuz(List var0, String var1) {
        BuiltinFontSource var3;
        FontDescriptor var2 = FontScanner.mfo(var1);
        if (var2 != null && !FontScanner.hyq(var0, var3 = new BuiltinFontSource(var2, var1))) {
            PrintStream var10000 = System.err;
            String var4 = String.valueOf(var3);
            StringBuilder var10001 = new StringBuilder();
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("Failed to load builtin font ");
            var10000.println(var10001.append("Failed to load builtin font ").append((Object)var4).toString());
        }
    }

    public static void me(List var0, File var1, String[] var2) {
        File[] var3;
        if (var1.exists() && var1.isDirectory() && (var3 = var1.listFiles(var0x -> {
            if (var0x.isFile()) {
                String var10000x = var0x.getName();
                boolean var10001x = false;
                StringBuilder var10002x = new StringBuilder(".ttf");
                if (var10000x.endsWith(".ttf")) {
                    return true;
                }
            }
            return var0x.isDirectory();
        })) != null) {
            for (File var7 : var3) {
                FileFontSource var15;
                if (var7.isDirectory()) {
                    FontScanner.me(var0, var7, var2);
                    continue;
                }
                FontDescriptor var8 = FontScanner.qa(var7);
                if (var8 == null) continue;
                boolean var9 = false;
                for (String var13 : var2) {
                    if (!var13.equals(var8.ker())) continue;
                    var9 = true;
                    break;
                }
                if (var9 || FontScanner.hyq(var0, var15 = new FileFontSource(var8, var7.toPath()))) continue;
                PrintStream var10000 = System.err;
                String var14 = String.valueOf(var15);
                StringBuilder var10001 = new StringBuilder();
                StringBuilder var10003 = new StringBuilder("\uff90\uffed\ufff5\ufffa\ufff1\ufff2\uffae\uffc2\uffff\uffae\ufffa\uffff\uffed\ufff2\uffae\uffc3\uffc5\uffc3\uffc2\ufff1\ufff9\uffae\ufff0\uffff\ufff8\uffc2\uffae");
                for (int var10002 = 0; var10002 < 27; ++var10002) {
                    var10003.setCharAt(var10002, (char)((var10003.charAt(var10002) ^ 0x5E ^ 0x1D ^ 0x60) - 88 + 235));
                }
                var10000.println(var10001.append(var10003.toString()).append((Object)var14).toString());
            }
        }
    }

    public static boolean hyq(List var0, FontSource var1) {
        if (var1 == null) {
            return false;
        }
        FontDescriptor var2 = var1.afa;
        FontFamily var3 = FontScanner.top(var0, var2.ker());
        if (var3 == null) {
            var3 = new FontFamily(var2.ker());
            var0.add(var3);
        }
        return var3.kjy(var2.hps()) ? false : var3.djx(var1);
    }

    public static FontFamily top(List<FontFamily> var0, String var1) {
        for (FontFamily var3 : var0) {
            if (!var3.iro().equalsIgnoreCase(var1)) continue;
            return var3;
        }
        return null;
    }

    public static InputStream aje(String var0) {
        String var1 = var0;
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("/assets/krypton/fonts/");
        var10001 = var10001.append("/assets/krypton/fonts/").append((Object)var1);
        var10002 = false;
        var10003 = new StringBuilder(".ttf");
        return FontScanner.class.getResourceAsStream(var10001.append(".ttf").toString());
    }

    public static InputStream bt(File var0) {
        try {
            return new FileInputStream(var0);
        }
        catch (FileNotFoundException var2) {
            var2.printStackTrace();
            return null;
        }
    }
}

