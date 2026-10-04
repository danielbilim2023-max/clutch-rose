/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.net.ConnectException;

public class ProxyConnectException
extends ConnectException {
    private static final long d = 5211364632246265538L;

    public ProxyConnectException() {
    }

    public ProxyConnectException(String msg) {
        super(msg);
    }

    public ProxyConnectException(Throwable cause) {
        this.initCause(cause);
    }

    public ProxyConnectException(String msg, Throwable cause) {
        super(msg);
        this.initCause(cause);
    }
}

