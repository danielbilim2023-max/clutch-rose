/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class WaypointDim
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static WaypointDim CURRENT = new WaypointDim("Current", 0);
    public static WaypointDim OVERWORLD = new WaypointDim("Overworld", 1);
    public static WaypointDim NETHER = new WaypointDim("Nether", 2);

    public WaypointDim(String var1, int var2) {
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

    public static WaypointDim[] values() {
        return new WaypointDim[]{CURRENT, OVERWORLD, NETHER};
    }

    public static WaypointDim valueOf(String name) {
        for (WaypointDim v : WaypointDim.values()) {
            if (v == null || !v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }
}

