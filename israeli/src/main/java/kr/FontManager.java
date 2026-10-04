/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kr.CustomFont;
import kr.FontFamily;
import kr.FontScanner;
import kr.FontSource;
import kr.FontStyle;

public class FontManager {
    public static String[] fvh;
    public static List<FontFamily> exj;
    public static String kab;
    public static FontSource stp;
    public static CustomFont jgt;
    public static boolean eck;

    public static void ke() {
        if (!eck) {
            eck = true;
            FontManager.dqk();
        }
    }

    public static void dqk() {
        exj.clear();
        for (String var3 : fvh) {
            FontScanner.fuz(exj, var3);
        }
        for (String var5 : FontScanner.clw()) {
            FontScanner.me(exj, new File(var5), fvh);
        }
        exj.sort(Comparator.comparing(FontFamily::iro));
        kab = FontScanner.mfo(fvh[0]).ker();
        stp = FontManager.ypc(kab).fg(FontStyle.djt);
        FontManager.jjx(stp);
    }

    public static void jjx(FontSource var0) {
        if (jgt != null) {
            if (FontManager.jgt.kj.equals(var0)) {
                return;
            }
            jgt.sue();
        }
        try {
            jgt = new CustomFont(var0);
        }
        catch (Exception var4) {
            if (var0.equals(stp)) {
                String var2 = String.valueOf(var0);
                StringBuilder var7 = new StringBuilder();
                boolean var9 = false;
                StringBuilder var15 = new StringBuilder("Failed to load default font: ");
                RuntimeException var5 = new RuntimeException(var7.append("Failed to load default font: ").append((Object)var2).toString(), var4);
                throw var5;
            }
            PrintStream var10000 = System.err;
            String var3 = String.valueOf(var0);
            StringBuilder var10001 = new StringBuilder();
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("Failed to load font: ");
            var10000.println(var10001.append("Failed to load font: ").append((Object)var3).toString());
            var4.printStackTrace();
            FontManager.jjx(stp);
        }
    }

    public static FontFamily ypc(String var0) {
        for (FontFamily var2 : exj) {
            if (!var2.iro().equalsIgnoreCase(var0)) continue;
            return var2;
        }
        return null;
    }

    static {
        String[] var10000 = new String[1];
        boolean var10003 = false;
        StringBuilder var10004 = new StringBuilder("font");
        var10000[0] = "font";
        fvh = var10000;
        exj = new ArrayList<FontFamily>();
        eck = false;
    }
}

