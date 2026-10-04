/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Waypoint;

public class WaypointCondition {
    public String nb;
    public String ko;
    public boolean lu;

    public WaypointCondition(Waypoint var1, String var2, String var3, boolean var4) {
        this.nb = var2;
        this.ko = var3;
        this.lu = var4;
    }

    public String hl() {
        return this.nb;
    }

    public String io() {
        return this.ko;
    }

    public boolean emm() {
        return this.lu;
    }
}

