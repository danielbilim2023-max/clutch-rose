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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kr.Setting;

public class StringListSetting
extends Setting {
    public List ud;
    public List ne;

    public StringListSetting(String var1, String ... var2) {
        super(var1);
        this.ud = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList(var2)));
        this.ne = new ArrayList<String>(Arrays.asList(var2));
    }

    public StringListSetting(String var1, List var2) {
        super(var1);
        this.ud = Collections.unmodifiableList(new ArrayList(var2));
        this.ne = new ArrayList(var2);
    }

    public List tz() {
        return this.ud;
    }

    public List jk() {
        return new ArrayList(this.ne);
    }

    public void ob(List var1) {
        this.ne = new ArrayList(var1);
        this.notifyListeners();
    }

    public void jd(String var1) {
        if (!this.ne.contains(var1)) {
            this.ne.add(var1);
            this.notifyListeners();
        }
    }

    public void gz(String var1) {
        this.ne.remove(var1);
        this.notifyListeners();
    }

    public void gbf(int var1) {
        if (var1 >= 0 && var1 < this.ne.size()) {
            this.ne.remove(var1);
            this.notifyListeners();
        }
    }

    public boolean bn(String var1) {
        return this.ne.contains(var1);
    }

    public int fm() {
        return this.ne.size();
    }

    public void bo() {
        this.ne.clear();
        this.notifyListeners();
    }

    public String nt(int var1) {
        return var1 >= 0 && var1 < this.ne.size() ? (String)this.ne.get(var1) : null;
    }

    public void qir(int var1, String var2) {
        if (var1 >= 0 && var1 < this.ne.size()) {
            this.ne.set(var1, var2);
            this.notifyListeners();
        }
    }

    @Override
    public boolean s() {
        return this.ne.equals(this.ud);
    }

    @Override
    public JsonElement r() {
        int var4 = -513561904;
        JsonArray var1 = new JsonArray();
        Iterator var2 = this.ne.iterator();
        block3: while (true) {
            var4 = 425081208;
            block4: while (true) {
                switch (((var4 ^ 0x7429ECC3) + 650098016 + 2115712776 ^ 0x15018A10) + 953897063 + 1382903179) {
                    case -1834744283: {
                        if (var2.hasNext()) {
                            String var3 = (String)var2.next();
                            var1.add(var3);
                            continue block3;
                        }
                        var4 = -734071719;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        int var5 = 2141083210;
        if (var1.isJsonArray()) {
            JsonArray var2 = var1.getAsJsonArray();
            this.bo();
            Iterator var3 = var2.iterator();
            block3: while (true) {
                var5 = -280046825;
                while (true) {
                    switch (var5 + 1067382266 + 284369901 - 1267028910 + 292491490 - 932287045 - 338177767) {
                        default: {
                            this.notifyListeners();
                            return;
                        }
                        case -1173296890: 
                    }
                    if (var3.hasNext()) {
                        JsonElement var4 = (JsonElement)var3.next();
                        if (!var4.isJsonPrimitive()) continue block3;
                        this.ne.add(var4.getAsString());
                        continue block3;
                    }
                    var5 = -1099445839;
                }
                break;
            }
        }
    }

    @Override
    public void l() {
        this.ob(new ArrayList(this.ud));
    }

    public StringListSetting lfc(String var1) {
        this.p(var1);
        return this;
    }

    public StringListSetting hjo() {
        this.unlisted();
        return this;
    }

    public String toString() {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder(", ");
        return String.join((CharSequence)", ", this.ne);
    }
}

