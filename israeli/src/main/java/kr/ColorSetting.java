/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kr.KryptonColor;
import kr.Setting;

public class ColorSetting
extends Setting {
    public KryptonColor v;
    public KryptonColor u;
    public double dc = 0.0;

    public ColorSetting(String var1, KryptonColor var2) {
        super(var1);
        this.u = var2.cbaa();
        this.v = var2.cbaa();
        float[] var3 = KryptonColor.xxy(var2.kfl, var2.smq, var2.gx, null);
        this.dc = var3[0] * 360.0f;
    }

    public ColorSetting(String var1, int var2, int var3, int var4) {
        this(var1, new KryptonColor(var2, var3, var4, 255));
    }

    public ColorSetting(String var1, int var2, int var3, int var4, int var5) {
        this(var1, new KryptonColor(var2, var3, var4, var5));
    }

    public KryptonColor m() {
        return this.u;
    }

    public void o(KryptonColor var1) {
        this.u.tu(var1);
        this.notifyListeners();
    }

    public void c(int var1, int var2, int var3, int var4) {
        this.u.ojk(var1, var2, var3, var4);
        this.notifyListeners();
    }

    public KryptonColor j() {
        return this.v;
    }

    public int y() {
        return this.u.kfl;
    }

    public int qq() {
        return this.u.smq;
    }

    public int d() {
        return this.u.gx;
    }

    public int t() {
        return this.u.qg;
    }

    public int f() {
        return this.u.jrs();
    }

    public KryptonColor hh() {
        return new KryptonColor(this.u.kfl, this.u.smq, this.u.gx, this.u.qg);
    }

    public double k() {
        return this.dc;
    }

    public void si(double var1) {
        this.dc = var1;
    }

    @Override
    public boolean s() {
        return this.u.kfl == this.v.kfl && this.u.smq == this.v.smq && this.u.gx == this.v.gx && this.u.qg == this.v.qg;
    }

    @Override
    public JsonElement r() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("r", (Number)this.u.kfl);
        var1.addProperty("g", (Number)this.u.smq);
        var1.addProperty("b", (Number)this.u.gx);
        var1.addProperty("a", (Number)this.u.qg);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("hue");
        var1.addProperty("hue", (Number)this.dc);
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            int var3 = var2.has("r") ? var2.get("r").getAsInt() : 255;
            int var4 = var2.has("g") ? var2.get("g").getAsInt() : 255;
            int var5 = var2.has("b") ? var2.get("b").getAsInt() : 255;
            int var6 = var2.has("a") ? var2.get("a").getAsInt() : 255;
            this.c(var3, var4, var5, var6);
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("hue");
            if (var2.has("hue")) {
                boolean var9 = false;
                StringBuilder var15 = new StringBuilder("hue");
                this.si(var2.get("hue").getAsDouble());
            }
        }
    }

    @Override
    public void l() {
        this.c(this.v.kfl, this.v.smq, this.v.gx, this.v.qg);
    }

    public ColorSetting qy(String var1) {
        this.p(var1);
        return this;
    }
}

