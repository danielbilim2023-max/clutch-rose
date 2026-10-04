/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import kr.KryptonColor;
import kr.WaypointCondition;
import kr.WaypointDetail;
import kr.WaypointLine;
import kr.WaypointNote;
import kr.WaypointTitle;

public class Waypoint {
    public List ig = new ArrayList();
    public String dqv;
    public String pn;
    public String qt;
    public KryptonColor kfp;
    public WaypointTitle xgh;
    public WaypointDetail aff;
    public WaypointNote jj;
    public WaypointLine op;

    public String kma() {
        return this.dqv;
    }

    public Waypoint hhx(String var1) {
        this.dqv = var1;
        return this;
    }

    public String sle() {
        return this.pn;
    }

    public Waypoint njv(String var1) {
        this.pn = var1;
        return this;
    }

    public String qbz() {
        return this.qt;
    }

    public Waypoint mux(String var1) {
        this.qt = var1;
        return this;
    }

    public KryptonColor irp() {
        return this.kfp;
    }

    public Waypoint ahy(KryptonColor var1) {
        this.kfp = var1;
        return this;
    }

    public WaypointTitle hub() {
        return this.xgh;
    }

    public WaypointDetail jeq() {
        return this.aff;
    }

    public Waypoint hoq(String var1) {
        this.aff = new WaypointDetail(this, var1);
        return this;
    }

    public WaypointNote hho() {
        return this.jj;
    }

    public Waypoint bgd(String var1) {
        this.jj = new WaypointNote(this, var1);
        return this;
    }

    public WaypointLine fji() {
        return this.op;
    }

    public List xcj() {
        return this.ig;
    }

    public Waypoint mpx(String var1, String var2) {
        this.xgh = new WaypointTitle(this, var1, var2);
        return this;
    }

    public Waypoint icz(String var1, String var2, String var3) {
        this.op = new WaypointLine(this, var1, var2, var3);
        return this;
    }

    public Waypoint ypf(String var1, String var2, boolean var3) {
        this.ig.add(new WaypointCondition(this, var1, var2, var3));
        return this;
    }
}

