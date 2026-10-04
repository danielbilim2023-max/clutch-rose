/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class SocksVersion
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static SocksVersion ktd;
    public static SocksVersion uz;

    public SocksVersion(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
    }

    public String toString() {
        return this.name();
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public static SocksVersion[] values() {
        return new SocksVersion[]{ktd, uz};
    }

    public static SocksVersion valueOf(String name) {
        for (SocksVersion v : SocksVersion.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("SOCKS4");
        ktd = new SocksVersion("SOCKS4", 0);
        var10000 = false;
        var10001 = new StringBuilder("SOCKS5");
        uz = new SocksVersion("SOCKS5", 1);
    }
}

