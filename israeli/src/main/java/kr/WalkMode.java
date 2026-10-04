/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class WalkMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static WalkMode js;
    public static WalkMode nva;
    public static WalkMode vfm;

    public WalkMode(String var1, int var2) {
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

    public static WalkMode[] values() {
        return new WalkMode[]{js, nva, vfm};
    }

    public static WalkMode valueOf(String name) {
        for (WalkMode v : WalkMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(WalkMode.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("ALWAYS_WALK");
        js = new WalkMode("ALWAYS_WALK", 0);
        var10000 = false;
        var10001 = new StringBuilder("OCCASIONAL_LONG_STOP");
        nva = new WalkMode("OCCASIONAL_LONG_STOP", 1);
        var10000 = false;
        var10001 = new StringBuilder("INTERMITTENT_STOP");
        vfm = new WalkMode("INTERMITTENT_STOP", 2);
    }
}

