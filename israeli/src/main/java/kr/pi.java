/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import java.io.IOException;
import java.util.function.Consumer;
import kr.ByteCipher;

public class pi {
    public Object pl;
    public Object vgz;
    public Object vfs;
    public Object mfe;
    public Object lkj;
    public Object tni;
    public boolean hrq;
    public int pah;
    public Object oru;

    public pi(Object var1, Consumer var2, long var3) throws IOException {
        this.__jnt__init__1352089653862520921__(var1, var2);
    }

    public native void ji(ByteCipher var1, long var2);

    public native void te(int var1) throws IOException;

    public native void qwk(long var1) throws IOException;

    public native void ch(byte[] var1, long var2);

    public native boolean hgh(long var1);

    public native void ntv(int var1) throws IOException;

    static native void qxu(long var0);

    public native void __jnt__init__1352089653862520921__(Object var1, Consumer var2);

    public static native void guard();

    static {
        Loader.init(pi.class);
        pi.qxu(4965242270232264535L);
    }
}

