/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  net.minecraft.class_2248
 *  net.minecraft.class_2960
 *  net.minecraft.class_7923
 */
package kr;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import kr.Setting;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class BlockSetSetting
extends Setting {
    public Set vngs;
    public Set<class_2248> bm;

    public BlockSetSetting(String var1, Set var2) {
        super(var1);
        this.bm = new HashSet<class_2248>(var2);
        this.vngs = new HashSet(var2);
    }

    public Set he() {
        return this.bm;
    }

    public void fwk(Set var1) {
        this.bm = new HashSet<class_2248>(var1);
        this.notifyListeners();
    }

    public Set rkp() {
        return this.vngs;
    }

    @Override
    public void l() {
        this.bm = new HashSet<class_2248>(this.vngs);
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.bm.equals(this.vngs);
    }

    @Override
    public JsonElement r() {
        JsonArray var1 = new JsonArray();
        Stream<String> var10000 = this.bm.stream().map(var0 -> class_7923.field_41175.method_10221(var0).toString()).sorted();
        Objects.requireNonNull(var1);
        var10000.forEach(arg_0 -> ((JsonArray)var1).add(arg_0));
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        int var6 = -217827199;
        if (var1.isJsonArray()) {
            JsonArray var2 = var1.getAsJsonArray();
            this.vngs.clear();
            Iterator var3 = var2.iterator();
            block3: while (true) {
                var6 = -528474646;
                while (true) {
                    switch (((var6 ^ 0x483F7029) + 730837835 + 1269742230 ^ 0x657F7F5D) - 163056009 ^ 0x1918930C) {
                        case 511988160: {
                            this.notifyListeners();
                            return;
                        }
                    }
                    if (var3.hasNext()) {
                        JsonElement var4 = (JsonElement)var3.next();
                        if (!var4.isJsonPrimitive()) continue block3;
                        class_2248 var5 = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654((String)var4.getAsString()));
                        this.vngs.add(var5);
                        continue block3;
                    }
                    var6 = -1261292274;
                }
                break;
            }
        }
    }
}

