/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.Header;
import kr.SubbandLayer2;
import kr.SynthesisFilter;

public class SubbandLayer2Stereo
extends SubbandLayer2 {
    protected int allocation;
    protected float[][] groupingtable;
    protected int groupnumber;
    protected int samplenumber;
    protected int scfsi;
    protected int subbandnumber;
    protected int xb;
    protected int gb;
    protected float bos;
    protected float hhs;
    protected float gen;
    protected int[] pzz = new int[]{0};
    protected float[] qe = new float[]{0.0f};
    protected float[] gg;
    protected float[] tqv = new float[]{0.0f};
    protected float[] bb = new float[]{0.0f};

    public SubbandLayer2Stereo(int subbandnumber) {
        super(subbandnumber);
        this.gg = new float[3];
    }

    @Override
    public void read_allocation(Bitstream stream, Header header, Crc16 crc) {
        int length = this.we(header);
        this.allocation = stream.um(length);
        this.xb = stream.um(length);
        if (crc != null) {
            crc.bdd(this.allocation, length);
            crc.bdd(this.xb, length);
        }
    }

    @Override
    public void tou(Bitstream stream, Crc16 crc) {
        if (this.allocation != 0) {
            this.scfsi = stream.um(2);
            if (crc != null) {
                crc.bdd(this.scfsi, 2);
            }
        }
        if (this.xb != 0) {
            this.gb = stream.um(2);
            if (crc != null) {
                crc.bdd(this.gb, 2);
            }
        }
    }

    @Override
    public void read_scalefactor(Bitstream stream, Header header) {
        super.read_scalefactor(stream, header);
        if (this.xb != 0) {
            switch (this.gb) {
                case 0: {
                    this.bos = scalefactors[stream.um(6)];
                    this.hhs = scalefactors[stream.um(6)];
                    this.gen = scalefactors[stream.um(6)];
                    break;
                }
                case 1: {
                    this.bos = this.hhs = scalefactors[stream.um(6)];
                    this.gen = scalefactors[stream.um(6)];
                    break;
                }
                case 2: {
                    this.hhs = this.gen = scalefactors[stream.um(6)];
                    this.bos = this.gen;
                    break;
                }
                case 3: {
                    this.bos = scalefactors[stream.um(6)];
                    this.hhs = this.gen = scalefactors[stream.um(6)];
                }
            }
            this.qv(header, this.xb, 1, this.qe, this.pzz, this.tqv, this.bb);
        }
    }

    @Override
    public boolean read_sampledata(Bitstream stream) {
        boolean returnValue = super.read_sampledata(stream);
        if (this.xb != 0) {
            if (this.groupingtable[1] != null) {
                int samplecode = stream.um(this.pzz[0]);
                samplecode += samplecode << 1;
                float[] target = this.gg;
                float[] source = this.groupingtable[1];
                int tmp = 0;
                int temp = samplecode;
                target[tmp] = source[temp];
                target[++tmp] = source[++temp];
                target[++tmp] = source[++temp];
            } else {
                this.gg[0] = (float)((double)((float)stream.um(this.pzz[0]) * this.qe[0]) - 1.0);
                this.gg[1] = (float)((double)((float)stream.um(this.pzz[0]) * this.qe[0]) - 1.0);
                this.gg[2] = (float)((double)((float)stream.um(this.pzz[0]) * this.qe[0]) - 1.0);
            }
        }
        return returnValue;
    }

    @Override
    public boolean put_next_sample(int channels, SynthesisFilter filter1, SynthesisFilter filter2) {
        boolean returnValue = super.put_next_sample(channels, filter1, filter2);
        if (this.xb != 0 && channels != 1) {
            float sample = this.gg[this.samplenumber - 1];
            if (this.groupingtable[1] == null) {
                sample = (sample + this.bb[0]) * this.tqv[0];
            }
            sample = this.groupnumber <= 4 ? (sample *= this.bos) : (this.groupnumber <= 8 ? (sample *= this.hhs) : (sample *= this.gen));
            if (channels == 0) {
                filter2.yu(sample, this.subbandnumber);
            } else {
                filter1.yu(sample, this.subbandnumber);
            }
        }
        return returnValue;
    }
}

