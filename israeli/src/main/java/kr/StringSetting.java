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

public class StringSetting
extends Setting {
    public String wz;
    public String ko;

    public StringSetting(String var1, String var2) {
        super(var1);
        this.wz = var2;
        this.ko = var2;
    }

    public String gu() {
        return this.wz;
    }

    public String kk() {
        return this.ko;
    }

    public void zd(String var1) {
        this.ko = var1;
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.ko.equals(this.wz);
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive(this.ko);
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            this.zd(var1.getAsString());
        }
    }

    @Override
    public void l() {
        this.zd(this.wz);
    }

    public StringSetting ql(String var1) {
        this.p(var1);
        return this;
    }

    public StringSetting eu() {
        this.unlisted();
        return this;
    }
}

