/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class MoveDirection
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static MoveDirection fb;
    public static MoveDirection enw;
    public static MoveDirection uo;
    public static MoveDirection myd;

    public MoveDirection(String var1, int var2) {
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

    public static MoveDirection[] values() {
        return new MoveDirection[]{fb, enw, uo, myd};
    }

    public static MoveDirection valueOf(String name) {
        for (MoveDirection v : MoveDirection.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Forward");
        fb = new MoveDirection("Forward", 0);
        var10000 = false;
        var10001 = new StringBuilder("Backward");
        enw = new MoveDirection("Backward", 1);
        var10000 = false;
        var10001 = new StringBuilder("Left");
        uo = new MoveDirection("Left", 2);
        var10000 = false;
        var10001 = new StringBuilder("Right");
        myd = new MoveDirection("Right", 3);
    }
}

