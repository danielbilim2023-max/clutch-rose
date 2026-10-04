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
import kr.BlockEntry;
import kr.OreFeature;
import kr.Setting;

public class BlockEntrySetSetting
extends Setting {
    public Set vngs;
    public Set<BlockEntry> bm;

    public BlockEntrySetSetting(String var1, Set var2) {
        super(var1);
        this.bm = new HashSet<BlockEntry>(var2);
        this.vngs = new HashSet(var2);
    }

    public Set he() {
        return this.bm;
    }

    public void fwk(Set var1) {
        this.bm = new HashSet<BlockEntry>(var1);
        this.notifyListeners();
    }

    public Set rkp() {
        return this.vngs;
    }

    @Override
    public void l() {
        this.bm = new HashSet<BlockEntry>(this.vngs);
        this.notifyListeners();
    }

    @Override
    public boolean s() {
        return this.bm.equals(this.vngs);
    }

    @Override
    public JsonElement r() {
        JsonArray var1 = new JsonArray();
        Stream<String> var10000 = this.bm.stream().map(BlockEntry::ddb).sorted();
        Objects.requireNonNull(var1);
        var10000.forEach(arg_0 -> ((JsonArray)var1).add(arg_0));
        return var1;
    }

    @Override
    public void vz(JsonElement var1) {
        int var8 = 118152760;
        if (var1.isJsonArray()) {
            JsonArray var2 = var1.getAsJsonArray();
            this.vngs.clear();
            Iterator var3 = var2.iterator();
            block3: while (true) {
                var8 = 1585506285;
                block4: while (true) {
                    switch (var8 + 998698370 + 1301925405 ^ 0x6F528B15 ^ 0x1D2AF2E ^ 0x51ADBEFB ^ 0x11C3B6A5) {
                        case -917532695: {
                            if (var3.hasNext()) {
                                BlockEntry var7;
                                JsonElement var4 = (JsonElement)var3.next();
                                if (!var4.isJsonPrimitive()) continue block3;
                                String var5 = var4.getAsString();
                                Iterator<BlockEntry> var6 = OreFeature.ncd.iterator();
                                do {
                                    if (!var6.hasNext()) continue block3;
                                } while (!(var7 = var6.next()).ddb().equals(var5));
                                this.vngs.add(var7);
                                continue block3;
                            }
                            var8 = -232584738;
                            continue block4;
                        }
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

