/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.WaveFile;

class WaveFormatChunk {
    protected WaveFile ipw;
    public short lx;
    public short ujs;
    public int inx;
    public int kf;
    public short ply;
    public short zk;

    public WaveFormatChunk(WaveFile var1) {
        this.ipw = var1;
        this.lx = 0;
        this.ujs = 0;
        this.inx = 0;
        this.kf = 0;
        this.ply = 0;
        this.zk = 0;
        this.lx = 1;
        this.lmw(44100, (short)16, (short)1);
    }

    public void lmw(int NewSamplingRate, short NewBitsPerSample, short NewNumChannels) {
        this.inx = NewSamplingRate;
        this.ujs = NewNumChannels;
        this.zk = NewBitsPerSample;
        this.kf = this.ujs * this.inx * this.zk / 8;
        this.ply = (short)(this.ujs * this.zk / 8);
    }
}

