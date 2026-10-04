/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_3414
 *  net.minecraft.class_3417
 */
package kr;

import kr.KryptonColor;
import kr.KryptonEnum;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public class NotificationType
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static NotificationType ivus;
    public static NotificationType yh;
    public static NotificationType wkz;
    public static NotificationType al;
    public String vc;
    public KryptonColor eoq;
    public class_1792 ate;
    public class_3414 sif;

    public NotificationType(String var1, int var2, String var3, KryptonColor var4, class_1792 var5, class_3414 var6) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
        this.vc = var3;
        this.eoq = var4;
        this.ate = var5;
        this.sif = var6;
    }

    public String jsr() {
        return this.vc;
    }

    public KryptonColor cmc() {
        return new KryptonColor(this.eoq.kfl, this.eoq.smq, this.eoq.gx, this.eoq.qg);
    }

    public class_1799 lnd() {
        return new class_1799((class_1935)this.ate);
    }

    public class_3414 gj() {
        return this.sif;
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public String toString() {
        return this.name();
    }

    public static NotificationType[] values() {
        return new NotificationType[]{ivus, yh, wkz, al};
    }

    public static NotificationType valueOf(String name) {
        for (NotificationType v : NotificationType.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        int var22;
        int var10000;
        StringBuilder var10001 = new StringBuilder("\u1f1d\u111d\u011d\u131d");
        for (var10000 = 0; var10000 < 4; ++var10000) {
            int var18 = var10001.charAt(var10000) - 179 ^ 0x6B;
            int var10004 = (var18 & 0xF000) >> 12;
            int var19 = (var18 & 0xF000) >> 12 | var18 << 4;
            int var53 = (((var18 & 0xF000) >> 12 | var18 << 4) & 0xE000) >> 13;
            char var20 = (char)((((var10004 | var18 << 4) & 0xE000) >> 13 | ((var18 & 0xF000) >> 12 | var18 << 4) << 3) ^ 0xC6);
            var10001.setCharAt(var10000, (char)((var53 | var19 << 3) ^ 0xC6));
        }
        String var1 = var10001.toString();
        StringBuilder var42 = new StringBuilder("\u2980\u32c0\u30c0\u3300");
        for (var22 = 0; var22 < 4; ++var22) {
            char var55 = var42.charAt(var22);
            char var58 = (char)(((((((var55 & 0xFFF0) >> 4 | var55 << 12) & 0xFFFF) >> 0 | ((var55 & 0xFFF0) >> 4 | var55 << 12) << 16) & 0xFFFC) >> 2 | ((((var55 & 0xFFF0) >> 4 | var55 << 12) & 0xFFFF) >> 0 | ((var55 & 0xFFF0) >> 4 | var55 << 12) << 16) << 14) - 2 - 91);
            var42.setCharAt(var22, (char)(((((((var55 & 0xFFF0) >> 4 | var55 << 12) & 0xFFFF) >> 0 | ((var55 & 0xFFF0) >> 4 | var55 << 12) << 16) & 0xFFFC) >> 2 | ((((var55 & 0xFFF0) >> 4 | var55 << 12) & 0xFFFF) >> 0 | ((var55 & 0xFFF0) >> 4 | var55 << 12) << 16) << 14) - 2 - 91));
        }
        ivus = new NotificationType(var1, 0, var42.toString(), new KryptonColor(120, 170, 255, 255), class_1802.field_8407, (class_3414)class_3417.field_15204.comp_349());
        var10001 = new StringBuilder("\u0158\u0156\u0128\u0128\u0126\u0158\u0158");
        for (var10000 = 0; var10000 < 7; ++var10000) {
            var22 = var10001.charAt(var10000) ^ 0x3D ^ 0x23;
            char var26 = (char)(((var22 & 0xFFFF) >> 0 | var22 << 16) - 71 - 172);
            var10001.setCharAt(var10000, (char)(((var22 & 0xFFFF) >> 0 | var22 << 16) - 71 - 172));
        }
        String var4 = var10001.toString();
        var42 = new StringBuilder("\u05eb\u078b\u06eb\u06eb\u068b\u07eb\u07eb");
        for (var22 = 0; var22 < 7; ++var22) {
            int var62 = (var42.charAt(var22) ^ 0x4F) - 140 + 24;
            int var88 = (var62 & 0xFFF0) >> 4;
            int var63 = (var62 & 0xFFF0) >> 4 | var62 << 12;
            int var89 = (((var62 & 0xFFF0) >> 4 | var62 << 12) & 0) >> 16;
            char var64 = (char)(((var88 | var62 << 12) & 0) >> 16 | ((var62 & 0xFFF0) >> 4 | var62 << 12) << 0);
            var42.setCharAt(var22, (char)(var89 | var63 << 0));
        }
        yh = new NotificationType(var4, 1, var42.toString(), new KryptonColor(90, 210, 120, 255), class_1802.field_8687, (class_3414)class_3417.field_14793.comp_349());
        var10001 = new StringBuilder("\u032f\u02d7\u031b\u030b");
        for (var10000 = 0; var10000 < 4; ++var10000) {
            var22 = var10001.charAt(var10000) + 93;
            int var66 = (var22 & 0xFFFC) >> 2;
            int var32 = ((var22 & 0xFFFC) >> 2 | var22 << 14) - 89 - 51;
            int var67 = (((var22 & 0xFFFC) >> 2 | var22 << 14) - 89 - 51 & 0) >> 16;
            char var33 = (char)(((var66 | var22 << 14) - 89 - 51 & 0) >> 16 | ((var22 & 0xFFFC) >> 2 | var22 << 14) - 89 - 51 << 0);
            var10001.setCharAt(var10000, (char)(var67 | var32 << 0));
        }
        String var7 = var10001.toString();
        var42 = new StringBuilder("\u109d\u10ab\u10ba\u10b6\u10b3\u10b6\u10ad");
        for (var22 = 0; var22 < 7; ++var22) {
            char var69 = var42.charAt(var22);
            char var72 = (char)(((((((var69 & 0xFFF8) >> 3 | var69 << 13) & 0xFE00) >> 9 | ((var69 & 0xFFF8) >> 3 | var69 << 13) << 7) - 145 & 0xFFF0) >> 4 | ((((var69 & 0xFFF8) >> 3 | var69 << 13) & 0xFE00) >> 9 | ((var69 & 0xFFF8) >> 3 | var69 << 13) << 7) - 145 << 12) ^ 0xC3);
            var42.setCharAt(var22, (char)(((((((var69 & 0xFFF8) >> 3 | var69 << 13) & 0xFE00) >> 9 | ((var69 & 0xFFF8) >> 3 | var69 << 13) << 7) - 145 & 0xFFF0) >> 4 | ((((var69 & 0xFFF8) >> 3 | var69 << 13) & 0xFE00) >> 9 | ((var69 & 0xFFF8) >> 3 | var69 << 13) << 7) - 145 << 12) ^ 0xC3));
        }
        wkz = new NotificationType(var7, 2, var42.toString(), new KryptonColor(245, 200, 80, 255), class_1802.field_8601, (class_3414)class_3417.field_14624.comp_349());
        var10001 = new StringBuilder("\u00fa\u00c9\u00c9\u00c4\u00c9");
        for (var10000 = 0; var10000 < 5; ++var10000) {
            var10001.setCharAt(var10000, (char)(((var10001.charAt(var10000) ^ 0x83 ^ 0xE2) + 76 ^ 0x48) - 106));
        }
        String var10 = var10001.toString();
        var42 = new StringBuilder("\ucf31\ud5f1\ud5f1\ud5b1\ud5f1");
        for (var22 = 0; var22 < 5; ++var22) {
            int var75 = var42.charAt(var22) - 50;
            char var76 = (char)((((var75 & 0xFFC0) >> 6 | var75 << 10) ^ 9) + 140 + 135);
            var42.setCharAt(var22, (char)((((var75 & 0xFFC0) >> 6 | var75 << 10) ^ 9) + 140 + 135));
        }
        al = new NotificationType(var10, 3, var42.toString(), new KryptonColor(240, 90, 90, 255), class_1802.field_8077, class_3417.field_14833);
    }
}

