/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kr.Waypoint;

public class DiscordWebhook {
    public String qt;
    public List toi = new ArrayList();
    public String ck;
    public String qdq;
    public String ct;
    public boolean zs;

    public DiscordWebhook(String var1) {
        this.qt = var1;
    }

    public void fwt(String var1) {
        this.ck = var1;
    }

    public void hcc(String var1) {
        this.qdq = var1;
    }

    public void fj(String var1) {
        this.ct = var1;
    }

    public void nq(boolean var1) {
        this.zs = var1;
    }

    public void ym(Waypoint var1) {
        this.toi.add(var1);
    }

    public void po() throws IOException {
    }
}

