/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Equalizer;
import kr.OutputChannels;

public class DecoderParams
implements Cloneable {
    private OutputChannels vq = OutputChannels.pk;
    private Equalizer mh = new Equalizer();

    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException ex) {
            throw new InternalError(String.valueOf(this) + ": " + String.valueOf(ex));
        }
    }

    public void uq(OutputChannels out) {
        if (out == null) {
            throw new NullPointerException("out");
        }
        this.vq = out;
    }

    public OutputChannels pk() {
        return this.vq;
    }

    public Equalizer iu() {
        return this.mh;
    }
}

