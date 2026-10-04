/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.RiffChunkHeader;
import kr.RiffFile;
import kr.WaveFormatValidator;

public class WaveFile
extends RiffFile {
    protected int fmode;
    public static final int ftq = 2;
    private WaveFormatValidator ldu;
    private RiffChunkHeader ngl = new RiffChunkHeader(this);
    private long ja = 0L;
    private int oap = 0;

    public WaveFile() {
        this.ldu = new WaveFormatValidator(this);
        this.ngl.iqh = RiffFile.ls("data");
        this.ngl.icw = 0;
        this.oap = 0;
    }

    public int os(String Filename, int SamplingRate, short BitsPerSample, short NumChannels) {
        if (Filename != null && (BitsPerSample == 8 || BitsPerSample == 16) && NumChannels >= 1 && NumChannels <= 2) {
            byte[] theWave;
            this.ldu.adx.lmw(SamplingRate, BitsPerSample, NumChannels);
            int retcode = this.lr(Filename, 1);
            if (retcode == 0 && (retcode = this.hvd(theWave = new byte[]{87, 65, 86, 69}, 4)) == 0) {
                retcode = this.tur(this.ldu.gad, 8);
                retcode = this.lw(this.ldu.adx.lx, 2);
                retcode = this.lw(this.ldu.adx.ujs, 2);
                retcode = this.gg(this.ldu.adx.inx, 4);
                retcode = this.gg(this.ldu.adx.kf, 4);
                retcode = this.lw(this.ldu.adx.ply, 2);
                retcode = this.lw(this.ldu.adx.zk, 2);
                if (retcode == 0) {
                    this.ja = this.hwo();
                    retcode = this.tur(this.ngl, 8);
                }
            }
            return retcode;
        }
        return 4;
    }

    public int ebf(short[] data, int numData) {
        int extraBytes = numData * 2;
        this.ngl.icw += extraBytes;
        return super.dpk(data, extraBytes);
    }

    @Override
    public int xi() {
        int rc = 0;
        if (this.fmode == 1) {
            rc = this.bm(this.ja, this.ngl, 8);
        }
        if (rc == 0) {
            rc = super.xi();
        }
        return rc;
    }

    public int mvy() {
        return this.ldu.adx.inx;
    }

    public short sdt() {
        return this.ldu.adx.zk;
    }

    public short pwn() {
        return this.ldu.adx.ujs;
    }

    public int aun() {
        return this.oap;
    }

    public int tn(String Filename, WaveFile OtherWave) {
        return this.os(Filename, OtherWave.mvy(), OtherWave.sdt(), OtherWave.pwn());
    }

    @Override
    public long hwo() {
        return super.hwo();
    }
}

