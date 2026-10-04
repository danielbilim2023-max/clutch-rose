/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class SearchAreaMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SearchAreaMode FULL = new SearchAreaMode("Full", 0);
    public static SearchAreaMode TILE = new SearchAreaMode("Tile", 1);

    public SearchAreaMode(String var1, int var2) {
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

    public static SearchAreaMode[] values() {
        return new SearchAreaMode[]{FULL, TILE};
    }

    public static SearchAreaMode valueOf(String name) {
        for (SearchAreaMode v : SearchAreaMode.values()) {
            if (v == null || !v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }
}

