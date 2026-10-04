/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 */
package kr;

import java.util.ArrayList;
import java.util.Iterator;
import kr.ClickGuiScreen;
import kr.ColorUtil;
import kr.FontBaker;
import kr.GuiPanel;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleButton;
import kr.ModuleCategory;
import kr.RenderContext;
import kr.ah;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;

public class CategoryPanel
extends GuiPanel {
    public static int vah = 30;
    public ModuleCategory mi;

    public CategoryPanel(int var1, int var2, int var3, int var4, ModuleCategory var5, ClickGuiScreen var6) {
        super(var1, var2, var3, var6);
        this.mi = var5;
        this.op();
    }

    @Override
    public void gdp() {
        int var6 = 742392485;
        int var1 = 30;
        ArrayList var2 = new ArrayList(KryptonClient.euq.xp().ocp(this.mi));
        Iterator var3 = var2.iterator();
        block3: while (true) {
            var6 = -1045664935;
            block4: while (true) {
                switch ((var6 ^ 0x5CB5FBD3) + 904580196 + 1021940789 + 637490141 - 1340945518 ^ 0x395558EA) {
                    case -548059016: {
                        if (var3.hasNext()) {
                            Module var4 = (Module)var3.next();
                            ModuleButton var5 = new ModuleButton(this, var4, var1);
                            var5.jf(true);
                            this.nj.add(var5);
                            var1 = (byte)(var1 + 30);
                            continue block3;
                        }
                        var6 = -1681434168;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    @Override
    public void mat(RenderContext var1, int var2, int var3, float var4) {
        KryptonColor var5 = ColorUtil.ruo(255, this.mi.ordinal());
        int var6 = 18;
        int var7 = this.lh + 8;
        int var8 = this.my + 6;
        if (FontBaker.kd(this.mi.pzn)) {
            var1.xc(this.mi.pzn, var7 + 1, var8 + 3, var6 - 2, var5);
        } else {
            class_1799 var9 = this.upw(this.mi);
            if (var9 != null) {
                var1.wah(var9, var7, var8, var6, 1.25f);
            }
        }
        String var15 = this.mi.name;
        int var10 = this.lh + 32;
        int var11 = this.my + 8;
        var1.gh(var15, var10 + 1, var11 + 1, new KryptonColor(0, 0, 0, 100));
        var1.gh(var15, var10, var11, var5.rhj());
        String var12 = this.zo ? "-" : "+";
        int var13 = this.lh + this.od - 20;
        int var14 = this.my + 8;
        var1.gh(var12, var13, var14, new KryptonColor(200, 200, 200, 255));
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
        return 30;
    }

    public class_1799 upw(ModuleCategory var1) {
        if (FontBaker.kd(var1.pzn)) {
            return null;
        }
        int var2 = -1018772377;
        return switch (((switch ((ah.tvd[var1.ordinal()] ^ 0x32800124) + 686552234 + 1317334583 - 935794853 - 598460064 ^ 0x644C4324) {
            case 707938277 -> -1932107514;
            default -> -1279009679;
        }) - 1080915150 - 1044645633 - 1746562940 + 1109191622 ^ 0x2829A055) + 751611612) {
            case -321163088 -> new class_1799((class_1935)class_1802.field_17532);
            default -> new class_1799((class_1935)class_1802.field_8106);
        };
    }

    public ModuleCategory vvl() {
        return this.mi;
    }
}

