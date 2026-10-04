/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class CameraMode
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static CameraMode PLAYER;
    public static CameraMode CAMERA;

    public CameraMode(String var1, int var2) {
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

    public static CameraMode[] values() {
        return new CameraMode[]{PLAYER, CAMERA};
    }

    public static CameraMode valueOf(String name) {
        for (CameraMode v : CameraMode.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Player");
        PLAYER = new CameraMode("Player", 0);
        var10000 = false;
        var10001 = new StringBuilder("Camera");
        CAMERA = new CameraMode("Camera", 1);
    }
}

