/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AudioDevice;
import kr.Decoder;
import kr.JavaLayerException;

public abstract class AudioDeviceBase
implements AudioDevice {
    private boolean hy = false;
    private Decoder nzg = null;

    @Override
    public synchronized void open(Decoder decoder) throws JavaLayerException {
        if (!this.isOpen()) {
            this.nzg = decoder;
            this.openImpl();
            this.setOpen(true);
        }
    }

    protected void openImpl() throws JavaLayerException {
    }

    protected void setOpen(boolean open) {
        this.hy = open;
    }

    @Override
    public synchronized boolean isOpen() {
        return this.hy;
    }

    @Override
    public synchronized void close() {
        if (this.isOpen()) {
            this.closeImpl();
            this.setOpen(false);
            this.nzg = null;
        }
    }

    protected void closeImpl() {
    }

    @Override
    public void write(short[] samples, int offs, int len) throws JavaLayerException {
        if (this.isOpen()) {
            this.writeImpl(samples, offs, len);
        }
    }

    protected void writeImpl(short[] samples, int offs, int len) throws JavaLayerException {
    }

    @Override
    public void flush() {
        if (this.isOpen()) {
            this.flushImpl();
        }
    }

    protected void flushImpl() {
    }

    protected Decoder getDecoder() {
        return this.nzg;
    }
}

