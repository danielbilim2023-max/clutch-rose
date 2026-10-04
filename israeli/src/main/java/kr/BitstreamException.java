/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.BitstreamErrors;
import kr.JavaLayerException;

public class BitstreamException
extends JavaLayerException
implements BitstreamErrors {
    private int tt = 256;

    public BitstreamException(String msg, Throwable t2) {
        super(msg, t2);
    }

    public BitstreamException(int errorcode, Throwable t2) {
        this(BitstreamException.bjd(errorcode), t2);
        this.tt = errorcode;
    }

    public int zjy() {
        return this.tt;
    }

    public static String bjd(int errorcode) {
        return "Bitstream errorcode " + Integer.toHexString(errorcode);
    }
}

