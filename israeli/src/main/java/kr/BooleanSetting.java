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

public class BooleanSetting
extends Setting {
    public boolean mkk;
    public boolean wbf;

    public BooleanSetting(String var1, boolean var2) {
        super(var1);
        this.wbf = var2;
        this.mkk = var2;
    }

    public void smi() {
        this.obi(!this.wbf);
    }

    public boolean xpn() {
        return this.mkk;
    }

    public boolean ax() {
        return this.wbf;
    }

    public void obi(boolean var1) {
        this.wbf = var1;
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.wbf == this.mkk;
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive(Boolean.valueOf(this.wbf));
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            this.obi(var1.getAsBoolean());
        }
    }

    @Override
    public void l() {
        this.obi(this.mkk);
    }

    public BooleanSetting aud(String var1) {
        this.p(var1);
        return this;
    }
}

