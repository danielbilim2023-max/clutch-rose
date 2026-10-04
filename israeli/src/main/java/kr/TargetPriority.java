/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class TargetPriority
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static TargetPriority vaj;
    public static TargetPriority td;

    public TargetPriority(String var1, int var2) {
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

    public static TargetPriority[] values() {
        return new TargetPriority[]{vaj, td};
    }

    public static TargetPriority valueOf(String name) {
        for (TargetPriority v : TargetPriority.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Nearest");
        vaj = new TargetPriority("Nearest", 0);
        var10000 = false;
        var10001 = new StringBuilder("Named");
        td = new TargetPriority("Named", 1);
    }
}

