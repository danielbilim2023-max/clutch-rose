/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.DecoderException;
import kr.FrameDecoder;
import kr.Header;
import kr.Obuffer;
import kr.SubbandLayer;
import kr.SubbandLayer1;
import kr.SubbandLayer1IntensityStereo;
import kr.SubbandLayer1Stereo;
import kr.SynthesisFilter;

class LayerIDecoder
implements FrameDecoder {
    protected Bitstream azr;
    protected Header zvf;
    protected SynthesisFilter pcs;
    protected SynthesisFilter xqf;
    protected Obuffer jmh;
    protected int pcl;
    protected int ils;
    protected int odhs;
    protected SubbandLayer[] jzc;
    protected Crc16 srtj = new Crc16();

    public void create(Bitstream stream0, Header header0, SynthesisFilter filtera, SynthesisFilter filterb, Obuffer buffer0, int which_ch0) {
        this.azr = stream0;
        this.zvf = header0;
        this.pcs = filtera;
        this.xqf = filterb;
        this.jmh = buffer0;
        this.pcl = which_ch0;
    }

    @Override
    public void decodeFrame() throws DecoderException {
        this.odhs = this.zvf.oxx();
        this.jzc = new SubbandLayer[32];
        this.ils = this.zvf.pol();
        this.createSubbands();
        this.readAllocation();
        this.readScaleFactorSelection();
        if (this.srtj != null || this.zvf.vsr()) {
            this.readScaleFactors();
            this.readSampleData();
        }
    }

    protected void createSubbands() {
        if (this.ils == 3) {
            for (int i = 0; i < this.odhs; ++i) {
                this.jzc[i] = new SubbandLayer1(i);
            }
        } else if (this.ils == 1) {
            int i;
            for (i = 0; i < this.zvf.hcr(); ++i) {
                this.jzc[i] = new SubbandLayer1IntensityStereo(i);
            }
            while (i < this.odhs) {
                this.jzc[i] = new SubbandLayer1Stereo(i);
                ++i;
            }
        } else {
            for (int i = 0; i < this.odhs; ++i) {
                this.jzc[i] = new SubbandLayer1IntensityStereo(i);
            }
        }
    }

    protected void readAllocation() throws DecoderException {
        for (int i = 0; i < this.odhs; ++i) {
            this.jzc[i].read_allocation(this.azr, this.zvf, this.srtj);
        }
    }

    protected void readScaleFactorSelection() {
    }

    protected void readScaleFactors() {
        for (int i = 0; i < this.odhs; ++i) {
            this.jzc[i].read_scalefactor(this.azr, this.zvf);
        }
    }

    protected void readSampleData() {
        boolean read_ready = false;
        boolean write_ready = false;
        int mode = this.zvf.pol();
        do {
            for (int i = 0; i < this.odhs; ++i) {
                read_ready = this.jzc[i].read_sampledata(this.azr);
            }
            do {
                for (int var5 = 0; var5 < this.odhs; ++var5) {
                    write_ready = this.jzc[var5].put_next_sample(this.pcl, this.pcs, this.xqf);
                }
                this.pcs.ife(this.jmh);
                if (this.pcl != 0 || mode == 3) continue;
                this.xqf.ife(this.jmh);
            } while (!write_ready);
        } while (!read_ready);
    }
}

