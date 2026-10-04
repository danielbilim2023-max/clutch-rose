/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.RiffFile;

class RiffChunkHeader {
    protected RiffFile bmh;
    public int iqh;
    public int icw;

    public RiffChunkHeader(RiffFile var1) {
        this.bmh = var1;
        this.iqh = 0;
        this.icw = 0;
    }
}

