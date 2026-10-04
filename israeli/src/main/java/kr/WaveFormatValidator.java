/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.RiffChunkHeader;
import kr.RiffFile;
import kr.WaveFile;
import kr.WaveFormatChunk;

class WaveFormatValidator {
    protected WaveFile ipw;
    public RiffChunkHeader gad;
    public WaveFormatChunk adx;

    public WaveFormatValidator(WaveFile var1) {
        this.ipw = var1;
        this.gad = new RiffChunkHeader(var1);
        this.adx = new WaveFormatChunk(var1);
        this.gad.iqh = RiffFile.ls("fmt ");
        this.gad.icw = 16;
    }

    public int vtv() {
        boolean ret = this.gad.iqh == RiffFile.ls("fmt ") && (this.adx.ujs == 1 || this.adx.ujs == 2) && this.adx.kf == this.adx.ujs * this.adx.inx * this.adx.zk / 8 && this.adx.ply == this.adx.ujs * this.adx.zk / 8;
        return ret ? 1 : 0;
    }
}

