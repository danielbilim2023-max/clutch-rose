/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class SuspectBlock
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SuspectBlock slo;
    public static SuspectBlock zdr;
    public static SuspectBlock xoj;
    public static SuspectBlock npv;

    public SuspectBlock(String var1, int var2) {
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

    public static SuspectBlock[] values() {
        return new SuspectBlock[]{slo, zdr, xoj, npv};
    }

    public static SuspectBlock valueOf(String name) {
        for (SuspectBlock v : SuspectBlock.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("DEEPSLATE");
        slo = new SuspectBlock("DEEPSLATE", 0);
        var10000 = false;
        var10001 = new StringBuilder("ROTATED_DEEPSLATE");
        zdr = new SuspectBlock("ROTATED_DEEPSLATE", 1);
        var10000 = false;
        var10001 = new StringBuilder("VINE");
        xoj = new SuspectBlock("VINE", 2);
        var10000 = false;
        var10001 = new StringBuilder("AMETHYST_CLUSTER");
        npv = new SuspectBlock("AMETHYST_CLUSTER", 3);
    }
}

