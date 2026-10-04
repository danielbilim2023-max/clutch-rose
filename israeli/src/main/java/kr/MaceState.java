/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class MaceState
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static MaceState ee;
    public static MaceState io;
    public static MaceState nra;

    public MaceState(String var1, int var2) {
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

    public static MaceState[] values() {
        return new MaceState[]{ee, io, nra};
    }

    public static MaceState valueOf(String name) {
        for (MaceState v : MaceState.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("IDLE");
        ee = new MaceState("IDLE", 0);
        var10000 = false;
        var10001 = new StringBuilder("CIRCLING");
        io = new MaceState("CIRCLING", 1);
        var10000 = false;
        var10001 = new StringBuilder("STRIKING");
        nra = new MaceState("STRIKING", 2);
    }
}

