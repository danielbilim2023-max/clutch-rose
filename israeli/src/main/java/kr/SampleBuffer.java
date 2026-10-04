/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Obuffer;

public class SampleBuffer
extends Obuffer {
    private short[] el = new short[2304];
    private int[] lkv = new int[2];
    private int ij;
    private int cv;

    public SampleBuffer(int sample_frequency, int number_of_channels) {
        this.ij = number_of_channels;
        this.cv = sample_frequency;
        for (int i = 0; i < number_of_channels; ++i) {
            this.lkv[i] = (short)i;
        }
    }

    public int iko() {
        return this.ij;
    }

    public int ig() {
        return this.cv;
    }

    public short[] shu() {
        return this.el;
    }

    public int pxu() {
        return this.lkv[0];
    }

    @Override
    public void append(int channel, short value) {
        this.el[this.lkv[channel]] = value;
        this.lkv[channel] = this.lkv[channel] + this.ij;
    }

    @Override
    public void appendSamples(int channel, float[] f) {
        int pos = this.lkv[channel];
        int i = 0;
        while (i < 32) {
            short s;
            float fs;
            fs = (fs = f[i++]) > 32767.0f ? 32767.0f : (fs < -32767.0f ? -32767.0f : fs);
            this.el[pos] = s = (short)fs;
            pos += this.ij;
        }
        this.lkv[channel] = pos;
    }

    @Override
    public void write_buffer(int val) {
    }

    @Override
    public void close() {
    }

    @Override
    public void clear_buffer() {
        for (int i = 0; i < this.ij; ++i) {
            this.lkv[i] = (short)i;
        }
    }

    @Override
    public void set_stop_flag() {
    }
}

