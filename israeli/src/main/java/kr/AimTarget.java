/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class AimTarget
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static AimTarget qsu;
    public static AimTarget gxu;
    public static AimTarget kdj;

    public AimTarget(String var1, int var2) {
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

    public static AimTarget[] values() {
        return new AimTarget[]{qsu, gxu, kdj};
    }

    public static AimTarget valueOf(String name) {
        for (AimTarget v : AimTarget.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Head");
        qsu = new AimTarget("Head", 0);
        var10000 = false;
        var10001 = new StringBuilder("Chest");
        gxu = new AimTarget("Chest", 1);
        var10000 = false;
        var10001 = new StringBuilder("Legs");
        kdj = new AimTarget("Legs", 2);
    }
}

