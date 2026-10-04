/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class ServerPreset
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ServerPreset vd;
    public static ServerPreset dv;
    public static ServerPreset ea;
    public static ServerPreset jwt;

    public ServerPreset(String var1, int var2) {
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

    public static ServerPreset[] values() {
        return new ServerPreset[]{vd, dv, ea, jwt};
    }

    public static ServerPreset valueOf(String name) {
        for (ServerPreset v : ServerPreset.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(ServerPreset.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("donutsmp");
        vd = new ServerPreset("donutsmp", 0);
        var10000 = false;
        var10001 = new StringBuilder("toxiss");
        dv = new ServerPreset("toxiss", 1);
        var10000 = false;
        var10001 = new StringBuilder("europemc");
        ea = new ServerPreset("europemc", 2);
        var10000 = false;
        var10001 = new StringBuilder("birdvanilla");
        jwt = new ServerPreset("birdvanilla", 3);
    }
}

