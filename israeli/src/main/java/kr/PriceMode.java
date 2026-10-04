/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class PriceMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static PriceMode iu;
    public static PriceMode anf;

    public PriceMode(String var1, int var2) {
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

    public static PriceMode[] values() {
        return new PriceMode[]{iu, anf};
    }

    public static PriceMode valueOf(String name) {
        for (PriceMode v : PriceMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(PriceMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("API");
        iu = new PriceMode("API", 0);
        var10000 = false;
        var10001 = new StringBuilder("MANUAL");
        anf = new PriceMode("MANUAL", 1);
    }
}

