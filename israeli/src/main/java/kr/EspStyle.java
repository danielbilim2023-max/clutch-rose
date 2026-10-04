/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class EspStyle
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static EspStyle fqw;
    public static EspStyle kg;
    public static EspStyle mko;

    public EspStyle(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
    }

    public boolean qg() {
        return this == fqw || this == mko;
    }

    public boolean bhr() {
        return this == kg || this == mko;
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

    public static EspStyle[] values() {
        return new EspStyle[]{fqw, kg, mko};
    }

    public static EspStyle valueOf(String name) {
        for (EspStyle v : EspStyle.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        EspStyle var10000;
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Lines");
        fqw = var10000 = new EspStyle("Lines", 0);
        var10002 = false;
        var10003 = new StringBuilder("Sides");
        kg = var10000 = new EspStyle("Sides", 1);
        var10002 = false;
        var10003 = new StringBuilder("Both");
        mko = var10000 = new EspStyle("Both", 2);
    }
}

