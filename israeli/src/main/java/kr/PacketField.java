/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class PacketField
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static PacketField zlh;
    public static PacketField mki;
    public static PacketField uiyc;

    public PacketField(String var1, int var2) {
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

    public static PacketField[] values() {
        return new PacketField[]{zlh, mki, uiyc};
    }

    public static PacketField valueOf(String name) {
        for (PacketField v : PacketField.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Opcode");
        zlh = new PacketField("Opcode", 0);
        var10000 = false;
        var10001 = new StringBuilder("Length");
        mki = new PacketField("Length", 1);
        var10000 = false;
        var10001 = new StringBuilder("Data");
        uiyc = new PacketField("Data", 2);
    }
}

