/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 */
package kr;

import kr.Hud;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleCategory;
import kr.NotificationType;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;

public class HudEntry {
    protected Hud sme;
    public String yor;
    public boolean gw;
    public ModuleCategory mi;
    public long z;
    public float nxn;
    public boolean po;
    public String rjk;
    public String mjh;
    public class_1799 qcq;
    public KryptonColor ijm;
    public long nil;
    public NotificationType fzt;
    private static final int[] tvd = new int[]{0, 1, 2, 3, 4, 5, 5};

    public HudEntry(Hud var1, String var2, boolean var3, ModuleCategory var4) {
        this.sme = var1;
        this.nxn = 0.0f;
        this.po = false;
        this.yor = var2;
        this.gw = var3;
        this.mi = var4;
        this.z = System.currentTimeMillis();
        this.rjk = null;
        this.mjh = null;
        this.qcq = null;
        this.ijm = null;
        this.nil = 0L;
        this.fzt = null;
    }

    public HudEntry(Hud var1, String var2, String var3, class_1799 var4, KryptonColor var5, long var6) {
        this.sme = var1;
        this.nxn = 0.0f;
        this.po = false;
        this.yor = null;
        this.gw = true;
        this.mi = null;
        this.z = System.currentTimeMillis();
        this.rjk = var2;
        this.mjh = var3;
        this.qcq = var4;
        this.ijm = var5;
        this.nil = var6;
        this.fzt = null;
    }

    public HudEntry(Hud var1, NotificationType var2, String var3, String var4, class_1799 var5, long var6) {
        this.sme = var1;
        this.nxn = 0.0f;
        this.po = false;
        this.yor = null;
        this.gw = true;
        this.mi = null;
        this.z = System.currentTimeMillis();
        this.rjk = var3;
        this.mjh = var4;
        this.qcq = var5;
        this.ijm = var2 != null ? var2.cmc() : null;
        this.nil = var6;
        this.fzt = var2;
    }

    public NotificationType zpr() {
        return this.fzt;
    }

    public void bps() {
        this.po = true;
    }

    public boolean gzgw() {
        return this.rjk != null;
    }

    public long bnv() {
        return this.gzgw() ? this.nil : (long)this.sme.ph.fzg();
    }

    public String ocu() {
        return this.gzgw() ? this.rjk : this.yor;
    }

    public String ily() {
        String var10000;
        int var1 = 0x7D88D7;
        if (this.gzgw()) {
            var10000 = this.mjh;
        } else {
            StringBuilder var6;
            StringBuilder var10001;
            int var5;
            var1 = 1878784094;
            block9: while (true) {
                switch ((var1 - 1859195815 - 522272344 + 1289891357 - 392233859 ^ 0x4ED59D11) + 1098537733) {
                    case -1697011475: {
                        if (!this.gw) {
                            var1 = -1939745816;
                            continue block9;
                        }
                        var5 = 0;
                        var10001 = new StringBuilder("\u08d7\u0b37\u0d77\u03d7\u0b17\u0ab7\u0ab7\u0b97\u03d7\u0ab7\u0b97\u0b37\u0b17\u0c57\u0ab7\u0b57\u0397");
                        var1 = 990650911;
                        break block9;
                    }
                    default: {
                        var5 = 0;
                        var10001 = new StringBuilder("\u2355\u2fd5\u38d5\u0f55\u3055\u31d5\u31d5\u3655\u0f55\u3155\u33d5\u38d5\u2fd5\u3055\u3555\u31d5\u3155\u1655");
                        var1 = 1758395602;
                    }
                }
                break;
            }
            block10: while (true) {
                switch (var1 + 2039339964 + 2056952220 - 263631682 ^ 0x30A6A63D ^ 0x5586CF1E ^ 0x789D6313) {
                    case 46198277: {
                        var6 = var10001;
                        if (var5 >= 17) {
                            var1 = -482000958;
                            break block10;
                        }
                        int var15 = (var10001.charAt(var5) ^ 0x4B) + 95 + 236 ^ 0xE7;
                        char var16 = (char)((var15 & 0xFFE0) >> 5 | var15 << 11);
                        var10001.setCharAt(var5, (char)((var15 & 0xFFE0) >> 5 | var15 << 11));
                        ++var5;
                        var1 = 990650911;
                        continue block10;
                    }
                    default: {
                        var6 = var10001;
                        if (var5 >= 18) {
                            var1 = -951064217;
                            break block10;
                        }
                        int var9 = var10001.charAt(var5) + 98 + 73;
                        char var12 = (char)((((((var9 & 0) >> 16 | var9 << 0) & 0xFF80) >> 7 | ((var9 & 0) >> 16 | var9 << 0) << 9) & 0xFFFF) >> 0 | ((((var9 & 0) >> 16 | var9 << 0) & 0xFF80) >> 7 | ((var9 & 0) >> 16 | var9 << 0) << 9) << 16);
                        var10001.setCharAt(var5, (char)((((((var9 & 0) >> 16 | var9 << 0) & 0xFF80) >> 7 | ((var9 & 0) >> 16 | var9 << 0) << 9) & 0xFFFF) >> 0 | ((((var9 & 0) >> 16 | var9 << 0) & 0xFF80) >> 7 | ((var9 & 0) >> 16 | var9 << 0) << 9) << 16));
                        ++var5;
                        var1 = 1758395602;
                        continue block10;
                    }
                }
                break;
            }
            switch (var1 + 545099727 - 1793260285 - 1651600301 - 1600062043 - 1064550990 ^ 0x6575D51B) {
                case -219254491: {
                    var10000 = var6.toString();
                    break;
                }
                default: {
                    var10000 = var6.toString();
                }
            }
        }
        return var10000;
    }

