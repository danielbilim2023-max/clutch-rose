/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class AutoInvTotemMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static AutoInvTotemMode hja;
    public static AutoInvTotemMode yck;

    public AutoInvTotemMode(String var1, int var2) {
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

    public static AutoInvTotemMode[] values() {
        return new AutoInvTotemMode[]{hja, yck};
    }

    public static AutoInvTotemMode valueOf(String name) {
        for (AutoInvTotemMode v : AutoInvTotemMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("ALWAYS");
        hja = new AutoInvTotemMode("ALWAYS", 0);
        var10000 = false;
        var10001 = new StringBuilder("ON_POP");
        yck = new AutoInvTotemMode("ON_POP", 1);
    }
}

