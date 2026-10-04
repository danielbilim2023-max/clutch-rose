/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 */
package kr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.ColorUtil;
import kr.GuiPanel;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.MathUtil;
import kr.Module;
import kr.NumberWidget;
import kr.RangeWidget;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class ModuleButton {
    public static int vys = 0x19191E;
    public static int pcy = 0xFFFFFF;
    public static int exf = 3947585;
    public static int ju = 0xB4B4B4;
    public static int ky = 7913215;
    public static int dz = 3947585;
    public static int mjs = 4286945;
    public static int oos = 0xB4B4B4;
    public float ce;
    public KryptonColor vz;
    public KryptonColor aeu;
    public List ikj;
    public GuiPanel kdw;
    public Module btm;
    public int krs;
    public boolean zo;
    public int ep;
    public KryptonColor og;
    public KryptonColor fo;
    public double za;
    public float qfl;
    public float yf;
    public boolean jng;
    public float pf;
    public int opp;

    public ModuleButton(GuiPanel var1, Module var2, int var3) {
        int var7 = 715605614;
        this.ce = 6.0f;
        this.vz = new KryptonColor(65, 105, 225);
        this.aeu = new KryptonColor(180, 180, 180);
        this.ikj = new ArrayList();
        this.za = 0.0;
        this.qfl = 0.0f;
        this.yf = 0.0f;
        this.jng = true;
        this.pf = 1.0f;
        this.opp = -1;
        this.kdw = var1;
        this.btm = var2;
        this.krs = var3;
        this.zo = false;
        this.ep = var1.ya();
        Iterator var4 = var2.getSettings().iterator();
        block3: while (true) {
            var7 = 856510531;
            block4: while (true) {
                switch ((var7 - 1247120226 - 2065587743 + 1727193759 ^ 0x509BC115 ^ 0x3F3E9823) + 1478487204) {
                    case 323550459: {
                        if (var4.hasNext()) {
                            Setting var5 = (Setting)var4.next();
                            SettingWidget var6 = SettingWidget.bto(this, var5, this.ep);
                            if (var6 != null) {
                                this.ikj.add(var6);
                            }
                            this.ep += var1.ya();
                            continue block3;
                        }
                        var7 = -754143960;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    public boolean mzt() {
        return this.jng;
    }

    public void jf(boolean var1) {
        this.jng = var1;
    }

    public void ii(RenderContext var1, int var2, int var3, float var4) {
        int var10 = 1643071448;
        float var5 = this.jng ? 1.0f : 0.0f;
        this.pf = (float)MathUtil.vep(var4 * 0.3f, this.pf, var5);
        if (!(this.pf < 0.01f)) {
            this.pge();
            Iterator var6 = this.ikj.iterator();
            block6: while (true) {
                var10 = 999147187;
                block7: while (true) {
                    switch (((var10 ^ 0x44AD6B23) - 527720690 ^ 0xCDE3D01) - 784348845 ^ 0x4C554735 ^ 0x5518BE09) {
                        case 1040171982: {
                            if (var6.hasNext()) {
                                SettingWidget var12 = (SettingWidget)var6.next();
                                var12.gau();
                                continue block6;
                            }
                            var10 = -2073990825;
                            continue block7;
                        }
                    }
                    break;
                }
                break;
            }
            this.ekn(var2, var3, var4);
            this.opp = this.kdw.nj.indexOf(this);
            int var11 = this.kdw.vt();
            int var7 = this.kdw.zy() + this.krs;
            int var8 = this.kdw.agm();
            int var9 = this.kdw.ya();
            this.ngf(var1, var11, var7, var8, var9);
            this.tbv(var1, var11, var7, var9);
            this.zmi(var1, var11, var7, var8, var9);
            if (this.zo) {
                this.vpg(var1, var2, var3, var4);
            }
            var10 = 1788712810;
            block8: while (true) {
                switch ((var10 + 986980501 - 1220014985 ^ 0x7EDA7649) - 2114000292 - 123417918 + 1769926634) {
                    case 109467463: {
                        if (this.udv(var2, var3) && !this.kdw.hw) {
                            KryptonClient.euq.eag.chx(this.btm.getDescription(), var2 + 20, var3 + 20);
                        }
                        var10 = -101011829;
                        continue block8;
                    }
                }
                break;
            }
            return;
        }
    }

    public void ekn(int var1, int var2, float var3) {
        float var4 = var3 * 0.05f;
        float var5 = this.udv(var1, var2) && !this.kdw.hw ? 0.5f : 0.0f;
        this.qfl = (float)MathUtil.wvk(this.qfl, var5, 0.03f, var4);
        float var6 = this.btm.isEnabled() ? 1.0f : 0.0f;
        this.yf = (float)MathUtil.wvk(this.yf, var6, 0.005f, var4);
        this.yf = (float)MathUtil.vwr(this.yf, 0.0, 1.0);
    }

    public void ngf(RenderContext var1, int var2, int var3, int var4, int var5) {
        boolean var10000;
        int var8;
        int var11 = -1387433878;
        int var6 = (int)(230.0f * this.pf);
        int var7 = var6 << 24 | 0x19191E;
        if (this.qfl > 0.01f) {
            int var9 = (int)(20.0f * this.pf);
            int var10 = var9 << 24 | 0xFFFFFF;
            var8 = ColorUtil.td(var7, var10, this.qfl);
        } else {
            var8 = var7;
        }
        var11 = -1576066471;
        block8: while (true) {
            switch ((var11 + 1524700951 ^ 0xD3410F6 ^ 0x2C67C134) + 1605735543 - 804768946 ^ 0x13F853A4) {
                case -1272594295: {
                    var10000 = false;
                    break block8;
                }
                default: {
                    if (this.opp == this.kdw.nj.size() - 1) {
                        var10000 = true;
                        break block8;
                    }
                    var11 = -26541165;
                    continue block8;
                }
            }
            break;
        }
        boolean var12 = var10000;
        if (var12) {
            if (!this.zo) {
                var1.afk(var8, var2, var3, var2 + var4, var3 + var5, 0.0, 0.0, 6.0, 6.0);
                var11 = -1337322681;
            } else {
                var11 = 1214061635;
            }
        } else {
            var11 = 1214061635;
        }
        block9: while (true) {
            switch (var11 + 1191259647 + 394387503 - 1208655677 ^ 0x5F24EDB1 ^ 0x1474B31D ^ 0x15372529) {
                default: {
                    if (this.opp > 0) {
                        int var13 = (int)(100.0f * this.pf);
                        var1.zl(var2 + 4, var3, var2 + var4 - 4, var3 + 1, var13 << 24 | 0x3C3C41);
                    }
                    var11 = -1779236477;
                    continue block9;
                }
                case -234091535: {
                    return;
                }
                case 11727025: {
                    if (var12) {
                        if (this.zo) {
                            var1.afk(var8, var2, var3, var2 + var4, var3 + var5, 0.0, 0.0, 0.0, 0.0);
                            var11 = -1337322681;
                            continue block9;
                        }
                        var11 = 12472664;
                        continue block9;
                    }
                    var11 = 12472664;
                    continue block9;
                }
                case 1230093260: 
            }
            var1.zl(var2, var3, var2 + var4, var3 + var5, var8);
            var11 = -1337322681;
        }
    }

    public void tbv(RenderContext var1, int var2, int var3, int var4) {
        int var12 = 1187593600;
        float var5 = 5.0f * this.yf * this.pf;
        if (!(var5 <= 0.1f)) {
            KryptonColor var10000;
            var12 = 1989849524;
            block3: while (true) {
                switch (var12 + 1640148766 - 813078837 + 603825857 + 1553993105 - 1735689819 ^ 0x334197DC) {
                    default: {
                        var10000 = this.vz;
                        break block3;
                    }
                    case -229744056: {
                        if (this.btm.isEnabled()) {
                            var10000 = this.kdw.fb(this.opp);
                            break block3;
                        }
                        var12 = 1542871373;
                        continue block3;
                    }
                }
                break;
            }
            KryptonColor var6 = var10000;
            int var7 = (int)(255.0f * this.pf);
            int var8 = (int)((float)this.aeu.ly() * this.pf);
            int var9 = var8 << 24 | 0xB4B4B4;
            int var10 = var7 << 24 | var6.jtr() << 16 | var6.kj() << 8 | var6.lgv();
            int var11 = ColorUtil.td(var9, var10, this.yf);
            var1.afk(var11, var2, var3 + 2, (float)var2 + var5, var3 + var4 - 2, 1.5, 1.5, 1.5, 1.5);
        }
    }

    public void zmi(RenderContext var1, int var2, int var3, int var4, int var5) {
        int var20;
        int var6 = var5 >> 1;
        int var7 = var3 + var6 - 6;
        int var8 = (int)(255.0f * this.pf);
        int var9 = (int)((float)this.aeu.ly() * this.pf);
        int var10 = ColorUtil.td(var9 << 24 | 0xB4B4B4, var8 << 24 | 0x78BEFF, this.yf);
        String var11 = this.btm.getName();
        var1.gh(var11, var2 + 10, var7, new KryptonColor(var10));
        int var12 = 12;
        int var13 = var2 + var4 - 40;
        int var14 = var3 + var6 - 6;
        int var15 = (int)(200.0f * this.pf);
        int var16 = (int)(100.0f * this.pf);
        int var17 = ColorUtil.td(var15 << 24 | 0x3C3C41, var16 << 24 | 0x4169E1, this.yf);
        var1.afk(var17, var13, var14, var13 + 24, var14 + var12, 6.0, 6.0, 6.0, 6.0);
        float var18 = (float)(var13 + 6) + 12.0f * this.yf;
        int var19 = ColorUtil.td(var8 << 24 | 0xB4B4B4, var8 << 24 | 0x78BEFF, this.yf);
        var1.uan(var19, var18, var14 + 6, 5.0);
        if (this.yf > 0.01f && (var20 = (int)(30.0f * this.pf * this.yf)) > 0) {
            var1.uan(var20 << 24 | 0x78BEFF, var18, var14 + 6, 8.0);
        }
    }

    public void pge() {
        int var4 = 1547007563;
        int var1 = this.kdw.ya();
        Iterator var2 = this.ikj.iterator();
        block3: while (true) {
            var4 = 697613588;
            while (true) {
                switch (((var4 + 523475967 - 1429712037 ^ 0x3EF277BD) - 279770659 ^ 0x9A4095E) + 768497128) {
                    case -1291163864: {
                        this.ep = var1;
                        return;
                    }
                }
                if (var2.hasNext()) {
                    SettingWidget var3 = (SettingWidget)var2.next();
                    if (!var3.svl.isVisible()) continue block3;
                    var3.krs = var1;
                    var1 += this.kdw.ya();
                    continue block3;
                }
                var4 = -642020702;
            }
            break;
        }
    }

    public void vpg(RenderContext var1, int var2, int var3, float var4) {
        int var7 = -1632399314;
        Iterator var5 = this.ikj.iterator();
        block3: while (true) {
            var7 = -75178446;
            while (true) {
                switch (var7 + 2038962238 + 499729588 - 632264242 + 1910007281 + 2057953531 - 1354110653) {
                    case -729137390: {
                        this.ho(var1);
                        return;
                    }
                }
                if (var5.hasNext()) {
                    SettingWidget var6 = (SettingWidget)var5.next();
                    if (!var6.svl.isVisible()) continue block3;
                    var6.dny(var1, var2, var3, var4);
                    continue block3;
                }
                var7 = -954447837;
            }
            break;
        }
    }

    public void ho(RenderContext var1) {
        int var6 = -769013534;
        Iterator var2 = this.ikj.iterator();
        block7: while (true) {
            var6 = -356164339;
            while (true) {
                switch ((var6 + 1058215286 + 531617343 ^ 0x1A10D847) + 337670330 - 1979107954 + 697875276) {
                    default: {
                        return;
                    }
                    case 458945049: 
                }
                if (var2.hasNext()) {
                    SettingWidget var3 = (SettingWidget)var2.next();
                    if (!var3.svl.isVisible()) continue block7;
                    var6 = 186093870;
                    block9: while (true) {
                        switch ((var6 + 1220607270 - 2126627623 ^ 0x240DD632 ^ 0x4C8E7655) + 2135469207 - 596141572) {
                            default: {
                                continue block7;
                            }
                            case 425046493: {
                                if (var3 instanceof NumberWidget) {
                                    NumberWidget var4 = (NumberWidget)var3;
                                    this.jee(var1, (double)var4.xpx() + Math.max(var4.rl, 2.5), (double)(var4.qrn() + var4.krs + var4.mmf()) + 27.5, var4.kvk);
                                    break;
                                }
                                var6 = -1626458960;
                                continue block9;
                            }
                            case 1565463899: {
                                if (!(var3 instanceof RangeWidget)) break;
                                RangeWidget var5 = (RangeWidget)var3;
                                this.jee(var1, (double)var5.xpx() + Math.max(var5.itq, 2.5), (double)(var5.qrn() + var5.krs + var5.mmf()) + 27.5, var5.kvk);
                                this.jee(var1, (double)var5.xpx() + Math.max(var5.qdx, 2.5), (double)(var5.qrn() + var5.krs + var5.mmf()) + 27.5, var5.kvk);
                            }
                        }
                        var6 = 787957534;
                    }
                }
                var6 = -2099158555;
            }
            break;
        }
    }

    public void jee(RenderContext var1, double var2, double var4, KryptonColor var6) {
        var1.hkp(new KryptonColor(0, 0, 0, 100), var2, var4, 7.0);
        var1.hkp(var6, var2, var4, 5.5);
        var1.hkp(new KryptonColor(255, 255, 255, 70), var2, var4 - 1.0, 3.0);
    }

    public void brk() {
        int var3 = 464808422;
        Iterator var1 = this.kdw.nj.iterator();
        block3: while (true) {
            var3 = -1590083030;
            block4: while (true) {
                switch (var3 + 0xEE334E - 750596290 + 1741937254 - 182730706 ^ 0x5D1249AC ^ 0x690A97E2) {
                    case -431947516: {
                        if (var1.hasNext()) {
                            ModuleButton var2 = (ModuleButton)var1.next();
                            var2.zo = false;
                            continue block3;
                        }
                        var3 = 63913058;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    public void vsb(class_11908 var1) {
        int var4 = -1602862595;
        if (this.jng) {
            Iterator var2 = this.ikj.iterator();
            block3: while (true) {
                var4 = 1463206826;
                block4: while (true) {
                    switch (var4 - 571128726 - 1281848481 - 547354315 - 1978335518 + 1327257602 ^ 0x40048FCE) {
                        default: {
                            if (var2.hasNext()) {
                                SettingWidget var3 = (SettingWidget)var2.next();
                                if (!var3.svl.isVisible()) continue block3;
                                var3.yz(var1);
                                continue block3;
                            }
                            var4 = -1130288186;
                            continue block4;
                        }
                        case 1187304550: 
                    }
                    break;
                }
                break;
            }
            return;
        }
    }

    public void bgo(class_11909 var1, double var2, double var4) {
        int var8 = 319157154;
        if (this.jng) {
            var8 = 2108773474;
            block3: while (true) {
                switch ((var8 + 1881389146 + 1353957281 ^ 0x5A73A960) + 383189700 + 546714507 + 616727929) {
                    default: {
                        if (this.zo) {
                            for (SettingWidget var7 : this.ikj) {
                                if (!var7.svl.isVisible()) continue;
                                var7.oh(var1, var2, var4);
                            }
                        }
                        var8 = 635417962;
                        continue block3;
                    }
                    case 418660301: 
                }
                break;
            }
            return;
        }
    }

    public void xmp(class_11909 var1, boolean var2) {
        int var5 = -451266955;
        if (this.jng) {
            var5 = -415238837;
            block12: while (true) {
                block0 : switch (((var5 ^ 0x4182184E) - 1510280218 + 151457466 ^ 0x28222A03) - 426466309 + 779353485) {
                    case -1834588370: {
                        if (!this.udv(var1.comp_4798(), var1.comp_4799())) break;
                        if (var1.method_74245() != 0) {
                            var5 = 1398540726;
                            continue block12;
                        }
                        int var6 = this.kdw.vt() + this.kdw.agm() - 30;
                        int var7 = this.kdw.zy() + this.krs + this.kdw.ya() / 2 - 3;
                        if (var1.comp_4798() >= (double)var6 && var1.comp_4798() <= (double)(var6 + 12) && var1.comp_4799() >= (double)var7 && var1.comp_4799() <= (double)(var7 + 6)) {
                            this.btm.toggle();
                            var5 = 1660179354;
                        } else {
                            var5 = -1827318910;
                        }
                        block13: while (true) {
                            switch (((var5 + 2008841238 ^ 0x567B109F ^ 0x21CDB649) - 1320356091 ^ 0x42FD357) - 1532357734) {
                                case -817510754: {
                                    if (!this.btm.getSettings().isEmpty()) {
                                        if (var1.comp_4798() > (double)(this.kdw.vt() + this.kdw.agm() - 25)) {
                                            if (!this.zo) {
                                                this.brk();
                                            }
                                            var5 = -336478642;
                                            continue block13;
                                        }
                                        var5 = 512948094;
                                        continue block13;
                                    }
                                    var5 = 512948094;
                                    continue block13;
                                }
                                default: {
                                    break block0;
                                }
                                case 1007891114: {
                                    this.btm.toggle();
                                    break;
                                }
                                case 1710511226: {
                                    this.zo = !this.zo;
                                }
                            }
                            var5 = 1660179354;
                        }
                    }
                    case -1141243582: {
                        return;
                    }
                    case -39194537: {
                        this.zo = !this.zo;
                        break;
                    }
                    case -20258781: {
                        if (var1.method_74245() != 1) break;
                        if (this.btm.getSettings().isEmpty()) {
                            return;
                        }
                        var5 = -1022308595;
                        continue block12;
                    }
                    default: {
                        if (!this.zo) {
                            this.brk();
                        }
                        var5 = 1342405218;
                        continue block12;
                    }
                    case 1077829912: {
                        if (this.zo) {
                            for (SettingWidget var4 : this.ikj) {
                                if (!var4.svl.isVisible()) continue;
                                var4.yr(var1, var2);
                            }
                        }
                        var5 = -1638700201;
                        continue block12;
                    }
                }
                var5 = 362252989;
            }
        }
    }

    public void ubc() {
        int var3 = 587390059;
        this.fo = null;
        this.og = null;
        this.qfl = 0.0f;
        this.yf = this.btm.isEnabled() ? 1.0f : 0.0f;
        Iterator var1 = this.ikj.iterator();
        block3: while (true) {
            var3 = -1973356642;
            while (true) {
                switch (((var3 - 1539756966 - 1418592016 ^ 0x1D96ED85) - 305692076 ^ 0x73EB438E) - 1720526667) {
                    case 409117261: {
                        return;
                    }
                }
                if (var1.hasNext()) {
                    SettingWidget var2 = (SettingWidget)var1.next();
                    var2.zxs();
                    continue block3;
                }
                var3 = -1291797251;
            }
            break;
        }
    }

    public void aiz(class_11909 var1) {
        int var4 = 2135055259;
        if (this.jng) {
            Iterator var2 = this.ikj.iterator();
            block3: while (true) {
                var4 = -733176334;
                while (true) {
                    switch (var4 + 1214231607 + 111689474 - 661446559 - 464497765 ^ 0x65946AF3 ^ 0x66456A20) {
                        default: {
                            return;
                        }
                        case -471267852: 
                    }
                    if (var2.hasNext()) {
                        SettingWidget var3 = (SettingWidget)var2.next();
                        if (!var3.svl.isVisible()) continue block3;
                        var3.blk(var1);
                        continue block3;
                    }
                    var4 = -2113627467;
                }
                break;
            }
        }
    }

    public boolean udv(double var1, double var3) {
        return var1 > (double)this.kdw.vt() && var1 < (double)(this.kdw.vt() + this.kdw.agm()) && var3 > (double)(this.kdw.zy() + this.krs) && var3 < (double)(this.kdw.zy() + this.krs + this.kdw.ya());
    }
}

