/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.ByteCipher;

public class fg
implements ByteCipher {
    public static int pe;
    public Object mfe;

    public fg() {
        this.__jnt__init__6961619527075853610__();
    }

    public native byte[] pq();

    @Override
    public native byte[] ri(byte[] var1, long var2);

    @Override
    public native byte[] ez(byte[] var1, int var2);

    static native void zq(int var0);

    public native void __jnt__init__6961619527075853610__();

    public static native void guard();

    static {
        Loader.init(fg.class);
        fg.zq(-1396638652);
    }
}