    public class_1799 xmv() {
        int var1 = 1494229319;
        if (this.gzgw()) {
            return this.qcq;
        }
        var1 = -779364902;
        block15: while (true) {
            switch (var1 + 893670902 + 409787708 - 2045219289 - 1828470132 + 1278782399 - 1161149385) {
                case -1074778457: {
                    return new class_1799((class_1935)class_1802.field_8106);
                }
                case -946369690: {
                    return new class_1799((class_1935)class_1802.field_8449);
                }
                case -575222213: {
                    return new class_1799((class_1935)class_1802.field_8619);
                }
                case 782889587: {
                    return new class_1799((class_1935)class_1802.field_22022);
                }
                case 1063004597: {
                    switch (((tvd[this.mi.ordinal()] - 1463299848 ^ 0x5E6CAB32 ^ 0x7DDA2C7B) - 1032433699 ^ 0x2B0B4FF9) - 1864499657) {
                        case -137697633: {
                            var1 = -516051866;
                            continue block15;
                        }
                        case -137697632: {
                            var1 = 1877375584;
                            continue block15;
                        }
                        case -137697630: {
                            var1 = 1506228107;
                            continue block15;
                        }
                        case -137697621: {
                            var1 = -1059479912;
                            continue block15;
                        }
                        case -137697619: {
                            var1 = -306415097;
                            continue block15;
                        }
                    }
                    var1 = 1377819340;
                    continue block15;
                }
                case 1326317633: {
                    return new class_1799((class_1935)class_1802.field_8137);
                }
            }
            break;
        }
        return new class_1799((class_1935)class_1802.field_17532);
    }

    public KryptonColor tnt(float var1) {
        int var2 = -1806102681;
        if (this.gzgw()) {
            return new KryptonColor(50.0f, 55.0f, 60.0f, 220.0f * var1);
        }
        var2 = 1637469089;
        block3: while (true) {
            switch (var2 + 1859699904 - 203688080 + 682554299 - 1024597338 - 2048021014 ^ 0x1D11EEAD) {
                default: {
                    if (this.gw) {
                        return new KryptonColor(50.0f, 55.0f, 60.0f, 220.0f * var1);
                    }
                    var2 = -1722322926;
                    continue block3;
                }
                case 1887919648: 
            }
            break;
        }
        return new KryptonColor(55.0f, 45.0f, 45.0f, 220.0f * var1);
    }

    public KryptonColor ce(float var1) {
        int var2 = -138640717;
        if (this.gzgw()) {
            return new KryptonColor((float)this.ijm.jtr(), (float)this.ijm.kj(), (float)this.ijm.lgv(), 255.0f * var1);
        }
        var2 = -1647986259;
        while (true) {
            switch (((var2 ^ 0x547A281B) - 1936746703 + 2055638151 ^ 0x7C71322C) + 1054928694 + 805512920) {
                case -750623380: {
                    return new KryptonColor(240.0f, 70.0f, 70.0f, 255.0f * var1);
                }
            }
            if (this.gw) {
                return new KryptonColor(40.0f, 200.0f, 80.0f, 255.0f * var1);
            }
            var2 = 1164145057;
        }
    }

    public void ees() {
        int var5 = 500614233;
        long var1 = System.currentTimeMillis() - this.z;
        long var3 = this.bnv();
        if (var1 < 300L) {
            this.nxn = MathUtil.qpr(this.nxn, 1.0f, 20.0f);
            var5 = 1112238876;
        } else {
            var5 = 1103713137;
        }
        block4: while (true) {
            switch ((var5 - 2111228491 - 446857318 ^ 0x6B41AB01) + 1845201075 - 591008274 - 1977391898) {
                case -1762230456: {
                    if (var1 < var3 - 300L) {
                        this.nxn = 1.0f;
                        var5 = 1112238876;
                        continue block4;
                    }
                    var5 = -388904321;
                    continue block4;
                }
                case -1753717007: {
                    return;
                }
            }
            this.nxn = MathUtil.qpr(this.nxn, 0.0f, 20.0f);
            var5 = 1112238876;
        }
    }

    public float sud() {
        int var5 = -1895720340;
        long var1 = System.currentTimeMillis() - this.z;
        long var3 = this.bnv();
        if (var1 < 200L) {
            return (float)var1 / 200.0f;
        }
        var5 = 2097591698;
        block3: while (true) {
            switch (((var5 ^ 0x46780B23) - 577110024 ^ 0x1C750E5D) + 2085301737 - 1854920606 ^ 0x331E1EC5) {
                default: {
                    if (var1 > var3 - 200L) {
                        return 1.0f - (float)(var1 - (var3 - 200L)) / 200.0f;
                    }
                    var5 = 1168138162;
                    continue block3;
                }
                case 970764250: 
            }
            break;
        }
        return 1.0f;
    }

    public float dvo() {
        return this.nxn;
    }

    public float hco() {
        long var1 = System.currentTimeMillis() - this.z;
        long var3 = this.bnv();
        return Math.max(0.0f, Math.min(1.0f, 1.0f - (float)var1 / (float)var3));
    }

    public boolean yxv() {
        int var1 = 1943911889;
        var1 = !this.po && System.currentTimeMillis() - this.z <= this.bnv() ? 34056209 : 211690923;
        return switch (((var1 ^ 0x4974AC9) - 1787820599 + 520332630 - 390224511 ^ 0x787B409F) - 384050646) {
            case -992653807 -> false;
            default -> true;
        };
    }

    public boolean hbv(float var1, float var2, float var3, float var4, float var5, float var6) {
        return var1 >= var3 && var1 <= var3 + var5 && var2 >= var4 && var2 <= var4 + var6;
    }
}

