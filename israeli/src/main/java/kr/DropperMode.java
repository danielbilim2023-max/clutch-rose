/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class DropperMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static DropperMode ar;
    public static DropperMode eat;

    public DropperMode(String var1, int var2) {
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

    public static DropperMode[] values() {
        return new DropperMode[]{ar, eat};
    }

    public static DropperMode valueOf(String name) {
        for (DropperMode v : DropperMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(DropperMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Spawner");
        ar = new DropperMode("Spawner", 0);
        var10000 = false;
        var10001 = new StringBuilder("Order");
        eat = new DropperMode("Order", 1);
    }
}

