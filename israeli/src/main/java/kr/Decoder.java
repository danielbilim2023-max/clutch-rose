/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.DecoderErrors;
import kr.DecoderException;
import kr.DecoderParams;
import kr.Equalizer;
import kr.FrameDecoder;
import kr.Header;
import kr.LayerIDecoder;
import kr.LayerIIDecoder;
import kr.LayerIIIDecoder;
import kr.Obuffer;
import kr.SampleBuffer;
import kr.SynthesisFilter;

public class Decoder
implements DecoderErrors {
    private static final DecoderParams gyl = new DecoderParams();
    private Obuffer lxl;
    private SynthesisFilter pcs;
    private SynthesisFilter xqf;
    private LayerIIIDecoder nzt;
    private LayerIIDecoder kdg;
    private LayerIDecoder ooe;
    private int qoj;
    private int du;
    private Equalizer mh = new Equalizer();
    private DecoderParams qxi;
    private boolean eck;

    public Decoder() {
        this(null);
    }

    public Decoder(DecoderParams params0) {
        if (params0 == null) {
            params0 = gyl;
        }
        this.qxi = params0;
        Equalizer eq = this.qxi.iu();
        if (eq != null) {
            this.mh.bah(eq);
        }
    }

    public static DecoderParams ofz() {
        return (DecoderParams)gyl.clone();
    }

    public void wup(Equalizer eq) {
        if (eq == null) {
            eq = Equalizer.tuh;
        }
        this.mh.bah(eq);
        float[] factors = this.mh.eer();
        if (this.pcs != null) {
            this.pcs.mri(factors);
        }
        if (this.xqf != null) {
            this.xqf.mri(factors);
        }
    }

    public Obuffer vey(Header header, Bitstream stream) throws DecoderException {
        if (!this.eck) {
            this.dft(header);
        }
        int layer = header.bs();
        this.lxl.clear_buffer();
        FrameDecoder decoder = this.crk(header, stream, layer);
        decoder.atf();
        this.lxl.write_buffer(1);
        return this.lxl;
    }

    public void bjv(Obuffer out) {
        this.lxl = out;
    }

    public int adi() {
        return this.qoj;
    }

    public int kp() {
        return this.du;
    }

    public int ggy() {
        return 2304;
    }

    protected DecoderException jne(int errorcode) {
        return new DecoderException(errorcode, null);
    }

    protected DecoderException hgio(int errorcode, Throwable throwable) {
        return new DecoderException(errorcode, throwable);
    }

    protected FrameDecoder crk(Header header, Bitstream stream, int layer) throws DecoderException {
        FrameDecoder decoder = null;
        switch (layer) {
            case 1: {
                if (this.ooe == null) {
                    this.ooe = new LayerIDecoder();
                    this.ooe.create(stream, header, this.pcs, this.xqf, this.lxl, 0);
                }
                decoder = this.ooe;
                break;
            }
            case 2: {
                if (this.kdg == null) {
                    this.kdg = new LayerIIDecoder();
                    this.kdg.create(stream, header, this.pcs, this.xqf, this.lxl, 0);
                }
                decoder = this.kdg;
                break;
            }
            case 3: {
                if (this.nzt == null) {
                    this.nzt = new LayerIIIDecoder(stream, header, this.pcs, this.xqf, this.lxl, 0);
                }
                decoder = this.nzt;
            }
        }
        if (decoder == null) {
            throw this.hgio(513, null);
        }
        return decoder;
    }

    private void dft(Header header) throws DecoderException {
        int channels;
        float scalefactor = 32700.0f;
        int mode = header.pol();
        int layer = header.bs();
        int n = channels = mode == 3 ? 1 : 2;
        if (this.lxl == null) {
            this.lxl = new SampleBuffer(header.thk(), channels);
        }
        float[] factors = this.mh.eer();
        this.pcs = new SynthesisFilter(0, scalefactor, factors);
        if (channels == 2) {
            this.xqf = new SynthesisFilter(1, scalefactor, factors);
        }
        this.du = channels;
        this.qoj = header.thk();
        this.eck = true;
    }
}

