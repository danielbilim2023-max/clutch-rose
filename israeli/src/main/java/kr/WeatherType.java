/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 */
package kr;

import kr.KryptonColor;
import kr.KryptonEnum;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;

public class WeatherType
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static WeatherType CLEAR;
    public static WeatherType RAIN;
    public static WeatherType THUNDER;
    public String dqv;
    public String uyr;
    public class_1799 jbp;
    public KryptonColor eoq;

    public WeatherType(String var1, int var2, String var3, String var4, class_1799 var5, KryptonColor var6) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
        this.dqv = var3;
        this.uyr = var4;
        this.jbp = var5;
        this.eoq = var6;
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

    public static WeatherType[] values() {
        return new WeatherType[]{CLEAR, RAIN, THUNDER};
    }

    public static WeatherType valueOf(String name) {
        for (WeatherType v : WeatherType.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        int var17;
        int var10000;
        StringBuilder var10001 = new StringBuilder("\ue5a3\u75a4\u05a4\uc5a3\ud5a4");
        for (var10000 = 0; var10000 < 5; ++var10000) {
            char var13 = var10001.charAt(var10000);
            int var10004 = (var13 & 0xFFE0) >> 5;
            int var14 = ((var13 & 0xFFE0) >> 5 | var13 << 11) + 245 + 120 + 230;
            int var49 = (((var13 & 0xFFE0) >> 5 | var13 << 11) + 245 + 120 + 230 & 0xFF80) >> 7;
            var13 = (char)(((var10004 | var13 << 11) + 245 + 120 + 230 & 0xFF80) >> 7 | ((var13 & 0xFFE0) >> 5 | var13 << 11) + 245 + 120 + 230 << 9);
            var10001.setCharAt(var10000, (char)(var49 | var14 << 9));
        }
        String var1 = var10001.toString();
        StringBuilder var35 = new StringBuilder("\u1775\u6f74\u2774\u0774\u9f74\u0f76\u9775\u5774\u4774\u2774\u9774");
        for (var17 = 0; var17 < 11; ++var17) {
            char var51 = var35.charAt(var17);
            char var54 = (char)((((((((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) & 0xF000) >> 12 | (((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) << 4) ^ 0x47) & 0xF800) >> 11 | ((((((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) & 0xF000) >> 12 | (((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) << 4) ^ 0x47) << 5);
            var35.setCharAt(var17, (char)((((((((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) & 0xF000) >> 12 | (((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) << 4) ^ 0x47) & 0xF800) >> 11 | ((((((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) & 0xF000) >> 12 | (((var51 & 0xFFF0) >> 4 | var51 << 12) ^ 0xF3) << 4) ^ 0x47) << 5));
        }
        String var19 = var35.toString();
        StringBuilder var56 = new StringBuilder("\u059e\u068e\u070e\u075e\u027e\u07ae\u07be\u076e\u077e\u077e\u06ce\u06be");
        for (int var37 = 0; var37 < 12; ++var37) {
            int var78 = var56.charAt(var37) - 66 - 199 + 59;
            char var79 = (char)(((var78 & 0xFFF0) >> 4 | var78 << 12) + 5);
            var56.setCharAt(var37, (char)(((var78 & 0xFFF0) >> 4 | var78 << 12) + 5));
        }
        CLEAR = new WeatherType(var1, 0, var19, var56.toString(), new class_1799((class_1935)class_1802.field_17525), new KryptonColor(255, 200, 60, 255));
        var10001 = new StringBuilder("\ufd4b\ufca3\ufd63\ufd6b");
        for (var10000 = 0; var10000 < 4; ++var10000) {
            var17 = (var10001.charAt(var10000) ^ 0x61) + 117;
            char var22 = (char)(((var17 & 0xFFF8) >> 3 | var17 << 13) + 125 ^ 0x62);
            var10001.setCharAt(var10000, (char)(((var17 & 0xFFF8) >> 3 | var17 << 13) + 125 ^ 0x62));
        }
        String var4 = var10001.toString();
        var35 = new StringBuilder("\u29e9\u3069\u3469\u37e9");
        for (var17 = 0; var17 < 4; ++var17) {
            int var60 = var35.charAt(var17) - 226 + 205 ^ 0xD4;
            int var99 = (var60 & 0xFE00) >> 9;
            int var61 = (var60 & 0xFE00) >> 9 | var60 << 7;
            int var100 = (((var60 & 0xFE00) >> 9 | var60 << 7) & 0xC000) >> 14;
            char var62 = (char)(((var99 | var60 << 7) & 0xC000) >> 14 | ((var60 & 0xFE00) >> 9 | var60 << 7) << 2);
            var35.setCharAt(var17, (char)(var100 | var61 << 2));
        }
        String var26 = var35.toString();
        var56 = new StringBuilder("\uf48f\uf69f\uf5af\uf6bf\uf69f\uf5ef\uf59f\uf05f\uf6bf\uf5af\uf52f\uf57f\uf52f\uf57f\uf5cf");
        for (int var42 = 0; var42 < 15; ++var42) {
            char var84 = var56.charAt(var42);
            int var108 = (var84 & 0xFE00) >> 9;
            int var85 = (var84 & 0xFE00) >> 9 | var84 << 7;
            int var109 = (((var84 & 0xFE00) >> 9 | var84 << 7) & 0xF800) >> 11;
            var84 = (char)(((((var108 | var84 << 7) & 0xF800) >> 11 | ((var84 & 0xFE00) >> 9 | var84 << 7) << 5) ^ 0x8A) - 28 + 173);
            var56.setCharAt(var42, (char)(((var109 | var85 << 5) ^ 0x8A) - 28 + 173));
        }
        RAIN = new WeatherType(var4, 1, var26, var56.toString(), new class_1799((class_1935)class_1802.field_8705), new KryptonColor(80, 150, 230, 255));
        var10001 = new StringBuilder("\uffa1\uff9b\u7fa2\uff9e\uff99\u7f9a\uffa0");
        for (var10000 = 0; var10000 < 7; ++var10000) {
            char var28 = var10001.charAt(var10000);
            char var29 = (char)(((var28 & 0x8000) >> 15 | var28 << 1) + 83 + 80 - 125 + 235);
            var10001.setCharAt(var10000, (char)(((var28 & 0x8000) >> 15 | var28 << 1) + 83 + 80 - 125 + 235));
        }
        String var7 = var10001.toString();
        var35 = new StringBuilder("\u967e\u98fe\u9a9e\u99be\u987e\u989e\u9a3e\u9a5e\u9a7e\u99de\u9a3e\u999e");
        for (var17 = 0; var17 < 12; ++var17) {
            char var68 = var35.charAt(var17);
            char var71 = (char)((((((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 & 0xFFF8) >> 3 | ((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 << 13) & 0xFE00) >> 9 | ((((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 & 0xFFF8) >> 3 | ((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 << 13) << 7);
            var35.setCharAt(var17, (char)((((((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 & 0xFFF8) >> 3 | ((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 << 13) & 0xFE00) >> 9 | ((((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 & 0xFFF8) >> 3 | ((var68 & 0xFE00) >> 9 | var68 << 7) + 230 - 44 << 13) << 7));
        }
        String var33 = var35.toString();
        var56 = new StringBuilder("\u0297\u046f\u05b7\u059f\u05a7\u030f\u05c7\u05bf\u0517\u05b7\u05a7\u05c7\u05bf\u05f7");
        for (int var47 = 0; var47 < 14; ++var47) {
            int var92 = var56.charAt(var47) ^ 0xA7;
            int var110 = (var92 & 0x8000) >> 15;
            int var93 = (var92 & 0x8000) >> 15 | var92 << 1;
            int var111 = (((var92 & 0x8000) >> 15 | var92 << 1) & 0xFFF0) >> 4;
            char var94 = (char)(((((var110 | var92 << 1) & 0xFFF0) >> 4 | ((var92 & 0x8000) >> 15 | var92 << 1) << 12) ^ 0x39) - 44);
            var56.setCharAt(var47, (char)(((var111 | var93 << 12) ^ 0x39) - 44));
        }
        THUNDER = new WeatherType(var7, 2, var33, var56.toString(), new class_1799((class_1935)class_1802.field_27051), new KryptonColor(220, 80, 80, 255));
    }
}

