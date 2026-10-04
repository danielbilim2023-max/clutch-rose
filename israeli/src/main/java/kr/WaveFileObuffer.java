/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Obuffer;
import kr.WaveFile;

public class WaveFileObuffer
extends Obuffer {
    private short[] el;
    private short[] ld;
    private int ij;
    private WaveFile nnc;
    short[] lae = new short[2];

    public WaveFileObuffer(int number_of_channels, int freq, String FileName) {
        if (FileName == null) {
            throw new NullPointerException("FileName");
        }
        this.el = new short[2304];
        this.ld = new short[2];
        this.ij = number_of_channels;
        for (int i = 0; i < number_of_channels; ++i) {
            this.ld[i] = (short)i;
        }
        this.nnc = new WaveFile();
        int rc = this.nnc.os(FileName, freq, (short)16, (short)this.ij);
    }

    @Override
    public void append(int channel, short value) {
        this.el[this.ld[channel]] = value;
        this.ld[channel] = (short)(this.ld[channel] + this.ij);
    }

    @Override
    public void write_buffer(int val) {
        boolean k = false;
        int rc = 0;
        rc = this.nnc.ebf(this.el, this.ld[0]);
        for (int i = 0; i < this.ij; ++i) {
            this.ld[i] = (short)i;
        }
    }

    @Override
    public void close() {
        this.nnc.xi();
    }

    @Override
    public void clear_buffer() {
    }

    @Override
    public void set_stop_flag() {
    }
}

