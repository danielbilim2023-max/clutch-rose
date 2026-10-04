/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class SusEntity
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SusEntity brw;
    public static SusEntity mmf;
    public static SusEntity sb;
    public static SusEntity xz;
    public static SusEntity lks;

    public SusEntity(String var1, int var2) {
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

    public static SusEntity[] values() {
        return new SusEntity[]{brw, mmf, sb, xz, lks};
    }

    public static SusEntity valueOf(String name) {
        for (SusEntity v : SusEntity.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("WANDERING_TRADER");
        brw = new SusEntity("WANDERING_TRADER", 0);
        var10000 = false;
        var10001 = new StringBuilder("VILLAGER");
        mmf = new SusEntity("VILLAGER", 1);
        var10000 = false;
        var10001 = new StringBuilder("ZOMBIE_VILLAGER");
        sb = new SusEntity("ZOMBIE_VILLAGER", 2);
        var10000 = false;
        var10001 = new StringBuilder("LLAMA");
        xz = new SusEntity("LLAMA", 3);
        var10000 = false;
        var10001 = new StringBuilder("PILLAGER");
        lks = new SusEntity("PILLAGER", 4);
    }
}

