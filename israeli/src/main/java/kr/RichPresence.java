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
import java.util.List;
import kr.PresenceAssets;
import kr.PresenceField;
import kr.PresenceTimestamps;

public class RichPresence {
    public String ih;
    public String xr;
    public PresenceAssets mm;
    public PresenceTimestamps hh;
    public List xa;

    public void ps(String var1) {
        this.ih = var1;
    }

    public void wu(String var1) {
        this.xr = var1;
    }

    public void a(String var1, String var2) {
        if (this.mm == null) {
            this.mm = new PresenceAssets();
        }
        this.mm.kil = var1;
        this.mm.odn = var2;
    }

    public void zh(String var1, String var2) {
        if (this.mm == null) {
            this.mm = new PresenceAssets();
        }
        this.mm.dgj = var1;
        this.mm.upn = var2;
    }

    public void sw(long var1) {
        if (this.hh == null) {
            this.hh = new PresenceTimestamps();
        }
        this.hh.uw = var1;
    }

    public void xh(long var1) {
        if (this.hh == null) {
            this.hh = new PresenceTimestamps();
        }
        this.hh.jjh = var1;
    }

    public void x(String var1, String var2) {
        int var3 = -990399709;
        if (this.xa == null) {
            this.xa = new ArrayList();
        }
        var3 = -2112815562;
        block3: while (true) {
            switch (var3 - 737984123 + 874211914 - 95186981 - 867269393 + 1943108490 + 934969587) {
                default: {
                    if (this.xa.size() < 2) {
                        this.xa.add(new PresenceField(var1, var2));
                    }
                    var3 = -86497119;
                    continue block3;
                }
                case 1965352375: 
            }
            break;
        }
    }

    public void jl(String var1, String var2) {
        int var3 = -605735653;
        if (this.xa == null) {
            this.xa = new ArrayList();
        }
        var3 = -360875161;
        block4: while (true) {
            switch (var3 + 883590736 - 1905765454 + 974811258 - 5443734 + 797338216 - 678568804) {
                default: {
                    if (!this.xa.isEmpty()) {
                        var3 = 139783870;
                        continue block4;
                    }
                    this.xa.add(new PresenceField(var1, var2));
                    break;
                }
                case 205746088: {
                    this.xa.set(0, new PresenceField(var1, var2));
                    break;
                }
                case 2089423194: {
                    return;
                }
            }
            var3 = 2023460976;
        }
    }

    public void el(String var1, String var2) {
        int var3 = 2097584923;
        if (this.xa == null) {
            this.xa = new ArrayList();
        }
        var3 = -635250023;
        block4: while (true) {
            switch (var3 + 807862034 - 413027817 - 2114544242 + 192702291 - 783217827 - 11242519) {
                default: {
                    this.xa.set(1, new PresenceField(var1, var2));
                    break;
                }
                case 736864156: {
                    return;
                }
                case 1338249193: {
                    if (this.xa.size() >= 2) {
                        var3 = 1208383986;
                        continue block4;
                    }
                    this.xa.add(new PresenceField(var1, var2));
                }
            }
            var3 = -1236635060;
        }
    }

    public void wm() {
        if (this.xa != null) {
            this.xa.clear();
        }
    }

