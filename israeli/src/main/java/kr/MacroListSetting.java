/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.MacroEntry;
import kr.Setting;

public class MacroListSetting
extends Setting {
    public List vn = new ArrayList();

    public MacroListSetting(String var1) {
        super(var1);
    }

    public List du() {
        return new ArrayList(this.vn);
    }

    public void pzy(List var1) {
        this.vn.clear();
        this.vn.addAll(var1);
        this.notifyListeners();
    }

    public List ifyy() {
        return this.vn;
    }

    public void ph(String var1, int var2) {
        this.vn.add(new MacroEntry(var1, var2));
        this.notifyListeners();
    }

    public void co(int var1) {
        if (var1 >= 0 && var1 < this.vn.size()) {
            this.vn.remove(var1);
            this.notifyListeners();
        }
    }

    public int fm() {
        return this.vn.size();
    }

    public void bo() {
        this.vn.clear();
        this.notifyListeners();
    }

    public MacroEntry tfw(int var1) {
        return var1 >= 0 && var1 < this.vn.size() ? (MacroEntry)this.vn.get(var1) : null;
    }

    @Override
    public boolean s() {
        return this.vn.isEmpty();
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public JsonElement r() {
        int var5 = -1153458684;
        JsonArray var1 = new JsonArray();
        Iterator var2 = this.vn.iterator();
        block9: while (true) {
            JsonObject var4;
            var5 = -1643578372;
            while (true) {
                switch (((var5 + 1776526479 ^ 0x3C83390F) + 1512123323 ^ 0x435DA15C) - 644577900 + 1047178140) {
                    case -1869879816: {
                        return var1;
                    }
                }
                if (var2.hasNext()) break;
                var5 = 1934175303;
            }
            MacroEntry var3 = (MacroEntry)var2.next();
            JsonObject var10000 = var4 = new JsonObject();
            int var10001 = 0;
            StringBuilder var10002 = new StringBuilder("\u0123\u0167\u0113\u0123");
            block11: while (true) {
                var5 = 1311918542;
                while (true) {
                    block16: {
                        StringBuilder var9;
                        switch ((var5 + 1074095138 + 1705342107 ^ 0x7973C894) + 1456079205 + 66757671 + 1045421159) {
                            default: {
                                var9 = var10002;
                                if (var10001 < 3) {
                                    char var18 = var10002.charAt(var10001);
                                    char var21 = (char)((((((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 & 0xFFE0) >> 5 | ((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 << 11) - 244 & 0xFC00) >> 10 | ((((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 & 0xFFE0) >> 5 | ((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 << 11) - 244 << 6);
                                    var10002.setCharAt(var10001, (char)((((((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 & 0xFFE0) >> 5 | ((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 << 11) - 244 & 0xFC00) >> 10 | ((((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 & 0xFFE0) >> 5 | ((var18 & 0xFFF8) >> 3 | var18 << 13) - 229 << 11) - 244 << 6));
                                    ++var10001;
                                    break block16;
                                } else {
                                    var5 = 1968612646;
                                    break;
                                }
                            }
                            case 600009746: {
                                var9 = var10002;
                                if (var10001 < 4) {
                                    int var12 = var10002.charAt(var10001) ^ 0x73 ^ 0x80;
                                    char var15 = (char)((((((var12 & 0xC000) >> 14 | var12 << 2) & 0xFF80) >> 7 | ((var12 & 0xC000) >> 14 | var12 << 2) << 9) & 0xE000) >> 13 | ((((var12 & 0xC000) >> 14 | var12 << 2) & 0xFF80) >> 7 | ((var12 & 0xC000) >> 14 | var12 << 2) << 9) << 3);
                                    var10002.setCharAt(var10001, (char)((((((var12 & 0xC000) >> 14 | var12 << 2) & 0xFF80) >> 7 | ((var12 & 0xC000) >> 14 | var12 << 2) << 9) & 0xE000) >> 13 | ((((var12 & 0xC000) >> 14 | var12 << 2) & 0xFF80) >> 7 | ((var12 & 0xC000) >> 14 | var12 << 2) << 9) << 3));
                                    ++var10001;
                                    continue block11;
                                }
                                var5 = 1279035087;
                            }
                        }
                        switch (var5 + 1691639356 + 2047160874 - 738999724 - 1860086554 - 443321424 - 1921135076) {
                            case 54292539: {
                                var10000.addProperty(var9.toString(), var3.ke);
                                var10000 = var4;
                                var10001 = 0;
                                var10002 = new StringBuilder("\ufcd4\ufcbc\ufd0c");
                                break;
                            }
                            default: {
                                var10000.addProperty(var9.toString(), (Number)var3.upv);
                                var1.add((JsonElement)var4);
                                continue block9;
                            }
                        }
                    }
                    var5 = -1757102374;
                }
                break;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void vz(JsonElement var1) {
        block25: {
            var8 = 443357835;
            if (!var1.isJsonArray()) break block25;
            var2 = var1.getAsJsonArray();
            this.bo();
            var3 = var2.iterator();
            block15: while (true) {
                var8 = -2119160483;
                block16: while (true) {
                    switch ((var8 ^ 1326056257) - 1167711270 - 217962699 + 2019183996 + 1827112589 - 2082114594) {
                        case -448151278: {
                            if (!var3.hasNext()) ** GOTO lbl108
                            var4 = (JsonElement)var3.next();
                            if (!var4.isJsonObject()) continue block15;
                            var10000 /* !! */  = var5 = var4.getAsJsonObject();
                            var10001 = 0;
                            var10002 = new StringBuilder("\u7ffa\uffc2\u7ffc\u7ffa");
                            block17: while (true) {
                                var8 = 1187571759;
                                while (true) {
                                    switch ((var8 + 683267445 ^ 1202968456) + 426282932 + 269845791 - 1093079599 - 787147678) {
                                        case -509771470: {
                                            var17 = var10002;
                                            if (var10001 < 4) {
                                                var43 = var10002.charAt(var10001) ^ 38;
                                                var44 = (char)(((var43 & 32768) >> 15 | var43 << 1) + 254 + 50 ^ 156);
                                                var10002.setCharAt(var10001, (char)(((var43 & 32768) >> 15 | var43 << 1) + 254 + 50 ^ 156));
                                                ++var10001;
                                                continue block17;
                                            }
                                            var8 = -1697331401;
                                            break;
                                        }
                                        default: {
                                            var17 = var10002;
                                            if (var10001 >= 4) ** GOTO lbl42
                                            var25 = var10002.charAt(var10001) - 134;
                                            var10005 = (var25 & 65520) >> 4;
                                            var26 = (var25 & 65520) >> 4 | var25 << 12;
                                            var55 = (((var25 & 65520) >> 4 | var25 << 12) & 65472) >> 6;
                                            var27 = (char)((((var10005 | var25 << 12) & 65472) >> 6 | ((var25 & 65520) >> 4 | var25 << 12) << 10) ^ 29 ^ 102);
                                            var10002.setCharAt(var10001, (char)((var55 | var26 << 10) ^ 29 ^ 102));
                                            ++var10001;
                                            ** GOTO lbl54
lbl42:
                                            // 1 sources

                                            var8 = 649711786;
                                        }
                                    }
                                    switch ((var8 - 621977281 - 1450689039 ^ 2083714637) + 16361964 - 2054248927 + 2095287840) {
                                        default: {
                                            var10000 /* !! */  = var10000 /* !! */ .get(var17.toString()).getAsString();
                                            break block17;
                                        }
                                        case 1726246487: {
                                            if (!var10000 /* !! */ .has(var17.toString())) {
                                                var10000 /* !! */  = "";
                                                break block17;
                                            }
                                            var10000 /* !! */  = var5;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u3c86\u7886\u0c86\u3c86");
                                        }
                                    }
lbl54:
                                    // 2 sources

                                    var8 = -1496766205;
                                }
                                break;
                            }
                            var6 = (String)var10000 /* !! */ ;
                            var15 = var5;
                            var10001 = 0;
                            var10002 = new StringBuilder("\u6900\u6780\u6c80");
                            block19: while (true) {
                                var8 = 476892082;
                                while (true) {
                                    switch ((var8 + 985126955 ^ 476721362) - 1290138017 + 2010448917 + 1071177716 ^ 424353921) {
                                        case -1352817162: {
                                            var19 = var10002;
                                            if (var10001 < 3) {
                                                var38 = var10002.charAt(var10001);
                                                var41 = (char)((((((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 & 65534) >> 1 | ((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 << 15) & 32768) >> 15 | ((((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 & 65534) >> 1 | ((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 << 15) << 1);
                                                var10002.setCharAt(var10001, (char)((((((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 & 65534) >> 1 | ((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 << 15) & 32768) >> 15 | ((((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 & 65534) >> 1 | ((var38 & 65472) >> 6 | var38 << 10) - 110 - 203 << 15) << 1));
                                                ++var10001;
                                                continue block19;
                                            }
                                            var8 = -267269038;
                                            break;
                                        }
                                        default: {
                                            var19 = var10002;
                                            if (var10001 >= 3) ** GOTO lbl89
                                            var31 = var10002.charAt(var10001);
                                            var56 = (var31 & 61440) >> 12;
                                            var32 = (var31 & 61440) >> 12 | var31 << 4;
                                            var57 = (((var31 & 61440) >> 12 | var31 << 4) & 65520) >> 4;
                                            var31 = ((var56 | var31 << 4) & 65520) >> 4 | ((var31 & 61440) >> 12 | var31 << 4) << 12;
                                            var56 = ((var57 | var32 << 12) & 61440) >> 12;
                                            var34 = (((var57 | var32 << 12) & 61440) >> 12 | var31 << 4) - 117;
                                            var59 = ((((var57 | var32 << 12) & 61440) >> 12 | var31 << 4) - 117 & 65528) >> 3;
                                            var35 = (char)(((var56 | var31 << 4) - 117 & 65528) >> 3 | (((var57 | var32 << 12) & 61440) >> 12 | var31 << 4) - 117 << 13);
                                            var10002.setCharAt(var10001, (char)(var59 | var34 << 13));
                                            ++var10001;
                                            ** GOTO lbl102
lbl89:
                                            // 1 sources

                                            var8 = 1008198486;
                                        }
                                    }
                                    switch (var8 + 2595337 - 1011292723 + 1044783421 - 933650786 - 496587546 - 426881110) {
                                        case -2088302445: {
                                            if (!var15.has(var19.toString())) {
                                                var16 = -1;
                                                break block19;
                                            }
                                            var15 = var5;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\ud03c\ud039\ud043");
                                            break;
                                        }
                                        default: {
                                            var16 = var15.get(var19.toString()).getAsInt();
                                            break block19;
                                        }
                                    }
lbl102:
                                    // 2 sources

                                    var8 = -562424010;
                                }
                                break;
                            }
                            var7 = var16;
                            this.vn.add(new MacroEntry(var6, var7));
                            continue block15;
lbl108:
                            // 1 sources

                            var8 = 1784145179;
                            continue block16;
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

    @Override
    public void l() {
        this.notifyListeners();
    }

    public MacroListSetting ngr(String var1) {
        this.p(var1);
        return this;
    }

    public MacroListSetting yo() {
        this.unlisted();
        return this;
    }
}

