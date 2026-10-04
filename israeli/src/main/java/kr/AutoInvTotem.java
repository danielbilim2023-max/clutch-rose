/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1713
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 *  net.minecraft.class_490
 */
package kr;

import java.util.ArrayList;
import java.util.Random;
import java.util.function.Predicate;
import kr.AutoInvTotemMode;
import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.FakeInventoryScreen;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.TotemPopEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_490;

public class AutoInvTotem
extends Module {
    public EnumSetting jw;
    public NumberSetting wb;
    public BooleanSetting kxr;
    public NumberSetting mt;
    public BooleanSetting soy;
    public BooleanSetting cdf;
    public BooleanSetting ybt;
    public NumberSetting iuv;
    public int dk;
    public int jt;
    public boolean mux;

    /*
     * Unable to fully structure code
     */
    public AutoInvTotem() {
        super("", "", -1, ModuleCategory.COMBAT);
        var1 = -369910865;
        var10002 = new StringBuilder("\uffbb\"$\u000e\uff7d\uffcb\u0010 \uff7d\uffe5\u000e$\u0002\u0012");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            var47 = var10002.charAt(var10001);
            var10005 = (var47 & 65534) >> 1;
            var48 = (var47 & 65534) >> 1 | var47 << 15;
            var142 = (((var47 & 65534) >> 1 | var47 << 15) & 65535) >> 0;
            var47 = (char)((((var10005 | var47 << 15) & 65535) >> 0 | ((var47 & 65534) >> 1 | var47 << 15) << 16) - 96 + 197 ^ 3);
            var10002.setCharAt(var10001, (char)((var142 | var48 << 16) - 96 + 197 ^ 3));
        }
        var5 = var10002.toString();
        var51 = new StringBuilder("\uac04\u7c05\u7805\u6405\u5c05\u2c05\u7805\u4c05\u3405\u2c05\u5805\u5805\u8c05\u2804\u3c05\u6c05\u7c05\u4c05\u6805\u7405\u2804\u2c05\u2804\u7805\u6405\u7805\u3c05\u5c05\u2804\u4c05\u6005\u2804\u8c05\u6405\u7c05\u7005\u2804\u6405\u4005\u4005\u4805\u2c05\u6005\u3805\u2804\u2c05\u6005\u3805\u2804\u5c05\u2c05\u4c05\u6005\u2804\u4805\u2c05\u6005\u3805\u2804\u4c05\u4005\u2804\u3c05\u5c05\u6805\u7805\u8c05");
        for (var25 = 0; var25 < 67; ++var25) {
            var99 = var51.charAt(var25);
            var10006 = (var99 & 63488) >> 11;
            var100 = ((var99 & 63488) >> 11 | var99 << 5) - 163 + 98;
            var170 = (((var99 & 63488) >> 11 | var99 << 5) - 163 + 98 & 32768) >> 15;
            var99 = (char)((((var10006 | var99 << 5) - 163 + 98 & 32768) >> 15 | ((var99 & 63488) >> 11 | var99 << 5) - 163 + 98 << 1) - 104);
            var51.setCharAt(var25, (char)((var170 | var100 << 1) - 104));
        }
        this.name = var5;
        this.description = var51.toString();
        var10002 = new StringBuilder("x\u01d2\u01bf\u01c0");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 8 - 37 ^ 254 ^ 82) - 170));
        }
        this.jw = new EnumSetting<AutoInvTotemMode>(var10002.toString(), AutoInvTotemMode.hja, AutoInvTotemMode.class);
        var10002 = new StringBuilder("\u02d8\u035c\u0378\u034c\u03ac");
        for (var10001 = 0; var10001 < 5; ++var10001) {
            var56 = var10002.charAt(var10001);
            var145 = (var56 & 65472) >> 6;
            var57 = (var56 & 65472) >> 6 | var56 << 10;
            var146 = (((var56 & 65472) >> 6 | var56 << 10) & 61440) >> 12;
            var58 = (char)((((var145 | var56 << 10) & 61440) >> 12 | ((var56 & 65472) >> 6 | var56 << 10) << 4) - 22 - 244 + 152);
            var10002.setCharAt(var10001, (char)((var146 | var57 << 4) - 22 - 244 + 152));
        }
        this.wb = new NumberSetting(var10002.toString(), 0.0, 20.0, 0.0, 1.0);
        var10000 = this;
        var10002 = new StringBuilder("\u2364\ubf64\ud364\u8b64\u8764\ucb64");
        for (var10001 = 0; var10001 < 6; ++var10001) {
            var61 = var10002.charAt(var10001) ^ 165;
            var64 = (char)(((((((var61 & 65534) >> 1 | var61 << 15) & 65520) >> 4 | ((var61 & 65534) >> 1 | var61 << 15) << 12) ^ 30) & 65504) >> 5 | (((((var61 & 65534) >> 1 | var61 << 15) & 65520) >> 4 | ((var61 & 65534) >> 1 | var61 << 15) << 12) ^ 30) << 11);
            var10002.setCharAt(var10001, (char)(((((((var61 & 65534) >> 1 | var61 << 15) & 65520) >> 4 | ((var61 & 65534) >> 1 | var61 << 15) << 12) ^ 30) & 65504) >> 5 | (((((var61 & 65534) >> 1 | var61 << 15) & 65520) >> 4 | ((var61 & 65534) >> 1 | var61 << 15) << 12) ^ 30) << 11));
        }
        var12 = new BooleanSetting(var10002.toString(), true);
        var33 = 0;
        var51 = new StringBuilder("\ud403\ue683\ue603\ue583\ubc03\udc83\ubc03\ue603\ue383\ue603\ude83\ue283\ubc03\ue083\ue303\ubc03\ue883\ue383\ue683\ue503\ubc03\ue003\ue383\ue603\udd03\udc83\ue503\ubc03\udc83\ue583\ubc03\ue783\ude83\ue203\ue203\uc203\ubc03\ue083\udf03\ubc03\ude83\ue303\udc83\udd03\ue203\ude83\ude03\ubc03\uc003\ud583\ude83\ue603\ue603\ue083\ue303\udf83\ubc03\udd03\ude83\ue203\ue383\ue783\ubc03\ue783\ue083\ue203\ue203\ubc03\ue783\ue383\ue503\ue183\ubc03\ue083\udf03\ubc03\ue603\ue003\ue083\ue583\ubc03\ue083\ue583\ubc03\ude83\ue303\udc83\udd03\ue203\ude83\ude03\uc083");
        block15: while (true) {
            var1 = -1136634799;
            while (true) {
                block24: {
                    block26: {
                        block25: {
                            switch ((var1 - 932622047 - 366899198 + 1855058648 ^ 787355382) - 1594173815 - 114456347) {
                                default: {
                                    var10002 = var51;
                                    if (var33 < 92) {
                                        var137 = var51.charAt(var33);
                                        var140 = (char)((((((var137 & 65528) >> 3 | var137 << 13) & 65408) >> 7 | ((var137 & 65528) >> 3 | var137 << 13) << 9) - 190 - 45 & 57344) >> 13 | ((((var137 & 65528) >> 3 | var137 << 13) & 65408) >> 7 | ((var137 & 65528) >> 3 | var137 << 13) << 9) - 190 - 45 << 3);
                                        var51.setCharAt(var33, (char)((((((var137 & 65528) >> 3 | var137 << 13) & 65408) >> 7 | ((var137 & 65528) >> 3 | var137 << 13) << 9) - 190 - 45 & 57344) >> 13 | ((((var137 & 65528) >> 3 | var137 << 13) & 65408) >> 7 | ((var137 & 65528) >> 3 | var137 << 13) << 9) - 190 - 45 << 3));
                                        ++var33;
                                        continue block15;
                                    }
                                    var1 = -1956800877;
                                    break;
                                }
                                case 641914479: {
                                    var10002 = var51;
                                    if (var33 >= 54) ** GOTO lbl71
                                    var119 = var51.charAt(var33);
                                    var122 = (char)((((((var119 & 65024) >> 9 | var119 << 7) - 158 & 65520) >> 4 | ((var119 & 65024) >> 9 | var119 << 7) - 158 << 12) - 232 & 61440) >> 12 | ((((var119 & 65024) >> 9 | var119 << 7) - 158 & 65520) >> 4 | ((var119 & 65024) >> 9 | var119 << 7) - 158 << 12) - 232 << 4);
                                    var51.setCharAt(var33, (char)((((((var119 & 65024) >> 9 | var119 << 7) - 158 & 65520) >> 4 | ((var119 & 65024) >> 9 | var119 << 7) - 158 << 12) - 232 & 61440) >> 12 | ((((var119 & 65024) >> 9 | var119 << 7) - 158 & 65520) >> 4 | ((var119 & 65024) >> 9 | var119 << 7) - 158 << 12) - 232 << 4));
                                    ++var33;
                                    break block24;
lbl71:
                                    // 1 sources

                                    var1 = -757067314;
                                    break;
                                }
                                case 1445642160: {
                                    var10002 = var51;
                                    if (var33 >= 52) ** GOTO lbl81
                                    var115 = (var51.charAt(var33) ^ 214) - 62 + 176;
                                    var116 = (char)(((var115 & 57344) >> 13 | var115 << 3) + 86);
                                    var51.setCharAt(var33, (char)(((var115 & 57344) >> 13 | var115 << 3) + 86));
                                    ++var33;
                                    break block25;
lbl81:
                                    // 1 sources

                                    var1 = -1955952824;
                                    break;
                                }
                                case 1734313553: {
                                    var10002 = var51;
                                    if (var33 >= 81) ** GOTO lbl91
                                    var109 = var51.charAt(var33);
                                    var112 = (char)(((((((var109 & 65532) >> 2 | var109 << 14) & 65024) >> 9 | ((var109 & 65532) >> 2 | var109 << 14) << 7) - 220 & 65472) >> 6 | ((((var109 & 65532) >> 2 | var109 << 14) & 65024) >> 9 | ((var109 & 65532) >> 2 | var109 << 14) << 7) - 220 << 10) + 115);
                                    var51.setCharAt(var33, (char)(((((((var109 & 65532) >> 2 | var109 << 14) & 65024) >> 9 | ((var109 & 65532) >> 2 | var109 << 14) << 7) - 220 & 65472) >> 6 | ((((var109 & 65532) >> 2 | var109 << 14) & 65024) >> 9 | ((var109 & 65532) >> 2 | var109 << 14) << 7) - 220 << 10) + 115));
                                    ++var33;
                                    break block26;
lbl91:
                                    // 1 sources

                                    var1 = 932300535;
                                }
                            }
                            switch ((var1 + 2097887370 ^ 1085404027) - 340980090 - 1367031517 + 1797516932 - 1191674900) {
                                default: {
                                    var10000.cdf = var12.aud(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\u5051\u906c\u806c\u306c\u4053\u306e\u406c\u906f\u206c");
                                    for (var10001 = 0; var10001 < 9; ++var10001) {
                                        var94 = (var10002.charAt(var10001) ^ 109 ^ 99) - 106;
                                        var95 = (char)(((var94 & 61440) >> 12 | var94 << 4) + 237);
                                        var10002.setCharAt(var10001, (char)(((var94 & 61440) >> 12 | var94 << 4) + 237));
                                    }
                                    var12 = new BooleanSetting(var10002.toString(), false);
                                    var33 = 0;
                                    var51 = new StringBuilder("\u7f5d\udf47\ubf47\u1f47\udf46\u5f59\ubf47\u5f46\u9f59\u5f59\ubf46\ubf46\u5f44\u5f51\u1f47\u3f47\udf59\uff47\u9f47\u5f51\u5f59\uff47\ubf59\u5f51\u9f59\ubf46\u1f47\u9f47\udf59\u9f47\u5f51\ubf47\u3f46\udf59\u5f51\u5f46\uff47\uff44\udf59\uff47\ubf47\u1f47\u7f47\u5f44\u5f51\uff46\u1f47\u7f47\u5f51\u5f44\u1f47\udf47");
                                    break;
                                }
                                case -844565700: {
                                    var10000.soy = var12.aud(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\u03da\u03a8\u0382\u03a0\u039c\u0426\u03be\u03a8\u037e\u039c\u03ac");
                                    for (var10001 = 0; var10001 < 11; ++var10001) {
                                        var89 = var10002.charAt(var10001);
                                        var164 = (var89 & 65472) >> 6;
                                        var90 = (var89 & 65472) >> 6 | var89 << 10;
                                        var165 = (((var89 & 65472) >> 6 | var89 << 10) & 63488) >> 11;
                                        var91 = (char)((((var164 | var89 << 10) & 63488) >> 11 | ((var89 & 65472) >> 6 | var89 << 10) << 5) - 215 - 229 ^ 119);
                                        var10002.setCharAt(var10001, (char)((var165 | var90 << 5) - 215 - 229 ^ 119));
                                    }
                                    var12 = new BooleanSetting(var10002.toString(), false);
                                    var33 = 0;
                                    var51 = new StringBuilder("\udfc2\ue00a\ue008\ue006\udf62\ue008\udff2\udfec\udf62\ue008\ud800\ue008\udfec\udffc\udf62\udff4\udffe\udf62\ue008\udff2\udfec\udf62\ue006\udffa\ud800\ue008\udf7a\udf62\ud806\udfec\udff0\udfe4\ud806\udfea\udffa\udfec\ue006\ue006\udf62\udff4\udfee\udf62\udff4\ue008\ue006\udf62\ue006\ud802\udfe4\udfe8\udfec\udf62\udff4\ue006\udf62\ue008\udfe4\udff8\udfec\udffe\udf62\ue00a\ud802\udf62\udfe6\ue012\udf62\ue006\ud800\udffc\udfec\ue008\udff2\udff4\udffe\udff0\udf62\udfec\udffa\ue006\udfec");
                                    break block26;
                                }
                                case 118654658: {
                                    var10000.ybt = var12.aud(var10002.toString());
                                    var10002 = new StringBuilder("\u02a0\u01bf\u02aa\u01c2\u026b\u029c\u02bb\u02ae\u02bd\u026b\u0295\u02bc\u01c1");
                                    for (var10001 = 0; var10001 < 13; ++var10001) {
                                        var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 30 - 160 ^ 131) - 173 - 97));
                                    }
                                    this.iuv = new NumberSetting(var10002.toString(), 0.0, 20.0, 0.0, 1.0);
                                    this.dk = -1;
                                    this.jt = -1;
                                    this.addSettings(new Setting[]{this.jw, this.wb, this.kxr, this.mt, this.soy, this.cdf, this.ybt, this.iuv});
                                    return;
                                }
                                case 120026751: {
                                    var10000.kxr = var12.aud(var10002.toString());
                                    var10002 = new StringBuilder("\uf393\uf3ae\uf3b3\uf3a4\uf3ac\uf37f\uf392\uf3ab\uf3ae\uf3b3");
                                    for (var10001 = 0; var10001 < 10; ++var10001) {
                                        var72 = var10002.charAt(var10001);
                                        var157 = (var72 & 65504) >> 5;
                                        var73 = ((var72 & 65504) >> 5 | var72 << 11) + 102;
                                        var158 = (((var72 & 65504) >> 5 | var72 << 11) + 102 & 32768) >> 15;
                                        var74 = ((var157 | var72 << 11) + 102 & 32768) >> 15 | ((var72 & 65504) >> 5 | var72 << 11) + 102 << 1;
                                        var157 = ((var158 | var73 << 1) & 49152) >> 14;
                                        var75 = ((var158 | var73 << 1) & 49152) >> 14 | var74 << 2;
                                        var160 = ((((var158 | var73 << 1) & 49152) >> 14 | var74 << 2) & 49152) >> 14;
                                        var76 = (char)(((var157 | var74 << 2) & 49152) >> 14 | (((var158 | var73 << 1) & 49152) >> 14 | var74 << 2) << 2);
                                        var10002.setCharAt(var10001, (char)(var160 | var75 << 2));
                                    }
                                    var15 = new NumberSetting(var10002.toString(), 1.0, 9.0, 1.0, 1.0);
                                    var51 = new StringBuilder("\uff58\uff32\uff34\uff37\uffa1\uff31\uff37\uff64\uff2b\uff64\uff37\uff37\uff64\uff65\uffa1\uff35\uff32\uff35\uff64\uff2c\uffa1\uff36\uff2d\uff32\uff35");
                                    for (var37 = 0; var37 < 25; ++var37) {
                                        var51.setCharAt(var37, (char)((var51.charAt(var37) + 242 - 230 - 52 ^ 227) + 134));
                                    }
                                    this.mt = var15.oih(var51.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\uec10\uef50\uef40\ueef0\uea00\ued30\uef70\uee90\uef40\uee30\uee80");
                                    for (var10001 = 0; var10001 < 11; ++var10001) {
                                        var81 = var10002.charAt(var10001) - 2;
                                        var84 = (char)((((((var81 & 65532) >> 2 | var81 << 14) & 65024) >> 9 | ((var81 & 65532) >> 2 | var81 << 14) << 7) + 35 & 65024) >> 9 | ((((var81 & 65532) >> 2 | var81 << 14) & 65024) >> 9 | ((var81 & 65532) >> 2 | var81 << 14) << 7) + 35 << 7);
                                        var10002.setCharAt(var10001, (char)((((((var81 & 65532) >> 2 | var81 << 14) & 65024) >> 9 | ((var81 & 65532) >> 2 | var81 << 14) << 7) + 35 & 65024) >> 9 | ((((var81 & 65532) >> 2 | var81 << 14) & 65024) >> 9 | ((var81 & 65532) >> 2 | var81 << 14) << 7) + 35 << 7));
                                    }
                                    var12 = new BooleanSetting(var10002.toString(), false);
                                    var33 = 0;
                                    var51 = new StringBuilder("\ue21e\u2a1f\u0e1f\u241f\u021f\u0c1f\u061f\u221f\u7c1e\u241f\u1a1f\u7c1e\u241f\u1a1f\u241f\u061f\u161f\u7c1e\u221f\u141f\u1a1f\u241f\u7c1e\u2a1f\u0c1f\u061f\u181f\u7c1e\u0a1f\u1a1f\u0e1f\u181f\u0a1f\u7c1e\u0e1f\u181f\u221f\u0e1f\u041f\u061f\u7c1e\u241f\u0c1f\u061f\u7c1e\u0e1f\u181f\u281f\u061f\u181f\u241f\u1a1f\u201f\u2e1f");
                                    break block24;
                                }
                            }
                        }
                        var1 = 1909433017;
                        continue;
                    }
                    var1 = -1027843046;
                    continue;
                }
                var1 = -2116579844;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        this.dk = -1;
        this.jt = -1;
        this.mux = false;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.mux = false;
        super.onDisable();
    }

    @EventHandler
    public void irs(TotemPopEvent var1) {
        int var2 = 1777160024;
        if (this.jw.zke(AutoInvTotemMode.yck)) {
            var2 = -1012463989;
            block3: while (true) {
                switch ((var2 + 907669899 - 1927961359 ^ 0x19CFB964 ^ 0xE60B06A) + 233232818 ^ 0x2185AE46) {
                    case -1092238339: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var2 = 1106568405;
                        continue block3;
                    }
                }
                break;
            }
            this.mux = true;
            this.dk = this.wb.fzg();
            return;
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var5 = 1511399696;
        if (!this.jw.zke(AutoInvTotemMode.yck) || this.mux) {
            var5 = -1861033449;
            block13: while (true) {
                switch ((var5 - 2067390273 + 1970411883 ^ 0x3C72E950) - 475719892 + 642451023 ^ 0x53CE0090) {
                    case -1830546916: {
                        if (this.rdv() && this.ybt.ax()) {
                            this.mc.method_1507((class_437)new FakeInventoryScreen((class_1657)this.mc.field_1724));
                        }
                        var5 = -645449546;
                        continue block13;
                    }
                    default: {
                        if (!(this.mc.field_1755 instanceof class_490) && !(this.mc.field_1755 instanceof FakeInventoryScreen)) {
                            this.dk = -1;
                            this.jt = -1;
                            return;
                        }
                        var5 = -1559610846;
                        continue block13;
                    }
                    case -1063032396: {
                        class_1661 var2 = this.mc.field_1724.method_31548();
                        if (this.soy.ax()) {
                            var2.method_61496(this.mt.fzg() - 1);
                        }
                        var5 = -2030228980;
                        block14: while (true) {
                            switch ((var5 + 1965358750 ^ 0x7D094E37) - 4778726 + 957291405 ^ 0x77D1F336 ^ 0x77EB2070) {
                                case -1177861118: {
                                    int var6;
                                    if (this.dk > 0) break;
                                    if (this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288 && (var6 = this.awc()) != -1) {
                                        this.mc.field_1761.method_2906(((class_465)this.mc.field_1755).method_17577().field_7763, var6, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                        this.mux = false;
                                        return;
                                    }
                                    var5 = 661465303;
                                    continue block14;
                                }
                                case -412395544: {
                                    return;
                                }
                                default: {
                                    if (!this.ljo() || !this.ybt.ax()) break;
                                    if (this.jt != 0) {
                                        --this.jt;
                                        return;
                                    }
                                    var5 = 173239614;
                                    continue block14;
                                }
                                case 442190511: {
                                    int var4;
                                    class_1799 var3;
                                    if (this.kxr.ax() && ((var3 = this.mc.field_1724.method_6047()).method_7960() || this.cdf.ax() && var3.method_7909() != class_1802.field_8288) && (var4 = this.awc()) != -1) {
                                        this.mc.field_1761.method_2906(((class_465)this.mc.field_1755).method_17577().field_7763, var4, var2.method_67532(), class_1713.field_7791, (class_1657)this.mc.field_1724);
                                        return;
                                    }
                                    var5 = 1403783021;
                                    continue block14;
                                }
                                case 990741972: {
                                    this.mc.field_1755.method_25419();
                                    this.jt = this.iuv.fzg();
                                }
                            }
                            var5 = 1583160210;
                        }
                    }
                    case -421037992: {
                        if (this.dk > 0) {
                            --this.dk;
                        }
                        var5 = -1160288049;
                        continue block13;
                    }
                    case -118572537: {
                        if (this.dk == -1) {
                            this.dk = this.wb.fzg();
                        }
                        var5 = 1375550244;
                        continue block13;
                    }
                    case 704231689: 
                }
                if (this.jt == -1) {
                    this.jt = this.iuv.fzg();
                }
                var5 = -1659668493;
            }
        }
    }

    public boolean ljo() {
        boolean var10000;
        int var3;
        block13: {
            block9: {
                block12: {
                    block10: {
                        block11: {
                            var3 = 1251019489;
                            if (!this.kxr.ax()) break block10;
                            if (this.mc.field_1724.method_31548().method_5438(this.mt.fzg() - 1).method_7909() != class_1802.field_8288 || this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288 || !(this.mc.field_1755 instanceof FakeInventoryScreen)) break block11;
                            var10000 = true;
                            break block9;
                        }
                        var3 = 443247812;
                        break block12;
                    }
                    var3 = -336324304;
                }
                block7: while (true) {
                    switch (var3 + 167390681 - 1599428397 - 1500807377 - 2121402468 + 1505989288 + 1465259707) {
                        case -1639750754: {
                            var10000 = false;
                            break block9;
                        }
                        case 1558019104: {
                            var10000 = false;
                            break block7;
                        }
                        default: {
                            if (this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288 || !(this.mc.field_1755 instanceof FakeInventoryScreen)) {
                                var3 = -653949626;
                                continue block7;
                            }
                            var10000 = true;
                        }
                    }
                    break;
                }
                var3 = 1419985003;
                break block13;
            }
            var3 = 1422579395;
        }
        switch ((var3 ^ 0x375222B3 ^ 0x2A338A34) + 2038536025 - 315172560 - 1468037077 ^ 0x639188) {
            default: {
                return var10000;
            }
            case 1486450728: 
        }
        return var10000;
    }

    public boolean rdv() {
        boolean var10000;
        int var3;
        block11: {
            var3 = -1956841812;
            var3 = this.kxr.ax() ? (this.mc.field_1724.method_6079().method_7909() == class_1802.field_8288 && this.mc.field_1724.method_31548().method_5438(this.mt.fzg() - 1).method_7909() == class_1802.field_8288 ? 462614624 : 1676257563) : -1707373191;
            block8: while (true) {
                switch ((var3 + 1569261845 - 1323460475 - 2047079842 + 1783426049 ^ 0x173E1CB1) + 677930354) {
                    default: {
                        if (!(this.mc.field_1755 instanceof FakeInventoryScreen) && this.hxq(var0 -> var0 == class_1802.field_8288) != 0) {
                            var10000 = true;
                            break block8;
                        }
                        var3 = 462614624;
                        continue block8;
                    }
                    case -1233281227: {
                        if (this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288 && !(this.mc.field_1755 instanceof FakeInventoryScreen) && this.hxq(var0 -> var0 == class_1802.field_8288) != 0) {
                            var10000 = true;
                            var3 = 1778520894;
                            break block11;
                        }
                        var3 = -437928629;
                        continue block8;
                    }
                    case 475246439: {
                        var10000 = false;
                        var3 = 1778520894;
                        break block11;
                    }
                    case 908393050: {
                        var10000 = false;
                        break block8;
                    }
                }
                break;
            }
            var3 = 1581225864;
        }
        switch ((var3 - 1630451656 + 1850960091 ^ 0x1D44582B) + 1270321539 + 1014772542 - 1815637940) {
            case -2040663673: {
                return var10000;
            }
        }
        return var10000;
    }

    public int awc() {
        int var5 = -773211632;
        class_1661 var1 = this.mc.field_1724.method_31548();
        Random var2 = new Random();
        ArrayList<Integer> var3 = new ArrayList<Integer>();
        int var4 = 9;
        block5: while (true) {
            var5 = 852839934;
            block6: while (true) {
                switch ((var5 - 1836487567 ^ 0x2823D990 ^ 0x147E9968) + 1393848110 - 871734241 ^ 0xA8812CC) {
                    case -202900490: {
                        ++var4;
                        continue block5;
                    }
                    case 313188136: {
                        if (var4 < 36) {
                            if (((class_1799)var1.method_67533().get(var4)).method_7909() == class_1802.field_8288) {
                                var3.add(var4);
                            }
                            var5 = 1401088164;
                            continue block6;
                        }
                        var5 = -1773567028;
                        continue block6;
                    }
                    case 958830302: {
                        if (!var3.isEmpty()) {
                            return (Integer)var3.get(var2.nextInt(var3.size()));
                        }
                        var5 = 1856500183;
                        continue block6;
                    }
                }
                break;
            }
            break;
        }
        return -1;
    }

    public int hxq(Predicate var1) {
        int var6 = -2123251742;
        class_1661 var2 = this.mc.field_1724.method_31548();
        int var3 = 0;
        int var4 = 9;
        block3: while (true) {
            var6 = -1355400732;
            while (true) {
                switch (((var6 + 1694807512 ^ 0x19345225) + 1262540734 + 1916431955 ^ 0x2E24FA57) - 2048240498) {
                    case -2023696751: {
                        return var3;
                    }
                }
                if (var4 < 36) {
                    class_1799 var5 = var2.method_5438(var4);
                    if (var1.test(var5.method_7909())) {
                        var3 += var5.method_7947();
                    }
                    ++var4;
                    continue block3;
                }
                var6 = 64924302;
            }
            break;
        }
    }
}

