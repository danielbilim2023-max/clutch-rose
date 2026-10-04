/*
 * Decompiled with CFR 0.152.
 */
package kr;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import kr.AudioDeviceBase;
import kr.Decoder;
import kr.JavaLayerException;

public class JavaSoundAudioDevice
extends AudioDeviceBase {
    private SourceDataLine ei = null;
    private AudioFormat mpi = null;
    private byte[] joo = new byte[4096];

    protected void cva(AudioFormat fmt0) {
        this.mpi = fmt0;
    }

    protected AudioFormat vmb() {
        if (this.mpi == null) {
            Decoder decoder = this.getDecoder();
            this.mpi = new AudioFormat(decoder.adi(), 16, decoder.kp(), true, false);
        }
        return this.mpi;
    }

    protected DataLine.Info mmp() {
        AudioFormat fmt = this.vmb();
        return new DataLine.Info(SourceDataLine.class, fmt);
    }

    public void lkf(AudioFormat fmt) throws JavaLayerException {
        if (!this.isOpen()) {
            this.cva(fmt);
            this.openImpl();
            this.setOpen(true);
        }
    }

    @Override
    protected void openImpl() throws JavaLayerException {
    }

    protected void tru() throws JavaLayerException {
        Throwable t2 = null;
        try {
            Line line = AudioSystem.getLine(this.mmp());
            if (line instanceof SourceDataLine) {
                this.ei = (SourceDataLine)line;
                this.ei.open(this.mpi);
                this.ei.start();
            }
        }
        catch (RuntimeException ex) {
            t2 = ex;
        }
        catch (LinkageError ex) {
            t2 = ex;
        }
        catch (LineUnavailableException ex) {
            t2 = ex;
        }
        if (this.ei == null) {
            throw new JavaLayerException("cannot obtain source audio line", t2);
        }
    }

    public int pul(AudioFormat fmt, int time) {
        return (int)((double)((float)time * (fmt.getSampleRate() * (float)fmt.getChannels() * (float)fmt.getSampleSizeInBits())) / 8000.0);
    }

    @Override
    protected void closeImpl() {
        if (this.ei != null) {
            this.ei.close();
        }
    }

    @Override
    protected void writeImpl(short[] samples, int offs, int len) throws JavaLayerException {
        if (this.ei == null) {
            this.tru();
        }
        byte[] b = this.pmqa(samples, offs, len);
        this.ei.write(b, 0, len * 2);
    }

    protected byte[] gqr(int length) {
        if (this.joo.length < length) {
            this.joo = new byte[length + 1024];
        }
        return this.joo;
    }

    protected byte[] pmqa(short[] samples, int offs, int len) {
        byte[] b = this.gqr(len * 2);
        int idx = 0;
        while (len-- > 0) {
            short s = samples[offs++];
            b[idx++] = (byte)s;
            b[idx++] = (byte)(s >>> 8);
        }
        return b;
    }

    @Override
    protected void flushImpl() {
        if (this.ei != null) {
            this.ei.drain();
        }
    }

    @Override
    public int getPosition() {
        int pos = 0;
        if (this.ei != null) {
            pos = (int)(this.ei.getMicrosecondPosition() / 1000L);
        }
        return pos;
    }

    public void ujt() throws JavaLayerException {
        try {
            this.lkf(new AudioFormat(22050.0f, 16, 1, true, false));
            short[] data = new short[2205];
            this.write(data, 0, data.length);
            this.flush();
            this.close();
        }
        catch (RuntimeException ex) {
            throw new JavaLayerException("Device test failed: " + String.valueOf(ex));
        }
    }
}

