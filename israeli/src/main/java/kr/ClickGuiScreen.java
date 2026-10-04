/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package kr;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.CategoryPanel;
import kr.ColorUtil;
import kr.ConfigScreen;
import kr.CryptoHelper;
import kr.CryptoMode;
import kr.CustomBackground;
import kr.HwidProvider;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.KryptonScreenRenderer;
import kr.ModuleCategory;
import kr.RenderContext;
import kr.SearchPanel;
import kr.xm;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ClickGuiScreen
extends class_437
implements KryptonScreenRenderer {
    public List cvs;
    public SearchPanel qjq;
    public KryptonColor og;
    public String ie;
    public int wno;
    public int ci;
    public double ru;
    public String bh;

    public ClickGuiScreen() {
        super((class_2561)class_2561.method_43473());
        int var8 = 423317383;
        this.cvs = new ArrayList();
        this.ie = null;
        this.ru = -1.0;
        this.bh = null;
        try {
            String var1 = Long.toHexString(System.nanoTime());
            ClassLoader var10000 = this.getClass().getClassLoader();
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("licenseKey");
            InputStream var2 = var10000.getResourceAsStream("licenseKey");
            BufferedReader var3 = new BufferedReader(new InputStreamReader(var2, StandardCharsets.UTF_8));
            String var4 = var3.readLine().trim();
            String var5 = xm.ze(var4);
            String var6 = HwidProvider.qfj();
            byte[] var7 = CryptoHelper.wvd(CryptoMode.hcy, CryptoHelper.fjp(var5), CryptoHelper.fjp(var6), CryptoHelper.fjp(var1));
            KryptonClient.weg.cky(var7);
        }
        catch (Exception var9) {
            System.exit(0);
        }
        int var10 = 50;
        ModuleCategory[] var11 = ModuleCategory.values();
        int var12 = var11.length;
        int var13 = 0;
        block5: while (true) {
            var8 = -568204984;
            while (true) {
                switch ((var8 + 208735726 ^ 0x3830FE4C ^ 0x142821AA) + 1496550578 + 1103833712 - 1704891641) {
                    case -1100354238: {
                        this.qjq = new SearchPanel(var10, 50, 230, this);
                        return;
                    }
                }
                if (var13 < var12) {
                    ModuleCategory var14 = var11[var13];
                    this.cvs.add(new CategoryPanel(var10, 50, 230, 30, var14, this));
                    var10 = (short)(var10 + 250);
                    ++var13;
                    continue block5;
                }
                var8 = -1734342895;
            }
            break;
        }
    }

    public boolean jzm() {
        int var3 = -1013815148;
        Iterator var1 = this.cvs.iterator();
        block3: while (true) {
            var3 = -1329827511;
            while (true) {
                switch ((var3 + 1305115006 + 1860442242 - 673837215 ^ 0xAEFCD18) + 1752885564 - 1070833485) {
                    case -1924502548: {
                        return this.qjq.hw;
                    }
                }
                if (var1.hasNext()) {
                    CategoryPanel var2 = (CategoryPanel)var1.next();
                    if (!var2.hw) continue block3;
                    break block3;
                }
                var3 = -641184892;
            }
            break;
        }
        return true;
    }

    public void chx(String var1, int var2, int var3) {
        this.ie = var1;
        this.wno = var2;
        this.ci = var3;
    }

    public void method_56131() {
        if (this.field_22787 != null) {
            super.method_56131();
        }
    }

    public void method_25420(class_332 var1, int var2, int var3, float var4) {
        if (KryptonClient.lr.field_1687 == null) {
            super.method_25420(var1, var2, var3, var4);
        }
    }

    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        int var5 = 1953147723;
        if (KryptonClient.lr.field_1755 == this) {
            if (KryptonClient.euq.os != null) {
                KryptonClient.euq.os.method_25394(var1, 0, 0, var4);
            }
            var5 = -1249857908;
        } else {
            var5 = -366715241;
        }
        block6: while (true) {
            switch (((var5 ^ 0x45B66CFA) + 1828998535 ^ 0x4EBD1F9F) + 1661149043 - 1856021469 - 1880615308) {
                default: {
                    if (this.og != null) {
                        var5 = 846639390;
                        continue block6;
                    }
                    this.og = new KryptonColor(0, 0, 0, 0);
                    break;
                }
                case -696913291: {
                    return;
                }
                case -75910795: {
                    if (this.og.ly() != (KryptonPlus.qw.ax() ? 200 : 0)) {
                        this.og = ColorUtil.wzv(0.05f, KryptonPlus.qw.ax() ? 200 : 0, this.og);
                    }
                    var5 = 1488414814;
                    continue block6;
                }
                case 784516862: {
                    this.og = new KryptonColor(0, 0, 0, this.og.ly());
                    break;
                }
                case 1224925118: {
                    super.method_25394(var1, var2, var3, var4);
                    var5 = -366715241;
                    continue block6;
                }
            }
            var5 = -1992564841;
        }
    }

    @Override
    public void qpp(class_332 var1, int var2, int var3, float var4) {
        boolean krypton$hasCustomBg;
        int var19 = 50863555;
        RenderContext var5 = RenderContext.wca;
        var5.tne(var1);
        int var6 = KryptonClient.lr.method_22683().method_4495();
        var2 *= var6;
        var3 *= var6;
        CustomBackground.render(var5);
        boolean bl = krypton$hasCustomBg = CustomBackground.current() != null;
        if (!krypton$hasCustomBg && this.og != null && this.og.ly() > 0) {
            var5.nat(0.0, 0.0, KryptonClient.lr.method_22683().method_4489(), KryptonClient.lr.method_22683().method_4506(), new KryptonColor(0, 0, 0, this.og.ly()));
        }
        Iterator var7 = this.cvs.iterator();
        block4: while (true) {
            var19 = 1324142815;
            block5: while (true) {
                switch ((var19 ^ 0x62494633) + 936540130 + 2126380141 + 407239480 - 1752624058 - 1384357726) {
                    default: {
                        int var22 = KryptonClient.lr.method_22683().method_4489();
                        int var23 = KryptonClient.lr.method_22683().method_4506();
                        int var9 = 160;
                        int var10 = 36;
                        int var11 = (var22 - var9) / 2;
                        int var12 = var23 - 52;
                        boolean var13 = var2 >= var11 && var2 < var11 + var9 && var3 >= var12 && var3 < var12 + var10;
                        KryptonColor var14 = var13 ? new KryptonColor(60, 60, 80, 240) : new KryptonColor(28, 28, 38, 215);
                        var5.fhp(var14, var11, var12, var11 + var9, var12 + var10, 7.0);
                        double var15 = var5.sqz();
                        boolean var10001 = false;
                        StringBuilder var10002 = new StringBuilder("Configs");
                        double var17 = var5.yuj("Configs");
                        var10001 = false;
                        var10002 = new StringBuilder("Configs");
                        var5.gh("Configs", (double)(var11 + var9 / 2 - 3) - var17 / 2.0, (double)var12 + ((double)var10 - var15) / 2.0, KryptonColor.olz);
                        var5.edi();
                        return;
                    }
                    case 1082227547: {
                        if (var7.hasNext()) {
                            CategoryPanel var8 = (CategoryPanel)var7.next();
                            var8.hy(var5, var2, var3, var4);
                            var8.oqe(var2, var3, var4);
                            continue block4;
                        }
                        var19 = 635986312;
                        continue block5;
                    }
                    case 1534921770: 
                }
                this.qjq.hy(var5, var2, var3, var4);
                this.qjq.oqe(var2, var3, var4);
                if (this.ie != null) {
                    this.ucu(var5, this.ie, this.wno, this.ci);
                    this.ie = null;
                }
                var19 = 218502517;
            }
            break;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var4 = -786438777;
        this.qjq.fw(var1);
        Iterator var2 = this.cvs.iterator();
        block3: while (true) {
            var4 = 1623959561;
            while (true) {
                switch ((var4 + 1398763141 + 1157789384 ^ 0x3E559699 ^ 0xC991E4D) + 1018697888 + 1420598193) {
                    case -1937187170: {
                        return super.method_25404(var1);
                    }
                }
                if (var2.hasNext()) {
                    CategoryPanel var3 = (CategoryPanel)var2.next();
                    var3.fw(var1);
                    continue block3;
                }
                var4 = 830913868;
            }
            break;
        }
    }

    public boolean method_25400(class_11905 var1) {
        this.qjq.zai(var1);
        return super.method_25400(var1);
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var11 = -2089175638;
        int var3 = KryptonClient.lr.method_22683().method_4495();
        class_11909 var4 = new class_11909(var1.comp_4798() * (double)var3, var1.comp_4799() * (double)var3, var1.comp_4800());
        if (var1.method_74245() == 0) {
            int var5 = KryptonClient.lr.method_22683().method_4489();
            int var6 = KryptonClient.lr.method_22683().method_4506();
            int var7 = 160;
            int var8 = 36;
            int var9 = (var5 - var7) / 2;
            int var10 = var6 - 52;
            if (var4.comp_4798() >= (double)var9 && var4.comp_4798() < (double)(var9 + var7) && var4.comp_4799() >= (double)var10 && var4.comp_4799() < (double)(var10 + var8)) {
                KryptonClient.lr.method_1507((class_437)new ConfigScreen());
                return super.method_25402(var1, var2);
            }
        }
        this.qjq.mwf(var4, var2);
        Iterator var12 = this.cvs.iterator();
        block3: while (true) {
            var11 = 995846844;
            while (true) {
                switch ((var11 ^ 0x7F93E89) - 763816085 - 238498667 ^ 0x791A75DF ^ 0x7DEBF69 ^ 0x7018BA41) {
                    case -1158664353: {
                        return super.method_25402(var1, var2);
                    }
                }
                if (var12.hasNext()) {
                    CategoryPanel var13 = (CategoryPanel)var12.next();
                    var13.mwf(var4, var2);
                    continue block3;
                }
                var11 = -401390303;
            }
            break;
        }
    }

    public boolean method_25403(class_11909 var1, double var2, double var4) {
        int var10 = -1236735096;
        int var6 = KryptonClient.lr.method_22683().method_4495();
        class_11909 var7 = new class_11909(var1.comp_4798() * (double)var6, var1.comp_4799() * (double)var6, var1.comp_4800());
        this.qjq.oe(var7, var2, var4);
        Iterator var8 = this.cvs.iterator();
        block3: while (true) {
            var10 = -1883103079;
            block4: while (true) {
                switch (((var10 ^ 0x58808F52) + 595933232 + 1086932875 ^ 0x6FC16487) + 1216748513 + 80095892) {
                    case -1583574666: {
                        if (var8.hasNext()) {
                            CategoryPanel var9 = (CategoryPanel)var8.next();
                            var9.oe(var7, var2, var4);
                            continue block3;
                        }
                        var10 = -2070571903;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        return super.method_25403(var1, var2, var4);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var12 = -742717410;
        int var9 = KryptonClient.lr.method_22683().method_4495();
        this.qjq.pg(var1 *= (double)var9, var3 *= (double)var9, var5, var7);
        Iterator var10 = this.cvs.iterator();
        block3: while (true) {
            var12 = 1348403701;
            block4: while (true) {
                switch ((var12 + 146750810 ^ 0x662B6C3A ^ 0x2C73F334 ^ 0x8377F7) + 1838781731 + 1051443262) {
                    case -1073009385: {
                        if (var10.hasNext()) {
                            CategoryPanel var11 = (CategoryPanel)var10.next();
                            var11.pg(var1, var3, var5, var7);
                            continue block3;
                        }
                        var12 = 496257774;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        return super.method_25401(var1 / (double)var9, var3 / (double)var9, var5, var7);
    }

    public boolean method_25421() {
        return false;
    }

    public void method_25419() {
        KryptonClient.euq.xp().is(KryptonPlus.class).setEnabledSilent(false);
        CustomBackground.rescan();
        try {
            KryptonClient.euq.qn.saveCurrent();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.hgo();
    }

    public void hgo() {
        int var3 = 878133248;
        KryptonClient.lr.method_29970(KryptonClient.euq.os);
        this.og = null;
        this.qjq.rr();
        Iterator var1 = this.cvs.iterator();
        block3: while (true) {
            var3 = 1159226297;
            block4: while (true) {
                switch ((var3 + 1595847963 - 733435015 + 523721208 + 0x334D3344 ^ 0x26EFCB34) - 551953923) {
                    default: {
                        if (var1.hasNext()) {
                            CategoryPanel var2 = (CategoryPanel)var1.next();
                            var2.rr();
                            continue block3;
                        }
                        var3 = -275972684;
                        continue block4;
                    }
                    case 850459309: 
                }
                break;
            }
            break;
        }
    }

    public boolean method_25406(class_11909 var1) {
        int var6 = -1490006995;
        int var2 = KryptonClient.lr.method_22683().method_4495();
        class_11909 var3 = new class_11909(var1.comp_4798() * (double)var2, var1.comp_4799() * (double)var2, var1.comp_4800());
        this.qjq.bf(var3);
        Iterator var4 = this.cvs.iterator();
        block3: while (true) {
            var6 = 673352868;
            block4: while (true) {
                switch ((var6 - 1165925215 + 1440644456 - 1258192758 - 1994821305 ^ 0x7F90C017) - 1143125671) {
                    default: {
                        if (var4.hasNext()) {
                            CategoryPanel var5 = (CategoryPanel)var4.next();
                            var5.bf(var3);
                            continue block3;
                        }
                        var6 = -1221987315;
                        continue block4;
                    }
                    case 907104585: 
                }
                break;
            }
            break;
        }
        return super.method_25406(var1);
    }

    public void ucu(RenderContext var1, String var2, double var3, double var5) {
        double var7;
        int var10 = 1231956630;
        var10 = var2 != null && var2.length() != 0 ? 119531979 : 367764172;
        block4: while (true) {
            switch ((var10 + 217487492 - 128474918 - 1929052390 + 554977238 ^ 0x2D4B0CD7) + 1391438893) {
                default: {
                    var7 = var1.yuj(var2);
                    this.bh = var2;
                    this.ru = var7;
                    break block4;
                }
                case -356773125: {
                    if (!var2.equals(this.bh) || this.ru == -1.0) {
                        var10 = -1498823072;
                        continue block4;
                    }
                    var7 = this.ru;
                    break block4;
                }
                case 923261946: {
                    return;
                }
            }
            break;
        }
        int var9 = KryptonClient.lr.method_22683().method_4489();
        if (var3 + var7 + 10.0 > (double)var9) {
            var3 = (double)var9 - var7 - 10.0;
        }
        var1.ncd(new KryptonColor(40, 40, 40, 200), var3 - 5.0, var5 - 5.0, var3 + var7 + 5.0, var5 + 15.0, 6.0, 6.0, 6.0, 6.0);
        var1.gh(var2, var3, var5, KryptonColor.olz);
    }
}

