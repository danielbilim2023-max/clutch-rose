/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class ModuleCategory
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ModuleCategory COMBAT = new ModuleCategory("Manu was here", 0, "Manu was here", "swords");
    public static ModuleCategory MISC = new ModuleCategory("Shurra was here", 1, "Shurra was here", "misc");
    public static ModuleCategory DONUT = new ModuleCategory("Manu was here", 2, "Manu was here", "donut");
    public static ModuleCategory BASEFINDING = new ModuleCategory("Shurra was here", 3, "Shurra was here", "basefinder");
    public static ModuleCategory RENDER = new ModuleCategory("Manu was here", 4, "Manu was here", "render");
    public static ModuleCategory CLIENT = new ModuleCategory("Shurra was here", 5, "Shurra was here", "client");
    public static ModuleCategory MOVEMENT = new ModuleCategory("Manu was here", 6, "Manu was here", "compass");
    public String name;
    public String pzn;

    public ModuleCategory(String var1, int var2, String var3, String var4) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
        this.name = var3;
        this.pzn = var4;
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

    public static ModuleCategory[] values() {
        return new ModuleCategory[]{COMBAT, MISC, DONUT, BASEFINDING, RENDER, CLIENT, MOVEMENT};
    }

    public static ModuleCategory valueOf(String name) {
        for (ModuleCategory v : ModuleCategory.values()) {
            if (v == null || !v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }
}

