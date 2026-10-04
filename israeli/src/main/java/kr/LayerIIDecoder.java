/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.Crc16;
import kr.FrameDecoder;
import kr.Header;
import kr.LayerIDecoder;
import kr.SubbandLayer;
import kr.SubbandLayer2;
import kr.SubbandLayer2IntensityStereo;
import kr.SubbandLayer2Stereo;

class LayerIIDecoder
extends LayerIDecoder
implements FrameDecoder {
    protected Crc16 crc;
    protected Header header;
    protected int mode;
    protected int num_subbands;
    protected Bitstream stream;
    protected SubbandLayer[] subbands;

    @Override
    protected void createSubbands() {
        if (this.mode == 3) {
            for (int i = 0; i < this.num_subbands; ++i) {
                this.subbands[i] = new SubbandLayer2(i);
            }
        } else if (this.mode == 1) {
            int i;
            for (i = 0; i < this.header.hcr(); ++i) {
                this.subbands[i] = new SubbandLayer2Stereo(i);
            }
            while (i < this.num_subbands) {
                this.subbands[i] = new SubbandLayer2IntensityStereo(i);
                ++i;
            }
        } else {
            for (int i = 0; i < this.num_subbands; ++i) {
                this.subbands[i] = new SubbandLayer2Stereo(i);
            }
        }
    }

    @Override
    protected void readScaleFactorSelection() {
        for (int i = 0; i < this.num_subbands; ++i) {
            ((SubbandLayer2)this.subbands[i]).tou(this.stream, this.crc);
        }
    }
}

