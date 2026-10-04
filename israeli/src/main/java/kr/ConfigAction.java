/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class ConfigAction
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ConfigAction ev;
    public static ConfigAction gix;
    public static ConfigAction dsx;

    public ConfigAction(String var1, int var2) {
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

    public static ConfigAction[] values() {
        return new ConfigAction[]{ev, gix, dsx};
    }

    public static ConfigAction valueOf(String name) {
        for (ConfigAction v : ConfigAction.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("NONE");
        ev = new ConfigAction("NONE", 0);
        var10000 = false;
        var10001 = new StringBuilder("NEW_CONFIG");
        gix = new ConfigAction("NEW_CONFIG", 1);
        var10000 = false;
        var10001 = new StringBuilder("IMPORT_CODE");
        dsx = new ConfigAction("IMPORT_CODE", 2);
    }
}

