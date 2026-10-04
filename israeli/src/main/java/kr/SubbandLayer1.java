/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.DecoderException;
import kr.Header;
import kr.SubbandLayer;
import kr.SynthesisFilter;

class SubbandLayer1
extends SubbandLayer {
    public static final float[] table_factor = new float[]{0.0f, 0.6666667f, 0.2857143f, 0.13333334f, 0.06451613f, 0.031746034f, 0.015748031f, 0.007843138f, 0.0039138943f, 0.0019550342f, 9.770396E-4f, 4.884005E-4f, 2.4417043E-4f, 1.2207776E-4f, 6.103702E-5f};
    public static final float[] table_offset = new float[]{0.0f, -0.6666667f, -0.8571429f, -0.9333334f, -0.9677419f, -0.98412704f, -0.992126f, -0.9960785f, -0.99804306f, -0.9990225f, -0.9995115f, -0.99975586f, -0.9998779f, -0.99993896f, -0.9999695f};
    protected int subbandnumber;
    protected int samplenumber;
    protected int allocation;
    protected float scalefactor;
    protected int samplelength;
    protected float sample;
    protected float factor;
    protected float offset;

    public SubbandLayer1(int subbandnumber) {
        this.subbandnumber = subbandnumber;
        this.samplenumber = 0;
    }

    @Override
    public void read_allocation(Bitstream stream, Header header, Crc16 crc) throws DecoderException {
        this.allocation = stream.um(4);
        if (this.allocation == 15) {
            throw new DecoderException(514, null);
        }
        if (crc != null) {
            crc.bdd(this.allocation, 4);
        }
        if (this.allocation != 0) {
            this.samplelength = this.allocation + 1;
            this.factor = table_factor[this.allocation];
            this.offset = table_offset[this.allocation];
        }
    }

    @Override
    public void read_scalefactor(Bitstream stream, Header header) {
        if (this.allocation != 0) {
            this.scalefactor = scalefactors[stream.um(6)];
        }
    }

    @Override
    public boolean read_sampledata(Bitstream stream) {
        if (this.allocation != 0) {
            this.sample = stream.um(this.samplelength);
        }
        if (++this.samplenumber == 12) {
            this.samplenumber = 0;
            return true;
        }
        return false;
    }

    @Override
    public boolean put_next_sample(int channels, SynthesisFilter filter1, SynthesisFilter filter2) {
        if (this.allocation != 0 && channels != 2) {
            float scaled_sample = (this.sample * this.factor + this.offset) * this.scalefactor;
            filter1.yu(scaled_sample, this.subbandnumber);
        }
        return true;
    }
}

