/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.PrintStream;
import java.lang.management.ManagementFactory;
import java.util.function.BiConsumer;
import kr.IpcMessage;
import kr.IpcPipe;
import kr.ProxyFrame;
import kr.RichPresence;

public class DiscordIpc {
    public static Gson xxc = new Gson();
    public static BiConsumer<Integer, String> ah = DiscordIpc::eg;
    public static IpcPipe mva;
    public static Runnable kwa;
    public static boolean xg;
    public static JsonObject wn;

    public static void wow(BiConsumer var0) {
        ah = var0;
    }

    public static boolean gxg(long var0, Runnable var2) {
        mva = IpcPipe.csy(DiscordIpc::lrr);
        if (mva == null) {
            return false;
        }
        kwa = var2;
        JsonObject var3 = new JsonObject();
        var3.addProperty("v", (Number)1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("client_id");
        var3.addProperty("client_id", Long.toString(var0));
        mva.ut(ProxyFrame.apg, var3);
        return true;
    }

    public static boolean xx() {
        return mva != null;
    }

    public static void se(RichPresence var0) {
        int var1 = -1595306948;
        if (mva != null) {
            var1 = 918922166;
            while (true) {
                switch (((var1 + 500270637 ^ 0x61E4D227) - 851364681 + 1087504885 ^ 0x5FBB96F2) + 370133175) {
                    default: {
                        return;
                    }
                    case 843869497: 
                }
                wn = var0.in();
                if (xg) {
                    DiscordIpc.kf();
                }
                var1 = -1304505707;
            }
        }
    }

    public static void kt() {
        if (mva != null) {
            mva.sws();
            mva = null;
            kwa = null;
            xg = false;
            wn = null;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void kf() {
        var2 = 1261515797;
        var10000 = var0 = new JsonObject();
        var10001 = 0;
        var10002 = new StringBuilder("L^d");
        block12: while (true) {
            var2 = 654408535;
            while (true) {
                block19: {
                    switch (((var2 ^ 49412941) + 1918430820 ^ 1552427313) + 1729377373 + 911082123 ^ 205355439) {
                        default: {
                            var8 = var10002;
                            if (var10001 >= 8) ** GOTO lbl17
                            var36 = var10002.charAt(var10001);
                            var39 = (char)((((((((var36 & 65528) >> 3 | var36 << 13) ^ 228) & 65504) >> 5 | (((var36 & 65528) >> 3 | var36 << 13) ^ 228) << 11) ^ 138) & 61440) >> 12 | ((((((var36 & 65528) >> 3 | var36 << 13) ^ 228) & 65504) >> 5 | (((var36 & 65528) >> 3 | var36 << 13) ^ 228) << 11) ^ 138) << 4);
                            var10002.setCharAt(var10001, (char)((((((((var36 & 65528) >> 3 | var36 << 13) ^ 228) & 65504) >> 5 | (((var36 & 65528) >> 3 | var36 << 13) ^ 228) << 11) ^ 138) & 61440) >> 12 | ((((((var36 & 65528) >> 3 | var36 << 13) ^ 228) & 65504) >> 5 | (((var36 & 65528) >> 3 | var36 << 13) ^ 228) << 11) ^ 138) << 4));
                            ++var10001;
                            break block19;
lbl17:
                            // 1 sources

                            var2 = -991876893;
                            break;
                        }
                        case 1847461784: {
                            var8 = var10002;
                            if (var10001 < 3) {
                                var19 = (var10002.charAt(var10001) ^ 185 ^ 76) + 48 ^ 9;
                                var20 = (char)((var19 & 65534) >> 1 | var19 << 15);
                                var10002.setCharAt(var10001, (char)((var19 & 65534) >> 1 | var19 << 15));
                                ++var10001;
                                continue block12;
                            }
                            var2 = -1719271706;
                        }
                    }
                    switch (((var2 ^ 1745338938) - 744771778 ^ 108087484) + 747233148 - 2122056097 + 1814359640) {
                        case -1591304482: {
                            var10000.add(var8.toString(), (JsonElement)DiscordIpc.wn);
                            var10000 = var1 = new JsonObject();
                            var10001 = 0;
                            var10002 = new StringBuilder("\ub777\ub723\ub775");
                            block14: while (true) {
                                var2 = 177728232;
                                while (true) {
                                    switch ((var2 ^ 1700346026 ^ 519982140 ^ 1285575037 ^ 171971349) - 560728443 + 2011148865) {
                                        default: {
                                            var10 = var10002;
                                            if (var10001 < 3) {
                                                var32 = var10002.charAt(var10001);
                                                var63 = (var32 & 63488) >> 11;
                                                var33 = ((var32 & 63488) >> 11 | var32 << 5) - 183;
                                                var64 = (((var32 & 63488) >> 11 | var32 << 5) - 183 & 65472) >> 6;
                                                var32 = (char)(((((var63 | var32 << 5) - 183 & 65472) >> 6 | ((var32 & 63488) >> 11 | var32 << 5) - 183 << 10) ^ 111) + 140);
                                                var10002.setCharAt(var10001, (char)(((var64 | var33 << 10) ^ 111) + 140));
                                                ++var10001;
                                                continue block14;
                                            }
                                            var2 = -1433284652;
                                            break;
                                        }
                                        case 1424219724: {
                                            var10 = var10002;
                                            if (var10001 >= 4) ** GOTO lbl59
                                            var24 = var10002.charAt(var10001) + 24;
                                            var27 = (char)((((((var24 & 61440) >> 12 | var24 << 4) & 65504) >> 5 | ((var24 & 61440) >> 12 | var24 << 4) << 11) + 42 & 32768) >> 15 | ((((var24 & 61440) >> 12 | var24 << 4) & 65504) >> 5 | ((var24 & 61440) >> 12 | var24 << 4) << 11) + 42 << 1);
                                            var10002.setCharAt(var10001, (char)((((((var24 & 61440) >> 12 | var24 << 4) & 65504) >> 5 | ((var24 & 61440) >> 12 | var24 << 4) << 11) + 42 & 32768) >> 15 | ((((var24 & 61440) >> 12 | var24 << 4) & 65504) >> 5 | ((var24 & 61440) >> 12 | var24 << 4) << 11) + 42 << 1));
                                            ++var10001;
                                            ** GOTO lbl85
lbl59:
                                            // 1 sources

                                            var2 = -2023200848;
                                        }
                                    }
                                    switch (var2 + 1127298845 - 1172865374 - 502657295 - 985108401 + 1722582991 + 1575605174) {
                                        default: {
                                            var10000.add(var10.toString(), (JsonElement)var0);
                                            DiscordIpc.mva.ut(ProxyFrame.xsl, var1);
                                            DiscordIpc.wn = null;
                                            return;
                                        }
                                        case 331571288: 
                                    }
                                    var11 = var10.toString();
                                    var30 = new StringBuilder("\u9625\u9609\u9627\u963d\u9601\u9605\u9627\u9611\u962b\u9611\u9627\u9631");
                                    for (var17 = 0; var17 < 12; ++var17) {
                                        var45 = var30.charAt(var17);
                                        var10006 = (var45 & 65534) >> 1;
                                        var46 = (var45 & 65534) >> 1 | var45 << 15;
                                        var68 = (((var45 & 65534) >> 1 | var45 << 15) & 65472) >> 6;
                                        var45 = (((var10006 | var45 << 15) & 65472) >> 6 | ((var45 & 65534) >> 1 | var45 << 15) << 10) + 213;
                                        var10006 = ((var68 | var46 << 10) + 213 & 65535) >> 0;
                                        var48 = ((var68 | var46 << 10) + 213 & 65535) >> 0 | var45 << 16;
                                        var70 = ((((var68 | var46 << 10) + 213 & 65535) >> 0 | var45 << 16) & 64512) >> 10;
                                        var49 = (char)(((var10006 | var45 << 16) & 64512) >> 10 | (((var68 | var46 << 10) + 213 & 65535) >> 0 | var45 << 16) << 6);
                                        var30.setCharAt(var17, (char)(var70 | var48 << 6));
                                    }
                                    var10000.addProperty(var11, var30.toString());
                                    var10000 = var1;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\ufff5\u0006\ufffb\u0007");
lbl85:
                                    // 2 sources

                                    var2 = -1019804808;
                                }
                                break;
                            }
                        }
                    }
                    var10000.addProperty(var8.toString(), (Number)DiscordIpc.wq());
                    var10000 = var0;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u8b30\u8b10\u8a60\u8bb0\u8a40\u8bb0\u8a60\u8ab0");
                }
                var2 = -735517429;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void lrr(IpcMessage var0) {
        var2 = -678990171;
        if (var0.agkl() == ProxyFrame.tdc) {
            if (DiscordIpc.ah != null) {
                var10000 = DiscordIpc.ah;
                var10001 = var0.loc();
                var10002 = false;
                var10003 = new StringBuilder("code");
                var11 = var10001.get("code").getAsInt();
                var18 = var0.loc();
                var31 = false;
                var74 = new StringBuilder("message");
                var10000.accept(var11, var18.get("message").getAsString());
            }
            var2 = -151471960;
        } else {
            var2 = -176391834;
        }
        block24: while (true) {
            block38: {
                block39: {
                    switch ((var2 ^ 1449290585 ^ 1492261218) + 1028875364 + 140277301 + 881182111 - 1954058744) {
                        case -911156113: {
                            if (DiscordIpc.wn != null) {
                                DiscordIpc.kf();
                            }
                            break block39;
                        }
                        case -31074093: {
                            DiscordIpc.kt();
                            break block39;
                        }
                        case 27859357: {
                            if (var0.agkl() == ProxyFrame.xsl) {
                                var8 = var0.loc();
                                var12 = 0;
                                var19 = new StringBuilder("\u3eb5\u7eb9\ufeb9");
                                var2 = 1965413112;
                                break;
                            }
                            break block39;
                        }
                        case 433798407: {
                            var8 = var0.loc();
                            var12 = 0;
                            var19 = new StringBuilder("\u00c4\u00ce\u00c5");
                            var2 = -1970790880;
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                    block25: while (true) {
                        block40: {
                            block42: {
                                block41: {
                                    switch ((var2 - 167957201 ^ 911894089 ^ 230291654) - 1330766612 - 1772908557 + 0x74448877) {
                                        case -1876664193: {
                                            var13 = var19;
                                            if (var12 >= 3) ** GOTO lbl51
                                            var65 = var19.charAt(var12) - 226 ^ 159;
                                            var68 = (char)((((((var65 & 65024) >> 9 | var65 << 7) & 65534) >> 1 | ((var65 & 65024) >> 9 | var65 << 7) << 15) & 65472) >> 6 | ((((var65 & 65024) >> 9 | var65 << 7) & 65534) >> 1 | ((var65 & 65024) >> 9 | var65 << 7) << 15) << 10);
                                            var19.setCharAt(var12, (char)((((((var65 & 65024) >> 9 | var65 << 7) & 65534) >> 1 | ((var65 & 65024) >> 9 | var65 << 7) << 15) & 65472) >> 6 | ((((var65 & 65024) >> 9 | var65 << 7) & 65534) >> 1 | ((var65 & 65024) >> 9 | var65 << 7) << 15) << 10));
                                            ++var12;
                                            break block40;
lbl51:
                                            // 1 sources

                                            var2 = -464473373;
                                            break;
                                        }
                                        case 176074152: {
                                            var13 = var19;
                                            if (var12 >= 4) ** GOTO lbl61
                                            var45 = var19.charAt(var12);
                                            var48 = (char)((((((var45 & 65520) >> 4 | var45 << 12) - 68 & 49152) >> 14 | ((var45 & 65520) >> 4 | var45 << 12) - 68 << 2) + 39 & 64512) >> 10 | ((((var45 & 65520) >> 4 | var45 << 12) - 68 & 49152) >> 14 | ((var45 & 65520) >> 4 | var45 << 12) - 68 << 2) + 39 << 6);
                                            var19.setCharAt(var12, (char)((((((var45 & 65520) >> 4 | var45 << 12) - 68 & 49152) >> 14 | ((var45 & 65520) >> 4 | var45 << 12) - 68 << 2) + 39 & 64512) >> 10 | ((((var45 & 65520) >> 4 | var45 << 12) - 68 & 49152) >> 14 | ((var45 & 65520) >> 4 | var45 << 12) - 68 << 2) + 39 << 6));
                                            ++var12;
                                            break block41;
lbl61:
                                            // 1 sources

                                            var2 = -996616938;
                                            break;
                                        }
                                        case 201774078: {
                                            var13 = var19;
                                            if (var12 < 3) {
                                                var41 = var19.charAt(var12) + 205 + 3 + 136;
                                                var42 = (char)(((var41 & 49152) >> 14 | var41 << 2) + 48);
                                                var19.setCharAt(var12, (char)(((var41 & 49152) >> 14 | var41 << 2) + 48));
                                                ++var12;
                                                var2 = 1965413112;
                                                continue block25;
                                            }
                                            var2 = 1472941344;
                                            break;
                                        }
                                        default: {
                                            var13 = var19;
                                            if (var12 >= 3) ** GOTO lbl85
                                            var36 = var19.charAt(var12);
                                            var99 = (var36 & '\u0000') >> 16;
                                            var37 = ((var36 & '\u0000') >> 16 | var36 << 0) ^ 99 ^ 211 ^ 125;
                                            var100 = ((((var36 & '\u0000') >> 16 | var36 << 0) ^ 99 ^ 211 ^ 125) & 61440) >> 12;
                                            var36 = (char)((((var99 | var36 << 0) ^ 99 ^ 211 ^ 125) & 61440) >> 12 | (((var36 & '\u0000') >> 16 | var36 << 0) ^ 99 ^ 211 ^ 125) << 4);
                                            var19.setCharAt(var12, (char)(var100 | var37 << 4));
                                            ++var12;
                                            break block42;
lbl85:
                                            // 1 sources

                                            var2 = 459164457;
                                            break;
                                        }
                                        case 1991052054: {
                                            var13 = var19;
                                            if (var12 < 3) {
                                                var19.setCharAt(var12, (char)(var19.charAt(var12) - 99 + 62 + 20 - 155 + 75));
                                                ++var12;
                                                var2 = -1970790880;
                                                continue block25;
                                            }
                                            var2 = -865049120;
                                        }
                                    }
                                    switch (((var2 + 964798343 ^ 21869883) + 516670633 ^ 1585145905) - 1493361526 ^ 271546684) {
                                        case -2019757118: {
                                            if (!var8.has(var13.toString())) break block38;
                                            var8 = var0.loc();
                                            var12 = 0;
                                            var19 = new StringBuilder("\u01dc\u01cb\u01cd");
                                            break block40;
                                        }
                                        case -1056048717: {
                                            var9 = var8.get(var13.toString()).getAsString();
                                            var12 = 0;
                                            var19 = new StringBuilder("\uffe7\u7fe5\u7fde\uffe1\u7fe9\uffdf\u7fe6\uffe5");
                                            var2 = -403235782;
                                            break;
                                        }
                                        case -143033804: {
                                            var1 = var8.getAsJsonObject(var13.toString());
                                            if (DiscordIpc.ah == null) break block25;
                                            var10 = DiscordIpc.ah;
                                            var26 = false;
                                            var51 = new StringBuilder("code");
                                            var15 = var1.get("code").getAsInt();
                                            var53 = false;
                                            var84 = new StringBuilder("message");
                                            var10.accept(var15, var1.get("message").getAsString());
                                            break block25;
                                        }
                                        case 472023401: {
                                            var9 = var8.get(var13.toString()).getAsString();
                                            var12 = 0;
                                            var19 = new StringBuilder("\u284e\u904e\u904e\u784e\u904e");
                                            var2 = 1569178062;
                                            break;
                                        }
                                        default: {
                                            if (!var8.has(var13.toString())) break block25;
                                            var8 = var0.loc();
                                            var12 = 0;
                                            var19 = new StringBuilder("\u30cb\ud0cb\u40cb");
                                            break block42;
                                        }
                                    }
                                    block26: while (true) {
                                        switch (((var2 + 1497821441 ^ 6983330) - 1257841306 ^ 1306874240) - 1199554832 - 1983991071) {
                                            case -33742000: {
                                                var16 = var19;
                                                if (var12 >= 8) {
                                                    var2 = -1468168571;
                                                    break block26;
                                                }
                                                var62 = (var19.charAt(var12) ^ 129) + 231 ^ 93 ^ 50;
                                                var63 = (char)((var62 & 32768) >> 15 | var62 << 1);
                                                var19.setCharAt(var12, (char)((var62 & 32768) >> 15 | var62 << 1));
                                                ++var12;
                                                var2 = -403235782;
                                                continue block26;
                                            }
                                            default: {
                                                var16 = var19;
                                                if (var12 >= 5) {
                                                    var2 = 1559703015;
                                                    break block26;
                                                }
                                                var56 = var19.charAt(var12) - 45;
                                                var59 = (char)((((((var56 & 65024) >> 9 | var56 << 7) & 65504) >> 5 | ((var56 & 65024) >> 9 | var56 << 7) << 11) - 124 & 57344) >> 13 | ((((var56 & 65024) >> 9 | var56 << 7) & 65504) >> 5 | ((var56 & 65024) >> 9 | var56 << 7) << 11) - 124 << 3);
                                                var19.setCharAt(var12, (char)((((((var56 & 65024) >> 9 | var56 << 7) & 65504) >> 5 | ((var56 & 65024) >> 9 | var56 << 7) << 11) - 124 & 57344) >> 13 | ((((var56 & 65024) >> 9 | var56 << 7) & 65504) >> 5 | ((var56 & 65024) >> 9 | var56 << 7) << 11) - 124 << 3));
                                                ++var12;
                                                var2 = 1569178062;
                                                continue block26;
                                            }
                                        }
                                        break;
                                    }
                                    switch (((var2 ^ 364125253) + 919925884 + 1084050981 ^ 405483871 ^ 885095681) - 674689124) {
                                        case -1003993159: {
                                            if (var9.equals(var16.toString())) {
                                                var8 = var0.loc();
                                                var12 = 0;
                                                var19 = new StringBuilder("\u43aa\u13aa\u43ab\u13aa");
                                                break;
                                            }
                                            break block38;
                                        }
                                        default: {
                                            if (!var9.equals(var16.toString())) break block25;
                                            DiscordIpc.xg = true;
                                            if (DiscordIpc.kwa != null) {
                                                DiscordIpc.kwa.run();
                                            }
                                            var2 = -849101804;
                                            continue block24;
                                        }
                                    }
                                }
                                var2 = 2128525742;
                                continue;
                            }
                            var2 = 1382534949;
                            continue;
                        }
                        var2 = -113211273;
                    }
                }
                var2 = 609592949;
                continue;
            }
            var2 = 445537532;
        }
    }

    public static int wq() {
        String var0 = ManagementFactory.getRuntimeMXBean().getName();
        return Integer.parseInt(var0.substring(0, var0.indexOf(64)));
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void eg(int var0, String var1) {
        int var4 = 417522076;
        PrintStream var10000 = System.err;
        String var3 = var1;
        int var2 = var0;
        StringBuilder var10001 = new StringBuilder();
        int var10002 = 0;
        StringBuilder var10003 = new StringBuilder("\ud80f\u7010\u4010\uc010\ua010\u4810\ud810\ub812\u700f\u380f\uc00f\ub812\ud010\u4810\u4810\ua010\u4810\ub812");
        block6: while (true) {
            var4 = -1598052119;
            while (true) {
                block11: {
                    StringBuilder var7;
                    switch (((var4 ^ 0x5C11BABD) + 157906518 - 1953334311 + 2036507804 ^ 0x52751F0) + 1826644955) {
                        default: {
                            var7 = var10003;
                            if (var10002 < 15) {
                                char var16 = var10003.charAt(var10002);
                                char var19 = (char)(((((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xFFF0) >> 4 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 12) - 56 ^ 0xCE) & 0xFFFC) >> 2 | (((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xFFF0) >> 4 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 12) - 56 ^ 0xCE) << 14);
                                var10003.setCharAt(var10002, (char)(((((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xFFF0) >> 4 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 12) - 56 ^ 0xCE) & 0xFFFC) >> 2 | (((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xFFF0) >> 4 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 12) - 56 ^ 0xCE) << 14));
                                ++var10002;
                                break block11;
                            } else {
                                var4 = 621857538;
                                break;
                            }
                        }
                        case 2064407754: {
                            var7 = var10003;
                            if (var10002 < 18) {
                                char var10 = var10003.charAt(var10002);
                                char var13 = (char)(((((((var10 & 0xF000) >> 12 | var10 << 4) - 239 & 0) >> 16 | ((var10 & 0xF000) >> 12 | var10 << 4) - 239 << 0) & 0x8000) >> 15 | ((((var10 & 0xF000) >> 12 | var10 << 4) - 239 & 0) >> 16 | ((var10 & 0xF000) >> 12 | var10 << 4) - 239 << 0) << 1) ^ 0x59);
                                var10003.setCharAt(var10002, (char)(((((((var10 & 0xF000) >> 12 | var10 << 4) - 239 & 0) >> 16 | ((var10 & 0xF000) >> 12 | var10 << 4) - 239 << 0) & 0x8000) >> 15 | ((((var10 & 0xF000) >> 12 | var10 << 4) - 239 & 0) >> 16 | ((var10 & 0xF000) >> 12 | var10 << 4) - 239 << 0) << 1) ^ 0x59));
                                ++var10002;
                                continue block6;
                            }
                            var4 = 1815817071;
                        }
                    }
                    switch ((var4 ^ 0x66A0BF8B) - 534412595 - 1454397991 + 1537876264 + 1128395498 ^ 0x24F9AD6A) {
                        case 369458422: {
                            var10001 = var10001.append(var7.toString()).append(var2);
                            var10002 = 0;
                            var10003 = new StringBuilder("\u10c0\u2940\u3440\u2ac0\u34c0\u10c0\u3640\u3240\u2740\u2740\u3040\u3140\u3240\u0bc0\u10c0");
                            break;
                        }
                        default: {
                            var10000.println(var10001.append(var7.toString()).append(var3).toString());
                            return;
                        }
                    }
                }
                var4 = -1767401854;
            }
            break;
        }
    }
}

