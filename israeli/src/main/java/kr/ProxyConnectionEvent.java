/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ObjectUtil
 *  io.netty.util.internal.StringUtil
 */
package kr;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

public final class ProxyConnectionEvent {
    private final String crf;
    private final String syv;
    private final SocketAddress aqs;
    private final SocketAddress rkl;
    private String yid;

    public ProxyConnectionEvent(String protocol, String authScheme, SocketAddress proxyAddress, SocketAddress destinationAddress) {
        this.crf = (String)ObjectUtil.checkNotNull((Object)protocol, (String)"protocol");
        this.syv = (String)ObjectUtil.checkNotNull((Object)authScheme, (String)"authScheme");
        this.aqs = (SocketAddress)ObjectUtil.checkNotNull((Object)proxyAddress, (String)"proxyAddress");
        this.rkl = (SocketAddress)ObjectUtil.checkNotNull((Object)destinationAddress, (String)"destinationAddress");
    }

    public String dzt() {
        return this.crf;
    }

    public String rl() {
        return this.syv;
    }

    public SocketAddress sqi() {
        return this.aqs;
    }

    public SocketAddress ts() {
        return this.rkl;
    }

    public String toString() {
        if (this.yid != null) {
            return this.yid;
        }
        StringBuilder buf = new StringBuilder(128).append(StringUtil.simpleClassName((Object)this)).append('(').append(this.crf).append(", ").append(this.syv).append(", ").append(this.aqs).append(" => ").append(this.rkl).append(')');
        this.yid = buf.toString();
        return this.yid;
    }
}

