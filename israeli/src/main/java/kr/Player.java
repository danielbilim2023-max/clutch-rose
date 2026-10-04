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
import kr.SampleBuffer;

public class Player {
    private int bxf = 0;
    private Bitstream hdc;
    private Decoder nzg;
    private AudioDevice kxq;
    private boolean rmq = false;
    private boolean ot = false;
    private int rt = 0;

    public Player(InputStream stream) throws JavaLayerException {
        this(stream, null);
    }

    public Player(InputStream stream, AudioDevice device) throws JavaLayerException {
        this.hdc = new Bitstream(stream);
        this.nzg = new Decoder();
        if (device != null) {
            this.kxq = device;
        } else {
            FactoryRegistry r = FactoryRegistry.igh();
            this.kxq = r.createAudioDevice();
        }
        this.kxq.open(this.nzg);
    }

    public void xho() throws JavaLayerException {
        this.xo(Integer.MAX_VALUE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean xo(int frames) throws JavaLayerException {
        AudioDevice out;
        boolean ret = true;
        while (frames-- > 0 && ret) {
            ret = this.cun();
        }
        if (!ret && (out = this.kxq) != null) {
            out.flush();
            Player player = this;
            synchronized (player) {
                this.ot = !this.rmq;
                this.tjv();
            }
        }
        return ret;
    }

    public synchronized void tjv() {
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

    public synchronized boolean hbf() {
        return this.ot;
    }

    public int qb() {
        int position = this.rt;
        AudioDevice out = this.kxq;
        if (out != null) {
            position = out.getPosition();
        }
        return position;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected boolean cun() throws JavaLayerException {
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
            Player player = this;
            synchronized (player) {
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
}

