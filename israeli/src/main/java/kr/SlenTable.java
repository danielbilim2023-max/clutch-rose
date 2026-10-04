/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.LayerIIIDecoder;

class SlenTable {
    protected LayerIIIDecoder hr;
    public int[] ca;
    public int[] kpz;

    public SlenTable(LayerIIIDecoder var1) {
        this.hr = var1;
        this.ca = new int[5];
        this.kpz = new int[3];
    }

    public SlenTable(LayerIIIDecoder var1, int[] thel, int[] thes) {
        this.hr = var1;
        this.ca = thel;
        this.kpz = thes;
    }
}

