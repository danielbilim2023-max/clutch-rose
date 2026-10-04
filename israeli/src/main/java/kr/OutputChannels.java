/*
 * Decompiled with CFR 0.152.
 */
package kr;

public class OutputChannels {
    public static final int yr = 0;
    public static final int j = 1;
    public static final int tp = 2;
    public static final int pi = 3;
    public static final OutputChannels jy = new OutputChannels(1);
    public static final OutputChannels xn = new OutputChannels(2);
    public static final OutputChannels pk = new OutputChannels(0);
    public static final OutputChannels l = new OutputChannels(3);
    private int du;

    public static OutputChannels w(int code) {
        switch (code) {
            case 0: {
                return pk;
            }
            case 1: {
                return jy;
            }
            case 2: {
                return xn;
            }
            case 3: {
                return l;
            }
        }
        throw new IllegalArgumentException("Invalid channel code: " + code);
    }

    private OutputChannels(int channels) {
        this.du = channels;
        if (channels < 0 || channels > 3) {
            throw new IllegalArgumentException("channels");
        }
    }

    public int bp() {
        return this.du;
    }

    public int af() {
        return this.du == 0 ? 2 : 1;
    }

    public boolean equals(Object o) {
        boolean equals = false;
        if (o instanceof OutputChannels) {
            OutputChannels oc = (OutputChannels)o;
            equals = oc.du == this.du;
        }
        return equals;
    }

    public int hashCode() {
        return this.du;
    }
}

