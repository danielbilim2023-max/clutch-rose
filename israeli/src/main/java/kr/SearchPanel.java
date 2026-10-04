/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 */
package kr;

import java.util.Iterator;
import java.util.List;
import kr.ClickGuiScreen;
import kr.ColorUtil;
import kr.GuiPanel;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.MathUtil;
import kr.Module;
import kr.ModuleButton;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class SearchPanel
extends GuiPanel {
    public static int vah = 30;
    public static int ljb = 35;
    public static int xnk = 10;
    public KryptonColor kvk = new KryptonColor(100, 150, 255, 255);
    public TextField af = new TextField("", 200);
    public float ad = 0.0f;

    public SearchPanel(int var1, int var2, int var3, ClickGuiScreen var4) {
        super(var1, var2, var3, var4);
        this.af.jvn(this::kbm);
        this.op();
    }

    @Override
    public void gdp() {
        int var6 = 1229791200;
        int var1 = 65;
        List<Module> var2 = KryptonClient.euq.xp().px();
        Iterator<Module> var3 = var2.iterator();
        block5: while (true) {
            var6 = -784565652;
            block6: while (true) {
                switch (var6 + 189249879 + 1423926180 + 841950837 - 1965639107 + 160590228 + 659920521) {
                    case -1377967687: {
                        return;
                    }
                    case 421830428: {
                        if (!var3.hasNext()) {
                            var6 = 1607001071;
                            continue block6;
                        }
                        ModuleButton var7 = (ModuleButton)((Object)var3.next());
                        var7.jf(false);
                        break;
                    }
                    case 525432886: {
                        if (var3.hasNext()) {
                            Module var4 = var3.next();
                            ModuleButton var5 = new ModuleButton(this, var4, var1);
                            this.nj.add(var5);
                            var1 = (byte)(var1 + 30);
                            continue block5;
                        }
                        var6 = 763172097;
                        continue block6;
                    }
                    default: {
                        var3 = this.nj.iterator();
                    }
                }
                var6 = -888168110;
            }
            break;
        }
    }

    @Override
    public void mat(RenderContext var1, int var2, int var3, float var4) {
        int var5 = 18;
        int var6 = this.lh + 8;
        int var7 = this.my + 6;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("search");
        var1.xc("search", var6 + 1, var7 + 3, var5 - 2, this.kvk);
        boolean var10000 = false;
        StringBuilder var16 = new StringBuilder("Search");
        String var8 = "Search";
        int var9 = this.lh + 32;
        int var10 = this.my + 8;
        var1.gh(var8, var9 + 1, var10 + 1, new KryptonColor(0, 0, 0, 100));
        var1.gh(var8, var9, var10, this.kvk.rhj());
        String var11 = this.zo ? "-" : "+";
        int var12 = this.lh + this.od - 20;
        int var13 = this.my + 8;
        var1.gh(var11, var12, var13, new KryptonColor(200, 200, 200, 255));
    }

    @Override
    public void hy(RenderContext var1, int var2, int var3, float var4) {
        super.hy(var1, var2, var3, var4);
        if (this.zo) {
            this.ljg(var1, var2, var3, var4);
        }
    }

    public void ljg(RenderContext var1, int var2, int var3, float var4) {
        int var16 = -1500172316;
        int var5 = this.my + 30;
        boolean var6 = this.af.lso();
        String var7 = this.af.tl();
        float var8 = var6 ? 1.0f : 0.0f;
        this.ad = (float)MathUtil.vep(var4 * 0.2f, this.ad, var8);
        KryptonColor var9 = new KryptonColor(35, 35, 40, 255);
        if (this.ad > 0.01f) {
            KryptonColor var10 = new KryptonColor((float)this.kvk.jtr(), (float)this.kvk.kj(), (float)this.kvk.lgv(), 60.0f * this.ad);
            var1.ncd(var10, this.lh - 1, var5 - 1, this.lh + this.od + 1, var5 + 35 + 1, 0.0, 0.0, 0.0, 0.0);
        }
        var1.wte(this.lh, var5, this.lh + this.od, var5 + 35, var9);
        var1.wte(this.lh + 4, var5, this.lh + this.od - 4, var5 + 1, new KryptonColor(60, 60, 65, 100));
        int var17 = var5 + 17 - 7;
        if (var7.isEmpty() && !var6) {
            boolean var10000 = false;
            StringBuilder var10001 = new StringBuilder("Search modules");
            String var18 = "Search modules";
            double var20 = var1.yuj(var18);
            int var14 = (int)((double)(this.lh + this.od / 2) - var20 / 2.0);
            var1.gh(var18, var14, var17, new KryptonColor(100, 100, 110, 180));
        } else {
            int var11 = 12;
            int var12 = this.lh + var11;
            this.af.iwk(var1, var12, var17);
        }
        var16 = 210553963;
        while (true) {
            switch (((var16 - 127777969 ^ 0x454E3637) + 254377810 ^ 0x2484158F) - 1053650235 + 1119674562) {
                case 1908156623: {
                    return;
                }
            }
            if (!var7.isEmpty()) {
                KryptonColor var26;
                boolean var22;
                int var19 = 16;
                int var21 = this.lh + this.od - var19 - 10;
                int var13 = var5 + 17 - var19 / 2;
                boolean bl = var22 = var2 >= var21 && var2 <= var21 + var19 && var3 >= var13 && var3 <= var13 + var19;
                if (var22) {
                    var1.ncd(new KryptonColor(255, 100, 100, 60), var21 - 2, var13 - 2, var21 + var19 + 2, var13 + var19 + 2, 4.0, 4.0, 4.0, 4.0);
                }
                var16 = -80109671;
                block7: while (true) {
                    switch ((var16 ^ 0x204008EC ^ 0x15C85CBC) + 2129264136 - 1312577530 - 1050419546 - 77648609) {
                        default: {
                            var26 = new KryptonColor(160, 160, 170, 200);
                            break block7;
                        }
                        case -1138590308: {
                            if (var22) {
                                var26 = new KryptonColor(255, 100, 100, 255);
                                break block7;
                            }
                            var16 = -38209712;
                            continue block7;
                        }
                    }
                    break;
                }
                KryptonColor var15 = var26;
                var1.gh("X", var21 + 2, var13 + 1, var15);
            }
            var16 = -2031168525;
        }
    }

    @Override
    public KryptonColor fb(int var1) {
        return ColorUtil.ruo(255, var1);
    }

    @Override
    public int ya() {
        return 30;
    }

    @Override
    public int eyg() {
        return 65;
    }

    public void kbm() {
        int var7 = -2050243692;
        String var1 = this.af.tl().toLowerCase().replace(" ", "");
        if (var1.isEmpty()) {
            Iterator var8 = this.nj.iterator();
            block6: while (true) {
                var7 = 342097028;
                block7: while (true) {
                    switch ((var7 ^ 0x4AB00C82 ^ 0x2589B23E ^ 0x7EBE02DE) + 1213232794 + 1021684391 + 1981543370) {
                        case 20338161: {
                            if (var8.hasNext()) {
                                ModuleButton var9 = (ModuleButton)var8.next();
                                var9.jf(false);
                                continue block6;
                            }
                            var7 = 142640427;
                            continue block7;
                        }
                    }
                    break;
                }
                break;
            }
            return;
        }
        int var2 = 0;
        Iterator var3 = this.nj.iterator();
        block8: while (true) {
            var7 = -1359793188;
            while (true) {
                switch ((var7 + 489422941 + 950838981 - 1346499145 ^ 0x72EAF0B5) + 132605838 - 726978799) {
                    case -1642944449: {
                        return;
                    }
                }
                if (var3.hasNext()) {
                    ModuleButton var4 = (ModuleButton)var3.next();
                    if (var2 >= 10) {
                        var4.jf(false);
                        continue block8;
                    }
                    String var5 = var4.btm.getName().toLowerCase().replace(" ", "");
                    boolean var6 = var5.contains(var1);
                    var4.jf(var6);
                    if (!var6) continue block8;
                    ++var2;
                    continue block8;
                }
                var7 = -1378603972;
            }
            break;
        }
    }

    @Override
    public void fw(class_11908 var1) {
        if (this.af.lso()) {
            this.af.dg(var1);
        }
        super.fw(var1);
    }

    public void zai(class_11905 var1) {
        char var2;
        if (this.af.lso() && (Character.isLetterOrDigit(var2 = (char)var1.comp_4793()) || var2 == ' ' || var2 == '-' || var2 == '_')) {
            this.af.wto(var1);
        }
    }

    @Override
    public void mwf(class_11909 var1, boolean var2) {
        int var7 = 1721083107;
        if (this.zo && this.pas(var1.comp_4798(), var1.comp_4799())) {
            this.af.mie(true);
            if (!this.af.tl().isEmpty()) {
                int var3 = this.my + 30;
                int var4 = 16;
                int var5 = this.lh + this.od - var4 - 12;
                int var6 = var3 + 17 - var4 / 2;
                if (var1.comp_4798() >= (double)var5 && var1.comp_4798() <= (double)(var5 + var4) && var1.comp_4799() >= (double)var6 && var1.comp_4799() <= (double)(var6 + var4)) {
                    this.af.xkj();
                    return;
                }
            }
            var7 = 643807944;
        } else {
            var7 = -62931399;
        }
        block3: while (true) {
            switch (((var7 - 274077987 ^ 0x46EBD9A2) + 1249806499 ^ 0x64D19E44) + 2027620260 - 1288587063) {
                default: {
                    this.af.mie(false);
                    var7 = 643807944;
                    continue block3;
                }
                case 733831003: 
            }
            break;
        }
        super.mwf(var1, var2);
    }

    @Override
    public void rr() {
        super.rr();
        this.af.mie(true);
    }

    public boolean pas(double var1, double var3) {
        int var5 = this.my + 30;
        return var1 > (double)this.lh && var1 < (double)(this.lh + this.od) && var3 > (double)var5 && var3 < (double)(var5 + 35);
    }
}

