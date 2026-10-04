/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kr.DiscordWebhook;

public class JsonBuilder {
    public HashMap<String, Object> azw = new HashMap();

    public JsonBuilder(DiscordWebhook var1) {
    }

    public void scm(String var1, Object var2) {
        if (var2 != null) {
            this.azw.put(var1, var2);
        }
    }

    public String toString() {
        int var9 = 1224347571;
        StringBuilder var1 = new StringBuilder();
        Set<Map.Entry<String, Object>> var2 = this.azw.entrySet();
        var1.append("{");
        int var3 = 0;
        Iterator<Map.Entry<String, Object>> var4 = var2.iterator();
        block12: while (true) {
            var9 = -152253041;
            while (true) {
                switch (((var9 - 1467874850 ^ 0x1BD2BDCA) - 168191135 + 309148971 ^ 0x485BA6C8) - 603855651) {
                    case -1862951647: {
                        return var1.toString();
                    }
                }
                if (var4.hasNext()) {
                    Map.Entry<String, Object> var5 = var4.next();
                    Object var6 = var5.getValue();
                    var1.append(this.ffr(var5.getKey())).append(":");
                    if (var6 instanceof String) {
                        var1.append(this.ffr(String.valueOf(var6)));
                        var9 = 981981515;
                    } else {
                        var9 = 1106072361;
                    }
                    block14: while (true) {
                        switch (((var9 ^ 0x24F78D6) + 830916374 - 326777781 ^ 0x172AC981) + 762491014 - 1507066428) {
                            case -1531778029: {
                                if (var6.getClass().isArray()) {
                                    var1.append("[");
                                    int var7 = Array.getLength(var6);
                                    int var8 = 0;
                                    var9 = 30059584;
                                    block15: while (true) {
                                        switch (((var9 + 1063245534 ^ 0x2C2D5C9) - 1096033971 ^ 0x2864AED9) - 1414049954 - 797024612) {
                                            default: {
                                                if (var8 < var7) {
                                                    var1.append(Array.get(var6, var8).toString()).append(var8 != var7 - 1 ? "," : "");
                                                    ++var8;
                                                    var9 = 30059584;
                                                    continue block15;
                                                }
                                                var9 = -1419373193;
                                                continue block15;
                                            }
                                            case 185428522: 
                                        }
                                        break;
                                    }
                                    var1.append("]");
                                }
                                var9 = 981981515;
                                continue block14;
                            }
                            default: {
                                if (var6 instanceof Boolean) {
                                    var1.append(var6);
                                    var9 = 981981515;
                                    continue block14;
                                }
                                var9 = 932833097;
                                continue block14;
                            }
                            case 362714057: {
                                var1.append(++var3 == var2.size() ? "}" : ",");
                                continue block12;
                            }
                            case 409505995: {
                                if (var6 instanceof JsonBuilder) {
                                    var1.append(var6);
                                    var9 = 981981515;
                                    continue block14;
                                }
                                var9 = -1434644431;
                                continue block14;
                            }
                            case 1243819307: 
                        }
                        if (var6 instanceof Integer) {
                            var1.append(Integer.valueOf(String.valueOf(var6)));
                            var9 = 981981515;
                            continue;
                        }
                        var9 = 755347;
                    }
                }
                var9 = 1192360428;
            }
            break;
        }
    }

    public String ffr(String var1) {
        String var2 = var1;
        return "\"" + var2 + "\"";
    }
}

