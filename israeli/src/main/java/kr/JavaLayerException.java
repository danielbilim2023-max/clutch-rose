/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.PrintStream;

public class JavaLayerException
extends Exception {
    private Throwable buk;

    public JavaLayerException() {
    }

    public JavaLayerException(String msg) {
        super(msg);
    }

    public JavaLayerException(String msg, Throwable t2) {
        super(msg);
        this.buk = t2;
    }

    public Throwable getException() {
        return this.buk;
    }

    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }

    @Override
    public void printStackTrace(PrintStream ps) {
        if (this.buk == null) {
            super.printStackTrace(ps);
        } else {
            this.buk.printStackTrace();
        }
    }
}

