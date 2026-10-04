/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.function.Supplier;
import kr.EnumSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.Setting;
import kr.SocksVersion;
import kr.StringSetting;

public class Proxy
extends Module {
    public static Proxy sle;
    public StringSetting kxe;
    public StringSetting mto;
    public EnumSetting uhu;
    public StringSetting erd;
    public StringSetting eph;

    /*
     * Unable to fully structure code
     */
    public Proxy() {
        super("", "", -1, ModuleCategory.CLIENT);
        var1 = -1321182073;
        var10002 = new StringBuilder("\ufe4d\uffc5\uffb1\uffed\uffe9");
        for (var10001 = 0; var10001 < 5; ++var10001) {
            var38 = var10002.charAt(var10001);
            var41 = (char)((((((((var38 & 32768) >> 15 | var38 << 1) & 65534) >> 1 | ((var38 & 32768) >> 15 | var38 << 1) << 15) ^ 142) & 65532) >> 2 | (((((var38 & 32768) >> 15 | var38 << 1) & 65534) >> 1 | ((var38 & 32768) >> 15 | var38 << 1) << 15) ^ 142) << 14) + 160);
            var10002.setCharAt(var10001, (char)((((((((var38 & 32768) >> 15 | var38 << 1) & 65534) >> 1 | ((var38 & 32768) >> 15 | var38 << 1) << 15) ^ 142) & 65532) >> 2 | (((((var38 & 32768) >> 15 | var38 << 1) & 65534) >> 1 | ((var38 & 32768) >> 15 | var38 << 1) << 15) ^ 142) << 14) + 160));
        }
        var5 = var10002.toString();
        var43 = new StringBuilder("\u4058\u105a\u705a\u605a\u7059\u505a\u2055\ub05a\u105a\u705a\u405a\u2055\uf057\ub059Z\u7059\u5059\u405a\u3059\u8059\u605a\u2055\u5059\u105aZZ\u7059\u5059\u605a\ub059\u105aZ\u2055\u605a\ua059\u405a\u105a\u705a\u9059\ua059\u2055\u3059\u2055\u5058\u1058\u5057\ud057\u5058\u2055\u205a\u405a\u105a\ua05a\ub05a\u2055\u505a\u7059\u405a\u805a\u7059\u405aV");
        for (var20 = 0; var20 < 62; ++var20) {
            var81 = var43.charAt(var20) - 157 + 84;
            var82 = (char)(((var81 & 61440) >> 12 | var81 << 4) + 2 - 164);
            var43.setCharAt(var20, (char)(((var81 & 61440) >> 12 | var81 << 4) + 2 - 164));
        }
        this.name = var5;
        this.description = var43.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u008c\u0146\u009e\u0094");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var46 = var10002.charAt(var10001);
            var47 = (char)((((var46 & 65534) >> 1 | var46 << 15) ^ 218) - 108 - 11 ^ 109);
            var10002.setCharAt(var10001, (char)((((var46 & 65534) >> 1 | var46 << 15) ^ 218) - 108 - 11 ^ 109));
        }
        var8 = new StringSetting(var10002.toString(), "");
        var24 = 0;
        var43 = new StringBuilder("\uff4d\uffff\u8006\uff63\uffff\u7ffb\u7ffd\ufffd\u0002\u8004\u8002\u8006\uff63\u7ffb\ufffc\uff63\u7f50\uff4b\uff63\u8004\u0005\u0005\ufffc\u8006\u7ffd\u7ffd\uff63\u7ffb\u0006\uff63\ufffd\uffff\u8006\uff63\ufffb\ufffc\u7ffb\ufff7\u7ff8\uff63\u7ffd\u8006\ufffc\ufffe\u8006\ufffc\uff62");
        block13: while (true) {
            var1 = -884501074;
            while (true) {
                block24: {
                    block22: {
                        block23: {
                            switch ((var1 + 484788330 - 1340558613 + 2055486947 ^ 547194100 ^ 628870635) - 1795393372) {
                                default: {
                                    var10002 = var43;
                                    if (var24 < 47) {
                                        var121 = var43.charAt(var24) + 213;
                                        var163 = (var121 & 65528) >> 3;
                                        var122 = (var121 & 65528) >> 3 | var121 << 13;
                                        var164 = (((var121 & 65528) >> 3 | var121 << 13) & 61440) >> 12;
                                        var123 = (char)(((((var163 | var121 << 13) & 61440) >> 12 | ((var121 & 65528) >> 3 | var121 << 13) << 4) ^ 185) - 169);
                                        var43.setCharAt(var24, (char)(((var164 | var122 << 4) ^ 185) - 169));
                                        ++var24;
                                        continue block13;
                                    }
                                    var1 = -641703515;
                                    break;
                                }
                                case -908193997: {
                                    var10002 = var43;
                                    if (var24 >= 39) ** GOTO lbl53
                                    var97 = var43.charAt(var24) - 165 - 244;
                                    var98 = (char)(((var97 & 57344) >> 13 | var97 << 3) ^ 81 ^ 29);
                                    var43.setCharAt(var24, (char)(((var97 & 57344) >> 13 | var97 << 3) ^ 81 ^ 29));
                                    ++var24;
                                    break block22;
lbl53:
                                    // 1 sources

                                    var1 = 1560778162;
                                    break;
                                }
                                case 165487692: {
                                    var10002 = var43;
                                    if (var24 >= 45) ** GOTO lbl63
                                    var93 = var43.charAt(var24) - 143 - 97;
                                    var94 = (char)(((var93 & 65532) >> 2 | var93 << 14) ^ 112 ^ 14);
                                    var43.setCharAt(var24, (char)(((var93 & 65532) >> 2 | var93 << 14) ^ 112 ^ 14));
                                    ++var24;
                                    break block23;
lbl63:
                                    // 1 sources

                                    var1 = -424764465;
                                    break;
                                }
                                case 1867127502: {
                                    var10002 = var43;
                                    if (var24 >= 58) ** GOTO lbl80
                                    var86 = var43.charAt(var24) + 207;
                                    var151 = (var86 & 65534) >> 1;
                                    var87 = (var86 & 65534) >> 1 | var86 << 15;
                                    var152 = (((var86 & 65534) >> 1 | var86 << 15) & 65024) >> 9;
                                    var86 = ((var151 | var86 << 15) & 65024) >> 9 | ((var86 & 65534) >> 1 | var86 << 15) << 7;
                                    var151 = ((var152 | var87 << 7) & 49152) >> 14;
                                    var89 = ((var152 | var87 << 7) & 49152) >> 14 | var86 << 2;
                                    var154 = ((((var152 | var87 << 7) & 49152) >> 14 | var86 << 2) & 65535) >> 0;
                                    var90 = (char)(((var151 | var86 << 2) & 65535) >> 0 | (((var152 | var87 << 7) & 49152) >> 14 | var86 << 2) << 16);
                                    var43.setCharAt(var24, (char)(var154 | var89 << 16));
                                    ++var24;
                                    break block24;
lbl80:
                                    // 1 sources

                                    var1 = -1859473798;
                                }
                            }
                            switch ((var1 - 1584815702 ^ 1460267689) + 1681584109 + 1738978507 - 1512502471 ^ 600195253) {
                                default: {
                                    var10000.kxe = var8.ql(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\ufd83\ufcff\ufd0b\ufd13");
                                    for (var10001 = 0; var10001 < 4; ++var10001) {
                                        var73 = var10002.charAt(var10001);
                                        var74 = (char)(((var73 & 65532) >> 2 | var73 << 14) - 15 + 147 + 76 ^ 96);
                                        var10002.setCharAt(var10001, (char)(((var73 & 65532) >> 2 | var73 << 14) - 15 + 147 + 76 ^ 96));
                                    }
                                    var18 = var10002.toString();
                                    var43 = new StringBuilder("\u9c7e\u9ffe\ua3fe\u9ffe");
                                    for (var36 = 0; var36 < 4; ++var36) {
                                        var115 = var43.charAt(var36);
                                        var159 = (var115 & 65024) >> 9;
                                        var116 = (var115 & 65024) >> 9 | var115 << 7;
                                        var160 = (((var115 & 65024) >> 9 | var115 << 7) & 65534) >> 1;
                                        var115 = (((var159 | var115 << 7) & 65534) >> 1 | ((var115 & 65024) >> 9 | var115 << 7) << 15) + 95;
                                        var159 = ((var160 | var116 << 15) + 95 & 65472) >> 6;
                                        var118 = ((var160 | var116 << 15) + 95 & 65472) >> 6 | var115 << 10;
                                        var162 = ((((var160 | var116 << 15) + 95 & 65472) >> 6 | var115 << 10) & 65408) >> 7;
                                        var119 = (char)(((var159 | var115 << 10) & 65408) >> 7 | (((var160 | var116 << 15) + 95 & 65472) >> 6 | var115 << 10) << 9);
                                        var43.setCharAt(var36, (char)(var162 | var118 << 9));
                                    }
                                    var8 = new StringSetting(var18, var43.toString());
                                    var24 = 0;
                                    var43 = new StringBuilder("\u019c\u819d\u219e\u81a6\u81a0\u619d\uc1a0\u01a0\u81a6\u619d\u419e\u81a6\u01a0\u819d\u219e\u81a6\u81a0\uc1a0\u619d\u819f\ua19f\u81a6\ue1a0\u219e\uc1a0\u41a0\u219e\uc1a0\u81a6\u81a5\ua1a8\u21a5\u41a8\u21a8\u21a8\ue1a8\u21a8\ua1a5\u41a5");
                                    break block22;
                                }
                                case -188863797: {
                                    var10000.eph = var8.ql(var10002.toString());
                                    Proxy.sle = this;
                                    this.eph.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$0(), ()Ljava/lang/Object;)((Proxy)this));
                                    this.addSettings(new Setting[]{this.kxe, this.mto, this.uhu, this.erd, this.eph});
                                    return;
                                }
                                case 949341523: {
                                    var10000.mto = var8.ql(var10002.toString());
                                    var10002 = new StringBuilder("\u3920\u3dc0\u3ca0\u3b40");
                                    for (var10001 = 0; var10001 < 4; ++var10001) {
                                        var61 = var10002.charAt(var10001);
                                        var64 = (char)(((((((var61 & 64512) >> 10 | var61 << 6) & 65504) >> 5 | ((var61 & 64512) >> 10 | var61 << 6) << 11) & 65472) >> 6 | ((((var61 & 64512) >> 10 | var61 << 6) & 65504) >> 5 | ((var61 & 64512) >> 10 | var61 << 6) << 11) << 10) - 163 - 210);
                                        var10002.setCharAt(var10001, (char)(((((((var61 & 64512) >> 10 | var61 << 6) & 65504) >> 5 | ((var61 & 64512) >> 10 | var61 << 6) << 11) & 65472) >> 6 | ((((var61 & 64512) >> 10 | var61 << 6) & 65504) >> 5 | ((var61 & 64512) >> 10 | var61 << 6) << 11) << 10) - 163 - 210));
                                    }
                                    var13 = new EnumSetting<SocksVersion>(var10002.toString(), SocksVersion.uz, SocksVersion.class);
                                    var43 = new StringBuilder("\u13b2\u14f2\u14c2\u1072\u13a2\u1362\u12a2\u1322\u13a2\u1072\u1572\u1592\u1562\u15b2\u1562\u14a2\u1562\u1532\u1072\u15d2\u14c2\u1592\u15a2\u1502\u1562\u1552\u1072\u15b2\u1562\u1072\u15c2\u15a2\u14c2\u1152");
                                    for (var30 = 0; var30 < 34; ++var30) {
                                        var108 = var43.charAt(var30) - 239 + 93;
                                        var157 = (var108 & 65024) >> 9;
                                        var109 = (var108 & 65024) >> 9 | var108 << 7;
                                        var158 = (((var108 & 65024) >> 9 | var108 << 7) & 63488) >> 11;
                                        var110 = (char)((((var157 | var108 << 7) & 63488) >> 11 | ((var108 & 65024) >> 9 | var108 << 7) << 5) - 222);
                                        var43.setCharAt(var30, (char)((var158 | var109 << 5) - 222));
                                    }
                                    this.uhu = var13.nx(var43.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder(">\u8047J\uc047\uc048KHJ");
                                    for (var10001 = 0; var10001 < 8; ++var10001) {
                                        var69 = var10002.charAt(var10001) - 51 + 23;
                                        var70 = (char)(((var69 & 49152) >> 14 | var69 << 2) ^ 62 ^ 227);
                                        var10002.setCharAt(var10001, (char)(((var69 & 49152) >> 14 | var69 << 2) ^ 62 ^ 227));
                                    }
                                    var8 = new StringSetting(var10002.toString(), "");
                                    var24 = 0;
                                    var43 = new StringBuilder("\u019c\u0124\u015c\u0120\u0130\u016c\u013c\u015c\u0268\u0150\u0134\u0120\u0268\u0128\u0120\u0134\u0108\u010c\u0268\u016c\u011c\u0118\u0148\u015c\u0130\u0118\u014c\u0164\u016c\u0118\u014c\u0134\u0130\u0268\u0248\u0134\u0128\u0118\u014c\u0134\u0130\u016c\u0138\u024c\u0230");
                                    break;
                                }
                                case 1932183412: {
                                    var10000.erd = var8.ql(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\ua080\ua091\ua0a3\ua0a3\ua0a7\ua09f\ua0a2\ua094");
                                    for (var10001 = 0; var10001 < 8; ++var10001) {
                                        var55 = var10002.charAt(var10001);
                                        var58 = (char)(((((((var55 & 64512) >> 10 | var55 << 6) & 65532) >> 2 | ((var55 & 64512) >> 10 | var55 << 6) << 14) + 134 & 65520) >> 4 | ((((var55 & 64512) >> 10 | var55 << 6) & 65532) >> 2 | ((var55 & 64512) >> 10 | var55 << 6) << 14) + 134 << 12) - 57);
                                        var10002.setCharAt(var10001, (char)(((((((var55 & 64512) >> 10 | var55 << 6) & 65532) >> 2 | ((var55 & 64512) >> 10 | var55 << 6) << 14) + 134 & 65520) >> 4 | ((((var55 & 64512) >> 10 | var55 << 6) & 65532) >> 2 | ((var55 & 64512) >> 10 | var55 << 6) << 14) + 134 << 12) - 57));
                                    }
                                    var8 = new StringSetting(var10002.toString(), "");
                                    var24 = 0;
                                    var43 = new StringBuilder("\u4f31\u6031\u7231\u7231\u7631\u6e31\u7131\u6331\u1f31\u6531\u6e31\u7131\u1f31\u6f31\u7131\u6e31\u7731\u7831\u1f31\u6031\u7431\u7331\u6731\u6431\u6d31\u7331\u6831\u6231\u6031\u7331\u6831\u6e31\u6d31\u1f31\u2731\u5231\u4e31\u4231\u4a31\u5231\u3431\u1f31\u6e31\u6d31\u6b31\u7831\u2b31\u1f31\u6e31\u6f31\u7331\u6831\u6e31\u6d31\u6031\u6b31\u2831\u2d31");
                                    break block24;
                                }
                            }
                        }
                        var1 = 696559999;
                        continue;
                    }
                    var1 = -377117096;
                    continue;
                }
                var1 = -1742097923;
            }
            break;
        }
    }

    public static Proxy wep() {
        return sle;
    }

    @Override
    public void onEnable() {
        if (this.kxe.kk().isBlank()) {
            this.toggle();
        }
    }

    private /* synthetic */ Object lambda$new$0() {
        return this.uhu.zke(SocksVersion.uz);
    }
}

