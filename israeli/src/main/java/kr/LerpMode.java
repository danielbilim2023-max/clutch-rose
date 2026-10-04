/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class LerpMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static LerpMode ou;
    public static LerpMode byw;
    public static LerpMode kh;

    public LerpMode(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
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

    public static LerpMode[] values() {
        return new LerpMode[]{ou, byw, kh};
    }

    public static LerpMode valueOf(String name) {
        for (LerpMode v : LerpMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Normal");
        ou = new LerpMode("Normal", 0);
        var10000 = false;
        var10001 = new StringBuilder("Smoothstep");
        byw = new LerpMode("Smoothstep", 1);
        var10000 = false;
        var10001 = new StringBuilder("EaseOut");
        kh = new LerpMode("EaseOut", 2);
    }
}