    public JsonObject in() {
        String var10000;
        String var100002;
        int var10001;
        StringBuilder var10002;
        JsonObject var1 = new JsonObject();
        if (this.ih != null) {
            var10002 = new StringBuilder("\u4005\u4405\u8005\u5405\u7405\u6005\u9c05");
            for (var10001 = 0; var10001 < 7; ++var10001) {
                char var12 = var10002.charAt(var10001);
                var10002.setCharAt(var10001, (char)(((((((var12 & 0xF000) >> 12 | var12 << 4) & 0x8000) >> 15 | ((var12 & 0xF000) >> 12 | var12 << 4) << 1) ^ 0xA2) + 40 & 0x8000) >> 15 | (((((var12 & 0xF000) >> 12 | var12 << 4) & 0x8000) >> 15 | ((var12 & 0xF000) >> 12 | var12 << 4) << 1) ^ 0xA2) + 40 << 1));
            }
            var100002 = var10002.toString();
            var1.addProperty(var100002, this.ih);
        }
        if (this.xr != null) {
            var10002 = new StringBuilder("\uee5c\uf05c\uca5c\uf05c\ud25c");
            for (var10001 = 0; var10001 < 5; ++var10001) {
                char var12 = var10002.charAt(var10001);
                var10002.setCharAt(var10001, (char)(((((var12 & '\u0000') >> 16 | var12 << 0) + 218 + 203 & 0xFE00) >> 9 | ((var12 & '\u0000') >> 16 | var12 << 0) + 218 + 203 << 7) - 133));
            }
            var100002 = var10002.toString();
            var1.addProperty(var100002, this.xr);
        }
        if (this.mm != null) {
            String var100003;
            JsonObject var2 = new JsonObject();
            if (this.mm.kil != null) {
                StringBuilder var100022 = new StringBuilder("\u7c49\u1c48\u3c4a\udc48\u9c48\udc47\u1c49\u9c49\u1c48\udc48\u9c48");
                for (int var100012 = 0; var100012 < 11; ++var100012) {
                    char var12 = var100022.charAt(var100012);
                    var100022.setCharAt(var100012, (char)((((((var12 + 40 & 0xFFFC) >> 2 | var12 + 40 << 14) & 0xFFFF) >> 0 | ((var12 + 40 & 0xFFFC) >> 2 | var12 + 40 << 14) << 16) + 231 & 0xF800) >> 11 | ((((var12 + 40 & 0xFFFC) >> 2 | var12 + 40 << 14) & 0xFFFF) >> 0 | ((var12 + 40 & 0xFFFC) >> 2 | var12 + 40 << 14) << 16) + 231 << 5));
                }
                var100003 = var100022.toString();
                var2.addProperty(var100003, this.mm.kil);
            }
            if (this.mm.odn != null) {
                StringBuilder var100023 = new StringBuilder("\u01c4\u01e9\u01da\u01df\u01dd\u01d7\u01cc\u01dd\u01c0\u01cc");
                for (int var100013 = 0; var100013 < 10; ++var100013) {
                    char var12 = var100023.charAt(var100013);
                    var100023.setCharAt(var100013, (char)(((var12 ^ 0x67 ^ 0xEF) - 228 ^ 0xF8) - 36));
                }
                var100003 = var100023.toString();
                var2.addProperty(var100003, this.mm.odn);
            }
            if (this.mm.dgj != null) {
                StringBuilder var100024 = new StringBuilder("\u073d\u070d\u06ad\u0705\u0705\u069d\u06ed\u070d\u06ad\u06dd\u06cd");
                for (int var100014 = 0; var100014 < 11; ++var100014) {
                    char var12 = var100024.charAt(var100014);
                    var100024.setCharAt(var100014, (char)((((((var12 + 7 & 0xFFFC) >> 2 | var12 + 7 << 14) - 235 & 0) >> 16 | ((var12 + 7 & 0xFFFC) >> 2 | var12 + 7 << 14) - 235 << 0) & 0xFFFE) >> 1 | ((((var12 + 7 & 0xFFFC) >> 2 | var12 + 7 << 14) - 235 & 0) >> 16 | ((var12 + 7 & 0xFFFC) >> 2 | var12 + 7 << 14) - 235 << 0) << 15));
                }
                var100003 = var100024.toString();
                var2.addProperty(var100003, this.mm.dgj);
            }
            if (this.mm.upn != null) {
                StringBuilder var100025 = new StringBuilder("\u2984\u2e04\u2d04\u2e44\u2e44\u2284\u2844\u2c04\u2b44\u2844");
                for (int var100015 = 0; var100015 < 10; ++var100015) {
                    char var12 = var100025.charAt(var100015);
                    var100025.setCharAt(var100015, (char)(((((var12 - 111 + 107 & 0x8000) >> 15 | var12 - 111 + 107 << 1) & 0xFF80) >> 7 | ((var12 - 111 + 107 & 0x8000) >> 15 | var12 - 111 + 107 << 1) << 9) ^ 0xD5));
                }
                var100003 = var100025.toString();
                var2.addProperty(var100003, this.mm.upn);
            }
            StringBuilder var100026 = new StringBuilder("\u65eb\u667b\u667b\u658b\u6603\u667b");
            for (int var100016 = 0; var100016 < 6; ++var100016) {
                char var12 = var100026.charAt(var100016);
                var100026.setCharAt(var100016, (char)(((((((var12 ^ 0x4E) & 0xE000) >> 13 | (var12 ^ 0x4E) << 3) ^ 0x6B) & 0xFFC0) >> 6 | ((((var12 ^ 0x4E) & 0xE000) >> 13 | (var12 ^ 0x4E) << 3) ^ 0x6B) << 10) - 84));
            }
            var10000 = var100026.toString();
            var1.add(var10000, (JsonElement)var2);
        }
        if (this.hh != null) {
            JsonObject var3 = new JsonObject();
            if (this.hh.uw != null) {
                StringBuilder var100027 = new StringBuilder("\u02ac\u02ae\u0288\u02aa\u02ae");
                for (int var100017 = 0; var100017 < 5; ++var100017) {
                    char var12 = var100027.charAt(var100017);
                    var100027.setCharAt(var100017, (char)(((var12 - 5 + 168 - 113 & 0xFFFE) >> 1 | var12 - 5 + 168 - 113 << 15) - 252));
                }
                var10000 = var100027.toString();
                var3.addProperty(var10000, (Number)this.hh.uw);
            }
            if (this.hh.jjh != null) {
                StringBuilder var100028 = new StringBuilder("\u5016\uc016\u6016");
                for (int var100018 = 0; var100018 < 3; ++var100018) {
                    char var12 = var100028.charAt(var100018);
                    var100028.setCharAt(var100018, (char)(((((var12 & 0xFFFE) >> 1 | var12 << 15) & 0xF800) >> 11 | ((var12 & 0xFFFE) >> 1 | var12 << 15) << 5) - 183 - 24 ^ 0xF3));
                }
                var10000 = var100028.toString();
                var3.addProperty(var10000, (Number)this.hh.jjh);
            }
            StringBuilder var100029 = new StringBuilder("\u0002\ud401\ue401\uc401\ufc01\u0002\ub401\ue401\uf001\ufc01");
            for (int var100019 = 0; var100019 < 10; ++var100019) {
                char var12 = var100029.charAt(var100019);
                var100029.setCharAt(var100019, (char)((((var12 & 0xFC00) >> 10 | var12 << 6) - 179 + 116 + 51 & 0) >> 16 | ((var12 & 0xFC00) >> 10 | var12 << 6) - 179 + 116 + 51 << 0));
            }
            var10000 = var100029.toString();
            var1.add(var10000, (JsonElement)var3);
        }
        if (this.xa != null && !this.xa.isEmpty()) {
            JsonArray var4 = new JsonArray();
            for (PresenceField var6 : this.xa) {
                int var1000110;
                JsonObject var7 = new JsonObject();
                StringBuilder var1000210 = new StringBuilder("\u7fa3\u1fa2\u3fa2\u9fa2\u7fa3");
                for (var1000110 = 0; var1000110 < 5; ++var1000110) {
                    char var12 = var1000210.charAt(var1000110);
                    var1000210.setCharAt(var1000110, (char)((((((((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) & 0xE000) >> 13 | ((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) << 3) & 0xFFC0) >> 6 | ((((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) & 0xE000) >> 13 | ((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) << 3) << 10) & 0xFFC0) >> 6 | ((((((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) & 0xE000) >> 13 | ((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) << 3) & 0xFFC0) >> 6 | ((((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) & 0xE000) >> 13 | ((var12 + 106 & 0xFFF0) >> 4 | var12 + 106 << 12) << 3) << 10) << 10));
                }
                String var100004 = var1000210.toString();
                var7.addProperty(var100004, var6.vc);
                var1000210 = new StringBuilder("\u5d00\u1cc0\u5cff");
                for (var1000110 = 0; var1000110 < 3; ++var1000110) {
                    char var12 = var1000210.charAt(var1000110);
                    var1000210.setCharAt(var1000110, (char)(((((var12 & 0xFFC0) >> 6 | var12 << 10) - 226 + 110 & 0xFF80) >> 7 | ((var12 & 0xFFC0) >> 6 | var12 << 10) - 226 + 110 << 9) + 115));
                }
                var10000 = var1000210.toString();
                var7.addProperty(var10000, var6.qt);
                var4.add((JsonElement)var7);
            }
            StringBuilder var1000211 = new StringBuilder("\u0263\u026e\u0275\u0275\u0268\u0267\u0274");
            for (int var1000111 = 0; var1000111 < 7; ++var1000111) {
                char var12 = var1000211.charAt(var1000111);
                var1000211.setCharAt(var1000111, (char)((var12 - 174 ^ 0x36 ^ 0xB2) - 62 - 145));
            }
            String var100005 = var1000211.toString();
            var1.add(var100005, (JsonElement)var4);
        }
        return var1;
    }
}

