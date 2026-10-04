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

public class SubbandLayer1IntensityStereo
extends SubbandLayer1 {
    protected int xb;
    protected float sux;
    protected int ii;
    protected float foo;
    protected float go;
    protected float gcr;

    public SubbandLayer1IntensityStereo(int subbandnumber) {
        super(subbandnumber);
    }

    @Override
    public void read_allocation(Bitstream stream, Header header, Crc16 crc) throws DecoderException {
        this.allocation = stream.um(4);
        this.xb = stream.um(4);
        if (crc != null) {
            crc.bdd(this.allocation, 4);
            crc.bdd(this.xb, 4);
        }
        if (this.allocation != 0) {
            this.samplelength = this.allocation + 1;
            this.factor = table_factor[this.allocation];
            this.offset = table_offset[this.allocation];
        }
        if (this.xb != 0) {
            this.ii = this.xb + 1;
            this.go = table_factor[this.xb];
            this.gcr = table_offset[this.xb];
        }
    }

    @Override
    public void read_scalefactor(Bitstream stream, Header header) {
        if (this.allocation != 0) {
            this.scalefactor = scalefactors[stream.um(6)];
        }
        if (this.xb != 0) {
            this.sux = scalefactors[stream.um(6)];
        }
    }

    @Override
    public boolean read_sampledata(Bitstream stream) {
        boolean returnValue = super.read_sampledata(stream);
        if (this.xb != 0) {
            this.foo = stream.um(this.ii);
        }
        return returnValue;
    }

    @Override
    public boolean put_next_sample(int channels, SynthesisFilter filter1, SynthesisFilter filter2) {
        super.put_next_sample(channels, filter1, filter2);
        if (this.xb != 0 && channels != 1) {
            float sample2 = (this.foo * this.go + this.gcr) * this.sux;
            if (channels == 0) {
                filter2.yu(sample2, this.subbandnumber);
            } else {
                filter1.yu(sample2, this.subbandnumber);
            }
        }
        return true;
    }
}

