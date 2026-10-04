/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.util.concurrent.DefaultPromise
 *  io.netty.util.concurrent.EventExecutor
 */
package kr;

import io.netty.channel.Channel;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import kr.ProxyHandler;

final class ProxyConnectPromise
extends DefaultPromise<Channel> {
    protected ProxyHandler nhy;

    ProxyConnectPromise(ProxyHandler var1) {
        this.nhy = var1;
    }

    protected EventExecutor executor() {
        if (ProxyHandler.vyi(this.nhy) == null) {
            throw new IllegalStateException();
        }
        return ProxyHandler.vyi(this.nhy).executor();
    }
}

