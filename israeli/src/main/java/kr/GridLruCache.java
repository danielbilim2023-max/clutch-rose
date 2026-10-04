/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.LinkedHashMap;
import java.util.Map;
import kr.GridPos;
import kr.TunnelBaseFinder;

public class GridLruCache
extends LinkedHashMap<GridPos, Boolean> {
    protected TunnelBaseFinder kt;

    public GridLruCache(TunnelBaseFinder var1, int var2, float var3, boolean var4) {
        super(var2, var3, var4);
        this.kt = var1;
    }

    @Override
    public boolean removeEldestEntry(Map.Entry var1) {
        return this.size() > 10000;
    }

    public static native void guard();

    static {
        Loader.init(GridLruCache.class);
    }
}

