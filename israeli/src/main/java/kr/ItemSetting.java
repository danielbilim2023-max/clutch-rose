/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.class_1792
 *  net.minecraft.class_2960
 *  net.minecraft.class_7923
 */
package kr;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;
import kr.Setting;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class ItemSetting
extends Setting {
    public class_1792 hgz;
    public List hpc;
    public class_1792 lp;

    public ItemSetting(String var1, class_1792 var2) {
        this(var1, var2, null);
    }

    public ItemSetting(String var1, class_1792 var2, List var3) {
        super(var1);
        this.lp = var2;
        this.hgz = var2;
        this.hpc = var3;
    }

    public List sb() {
        return this.hpc;
    }

    public class_1792 lpw() {
        return this.lp;
    }

    public void bpr(class_1792 var1) {
        this.lp = var1;
        this.notifyListeners();
    }

    public class_1792 rlg() {
        return this.hgz;
    }

    @Override
    public void l() {
        this.bpr(this.hgz);
    }

    @Override
    public boolean s() {
        return this.lp == this.hgz;
    }

    @Override
    public JsonElement r() {
        return new JsonPrimitive(class_7923.field_41178.method_10221((Object)this.lp).toString());
    }

    @Override
    public void vz(JsonElement var1) {
        if (var1.isJsonPrimitive()) {
            this.bpr((class_1792)class_7923.field_41178.method_63535(class_2960.method_60654((String)var1.getAsString())));
        }
    }
}

