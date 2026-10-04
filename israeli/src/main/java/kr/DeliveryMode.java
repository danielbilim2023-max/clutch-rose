/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class DeliveryMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static DeliveryMode bi;
    public static DeliveryMode nc;

    public DeliveryMode(String var1, int var2) {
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

    public static DeliveryMode[] values() {
        return new DeliveryMode[]{bi, nc};
    }

    public static DeliveryMode valueOf(String name) {
        for (DeliveryMode v : DeliveryMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(DeliveryMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Drop");
        bi = new DeliveryMode("Drop", 0);
        var10000 = false;
        var10001 = new StringBuilder("Deliver");
        nc = new DeliveryMode("Deliver", 1);
    }
}

