/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class TpaMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static TpaMode fyb;
    public static TpaMode ldd;

    public TpaMode(String var1, int var2) {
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

    public static TpaMode[] values() {
        return new TpaMode[]{fyb, ldd};
    }

    public static TpaMode valueOf(String name) {
        for (TpaMode v : TpaMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Tpa");
        fyb = new TpaMode("Tpa", 0);
        var10000 = false;
        var10001 = new StringBuilder("Tpahere");
        ldd = new TpaMode("Tpahere", 1);
    }
}

