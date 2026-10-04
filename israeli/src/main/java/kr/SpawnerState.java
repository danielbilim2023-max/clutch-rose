/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class SpawnerState
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SpawnerState hdo;
    public static SpawnerState sye;
    public static SpawnerState crj;
    public static SpawnerState fax;
    public static SpawnerState jts;
    public static SpawnerState jkb;
    public static SpawnerState wcn;

    public SpawnerState(String var1, int var2) {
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

    public static SpawnerState[] values() {
        return new SpawnerState[]{hdo, sye, crj, fax, jts, jkb, wcn};
    }

    public static SpawnerState valueOf(String name) {
        for (SpawnerState v : SpawnerState.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(SpawnerState.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("IDLE");
        hdo = new SpawnerState("IDLE", 0);
        var10000 = false;
        var10001 = new StringBuilder("CLEARING_INVENTORY");
        sye = new SpawnerState("CLEARING_INVENTORY", 1);
        var10000 = false;
        var10001 = new StringBuilder("MINING_SPAWNERS");
        crj = new SpawnerState("MINING_SPAWNERS", 2);
        var10000 = false;
        var10001 = new StringBuilder("OPENING_ECHEST");
        fax = new SpawnerState("OPENING_ECHEST", 3);
        var10000 = false;
        var10001 = new StringBuilder("STORING_SPAWNERS");
        jts = new SpawnerState("STORING_SPAWNERS", 4);
        var10000 = false;
        var10001 = new StringBuilder("EMERGENCY_STORE");
        jkb = new SpawnerState("EMERGENCY_STORE", 5);
        var10000 = false;
        var10001 = new StringBuilder("LOGGING_OUT");
        wcn = new SpawnerState("LOGGING_OUT", 6);
    }
}

