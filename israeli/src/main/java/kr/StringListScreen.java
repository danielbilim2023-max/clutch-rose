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
import java.util.List;
import kr.ColorUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import kr.StringListSetting;
import kr.StringListWidget;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class StringListScreen
extends KryptonScreen {
    protected StringListWidget on;
    public StringListSetting mz;
    public List<String> ag;
    public TextField st;
    public float rjg;
    public int xzd;

    public StringListScreen(StringListWidget var1, StringListSetting var2) {
        super(var2.getName() + " List");
        this.on = var1;
        String var3 = var2.getName();
        StringBuilder var10001 = new StringBuilder().append(var3);
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder(" List");
        this.st = new TextField();
        this.rjg = 0.0f;
        this.xzd = -1;
        this.mz = var2;
        this.ag = new ArrayList<String>(var2.jk());
        this.st.mie(false);
    }

    @Override
    public int yfv() {
        return 40;
    }

    @Override
    public int rvj() {
        return 450;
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
        var23 = -1628832926;
        var9 = var3 + 19;
        var10 = 30;
        var11 = 0;
        block16: while (true) {
            var23 = -798591868;
            block17: while (true) {
                switch (((var23 ^ 144857565 ^ 966977613) - 1910190676 ^ 644362544) + 414382273 - 287419323) {
                    case 1366618358: {
                        if (var11 < this.ag.size()) {
                            var25 = var9 + var11 * var10 - (int)this.rjg;
                            var23 = var25 >= this.hiqd + 50 ? (var25 > this.hiqd + this.hc() - 100 ? 1698511854 : -1170558031) : 1698511854;
                            block18: while (true) {
                                switch (((var23 ^ 1222227127) - 997764016 ^ 1256764981 ^ 617706013) - 694502019 - 1410531740) {
                                    default: {
                                        var35 = false;
                                        break;
                                    }
                                    case 517596002: {
                                        ++var11;
                                        continue block16;
                                    }
                                    case 1541102431: {
                                        if (var11 != this.xzd) {
                                            var23 = 579630598;
                                            continue block18;
                                        }
                                        var35 = true;
                                    }
                                }
                                var13 = var35;
                                var26 = this.st.lso() != false ? var13 : false;
                                var27 = var13 != false ? ColorUtil.ruo(50, 1) : new KryptonColor(25, 25, 30, 255);
                                var1.ncd(var27, this.jld + 20, var25, this.jld + this.rvj() - 45, var25 + var10 - 5, 4.0, 4.0, 4.0, 4.0);
                                if (var26) {
                                    this.st.iwk(var1, this.jld + 23, var25 + 5);
                                    var23 = 816466219;
                                } else {
                                    var23 = -1728237423;
                                }
                                while (true) {
                                    switch (((var23 ^ 385983240 ^ 1321787357) + 2083033644 ^ 93338302) - 1621228013 + 1769142061) {
                                        default: {
                                            var28 = this.jld + this.rvj() - 35;
                                            var29 = 25;
                                            var1.ncd(new KryptonColor(180, 50, 50, 255), var28, var25, var28 + var29, var25 + var29, 3.0, 3.0, 3.0, 3.0);
                                            var1.gh("X", var28 + 6, var25 + 5, new KryptonColor(255, 255, 255));
                                            var23 = 1698511854;
                                            continue block18;
                                        }
                                        case 1100866062: 
                                    }
                                    var1.gh(this.ag.get(var11), this.jld + 23, var25 + 5, new KryptonColor(245, 245, 245));
                                    var23 = 816466219;
                                }
                                break;
                            }
                        }
                        var23 = -277632464;
                        continue block17;
                    }
                }
                break;
            }
            break;
        }
        var11 = this.hiqd + this.hc() - 35;
        var1.ncd(ColorUtil.ruo(255, 1), this.jld + 20, var11, this.jld + 120, var11 + 25, 5.0, 5.0, 5.0, 5.0);
        var10002 = new StringBuilder("\u2228\u25c8\u25c8\u1e48\u1fa8\u2468\u25a8\u2488");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var55 = var10002.charAt(var10001) + 120;
            var10005 = (var55 & 64512) >> 10;
            var56 = (var55 & 64512) >> 10 | var55 << 6;
            var97 = (((var55 & 64512) >> 10 | var55 << 6) & 63488) >> 11;
            var57 = (char)((((var10005 | var55 << 6) & 63488) >> 11 | ((var55 & 64512) >> 10 | var55 << 6) << 5) - 57 ^ 157);
            var10002.setCharAt(var10001, (char)((var97 | var56 << 5) - 57 ^ 157));
        }
        var12 = var1.yuj(var10002.toString());
        var10002 = new StringBuilder("\u114f\u4151\u4151\u0155\u514e\u3150\u5151\u2150");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var60 = (var10002.charAt(var10001) - 246 ^ 245) - 168;
            var98 = (var60 & 65024) >> 9;
            var61 = (var60 & 65024) >> 9 | var60 << 7;
            var99 = (((var60 & 65024) >> 9 | var60 << 7) & 65528) >> 3;
            var62 = (char)(((var98 | var60 << 7) & 65528) >> 3 | ((var60 & 65024) >> 9 | var60 << 7) << 13);
            var10002.setCharAt(var10001, (char)(var99 | var61 << 13));
        }
        var1.gh(var10002.toString(), (double)(this.jld + 70) - var12 / 2.0, var11 + 5, new KryptonColor(245, 245, 245));
        var14 = this.hiqd + this.hc() - 35;
        var15 = 80;
        var16 = 25;
        var17 = this.jld + this.rvj() - var15 - 20;
        var18 = var17 - var15 - 10;
        var1.ncd(ColorUtil.ruo(255, 1), var17, var14, var17 + var15, var14 + var16, 5.0, 5.0, 5.0, 5.0);
        var10002 = new StringBuilder("\uc0a4\u40a8\u80ad\u40a9");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var65 = (var10002.charAt(var10001) ^ 240) - 10;
            var100 = (var65 & 65535) >> 0;
            var66 = (var65 & 65535) >> 0 | var65 << 16;
            var101 = (((var65 & 65535) >> 0 | var65 << 16) & 49152) >> 14;
            var67 = (char)((((var100 | var65 << 16) & 49152) >> 14 | ((var65 & 65535) >> 0 | var65 << 16) << 2) - 216);
            var10002.setCharAt(var10001, (char)((var101 | var66 << 2) - 216));
        }
        var19 = var1.yuj(var10002.toString());
        var10000 = var1;
        var10001 = 0;
        var10002 = new StringBuilder("\u039f\u03d7\u042b\u03e7");
        block23: while (true) {
            var23 = -1969275927;
            while (true) {
                block31: {
                    switch (var23 + 261440264 + 841519716 + 675503918 + 185039757 ^ 1958746135 ^ 11570625) {
                        case -1948812858: {
                            var42 = var10002;
                            if (var10001 < 4) {
                                var81 = var10002.charAt(var10001);
                                var107 = (var81 & 32768) >> 15;
                                var82 = ((var81 & 32768) >> 15 | var81 << 1) - 103 + 105;
                                var108 = (((var81 & 32768) >> 15 | var81 << 1) - 103 + 105 & 65528) >> 3;
                                var81 = (char)((((var107 | var81 << 1) - 103 + 105 & 65528) >> 3 | ((var81 & 32768) >> 15 | var81 << 1) - 103 + 105 << 13) - 149);
                                var10002.setCharAt(var10001, (char)((var108 | var82 << 13) - 149));
                                ++var10001;
                                continue block23;
                            }
                            var23 = 711499484;
                            break;
                        }
                        default: {
                            var42 = var10002;
                            if (var10001 >= 6) ** GOTO lbl119
                            var70 = var10002.charAt(var10001) ^ 30;
                            var73 = (char)(((((((var70 & 65408) >> 7 | var70 << 9) & 49152) >> 14 | ((var70 & 65408) >> 7 | var70 << 9) << 2) & 65534) >> 1 | ((((var70 & 65408) >> 7 | var70 << 9) & 49152) >> 14 | ((var70 & 65408) >> 7 | var70 << 9) << 2) << 15) + 228);
                            var10002.setCharAt(var10001, (char)(((((((var70 & 65408) >> 7 | var70 << 9) & 49152) >> 14 | ((var70 & 65408) >> 7 | var70 << 9) << 2) & 65534) >> 1 | ((((var70 & 65408) >> 7 | var70 << 9) & 49152) >> 14 | ((var70 & 65408) >> 7 | var70 << 9) << 2) << 15) + 228));
                            ++var10001;
                            break block31;
lbl119:
                            // 1 sources

                            var23 = 238151589;
                        }
                    }
                    switch (((var23 ^ 1738175736) - 2124090802 + 2145285083 + 1264778442 ^ 276057297) - 1971350514) {
                        default: {
                            var10000.gh(var42.toString(), (double)(var17 + var15 / 2) - var19 / 2.0, var14 + 5, new KryptonColor(245, 245, 245));
                            var1.ncd(new KryptonColor(60, 60, 65, 255), var18, var14, var18 + var15, var14 + var16, 5.0, 5.0, 5.0, 5.0);
                            var10000 = var1;
                            var10001 = 0;
                            var10002 = new StringBuilder("\ud7e1\udf61\ue2a1\udfe1\ue061\ue221");
                            break;
                        }
                        case 816139919: {
                            var21 = var10000.yuj(var42.toString());
                            var10002 = new StringBuilder("\u58c8\u1cc8\u02c8\u18c8\u14c8\u06c8");
                            for (var10001 = 0; var10001 < 6; ++var10001) {
                                var77 = (var10002.charAt(var10001) ^ 27) - 210;
                                var105 = (var77 & 65024) >> 9;
                                var78 = ((var77 & 65024) >> 9 | var77 << 7) ^ 239;
                                var106 = ((((var77 & 65024) >> 9 | var77 << 7) ^ 239) & 65535) >> 0;
                                var79 = (char)((((var105 | var77 << 7) ^ 239) & 65535) >> 0 | (((var77 & 65024) >> 9 | var77 << 7) ^ 239) << 16);
                                var10002.setCharAt(var10001, (char)(var106 | var78 << 16));
                            }
                            var1.gh(var10002.toString(), (double)(var18 + var15 / 2) - var21 / 2.0, var14 + 5, new KryptonColor(245, 245, 245));
                            return;
                        }
                    }
                }
                var23 = 1746694036;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var20 = 1768096893;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.hiqd + var6 - 35;
        int var8 = 80;
        int var9 = 25;
        int var10 = this.jld + var5 - var8 - 20;
        int var11 = var10 - var8 - 10;
        if (this.dgj(var3, var4, var10, var7, var8, var9)) {
            if (this.st.lso() && this.xzd >= 0) {
                this.ag.set(this.xzd, this.st.tl().trim());
            }
            var20 = -1349638385;
        } else {
            var20 = -1012434009;
        }
        block18: while (true) {
            switch (((var20 - 1074719003 - 1671526510 ^ 0x467DE4F5) + 1675841907 ^ 0x65D3D7D) - 2134924688) {
                case 949875211: {
                    this.mz.ob(this.ag);
                    this.on.lr.method_1507((class_437)KryptonClient.euq.eag);
                    return true;
                }
                case 1005784979: {
                    if (this.dgj(var3, var4, var11, var7, var8, var9)) {
                        this.on.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var20 = -722211848;
                    continue block18;
                }
            }
            break;
        }
        int var12 = this.hiqd + var6 - 35;
        if (this.dgj(var3, var4, this.jld + 20, var12, 100, 25) && this.ag.size() < 50) {
            List<String> var10000 = this.ag;
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("New User");
            var10000.add("New User");
            this.xzd = this.ag.size() - 1;
            TextField var26 = this.st;
            var10001 = false;
            var10002 = new StringBuilder("New User");
            var26.omw("New User");
            this.st.yd();
            this.st.mie(true);
            int var21 = Math.max(0, this.ag.size() * 30 - 350);
            this.rjg = var21;
            return true;
        }
        int var13 = this.hiqd + 60;
        int var14 = 30;
        int var15 = 0;
        block19: while (true) {
            var20 = -1146721730;
            block20: while (true) {
                switch ((var20 + 522774826 ^ 0xD8885C7 ^ 0x64AC8D99) - 97423331 + 1224263906 ^ 0x30744CC) {
                    case -1926412973: {
                        return super.method_25402(var1, var2);
                    }
                    case -200093447: {
                        if (var15 < this.ag.size()) {
                            int var16 = var13 + var15 * var14 - (int)this.rjg;
                            var20 = var16 >= this.hiqd + 50 ? (var16 > this.hiqd + var6 - 100 ? 149538394 : 912041341) : 149538394;
                            block21: while (true) {
                                switch ((var20 + 2079639596 + 2022925129 + 1437713585 ^ 0xFBEDA07) + 1229980515 - 18177736) {
                                    default: {
                                        ++var15;
                                        continue block19;
                                    }
                                    case -681380801: 
                                }
                                int var17 = this.jld + var5 - 35;
                                int var18 = var16 + 5;
                                int var19 = 20;
                                if (this.dgj(var3, var4, var17, var18, var19, var19)) {
                                    this.ag.remove(var15);
                                    if (this.xzd == var15) {
                                        this.xzd = -1;
                                        this.st.mie(false);
                                        var20 = -1993752692;
                                    } else {
                                        var20 = 1438625386;
                                    }
                                } else {
                                    var20 = -746699379;
                                }
                                block22: while (true) {
                                    switch ((var20 ^ 0x463BE1FD ^ 0x55758BFF) - 1415211531 + 2086927766 + 786183692 - 713623591) {
                                        default: {
                                            if (this.st.lso() && this.xzd >= 0) {
                                                this.ag.set(this.xzd, this.st.tl().trim());
                                            }
                                            var20 = -1298629034;
                                            continue block22;
                                        }
                                        case -960194818: {
                                            return true;
                                        }
                                        case -900565123: {
                                            return true;
                                        }
                                        case -835529276: {
                                            this.xzd = var15;
                                            this.st.omw(this.ag.get(var15));
                                            this.st.yd();
                                            this.st.mie(true);
                                            var20 = -1900291057;
                                            continue block22;
                                        }
                                        case -326307585: {
                                            if (!this.dgj(var3, var4, this.jld + 20, var16, var5 - 65, var14 - 5)) {
                                                var20 = 149538394;
                                                continue block21;
                                            }
                                            if (this.xzd == var15) {
                                                if (!this.st.lso()) {
                                                    var20 = 1887936390;
                                                    continue block22;
                                                }
                                                var20 = -1900291057;
                                                continue block22;
                                            }
                                            var20 = 1887936390;
                                            continue block22;
                                        }
                                        case 1934525912: 
                                    }
                                    if (this.xzd > var15) {
                                        --this.xzd;
                                    }
                                    var20 = -1993752692;
                                }
                                break;
                            }
                        }
                        var20 = -1257487480;
                        continue block20;
                    }
                }
                if (this.st.lso() && this.xzd >= 0) {
                    this.ag.set(this.xzd, this.st.tl().trim());
                    this.st.mie(false);
                    this.xzd = -1;
                }
                var20 = 78829524;
            }
            break;
        }
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var9 = 30;
        int var10 = 350;
        int var11 = Math.max(0, this.ag.size() * var9 - var10);
        this.rjg = Math.max(0.0f, Math.min((float)var11, this.rjg - (float)(var7 * (double)var9)));
        return true;
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 274453988;
        if (var1.method_74228() == 256) {
            if (this.st.lso() && this.xzd >= 0) {
                this.ag.set(this.xzd, this.st.tl().trim());
            }
            var2 = -67860101;
        } else {
            var2 = -282585024;
        }
        block6: while (true) {
            switch ((var2 - 1845745157 ^ 0x4091F062 ^ 0x2A44E96 ^ 0x4AEB0DA7) - 1377204383 ^ 0x128F5498) {
                case -427412608: {
                    if (var1.method_74228() == 257) {
                        if (this.xzd >= 0) {
                            this.ag.set(this.xzd, this.st.tl().trim());
                        }
                        var2 = -82113061;
                        continue block6;
                    }
                    var2 = -1108986032;
                    continue block6;
                }
                default: {
                    return this.st.dg(var1);
                }
                case 557604734: {
                    this.st.mie(false);
                    this.xzd = -1;
                    return true;
                }
                case 563663646: {
                    this.mz.ob(this.ag);
                    this.on.lr.method_1507((class_437)KryptonClient.euq.eag);
                    return true;
                }
                case 627780689: 
            }
            if (!this.st.lso()) {
                return super.method_25404(var1);
            }
            var2 = -1127922967;
        }
    }

    public boolean method_25400(class_11905 var1) {
        return !this.st.lso() ? super.method_25400(var1) : this.st.wto(var1);
    }
}

