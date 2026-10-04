/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpHeaders
 */
package kr;

import io.netty.handler.codec.http.HttpHeaders;
import kr.ProxyConnectException;

public final class HttpProxyConnectException
extends ProxyConnectException {
    private static final long d = -8824334609292146066L;
    private final HttpHeaders b;

    public HttpProxyConnectException(String message, HttpHeaders headers) {
        super(message);
        this.b = headers;
    }

    public HttpHeaders z() {
        return this.b;
    }
}

