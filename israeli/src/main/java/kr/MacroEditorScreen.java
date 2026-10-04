/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.ColorUtil;
import kr.InputUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.MacroEntry;
import kr.MacroKeybind;
import kr.MacroListSetting;
import kr.MacroListWidget;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class MacroEditorScreen
extends KryptonScreen {
    protected MacroListWidget ult;
    public MacroListSetting rvm;
    public List<MacroKeybind> xwl;
    public TextField st;
    public float rjg;
    public int xzd;
    public int bez;

    public MacroEditorScreen(MacroListWidget var1, MacroListSetting var2) {
        super("Chat Macros");
        int var5 = -1452650556;
        this.ult = var1;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Chat Macros");
        this.st = new TextField();
        this.rjg = 0.0f;
        this.xzd = -1;
        this.bez = -1;
        this.rvm = var2;
        this.xwl = new ArrayList<MacroKeybind>();
        Iterator var3 = var2.du().iterator();
        block3: while (true) {
            var5 = 130612877;
            while (true) {
                switch ((var5 + 1677029146 + 418775496 ^ 0x56597A05) - 1377124512 - 44587348 ^ 0x170A5D1B) {
                    case -2146643958: {
                        this.st.mie(false);
                        return;
                    }
                }
                if (var3.hasNext()) {
                    MacroEntry var4 = (MacroEntry)var3.next();
                    this.xwl.add(new MacroKeybind(var4.ke, var4.upv));
                    continue block3;
                }
                var5 = 1085402142;
            }
            break;
        }
    }

    @Override
    public int yfv() {
        return 40;
    }

    @Override
    public int rvj() {
        return 550;
    }

    @Override
    public int hc() {
        return 500;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        var46 = -1490957189;
        var9 = this.rvj();
        var10 = this.hc();
        var11 = this.jld;
        var12 = this.hiqd;
        var13 = var3 + 7;
        var14 = new KryptonColor(160, 160, 165);
        var10000 = var1;
        var10001 = 0;
        var10002 = new StringBuilder("\ue068\u606e\u406f\u406f\u206e\u806e\u606e");
        block15: while (true) {
            var46 = 1439987700;
            while (true) {
                block37: {
                    switch ((var46 ^ 1853807891) + 1476603209 ^ 1896701439 ^ 1225463243 ^ 537155927 ^ 872832865) {
                        case -1492511890: {
                            var64 = var10002;
                            if (var10001 >= 7) ** GOTO lbl23
                            var146 = (var10002.charAt(var10001) ^ 220) + 16;
                            var147 = (char)((((var146 & 61440) >> 12 | var146 << 4) ^ 6) + 9);
                            var10002.setCharAt(var10001, (char)((((var146 & 61440) >> 12 | var146 << 4) ^ 6) + 9));
                            ++var10001;
                            break block37;
lbl23:
                            // 1 sources

                            var46 = 179944802;
                            break;
                        }
                        default: {
                            var64 = var10002;
                            if (var10001 < 7) {
                                var105 = var10002.charAt(var10001) ^ 20 ^ 118;
                                var106 = (char)(((var105 & 61440) >> 12 | var105 << 4) - 29 - 68);
                                var10002.setCharAt(var10001, (char)(((var105 & 61440) >> 12 | var105 << 4) - 29 - 68));
                                ++var10001;
                                continue block15;
                            }
                            var46 = -1741357424;
                        }
                    }
                    switch (((var46 + 1431562881 ^ 1158082784) + 944443675 + 174324419 ^ 1004481981) + 1648307967) {
                        default: {
                            var10000.gh(var64.toString(), var11 + var9 - 160, var13, var14);
                            var15 = var12 + 75;
                            var16 = 35;
                            var17 = var12 + var10 - 50;
                            var18 = new KryptonColor(245, 245, 245);
                            var19 = new KryptonColor(255, 255, 255);
                            var20 = 0;
                            block17: while (true) {
                                var46 = -629050558;
                                block18: while (true) {
                                    switch (((var46 ^ 1407248974) + 2065617440 ^ 1772520441) - 1862340095 + 1498217501 - 1432529944) {
                                        case 34613979: {
                                            if (var20 < this.xwl.size()) {
                                                var48 = var15 + var20 * var16 - (int)this.rjg;
                                                var46 = var48 + var16 >= var12 + 60 ? (var48 > var17 ? -1167860811 : -1063513458) : -1167860811;
                                                while (true) {
                                                    switch ((var46 + 387726001 - 657362499 ^ 1318709991) + 510313754 - 1632536622 - 304152437) {
                                                        default: {
                                                            ++var20;
                                                            continue block17;
                                                        }
                                                        case -1458859630: 
                                                    }
                                                    var22 = this.xwl.get(var20);
                                                    var49 = var20 == this.xzd;
                                                    var50 = this.st.lso() != false ? var49 : false;
                                                    var25 = var49 != false ? ColorUtil.ruo(50, 1) : new KryptonColor(25, 25, 30, 255);
                                                    var1.ncd(var25, var11 + 15, var48, var11 + var9 - 15, var48 + var16 - 5, 4.0, 4.0, 4.0, 4.0);
                                                    var51 = var11 + 20;
                                                    var52 = var9 - 195;
                                                    var28 = var48 + 3;
                                                    var29 = var16 - 11;
                                                    var1.ncd(new KryptonColor(20, 20, 25, 255), var51, var28, var51 + var52, var28 + var29, 3.0, 3.0, 3.0, 3.0);
                                                    if (var50) {
                                                        this.st.iwk(var1, var51 + 5, var28 + 5);
                                                    } else {
                                                        var30 = var22.ke;
                                                        var31 = var52 - 10;
                                                        var46 = var1.yuj(var30) > (double)var31 ? -472810918 : 426026735;
                                                        block20: while (true) {
                                                            switch (((var46 ^ 163431066) + 1086031389 ^ 2073896649) + 1690599682 - 841477741 ^ 536212693) {
                                                                default: {
                                                                    var44 = var30;
                                                                    var77 = new StringBuilder().append(var44);
                                                                    var138 = new StringBuilder("\ua0c2\ua0c2\ua0c2");
                                                                    for (var96 = 0; var96 < 3; ++var96) {
                                                                        var161 = var138.charAt(var96);
                                                                        var10006 = (var161 & 65472) >> 6;
                                                                        var162 = (((var161 & 65472) >> 6 | var161 << 10) ^ 113) - 74 + 216;
                                                                        var184 = ((((var161 & 65472) >> 6 | var161 << 10) ^ 113) - 74 + 216 & 65472) >> 6;
                                                                        var161 = (char)((((var10006 | var161 << 10) ^ 113) - 74 + 216 & 65472) >> 6 | (((var161 & 65472) >> 6 | var161 << 10) ^ 113) - 74 + 216 << 10);
                                                                        var138.setCharAt(var96, (char)(var184 | var162 << 10));
                                                                    }
                                                                    if (var1.yuj(var77.append(var138.toString()).toString()) > (double)var31 && var30.length() > 1) {
                                                                        var30 = var30.substring(0, var30.length() - 1);
                                                                        var46 = -472810918;
                                                                        continue block20;
                                                                    }
                                                                    var45 = var30;
                                                                    var60 = new StringBuilder().append(var45);
                                                                    var10002 = new StringBuilder("\u0567\u0567\u0567");
                                                                    for (var10001 = 0; var10001 < 3; ++var10001) {
                                                                        var141 = ((var10002.charAt(var10001) ^ 72) + 113 ^ 83) - 51;
                                                                        var142 = (char)((var141 & 65504) >> 5 | var141 << 11);
                                                                        var10002.setCharAt(var10001, (char)((var141 & 65504) >> 5 | var141 << 11));
                                                                    }
                                                                    var30 = var60.append(var10002.toString()).toString();
                                                                    var46 = 426026735;
                                                                    continue block20;
                                                                }
                                                                case 1129556517: 
                                                            }
                                                            break;
                                                        }
                                                        var1.gh(var30, var51 + 5, var28 + 5, var18);
                                                    }
                                                    var53 = var11 + var9 - 165;
                                                    var54 = 110;
                                                    var32 = var48 + 3;
                                                    var33 = var16 - 11;
                                                    var34 = this.bez == var20;
                                                    var35 = var34 != false ? ColorUtil.ruo(120, 1) : new KryptonColor(50, 50, 55, 255);
                                                    var1.ncd(var35, var53, var32, var53 + var54, var32 + var33, 3.0, 3.0, 3.0, 3.0);
                                                    if (!var34) {
                                                        var63 = InputUtil.zbg(var22.upv);
                                                    } else {
                                                        var80 = new StringBuilder("\u2493\u2493\u2493");
                                                        for (var61 = 0; var61 < 3; ++var61) {
                                                            var101 = var80.charAt(var61) - 147;
                                                            var166 = (var101 & 65472) >> 6;
                                                            var102 = ((var101 & 65472) >> 6 | var101 << 10) - 21;
                                                            var167 = (((var101 & 65472) >> 6 | var101 << 10) - 21 & 32768) >> 15;
                                                            var103 = (char)((((var166 | var101 << 10) - 21 & 32768) >> 15 | ((var101 & 65472) >> 6 | var101 << 10) - 21 << 1) - 200);
                                                            var80.setCharAt(var61, (char)((var167 | var102 << 1) - 200));
                                                        }
                                                        var63 = var80.toString();
                                                    }
                                                    var36 = var63;
                                                    var37 = var1.yuj(var36);
                                                    var1.gh(var36, (double)var53 + ((double)var54 - var37) / 2.0, var32 + 5, var18);
                                                    var39 = var11 + var9 - 45;
                                                    var40 = var48 + 3;
                                                    var41 = var16 - 11;
                                                    var1.ncd(new KryptonColor(180, 50, 50, 255), var39, var40, var39 + var41, var40 + var41, 3.0, 3.0, 3.0, 3.0);
                                                    var42 = var1.yuj("X");
                                                    var1.gh("X", (double)(var39 + var41 / 2) - var42 / 2.0, var40 + 5, var19);
                                                    var46 = -1167860811;
                                                }
                                            }
                                            var46 = 2076354177;
                                            continue block18;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            var20 = var12 + var10 - 40;
                            var1.ncd(ColorUtil.ruo(255, 1), var11 + 20, var20, var11 + 140, var20 + 28, 5.0, 5.0, 5.0, 5.0);
                            var10002 = new StringBuilder("\u28ef\u6eef\u6eef\ue6ee\u40ef\u68ef\u6cef\u8aef\u84ef");
                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                var110 = var10002.charAt(var10001) ^ 52 ^ 218;
                                var169 = (var110 & 32768) >> 15;
                                var111 = (var110 & 32768) >> 15 | var110 << 1;
                                var170 = (((var110 & 32768) >> 15 | var110 << 1) & 64512) >> 10;
                                var112 = (char)((((var169 | var110 << 1) & 64512) >> 10 | ((var110 & 32768) >> 15 | var110 << 1) << 6) - 83);
                                var10002.setCharAt(var10001, (char)((var170 | var111 << 6) - 83));
                            }
                            var21 = var1.yuj(var10002.toString());
                            var10002 = new StringBuilder("\u1008\u4006\u4006\n\ud008\u1006\u3006\u2007\uf006");
                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                var115 = var10002.charAt(var10001) + 213 + 83 - 246 ^ 62;
                                var116 = (char)((var115 & 61440) >> 12 | var115 << 4);
                                var10002.setCharAt(var10001, (char)((var115 & 61440) >> 12 | var115 << 4));
                            }
                            var1.gh(var10002.toString(), (double)(var11 + 80) - var21 / 2.0, var20 + 7, var18);
                            var23 = var11 + var9 - 100;
                            var1.ncd(ColorUtil.ruo(255, 1), var23, var20, var23 + 80, var20 + 28, 5.0, 5.0, 5.0, 5.0);
                            var10002 = new StringBuilder("\u0406\u0726\u0656\u0766");
                            for (var10001 = 0; var10001 < 4; ++var10001) {
                                var119 = var10002.charAt(var10001);
                                var172 = (var119 & 65534) >> 1;
                                var120 = (((var119 & 65534) >> 1 | var119 << 15) ^ 217) + 56 - 122;
                                var173 = ((((var119 & 65534) >> 1 | var119 << 15) ^ 217) + 56 - 122 & 65528) >> 3;
                                var119 = (char)((((var172 | var119 << 15) ^ 217) + 56 - 122 & 65528) >> 3 | (((var119 & 65534) >> 1 | var119 << 15) ^ 217) + 56 - 122 << 13);
                                var10002.setCharAt(var10001, (char)(var173 | var120 << 13));
                            }
                            var24 = var1.yuj(var10002.toString());
                            var10002 = new StringBuilder("\ud813\u0811\uc010\u6811");
                            for (var10001 = 0; var10001 < 4; ++var10001) {
                                var124 = var10002.charAt(var10001);
                                var125 = (char)((((var124 & 63488) >> 11 | var124 << 5) - 143 ^ 213) - 67 - 163);
                                var10002.setCharAt(var10001, (char)((((var124 & 63488) >> 11 | var124 << 5) - 143 ^ 213) - 67 - 163));
                            }
                            var1.gh(var10002.toString(), (double)(var23 + 40) - var24 / 2.0, var20 + 7, var18);
                            var26 = var23 - 90;
                            var1.ncd(new KryptonColor(60, 60, 65, 255), var26, var20, var26 + 80, var20 + 28, 5.0, 5.0, 5.0, 5.0);
                            var10002 = new StringBuilder("\ud689\ud6a7\ud6b4\ud6a9\ud6ab\ud6b2");
                            for (var10001 = 0; var10001 < 6; ++var10001) {
                                var128 = var10002.charAt(var10001);
                                var175 = (var128 & 65024) >> 9;
                                var129 = ((var128 & 65024) >> 9 | var128 << 7) + 125 + 152;
                                var176 = (((var128 & 65024) >> 9 | var128 << 7) + 125 + 152 & 65408) >> 7;
                                var128 = (char)((((var175 | var128 << 7) + 125 + 152 & 65408) >> 7 | ((var128 & 65024) >> 9 | var128 << 7) + 125 + 152 << 9) - 73);
                                var10002.setCharAt(var10001, (char)((var176 | var129 << 9) - 73));
                            }
                            var27 = var1.yuj(var10002.toString());
                            var10002 = new StringBuilder("\u75a1\u93a1\ua0a1\u95a1\u97a1\u9ea1");
                            for (var10001 = 0; var10001 < 6; ++var10001) {
                                var133 = var10002.charAt(var10001) ^ 161;
                                var136 = (char)(((((((var133 & 65504) >> 5 | var133 << 11) & 65472) >> 6 | ((var133 & 65504) >> 5 | var133 << 11) << 10) & 57344) >> 13 | ((((var133 & 65504) >> 5 | var133 << 11) & 65472) >> 6 | ((var133 & 65504) >> 5 | var133 << 11) << 10) << 3) - 50);
                                var10002.setCharAt(var10001, (char)(((((((var133 & 65504) >> 5 | var133 << 11) & 65472) >> 6 | ((var133 & 65504) >> 5 | var133 << 11) << 10) & 57344) >> 13 | ((((var133 & 65504) >> 5 | var133 << 11) & 65472) >> 6 | ((var133 & 65504) >> 5 | var133 << 11) << 10) << 3) - 50));
                            }
                            var1.gh(var10002.toString(), (double)(var26 + 40) - var27 / 2.0, var20 + 7, var18);
                            return;
                        }
                        case 857814897: 
                    }
                    var10000.gh(var64.toString(), var11 + 25, var13, var14);
                    var10000 = var1;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u3f28\u9f29\u5f2b\uef29\u5f2a\u2f2a\ucf29");
                }
                var46 = 1568009520;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var25 = -2139172389;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.jld;
        int var8 = this.hiqd;
        int var9 = var8 + var6 - 40;
        int var10 = var7 + var5 - 100;
        int var11 = var10 - 90;
        if (this.dgj(var3, var4, var10, var9, 80, 28)) {
            this.ghx();
            return true;
        }
        var25 = -1351533636;
        block27: while (true) {
            switch ((var25 + 430447601 + 1142974724 + 139534648 ^ 0x48FA49A2 ^ 0x4717D2DE) + 876127061) {
                case -1423861079: {
                    if (this.dgj(var3, var4, var7 + 20, var9, 120, 28) && this.xwl.size() < 50) {
                        List<MacroKeybind> var10000 = this.xwl;
                        boolean var10001 = false;
                        StringBuilder var10002 = new StringBuilder("New Macro");
                        var10000.add(new MacroKeybind("New Macro", -1));
                        this.xzd = this.xwl.size() - 1;
                        TextField var32 = this.st;
                        var10001 = false;
                        var10002 = new StringBuilder("New Macro");
                        var32.omw("New Macro");
                        this.st.yd();
                        this.st.mie(true);
                        this.bez = -1;
                        return true;
                    }
                    var25 = -1620062043;
                    continue block27;
                }
                case 1050513667: {
                    if (this.bez >= 0 && this.bez < this.xwl.size()) {
                        this.cc(var1.method_74245(), this.bez);
                        this.xwl.get((int)this.bez).upv = var1.method_74245();
                        this.bez = -1;
                        return true;
                    }
                    var25 = -709145820;
                    continue block27;
                }
                default: {
                    if (this.dgj(var3, var4, var11, var9, 80, 28)) {
                        this.ghx();
                        return true;
                    }
                    var25 = 317441531;
                    continue block27;
                }
                case 1752305026: 
            }
            break;
        }
        int var12 = var8 + 65;
        int var13 = 35;
        int var14 = 0;
        block28: while (true) {
            var25 = 49863764;
            block29: while (true) {
                switch ((var25 ^ 0x4CF71308) - 1123251125 + 1461571872 - 1025811360 - 1560831069 + 1453554884) {
                    default: {
                        if (this.st.lso() && this.xzd >= 0) {
                            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
                            this.st.mie(false);
                            this.xzd = -1;
                        }
                        var25 = -1097452146;
                        continue block29;
                    }
                    case -1023280968: {
                        this.bez = -1;
                        return super.method_25402(var1, var2);
                    }
                    case 514892174: 
                }
                if (var14 < this.xwl.size()) {
                    int var15 = var12 + var14 * var13 - (int)this.rjg;
                    int var16 = var8 + var6 - 50;
                    var25 = var15 + var13 >= var8 + 60 ? (var15 > var16 ? -1962853406 : -454376178) : -1962853406;
                    block30: while (true) {
                        switch ((var25 + 1676653221 ^ 0x3A4DE248) + 1791530080 + 1929376653 + 244411949 ^ 0x7C7936B5) {
                            case -1116851108: {
                                ++var14;
                                continue block28;
                            }
                        }
                        int var17 = var7 + var5 - 45;
                        int var18 = var13 - 11;
                        if (this.dgj(var3, var4, var17, var15 + 3, var18, var18)) {
                            this.xwl.remove(var14);
                            if (this.xzd == var14) {
                                this.xzd = -1;
                                this.st.mie(false);
                                var25 = -1085594153;
                            } else {
                                var25 = -2101175083;
                            }
                        } else {
                            var25 = -1612986685;
                        }
                        block31: while (true) {
                            switch ((var25 + 75806831 + 1732705616 ^ 0x38F6591B ^ 0x5B74C6A9) + 1796533159 - 1207280714) {
                                default: {
                                    int var19 = var7 + var5 - 165;
                                    int var20 = 110;
                                    int var21 = var13 - 11;
                                    if (this.dgj(var3, var4, var19, var15 + 3, var20, var21)) {
                                        if (this.st.lso() && this.xzd >= 0) {
                                            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
                                            this.st.mie(false);
                                        }
                                        var25 = 1336798891;
                                    } else {
                                        var25 = 473344852;
                                    }
                                    block32: while (true) {
                                        switch (((var25 ^ 0x3932636F) - 1931127524 + 25719026 + 1410344536 ^ 0x769EB7D4) + 973128881) {
                                            default: {
                                                this.bez = var14;
                                                var25 = 1817141805;
                                                continue block32;
                                            }
                                            case -1424177114: {
                                                int var22 = var7 + 20;
                                                int var23 = var5 - 195;
                                                int var24 = var13 - 11;
                                                if (this.dgj(var3, var4, var22, var15 + 3, var23, var24)) {
                                                    this.bez = -1;
                                                    var25 = this.xzd == var14 ? (!this.st.lso() ? -1525619616 : 592359857) : -1525619616;
                                                    block33: while (true) {
                                                        switch ((var25 - 15039400 ^ 0x25CED956) - 791703386 + 368296884 - 2041759857 + 462564169) {
                                                            case -1874155887: {
                                                                return true;
                                                            }
                                                            default: {
                                                                this.xzd = var14;
                                                                this.st.omw(this.xwl.get((int)var14).ke);
                                                                this.st.yd();
                                                                this.st.mie(true);
                                                                var25 = 592359857;
                                                                continue block33;
                                                            }
                                                            case 176711968: 
                                                        }
                                                        if (this.st.lso() && this.xzd >= 0) {
                                                            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
                                                        }
                                                        var25 = 929870177;
                                                    }
                                                }
                                                var25 = -1962853406;
                                                continue block30;
                                            }
                                            case 1770295983: {
                                                if (this.bez == var14) {
                                                    this.bez = -1;
                                                    var25 = 1817141805;
                                                    continue block32;
                                                }
                                                var25 = 392744450;
                                                continue block32;
                                            }
                                            case 2070224685: 
                                        }
                                        break;
                                    }
                                    return true;
                                }
                                case -1527324904: {
                                    return true;
                                }
                                case -1339288445: {
                                    if (this.xzd > var14) {
                                        --this.xzd;
                                    }
                                    var25 = -1085594153;
                                    continue block31;
                                }
                                case 1074914984: {
                                    if (this.bez > var14) {
                                        --this.bez;
                                    }
                                    var25 = 1988710986;
                                    continue block31;
                                }
                                case 1806928769: 
                            }
                            if (this.bez == var14) {
                                this.bez = -1;
                                var25 = 1988710986;
                                continue;
                            }
                            var25 = 329534266;
                        }
                        break;
                    }
                }
                var25 = -40867227;
            }
            break;
        }
    }

    public void ghx() {
        int var4 = 1230130731;
        if (this.st.lso() && this.xzd >= 0) {
            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
        }
        ArrayList<MacroEntry> var1 = new ArrayList<MacroEntry>();
        Iterator<MacroKeybind> var2 = this.xwl.iterator();
        block3: while (true) {
            var4 = 620369875;
            while (true) {
                switch (var4 - 1752872675 + 712318123 ^ 0x773AAB00 ^ 0x414B8B0C ^ 0x7FC01CBC ^ 0x7B535B2A) {
                    default: {
                        this.rvm.pzy(var1);
                        this.ult.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return;
                    }
                    case -736749055: 
                }
                if (var2.hasNext()) {
                    MacroKeybind var3 = var2.next();
                    if (var3.ke.isEmpty()) continue block3;
                    var1.add(new MacroEntry(var3.ke, var3.upv));
                    continue block3;
                }
                var4 = -967426484;
            }
            break;
        }
    }

    public void commit() {
        if (this.st.lso() && this.xzd >= 0 && this.xzd < this.xwl.size()) {
            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
        }
        ArrayList<MacroEntry> var1 = new ArrayList<MacroEntry>();
        Iterator<MacroKeybind> iterator = this.xwl.iterator();
        while (iterator.hasNext()) {
            MacroKeybind var3;
            MacroKeybind var4 = var3 = iterator.next();
            if (var4.ke.isEmpty()) continue;
            var1.add(new MacroEntry(var4.ke, var4.upv));
        }
        this.rvm.pzy(var1);
    }

    public void method_25419() {
        try {
            this.commit();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        super.method_25419();
    }

    public void method_25432() {
        try {
            this.commit();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        super.method_25432();
    }

    public void cc(int var1, int var2) {
        int var4 = -1096556817;
        if (var1 != -1) {
            int var3 = 0;
            block4: while (true) {
                var4 = -1203676105;
                block5: while (true) {
                    switch ((var4 + 1950059862 ^ 0x28E80DD0) + 131408360 + 301761949 + 269119604 - 658885682) {
                        case 120270884: {
                            if (var3 < this.xwl.size()) {
                                if (var3 != var2 && this.xwl.get((int)var3).upv == var1) {
                                    this.xwl.get((int)var3).upv = -1;
                                }
                                var4 = 69272303;
                                continue block5;
                            }
                            var4 = -632140863;
                            continue block5;
                        }
                        default: {
                            ++var3;
                            continue block4;
                        }
                        case 1761353870: 
                    }
                    break;
                }
                break;
            }
            return;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = -807698922;
        if (this.bez >= 0) {
            if (this.bez < this.xwl.size()) {
                if (var1.method_74228() == 256) {
                    this.bez = -1;
                    var2 = -345800568;
                } else {
                    var2 = 791133756;
                }
            } else {
                var2 = -1378347376;
            }
        } else {
            var2 = -1378347376;
        }
        block10: while (true) {
            switch ((var2 - 1455376843 - 502031831 - 2078651469 ^ 0x3C0EFDF9 ^ 0x7A1AACEA) - 251501947) {
                case -1379356657: {
                    return true;
                }
                case -329955785: {
                    if (var1.method_74228() == 256) {
                        if (this.st.lso() && this.xzd >= 0) {
                            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
                        }
                        var2 = 975458447;
                        continue block10;
                    }
                    var2 = -1208126755;
                    continue block10;
                }
                case 8986680: {
                    this.ghx();
                    return true;
                }
                case 1159162802: {
                    this.cc(var1.method_74228(), this.bez);
                    this.xwl.get((int)this.bez).upv = var1.method_74228();
                    this.bez = -1;
                    var2 = -345800568;
                    continue block10;
                }
                case 1161989089: {
                    this.st.mie(false);
                    this.xzd = -1;
                    return true;
                }
                case 1700231931: {
                    if (var1.method_74228() == 257) {
                        if (this.xzd >= 0) {
                            this.xwl.get((int)this.xzd).ke = this.st.tl().trim();
                        }
                        var2 = 48618558;
                        continue block10;
                    }
                    var2 = 768559436;
                    continue block10;
                }
                default: {
                    if (var1.method_74228() == 259) {
                        this.xwl.get((int)this.bez).upv = -1;
                        this.bez = -1;
                        var2 = -345800568;
                        continue block10;
                    }
                    var2 = 43170861;
                    continue block10;
                }
                case 1814828755: {
                    return this.st.dg(var1);
                }
                case 1920647810: 
            }
            if (!this.st.lso()) {
                return super.method_25404(var1);
            }
            var2 = 584232276;
        }
    }

    public boolean method_25400(class_11905 var1) {
        int var2 = 1602487356;
        if (this.bez >= 0) {
            return true;
        }
        var2 = 1683897923;
        block3: while (true) {
            switch ((var2 + 288659040 - 1167833514 ^ 0x35D8ACEC) - 434232920 - 1991978516 - 1607376390) {
                case 700713891: {
                    if (!this.st.lso()) {
                        return super.method_25400(var1);
                    }
                    var2 = -1460113259;
                    continue block3;
                }
            }
            break;
        }
        return this.st.wto(var1);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var9 = Math.max(0, this.xwl.size() * 35 - 380);
        this.rjg = (float)Math.max(0.0, Math.min((double)var9, (double)this.rjg - var7 * 20.0));
        return true;
    }
}

