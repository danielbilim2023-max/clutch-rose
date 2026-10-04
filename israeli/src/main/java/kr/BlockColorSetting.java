/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_2248
 *  net.minecraft.class_2960
 *  net.minecraft.class_7923
 */
package kr;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kr.KryptonColor;
import kr.Setting;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class BlockColorSetting
extends Setting {
    public Map ta;
    public List xrj;
    public Map<class_2248, KryptonColor> jky;

    public BlockColorSetting(String var1, Map var2, List var3) {
        super(var1);
        this.jky = new HashMap<class_2248, KryptonColor>(var2);
        this.ta = new HashMap(var2);
        this.xrj = var3;
    }

    public BlockColorSetting(String var1, Map var2) {
        this(var1, var2, null);
    }

    public BlockColorSetting(String var1) {
        this(var1, new HashMap(), null);
    }

    public List dsl() {
        return this.xrj;
    }

    public Map gwo() {
        return this.jky;
    }

    public void xt(Map var1) {
        this.jky = new HashMap<class_2248, KryptonColor>(var1);
        this.notifyListeners();
    }

    public Set lol() {
        return this.jky.keySet();
    }

    public KryptonColor gps(class_2248 var1) {
        return this.jky.get(var1);
    }

    public void gcm(class_2248 var1, KryptonColor var2) {
        this.jky.put(var1, var2.cbaa());
        this.notifyListeners();
    }

    public void kfs(class_2248 var1, KryptonColor var2) {
        this.jky.put(var1, var2.cbaa());
        this.notifyListeners();
    }

    public void bdg(class_2248 var1) {
        this.jky.remove(var1);
        this.notifyListeners();
    }

    public boolean sya(class_2248 var1) {
        return this.jky.containsKey(var1);
    }

    public Map xg() {
        return this.ta;
    }

    @Override
    public void l() {
        this.jky = new HashMap<class_2248, KryptonColor>(this.ta);
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.jky.isEmpty() && this.ta.isEmpty();
    }

    @Override
    public JsonElement r() {
        JsonObject var1 = new JsonObject();
        this.jky.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(var0 -> class_7923.field_41175.method_10221(var0).toString()))).forEach(var1x -> {
            JsonObject var2 = new JsonObject();
            KryptonColor var3 = (KryptonColor)var1x.getValue();
            var2.addProperty("r", (Number)var3.kfl);
            var2.addProperty("g", (Number)var3.smq);
            var2.addProperty("b", (Number)var3.gx);
            var2.addProperty("a", (Number)var3.qg);
            var1.add(class_7923.field_41175.method_10221((Object)((class_2248)var1x.getKey())).toString(), (JsonElement)var2);
        });
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        int var12 = -742349520;
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            this.ta.clear();
            Iterator var3 = var2.keySet().iterator();
            block3: while (true) {
                var12 = -1175084872;
                block4: while (true) {
                    switch (((var12 ^ 0x5CD4598) - 1331374069 - 1933826292 + 1369848655 ^ 0x6D0061AB) + 650413225) {
                        default: {
                            if (var3.hasNext()) {
                                String var4 = (String)var3.next();
                                JsonElement var5 = var2.get(var4);
                                if (!var5.isJsonObject()) continue block3;
                                JsonObject var6 = var5.getAsJsonObject();
                                class_2248 var7 = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654((String)var4));
                                int var8 = var6.has("r") ? var6.get("r").getAsInt() : 255;
                                int var9 = var6.has("g") ? var6.get("g").getAsInt() : 255;
                                int var10 = var6.has("b") ? var6.get("b").getAsInt() : 255;
                                int var11 = var6.has("a") ? var6.get("a").getAsInt() : 255;
                                this.ta.put(var7, new KryptonColor(var8, var9, var10, var11));
                                continue block3;
                            }
                            var12 = -1315294614;
                            continue block4;
                        }
                        case 1428379804: 
                    }
                    break;
                }
                break;
            }
            this.notifyListeners();
            return;
        }
    }
}

