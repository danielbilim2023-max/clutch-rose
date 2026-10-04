/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 */
package kr;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import kr.ItemRegistry;
import kr.SelectOption;
import kr.Setting;

public class MultiSelectSetting
extends Setting {
    public Set vngs;
    public Set bm;

    public MultiSelectSetting(String var1, Set var2) {
        super(var1);
        this.bm = new HashSet(var2);
        this.vngs = new HashSet(var2);
    }

    public MultiSelectSetting(String var1) {
        this(var1, new HashSet());
    }

    public Set he() {
        return this.bm;
    }

    public void fwk(Set var1) {
        this.bm = new HashSet(var1);
        this.notifyListeners();
    }

    public Set rkp() {
        return this.vngs;
    }

    public void kn(SelectOption var1) {
        this.bm.add(var1);
        this.notifyListeners();
    }

    public void hu(SelectOption var1) {
        this.bm.remove(var1);
        this.notifyListeners();
    }

    public boolean yi(SelectOption var1) {
        return this.bm.contains(var1);
    }

    public void ap(SelectOption var1) {
        int var2 = 1177812804;
        if (this.yi(var1)) {
            this.hu(var1);
            var2 = -335750228;
        } else {
            var2 = 826566848;
        }
        while (true) {
            switch ((var2 + 663240930 + 285688396 ^ 0x154DA0B5) - 456253078 - 1359994612 ^ 0x5118937) {
                default: {
                    return;
                }
                case 357369062: 
            }
            this.kn(var1);
            var2 = -335750228;
        }
    }

    @Override
    public void l() {
        this.bm = new HashSet(this.vngs);
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.bm.equals(this.vngs);
    }

    @Override
    public JsonElement r() {
        JsonArray var1 = new JsonArray();
        Stream<String> var10000 = this.bm.stream().map(SelectOption::ojq).sorted();
        Objects.requireNonNull(var1);
        var10000.forEach(arg_0 -> ((JsonArray)var1).add(arg_0));
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        int var6 = -1890078576;
        if (var1.isJsonArray()) {
            JsonArray var2 = var1.getAsJsonArray();
            this.vngs.clear();
            Iterator var3 = var2.iterator();
            block3: while (true) {
                var6 = 1122260316;
                block4: while (true) {
                    switch (var6 + 677086175 + 1839841974 + 144241472 + 846678963 ^ 0x687E081B ^ 0x5FB0B625) {
                        default: {
                            if (var3.hasNext()) {
                                SelectOption var5;
                                JsonElement var4 = (JsonElement)var3.next();
                                if (!var4.isJsonPrimitive() || (var5 = ItemRegistry.shy(var4.getAsString())) == null) continue block3;
                                this.vngs.add(var5);
                                continue block3;
                            }
                            var6 = -1473285688;
                            continue block4;
                        }
                        case 1317685614: 
                    }
                    break;
                }
                break;
            }
            this.notifyListeners();
            return;
        }
    }

    public MultiSelectSetting rf(String var1) {
        this.p(var1);
        return this;
    }
}

