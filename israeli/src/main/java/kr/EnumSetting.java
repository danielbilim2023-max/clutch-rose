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
import java.util.Arrays;
import java.util.List;
import kr.KryptonEnum;
import kr.Setting;

public class EnumSetting<T extends KryptonEnum>
extends Setting {
    public List qoq;
    public int jkm;
    public int dy;

    public EnumSetting(String var1, T var2, Class<T> var3) {
        super(var1);
        KryptonEnum[] var4 = (KryptonEnum[])var3.getEnumConstants();
        if (var4 == null) {
            try {
                var4 = (KryptonEnum[])var3.getMethod("values", new Class[0]).invoke(null, new Object[0]);
            }
            catch (Exception var5) {
                var4 = new KryptonEnum[]{var2};
            }
        }
        this.qoq = Arrays.asList(var4);
        this.jkm = this.dy = this.qoq.indexOf(var2);
    }

    public KryptonEnum ew() {
        return (KryptonEnum)this.qoq.get(this.dy);
    }

    public void sfn(KryptonEnum var1) {
        this.dy = this.qoq.indexOf(var1);
        this.notifyListeners();
    }

    public int ntg() {
        return this.dy;
    }

    public void gpf(int var1) {
        this.dy = var1;
        this.notifyListeners();
    }

    public int bse() {
        return this.jkm;
    }

    public void fui() {
        int var1 = 1804244966;
        if (this.dy < this.qoq.size() - 1) {
            ++this.dy;
            var1 = -977981219;
        } else {
            var1 = -1603276384;
        }
        while (true) {
            switch ((var1 ^ 0x701719E5) - 1913321168 - 719841491 - 966814092 - 769483423 ^ 0x3DD27FF6) {
                case -1931279716: {
                    this.notifyListeners();
                    return;
                }
            }
            this.dy = 0;
            var1 = -977981219;
        }
    }

    public void uti() {
        int var1 = -718086067;
        if (this.dy > 0) {
            --this.dy;
            var1 = -1969697652;
        } else {
            var1 = 1917574031;
        }
        block3: while (true) {
            switch (var1 + 707701242 - 1021815190 - 1354151416 + 2094729180 - 780275624 + 95838823) {
                default: {
                    this.dy = this.qoq.size() - 1;
                    var1 = -1969697652;
                    continue block3;
                }
                case 2067296659: 
            }
            break;
        }
        this.notifyListeners();
    }

    public boolean zke(KryptonEnum var1) {
        return this.dy == this.qoq.indexOf(var1);
    }

    @Override
    public boolean s() {
        return this.dy == this.jkm;
    }

    public List fo() {
        return this.qoq;
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive((Number)this.dy);
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            int var2 = var1.getAsInt();
            if (var2 != -1) {
                this.gpf(var2);
            } else {
                this.gpf(this.jkm);
            }
        }
    }

    @Override
    public void l() {
        this.gpf(this.jkm);
    }

    public EnumSetting nx(String var1) {
        this.p(var1);
        return this;
    }
}

