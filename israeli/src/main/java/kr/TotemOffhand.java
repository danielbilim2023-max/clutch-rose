/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2596
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Supplier;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.WorldTickEvent;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2846;

public class TotemOffhand
extends Module {
    public NumberSetting oht;
    public NumberSetting amj;
    public BooleanSetting ks;
    public BooleanSetting wva;
    public NumberSetting nab;
    public int hb;
    public int fd;
    public boolean iqo;
    public boolean at;
    public boolean qpjn;

    /*
     * Unable to fully structure code
     */
    public TotemOffhand() {
        super("", "", -1, ModuleCategory.COMBAT);
        var1 = -1620438799;
        var10002 = new StringBuilder("\ue80c\uf58c\uf80c\uf08c\uf48c\uce0c\ue58c\uf10c\uf10c\uf20c\uee8c\uf50c\uf00c");
        for (var10001 = 0; var10001 < 13; ++var10001) {
            var40 = var10002.charAt(var10001);
            var43 = (char)(((((((var40 & 65534) >> 1 | var40 << 15) & 32768) >> 15 | ((var40 & 65534) >> 1 | var40 << 15) << 1) - 141 & 65408) >> 7 | ((((var40 & 65534) >> 1 | var40 << 15) & 32768) >> 15 | ((var40 & 65534) >> 1 | var40 << 15) << 1) - 141 << 9) + 134);
            var10002.setCharAt(var10001, (char)(((((((var40 & 65534) >> 1 | var40 << 15) & 32768) >> 15 | ((var40 & 65534) >> 1 | var40 << 15) << 1) - 141 & 65408) >> 7 | ((((var40 & 65534) >> 1 | var40 << 15) & 32768) >> 15 | ((var40 & 65534) >> 1 | var40 << 15) << 1) - 141 << 9) + 134));
        }
        var9 = var10002.toString();
        var45 = new StringBuilder("\u357c\u117c\u0f7c\u127c\u057c\u0e7c\u037c\u157c\u467c\u127c\u097c\u467c\u1f7c\u097c\u137c\u147c\u467c\u127c\u097c\u127c\u037c\u0b7c\u467c\u157c\u0a7c\u097c\u127c\u467c\u077c\u087c\u027c\u467c\u097c||\u0e7c\u077c\u087c\u027c\u157c\u467c\u077c\u467c\u127c\u097c\u127c\u037c\u0b7c\u467c\u0f7c|\u467c\u1f7c\u097c\u137c\u467c\u027c\u097c\u087c\u127c\u467c\u0e7c\u077c\u107c\u037c\u467c\u097c\u087c\u037c\u467c\u077c\u0a7c\u147c\u037c\u077c\u027c\u1f7c\u467c\u097c\u147c\u467c\u0f7c|\u467c\u2e7c\u367c\u467c\u0f7c\u157c\u467c\u0a7c\u097c\u117c");
        for (var24 = 0; var24 < 93; ++var24) {
            var83 = var45.charAt(var24) ^ 124;
            var10006 = (var83 & 57344) >> 13;
            var84 = (var83 & 57344) >> 13 | var83 << 3;
            var142 = (((var83 & 57344) >> 13 | var83 << 3) & 63488) >> 11;
            var85 = (char)((((var10006 | var83 << 3) & 63488) >> 11 | ((var83 & 57344) >> 13 | var83 << 3) << 5) ^ 128 ^ 230);
            var45.setCharAt(var24, (char)((var142 | var84 << 5) ^ 128 ^ 230));
        }
        this.name = var9;
        this.description = var45.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u565b\ue65b\uae5b\uda5b\u965b\uaa5b\u8a5a\u1a5b\u9e5b\uba5b\u8e5b\uee5b");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var48 = var10002.charAt(var10001) + 68 ^ 222;
            var123 = (var48 & 65520) >> 4;
            var49 = ((var48 & 65520) >> 4 | var48 << 12) - 164;
            var124 = (((var48 & 65520) >> 4 | var48 << 12) - 164 & 65472) >> 6;
            var50 = (char)(((var123 | var48 << 12) - 164 & 65472) >> 6 | ((var48 & 65520) >> 4 | var48 << 12) - 164 << 10);
            var10002.setCharAt(var10001, (char)(var124 | var49 << 10));
        }
        var12 = new NumberSetting(var10002.toString(), 0.0, 5.0, 0.0, 1.0);
        var28 = 0;
        var45 = new StringBuilder("\u9260\ud060\uc260\ud860\ue860\u5a60\ude60\ud060\ud660\uc460\ufe60\ud060\u5a60\ufc60\uf460\uc860\uf260\udc60\uca60\uc860\uc660\ud460\u5a60\uf260\uc460\u5a60\uf260\uc460\uf260\ud060\uc060\u5a60\ufc60\uc260\uc460\uf260");
        block17: while (true) {
            var1 = -174510405;
            while (true) {
                block27: {
                    block28: {
                        switch ((var1 - 1802087256 - 1569527017 - 1725592513 + 185144078 ^ 1956280123) - 192648279) {
                            case -1731205467: {
                                var10002 = var45;
                                if (var28 < 36) {
                                    var114 = var45.charAt(var28);
                                    var117 = (char)(((((((var114 & 65408) >> 7 | var114 << 9) & 49152) >> 14 | ((var114 & 65408) >> 7 | var114 << 9) << 2) ^ 154 ^ 73) & 65520) >> 4 | (((((var114 & 65408) >> 7 | var114 << 9) & 49152) >> 14 | ((var114 & 65408) >> 7 | var114 << 9) << 2) ^ 154 ^ 73) << 12);
                                    var45.setCharAt(var28, (char)(((((((var114 & 65408) >> 7 | var114 << 9) & 49152) >> 14 | ((var114 & 65408) >> 7 | var114 << 9) << 2) ^ 154 ^ 73) & 65520) >> 4 | (((((var114 & 65408) >> 7 | var114 << 9) & 49152) >> 14 | ((var114 & 65408) >> 7 | var114 << 9) << 2) ^ 154 ^ 73) << 12));
                                    ++var28;
                                    continue block17;
                                }
                                var1 = 1661201820;
                                break;
                            }
                            default: {
                                var10002 = var45;
                                if (var28 >= 44) ** GOTO lbl54
                                var45.setCharAt(var28, (char)((var45.charAt(var28) ^ 9 ^ 236) - 119 + 152 + 16));
                                ++var28;
                                break block27;
lbl54:
                                // 1 sources

                                var1 = 106275228;
                                break;
                            }
                            case -1101374216: {
                                var10002 = var45;
                                if (var28 >= 39) ** GOTO lbl64
                                var90 = var45.charAt(var28);
                                var91 = (char)((((var90 & 64512) >> 10 | var90 << 6) ^ 161) + 97 + 213 ^ 159);
                                var45.setCharAt(var28, (char)((((var90 & 64512) >> 10 | var90 << 6) ^ 161) + 97 + 213 ^ 159));
                                ++var28;
                                break block28;
lbl64:
                                // 1 sources

                                var1 = -253255338;
                            }
                        }
                        switch ((var1 - 1325115515 ^ 1244011545 ^ 1574415248) - 2125710597 + 343748461 ^ 1268076763) {
                            case -766112309: {
                                var10000.oht = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u0348\u03e8\u03c8\u0428\u03f0\u0270\u0350\u0448\u0410\u0468\u03a8");
                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                    var76 = var10002.charAt(var10001) - 121 - 15;
                                    var137 = (var76 & 65532) >> 2;
                                    var77 = (var76 & 65532) >> 2 | var76 << 14;
                                    var138 = (((var76 & 65532) >> 2 | var76 << 14) & 65534) >> 1;
                                    var78 = (char)((((var137 | var76 << 14) & 65534) >> 1 | ((var76 & 65532) >> 2 | var76 << 14) << 15) ^ 29);
                                    var10002.setCharAt(var10001, (char)((var138 | var77 << 15) ^ 29));
                                }
                                var12 = new NumberSetting(var10002.toString(), 1.0, 5.0, 1.0, 1.0);
                                var28 = 0;
                                var45 = new StringBuilder("\u13fc\u97fd\u73fc\ua7fd\u47fc\ua3fc\u9bfd\u97fd\u8bfd\u6ffc\u5bfc\u97fd\ua3fc\u97fd\u67fc\u57fc\u87fd\u63fc\u63fc\u87fd\u6bfc\u8ffd\ua3fc\u53fc\u6ffc\u53fc\u97fd\u77fc\ua3fc\u53fc\u6ffc\ua3fc\u6ffc\u8bfd\u8bfd\u83fd\ua7fd\u6bfc\u93fd");
                                break;
                            }
                            case 7792993: {
                                var10000.amj = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u19d8\u1d58\u1c98\u1df8\u1bd8\u1b78\u1278\u17b8\u1b98\u1bd8\u1cd8");
                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                    var57 = var10002.charAt(var10001) ^ 32 ^ 38 ^ 158;
                                    var58 = (char)(((var57 & 65504) >> 5 | var57 << 11) - 119);
                                    var10002.setCharAt(var10001, (char)(((var57 & 65504) >> 5 | var57 << 11) - 119));
                                }
                                var16 = new BooleanSetting(var10002.toString(), false);
                                var32 = 0;
                                var45 = new StringBuilder("\u023a\u0256\u0274\u0259\u026a\u0275\u022d\u026b\u026c\u026a\u0272\u022d\u0259\u026e\u022d\u025d\u025b\u0268\u0257\u0274\u026e\u0258\u025a\u022d\u025a\u0271\u026e\u0259\u022d\u026c\u0267\u0259\u0268\u025b\u022d\u0268\u025c\u0258\u0274\u025d\u025d\u0274\u026f\u0266");
                                block21: while (true) {
                                    var1 = -196367718;
                                    while (true) {
                                        switch ((var1 + 1513984946 + 1671613009 - 405810032 + 1158743210 ^ 31560067) + 254854028) {
                                            case -300010528: {
                                                var10002 = var45;
                                                if (var32 < 44) {
                                                    var45.setCharAt(var32, (char)(var45.charAt(var32) - 121 + 19 - 56 - 216 ^ 151));
                                                    ++var32;
                                                    continue block21;
                                                }
                                                var1 = 609835315;
                                                break;
                                            }
                                            default: {
                                                var10002 = var45;
                                                if (var32 >= 34) ** GOTO lbl121
                                                var98 = var45.charAt(var32);
                                                var144 = (var98 & 65534) >> 1;
                                                var99 = (var98 & 65534) >> 1 | var98 << 15;
                                                var145 = (((var98 & 65534) >> 1 | var98 << 15) & 65472) >> 6;
                                                var98 = (((var144 | var98 << 15) & 65472) >> 6 | ((var98 & 65534) >> 1 | var98 << 15) << 10) + 113;
                                                var144 = ((var145 | var99 << 10) + 113 & 65520) >> 4;
                                                var101 = ((var145 | var99 << 10) + 113 & 65520) >> 4 | var98 << 12;
                                                var147 = ((((var145 | var99 << 10) + 113 & 65520) >> 4 | var98 << 12) & 49152) >> 14;
                                                var102 = (char)(((var144 | var98 << 12) & 49152) >> 14 | (((var145 | var99 << 10) + 113 & 65520) >> 4 | var98 << 12) << 2);
                                                var45.setCharAt(var32, (char)(var147 | var101 << 2));
                                                ++var32;
                                                ** GOTO lbl149
lbl121:
                                                // 1 sources

                                                var1 = 1159503777;
                                            }
                                        }
                                        switch (var1 - 1141463661 - 188153989 + 1298962126 - 1647811747 - 2040349005 ^ 1310416473) {
                                            default: {
                                                var10000.ks = var16.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u0940\u0ce0\u0c60\u0dc0\u0ec0\u0d40\u0440\u08a0\u0d40\u0ce0\u0ca0\u0da0");
                                                for (var10001 = 0; var10001 < 12; ++var10001) {
                                                    var70 = var10002.charAt(var10001);
                                                    var73 = (char)(((((((var70 & 65534) >> 1 | var70 << 15) & 65535) >> 0 | ((var70 & 65534) >> 1 | var70 << 15) << 16) - 192 & 65520) >> 4 | ((((var70 & 65534) >> 1 | var70 << 15) & 65535) >> 0 | ((var70 & 65534) >> 1 | var70 << 15) << 16) - 192 << 12) + 10);
                                                    var10002.setCharAt(var10001, (char)(((((((var70 & 65534) >> 1 | var70 << 15) & 65535) >> 0 | ((var70 & 65534) >> 1 | var70 << 15) << 16) - 192 & 65520) >> 4 | ((((var70 & 65534) >> 1 | var70 << 15) & 65535) >> 0 | ((var70 & 65534) >> 1 | var70 << 15) << 16) - 192 << 12) + 10));
                                                }
                                                var16 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var45 = new StringBuilder("\u4980\u8d80\uaf80\u9980\ub380\u8980\uaf80\u9180\u0780\u8b80\u8980\uad80\u9180\u8f80\u0780\ua580\ua380\u0780\u9780\u9180\u8980\u9f80\uaf80\u9780\u0780\uaf80\u9780\uab80\u9180\uad80\u9780\ua580\u9f80\u8f80");
                                                break;
                                            }
                                            case 694723540: {
                                                var10000.wva = var16.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u0e32\u0b62\u0ba2\u0bf2\u0c72\u0c32\u07b2\u0e72\u0c32\u0cd2\u0b62\u0cc2\u0c32\u0c02\u0bf2\u0b72");
                                                for (var10001 = 0; var10001 < 16; ++var10001) {
                                                    var64 = var10002.charAt(var10001);
                                                    var67 = (char)(((((((var64 & '\u0000') >> 16 | var64 << 0) + 158 & 49152) >> 14 | ((var64 & '\u0000') >> 16 | var64 << 0) + 158 << 2) & 65472) >> 6 | ((((var64 & '\u0000') >> 16 | var64 << 0) + 158 & 49152) >> 14 | ((var64 & '\u0000') >> 16 | var64 << 0) + 158 << 2) << 10) ^ 165);
                                                    var10002.setCharAt(var10001, (char)(((((((var64 & '\u0000') >> 16 | var64 << 0) + 158 & 49152) >> 14 | ((var64 & '\u0000') >> 16 | var64 << 0) + 158 << 2) & 65472) >> 6 | ((((var64 & '\u0000') >> 16 | var64 << 0) + 158 & 49152) >> 14 | ((var64 & '\u0000') >> 16 | var64 << 0) + 158 << 2) << 10) ^ 165));
                                                }
                                                var12 = new NumberSetting(var10002.toString(), 2.0, 20.0, 1.0, 0.5);
                                                var28 = 0;
                                                var45 = new StringBuilder("\u00f2\u00d1\u00d5\u00de\u00a6\u00d2\uff0a\u00a6\u00d2\u00a4\u00d1\u00a7\u00d2\u00db\u00de\u00d6\uff0a\u00a6\u00db\uff0a\u00d5\u00d7\u00a6\u00dd\u00a0\u00d5\u00a6\u00d1\uff0a\u00a6\u00db\u00a6\u00d1\u00d9\uff0a\u00d1\u00a5\u00a1\u00dd\u00da\u00da\u00dd\u00d8\u00d3");
                                                break block27;
                                            }
                                        }
lbl149:
                                        // 2 sources

                                        var1 = -98782212;
                                    }
                                    break;
                                }
                            }
                            default: {
                                var10000.nab = var12.oih(var10002.toString());
                                this.hb = 0;
                                this.fd = -1;
                                this.qpjn = false;
                                var6 = this.nab;
                                var13 = this.wva;
                                Objects.requireNonNull(var13);
                                var6.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var13));
                                this.addSettings(new Setting[]{this.oht, this.amj, this.ks, this.wva, this.nab});
                                return;
                            }
                        }
                    }
                    var1 = -501766296;
                    continue;
                }
                var1 = -36911444;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        this.vw();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = -1722296809;
        if (this.mc.field_1755 == null) {
            var2 = -1310556105;
            block11: while (true) {
                switch (var2 - 147688037 + 1324693948 - 219672572 - 1864608927 ^ 0x5BDF066E ^ 0x7EB67E30) {
                    default: {
                        if (!this.at) {
                            if (!this.zof()) {
                                return;
                            }
                            var2 = 611191812;
                            continue block11;
                        }
                        var2 = -153493596;
                        continue block11;
                    }
                    case -1704832703: {
                        this.vw();
                        return;
                    }
                    case -885823842: {
                        this.vw();
                        this.at = true;
                        this.hb = this.oht.fzg();
                        return;
                    }
                    case -494251083: {
                        if (!this.iqo) {
                            this.mc.method_1562().method_48296().method_10743((class_2596)new class_2846(class_2846.class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
                            this.iqo = true;
                            if (this.ks.ax()) {
                                this.hb = this.oht.fzg();
                                return;
                            }
                            var2 = -182512029;
                            continue block11;
                        }
                        var2 = 1968345816;
                        continue block11;
                    }
                    case -441677250: {
                        if (this.fd == -1) {
                            this.fd = this.mc.field_1724.method_31548().method_67532();
                        }
                        var2 = 1557735346;
                        continue block11;
                    }
                    case 61620784: {
                        if (!InventoryUtil.vzb(class_1802.field_8288)) {
                            this.vw();
                            return;
                        }
                        var2 = -1608496614;
                        continue block11;
                    }
                    case 441966026: {
                        if (this.fd != -1) {
                            InventoryUtil.vtj(this.fd);
                        }
                        var2 = 1249706377;
                        continue block11;
                    }
                    case 822111259: {
                        this.vw();
                        return;
                    }
                    case 1332028552: {
                        if (!this.qpjn) {
                            this.hb = this.amj.fzg();
                            this.qpjn = true;
                            return;
                        }
                        var2 = -34137809;
                        continue block11;
                    }
                    case 1588062893: 
                }
                if (this.hb > 0) {
                    --this.hb;
                    return;
                }
                var2 = -582897850;
            }
        }
    }

    public boolean zof() {
        int var3 = 980977914;
        boolean var1 = this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288;
        boolean var2 = var1 && this.wva.ax() && (double)this.mc.field_1724.method_6032() <= this.nab.apn();
        var3 = var2 || var1 && !this.wva.ax() ? 1627688394 : 1192664510;
        return switch ((var3 - 24441315 - 1000005304 ^ 0x9F7C643) - 1303919337 - 75751840 - 1314500378) {
            case -1989300279 -> true;
            default -> false;
        };
    }

    public void vw() {
        this.hb = 0;
        this.fd = -1;
        this.iqo = false;
        this.at = false;
        this.qpjn = false;
    }
}

