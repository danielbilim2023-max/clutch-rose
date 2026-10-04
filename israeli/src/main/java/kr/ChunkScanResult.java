/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.Set;

public class ChunkScanResult {
    public int kbh;
    public boolean xzk;
    public Set kpk;

    public ChunkScanResult(int var1, boolean var2, Set var3) {
        this.kbh = var1;
        this.xzk = var2;
        this.kpk = var3;
    }

    public int brf() {
        return this.kbh;
    }

    public boolean nve() {
        return this.xzk;
    }

    public Set mpd() {
        return this.kpk;
    }

    public static native void guard();

    static {
        Loader.init(ChunkScanResult.class);
    }
}

