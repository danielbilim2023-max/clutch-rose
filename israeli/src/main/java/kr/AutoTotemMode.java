/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class AutoTotemMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static AutoTotemMode sg;
    public static AutoTotemMode cp;

    public AutoTotemMode(String var1, int var2) {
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

    public static AutoTotemMode[] values() {
        return new AutoTotemMode[]{sg, cp};
    }

    public static AutoTotemMode valueOf(String name) {
        for (AutoTotemMode v : AutoTotemMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("ALWAYS");
        sg = new AutoTotemMode("ALWAYS", 0);
        var10000 = false;
        var10001 = new StringBuilder("ON_POP");
        cp = new AutoTotemMode("ON_POP", 1);
    }
}

