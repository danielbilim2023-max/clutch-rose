/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class ServerRegion
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ServerRegion zumt;
    public static ServerRegion rc;
    public static ServerRegion xhg;
    public static ServerRegion hnt;
    public static ServerRegion ntr;
    public static ServerRegion gkj;
    public static ServerRegion frt;

    public ServerRegion(String var1, int var2) {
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

    public static ServerRegion[] values() {
        return new ServerRegion[]{zumt, rc, xhg, hnt, ntr, gkj, frt};
    }

    public static ServerRegion valueOf(String name) {
        for (ServerRegion v : ServerRegion.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(ServerRegion.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("eucentral");
        zumt = new ServerRegion("eucentral", 0);
        var10000 = false;
        var10001 = new StringBuilder("euwest");
        rc = new ServerRegion("euwest", 1);
        var10000 = false;
        var10001 = new StringBuilder("east");
        xhg = new ServerRegion("east", 2);
        var10000 = false;
        var10001 = new StringBuilder("west");
        hnt = new ServerRegion("west", 3);
        var10000 = false;
        var10001 = new StringBuilder("asia");
        ntr = new ServerRegion("asia", 4);
        var10000 = false;
        var10001 = new StringBuilder("oceania");
        gkj = new ServerRegion("oceania", 5);
        var10000 = false;
        var10001 = new StringBuilder("random");
        frt = new ServerRegion("random", 6);
    }
}

