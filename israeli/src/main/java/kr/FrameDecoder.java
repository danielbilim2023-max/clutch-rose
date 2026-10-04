/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.DecoderException;

public interface FrameDecoder {
    default public void atf() throws DecoderException {
        this.decodeFrame();
    }

    public void decodeFrame() throws DecoderException;
}

