/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Waypoint;

public class WaypointLine {
    public String nb;
    public String qt;
    public String hob;

    public WaypointLine(Waypoint var1, String var2, String var3, String var4) {
        this.nb = var2;
        this.qt = var3;
        this.hob = var4;
    }

    public String ira() {
        return this.nb;
    }

    public String qty() {
        return this.qt;
    }

    public String lmc() {
        return this.hob;
    }
}

