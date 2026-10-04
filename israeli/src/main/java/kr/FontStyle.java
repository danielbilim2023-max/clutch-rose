/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class FontStyle
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static FontStyle djt;
    public static FontStyle oxie;
    public static FontStyle zph;
    public static FontStyle tqm;

    public FontStyle(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
    }

    public static FontStyle vro(String var0) {
        String var1 = var0;
        int var2 = -1;
        switch (var1.hashCode()) {
            case -2094913968: {
                boolean var8 = false;
                StringBuilder var15 = new StringBuilder("Italic");
                if (!var1.equals("Italic")) break;
                var2 = 1;
                break;
            }
            case -1886647253: {
                boolean var6 = false;
                StringBuilder var13 = new StringBuilder("Bold Italic");
                if (!var1.equals("Bold Italic")) break;
                var2 = 2;
                break;
            }
            case 2076325: {
                boolean var4 = false;
                StringBuilder var11 = new StringBuilder("Bold");
                if (!var1.equals("Bold")) break;
                var2 = 0;
                break;
            }
            case 1152091445: {
                boolean var10001 = false;
                StringBuilder var10002 = new StringBuilder("BoldItalic");
                if (!var1.equals("BoldItalic")) break;
                var2 = 3;
            }
        }
        return switch (var2) {
            case 0 -> oxie;
            case 1 -> zph;
            case 2, 3 -> tqm;
            default -> djt;
        };
    }

    public String toString() {
        if (this == oxie) {
            boolean var7 = false;
            StringBuilder var14 = new StringBuilder("Bold");
            return "Bold";
        }
        if (this == zph) {
            boolean var5 = false;
            StringBuilder var12 = new StringBuilder("Italic");
            return "Italic";
        }
        if (this == tqm) {
            boolean var3 = false;
            StringBuilder var10 = new StringBuilder("Bold Italic");
            return "Bold Italic";
        }
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Regular");
        return "Regular";
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public static FontStyle[] values() {
        return new FontStyle[]{djt, oxie, zph, tqm};
    }

    public static FontStyle valueOf(String name) {
        for (FontStyle v : FontStyle.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        FontStyle var10000;
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Regular");
        djt = var10000 = new FontStyle("Regular", 0);
        var10002 = false;
        var10003 = new StringBuilder("Bold");
        oxie = var10000 = new FontStyle("Bold", 1);
        var10002 = false;
        var10003 = new StringBuilder("Italic");
        zph = var10000 = new FontStyle("Italic", 2);
        var10002 = false;
        var10003 = new StringBuilder("BoldItalic");
        tqm = var10000 = new FontStyle("BoldItalic", 3);
    }
}

