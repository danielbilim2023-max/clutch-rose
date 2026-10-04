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
import kr.AnimationMode;
import kr.ClickGuiScreen;
import kr.ColorUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RenderContext;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public abstract class GuiPanel {
    public static int ro = 6;
    public List nj = new ArrayList();
    public int la;
    public int uf;
    public KryptonColor og;
    public boolean hw;
    public boolean zo;
    public ClickGuiScreen md;
    public int od;
    public int lh;
    public int my;
    public int vg;
    public int lq;
    public float qfl = 0.0f;
    public int mlu = -1;
    public boolean utf = true;

    public GuiPanel(int var1, int var2, int var3, ClickGuiScreen var4) {
        this.la = var1;
        this.uf = var2;
        this.od = var3;
        this.hw = false;
        this.zo = true;
        this.md = var4;
        this.lh = var1;
        this.my = var2;
    }

    public void op() {
        this.gdp();
    }

    public abstract void gdp();

    public abstract void mat(RenderContext var1, int var2, int var3, float var4);

    public abstract KryptonColor fb(int var1);

    public abstract int ya();

    public abstract int eyg();

    public void hy(RenderContext var1, int var2, int var3, float var4) {
        float var10000;
        int var10 = -1009954713;
        int var5 = KryptonPlus.en.fzg();
        if (var5 != this.mlu) {
            this.utf = true;
            this.mlu = var5;
        }
        var10 = -1441173219;
        block4: while (true) {
            switch ((var10 + 195467487 - 1689947952 + 948853824 + 466526983 ^ 0x5B4F9697) + 1958312582) {
                default: {
                    if (this.utf) {
                        KryptonColor var11 = new KryptonColor(25, 25, 30, var5);
                        if (this.og == null) {
                            this.og = new KryptonColor(25, 25, 30, 0);
                        } else {
                            this.og = ColorUtil.vb(0.05f, var11, this.og);
                            if (Math.abs(this.og.ly() - var5) < 2) {
                                this.og = var11;
                                this.utf = false;
                            }
                        }
                    }
                    var10 = 1575935869;
                    continue block4;
                }
                case 1999763818: {
                    if (this.dd(var2, var3) && !this.hw) {
                        var10000 = 1.0f;
                        break block4;
                    }
                    var10 = 1688307313;
                    continue block4;
                }
                case 2036241526: {
                    var10000 = 0.0f;
                    break block4;
                }
            }
            break;
        }
        float var6 = var10000;
        this.qfl = (float)MathUtil.vep(var4 * 0.1f, this.qfl, var6);
        KryptonColor var7 = ColorUtil.jyq(new KryptonColor(25, 25, 30, this.og.ly()), new KryptonColor(255, 255, 255, 20), this.qfl);
        float var8 = this.zo ? 0.0f : 6.0f;
        float var9 = this.zo ? 0.0f : 6.0f;
        var1.ncd(var7, this.lh, this.my, this.lh + this.od, this.my + this.ya(), 6.0, 6.0, var8, var9);
        this.mat(var1, var2, var3, var4);
        if (this.zo) {
            this.lt(var4);
            this.zf(var1, var2, var3, var4);
        }
    }

    public void zf(RenderContext var1, int var2, int var3, float var4) {
        int var11 = -984464037;
        int var5 = this.lh;
        int var6 = this.my + this.ya();
        int var7 = this.od;
        int var8 = KryptonClient.lr.method_22683().method_4506() - var6;
        if (var8 > 0) {
            var1.yg(var5, var6, var7, var8);
            Iterator var9 = this.nj.iterator();
            block3: while (true) {
                var11 = 394451014;
                while (true) {
                    switch (var11 + 443670964 + 1369421652 + 2119983241 - 1409734886 + 1762741231 + 981538117) {
                        case -1168882626: {
                            var1.jia();
                            return;
                        }
                    }
                    if (var9.hasNext()) {
                        ModuleButton var10 = (ModuleButton)var9.next();
                        if (!var10.mzt()) continue block3;
                        var10.ii(var1, var2, var3, var4);
                        continue block3;
                    }
                    var11 = -2141535649;
                }
                break;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void lt(float var1) {
        int var9 = -1448185425;
        int var2 = this.eyg();
        Iterator var3 = this.nj.iterator();
        block15: while (true) {
            double var5;
            ModuleButton var4;
            var9 = 1266729661;
            block16: while (true) {
                switch ((var9 - 1265114624 ^ 0x11A4F81B) + 1406252943 - 1087146060 + 1161758877 - 1733321450) {
                    default: {
                        if (var3.hasNext()) {
                            var4 = (ModuleButton)var3.next();
                            if (var4.mzt()) {
                                if (var4.zo) {
                                    var5 = var4.ep;
                                    if (KryptonPlus.sja.zke(AnimationMode.kha)) {
                                        var4.za = var5;
                                        var9 = 385537320;
                                        break block16;
                                    }
                                    var9 = 1900349395;
                                    break block16;
                                }
                                var9 = 1738176769;
                                switch ((var9 + 2063650851 ^ 0x4A63A4B ^ 0x7CD9DBE4 ^ 0x43BB80D3) + 919296126 ^ 0x138BFA11) {
                                    default: {
                                        var5 = this.ya();
                                        if (KryptonPlus.sja.zke(AnimationMode.kha)) {
                                            var4.za = var5;
                                            var9 = 385537320;
                                            break block16;
                                        }
                                        var9 = 1900349395;
                                        break block16;
                                    }
                                    case 1797058566: 
                                }
                                continue block15;
                            }
                            var9 = -15793982;
                            switch ((var9 + 2063650851 ^ 0x4A63A4B ^ 0x7CD9DBE4 ^ 0x43BB80D3) + 919296126 ^ 0x138BFA11) {
                                default: {
                                    var5 = this.ya();
                                    if (KryptonPlus.sja.zke(AnimationMode.kha)) {
                                        var4.za = var5;
                                        var9 = 385537320;
                                        break block16;
                                    }
                                    var9 = 1900349395;
                                    break block16;
                                }
                                case 1797058566: 
                            }
                            continue block15;
                        }
                        var9 = -1762107175;
                        continue block16;
                    }
                    case 1260949432: {
                        return;
                    }
                }
                break;
            }
            block17: while (true) {
                switch ((var9 - 2130832589 ^ 0x2495A89F) - 465696884 - 1890046650 + 1176736161 - 1470974298) {
                    case 360299997: {
                        double var7 = var4.za;
                        var4.krs = var2;
                        var2 += (int)var7;
                        var9 = -15793982;
                        switch ((var9 + 2063650851 ^ 0x4A63A4B ^ 0x7CD9DBE4 ^ 0x43BB80D3) + 919296126 ^ 0x138BFA11) {
                            default: {
                                var5 = this.ya();
                                if (KryptonPlus.sja.zke(AnimationMode.kha)) {
                                    var4.za = var5;
                                    var9 = 385537320;
                                    continue block17;
                                }
                                var9 = 1900349395;
                                continue block17;
                            }
                            case 1797058566: 
                        }
                        continue block15;
                    }
                }
                var4.za = MathUtil.vep((float)(0.5 * (double)var1), var4.za, var5);
                var9 = 385537320;
            }
            break;
        }
    }

    public void fw(class_11908 var1) {
        int var4 = -1441828766;
        Iterator var2 = this.nj.iterator();
        block3: while (true) {
            var4 = -289115989;
            block4: while (true) {
                switch ((var4 ^ 0x1F46A780 ^ 0x5692A75) - 1955662221 + 286155888 + 1007909137 + 901005084) {
                    case 53547118: {
                        if (var2.hasNext()) {
                            ModuleButton var3 = (ModuleButton)var2.next();
                            if (!var3.mzt()) continue block3;
                            var3.vsb(var1);
                            continue block3;
                        }
                        var4 = 1481403822;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    public void rr() {
        int var3 = -978288677;
        this.og = null;
        this.utf = true;
        this.mlu = -1;
        Iterator var1 = this.nj.iterator();
        block3: while (true) {
            var3 = 1306835837;
            while (true) {
                switch ((var3 + 1943756853 + 25384230 - 666508293 - 1538915059 ^ 0x4659F375) - 534491095) {
                    case -1004677452: {
                        this.hw = false;
                        return;
                    }
                }
                if (var1.hasNext()) {
                    ModuleButton var2 = (ModuleButton)var1.next();
                    var2.ubc();
                    continue block3;
                }
                var3 = -1279928421;
            }
            break;
        }
    }

    public void mwf(class_11909 var1, boolean var2) {
        int var6;
        block25: {
            boolean var10001;
            block28: {
                block27: {
                    block26: {
                        var6 = -1656868794;
                        if (!this.dd(var1.comp_4798(), var1.comp_4799())) break block25;
                        int var3 = this.lh + this.od - 20;
                        int var4 = this.my;
                        boolean var5 = var1.comp_4798() >= (double)var3 && var1.comp_4798() <= (double)(var3 + 15) && var1.comp_4799() >= (double)var4 && var1.comp_4799() <= (double)(var4 + this.ya());
                        switch (((var1.method_74245() - 708426116 + 1020081776 ^ 0x4D3CF839) - 1203311756 ^ 0x48467B79) + 1334188734) {
                            case -1355405842: {
                                var6 = -1020447670;
                                break;
                            }
                            case -1355405841: {
                                var6 = 1327743973;
                                break;
                            }
                            default: {
                                break block25;
                            }
                        }
                        block17: while (true) {
                            switch ((var6 + 731953522 ^ 0x3655DCA1) + 1131922757 + 1005754440 ^ 0x3B3371BF ^ 0x48B40C29) {
                                case -1812004473: {
                                    if (!this.md.jzm()) {
                                        this.hw = true;
                                        this.vg = (int)(var1.comp_4798() - (double)this.la);
                                        this.lq = (int)(var1.comp_4799() - (double)this.uf);
                                    }
                                    break block25;
                                }
                                default: {
                                    if (this.hw) break block25;
                                    GuiPanel var10000 = this;
                                    if (!this.zo) {
                                        var10001 = true;
                                        break block26;
                                    }
                                    var6 = -813164036;
                                    break block17;
                                }
                                case 730198844: {
                                    if (!var5) {
                                        var6 = 733677747;
                                        continue block17;
                                    }
                                    GuiPanel var10000 = this;
                                    if (!this.zo) {
                                        var10001 = true;
                                        break block27;
                                    }
                                    var6 = -1646468508;
                                }
                            }
                            break;
                        }
                        switch ((var6 - 398276871 ^ 0x4D573FCD) + 1929616785 ^ 0x19B545D4 ^ 0x24DA8C86 ^ 0x567604A5) {
                            case 112767294: {
                                var10001 = false;
                                break;
                            }
                            default: {
                                var10001 = false;
                                break block27;
                            }
                        }
                    }
                    var6 = -395169389;
                    break block28;
                }
                var6 = -1928875690;
            }
            switch ((var6 - 1039778525 + 637461123 ^ 0x11F85F13 ^ 0x68F0B446) - 421345149 ^ 0x7471A924) {
                default: {
                    var10000.zo = var10001;
                    break;
                }
                case -468505653: {
                    var10000.zo = var10001;
                }
            }
        }
        var6 = -213745602;
        block18: while (true) {
            switch (var6 - 1330653807 + 196374919 - 1075578301 + 1081067624 + 177707178 - 160336830) {
                case -1325164819: {
                    if (this.zo) {
                        for (ModuleButton var8 : this.nj) {
                            if (!var8.mzt()) continue;
                            var8.xmp(var1, var2);
                        }
                    }
                    var6 = 821378354;
                    continue block18;
                }
            }
            break;
        }
    }

    public void oe(class_11909 var1, double var2, double var4) {
        int var8 = -693071898;
        if (this.zo) {
            Iterator var6 = this.nj.iterator();
            block3: while (true) {
                var8 = 1124484165;
                block4: while (true) {
                    switch ((var8 + 797973160 + 360439064 ^ 0x78E74B33) - 1975641790 + 1820780205 - 149697760) {
                        default: {
                            if (var6.hasNext()) {
                                ModuleButton var7 = (ModuleButton)var6.next();
                                if (!var7.mzt()) continue block3;
                                var7.bgo(var1, var2, var4);
                                continue block3;
                            }
                            var8 = 448906998;
                            continue block4;
                        }
                        case 352567444: 
                    }
                    break;
                }
                break;
            }
            return;
        }
    }

    public void bf(class_11909 var1) {
        int var4 = 1579940843;
        if (var1.method_74245() == 0 && this.hw) {
            this.hw = false;
        }
        Iterator var2 = this.nj.iterator();
        block3: while (true) {
            var4 = -232368502;
            while (true) {
                switch (var4 - 581020766 + 135828140 - 845777643 + 634294746 - 1412376942 - 36496536) {
                    case -1345045250: {
                        return;
                    }
                }
                if (var2.hasNext()) {
                    ModuleButton var3 = (ModuleButton)var2.next();
                    if (!var3.mzt()) continue block3;
                    var3.aiz(var1);
                    continue block3;
                }
                var4 = 760503751;
            }
            break;
        }
    }

    public void pg(double var1, double var3, double var5, double var7) {
        this.lh = this.la;
        this.my = this.uf;
        this.my = (int)((double)this.my + var7 * 20.0);
        this.xw((int)((double)this.uf + var7 * 20.0));
    }

    public void oqe(double var1, double var3, float var5) {
        block20: {
            double var10002;
            float var10001;
            block23: {
                GuiPanel var10000;
                int var6;
                block22: {
                    block21: {
                        var6 = 936553548;
                        this.lh = this.la;
                        this.my = this.uf;
                        if (!this.hw) break block20;
                        var10000 = this;
                        var10001 = 0.3f * var5;
                        if (!this.dd(var1, var3)) break block21;
                        var10002 = this.la;
                        var6 = 72501669;
                        switch (((var6 ^ 0x36247EE4 ^ 0x2E7A3F5D) - 1669706890 ^ 0x45DFF8AA) + 943376349 + 1446372176) {
                            case -1949673883: {
                                break block22;
                            }
                        }
                        break block23;
                    }
                    var6 = -243361336;
                    switch ((var6 + 1391431416 + 514949022 ^ 0x1A2D4D66) + 1439475964 + 548405420 - 1012931967) {
                        case -1286639263: {
                            var10002 = this.lh;
                            var6 = 72501669;
                            break;
                        }
                        default: {
                            var10002 = this.my;
                            var6 = 1826637898;
                        }
                    }
                    switch (((var6 ^ 0x36247EE4 ^ 0x2E7A3F5D) - 1669706890 ^ 0x45DFF8AA) + 943376349 + 1446372176) {
                        case -1949673883: {
                            break;
                        }
                        default: {
                            break block23;
                        }
                    }
                }
                block18: while (true) {
                    var10000.la = (int)MathUtil.vep(var10001, var10002, var1 - (double)this.vg);
                    var10000 = this;
                    var10001 = 0.3f * var5;
                    if (this.dd(var1, var3)) {
                        var10002 = this.uf;
                        var6 = 1826637898;
                        switch (((var6 ^ 0x36247EE4 ^ 0x2E7A3F5D) - 1669706890 ^ 0x45DFF8AA) + 943376349 + 1446372176) {
                            case -1949673883: {
                                continue block18;
                            }
                        }
                        break;
                    }
                    var6 = 2143678273;
                    switch ((var6 + 1391431416 + 514949022 ^ 0x1A2D4D66) + 1439475964 + 548405420 - 1012931967) {
                        case -1286639263: {
                            var10002 = this.lh;
                            var6 = 72501669;
                            break;
                        }
                        default: {
                            var10002 = this.my;
                            var6 = 1826637898;
                        }
                    }
                    switch (((var6 ^ 0x36247EE4 ^ 0x2E7A3F5D) - 1669706890 ^ 0x45DFF8AA) + 943376349 + 1446372176) {
                        case -1949673883: {
                            continue block18;
                        }
                    }
                    break;
                }
            }
            var10000.uf = (int)MathUtil.vep(var10001, var10002, var3 - (double)this.lq);
        }
    }

    public int vt() {
        return this.lh;
    }

    public void pi(int var1) {
        this.la = var1;
    }

    public int zy() {
        return this.my;
    }

    public void xw(int var1) {
        this.uf = var1;
    }

    public int agm() {
        return this.od;
    }

    public int cf() {
        return this.ya();
    }

    public boolean dd(double var1, double var3) {
        return var1 > (double)this.lh && var1 < (double)(this.lh + this.od) && var3 > (double)this.my && var3 < (double)(this.my + this.ya());
    }

    public boolean wt(double var1, double var3) {
        return var1 > (double)this.lh && var1 < (double)(this.lh + this.od) && var3 > (double)this.my && var3 < (double)(this.my + this.ya());
    }
}

