/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.ByteCipher;

public class cz
implements ByteCipher {
    public cz() {
        this.__jnt__init__2717067827543473364__();
    }

    @Override
    public native byte[] ri(byte[] var1, long var2);

    @Override
    public native byte[] ez(byte[] var1, int var2);

    static native void rxw(int var0);

    public native void __jnt__init__2717067827543473364__();

    public static native void guard();

    static {
        Loader.init(cz.class);
        cz.rxw(146320568);
    }
}

