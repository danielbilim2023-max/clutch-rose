/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class HudSortMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static HudSortMode saa;
    public static HudSortMode wdq;
    public static HudSortMode dwa;
    public String name;

    public HudSortMode(String var1, int var2, String var3) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
        this.name = var3;
    }

    public String toString() {
        return this.name;
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public static HudSortMode[] values() {
        return new HudSortMode[]{saa, wdq, dwa};
    }

    public static HudSortMode valueOf(String name) {
        for (HudSortMode v : HudSortMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        int var18;
        int var10000;
        StringBuilder var10001 = new StringBuilder("\u1680\u1710\u16e0\u1770\u1600\u1740");
        for (var10000 = 0; var10000 < 6; ++var10000) {
            char var13 = var10001.charAt(var10000);
            char var16 = (char)((((((((var13 & 0xF800) >> 11 | var13 << 5) & 0x8000) >> 15 | ((var13 & 0xF800) >> 11 | var13 << 5) << 1) & 0xFC00) >> 10 | ((((var13 & 0xF800) >> 11 | var13 << 5) & 0x8000) >> 15 | ((var13 & 0xF800) >> 11 | var13 << 5) << 1) << 6) ^ 0x5A) - 230);
            var10001.setCharAt(var10000, (char)((((((((var13 & 0xF800) >> 11 | var13 << 5) & 0x8000) >> 15 | ((var13 & 0xF800) >> 11 | var13 << 5) << 1) & 0xFC00) >> 10 | ((((var13 & 0xF800) >> 11 | var13 << 5) & 0x8000) >> 15 | ((var13 & 0xF800) >> 11 | var13 << 5) << 1) << 6) ^ 0x5A) - 230));
        }
        String var1 = var10001.toString();
        StringBuilder var37 = new StringBuilder("\u339d\u3ddd\u3c1d\u3e5d\u399d\u3a9d");
        for (var18 = 0; var18 < 6; ++var18) {
            int var51 = var37.charAt(var18) + 160 + 195;
            int var10006 = (var51 & 0xFFF0) >> 4;
            int var52 = (var51 & 0xFFF0) >> 4 | var51 << 12;
            int var77 = (((var51 & 0xFFF0) >> 4 | var51 << 12) & 0xFFFC) >> 2;
            char var53 = (char)((((var10006 | var51 << 12) & 0xFFFC) >> 2 | ((var51 & 0xFFF0) >> 4 | var51 << 12) << 14) ^ 0x98);
            var37.setCharAt(var18, (char)((var77 | var52 << 14) ^ 0x98));
        }
        saa = new HudSortMode(var1, 0, var37.toString());
        var10001 = new StringBuilder("\uffc1\uffcc\uffd0\uffc8\uffc1\uffc2\uffc5\uffd4\uffc9\uffc3\uffc1\uffcc");
        for (var10000 = 0; var10000 < 12; ++var10000) {
            var18 = var10001.charAt(var10000) - 36;
            int var55 = (var18 & 0xFFFF) >> 0;
            int var22 = (var18 & 0xFFFF) >> 0 | var18 << 16;
            int var56 = (((var18 & 0xFFFF) >> 0 | var18 << 16) & 0xFFFF) >> 0;
            char var23 = (char)((((var55 | var18 << 16) & 0xFFFF) >> 0 | ((var18 & 0xFFFF) >> 0 | var18 << 16) << 16) - 79 + 243);
            var10001.setCharAt(var10000, (char)((var56 | var22 << 16) - 79 + 243));
        }
        String var4 = var10001.toString();
        var37 = new StringBuilder("\u5a02\u4f82\u4182\u4d82\u4a02\u4882\u4c02\u4382\u4e02\u4902\u4a02\u4f82");
        for (var18 = 0; var18 < 12; ++var18) {
            int var58 = var37.charAt(var18) + 82 - 91 ^ 0xF9;
            char var59 = (char)(((var58 & 0xFF80) >> 7 | var58 << 9) ^ 0xF3);
            var37.setCharAt(var18, (char)(((var58 & 0xFF80) >> 7 | var58 << 9) ^ 0xF3));
        }
        wdq = new HudSortMode(var4, 1, var37.toString());
        var10001 = new StringBuilder("\u09b5\u0935\u0c75\u0835\u08b5\u0ab5\u0df5\u0f35");
        for (var10000 = 0; var10000 < 8; ++var10000) {
            var18 = var10001.charAt(var10000) - 53;
            char var31 = (char)(((((((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) & 0xFFF0) >> 4 | (((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) << 12) & 0xE000) >> 13 | (((((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) & 0xFFF0) >> 4 | (((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) << 12) << 3);
            var10001.setCharAt(var10000, (char)(((((((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) & 0xFFF0) >> 4 | (((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) << 12) & 0xE000) >> 13 | (((((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) & 0xFFF0) >> 4 | (((var18 & 0xFFE0) >> 5 | var18 << 11) ^ 0xCA) << 12) << 3));
        }
        String var7 = var10001.toString();
        var37 = new StringBuilder("\u224c\u314c\u3acc\u334c\u344c\u384c\u39cc\u3d4c");
        for (var18 = 0; var18 < 8; ++var18) {
            int var65 = var37.charAt(var18);
            int var79 = (var65 & 0xFFFE) >> 1;
            int var66 = ((var65 & 0xFFFE) >> 1 | var65 << 15) - 102;
            int var80 = (((var65 & 0xFFFE) >> 1 | var65 << 15) - 102 & 0xFF80) >> 7;
            var65 = ((var79 | var65 << 15) - 102 & 0xFF80) >> 7 | ((var65 & 0xFFFE) >> 1 | var65 << 15) - 102 << 9;
            var79 = ((var80 | var66 << 9) & 0xE000) >> 13;
            int var68 = ((var80 | var66 << 9) & 0xE000) >> 13 | var65 << 3;
            int var82 = ((((var80 | var66 << 9) & 0xE000) >> 13 | var65 << 3) & 0xFFFC) >> 2;
            char var69 = (char)(((var79 | var65 << 3) & 0xFFFC) >> 2 | (((var80 | var66 << 9) & 0xE000) >> 13 | var65 << 3) << 14);
            var37.setCharAt(var18, (char)(var82 | var68 << 14));
        }
        dwa = new HudSortMode(var7, 2, var37.toString());
    }
}

