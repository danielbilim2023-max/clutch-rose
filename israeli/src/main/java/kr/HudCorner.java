/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class HudCorner
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static HudCorner bq;
    public static HudCorner gd;
    public static HudCorner co;
    public static HudCorner nx;
    public String vc;

    public HudCorner(String var1, int var2, String var3) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
        this.vc = var3;
    }

    public String toString() {
        return this.vc;
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public static HudCorner[] values() {
        return new HudCorner[]{bq, gd, co, nx};
    }

    public static HudCorner valueOf(String name) {
        for (HudCorner v : HudCorner.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        int var19;
        int var10000;
        StringBuilder var10001 = new StringBuilder("\uffcd\uffb6\uffb9\uffc6\uffb5\uffbc\uffbf\uffcd");
        for (var10000 = 0; var10000 < 8; ++var10000) {
            var10001.setCharAt(var10000, (char)((var10001.charAt(var10000) - 180 ^ 0xC9) + 218 - 165 + 79));
        }
        String var1 = var10001.toString();
        StringBuilder var10003 = new StringBuilder("\u157a\u12da\u12fa\u10fa\u167a\u179a\u17ba\u117a");
        for (var19 = 0; var19 < 8; ++var19) {
            int var50 = var10003.charAt(var19) + 6;
            char var51 = (char)((((var50 & 0xFFE0) >> 5 | var50 << 11) - 9 ^ 0x28) - 55);
            var10003.setCharAt(var19, (char)((((var50 & 0xFFE0) >> 5 | var50 << 11) - 9 ^ 0x28) - 55));
        }
        bq = new HudCorner(var1, 0, var10003.toString());
        var10001 = new StringBuilder("\u0281\u023a\u0285\u028a\u0283\u0220\u0232\u021d\u0281");
        for (var10000 = 0; var10000 < 9; ++var10000) {
            var10001.setCharAt(var10000, (char)((var10001.charAt(var10000) - 155 ^ 0xE4 ^ 0xB5) - 245 ^ 0x96));
        }
        String var4 = var10001.toString();
        var10003 = new StringBuilder("\uff64\ubf62\uff5d\uff51\u7f65\u3f63\ubf60\uff63\uff5c");
        for (var19 = 0; var19 < 9; ++var19) {
            int var54 = var10003.charAt(var19) + 180;
            int var80 = (var54 & 0xC000) >> 14;
            int var55 = (var54 & 0xC000) >> 14 | var54 << 2;
            int var81 = (((var54 & 0xC000) >> 14 | var54 << 2) & 0) >> 16;
            char var56 = (char)((((var80 | var54 << 2) & 0) >> 16 | ((var54 & 0xC000) >> 14 | var54 << 2) << 0) ^ 0xE7 ^ 0xD3);
            var10003.setCharAt(var19, (char)((var81 | var55 << 0) ^ 0xE7 ^ 0xD3));
        }
        gd = new HudCorner(var4, 1, var10003.toString());
        var10001 = new StringBuilder("\ufa0d\ufa18\ufa1f\ufa1f\ufa18\ufa16\ufa28\ufa17\ufa0e\ufa11\ufa1f");
        for (var10000 = 0; var10000 < 11; ++var10000) {
            var19 = var10001.charAt(var10000) ^ 0x61;
            int var58 = (var19 & 0xFFF8) >> 3;
            int var27 = ((var19 & 0xFFF8) >> 3 | var19 << 13) ^ 0xB4;
            int var59 = ((((var19 & 0xFFF8) >> 3 | var19 << 13) ^ 0xB4) & 0xE000) >> 13;
            char var28 = (char)(((((var58 | var19 << 13) ^ 0xB4) & 0xE000) >> 13 | (((var19 & 0xFFF8) >> 3 | var19 << 13) ^ 0xB4) << 3) + 118);
            var10001.setCharAt(var10000, (char)((var59 | var27 << 3) + 118));
        }
        String var7 = var10001.toString();
        var10003 = new StringBuilder("\u2404\u7e04\u8804\u8804\u7e04\u7a04\ue003\u3804\u6a04\u6c04\u8804");
        for (var19 = 0; var19 < 11; ++var19) {
            char var61 = var10003.charAt(var19);
            int var82 = (var61 & 0xFC00) >> 10;
            int var62 = ((var61 & 0xFC00) >> 10 | var61 << 6) - 252 + 64 - 44;
            int var83 = (((var61 & 0xFC00) >> 10 | var61 << 6) - 252 + 64 - 44 & 0x8000) >> 15;
            var61 = (char)(((var82 | var61 << 6) - 252 + 64 - 44 & 0x8000) >> 15 | ((var61 & 0xFC00) >> 10 | var61 << 6) - 252 + 64 - 44 << 1);
            var10003.setCharAt(var19, (char)(var83 | var62 << 1));
        }
        co = new HudCorner(var7, 2, var10003.toString());
        var10001 = new StringBuilder("\u4e2f\u4eff\u4f4f\u4f4f\u4eff\u4edf\u4fff\u4f2f\u4e9f\u4e7f\u4e8f\u4f4f");
        for (var10000 = 0; var10000 < 12; ++var10000) {
            char var33 = var10001.charAt(var10000);
            int var65 = (var33 & 0xE000) >> 13;
            int var34 = ((var33 & 0xE000) >> 13 | var33 << 3) ^ 0xFA;
            int var66 = ((((var33 & 0xE000) >> 13 | var33 << 3) ^ 0xFA) & 0xFF80) >> 7;
            var33 = (char)(((((var65 | var33 << 3) ^ 0xFA) & 0xFF80) >> 7 | (((var33 & 0xE000) >> 13 | var33 << 3) ^ 0xFA) << 9) ^ 0xED ^ 0x4C);
            var10001.setCharAt(var10000, (char)((var66 | var34 << 9) ^ 0xED ^ 0x4C));
        }
        String var10 = var10001.toString();
        var10003 = new StringBuilder("\ufa3f\u0540\u0680\u0680\u0540\u04c0\uf1bf\ufe3f\u03c0\u0340\u0380\u0680");
        for (var19 = 0; var19 < 12; ++var19) {
            char var68 = var10003.charAt(var19);
            char var71 = (char)(((((((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 & 0xF800) >> 11 | ((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 << 5) & 0xFC00) >> 10 | ((((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 & 0xF800) >> 11 | ((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 << 5) << 6) + 90);
            var10003.setCharAt(var19, (char)(((((((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 & 0xF800) >> 11 | ((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 << 5) & 0xFC00) >> 10 | ((((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 & 0xF800) >> 11 | ((var68 & 0xFFFE) >> 1 | var68 << 15) + 0 << 5) << 6) + 90));
        }
        nx = new HudCorner(var10, 3, var10003.toString());
    }
}

