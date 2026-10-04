/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.Header;
import kr.SubbandLayer2;
import kr.SynthesisFilter;

class SubbandLayer2IntensityStereo
extends SubbandLayer2 {
    protected int allocation;
    protected float[] c;
    protected float[] d;
    protected float[][] groupingtable;
    protected int groupnumber;
    protected int samplenumber;
    protected float[] samples;
    protected float scalefactor1;
    protected float scalefactor2;
    protected float scalefactor3;
    protected int scfsi;
    protected int subbandnumber;
    protected int gb;
    protected float bos;
    protected float hhs;
    protected float gen;

    public SubbandLayer2IntensityStereo(int subbandnumber) {
        super(subbandnumber);
    }

    @Override
    public void read_allocation(Bitstream stream, Header header, Crc16 crc) {
        super.read_allocation(stream, header, crc);
    }

    @Override
    public void tou(Bitstream stream, Crc16 crc) {
        if (this.allocation != 0) {
            this.scfsi = stream.um(2);
            this.gb = stream.um(2);
            if (crc != null) {
                crc.bdd(this.scfsi, 2);
                crc.bdd(this.gb, 2);
            }
        }
    }

    @Override
    public void read_scalefactor(Bitstream stream, Header header) {
        if (this.allocation != 0) {
            super.read_scalefactor(stream, header);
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
        }
    }

    @Override
    public boolean read_sampledata(Bitstream stream) {
        return super.read_sampledata(stream);
    }

    @Override
    public boolean put_next_sample(int channels, SynthesisFilter filter1, SynthesisFilter filter2) {
        if (this.allocation != 0) {
            float sample = this.samples[this.samplenumber];
            if (this.groupingtable[0] == null) {
                sample = (sample + this.d[0]) * this.c[0];
            }
            if (channels == 0) {
                float sample2 = sample;
                if (this.groupnumber <= 4) {
                    sample *= this.scalefactor1;
                    sample2 *= this.bos;
                } else if (this.groupnumber <= 8) {
                    sample *= this.scalefactor2;
                    sample2 *= this.hhs;
                } else {
                    sample *= this.scalefactor3;
                    sample2 *= this.gen;
                }
                filter1.yu(sample, this.subbandnumber);
                filter2.yu(sample2, this.subbandnumber);
            } else if (channels == 1) {
                sample = this.groupnumber <= 4 ? (sample *= this.scalefactor1) : (this.groupnumber <= 8 ? (sample *= this.scalefactor2) : (sample *= this.scalefactor3));
                filter1.yu(sample, this.subbandnumber);
            } else {
                sample = this.groupnumber <= 4 ? (sample *= this.bos) : (this.groupnumber <= 8 ? (sample *= this.hhs) : (sample *= this.gen));
                filter1.yu(sample, this.subbandnumber);
            }
        }
        return ++this.samplenumber == 3;
    }
}

