/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class AnimationMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static AnimationMode crv;
    public static AnimationMode gmh;
    public static AnimationMode kha;

    public AnimationMode(String var1, int var2) {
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

    public static AnimationMode[] values() {
        return new AnimationMode[]{crv, gmh, kha};
    }

    public static AnimationMode valueOf(String name) {
        for (AnimationMode v : AnimationMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Normal");
        crv = new AnimationMode("Normal", 0);
        var10000 = false;
        var10001 = new StringBuilder("Positive");
        gmh = new AnimationMode("Positive", 1);
        var10000 = false;
        var10001 = new StringBuilder("Off");
        kha = new AnimationMode("Off", 2);
    }
}

