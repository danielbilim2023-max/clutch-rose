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

public class KeybindSetting
extends Setting {
    public boolean vm;
    public int pt;
    public int upv;
    public boolean kr;

    public KeybindSetting(String var1, int var2, boolean var3) {
        super(var1);
        this.upv = var2;
        this.pt = var2;
        this.vm = var3;
    }

    public boolean og() {
        return this.vm;
    }

    public boolean uct() {
        return this.kr;
    }

    public void fin(boolean var1) {
        this.kr = var1;
    }

    public int wo() {
        return this.pt;
    }

    public int fh() {
        return this.upv;
    }

    public void zzu(int var1) {
        this.upv = var1;
        this.notifyListeners();
    }

    public void tkb() {
        this.kr = !this.kr;
    }

    @Override
    public boolean s() {
        return this.upv == this.pt;
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive((Number)this.upv);
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            this.zzu(var1.getAsInt());
        }
    }

    @Override
    public void l() {
        this.zzu(this.pt);
    }

    public KeybindSetting cs(String var1) {
        this.p(var1);
        return this;
    }
}

