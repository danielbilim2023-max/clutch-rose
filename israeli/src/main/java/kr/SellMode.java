/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class SellMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SellMode obg;
    public static SellMode hds;

    public SellMode(String var1, int var2) {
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

    public static SellMode[] values() {
        return new SellMode[]{obg, hds};
    }

    public static SellMode valueOf(String name) {
        for (SellMode v : SellMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(SellMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Sell");
        obg = new SellMode("Sell", 0);
        var10000 = false;
        var10001 = new StringBuilder("Order");
        hds = new SellMode("Order", 1);
    }
}

