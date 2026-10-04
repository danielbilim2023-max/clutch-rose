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
import kr.Setting;

public class BoundsSetting
extends Setting {
    public int zyv = -1;
    public int jcu = -1;
    public int la = -1;
    public int uf = -1;

    public BoundsSetting(String var1) {
        super(var1);
    }

    public int bd() {
        return this.la;
    }

    public int fck() {
        return this.uf;
    }

    public int gus() {
        return this.zyv;
    }

    public int vzn() {
        return this.jcu;
    }

    public void rpo(int var1, int var2) {
        this.la = var1;
        this.uf = var2;
        this.notifyListeners();
    }

    @Override
    public void l() {
        this.la = this.zyv;
        this.uf = this.jcu;
        this.notifyListeners();
    }

    public boolean egw() {
        return this.la >= 0 && this.uf >= 0;
    }

    @Override
    public boolean s() {
        return this.la == this.zyv && this.uf == this.jcu;
    }

    @Override
    public JsonElement r() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("x", (Number)this.la);
        var1.addProperty("y", (Number)this.uf);
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            int var3 = var2.has("x") ? var2.get("x").getAsInt() : -1;
            int var4 = var2.has("y") ? var2.get("y").getAsInt() : -1;
            this.rpo(var3, var4);
        }
    }

    public BoundsSetting ol(String var1) {
        this.p(var1);
        return this;
    }
}

