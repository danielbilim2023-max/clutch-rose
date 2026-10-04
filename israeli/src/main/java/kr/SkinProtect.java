/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParser
 *  net.minecraft.class_1011
 *  net.minecraft.class_1043
 *  net.minecraft.class_1044
 *  net.minecraft.class_12079$class_12080
 *  net.minecraft.class_12079$class_12081
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_7920
 *  net.minecraft.class_8685
 */
package kr;

import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.invoke.LambdaMetafactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;
import java.util.concurrent.CompletableFuture;
import kr.BooleanSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_12079;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

public class SkinProtect
extends Module {
    public StringSetting qc;
    public BooleanSetting lj;
    public BooleanSetting axc;
    public class_8685 qq;
    public String no;

    /*
     * Enabled aggressive block sorting
     */
    public SkinProtect() {
        super("", "", -1, ModuleCategory.MISC);
        int var10001;
        int var1 = -1239718806;
        StringBuilder var10002 = new StringBuilder("\u3a00\u0a00\u1600\u0c00\ua000\uc000\u0400\u0200\u7800\u1e00\u1a00\u7800");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            char var30 = var10002.charAt(var10001);
            char var31 = (char)((((var30 & 0xFE00) >> 9 | var30 << 7) ^ 0x5A ^ 0x2C ^ 0x2B) + 19);
            var10002.setCharAt(var10001, (char)((((var30 & 0xFE00) >> 9 | var30 << 7) ^ 0x5A ^ 0x2C ^ 0x2B) + 19));
        }
        String var5 = var10002.toString();
        StringBuilder var33 = new StringBuilder("\u04fb\u0577\u04d3\u058f\u056b\u0583\u053b\u03d7\u0597\u05a7\u04d3\u0533\u0583\u053f\u03d7\u053b\u059b\u0573\u058f\u053b\u03d7\u0547\u058b\u03d7\u04d3\u03d7\u053b\u0597\u0583\u057b\u0573\u056f\u0573\u0583\u0587\u03d7\u0597\u05a7\u04d3\u0533\u0583\u053f\u046b\u053b\u03d7\u053b\u059b\u0573\u058f");
        for (int var16 = 0; var16 < 49; ++var16) {
            int var62 = var33.charAt(var16) + 85;
            int var10006 = (var62 & 0xFFFC) >> 2;
            int var63 = ((var62 & 0xFFFC) >> 2 | var62 << 14) ^ 0x15;
            int var116 = ((((var62 & 0xFFFC) >> 2 | var62 << 14) ^ 0x15) & 0) >> 16;
            char var64 = (char)(((((var10006 | var62 << 14) ^ 0x15) & 0) >> 16 | (((var62 & 0xFFFC) >> 2 | var62 << 14) ^ 0x15) << 0) - 254);
            var33.setCharAt(var16, (char)((var116 | var63 << 0) - 254));
        }
        this.name = var5;
        this.description = var33.toString();
        var10002 = new StringBuilder("\u54c0\u7cc0\u7ec0\u7bc0\u29c0\u58c0\u70c0\u7bc0\u62c0\u77c0");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            char var36 = var10002.charAt(var10001);
            char var39 = (char)(((((((var36 & 0xFF80) >> 7 | var36 << 9) & 0xE000) >> 13 | ((var36 & 0xFF80) >> 7 | var36 << 9) << 3) ^ 0xE5) - 121 & 0xFFF0) >> 4 | (((((var36 & 0xFF80) >> 7 | var36 << 9) & 0xE000) >> 13 | ((var36 & 0xFF80) >> 7 | var36 << 9) << 3) ^ 0xE5) - 121 << 12);
            var10002.setCharAt(var10001, (char)(((((((var36 & 0xFF80) >> 7 | var36 << 9) & 0xE000) >> 13 | ((var36 & 0xFF80) >> 7 | var36 << 9) << 3) ^ 0xE5) - 121 & 0xFFF0) >> 4 | (((((var36 & 0xFF80) >> 7 | var36 << 9) & 0xE000) >> 13 | ((var36 & 0xFF80) >> 7 | var36 << 9) << 3) ^ 0xE5) - 121 << 12));
        }
        String var8 = var10002.toString();
        var33 = new StringBuilder("\u0801\u4601\u7401\u4201\u7a01\u4001\u4e01");
        for (int var20 = 0; var20 < 7; ++var20) {
            char var70 = var33.charAt(var20);
            int var117 = (var70 & 0xFE00) >> 9;
            int var71 = (((var70 & 0xFE00) >> 9 | var70 << 7) ^ 0x88 ^ 4) + 67;
            int var118 = ((((var70 & 0xFE00) >> 9 | var70 << 7) ^ 0x88 ^ 4) + 67 & 0xFFFF) >> 0;
            var70 = (char)((((var117 | var70 << 7) ^ 0x88 ^ 4) + 67 & 0xFFFF) >> 0 | (((var70 & 0xFE00) >> 9 | var70 << 7) ^ 0x88 ^ 4) + 67 << 16);
            var33.setCharAt(var20, (char)(var118 | var71 << 16));
        }
        StringSetting var9 = new StringSetting(var8, var33.toString());
        var33 = new StringBuilder("\u0c9b\u0cbd\u0cab\u0cbe\u0cb2\u0caf\u0cb3\u0cab\u0c60\u0cb1\u0caa\u0c60\u0cbc\u0ca8\u0cab\u0c60\u0cb0\u0cb4\u0caf\u0c87\u0cab\u0cbe\u0c60\u0cb9\u0ca8\u0cb1\u0cbd\u0cab\u0c60\u0cbd\u0cb5\u0cb7\u0cb2\u0c60\u0cbc\u0cb1\u0c60\u0cbb\u0cbd\u0cab");
        for (int var22 = 0; var22 < 40; ++var22) {
            int var75 = (var33.charAt(var22) ^ 0x27) - 199;
            int var119 = (var75 & 0xFFF0) >> 4;
            int var76 = ((var75 & 0xFFF0) >> 4 | var75 << 12) ^ 0xBA;
            int var120 = ((((var75 & 0xFFF0) >> 4 | var75 << 12) ^ 0xBA) & 0xF000) >> 12;
            char var77 = (char)((((var119 | var75 << 12) ^ 0xBA) & 0xF000) >> 12 | (((var75 & 0xFFF0) >> 4 | var75 << 12) ^ 0xBA) << 4);
            var33.setCharAt(var22, (char)(var120 | var76 << 4));
        }
        this.qc = var9.ql(var33.toString());
        SkinProtect var10000 = this;
        var10002 = new StringBuilder("\u00fc\u00aa\u00b8\u00a6\u00b4\u00b0:\u00e4\u0094\u00a6:\u00dc\u00ac\u00a8\u00a6");
        for (var10001 = 0; var10001 < 15; ++var10001) {
            char var46 = var10002.charAt(var10001);
            int var105 = (var46 & 0xFC00) >> 10;
            int var47 = (var46 & 0xFC00) >> 10 | var46 << 6;
            int var106 = (((var46 & 0xFC00) >> 10 | var46 << 6) & 0xFFC0) >> 6;
            int var48 = ((var105 | var46 << 6) & 0xFFC0) >> 6 | ((var46 & 0xFC00) >> 10 | var46 << 6) << 10;
            var105 = ((var106 | var47 << 10) & 0xFFE0) >> 5;
            int var49 = ((var106 | var47 << 10) & 0xFFE0) >> 5 | var48 << 11;
            int var108 = ((((var106 | var47 << 10) & 0xFFE0) >> 5 | var48 << 11) & 0xF000) >> 12;
            char var50 = (char)((((var105 | var48 << 11) & 0xF000) >> 12 | (((var106 | var47 << 10) & 0xFFE0) >> 5 | var48 << 11) << 4) ^ 0x3D);
            var10002.setCharAt(var10001, (char)((var108 | var49 << 4) ^ 0x3D));
        }
        BooleanSetting var12 = new BooleanSetting(var10002.toString(), true);
        int var26 = 0;
        var33 = new StringBuilder("\u23c0\u2860\u2780\u2920\u2840\u2800\u29c0\u1f60\u2a80\u2940\u2a00\u29a0\u1f60\u2940\u2a40\u2920\u1f60\u29c0\u28c0\u2880\u2920");
        block12: while (true) {
            var1 = -1249064798;
            while (true) {
                block18: {
                    switch ((var1 + 1021249689 ^ 0x79C29280) + 96115127 + 1502137700 + 1440512327 + 773639323) {
                        case 27102029: {
                            var10002 = var33;
                            if (var26 < 28) {
                                char var91 = var33.charAt(var26);
                                char var94 = (char)(((((((var91 & 0xFC00) >> 10 | var91 << 6) & 0xFC00) >> 10 | ((var91 & 0xFC00) >> 10 | var91 << 6) << 6) - 228 ^ 0x50) & 0xFC00) >> 10 | (((((var91 & 0xFC00) >> 10 | var91 << 6) & 0xFC00) >> 10 | ((var91 & 0xFC00) >> 10 | var91 << 6) << 6) - 228 ^ 0x50) << 6);
                                var33.setCharAt(var26, (char)(((((((var91 & 0xFC00) >> 10 | var91 << 6) & 0xFC00) >> 10 | ((var91 & 0xFC00) >> 10 | var91 << 6) << 6) - 228 ^ 0x50) & 0xFC00) >> 10 | (((((var91 & 0xFC00) >> 10 | var91 << 6) & 0xFC00) >> 10 | ((var91 & 0xFC00) >> 10 | var91 << 6) << 6) - 228 ^ 0x50) << 6));
                                ++var26;
                                break block18;
                            } else {
                                var1 = 451868186;
                                break;
                            }
                        }
                        default: {
                            var10002 = var33;
                            if (var26 < 21) {
                                char var84 = var33.charAt(var26);
                                char var85 = (char)(((var84 & 0xFFE0) >> 5 | var84 << 11) + 84 - 23 - 218 - 62);
                                var33.setCharAt(var26, (char)(((var84 & 0xFFE0) >> 5 | var84 << 11) + 84 - 23 - 218 - 62));
                                ++var26;
                                continue block12;
                            }
                            var1 = 774112788;
                        }
                    }
                    switch (var1 + 2125100920 + 951756059 - 783078805 - 1891564486 - 511509699 ^ 0x257DF583) {
                        default: {
                            var10000.lj = var12.aud(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\ua174\ub3f4\ub074\ub6f4\ub374\ub274\u8ff4\ua774\ub9f4\ub3f4\ub274\ub8f4\ub974\u8ff4\ua974\ub574\ub474\ub6f4");
                            for (var10001 = 0; var10001 < 18; ++var10001) {
                                char var56 = var10002.charAt(var10001);
                                char var59 = (char)((((((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 & 0xF800) >> 11 | ((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 << 5) & 0xC000) >> 14 | ((((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 & 0xF800) >> 11 | ((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 << 5) << 2);
                                var10002.setCharAt(var10001, (char)((((((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 & 0xF800) >> 11 | ((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 << 5) & 0xC000) >> 14 | ((((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 & 0xF800) >> 11 | ((var56 & 0xC000) >> 14 | var56 << 2) + 236 - 190 << 5) << 2));
                            }
                            var12 = new BooleanSetting(var10002.toString(), true);
                            var26 = 0;
                            var33 = new StringBuilder("\ud350\u135a\u5358\u935b\ud359\u5359\ud35c\u1348\ud35b\u135d\u135a\u5359\u935c\u1348\u135c\u135b\u5358\u535e\u5359\u935c\ud35c\ud349\u1348\ud35c\ud35a\u535a\u935b\ud35c");
                            break;
                        }
                        case 823576844: {
                            var10000.axc = var12.aud(var10002.toString());
                            this.qq = null;
                            this.no = "";
                            this.addSettings(this.qc, this.lj, this.axc);
                            return;
                        }
                    }
                }
                var1 = 717440055;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.eb();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.qq = null;
        this.no = "";
    }

    public void eb() {
        int var2 = -1461408467;
        String var1 = this.qc.kk();
        var2 = var1 != null && !var1.isEmpty() ? -29075640 : -179589831;
        while (true) {
            switch (((var2 ^ 0x5FCCB252) + 506864274 ^ 0x551A0267) + 365364888 + 273253016 - 132370025) {
                case -1143734687: {
                    return;
                }
                default: {
                    this.no = var1;
                    this.qq = null;
                    CompletableFuture.runAsync(() -> this.lambda$eb$0(var1));
                    return;
                }
                case 147964050: 
            }
            if (var1.equals(this.no) && this.qq != null) {
                return;
            }
            var2 = -1972575913;
        }
    }

    public class_8685 ty() {
        String var1 = this.qc.kk();
        if (!var1.equals(this.no)) {
            this.eb();
        }
        return this.qq;
    }

    public boolean ml() {
        return this.lj.ax();
    }

    public boolean rw() {
        return this.axc.ax();
    }

    public static class_1011 eo(class_1011 var0) {
        boolean var11;
        int var7 = 1675516445;
        int var1 = var0.method_4323();
        int var2 = var0.method_4307();
        var7 = var2 != 64 || var1 != 32 && var1 != 64 ? -1152500224 : -2044913595;
        block7: while (true) {
            switch (((var7 ^ 0x60D7B12) - 1253898843 - 1585673448 ^ 0x5CE717BA) - 1070060698 ^ 0x59CCA3AF) {
                case -139529268: {
                    var11 = false;
                    break block7;
                }
                default: {
                    if (var1 != 32) {
                        var7 = 1510005144;
                        continue block7;
                    }
                    var11 = true;
                    break block7;
                }
                case 1355894388: {
                    var0.close();
                    int var6 = var1;
                    int var5 = var2;
                    StringBuilder var10000 = new StringBuilder();
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("Unexpected skin size (width=");
                    StringBuilder var10 = var10000.append("Unexpected skin size (width=").append(var5);
                    var10001 = false;
                    var10002 = new StringBuilder(", height=");
                    throw new IllegalStateException(var10.append(", height=").append(var6).append(")").toString());
                }
            }
            break;
        }
        boolean var3 = var11;
        if (var3) {
            class_1011 var4 = new class_1011(64, 64, true);
            var4.method_4317(var0);
            var0.close();
            var0 = var4;
            var0.method_4326(0, 32, 64, 32, 0);
            var0.method_4304(4, 16, 16, 32, 4, 4, true, false);
            var0.method_4304(8, 16, 16, 32, 4, 4, true, false);
            var0.method_4304(0, 20, 24, 32, 4, 12, true, false);
            var0.method_4304(4, 20, 16, 32, 4, 12, true, false);
            var0.method_4304(8, 20, 8, 32, 4, 12, true, false);
            var0.method_4304(12, 20, 16, 32, 4, 12, true, false);
            var0.method_4304(44, 16, -8, 32, 4, 4, true, false);
            var0.method_4304(48, 16, -8, 32, 4, 4, true, false);
            var0.method_4304(40, 20, 0, 32, 4, 12, true, false);
            var0.method_4304(44, 20, -8, 32, 4, 12, true, false);
            var0.method_4304(48, 20, -16, 32, 4, 12, true, false);
            var0.method_4304(52, 20, -8, 32, 4, 12, true, false);
        }
        var7 = -1150190567;
        while (true) {
            switch ((var7 - 797166850 - 1503930449 ^ 0x29ADB976 ^ 0x34497CB6) + 459229888 ^ 0x2D35F2B2) {
                default: {
                    SkinProtect.bv(var0, 0, 16, 64, 32);
                    SkinProtect.bv(var0, 16, 48, 48, 64);
                    return var0;
                }
                case 1715044212: 
            }
            SkinProtect.bv(var0, 0, 0, 32, 16);
            if (var3) {
                SkinProtect.ci(var0, 32, 0, 64, 32);
            }
            var7 = 1064436312;
        }
    }

    public static void bv(class_1011 var0, int var1, int var2, int var3, int var4) {
        int var7 = -1990944490;
        int var5 = var1;
        block6: while (true) {
            var7 = -1214716520;
            block7: while (true) {
                switch (var7 - 1003092297 + 1686420241 ^ 0x33204C31 ^ 0x5C55578C ^ 0x5DF744DA ^ 0x33620709) {
                    default: {
                        if (var5 < var3) {
                            int var6 = var2;
                            block8: while (true) {
                                var7 = 239952384;
                                while (true) {
                                    switch ((var7 ^ 0x6E88A916 ^ 0x26F0DB27) - 97711439 + 1058175872 - 221563215 - 1458948019) {
                                        case -1043605400: {
                                            ++var5;
                                            continue block6;
                                        }
                                    }
                                    if (var6 < var4) {
                                        var0.method_61941(var5, var6, var0.method_61940(var5, var6) | 0xFF000000);
                                        ++var6;
                                        continue block8;
                                    }
                                    var7 = -1529966328;
                                }
                                break;
                            }
                        }
                        var7 = -443091403;
                        continue block7;
                    }
                    case 263319443: 
                }
                break;
            }
            break;
        }
    }

    public static void ci(class_1011 var0, int var1, int var2, int var3, int var4) {
        int var8 = -1389808253;
        int var5 = var1;
        block10: while (true) {
            var8 = -585769728;
            block11: while (true) {
                block18: {
                    int var6;
                    switch (var8 - 1940125504 - 338569470 - 940459428 - 1250215839 - 835487147 + 286050189) {
                        case -1589137912: {
                            return;
                        }
                        case -1309609631: {
                            if (var5 >= var3) {
                                var8 = -406796246;
                                continue block11;
                            }
                            var6 = var2;
                            var8 = -1995857663;
                            break;
                        }
                        case -1130636149: {
                            var5 = var1;
                            break block18;
                        }
                        default: {
                            if (var5 >= var3) {
                                var8 = -865298009;
                                continue block11;
                            }
                            var6 = var2;
                            var8 = -1844563512;
                        }
                    }
                    block12: while (true) {
                        switch ((var8 - 1406856494 ^ 0x9D12BC5) + 39032477 - 1355841686 + 929089541 - 63136585) {
                            case 190887939: {
                                ++var5;
                                continue block10;
                            }
                            default: {
                                if (var6 < var4) {
                                    var0.method_61941(var5, var6, var0.method_61940(var5, var6) & 0xFFFFFF);
                                    ++var6;
                                    var8 = -1844563512;
                                    continue block12;
                                }
                                var8 = -1572531775;
                                continue block12;
                            }
                            case 572527321: {
                                if (var6 < var4) {
                                    int var7 = var0.method_61940(var5, var6) >>> 24 & 0xFF;
                                    if (var7 < 128) {
                                        return;
                                    }
                                    ++var6;
                                    var8 = -1995857663;
                                    continue block12;
                                }
                                var8 = -2090073165;
                                continue block12;
                            }
                            case 752585241: 
                        }
                        break;
                    }
                    ++var5;
                }
                var8 = 1991461445;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$eb$0(String var1) {
        block160: {
            block159: {
                block154: {
                    block153: {
                        var28 = 492405326;
                        try {
                            var2x = HttpClient.newHttpClient();
                            var10000 = HttpRequest.newBuilder();
                            var25 = var1;
                            var10001 = new StringBuilder();
                            var10003 = new StringBuilder("\uf1e6\u71e4\u71e4\uf1e7\u51e4\u31ed\ud1ef\ud1ef\u11e6\uf1e7\u11e7\ub1ef\u91e7\ud1e7\u31e7\u11e6\ub1e7\ud1e6\ub1ef\u51e6\ud1e7\u91e7\ud1ef\u91e4\u51e4\u91e6\u31e4\u51e4\ud1ef\uf1e7\u31e4\ud1e7\ub1e6\u11e7\u71e7\u91e6\u51e4\ud1ef\u91e7\u11e7\ub1e7\u91e6\u51e6\u31e4\u11e6\ub1e6\u71e4\ud1ef");
                            for (var10002 = 0; var10002 < 48; ++var10002) {
                                var243 = var10003.charAt(var10002) ^ 234;
                                var246 = (char)((((((var243 & 65534) >> 1 | var243 << 15) & 65504) >> 5 | ((var243 & 65534) >> 1 | var243 << 15) << 11) + 60 & 65408) >> 7 | ((((var243 & 65534) >> 1 | var243 << 15) & 65504) >> 5 | ((var243 & 65534) >> 1 | var243 << 15) << 11) + 60 << 9);
                                var10003.setCharAt(var10002, (char)((((((var243 & 65534) >> 1 | var243 << 15) & 65504) >> 5 | ((var243 & 65534) >> 1 | var243 << 15) << 11) + 60 & 65408) >> 7 | ((((var243 & 65534) >> 1 | var243 << 15) & 65504) >> 5 | ((var243 & 65534) >> 1 | var243 << 15) << 11) + 60 << 9));
                            }
                            var3x = var10000.uri(URI.create(var10001.append(var10003.toString()).append(var25).toString())).GET().build();
                            var4 = var2x.send(var3x, HttpResponse.BodyHandlers.ofString());
                            if (var4.statusCode() == 200) break block153;
                            break block154;
                        }
                        catch (Exception var69) {
                            var69.printStackTrace();
                            return;
                        }
                    }
                    try {
                        var28 = 316126317;
                    }
                    catch (Exception var56) {
                        var56.printStackTrace();
                        return;
                    }
                }
                var28 = -1207157660;
                switch ((var28 ^ 1271473049 ^ 806431020 ^ 963323832) - 1241321754 - 1312134444 ^ 356810468) {
                    default: {
                        try {
                            var5 = JsonParser.parseString((String)var4.body()).getAsJsonObject();
                            var127 = new StringBuilder("\uf0cf\ua0cf");
                            for (var102 = 0; var102 < 2; ++var102) {
                                var171 = var127.charAt(var102) + 70 - 224 - 56;
                                var172 = (char)(((var171 & 61440) >> 12 | var171 << 4) + 139);
                                var127.setCharAt(var102, (char)(((var171 & 61440) >> 12 | var171 << 4) + 139));
                            }
                            var6 = var5.get(var127.toString()).getAsString();
                            var88 = HttpRequest.newBuilder();
                            var26 = var6;
                            var104 = new StringBuilder();
                            var174 = new StringBuilder("\u03cb\u031b\u031b\u02eb\u031f\u0243\u01ef\u01ef\u031f\u03d7\u031f\u031f\u03c7\u02ef\u02f3\u031f\u03d7\u0323\u0313\u03d7\u0323\u01f3\u02f7\u02ef\u0303\u03a7\u02f3\u03cf\u01f3\u03df\u02ef\u02f7\u01ef\u031f\u03d7\u031f\u031f\u03c7\u02ef\u02f3\u01ef\u02f7\u03c7\u02f3\u03d7\u03df\u0323\u03a7\u03d3\u031b\u01ef\u02eb\u0323\u02ef\u03d3\u03c7\u02fb\u03d7\u01ef");
                            for (var129 = 0; var129 < 59; ++var129) {
                                var250 = var174.charAt(var129) - 231;
                                var251 = (char)((((var250 & 65532) >> 2 | var250 << 14) ^ 39) - 75 + 21);
                                var174.setCharAt(var129, (char)((((var250 & 65532) >> 2 | var250 << 14) ^ 39) - 75 + 21));
                            }
                            var7 = var88.uri(URI.create(var104.append(var174.toString()).append(var26).toString())).GET().build();
                            var8 = var2x.send(var7, HttpResponse.BodyHandlers.ofString());
                            if (var8.statusCode() == 200) ** GOTO lbl56
                            ** GOTO lbl62
                        }
                        catch (Exception var68) {
                            var68.printStackTrace();
                            return;
                        }
lbl56:
                        // 1 sources

                        try {
                            var28 = -1389303805;
                        }
                        catch (Exception var55) {
                            var55.printStackTrace();
                            return;
                        }
lbl62:
                        // 1 sources

                        var28 = 2041159053;
                        switch (((var28 ^ 367772029 ^ 791714194) - 9059978 - 2017630484 ^ 1915288997) + 837690681) {
                            default: {
                                try {
                                    var89 = var9 = JsonParser.parseString((String)var8.body()).getAsJsonObject();
                                    var105 = 0;
                                    var131 = new StringBuilder("\ud75e\uc75e\u1f5e\ud75e\u6f5e\uc75e\uf75e\u0f5e\u6f5e\ubf5e");
                                    ** break;
                                }
                                catch (Exception var54) {
                                    var54.printStackTrace();
                                    return;
                                }
                            }
                            case -361024102: 
                        }
                        return;
                    }
                    case 2009601479: 
                }
                return;
lbl77:
                // 1 sources

                block131: while (true) {
                    try {
                        var28 = -1281912529;
                    }
                    catch (Exception var53) {
                        var53.printStackTrace();
                        return;
                    }
                    while (true) {
                        block155: {
                            switch ((var28 + 1107842801 - 1643958464 ^ 455490861) + 1915357640 - 1737895076 ^ 1057279920) {
                                default: {
                                    try {
                                        var106 = var131;
                                        if (var105 < 10) {
                                            var238 = var131.charAt(var105) + 168;
                                            var241 = (char)(((((((var238 & 61440) >> 12 | var238 << 4) & 32768) >> 15 | ((var238 & 61440) >> 12 | var238 << 4) << 1) ^ 171) & 0) >> 16 | (((((var238 & 61440) >> 12 | var238 << 4) & 32768) >> 15 | ((var238 & 61440) >> 12 | var238 << 4) << 1) ^ 171) << 0);
                                            var131.setCharAt(var105, (char)(((((((var238 & 61440) >> 12 | var238 << 4) & 32768) >> 15 | ((var238 & 61440) >> 12 | var238 << 4) << 1) ^ 171) & 0) >> 16 | (((((var238 & 61440) >> 12 | var238 << 4) & 32768) >> 15 | ((var238 & 61440) >> 12 | var238 << 4) << 1) ^ 171) << 0));
                                            ++var105;
                                            continue block131;
                                        }
                                        var28 = -487551700;
                                        break;
                                    }
                                    catch (Exception var65) {
                                        var65.printStackTrace();
                                        return;
                                    }
                                }
                                case -862098984: {
                                    try {
                                        var106 = var131;
                                        if (var105 < 10) {
                                            var177 = var131.charAt(var105);
                                            var182 = (char)((((((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) & 32768) >> 15 | ((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) << 1) & 65504) >> 5 | ((((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) & 32768) >> 15 | ((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) << 1) << 11);
                                            var131.setCharAt(var105, (char)((((((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) & 32768) >> 15 | ((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) << 1) & 65504) >> 5 | ((((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) & 32768) >> 15 | ((((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) & 32768) >> 15 | ((((var177 & 65532) >> 2 | var177 << 14) & 65532) >> 2 | ((var177 & 65532) >> 2 | var177 << 14) << 14) << 1) << 1) << 11));
                                            ++var105;
                                            break block155;
                                        }
                                        var28 = -1502429319;
                                        break;
                                    }
                                    catch (Exception var66) {
                                        var66.printStackTrace();
                                        return;
                                    }
                                }
                            }
                            block50 : switch ((var28 + 77313769 ^ 82561243) - 146909588 + 1260598806 - 749633079 - 396647405) {
                                case -1376489193: {
                                    try {
                                        var10 = var89.getAsJsonArray(var106.toString());
                                        var11 = null;
                                        for (var12 = 0; var12 < var10.size(); ++var12) {
                                            var13 = var10.get(var12).getAsJsonObject();
                                            var107 = new StringBuilder("\uda5f\ud2df\udc5f\uda5f\udadf\ud95f\ud2df\ud9df");
                                            for (var90 = 0; var90 < 8; ++var90) {
                                                var135 = var107.charAt(var90);
                                                var138 = (char)(((((((var135 & 65534) >> 1 | var135 << 15) & 65520) >> 4 | ((var135 & 65534) >> 1 | var135 << 15) << 12) + 189 & 65532) >> 2 | ((((var135 & 65534) >> 1 | var135 << 15) & 65520) >> 4 | ((var135 & 65534) >> 1 | var135 << 15) << 12) + 189 << 14) + 145);
                                                var107.setCharAt(var90, (char)(((((((var135 & 65534) >> 1 | var135 << 15) & 65520) >> 4 | ((var135 & 65534) >> 1 | var135 << 15) << 12) + 189 & 65532) >> 2 | ((((var135 & 65534) >> 1 | var135 << 15) & 65520) >> 4 | ((var135 & 65534) >> 1 | var135 << 15) << 12) + 189 << 14) + 145));
                                            }
                                            var92 = var107.toString();
                                            var188 = new StringBuilder("\u1f8b\u058b\u1d8b\u0d8b");
                                            for (var140 = 0; var140 < 4; ++var140) {
                                                var262 = (var188.charAt(var140) ^ 62) - 243 ^ 195;
                                                var263 = (char)(((var262 & 65024) >> 9 | var262 << 7) - 33);
                                                var188.setCharAt(var140, (char)(((var262 & 65024) >> 9 | var262 << 7) - 33));
                                            }
                                            if (!var92.equals(var13.get(var188.toString()).getAsString())) continue;
                                            var105 = 0;
                                            var131 = new StringBuilder("value");
                                            var11 = var13.get("value").getAsString();
                                            break;
                                        }
                                        var28 = -1049000588;
                                        break block131;
                                    }
                                    catch (Exception var64) {
                                        var64.printStackTrace();
                                        return;
                                    }
                                }
                                default: {
                                    try {
                                        if (var89.has(var106.toString())) ** GOTO lbl151
                                        ** GOTO lbl157
                                    }
                                    catch (Exception var67) {
                                        var67.printStackTrace();
                                        return;
                                    }
lbl151:
                                    // 1 sources

                                    try {
                                        var28 = -895216129;
                                    }
                                    catch (Exception var52) {
                                        var52.printStackTrace();
                                        return;
                                    }
lbl157:
                                    // 1 sources

                                    var28 = 1080101312;
                                    switch ((var28 + 999204276 ^ 378078328 ^ 584859267) + 345210004 - 397916654 - 138500071) {
                                        default: {
                                            try {
                                                var89 = var9;
                                                var105 = 0;
                                                var131 = new StringBuilder("\u3800\u3900\u3780\u3800\u3280\u3900\u3a00\u3480\u3280\u3980");
                                                break block50;
                                            }
                                            catch (Exception var51) {
                                                var51.printStackTrace();
                                                return;
                                            }
                                        }
                                        case 1146421326: 
                                    }
                                    return;
                                }
                            }
                        }
                        try {
                            var28 = 303590968;
                        }
                        catch (Exception var50) {
                            var50.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                block136: while (true) {
                    switch ((var28 - 1446559047 - 689876477 - 1377967391 - 106316463 ^ 107764920) + 799972293) {
                        default: {
                            try {
                                var70 = new String(Base64.getDecoder().decode(var11));
                                var89 = var71 = JsonParser.parseString((String)var70).getAsJsonObject();
                                var105 = 0;
                                var131 = new StringBuilder("\ue7f9\u27f6\ue7fa\ue7f9\u27fa\u67f9\u27f6\ua7f9");
                                break block136;
                            }
                            catch (Exception var48) {
                                var48.printStackTrace();
                                return;
                            }
                        }
                        case -187632945: {
                            return;
                        }
                        case 527729311: {
                            try {
                                if (var11 != null) ** GOTO lbl199
                                ** GOTO lbl205
                            }
                            catch (Exception var63) {
                                var63.printStackTrace();
                                return;
                            }
lbl199:
                            // 1 sources

                            try {
                                var28 = 1484901822;
                                continue block136;
                            }
                            catch (Exception var49) {
                                var49.printStackTrace();
                                return;
                            }
lbl205:
                            // 1 sources

                            var28 = -1692543292;
                            continue block136;
                        }
                    }
                    break;
                }
                block137: while (true) {
                    try {
                        var28 = 802644241;
                    }
                    catch (Exception var47) {
                        var47.printStackTrace();
                        return;
                    }
                    while (true) {
                        block156: {
                            switch (var28 - 591729958 + 2133282072 - 1028312634 - 1180596937 ^ 922500449 ^ 836187343) {
                                default: {
                                    try {
                                        var112 = var131;
                                        if (var105 < 8) {
                                            var233 = var131.charAt(var105);
                                            var236 = (char)(((((((var233 & 65408) >> 7 | var233 << 9) & 0) >> 16 | ((var233 & 65408) >> 7 | var233 << 9) << 0) - 208 & 65408) >> 7 | ((((var233 & 65408) >> 7 | var233 << 9) & 0) >> 16 | ((var233 & 65408) >> 7 | var233 << 9) << 0) - 208 << 9) + 143);
                                            var131.setCharAt(var105, (char)(((((((var233 & 65408) >> 7 | var233 << 9) & 0) >> 16 | ((var233 & 65408) >> 7 | var233 << 9) << 0) - 208 & 65408) >> 7 | ((((var233 & 65408) >> 7 | var233 << 9) & 0) >> 16 | ((var233 & 65408) >> 7 | var233 << 9) << 0) - 208 << 9) + 143));
                                            ++var105;
                                            continue block137;
                                        }
                                        var28 = 1668805728;
                                        break;
                                    }
                                    catch (Exception var60) {
                                        var60.printStackTrace();
                                        return;
                                    }
                                }
                                case 1226606685: {
                                    try {
                                        var112 = var131;
                                        if (var105 < 8) {
                                            var196 = var131.charAt(var105) ^ 2;
                                            var199 = (char)(((((((var196 & 49152) >> 14 | var196 << 2) & 57344) >> 13 | ((var196 & 49152) >> 14 | var196 << 2) << 3) & 65504) >> 5 | ((((var196 & 49152) >> 14 | var196 << 2) & 57344) >> 13 | ((var196 & 49152) >> 14 | var196 << 2) << 3) << 11) ^ 207);
                                            var131.setCharAt(var105, (char)(((((((var196 & 49152) >> 14 | var196 << 2) & 57344) >> 13 | ((var196 & 49152) >> 14 | var196 << 2) << 3) & 65504) >> 5 | ((((var196 & 49152) >> 14 | var196 << 2) & 57344) >> 13 | ((var196 & 49152) >> 14 | var196 << 2) << 3) << 11) ^ 207));
                                            ++var105;
                                            break block156;
                                        }
                                        var28 = -923063604;
                                        break;
                                    }
                                    catch (Exception var61) {
                                        var61.printStackTrace();
                                        return;
                                    }
                                }
                            }
                            switch ((var28 + 1355558777 ^ 2047791957) + 663310042 - 1960350200 ^ 612633718 ^ 767413408) {
                                default: {
                                    try {
                                        if (var89.has(var112.toString())) ** GOTO lbl252
                                        ** GOTO lbl258
                                    }
                                    catch (Exception var62) {
                                        var62.printStackTrace();
                                        return;
                                    }
lbl252:
                                    // 1 sources

                                    try {
                                        var28 = -575628580;
                                    }
                                    catch (Exception var46) {
                                        var46.printStackTrace();
                                        return;
                                    }
lbl258:
                                    // 1 sources

                                    var28 = 1816507851;
                                    switch (((var28 ^ 1155448314 ^ 467098438) - 2021413986 ^ 1009536496) + 1507462963 - 550744632) {
                                        default: {
                                            return;
                                        }
                                        case 1863829257: 
                                    }
                                    try {
                                        var89 = var71;
                                        var105 = 0;
                                        var131 = new StringBuilder("\u00b9\u00a8\u00b5\u00b9\u00b8\u00bf\u00a8\u00be");
                                        break;
                                    }
                                    catch (Exception var45) {
                                        var45.printStackTrace();
                                        return;
                                    }
                                }
                                case 524518692: {
                                    try {
                                        var89 = var14 = var89.getAsJsonObject(var112.toString());
                                        var105 = 0;
                                        var131 = new StringBuilder("\ufdbe\ufdae\ufdea\ufdb8");
                                        break block137;
                                    }
                                    catch (Exception var43) {
                                        var43.printStackTrace();
                                        return;
                                    }
                                }
                            }
                        }
                        try {
                            var28 = 1979618052;
                        }
                        catch (Exception var44) {
                            var44.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                block139: while (true) {
                    try {
                        var28 = -1171034758;
                    }
                    catch (Exception var42) {
                        var42.printStackTrace();
                        return;
                    }
                    while (true) {
                        block157: {
                            switch ((var28 - 585765822 ^ 1209192037 ^ 2140005471) + 409125516 ^ 1799295589 ^ 1572578227) {
                                case -1883404348: {
                                    try {
                                        var114 = var131;
                                        if (var105 < 4) {
                                            var230 = (var131.charAt(var105) + 147 ^ 99) + 141;
                                            var231 = (char)(((var230 & 65534) >> 1 | var230 << 15) + 244);
                                            var131.setCharAt(var105, (char)(((var230 & 65534) >> 1 | var230 << 15) + 244));
                                            ++var105;
                                            continue block139;
                                        }
                                        var28 = -245942249;
                                        break;
                                    }
                                    catch (Exception var57) {
                                        var57.printStackTrace();
                                        return;
                                    }
                                }
                                default: {
                                    try {
                                        var114 = var131;
                                        if (var105 < 4) {
                                            var131.setCharAt(var105, (char)((var131.charAt(var105) + 69 - 181 + 239 ^ 79) - 104));
                                            ++var105;
                                            break block157;
                                        }
                                        var28 = 999837640;
                                        break;
                                    }
                                    catch (Exception var58) {
                                        var58.printStackTrace();
                                        return;
                                    }
                                }
                            }
                            block69 : switch ((var28 - 334481357 + 1021607920 + 636655286 + 1605396457 ^ 174846936) - 1796065601) {
                                default: {
                                    try {
                                        if (var89.has(var114.toString())) ** GOTO lbl331
                                        ** GOTO lbl337
                                    }
                                    catch (Exception var59) {
                                        var59.printStackTrace();
                                        return;
                                    }
lbl331:
                                    // 1 sources

                                    try {
                                        var28 = 327565531;
                                    }
                                    catch (Exception var41) {
                                        var41.printStackTrace();
                                        return;
                                    }
lbl337:
                                    // 1 sources

                                    var28 = 1858379162;
                                    switch ((var28 ^ 1788692031) + 1057280038 - 786093122 + 829391558 - 439225241 ^ 657094108) {
                                        case -2018767831: {
                                            try {
                                                var89 = var14;
                                                var105 = 0;
                                                var131 = new StringBuilder("u}\u007fz");
                                                break block69;
                                            }
                                            catch (Exception var40) {
                                                var40.printStackTrace();
                                                return;
                                            }
                                        }
                                    }
                                    return;
                                }
                                case 1968057361: {
                                    try {
                                        var15 = var89.getAsJsonObject(var114.toString());
                                        var131 = new StringBuilder("\u176a\u17da\u18fa");
                                        for (var105 = 0; var105 < 3; ++var105) {
                                            var206 = var131.charAt(var105) + 38;
                                            var307 = (var206 & 57344) >> 13;
                                            var207 = (var206 & 57344) >> 13 | var206 << 3;
                                            var308 = (((var206 & 57344) >> 13 | var206 << 3) & 65408) >> 7;
                                            var208 = (char)((((var307 | var206 << 3) & 65408) >> 7 | ((var206 & 57344) >> 13 | var206 << 3) << 9) - 249 ^ 245);
                                            var131.setCharAt(var105, (char)((var308 | var207 << 9) - 249 ^ 245));
                                        }
                                        var16 = var15.get(var131.toString()).getAsString();
                                        var17 = class_7920.field_41123;
                                        var89 = var15;
                                        var105 = 0;
                                        var131 = new StringBuilder("\u8017\u6017\u9c17\u5017\u5c17\u5017\u9c17\u5017");
                                        break block139;
                                    }
                                    catch (Exception var33) {
                                        var33.printStackTrace();
                                        return;
                                    }
                                }
                            }
                        }
                        try {
                            var28 = 1095482217;
                        }
                        catch (Exception var39) {
                            var39.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                block142: while (true) {
                    try {
                        var28 = 254447903;
                    }
                    catch (Exception var32) {
                        var32.printStackTrace();
                        return;
                    }
                    while (true) {
                        block158: {
                            switch (((var28 + 1020592062 ^ 53490266) + 568431016 ^ 207490051) + 388120868 - 1398980540) {
                                default: {
                                    try {
                                        var118 = var131;
                                        if (var105 < 8) {
                                            var226 = var131.charAt(var105) + 196;
                                            var313 = (var226 & 65504) >> 5;
                                            var227 = (var226 & 65504) >> 5 | var226 << 11;
                                            var314 = (((var226 & 65504) >> 5 | var226 << 11) & 0) >> 16;
                                            var228 = (char)(((((var313 | var226 << 11) & 0) >> 16 | ((var226 & 65504) >> 5 | var226 << 11) << 0) ^ 241) + 165);
                                            var131.setCharAt(var105, (char)(((var314 | var227 << 0) ^ 241) + 165));
                                            ++var105;
                                            break block158;
                                        }
                                        var28 = -1047923178;
                                        break;
                                    }
                                    catch (Exception var38) {
                                        var38.printStackTrace();
                                        return;
                                    }
                                }
                                case 716093844: {
                                    try {
                                        var118 = var131;
                                        if (var105 < 8) {
                                            var211 = var131.charAt(var105) - 19;
                                            var212 = (char)(((var211 & 64512) >> 10 | var211 << 6) - 128 - 195 + 144);
                                            var131.setCharAt(var105, (char)(((var211 & 64512) >> 10 | var211 << 6) - 128 - 195 + 144));
                                            ++var105;
                                            continue block142;
                                        }
                                        var28 = -359407947;
                                        break;
                                    }
                                    catch (Exception var36) {
                                        var36.printStackTrace();
                                        return;
                                    }
                                }
                            }
                            switch ((var28 ^ 1744633499 ^ 1035154069 ^ 610179119) - 1495348312 - 333740985 + 974048920) {
                                case -1935556418: {
                                    try {
                                        var18 = var89.getAsJsonObject(var118.toString());
                                        var131 = new StringBuilder("\ubb29\udb29\u2b29\u3b29\uab29");
                                        for (var105 = 0; var105 < 5; ++var105) {
                                            var216 = var131.charAt(var105);
                                            var310 = (var216 & 65504) >> 5;
                                            var217 = ((var216 & 65504) >> 5 | var216 << 11) + 233 - 66;
                                            var311 = (((var216 & 65504) >> 5 | var216 << 11) + 233 - 66 & 65408) >> 7;
                                            var216 = (char)((((var310 | var216 << 11) + 233 - 66 & 65408) >> 7 | ((var216 & 65504) >> 5 | var216 << 11) + 233 - 66 << 9) - 48);
                                            var131.setCharAt(var105, (char)((var311 | var217 << 9) - 48));
                                        }
                                        if (!var18.has(var131.toString())) break block142;
                                        var96 = false;
                                        var121 = new StringBuilder("slim");
                                        var98 = "slim";
                                        var161 = false;
                                        var221 = new StringBuilder("model");
                                        if (!var98.equals(var18.get("model").getAsString())) break block142;
                                        var17 = class_7920.field_41122;
                                        break block142;
                                    }
                                    catch (Exception var35) {
                                        var35.printStackTrace();
                                        return;
                                    }
                                }
                                default: {
                                    try {
                                        if (!var89.has(var118.toString())) break block142;
                                        var89 = var15;
                                        var105 = 0;
                                        var131 = new StringBuilder("\ue67b\ue57b\ue71b\ue8fb\ue91b\ue8fb\ue71b\ue8fb");
                                        break;
                                    }
                                    catch (Exception var37) {
                                        var37.printStackTrace();
                                        return;
                                    }
                                }
                            }
                        }
                        try {
                            var28 = -289454746;
                        }
                        catch (Exception var34) {
                            var34.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                try {
                    var72 = HttpRequest.newBuilder().uri(URI.create(var16)).GET().build();
                    var19 = var2x.send(var72, HttpResponse.BodyHandlers.ofInputStream());
                    if (var19.statusCode() == 200) break block159;
                    break block160;
                }
                catch (Exception var31) {
                    var31.printStackTrace();
                    return;
                }
            }
            try {
                var28 = 1716870041;
            }
            catch (Exception var30) {
                var30.printStackTrace();
                return;
            }
        }
        var28 = 80090865;
        switch ((var28 ^ 218699330) + 1611494633 - 1911656941 - 495314260 + 486836368 + 1752666882) {
            default: {
                try {
                    var20 = class_1011.method_4309((InputStream)var19.body());
                    var21 = SkinProtect.eo(var20);
                    var22 = class_310.method_1551();
                    var99 = false;
                    var123 = new StringBuilder("krypton");
                    var101 = "krypton";
                    var27 = var1.toLowerCase();
                    var125 = new StringBuilder();
                    var167 = false;
                    var224 = new StringBuilder("skins/");
                    var23 = class_2960.method_60655((String)var101, (String)var125.append("skins/").append(var27).toString());
                    var24 = var17;
                    var22.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$eb$1(net.minecraft.class_310 net.minecraft.class_2960 java.lang.String net.minecraft.class_1011 java.lang.String net.minecraft.class_7920 ), ()V)((SkinProtect)this, (class_310)var22, (class_2960)var23, (String)var1, (class_1011)var21, (String)var16, (class_7920)var24));
                    return;
                }
                catch (Exception var29) {
                    var29.printStackTrace();
                }
                return;
            }
            case 1608587757: 
        }
    }

    private /* synthetic */ void lambda$eb$1(class_310 var22, class_2960 var23, String var1, class_1011 var21, String var16, class_7920 var24) {
        var22.method_1531().method_4616(var23, (class_1044)new class_1043(() -> {
            String var1xxx = var1.toLowerCase();
            StringBuilder var10000x = new StringBuilder();
            StringBuilder var10002x = new StringBuilder("\ufe24\ucc24\uda24\uc824\ud024\u0623\u0423\u2623\uce24\ufe24\ufa24\u0423\u2623");
            for (int var10001x = 0; var10001x < 13; ++var10001x) {
                int var4xx = var10002x.charAt(var10001x) - 173 ^ 0x89;
                char var5xx = (char)(((var4xx & 0xFE00) >> 9 | var4xx << 7) + 157 ^ 0x70);
                var10002x.setCharAt(var10001x, (char)(((var4xx & 0xFE00) >> 9 | var4xx << 7) + 157 ^ 0x70));
            }
            return var10000x.append(var10002x.toString()).append(var1xxx).toString();
        }, var21));
        this.qq = class_8685.method_74884((class_12079.class_12081)new class_12079.class_12080(var23, var16), null, null, (class_7920)var24);
    }
}

