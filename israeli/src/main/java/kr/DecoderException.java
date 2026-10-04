/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.DecoderErrors;
import kr.JavaLayerException;

public class DecoderException
extends JavaLayerException
implements DecoderErrors {
    private int tt = 512;

    public DecoderException(String msg, Throwable t2) {
        super(msg, t2);
    }

    public DecoderException(int errorcode, Throwable t2) {
        this(DecoderException.utq(errorcode), t2);
        this.tt = errorcode;
    }

    public int wa() {
        return this.tt;
    }

    public static String utq(int errorcode) {
        return "Decoder errorcode " + Integer.toHexString(errorcode);
    }
}

