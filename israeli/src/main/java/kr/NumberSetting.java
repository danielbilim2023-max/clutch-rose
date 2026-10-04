/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package kr;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kr.Setting;

public class NumberSetting
extends Setting {
    public double tn;
    public double hs;
    public double kv;
    public double cyo;
    public double hf;

    public NumberSetting(String var1, double var2, double var4, double var6, double var8) {
        super(var1);
        this.tn = var2;
        this.hs = var4;
        this.hf = var6;
        this.kv = var8;
        this.cyo = var6;
    }

    public double apn() {
        return this.hf;
    }

    public void yzh(double var1) {
        double var3 = 1.0 / this.kv;
        this.hf = (double)Math.round(Math.max(this.tn, Math.min(this.hs, var1)) * var3) / var3;
        this.notifyListeners();
    }

    public double ajp() {
        return this.cyo;
    }

    public double th() {
        return this.kv;
    }

    public double xk() {
        return this.tn;
    }

    public double la() {
        return this.hs;
    }

    public int fzg() {
        return (int)this.hf;
    }

    public float ati() {
        return (float)this.hf;
    }

    public long gp() {
        return (long)this.hf;
    }

    @Override
    public boolean s() {
        return this.hf == this.cyo;
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive((Number)this.hf);
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            this.yzh(var1.getAsDouble());
        }
    }

    @Override
    public void l() {
        this.yzh(this.cyo);
    }

    public NumberSetting oih(String var1) {
        this.p(var1);
        return this;
    }
}

