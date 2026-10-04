/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.InputStream;
import kr.AudioDevice;
import kr.Bitstream;
import kr.BitstreamException;
import kr.Decoder;
import kr.FactoryRegistry;
import kr.Header;
import kr.JavaLayerException;
import kr.PlaybackAdapter;
import kr.PlaybackEvent;
import kr.SampleBuffer;

public class AdvancedPlayer {
    private Bitstream hdc;
    private Decoder nzg;
    private AudioDevice kxq;
    private boolean rmq = false;
    private boolean ot = false;
    private int rt = 0;
    private PlaybackAdapter sdt;

    public AdvancedPlayer(InputStream stream) throws JavaLayerException {
        this(stream, null);
    }

    public AdvancedPlayer(InputStream stream, AudioDevice device) throws JavaLayerException {
        this.hdc = new Bitstream(stream);
        this.kxq = device != null ? device : FactoryRegistry.igh().createAudioDevice();
        this.nzg = new Decoder();
        this.kxq.open(this.nzg);
    }

    public void es() throws JavaLayerException {
        this.uvxd(Integer.MAX_VALUE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean uvxd(int frames) throws JavaLayerException {
        boolean ret = true;
        if (this.sdt != null) {
            this.sdt.wmb(this.pbvg(PlaybackEvent.lhr));
        }
        while (frames-- > 0 && ret) {
            ret = this.hfw();
        }
        AudioDevice out = this.kxq;
        if (out != null) {
            out.flush();
            AdvancedPlayer advancedPlayer = this;
            synchronized (advancedPlayer) {
                this.ot = !this.rmq;
                this.faj();
            }
            if (this.sdt != null) {
                this.sdt.hm(this.okl(out, PlaybackEvent.mqt));
            }
        }
        return ret;
    }

    public synchronized void faj() {
        AudioDevice out = this.kxq;
        if (out != null) {
            this.rmq = true;
            this.kxq = null;
            out.close();
            this.rt = out.getPosition();
            try {
                this.hdc.ble();
            }
            catch (BitstreamException bitstreamException) {
                // empty catch block
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected boolean hfw() throws JavaLayerException {
        try {
            AudioDevice out = this.kxq;
            if (out == null) {
                return false;
            }
            Header h = this.hdc.lno();
            if (h == null) {
                return false;
            }
            SampleBuffer output = (SampleBuffer)this.nzg.vey(h, this.hdc);
            AdvancedPlayer advancedPlayer = this;
            synchronized (advancedPlayer) {
                out = this.kxq;
                if (out != null) {
                    out.write(output.shu(), 0, output.pxu());
                }
            }
            this.hdc.web();
            return true;
        }
        catch (RuntimeException ex) {
            throw new JavaLayerException("Exception decoding audio frame", ex);
        }
    }

    protected boolean iwn() throws JavaLayerException {
        Header h = this.hdc.lno();
        if (h == null) {
            return false;
        }
        this.hdc.web();
        return true;
    }

    public boolean mmu(int start, int end) throws JavaLayerException {
        boolean ret = true;
        int offset = start;
        while (offset-- > 0 && ret) {
            ret = this.iwn();
        }
        return this.uvxd(end - start);
    }

    private PlaybackEvent pbvg(int id) {
        return this.okl(this.kxq, id);
    }

    private PlaybackEvent okl(AudioDevice dev, int id) {
        return new PlaybackEvent(this, id, dev.getPosition());
    }

    public void ibm(PlaybackAdapter listener) {
        this.sdt = listener;
    }

    public PlaybackAdapter sgx() {
        return this.sdt;
    }

    public void oeq() {
        this.sdt.hm(this.pbvg(PlaybackEvent.mqt));
        this.faj();
    }
}

