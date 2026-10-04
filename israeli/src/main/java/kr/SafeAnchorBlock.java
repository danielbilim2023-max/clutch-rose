/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class SafeAnchorBlock
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SafeAnchorBlock q;
    public static SafeAnchorBlock pj;

    public SafeAnchorBlock(String var1, int var2) {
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

    public static SafeAnchorBlock[] values() {
        return new SafeAnchorBlock[]{q, pj};
    }

    public static SafeAnchorBlock valueOf(String name) {
        for (SafeAnchorBlock v : SafeAnchorBlock.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Glowstone");
        q = new SafeAnchorBlock("Glowstone", 0);
        var10000 = false;
        var10001 = new StringBuilder("Obsidian");
        pj = new SafeAnchorBlock("Obsidian", 1);
    }
}

