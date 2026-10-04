/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.CancellableEvent;

public class iq
extends CancellableEvent {
    public double qhp;
    public double ip;
    public double vex;

    public iq(double var1, double var3, double var5) {
        this.qhp = var1;
        this.ip = var3;
        this.vex = var5;
    }

    public double wnl() {
        return this.qhp;
    }

    public void ne(double var1) {
        this.qhp = var1;
    }

    public double uoi() {
        return this.ip;
    }

    public void dm(double var1) {
        this.ip = var1;
    }

    public double laq() {
        return this.vex;
    }

    public void vin(double var1) {
        this.vex = var1;
    }
}

