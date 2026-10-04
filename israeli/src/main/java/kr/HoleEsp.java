/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1922
 *  net.minecraft.class_1923
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 */
package kr;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.Hole;
import kr.HoleBlockCache;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;

public class HoleEsp
extends Module {
    public NumberSetting fzr;
    public BooleanSetting lqc;
    public BooleanSetting lyo;
    public NumberSetting jv;
    public Set bwr;
    public Set or;
    public Set tz;
    public ExecutorService hmv;

    public HoleEsp() {
        super("Hole ESP", "Shows holes to check if someone has already found the base", -1, ModuleCategory.BASEFINDING);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Hole ESP");
        String var2 = "Hole ESP";
        boolean var12 = false;
        StringBuilder var26 = new StringBuilder("Shows holes to check if someone has already found the base");
        var10001 = false;
        var10002 = new StringBuilder("Min Depth");
        this.fzr = new NumberSetting("Min Depth", 1.0, 20.0, 4.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("1x1 Holes");
        this.lqc = new BooleanSetting("1x1 Holes", true);
        var10001 = false;
        var10002 = new StringBuilder("3x1 Holes");
        this.lyo = new BooleanSetting("3x1 Holes", true);
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 120.0, 1.0);
        this.bwr = ConcurrentHashMap.newKeySet();
        this.or = ConcurrentHashMap.newKeySet();
        this.tz = ConcurrentHashMap.newKeySet();
        this.addSettings(this.fzr, this.lqc, this.lyo, this.jv);
    }

    @Override
    public void onEnable() {
        this.hmv = Executors.newSingleThreadExecutor();
        this.bwr.clear();
        this.or.clear();
        this.tz.clear();
        if (this.mc.field_1724 != null && this.mc.field_1687 != null) {
            for (class_2818 var2 : WorldHelper.zo()) {
                this.su(var2);
            }
        }
        super.onEnable();
    }

    @Override
    public void onDisable() {
        if (this.hmv != null && !this.hmv.isShutdown()) {
            this.hmv.shutdownNow();
        }
        this.bwr.clear();
        this.or.clear();
        this.tz.clear();
        super.onDisable();
    }

    @EventHandler
    public void aw(GameJoinEvent var1) {
        this.bwr.clear();
        this.or.clear();
        this.tz.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.mc.field_1687 != null) {
            class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
            this.su(var2);
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent param1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        double px = this.mc.field_1724.method_23317();
        double pz = this.mc.field_1724.method_23321();
        double renderDistSq = 16384.0;
        KryptonColor fill1 = new KryptonColor(255, 80, 80, (int)this.jv.ati());
        KryptonColor line1 = new KryptonColor(255, 60, 60, 200);
        KryptonColor fill3 = new KryptonColor(255, 170, 60, (int)this.jv.ati());
        KryptonColor line3 = new KryptonColor(255, 170, 60, 200);
        this.drawSet(param1.xhi, this.bwr, px, pz, renderDistSq, fill1, line1);
        this.drawSet(param1.xhi, this.or, px, pz, renderDistSq, fill3, line3);
    }

    private void drawSet(RenderState rs, Set holes, double px, double pz, double renderDistSq, KryptonColor fill, KryptonColor line) {
        if (holes == null || holes.isEmpty()) {
            return;
        }
        for (Object o : holes) {
            double dz;
            double dx;
            if (!(o instanceof Hole)) continue;
            Hole h = (Hole)o;
            double x1 = h.la;
            double z1 = h.ioi;
            double x2 = x1 + (double)h.od;
            double z2 = z1 + (double)h.tbu;
            double y2 = h.ozg;
            double y1 = h.mjo;
            if (y2 <= y1 || (dx = (x1 + x2) / 2.0 - px) * dx + (dz = (z1 + z2) / 2.0 - pz) * dz > renderDistSq) continue;
            rs.vqo(x1, y1, z1, x2, y2, z2, fill, line, EspStyle.mko, 0);
        }
    }

    public void su(class_2818 var1) {
        this.hmv.submit(() -> {
            int var11 = 117060707;
            var11 = this.mc.field_1687 != null && this.isEnabled() ? -623133503 : 1409539447;
            switch ((var11 - 881782666 ^ 0x663B7783 ^ 0x4443DA32) + 1156229332 - 1278683188 + 1936348942) {
                default: {
                    return;
                }
                case -263047116: 
            }
            class_1923 var2 = var1.method_12004();
            if (!this.tz.contains(var2)) {
                this.tz.add(var2);
                int var3 = var2.method_8326();
                int var4 = var2.method_8328();
                int var5 = this.mc.field_1687.method_31607();
                int var6 = this.mc.field_1687.method_31605();
                HoleBlockCache var7 = new HoleBlockCache();
                int var8 = this.fzr.fzg();
                int var9 = var3;
                block11: while (true) {
                    var11 = 1568585895;
                    while (true) {
                        switch ((var11 - 509649430 + 411643943 ^ 0x203AC09 ^ 0x5F7694DD) - 78835989 + 1420276217) {
                            case 1266156262: {
                                return;
                            }
                        }
                        if (var9 < var3 + 16) {
                            int var10 = var4;
                            block13: while (true) {
                                var11 = 616442669;
                                block14: while (true) {
                                    switch ((var11 - 2115759229 ^ 0x4603D45A) + 914442083 - 1265584837 - 1687300850 ^ 0x4740ED23) {
                                        default: {
                                            ++var9;
                                            continue block11;
                                        }
                                        case -1062099879: {
                                            ++var10;
                                            continue block13;
                                        }
                                        case 543248821: {
                                            if (var10 < var4 + 16) {
                                                if (this.lqc.ax()) {
                                                    this.wjk(var7, var9, var10, var5, var6, var8);
                                                }
                                                var11 = 467160268;
                                                continue block14;
                                            }
                                            var11 = -1768390568;
                                            continue block14;
                                        }
                                        case 629106914: 
                                    }
                                    if (this.lyo.ax()) {
                                        this.srb(var7, var9, var10, var5, var6, var8);
                                        this.ws(var7, var9, var10, var5, var6, var8);
                                    }
                                    var11 = -980512751;
                                }
                                break;
                            }
                        }
                        var11 = -1395790651;
                    }
                    break;
                }
            }
        });
    }

    public void wjk(HoleBlockCache var1, int var2, int var3, int var4, int var5, int var6) {
        int var10 = -1453257541;
        int var7 = 0;
        int var8 = 0;
        int var9 = var4;
        block7: while (true) {
            var10 = -1977347907;
            block8: while (true) {
                switch (var10 - 1656750363 ^ 0x175F1CF7 ^ 0x32B603C4 ^ 0x51F5AB75 ^ 0x49454790 ^ 0x3FD0B081) {
                    case -1957083435: {
                        return;
                    }
                    case 636308725: {
                        if (var9 >= var5) {
                            var10 = -815135131;
                            continue block8;
                        }
                        if (!this.sl(var1, var2, var9, var3)) {
                            var10 = -1957718097;
                            continue block8;
                        }
                        ++var7;
                        if (var8 != 0) break;
                        var8 = var9;
                        break;
                    }
                    case 705091011: {
                        if (var7 >= var6) {
                            this.bwr.add(new Hole(var2, var3, var8, var8 + var7, 1, 1));
                        }
                        var10 = -1840132171;
                        continue block8;
                    }
                    default: {
                        var7 = 0;
                        var8 = 0;
                        break;
                    }
                    case 1847805469: {
                        if (var7 >= var6) {
                            this.bwr.add(new Hole(var2, var3, var8, var8 + var7, 1, 1));
                        }
                        var10 = -326105443;
                        continue block8;
                    }
                    case 1877507729: {
                        ++var9;
                        continue block7;
                    }
                }
                var10 = -803127583;
            }
            break;
        }
    }

    public void srb(HoleBlockCache var1, int var2, int var3, int var4, int var5, int var6) {
        int var10 = 1154281345;
        int var7 = 0;
        int var8 = 0;
        int var9 = var4;
        block7: while (true) {
            var10 = 97040384;
            block8: while (true) {
                switch (((var10 ^ 0x7C1DB3C8) + 646381937 + 1959071075 - 711363753 ^ 0x189AFE6E) + 322236528) {
                    default: {
                        if (var7 >= var6) {
                            this.or.add(new Hole(var2, var3, var8, var8 + var7, 3, 1));
                        }
                        var10 = 1290745265;
                        continue block8;
                    }
                    case -914597356: {
                        ++var9;
                        continue block7;
                    }
                    case -864557254: {
                        var7 = 0;
                        var8 = 0;
                        break;
                    }
                    case -411046385: {
                        return;
                    }
                    case 89482253: {
                        if (var9 >= var5) {
                            var10 = -897672633;
                            continue block8;
                        }
                        if (!this.lo(var1, var2, var9, var3)) {
                            var10 = 1718812865;
                            continue block8;
                        }
                        ++var7;
                        if (var8 != 0) break;
                        var8 = var9;
                        break;
                    }
                    case 1392985668: {
                        if (var7 >= var6) {
                            this.or.add(new Hole(var2, var3, var8, var8 + var7, 3, 1));
                        }
                        var10 = 670511630;
                        continue block8;
                    }
                }
                var10 = 1105569367;
            }
            break;
        }
    }

    public void ws(HoleBlockCache var1, int var2, int var3, int var4, int var5, int var6) {
        int var10 = -927615438;
        int var7 = 0;
        int var8 = 0;
        int var9 = var4;
        block7: while (true) {
            var10 = 738795392;
            block8: while (true) {
                switch (var10 + 2064962777 + 801982367 - 1257937635 + 691817937 + 1762967982 + 75745188) {
                    case -1846743019: {
                        ++var9;
                        continue block7;
                    }
                    case -1511020322: {
                        var7 = 0;
                        var8 = 0;
                        break;
                    }
                    case -18641667: {
                        if (var7 >= var6) {
                            this.or.add(new Hole(var2, var3, var8, var8 + var7, 1, 3));
                        }
                        var10 = -1355591642;
                        continue block8;
                    }
                    default: {
                        if (var7 >= var6) {
                            this.or.add(new Hole(var2, var3, var8, var8 + var7, 1, 3));
                        }
                        var10 = 1694098756;
                        continue block8;
                    }
                    case 583366712: {
                        if (var9 >= var5) {
                            var10 = 706408908;
                            continue block8;
                        }
                        if (!this.ed(var1, var2, var9, var3)) {
                            var10 = 136787013;
                            continue block8;
                        }
                        ++var7;
                        if (var8 != 0) break;
                        var8 = var9;
                        break;
                    }
                    case 1538670076: {
                        return;
                    }
                }
                var10 = -1691314339;
            }
            break;
        }
    }

    public boolean bxf(class_2680 var1) {
        return var1.method_26220((class_1922)this.mc.field_1687, class_2338.field_10980).method_1110();
    }

    public boolean sl(HoleBlockCache var1, int var2, int var3, int var4) {
        int var6 = -763334492;
        class_2680 var5 = var1.vq(var2, var3, var4);
        if (!this.bxf(var5)) {
            return false;
        }
        var6 = 641637786;
        block3: while (true) {
            switch ((var6 ^ 0x814DE8E ^ 0x5D0579B2 ^ 0x55690E23 ^ 0x2F2EC3FC) + 1067064977 ^ 0x7B02F124) {
                default: {
                    if (!(this.bxf(var1.vq(var2 - 1, var3, var4)) || this.bxf(var1.vq(var2 + 1, var3, var4)) || this.bxf(var1.vq(var2, var3, var4 - 1)) || this.bxf(var1.vq(var2, var3, var4 + 1)))) {
                        return true;
                    }
                    var6 = -770272114;
                    continue block3;
                }
                case 1205464538: 
            }
            break;
        }
        return false;
    }

    public boolean lo(HoleBlockCache var1, int var2, int var3, int var4) {
        int var5 = 765237318;
        if (!this.bxf(var1.vq(var2, var3, var4))) {
            return false;
        }
        var5 = 247476168;
        block5: while (true) {
            switch (((var5 - 1557772233 ^ 0x33303310 ^ 0x10518CDD) + 1645618041 ^ 0x41C19EA4) - 17466558) {
                case -2147291078: {
                    return false;
                }
                case -1269698479: {
                    if (!this.bxf(var1.vq(var2 + 1, var3, var4))) {
                        return false;
                    }
                    var5 = 1937422775;
                    continue block5;
                }
                default: {
                    if (!this.bxf(var1.vq(var2 + 2, var3, var4))) {
                        return false;
                    }
                    var5 = -747979271;
                    continue block5;
                }
                case -121848044: 
            }
            if (!(this.bxf(var1.vq(var2 - 1, var3, var4)) || this.bxf(var1.vq(var2 + 3, var3, var4)) || this.bxf(var1.vq(var2, var3, var4 - 1)) || this.bxf(var1.vq(var2, var3, var4 + 1)) || this.bxf(var1.vq(var2 + 1, var3, var4 - 1)) || this.bxf(var1.vq(var2 + 1, var3, var4 + 1)) || this.bxf(var1.vq(var2 + 2, var3, var4 - 1)) || this.bxf(var1.vq(var2 + 2, var3, var4 + 1)))) {
                return true;
            }
            var5 = -625921801;
        }
    }

    public boolean ed(HoleBlockCache var1, int var2, int var3, int var4) {
        int var5 = -1581659991;
        if (!this.bxf(var1.vq(var2, var3, var4))) {
            return false;
        }
        var5 = -2066836453;
        block5: while (true) {
            switch ((var5 ^ 0x4277733) + 890443358 + 681916520 - 1430555629 - 1759543026 - 1173188162) {
                case -2122986217: {
                    return false;
                }
                case -920762798: {
                    if (!this.bxf(var1.vq(var2, var3, var4 + 2))) {
                        return false;
                    }
                    var5 = -1966779733;
                    continue block5;
                }
                default: {
                    if (!this.bxf(var1.vq(var2, var3, var4 + 1))) {
                        return false;
                    }
                    var5 = 1801389982;
                    continue block5;
                }
                case -393741507: 
            }
            if (!(this.bxf(var1.vq(var2, var3, var4 - 1)) || this.bxf(var1.vq(var2, var3, var4 + 3)) || this.bxf(var1.vq(var2 - 1, var3, var4)) || this.bxf(var1.vq(var2 + 1, var3, var4)) || this.bxf(var1.vq(var2 - 1, var3, var4 + 1)) || this.bxf(var1.vq(var2 + 1, var3, var4 + 1)) || this.bxf(var1.vq(var2 - 1, var3, var4 + 2)) || this.bxf(var1.vq(var2 + 1, var3, var4 + 2)))) {
                return true;
            }
            var5 = 602439745;
        }
    }
}

