/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class AmethystMethod
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static AmethystMethod BYPASS = new AmethystMethod("Bypass", 0);
    public static AmethystMethod LIGHT = new AmethystMethod("Light", 1);

    public AmethystMethod(String var1, int var2) {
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

    public static AmethystMethod[] values() {
        return new AmethystMethod[]{BYPASS, LIGHT};
    }

    public static AmethystMethod valueOf(String name) {
        for (AmethystMethod v : AmethystMethod.values()) {
            if (v == null || !v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }
}

