/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.DecoderException;
import kr.Header;
import kr.SubbandLayer1;
import kr.SynthesisFilter;

class SubbandLayer1Stereo
extends SubbandLayer1 {
    protected float sux;

    public SubbandLayer1Stereo(int subbandnumber) {
        super(subbandnumber);
    }

    @Override
    public void read_allocation(Bitstream stream, Header header, Crc16 crc) throws DecoderException {
        super.read_allocation(stream, header, crc);
    }

    @Override
    public void read_scalefactor(Bitstream stream, Header header) {
        if (this.allocation != 0) {
            this.scalefactor = scalefactors[stream.um(6)];
            this.sux = scalefactors[stream.um(6)];
        }
    }

    @Override
    public boolean read_sampledata(Bitstream stream) {
        return super.read_sampledata(stream);
    }

    @Override
    public boolean put_next_sample(int channels, SynthesisFilter filter1, SynthesisFilter filter2) {
        if (this.allocation != 0) {
            this.sample = this.sample * this.factor + this.offset;
            if (channels == 0) {
                float sample1 = this.sample * this.scalefactor;
                float sample2 = this.sample * this.sux;
                filter1.yu(sample1, this.subbandnumber);
                filter2.yu(sample2, this.subbandnumber);
            } else if (channels == 1) {
                float sample1 = this.sample * this.scalefactor;
                filter1.yu(sample1, this.subbandnumber);
            } else {
                float sample2 = this.sample * this.sux;
                filter1.yu(sample2, this.subbandnumber);
            }
        }
        return true;
    }
}

