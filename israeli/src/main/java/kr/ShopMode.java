/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class ShopMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ShopMode hxt;
    public static ShopMode btf;
    public static ShopMode mns;

    public ShopMode(String var1, int var2) {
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

    public static ShopMode[] values() {
        return new ShopMode[]{hxt, btf, mns};
    }

    public static ShopMode valueOf(String name) {
        for (ShopMode v : ShopMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(ShopMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Keep");
        hxt = new ShopMode("Keep", 0);
        var10000 = false;
        var10001 = new StringBuilder("Drop");
        btf = new ShopMode("Drop", 1);
        var10000 = false;
        var10001 = new StringBuilder("Order");
        mns = new ShopMode("Order", 2);
    }
}

