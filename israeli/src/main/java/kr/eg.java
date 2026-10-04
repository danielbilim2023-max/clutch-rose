/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;

public class eg {
    public Object ty;

    public eg(byte[] var1, int var2) {
        this.__jnt__init__3620583916096201064__(var1, var2);
    }

    public native byte[] mr(byte[] var1, int var2);

    public native byte[] hjh(int var1, long var2);

    static native void vop(long var0);

    public native void __jnt__init__3620583916096201064__(byte[] var1, int var2);

    public static native void guard();

    static {
        Loader.init(eg.class);
        eg.vop(-3929813683434359348L);
    }
}

