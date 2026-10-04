/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class ProxyFrame
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static ProxyFrame apg;
    public static ProxyFrame xsl;
    public static ProxyFrame tdc;
    public static ProxyFrame udj;
    public static ProxyFrame fvq;
    public static ProxyFrame[] iq;

    public ProxyFrame(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
    }

    public static ProxyFrame valueOf(int var0) {
        return iq[var0];
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public String toString() {
        return this.name();
    }

    public static ProxyFrame[] values() {
        return new ProxyFrame[]{apg, xsl, tdc, udj, fvq};
    }

    public static ProxyFrame valueOf(String name) {
        for (ProxyFrame v : ProxyFrame.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Handshake");
        apg = new ProxyFrame("Handshake", 0);
        var10000 = false;
        var10001 = new StringBuilder("Frame");
        xsl = new ProxyFrame("Frame", 1);
        var10000 = false;
        var10001 = new StringBuilder("Close");
        tdc = new ProxyFrame("Close", 2);
        var10000 = false;
        var10001 = new StringBuilder("Ping");
        udj = new ProxyFrame("Ping", 3);
        var10000 = false;
        var10001 = new StringBuilder("Pong");
        fvq = new ProxyFrame("Pong", 4);
        iq = ProxyFrame.values();
    }
}

