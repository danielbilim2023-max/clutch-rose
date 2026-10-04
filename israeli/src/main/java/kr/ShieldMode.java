/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class ShieldMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ShieldMode ekp;
    public static ShieldMode kcl;

    public ShieldMode(String var1, int var2) {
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

    public static ShieldMode[] values() {
        return new ShieldMode[]{ekp, kcl};
    }

    public static ShieldMode valueOf(String name) {
        for (ShieldMode v : ShieldMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Automatic");
        ekp = new ShieldMode("Automatic", 0);
        var10000 = false;
        var10001 = new StringBuilder("Manual");
        kcl = new ShieldMode("Manual", 1);
    }
}

