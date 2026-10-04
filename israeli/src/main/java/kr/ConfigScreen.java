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

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kr.CategoryEntry;
import kr.ConfigAction;
import kr.ConfigManager;
import kr.DrawHelper;
import kr.FontRenderer;
import kr.GlBatch;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.KryptonScreenRenderer;
import kr.MathUtil;
import kr.ModScreen;
import kr.RenderContext;
import kr.SearchResult;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ConfigScreen
extends class_437
implements KryptonScreenRenderer,
ModScreen {
    public static int cnl = 920;
    public static int tqa = 570;
    public static int wms = 54;
    public static int lsf = 38;
    public static int fsi = 68;
    public static int ggz = 68;
    public static int uii = 120;
    public static int rrb = 10;
    public static int sis = 66;
    public static int sm = 20;
    public static int teo = 108;
    public static int wio = 24;
    public static int rvo = 10;
    public static int ylh = 0;
    public static int afy = 1;
    public static double emt = 0.82;
    public static KryptonColor jyx = new KryptonColor(0, 0, 0, 80);
    public static KryptonColor grt = new KryptonColor(20, 20, 28, 220);
    public static KryptonColor hyc = new KryptonColor(255, 255, 255, 35);
    public static KryptonColor zso = new KryptonColor(255, 255, 255, 5);
    public static KryptonColor ayn = new KryptonColor(0, 0, 0, 150);
    public static KryptonColor tto = new KryptonColor(18, 18, 24, 195);
    public static KryptonColor uq = new KryptonColor(0, 0, 0, 0);
    public static KryptonColor bar = new KryptonColor(0, 0, 0, 18);
    public static KryptonColor cvn = new KryptonColor(0, 0, 0, 30);
    public static KryptonColor uqp = new KryptonColor(255, 255, 255, 8);
    public static KryptonColor roh = new KryptonColor(18, 18, 25, 255);
    public static KryptonColor ibv = new KryptonColor(27, 27, 35, 255);
    public static KryptonColor pyr = new KryptonColor(255, 255, 255, 12);
    public static KryptonColor gdq = new KryptonColor(30, 30, 48, 150);
    public static KryptonColor sp = new KryptonColor(45, 45, 68, 180);
    public static KryptonColor srx = new KryptonColor(148, 38, 38, 210);
    public static KryptonColor uh = new KryptonColor(188, 55, 55, 240);
    public static KryptonColor hci = new KryptonColor(36, 150, 68, 210);
    public static KryptonColor lxm = new KryptonColor(46, 183, 84, 240);
    public static KryptonColor gnt = new KryptonColor(165, 50, 70, 210);
    public static KryptonColor hum = new KryptonColor(200, 70, 94, 240);
    public static KryptonColor tuo = new KryptonColor(148, 98, 26, 210);
    public static KryptonColor gbs = new KryptonColor(184, 124, 38, 240);
    public static KryptonColor tnh = new KryptonColor(20, 20, 30, 140);
    public static KryptonColor zve = KryptonColor.olz;
    public static KryptonColor vlw = new KryptonColor(160, 160, 185, 255);
    public static KryptonColor fh = new KryptonColor(90, 90, 120, 255);
    public List<CategoryEntry> xvl = new ArrayList<CategoryEntry>();
    public List egv = new ArrayList();
    public TextField em = new TextField("", 64);
    public int wpn = 0;
    public boolean git = false;
    public String zzq = null;
    public long lzr = 0L;
    public int zwm = 3;
    public int qdu = 0;
    public int xv = 0;
    public ConfigAction qvr = ConfigAction.ev;
    public boolean ht = false;
    public String ikh = null;
    public String qwi;
    public int pdl;
    public int xnj;
    public int djn;
    public int rpb;
    public int ez;
    public int jga;
    public int pgf;
    public int oy;

    public ConfigScreen() {
        super((class_2561)class_2561.method_43473());
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("likes");
        this.qwi = "likes";
    }

    public void method_56131() {
        if (this.field_22787 != null) {
            super.method_56131();
        }
    }

    public void method_25420(class_332 var1, int var2, int var3, float var4) {
    }

    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        int var5 = 555840954;
        if (KryptonClient.lr.field_1755 == this) {
            if (KryptonClient.euq.os != null) {
                KryptonClient.euq.os.method_25394(var1, 0, 0, var4);
            }
            var5 = 133485111;
        } else {
            var5 = -1650401999;
        }
        while (true) {
            switch ((var5 - 1727697946 ^ 0x2B1E51B3) - 141165952 + 239075733 + 922990971 + 937372480) {
                case -1838089868: {
                    return;
                }
            }
            super.method_25394(var1, var2, var3, var4);
            var5 = -1650401999;
        }
    }

    public void method_25426() {
        super.method_25426();
        KryptonClient.euq.ql = this;
        this.nvc();
    }

    public void method_25432() {
        super.method_25432();
        if (KryptonClient.euq.ql == this) {
            KryptonClient.euq.ql = null;
        }
    }

    public void method_25419() {
        KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
    }

    public boolean method_25421() {
        return false;
    }

    public ConfigManager sgh() {
        return KryptonClient.euq.qn;
    }

    public void nvc() {
        int var1 = 1146132518;
        this.git = true;
        var1 = switch (((this.wpn ^ 0x664049C4) + 269780776 + 451989127 - 2111093818 ^ 0x6395153A) + 113964523) {
            case 2008083435 -> 1429124082;
            case 2008083438 -> 1546356877;
            default -> 637137077;
        };
        while (true) {
            switch ((var1 + 1719426217 + 232009165 + 828350396 ^ 0x653601D9) + 1259079912 + 1208863891) {
                default: {
                    this.sgh().ucc();
                    break;
                }
                case 855815544: {
                    this.sgh().vd(this.qwi);
                    break;
                }
                case 1102442681: {
                    return;
                }
            }
            var1 = 637137077;
        }
    }

    public void ds(int var1, List var2) {
        this.git = false;
        this.zwm = var1;
        this.xvl.clear();
        this.xvl.addAll(var2);
    }

    public void ehf(List var1) {
        this.git = false;
        this.egv.clear();
        this.egv.addAll(var1);
    }

    public void qvo() {
        this.git = false;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Saved!");
        this.lta("Saved!");
        if (this.wpn == 0) {
            this.nvc();
        }
    }

    public void nyt() {
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Config deleted.");
        this.lta("Config deleted.");
        if (this.wpn == 0) {
            this.nvc();
        }
    }

    public void qsg() {
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Liked!");
        this.lta("Liked!");
        if (this.wpn == 1) {
            this.nvc();
        }
    }

    public void mmr() {
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Config applied!");
        this.lta("Config applied!");
    }

    public void bsd(int var1) {
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Config loaded!");
        this.lta("Config loaded!");
    }

    public void qgd(String var1) {
        this.ikh = var1;
    }

    public void aey(String var1) {
        this.git = false;
        this.ht = false;
        this.em.xkj();
        this.qvr = ConfigAction.ev;
        String var2 = var1;
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Imported: ");
        this.lta(var10001.append("Imported: ").append(var2).toString());
        this.nvc();
    }

    public void gxn(String var1) {
        this.git = false;
        String var2 = var1;
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Error: ");
        this.lta(var10001.append("Error: ").append(var2).toString());
    }

    public void lta(String var1) {
        this.zzq = var1;
        this.lzr = System.currentTimeMillis() + 3200L;
    }

    @Override
    public void qpp(class_332 param1, int param2, int param3, float param4) {
    }

    /*
     * Enabled aggressive block sorting
     */
    public void lxz(RenderContext var1, int var2, int var3) {
        String[] var10000;
        int var20 = 498257525;
        boolean var26 = false;
        KryptonColor var4 = KryptonPlus.duf.hh();
        double var5 = var1.sqz();
        int var7 = this.xnj + 54;
        int var8 = this.pdl + 20;
        String[] var10001 = var10000 = new String[2];
        int var10002 = 0;
        int var10003 = 0;
        StringBuilder var10004 = new StringBuilder("\u05e4\u0724\u02d4\u0484\u07c4\u07f4\u0674\u0624\u0644\u0784");
        block16: while (true) {
            var20 = 746383906;
            while (true) {
                block33: {
                    StringBuilder var28;
                    switch (((var20 + 1721384127 ^ 0x4478B018) - 705254715 ^ 0x68DAEA54) + 2000233383 ^ 0x527C8A43) {
                        default: {
                            var28 = var10004;
                            if (var10003 < 6) {
                                char var35 = var10004.charAt(var10003);
                                int var41 = (var35 & 0xFFE0) >> 5;
                                int var36 = (((var35 & 0xFFE0) >> 5 | var35 << 11) ^ 0xB1) + 70 + 98;
                                int var42 = ((((var35 & 0xFFE0) >> 5 | var35 << 11) ^ 0xB1) + 70 + 98 & 0xFFF8) >> 3;
                                var35 = (char)((((var41 | var35 << 11) ^ 0xB1) + 70 + 98 & 0xFFF8) >> 3 | (((var35 & 0xFFE0) >> 5 | var35 << 11) ^ 0xB1) + 70 + 98 << 13);
                                var10004.setCharAt(var10003, (char)(var42 | var36 << 13));
                                ++var10003;
                                break block33;
                            } else {
                                var20 = -1853281660;
                                break;
                            }
                        }
                        case 1854490066: {
                            var28 = var10004;
                            if (var10003 < 10) {
                                int var31 = (var10004.charAt(var10003) ^ 0xEB ^ 4) - 19 - 40;
                                char var32 = (char)((var31 & 0xFFF0) >> 4 | var31 << 12);
                                var10004.setCharAt(var10003, (char)((var31 & 0xFFF0) >> 4 | var31 << 12));
                                ++var10003;
                                continue block16;
                            }
                            var20 = -728393648;
                        }
                    }
                    switch ((var20 ^ 0x4AC1D9FA) + 304567854 - 190200068 + 1828470146 - 1528720876 - 118227997) {
                        case -1342756275: {
                            var10001[var10002] = var28.toString();
                            var10001 = var10000;
                            var10002 = 1;
                            var10003 = 0;
                            var10004 = new StringBuilder("\u3b20\u4b20\u4c20\u7420\u4820\u4620");
                            break;
                        }
                        default: {
                            var10001[var10002] = var28.toString();
                            String[] var9 = var10000;
                            int var10 = 0;
                            block18: while (true) {
                                var20 = 1533891077;
                                block19: while (true) {
                                    switch (((var20 + 1848556682 ^ 0x161DEAB3) + 1193938107 ^ 0x556B2A4A) + 1683431987 ^ 0x2FD96C0D) {
                                        case -137457411: {
                                            if (var10 < var9.length) {
                                                if (this.wpn == var10) {
                                                    var26 = true;
                                                    break block19;
                                                }
                                                var20 = 142229570;
                                                continue block19;
                                            }
                                            var20 = -461656659;
                                            continue block19;
                                        }
                                        default: {
                                            return;
                                        }
                                        case 2027046830: {
                                            var26 = false;
                                            break block19;
                                        }
                                    }
                                    break;
                                }
                                boolean var11 = var26;
                                boolean var12 = this.yib(var2, var3, var8, var7, 120, 38);
                                if (var11) {
                                    var1.fhp(new KryptonColor(var4.jtr(), var4.kj(), var4.lgv(), 12), var8 + 4, var7 + 5, var8 + 120 - 4, var7 + 38 - 5, 8.0);
                                    var20 = -1076501801;
                                } else {
                                    var20 = -1180740017;
                                }
                                while (true) {
                                    switch (((var20 + 1806707013 - 765098595 ^ 0x3683E5AE) - 968433495 ^ 0xD0408AD) + 271402176) {
                                        default: {
                                            if (!var12) break;
                                            var1.fhp(new KryptonColor(255, 255, 255, 6), var8 + 4, var7 + 5, var8 + 120 - 4, var7 + 38 - 5, 8.0);
                                            break;
                                        }
                                        case -1395089107: {
                                            KryptonColor var27;
                                            int var13 = var8 + 60;
                                            int var14 = (int)((double)var7 + (38.0 - var5) / 2.0 + 1.0);
                                            if (var11) {
                                                var27 = zve;
                                            } else {
                                                var20 = 1007910375;
                                                block21: while (true) {
                                                    switch (((var20 + 165311529 ^ 0x6BF04A26) + 1799996513 ^ 0x19F78376) - 438690265 ^ 0x791EC554) {
                                                        case -1729750468: {
                                                            var27 = fh;
                                                            break block21;
                                                        }
                                                        default: {
                                                            if (var12) {
                                                                var27 = vlw;
                                                                break block21;
                                                            }
                                                            var20 = 127189959;
                                                            continue block21;
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                            KryptonColor var15 = var27;
                                            double var16 = var1.yuj(var9[var10]);
                                            var1.gh(var9[var10], (double)var13 - var16 / 2.0, var14, var15);
                                            if (var11) {
                                                double var18 = var1.yuj(var9[var10]) + 14.0;
                                                var1.nat((double)(var8 + 60) - var18 / 2.0, var7 + 38 - 2, var18, 2.0, var4);
                                            }
                                            var8 += 124;
                                            ++var10;
                                            continue block18;
                                        }
                                    }
                                    var20 = -1076501801;
                                }
                                break;
                            }
                        }
                    }
                }
                var20 = 242174668;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void aaa(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var27 = -1989187142;
        var8 = var1.sqz();
        var10 = this.xvl.size() >= this.zwm;
        var10000 = this.xvl.size();
        var26 = this.zwm;
        var25 = var10000;
        var38 = new StringBuilder().append(var25);
        var10001 = 0;
        var10002 = new StringBuilder("\ub92d\ua72d\ub92d");
        block24: while (true) {
            var27 = -1337805977;
            while (true) {
                block40: {
                    switch (((var27 ^ 1408616388) - 798943085 + 1883829093 - 843980189 ^ 1172261486) + 655249443) {
                        default: {
                            var41 = var10002;
                            if (var10001 < 3) {
                                var89 = var10002.charAt(var10001) - 76 ^ 225;
                                var119 = (var89 & 32768) >> 15;
                                var90 = (var89 & 32768) >> 15 | var89 << 1;
                                var120 = (((var89 & 32768) >> 15 | var89 << 1) & 64512) >> 10;
                                var91 = (char)((((var119 | var89 << 1) & 64512) >> 10 | ((var89 & 32768) >> 15 | var89 << 1) << 6) ^ 124);
                                var10002.setCharAt(var10001, (char)((var120 | var90 << 6) ^ 124));
                                ++var10001;
                                continue block24;
                            }
                            var27 = -749434305;
                            break;
                        }
                        case 1717137678: {
                            var41 = var10002;
                            if (var10001 >= 8) ** GOTO lbl35
                            var58 = var10002.charAt(var10001) + 172;
                            var61 = (char)(((((((var58 & 0) >> 16 | var58 << 0) & 65408) >> 7 | ((var58 & 0) >> 16 | var58 << 0) << 9) & 65520) >> 4 | ((((var58 & 0) >> 16 | var58 << 0) & 65408) >> 7 | ((var58 & 0) >> 16 | var58 << 0) << 9) << 12) - 149);
                            var10002.setCharAt(var10001, (char)(((((((var58 & 0) >> 16 | var58 << 0) & 65408) >> 7 | ((var58 & 0) >> 16 | var58 << 0) << 9) & 65520) >> 4 | ((((var58 & 0) >> 16 | var58 << 0) & 65408) >> 7 | ((var58 & 0) >> 16 | var58 << 0) << 9) << 12) - 149));
                            ++var10001;
                            break block40;
lbl35:
                            // 1 sources

                            var27 = -1709761005;
                        }
                    }
                    switch ((var27 - 891991337 ^ 1275078851) + 1055232190 + 1579668712 + 1868998150 + 136346843) {
                        default: {
                            var38 = var38.append(var41.toString()).append(var26);
                            var10001 = 0;
                            var10002 = new StringBuilder("\ua759\ubf5b\u1f5c\u175c\ud75b\uef5b\udf5b\u3f5c");
                            break;
                        }
                        case 1031850160: {
                            var11 = var38.append(var41.toString()).toString();
                            var12 = var10 != false ? ConfigScreen.srx : ConfigScreen.fh;
                            var13 = var1.yuj(var11);
                            var15 = (int)((double)(this.xnj + 54) + (38.0 - var8) / 2.0 + 1.0);
                            var1.gh(var11, (double)(this.pdl + 920 - 20) - var13, var15, var12);
                            var16 = var5;
                            var17 = Math.max(0, this.xvl.size() * 68 - var7);
                            this.qdu = MathUtil.ofv(this.qdu, 0, var17);
                            var18 = var16 - this.qdu;
                            var19 = this.xvl.iterator();
                            block26: while (true) {
                                var27 = -1773711323;
                                block27: while (true) {
                                    switch ((var27 - 1441660192 ^ 1986207181) - 1432492114 + 934749635 ^ 1128923654 ^ 1346272841) {
                                        default: {
                                            if (var19.hasNext()) {
                                                var29 = var19.next();
                                                if (var18 + 68 > var16 && var18 < var16 + var7) {
                                                    this.wf(var1, var2, var3, var4, var18, var6, var29, var16, var16 + var7);
                                                }
                                                var18 += 68;
                                                continue block26;
                                            }
                                            var27 = 2057103573;
                                            continue block27;
                                        }
                                        case 643268518: 
                                    }
                                    break;
                                }
                                break;
                            }
                            if (!this.xvl.isEmpty()) ** GOTO lbl163
                            var28 = var16 + var7 / 2;
                            var20 = new KryptonColor(ConfigScreen.fh.jtr(), ConfigScreen.fh.kj(), ConfigScreen.fh.lgv(), 40);
                            var39 = var1;
                            var10001 = 0;
                            var10002 = new StringBuilder("\u40f9\u60f6\u00f6\u80f9\ua0f6\u60f7");
                            block28: while (true) {
                                var27 = -1880538841;
                                while (true) {
                                    switch ((var27 + 926400267 - 1616438816 + 1223035986 ^ 2140249936 ^ 2026054448) + 961194259) {
                                        default: {
                                            var43 = var10002;
                                            if (var10001 < 6) {
                                                var85 = var10002.charAt(var10001) ^ 90;
                                                var117 = (var85 & 0) >> 16;
                                                var86 = ((var85 & 0) >> 16 | var85 << 0) ^ 132;
                                                var118 = ((((var85 & 0) >> 16 | var85 << 0) ^ 132) & 57344) >> 13;
                                                var87 = (char)(((((var117 | var85 << 0) ^ 132) & 57344) >> 13 | (((var85 & 0) >> 16 | var85 << 0) ^ 132) << 3) - 215);
                                                var10002.setCharAt(var10001, (char)((var118 | var86 << 3) - 215));
                                                ++var10001;
                                                continue block28;
                                            }
                                            var27 = 255581753;
                                            break;
                                        }
                                        case 209513951: {
                                            var43 = var10002;
                                            if (var10001 >= 21) ** GOTO lbl99
                                            var65 = var10002.charAt(var10001);
                                            var66 = (char)(((var65 & 49152) >> 14 | var65 << 2) - 26 - 121 - 89 ^ 148);
                                            var10002.setCharAt(var10001, (char)(((var65 & 49152) >> 14 | var65 << 2) - 26 - 121 - 89 ^ 148));
                                            ++var10001;
                                            ** GOTO lbl161
lbl99:
                                            // 1 sources

                                            var27 = 477117404;
                                        }
                                    }
                                    switch (((var27 + 655629018 ^ 330828741) + 1035887383 ^ 1619493561 ^ 1371151974) + 1185531714) {
                                        case -1724542860: {
                                            var39.xc(var43.toString(), var4 + var6 / 2 - 24, var28 - 46, 48.0, var20);
                                            var39 = var1;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u8071\uc079h\uc074\u4078\u8073\u4077wh\uc078\uc079\u8079\u8077\u407a\uc077\uc074h\u4076\u4077s\u8069");
                                            break;
                                        }
                                        default: {
                                            var21 = var39.yuj(var43.toString());
                                            var40 = var1;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\uf008\u000b\u1006\u400b\u200a\u700b\u600a\u500a\u1006\u400a\u000b\uf00a\u700a\ua00a\u800a\u400b\u1006\ua00b\u600a\u500b\uf006");
                                            block30: while (true) {
                                                var27 = 604642458;
                                                while (true) {
                                                    switch (var27 + 154295842 + 1419045093 + 50570227 - 1873137447 + 1413105832 + 1163720934) {
                                                        default: {
                                                            var45 = var10002;
                                                            if (var10001 < 21) {
                                                                var81 = var10002.charAt(var10001);
                                                                var115 = (var81 & 65472) >> 6;
                                                                var82 = (var81 & 65472) >> 6 | var81 << 10;
                                                                var116 = (((var81 & 65472) >> 6 | var81 << 10) & 65472) >> 6;
                                                                var81 = (char)((((var115 | var81 << 10) & 65472) >> 6 | ((var81 & 65472) >> 6 | var81 << 10) << 10) + 43 - 62 - 46);
                                                                var10002.setCharAt(var10001, (char)((var116 | var82 << 10) + 43 - 62 - 46));
                                                                ++var10001;
                                                                continue block30;
                                                            }
                                                            var27 = -32882993;
                                                            break;
                                                        }
                                                        case 1132434378: {
                                                            var45 = var10002;
                                                            if (var10001 >= 35) ** GOTO lbl137
                                                            var70 = var10002.charAt(var10001);
                                                            var73 = (char)(((((((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 & 0) >> 16 | (((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 << 0) & 65024) >> 9 | (((((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 & 0) >> 16 | (((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 << 0) << 7);
                                                            var10002.setCharAt(var10001, (char)(((((((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 & 0) >> 16 | (((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 << 0) & 65024) >> 9 | (((((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 & 0) >> 16 | (((var70 & 49152) >> 14 | var70 << 2) ^ 207) + 46 << 0) << 7));
                                                            ++var10001;
                                                            ** GOTO lbl159
lbl137:
                                                            // 1 sources

                                                            var27 = -657286092;
                                                        }
                                                    }
                                                    switch ((var27 ^ 1245191113) + 390182506 + 161820659 + 917831538 - 1186228565 + 1977125434) {
                                                        default: {
                                                            var23 = var40.yuj(var45.toString());
                                                            var10002 = new StringBuilder("\uff7f\ufd2f\ufcdf\ufd7f\ufcff\u0170\u0150\ufe7f\ufd5f\ufc8f\ufd9f\u0170\uff7f\ufc9f\ufc4f\ufc4f\ufd9f\ufd0f\ufcaf\u0150\u0170\ufcaf\ufd3f\u0170\ufd7f\ufc4f\ufd9f\ufd5f\ufcaf\ufd9f\u0170\ufd3f\ufd0f\ufd9f\u0110");
                                                            for (var10001 = 0; var10001 < 35; ++var10001) {
                                                                var77 = var10002.charAt(var10001) + 128;
                                                                var113 = (var77 & 65472) >> 6;
                                                                var78 = ((var77 & 65472) >> 6 | var77 << 10) + 15;
                                                                var114 = (((var77 & 65472) >> 6 | var77 << 10) + 15 & 49152) >> 14;
                                                                var79 = (char)((((var113 | var77 << 10) + 15 & 49152) >> 14 | ((var77 & 65472) >> 6 | var77 << 10) + 15 << 2) ^ 123);
                                                                var10002.setCharAt(var10001, (char)((var114 | var78 << 2) ^ 123));
                                                            }
                                                            var1.gh(var10002.toString(), (double)(var4 + var6 / 2) - var23 / 2.0, (double)(var28 + 14) + var8 + 6.0, ConfigScreen.fh);
                                                            break block28;
                                                        }
                                                        case 988949434: {
                                                            var40.gh(var45.toString(), (double)(var4 + var6 / 2) - var21 / 2.0, var28 + 14, ConfigScreen.vlw);
                                                            var40 = var1;
                                                            var10001 = 0;
                                                            var10002 = new StringBuilder("\u6147\u75c7\u7447\u7147\u7547\u4fc7\u50c7\u6947\u7047\u7ac7\u7247\u4fc7\u6147\u7a47\u78c7\u78c7\u7247\u76c7\u79c7\u50c7\u4fc7\u79c7\u7747\u4fc7\u7147\u78c7\u7247\u7047\u79c7\u7247\u4fc7\u7747\u76c7\u7247\u56c7");
                                                        }
                                                    }
lbl159:
                                                    // 2 sources

                                                    var27 = -1195166103;
                                                }
                                                break;
                                            }
                                        }
                                    }
lbl161:
                                    // 2 sources

                                    var27 = -1264839825;
                                }
                                break;
                            }
lbl163:
                            // 2 sources

                            var27 = -1724391090;
                            while (true) {
                                switch (((var27 ^ 1856008337) + 1810105693 ^ 235639396) - 1390690965 + 595749978 + 627513215) {
                                    case -958928765: {
                                        return;
                                    }
                                }
                                if (var17 > 0) {
                                    this.ro(var1, var4 + var6 - 3, var16, 3, var7, this.qdu, var17);
                                }
                                var27 = 475357039;
                            }
                        }
                    }
                }
                var27 = 1070447598;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void wf(RenderContext var1, int var2, int var3, int var4, int var5, int var6, CategoryEntry var7, int var8, int var9) {
        var25 = 727532844;
        var36 = null;
        var68 = null;
        var25 = var5 + 68 > var8 && var5 < var9 ? 1957077594 : 804743923;
        block21: while (true) {
            switch (((var25 ^ 1786497927) + 1784378466 + 1380631107 + 1521131047 ^ 386747536) + 1593859858) {
                default: {
                    if (var7.nby() != KryptonClient.fl) {
                        var25 = -1901487468;
                        continue block21;
                    }
                    var10000 = 1;
                    break block21;
                }
                case -1429169694: {
                    return;
                }
                case 1244579937: {
                    var10000 = 0;
                }
            }
            break;
        }
        var10 = var10000 != 0;
        var11 = KryptonPlus.duf.hh();
        var12 = var4 + 3;
        var13 = var5 + 3;
        var14 = var4 + var6 - 3;
        var15 = var5 + 68 - 3;
        if (var10) {
            var1.fzq(new KryptonColor(var11.jtr(), var11.kj(), var11.lgv(), 30), var12, var13, var14, var15, 10.0, 10.0, 10.0, 10.0, 1.0);
            var25 = 1624039861;
        } else {
            var25 = 1763253490;
        }
        while (true) {
            switch ((var25 + 183065751 ^ 1076554704) + 1123290566 + 1133568950 - 1628088359 - 1589106317) {
                case -228636572: {
                    var16 = var1.sqz();
                    var18 = var12 + 12;
                    if (var7.exs().length() > 50) {
                        var24 = var7.exs().substring(0, 47);
                        var33 = new StringBuilder().append(var24);
                        var10001 = false;
                        var10002 = new StringBuilder("...");
                        var34 = var33.append("...").toString();
                    } else {
                        var34 = var7.exs();
                    }
                    var19 = var34;
                    var1.gh(var19, var18, var13 + 11, ConfigScreen.zve);
                    if (var10) {
                        var10000 = 0;
                        var40 = new StringBuilder("\u2002\ue00d\uc00b\u200d\u800b\ua00d");
                        var25 = 993415260;
                    } else {
                        var10000 = 0;
                        var40 = new StringBuilder("\uffe1\ufff8\u7ff2\ufffa\u7ff9\u8017\ufff9\ufff7\u7ff6\u7ffa\ufff4\ufffb");
                        var25 = -581033313;
                    }
                    block23: while (true) {
                        switch (var25 - 2043019383 - 503770530 - 1962233246 ^ 1531384408 ^ 1057121760 ^ 149453935) {
                            case -1137251009: {
                                var36 = var40;
                                if (var10000 >= 12) {
                                    var25 = 1573671949;
                                    break block23;
                                }
                                var51 = var40.charAt(var10000) + 48;
                                var52 = (char)(((var51 & 32768) >> 15 | var51 << 1) - 23 ^ 234 ^ 178);
                                var40.setCharAt(var10000, (char)(((var51 & 32768) >> 15 | var51 << 1) - 23 ^ 234 ^ 178));
                                ++var10000;
                                var25 = -581033313;
                                continue block23;
                            }
                            default: {
                                var36 = var40;
                                if (var10000 >= 6) {
                                    var25 = 1421644588;
                                    break block23;
                                }
                                var46 = var40.charAt(var10000);
                                var62 = (var46 & 57344) >> 13;
                                var47 = (var46 & 57344) >> 13 | var46 << 3;
                                var63 = (((var46 & 57344) >> 13 | var46 << 3) & 65535) >> 0;
                                var46 = (char)(((((var62 | var46 << 3) & 65535) >> 0 | ((var46 & 57344) >> 13 | var46 << 3) << 16) ^ 191) - 31 - 78);
                                var40.setCharAt(var10000, (char)(((var63 | var47 << 16) ^ 191) - 31 - 78));
                                ++var10000;
                                var25 = 993415260;
                                continue block23;
                            }
                        }
                        break;
                    }
                    switch (((var25 ^ 914900216) + 1980956529 + 1466512476 ^ 1683783631) + 151819386 + 1382415218) {
                        default: {
                            v0 = var36.toString();
                            break;
                        }
                        case -1206990087: {
                            v0 = var36.toString();
                        }
                    }
                    var20 = v0;
                    var21 = var10 != false ? new KryptonColor(var11.jtr(), var11.kj(), var11.lgv(), 200) : ConfigScreen.fh;
                    var1.gh(var20, var18, (double)(var13 + 11) + var16 + 4.0, var21);
                    var22 = var4 + var6 - 6;
                    var23 = var5 + 24;
                    var38 = this;
                    var43 = var1;
                    var54 = var2;
                    var61 = var3;
                    var65 = var22 -= 70;
                    var66 = var23;
                    var10006 = 66;
                    var10007 = 20;
                    var10008 = 0;
                    var10009 = new StringBuilder("\u2339\u33b9\u3739\u33b9\u3b39\u33b9");
                    block24: while (true) {
                        var25 = 1132398618;
                        while (true) {
                            switch ((var25 ^ 668918856 ^ 1676249528) + 1809018163 - 1806645424 - 52067110 ^ 474075502) {
                                default: {
                                    var67 = var10009;
                                    if (var10008 >= 6) ** GOTO lbl113
                                    var85 = var10009.charAt(var10008);
                                    var86 = (char)((((var85 & '\u0000') >> 16 | var85 << 0) ^ 150) - 122 - 22 ^ 225);
                                    var10009.setCharAt(var10008, (char)((((var85 & '\u0000') >> 16 | var85 << 0) ^ 150) - 122 - 22 ^ 225));
                                    ++var10008;
                                    ** GOTO lbl166
lbl113:
                                    // 1 sources

                                    var25 = -1865468475;
                                    break;
                                }
                                case 280486498: {
                                    var67 = var10009;
                                    if (var10008 >= 4) ** GOTO lbl130
                                    var78 = var10009.charAt(var10008);
                                    var97 = (var78 & 65532) >> 2;
                                    var79 = ((var78 & 65532) >> 2 | var78 << 14) + 193;
                                    var98 = (((var78 & 65532) >> 2 | var78 << 14) + 193 & 0) >> 16;
                                    var78 = ((var97 | var78 << 14) + 193 & 0) >> 16 | ((var78 & 65532) >> 2 | var78 << 14) + 193 << 0;
                                    var97 = ((var98 | var79 << 0) & 63488) >> 11;
                                    var81 = ((var98 | var79 << 0) & 63488) >> 11 | var78 << 5;
                                    var100 = ((((var98 | var79 << 0) & 63488) >> 11 | var78 << 5) & 64512) >> 10;
                                    var82 = (char)(((var97 | var78 << 5) & 64512) >> 10 | (((var98 | var79 << 0) & 63488) >> 11 | var78 << 5) << 6);
                                    var10009.setCharAt(var10008, (char)(var100 | var81 << 6));
                                    ++var10008;
                                    ** GOTO lbl164
lbl130:
                                    // 1 sources

                                    var25 = 354283240;
                                    break;
                                }
                                case 403951145: {
                                    var67 = var10009;
                                    if (var10008 < 6) {
                                        var72 = var10009.charAt(var10008) + 7;
                                        var75 = (char)(((((((var72 & 64512) >> 10 | var72 << 6) & 61440) >> 12 | ((var72 & 64512) >> 10 | var72 << 6) << 4) ^ 5) & 65534) >> 1 | (((((var72 & 64512) >> 10 | var72 << 6) & 61440) >> 12 | ((var72 & 64512) >> 10 | var72 << 6) << 4) ^ 5) << 15);
                                        var10009.setCharAt(var10008, (char)(((((((var72 & 64512) >> 10 | var72 << 6) & 61440) >> 12 | ((var72 & 64512) >> 10 | var72 << 6) << 4) ^ 5) & 65534) >> 1 | (((((var72 & 64512) >> 10 | var72 << 6) & 61440) >> 12 | ((var72 & 64512) >> 10 | var72 << 6) << 4) ^ 5) << 15));
                                        ++var10008;
                                        continue block24;
                                    }
                                    var25 = 177129859;
                                }
                            }
                            switch ((var25 - 69777549 ^ 2102284403) + 327401776 - 817782877 ^ 1148510244 ^ 86811273) {
                                case -1779053389: {
                                    var68 = var67.toString();
                                    break block24;
                                }
                                default: {
                                    var68 = var67.toString();
                                    break block24;
                                }
                                case 481682421: {
                                    var38.bg(var43, var54, var61, var65, var66, var10006, var10007, var67.toString(), ConfigScreen.srx, ConfigScreen.uh);
                                    var38 = this;
                                    var43 = var1;
                                    var54 = var2;
                                    var61 = var3;
                                    var65 = var22 -= 70;
                                    var66 = var23;
                                    var10006 = 66;
                                    var10007 = 20;
                                    if (!var10) ** GOTO lbl162
                                    var10008 = 0;
                                    var10009 = new StringBuilder("\u01d5\u0182\u018b\u0188\u0186\u0183");
                                    ** GOTO lbl166
lbl162:
                                    // 1 sources

                                    var10008 = 0;
                                    var10009 = new StringBuilder("\u22fc\u347c\u2d7c\u2efc");
                                }
                            }
lbl164:
                            // 2 sources

                            var25 = 1272648799;
                            continue;
lbl166:
                            // 2 sources

                            var25 = 1581184359;
                        }
                        break;
                    }
                    var38.bg(var43, var54, var61, var65, var66, var10006, var10007, var68, ConfigScreen.gdq, ConfigScreen.sp);
                    return;
                }
            }
            if (this.yib(var2, var3, var4, var5, var6, 68)) {
                var1.fzq(new KryptonColor(255, 255, 255, 10), var12, var13, var14, var15, 10.0, 10.0, 10.0, 10.0, 1.0);
            }
            var25 = 1624039861;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void if_(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var14 = -717242052;
        var8 = Math.max(0, this.egv.size() * 68 - var7);
        this.xv = MathUtil.ofv(this.xv, 0, var8);
        var9 = var5 - this.xv;
        var10 = this.egv.iterator();
        block12: while (true) {
            var14 = -1338334559;
            while (true) {
                switch ((var14 - 862097180 ^ 1183834969) - 1965469254 + 228465408 - 1895042765 - 460761548) {
                    case -1537984817: {
                        if (!this.egv.isEmpty()) ** GOTO lbl61
                        var15 = var5 + var7 / 2;
                        var16 = new KryptonColor(ConfigScreen.fh.jtr(), ConfigScreen.fh.kj(), ConfigScreen.fh.lgv(), 40);
                        var10000 = var1;
                        var10001 = 0;
                        var10002 = new StringBuilder("\u459c\u459a\uc5a2\uc5a3\uc59d");
                        block14: while (true) {
                            var14 = 1927003378;
                            while (true) {
                                switch ((var14 + 1051656292 - 1198651068 + 591034105 ^ 1275043188) + 406916577 ^ 462466466) {
                                    case -981662870: {
                                        var21 = var10002;
                                        if (var10001 < 5) {
                                            var35 = var10002.charAt(var10001) + 214;
                                            var38 = (char)((((((var35 & 65535) >> 0 | var35 << 16) & 65472) >> 6 | ((var35 & 65535) >> 0 | var35 << 16) << 10) + 231 & 65024) >> 9 | ((((var35 & 65535) >> 0 | var35 << 16) & 65472) >> 6 | ((var35 & 65535) >> 0 | var35 << 16) << 10) + 231 << 7);
                                            var10002.setCharAt(var10001, (char)((((((var35 & 65535) >> 0 | var35 << 16) & 65472) >> 6 | ((var35 & 65535) >> 0 | var35 << 16) << 10) + 231 & 65024) >> 9 | ((((var35 & 65535) >> 0 | var35 << 16) & 65472) >> 6 | ((var35 & 65535) >> 0 | var35 << 16) << 10) + 231 << 7));
                                            ++var10001;
                                            continue block14;
                                        }
                                        var14 = -1274862895;
                                        break;
                                    }
                                    default: {
                                        var21 = var10002;
                                        if (var10001 >= 28) ** GOTO lbl37
                                        var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) ^ 223 ^ 90) - 92 + 100 ^ 116));
                                        ++var10001;
                                        ** GOTO lbl59
lbl37:
                                        // 1 sources

                                        var14 = -849178332;
                                    }
                                }
                                switch (((var14 ^ 2026307209) + 686215332 + 2031491236 + 730301272 ^ 1418639381) + 1938731614) {
                                    default: {
                                        var10000.xc(var21.toString(), var4 + var6 / 2 - 24, var15 - 46, 48.0, var16);
                                        var10000 = var1;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u00b7\u0096\u00c9\uff79\uff7c\u008b\u0095\u0090\u008a\u00c9\u008a\u0096\u0097\u008f\u0090\u008e\uff7a\u00c9\u0088\uff7f\u0088\u0090\u0095\u0088\u008b\u0095\u008c\u00d7");
                                        break;
                                    }
                                    case 1261770422: {
                                        var12 = var10000.yuj(var21.toString());
                                        var10002 = new StringBuilder("\u5c10\u9e10\u0010\ua010\uaa10\u8410\u9810\u9210\u8610\u0010\u8610\u9e10\u9c10\u8c10\u9210\u8e10\ua610\u0010\u8210\uac10\u8210\u9210\u9810\u8210\u8410\u9810\u8a10\u1c10");
                                        for (var10001 = 0; var10001 < 28; ++var10001) {
                                            var31 = var10002.charAt(var10001);
                                            var10005 = (var31 & 49152) >> 14;
                                            var32 = ((var31 & 49152) >> 14 | var31 << 2) + 169 - 251 + 19;
                                            var44 = (((var31 & 49152) >> 14 | var31 << 2) + 169 - 251 + 19 & 63488) >> 11;
                                            var31 = (char)(((var10005 | var31 << 2) + 169 - 251 + 19 & 63488) >> 11 | ((var31 & 49152) >> 14 | var31 << 2) + 169 - 251 + 19 << 5);
                                            var10002.setCharAt(var10001, (char)(var44 | var32 << 5));
                                        }
                                        var1.gh(var10002.toString(), (double)(var4 + var6 / 2) - var12 / 2.0, var15 + 14, ConfigScreen.vlw);
                                        break block14;
                                    }
                                }
lbl59:
                                // 2 sources

                                var14 = 36190180;
                            }
                            break;
                        }
lbl61:
                        // 2 sources

                        var14 = 976305074;
                        block17: while (true) {
                            switch ((var14 - 745106418 - 434780571 - 369927881 ^ 1217710152) + 489669704 ^ 1688880791) {
                                case -690377269: {
                                    if (var8 > 0) {
                                        this.ro(var1, var4 + var6 - 3, var5, 3, var7, this.xv, var8);
                                    }
                                    var14 = -1710373114;
                                    continue block17;
                                }
                            }
                            break;
                        }
                        return;
                    }
                }
                if (var10.hasNext()) {
                    var11 = (SearchResult)var10.next();
                    if (var9 + 68 > var5 && var9 < var5 + var7) {
                        this.ij(var1, var2, var3, var4, var9, var6, var11, var5, var5 + var7);
                    }
                    var9 += 68;
                    continue block12;
                }
                var14 = 304804115;
            }
            break;
        }
    }

    public void ij(RenderContext param1, int param2, int param3, int param4, int param5, int param6, SearchResult param7, int param8, int param9) {
    }

    public void ybi(RenderContext param1, int param2, int param3) {
    }

    public void zj(RenderContext var1, int var2, int var3, int var4, int var5, String var6, KryptonColor var7, KryptonColor var8, boolean var9) {
        boolean var10;
        boolean bl = var10 = var9 && this.yib(var2, var3, var4, var5, 108, 24);
        if (var10) {
            var1.fhp(new KryptonColor(255, 255, 255, 15), var4, var5, var4 + 108, var5 + 24, 6.0);
        }
        double var11 = var1.sqz() * 0.82;
        KryptonColor var13 = var9 ? zve : fh;
        double var14 = var1.yuj(var6) * 0.82;
        this.kbd(var1, var6, (double)(var4 + 54) - var14 / 2.0, (double)var5 + (24.0 - var11) / 2.0 + 1.0, var13, 0.82);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void wme(RenderContext var1, int var2, int var3, int var4, int var5) {
        StringBuilder var10001;
        int var10000;
        int var21 = 1268813314;
        int var6 = 420;
        int var7 = 138;
        int var8 = (var4 - var6) / 2;
        int var9 = (var5 - var7) / 2;
        StringBuilder var26 = null;
        if (this.qvr == ConfigAction.dsx) {
            var10000 = 0;
            var10001 = new StringBuilder("\ufffd\uffd1\uffd2\uffd3\uffd4\uffd6\ufe02\uffe7\uffd3\uffd0\uffd8\uffdd\uffdb\ufe02\u1e36\ufe02\ufff9\uffd0\uffd6\uffd9\uffd4\ufe02\ufff7\uffda\uffc5\uffd4\uffd9\ufe02\uffe7\uffd3\uffc6\uffd9");
            var21 = -1144463815;
        } else {
            var10000 = 0;
            var10001 = new StringBuilder("Y\uc06f\u406b\u807c\u4064\u4061ao\uc06e\u406f\u807c\u8873\u807c\uc067a\u806b\uc06fh\u807c\uc06c\u807cY\uc06c\uc061\uc06f");
            var21 = 1657006729;
        }
        block12: while (true) {
            switch (((var21 - 1185553884 + 1199595860 ^ 0x627FBA16) + 1024458641 ^ 0x6A466EFB) + 1480314715) {
                case -1393570642: {
                    var26 = var10001;
                    if (var10000 >= 25) {
                        var21 = -401030596;
                        break block12;
                    }
                    char var36 = var10001.charAt(var10000);
                    int var44 = (var36 & 0x8000) >> 15;
                    int var37 = (((var36 & 0x8000) >> 15 | var36 << 1) ^ 0x72) - 130 ^ 0x19;
                    int var45 = (((((var36 & 0x8000) >> 15 | var36 << 1) ^ 0x72) - 130 ^ 0x19) & 0x8000) >> 15;
                    var36 = (char)(((((var44 | var36 << 1) ^ 0x72) - 130 ^ 0x19) & 0x8000) >> 15 | ((((var36 & 0x8000) >> 15 | var36 << 1) ^ 0x72) - 130 ^ 0x19) << 1);
                    var10001.setCharAt(var10000, (char)(var45 | var37 << 1));
                    ++var10000;
                    var21 = 1657006729;
                    continue block12;
                }
                default: {
                    var26 = var10001;
                    if (var10000 >= 32) {
                        var21 = -743741191;
                        break block12;
                    }
                    char var32 = var10001.charAt(var10000);
                    char var33 = (char)((((var32 & '\u0000') >> 16 | var32 << 0) ^ 0xD6 ^ 0x3F) + 147 + 162);
                    var10001.setCharAt(var10000, (char)((((var32 & '\u0000') >> 16 | var32 << 0) ^ 0xD6 ^ 0x3F) + 147 + 162));
                    ++var10000;
                    var21 = -1144463815;
                    continue block12;
                }
            }
            break;
        }
        String var10 = switch (var21 + 673913579 - 412816600 - 1624311334 ^ 0x6087C113 ^ 0x213D7D04 ^ 0x3C38AAFD) {
            default -> var26.toString();
            case -1540596 -> var26.toString();
        };
        double var11 = var1.yuj(var10);
        var1.gh(var10, (double)(var8 + var6 / 2) - var11 / 2.0, var9 + 14, zve);
        int var13 = var8 + 16;
        int var14 = var9 + 40;
        int var15 = var6 - 32;
        int var16 = 28;
        var1.fhp(new KryptonColor(0, 0, 0, 50), var13, var14, var13 + var15, var14 + var16, 7.0);
        this.em.nv(var1, var13, var14, var15, var16);
        int var17 = 72;
        int var18 = 20;
        int var19 = var8 + var6 / 2 - var17 - 5;
        int var20 = var9 + var7 - var18 - 14;
        ConfigScreen var28 = this;
        RenderContext var31 = var1;
        int var40 = var2;
        int var43 = var3;
        int var46 = var19;
        int var10005 = var20;
        int var10006 = var17;
        int var10007 = var18;
        int var10008 = 0;
        StringBuilder var10009 = new StringBuilder("\u2fdc\uefde\udfde\u5fde\u8fde\u1fdf\ucfde");
        block13: while (true) {
            var21 = -1080148394;
            while (true) {
                block22: {
                    StringBuilder var47;
                    switch ((var21 - 998927874 - 862187681 - 1748807074 ^ 0x5814C5D6) - 834756641 - 1894474581) {
                        case -1530146319: {
                            var47 = var10009;
                            if (var10008 < 6) {
                                int var56 = var10009.charAt(var10008) ^ 0xCB;
                                int var66 = (var56 & 0xFE00) >> 9;
                                int var57 = ((var56 & 0xFE00) >> 9 | var56 << 7) - 47 - 169;
                                int var67 = (((var56 & 0xFE00) >> 9 | var56 << 7) - 47 - 169 & 0xFFE0) >> 5;
                                char var58 = (char)(((var66 | var56 << 7) - 47 - 169 & 0xFFE0) >> 5 | ((var56 & 0xFE00) >> 9 | var56 << 7) - 47 - 169 << 11);
                                var10009.setCharAt(var10008, (char)(var67 | var57 << 11));
                                ++var10008;
                                break block22;
                            } else {
                                var21 = -1099767988;
                                break;
                            }
                        }
                        default: {
                            var47 = var10009;
                            if (var10008 < 7) {
                                char var50 = var10009.charAt(var10008);
                                char var53 = (char)(((((((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 & 0xFFFE) >> 1 | (((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 << 15) & 0xF800) >> 11 | (((((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 & 0xFFFE) >> 1 | (((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 << 15) << 5);
                                var10009.setCharAt(var10008, (char)(((((((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 & 0xFFFE) >> 1 | (((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 << 15) & 0xF800) >> 11 | (((((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 & 0xFFFE) >> 1 | (((var50 & '\u0000') >> 16 | var50 << 0) ^ 0xC4) + 236 << 15) << 5));
                                ++var10008;
                                continue block13;
                            }
                            var21 = -731245029;
                        }
                    }
                    switch (((var21 ^ 0x73147FC2) - 1634129452 ^ 0x7335E4B1) - 42377780 - 1081095586 - 797047504) {
                        default: {
                            var28.bg(var31, var40, var43, var46, var10005, var10006, var10007, var47.toString(), srx, uh);
                            return;
                        }
                        case -1029069706: 
                    }
                    var28.bg(var31, var40, var43, var46, var10005, var10006, var10007, var47.toString(), hci, lxm);
                    var28 = this;
                    var31 = var1;
                    var40 = var2;
                    var43 = var3;
                    var46 = var19 + var17 + 10;
                    var10005 = var20;
                    var10006 = var17;
                    var10007 = var18;
                    var10008 = 0;
                    var10009 = new StringBuilder("\u70d9\uf0d2\u30d6\u70d1\uf0d1\ub0d7");
                }
                var21 = -157852426;
            }
            break;
        }
    }

    public void tqw(RenderContext var1, int var2, int var3, int var4, int var5) {
        KryptonColor var6 = KryptonPlus.duf.hh();
        int var7 = 380;
        int var8 = 154;
        int var9 = (var4 - var7) / 2;
        int var10 = (var5 - var8) / 2;
        double var11 = var1.sqz();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Config Share Code");
        double var13 = var1.yuj("Config Share Code");
        var10001 = false;
        var10002 = new StringBuilder("Config Share Code");
        var1.gh("Config Share Code", (double)(var9 + var7 / 2) - var13 / 2.0, var10 + 14, zve);
        int var15 = var9 + 24;
        int var16 = var10 + 36;
        int var17 = var7 - 48;
        int var18 = 42;
        var1.fhp(new KryptonColor(0, 0, 0, 50), var15, var16, var15 + var17, var16 + var18, 7.0);
        double var19 = var1.yuj(this.ikh);
        var1.gh(this.ikh, (double)(var15 + var17 / 2) - var19 / 2.0, (double)var16 + ((double)var18 - var11) / 2.0 + 1.0, var6);
        boolean var10000 = false;
        StringBuilder var32 = new StringBuilder("Send this to a friend to import your config.");
        String var21 = "Send this to a friend to import your config.";
        double var22 = var1.yuj(var21) * 0.82;
        this.kbd(var1, var21, (double)(var9 + var7 / 2) - var22 / 2.0, var10 + 92, fh, 0.82);
        int var24 = 82;
        int var25 = 20;
        int var26 = var9 + (var7 - var24) / 2;
        int var27 = var10 + var8 - var25 - 14;
        boolean var10008 = false;
        StringBuilder var10009 = new StringBuilder("Close");
        this.bg(var1, var2, var3, var26, var27, var24, var25, "Close", gdq, sp);
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var15;
        int var13;
        int var14;
        int var12;
        int var16 = 1814470821;
        int var3 = KryptonClient.lr.method_22683().method_4495();
        int var4 = (int)(var1.comp_4798() * (double)var3);
        int var5 = (int)(var1.comp_4799() * (double)var3);
        if (var1.method_74245() != 0) {
            return super.method_25402(var1, var2);
        }
        int var6 = KryptonClient.lr.method_22683().method_4489();
        int var7 = KryptonClient.lr.method_22683().method_4506();
        if (this.ikh != null) {
            int var8 = 380;
            int var10 = (var6 - var8) / 2;
            var12 = 82;
            var14 = var10 + (var8 - var12) / 2;
            int var9 = 154;
            int var11 = (var7 - var9) / 2;
            var13 = 20;
            var15 = var11 + var9 - var13 - 14;
            if (this.yib(var4, var5, var14, var15, var12, var13)) {
                this.ikh = null;
            }
            var16 = -714812782;
        } else {
            var16 = -1966311833;
            block19: while (true) {
                switch ((var16 + 789527764 + 1818119446 ^ 0xFB8EF0E ^ 0x57FF5574) - 1167694810 ^ 0x70216E01) {
                    case -1122979004: {
                        int var18 = 26;
                        int var20 = 26;
                        if (this.yib(var4, var5, this.pdl + 920 - var18 - 14, this.xnj + (54 - var20) / 2 + 2, var18, var20)) {
                            this.method_25419();
                            return super.method_25402(var1, var2);
                        }
                        int var22 = this.pdl + 20;
                        int var24 = this.xnj + 54;
                        var12 = 0;
                        block20: while (true) {
                            var16 = -389933981;
                            block21: while (true) {
                                switch ((var16 - 1284874469 ^ 0x4E111A20) - 225024322 + 1763255354 ^ 0x614B11C3 ^ 0x64733EE4) {
                                    default: {
                                        var12 = this.pdl + 14;
                                        var13 = this.xnj + 54 + 38 + 6;
                                        var14 = 892;
                                        var15 = 398;
                                        switch ((this.wpn - 539900011 ^ 0x5E49A2A) + 948970348 - 1715575098 ^ 0x7FF13B80 ^ 0x12B2F84A) {
                                            case -1044372444: {
                                                var16 = 1850986213;
                                                break block19;
                                            }
                                            case -1044372421: {
                                                var16 = 613378811;
                                                break block19;
                                            }
                                        }
                                        var16 = 492711984;
                                        break block19;
                                    }
                                    case -71566637: {
                                        var22 += 124;
                                        ++var12;
                                        continue block20;
                                    }
                                    case 685038449: {
                                        if (var12 < 2) {
                                            if (this.yib(var4, var5, var22, var24, 120, 38)) {
                                                if (this.wpn != var12) {
                                                    this.wpn = var12;
                                                    this.nvc();
                                                }
                                                var16 = -1476172786;
                                                continue block21;
                                            }
                                            var16 = 962261441;
                                            continue block21;
                                        }
                                        var16 = 1962993531;
                                        continue block21;
                                    }
                                    case 1947487014: 
                                }
                                break;
                            }
                            break;
                        }
                        return super.method_25402(var1, var2);
                    }
                    default: {
                        if (this.ht) {
                            int var17 = 420;
                            int var21 = (var6 - var17) / 2;
                            var12 = 72;
                            var14 = var21 + var17 / 2 - var12 - 5;
                            int var19 = 138;
                            int var23 = (var7 - var19) / 2;
                            var13 = 20;
                            var15 = var23 + var19 - var13 - 14;
                            if (this.yib(var4, var5, var14, var15, var12, var13)) {
                                this.afx();
                                var16 = 928782704;
                                break block19;
                            }
                            var16 = 1102676812;
                            break block19;
                        }
                        var16 = -1356908165;
                        continue block19;
                    }
                }
                break;
            }
        }
        block22: while (true) {
            switch (var16 - 1392442962 - 772313357 + 1267215512 + 1621421095 - 1098286870 - 404043637) {
                case -1493263001: {
                    return super.method_25402(var1, var2);
                }
                case -285738235: {
                    this.ixs(var4, var5);
                    return super.method_25402(var1, var2);
                }
                case -165071408: {
                    this.na(var4, var5, var12, var13, var14, var15);
                    var16 = 492711984;
                    continue block22;
                }
                case 150332485: {
                    return super.method_25402(var1, var2);
                }
                default: {
                    if (this.yib(var4, var5, var14 + var12 + 10, var15, var12, var13)) {
                        this.ht = false;
                        this.em.xkj();
                        this.qvr = ConfigAction.ev;
                    }
                    var16 = 928782704;
                    continue block22;
                }
                case 1072535994: 
            }
            this.hbme(var4, var5, var12, var13, var14, var15);
            var16 = 492711984;
        }
    }

    public void na(int var1, int var2, int var3, int var4, int var5, int var6) {
        int var12 = 80221875;
        int var7 = var4 - this.qdu;
        Iterator<CategoryEntry> var8 = this.xvl.iterator();
        block3: while (true) {
            var12 = 462852026;
            block4: while (true) {
                switch ((var12 + 461570501 ^ 0x3EC6D48B) + 1456308715 - 1768357742 + 2022276030 + 1342027329) {
                    default: {
                        if (var8.hasNext()) {
                            CategoryEntry var9 = var8.next();
                            if (var7 + 68 > var4 && var7 < var4 + var6) {
                                int var10 = var3 + var5 - 6;
                                int var11 = var7 + 24;
                                if (this.yib(var1, var2, var10 -= 70, var11, 66, 20)) {
                                    this.ien(var9.nby());
                                    return;
                                }
                                if (this.yib(var1, var2, var10 -= 70, var11, 66, 20)) {
                                    this.dhu(var9.nby());
                                    return;
                                }
                            }
                            var7 += 68;
                            continue block3;
                        }
                        var12 = 750521660;
                        continue block4;
                    }
                    case 753373190: 
                }
                break;
            }
            break;
        }
    }

    public void hbme(int var1, int var2, int var3, int var4, int var5, int var6) {
        int var12 = 717128607;
        int var7 = var4 - this.xv;
        Iterator var8 = this.egv.iterator();
        block3: while (true) {
            var12 = -1284483294;
            while (true) {
                switch ((var12 + 464750968 ^ 0x6CAA10A4) + 859555481 - 2127543218 + 184497236 + 481617160) {
                    default: {
                        return;
                    }
                    case 2141852801: 
                }
                if (var8.hasNext()) {
                    SearchResult var9 = (SearchResult)var8.next();
                    if (var7 + 68 > var4 && var7 < var4 + var6) {
                        int var10 = var3 + var5 - 6;
                        int var11 = var7 + 24;
                        if (this.yib(var1, var2, var10 -= 70, var11, 66, 20)) {
                            this.nmn(var9.qf());
                            return;
                        }
                        if (this.yib(var1, var2, var10 -= 70, var11, 66, 20)) {
                            this.wti(var9.qf());
                            return;
                        }
                    }
                    var7 += 68;
                    continue block3;
                }
                var12 = 782920851;
            }
            break;
        }
    }

    public void ixs(int var1, int var2) {
        int var3;
        int var9;
        block52: {
            var9 = 593087216;
            var3 = this.xnj + 570 - 68 + 22;
            if (this.wpn == 0) {
                if (this.yib(var1, var2, this.djn, var3, 108, 24)) {
                    String var4 = this.xvl.stream().filter(var0 -> var0.nby() == KryptonClient.fl).map(CategoryEntry::exs).findFirst().orElse(null);
                    if (var4 != null) {
                        this.lsj(KryptonClient.fl, var4);
                        var9 = -366161425;
                    } else {
                        var9 = 537651528;
                    }
                    while (true) {
                        switch (var9 - 443193213 + 1587338850 - 1402543753 + 1462025518 - 1346182733 ^ 0x2EEC10F7) {
                            case -817788453: {
                                var9 = 240637916;
                                break block52;
                            }
                            default: {
                                this.em.xkj();
                                this.em.bai(64);
                                TextField var10000 = this.em;
                                StringBuilder var10002 = new StringBuilder("\u506c\ue46c\uc06c\u946c\u7f93\u846c\u7f93\ub86c\u846c\ub46c\u946c\ub793\ub793\ub793");
                                for (int var10001 = 0; var10001 < 14; ++var10001) {
                                    int var31 = (var10002.charAt(var10001) ^ 0xF3 ^ 0x9F) + 1;
                                    int var10005 = (var31 & 0xFFC0) >> 6;
                                    int var32 = (var31 & 0xFFC0) >> 6 | var31 << 10;
                                    int var53 = (((var31 & 0xFFC0) >> 6 | var31 << 10) & 0xFFF0) >> 4;
                                    char var33 = (char)(((var10005 | var31 << 10) & 0xFFF0) >> 4 | ((var31 & 0xFFC0) >> 6 | var31 << 10) << 12);
                                    var10002.setCharAt(var10001, (char)(var53 | var32 << 12));
                                }
                                var10000.klq(var10002.toString());
                                this.qvr = ConfigAction.gix;
                                this.ht = true;
                                var9 = -366161425;
                                break;
                            }
                        }
                    }
                }
                var9 = 2098993856;
            } else {
                var9 = 1991442189;
            }
        }
        block30: while (true) {
            StringBuilder var27;
            int var22;
            TextField var19;
            switch (var9 - 473565267 + 1747221460 - 850006991 + 2016862230 - 1258908745 ^ 0x38C01151) {
                case -2048867363: {
                    StringBuilder var45;
                    String[] var20;
                    if (this.wpn != 1) {
                        var9 = 240637916;
                        continue block30;
                    }
                    int var10 = this.oy;
                    String[] var25 = var20 = new String[2];
                    int var30 = 0;
                    int var44 = 0;
                    StringBuilder var50 = new StringBuilder("\uaf0d\ua30d\uab0d\u930d\ucb0d");
                    var9 = 666131040;
                    block31: while (true) {
                        switch ((var9 - 1222319194 + 19612957 + 302451832 + 558694849 ^ 0x48D6BA4C) - 2122344141) {
                            default: {
                                var45 = var50;
                                if (var44 < 5) {
                                    int var62 = var50.charAt(var44) + 248 ^ 4;
                                    char var65 = (char)((((((var62 & 0xE000) >> 13 | var62 << 3) & 0xFFFF) >> 0 | ((var62 & 0xE000) >> 13 | var62 << 3) << 16) & 0xE000) >> 13 | ((((var62 & 0xE000) >> 13 | var62 << 3) & 0xFFFF) >> 0 | ((var62 & 0xE000) >> 13 | var62 << 3) << 16) << 3);
                                    var50.setCharAt(var44, (char)((((((var62 & 0xE000) >> 13 | var62 << 3) & 0xFFFF) >> 0 | ((var62 & 0xE000) >> 13 | var62 << 3) << 16) & 0xE000) >> 13 | ((((var62 & 0xE000) >> 13 | var62 << 3) & 0xFFFF) >> 0 | ((var62 & 0xE000) >> 13 | var62 << 3) << 16) << 3));
                                    ++var44;
                                    var9 = 666131040;
                                    continue block31;
                                }
                                var9 = 1566793757;
                                break;
                            }
                            case 794754101: {
                                var45 = var50;
                                if (var44 < 3) {
                                    int var58 = var50.charAt(var44) - 125 - 244;
                                    char var59 = (char)(((var58 & 0xFF80) >> 7 | var58 << 9) ^ 0 ^ 0x90);
                                    var50.setCharAt(var44, (char)(((var58 & 0xFF80) >> 7 | var58 << 9) ^ 0 ^ 0x90));
                                    ++var44;
                                    var9 = -110779822;
                                    continue block31;
                                }
                                var9 = 2143244135;
                            }
                        }
                        switch ((var9 ^ 0x5E056CBE ^ 0x11D60F33 ^ 0x7EBFA644 ^ 0x6D1B9C73 ^ 0x654CB91) + 482168632) {
                            default: {
                                var25[var30] = var45.toString();
                                var25 = var20;
                                var30 = 1;
                                var44 = 0;
                                var50 = new StringBuilder("\u8071\u7bf1\u74f1");
                                var9 = -110779822;
                                continue block31;
                            }
                            case 1113205892: 
                        }
                        break;
                    }
                    var25[var30] = var45.toString();
                    for (String var8 : var20) {
                        if (this.yib(var1, var2, var10, var3, 108, 24)) {
                            if (!this.qwi.equals(var8)) {
                                this.qwi = var8;
                                this.nvc();
                            }
                            var9 = 216393463;
                        } else {
                            var9 = 2051802039;
                        }
                        switch (var9 + 1090224414 - 864719304 - 1256611883 - 589239259 - 272282372 + 1219139078) {
                            case -457095863: {
                                return;
                            }
                        }
                        var10 += 124;
                    }
                    var9 = 240637916;
                    continue block30;
                }
                case -778749283: {
                    if (this.yib(var1, var2, this.jga, var3, 108, 24)) {
                        this.wza();
                        var9 = 240637916;
                        continue block30;
                    }
                    var9 = -1146103207;
                    continue block30;
                }
                case -79036562: {
                    if (this.xvl.size() >= this.zwm) {
                        var9 = -254445572;
                        continue block30;
                    }
                    if (!this.yib(var1, var2, this.rpb, var3, 108, 24)) {
                        var9 = -254445572;
                        continue block30;
                    }
                    this.em.xkj();
                    this.em.bai(64);
                    var19 = this.em;
                    var22 = 0;
                    var27 = new StringBuilder("\u0152\u010c\u00fa\u00f4\u00da\u015c\u00da\u0106\u015c\u0104\u00f4\u0086\u0086\u0086");
                    var9 = -1204861341;
                    break;
                }
                default: {
                    if (this.yib(var1, var2, this.ez, var3, 108, 24)) {
                        this.yn();
                        var9 = 240637916;
                        continue block30;
                    }
                    var9 = -1561896883;
                    continue block30;
                }
                case 987610249: {
                    if (!this.yib(var1, var2, this.pgf, var3, 108, 24)) {
                        var9 = 240637916;
                        continue block30;
                    }
                    this.em.xkj();
                    this.em.bai(5);
                    var19 = this.em;
                    var22 = 0;
                    var27 = new StringBuilder("\u0186\u0186\u0186\u0186\u0186");
                    var9 = 1638329239;
                    break;
                }
                case 1812314634: {
                    return;
                }
            }
            block33: while (true) {
                switch ((var9 ^ 0x33C748B1 ^ 0x56E6DFA4 ^ 0x29E5DA0D) - 256579576 - 1792503460 ^ 0x4A176BAC) {
                    case -111709089: {
                        if (var22 < 5) {
                            int var41 = (var27.charAt(var22) ^ 0xC1) - 155 - 95;
                            char var42 = (char)(((var41 & 0x8000) >> 15 | var41 << 1) - 66);
                            var27.setCharAt(var22, (char)(((var41 & 0x8000) >> 15 | var41 << 1) - 66));
                            ++var22;
                            var9 = 1638329239;
                            continue block33;
                        }
                        var9 = -2076059003;
                        switch (var9 + 2065897643 + 1123890308 - 1270107305 - 168735623 + 1918113667 + 1498687654) {
                            case -1203279955: {
                                var19.klq(var27.toString());
                                this.qvr = ConfigAction.dsx;
                                this.ht = true;
                                break block33;
                            }
                        }
                        var19.klq(var27.toString());
                        this.qvr = ConfigAction.gix;
                        this.ht = true;
                        break block33;
                    }
                    default: {
                        if (var22 < 14) {
                            char var36 = var27.charAt(var22);
                            int var54 = (var36 & 0xFFFF) >> 0;
                            int var37 = (((var36 & 0xFFFF) >> 0 | var36 << 16) + 153 ^ 0x48) - 251;
                            int var55 = ((((var36 & 0xFFFF) >> 0 | var36 << 16) + 153 ^ 0x48) - 251 & 0xFFFE) >> 1;
                            var36 = (char)((((var54 | var36 << 16) + 153 ^ 0x48) - 251 & 0xFFFE) >> 1 | (((var36 & 0xFFFF) >> 0 | var36 << 16) + 153 ^ 0x48) - 251 << 15);
                            var27.setCharAt(var22, (char)(var55 | var37 << 15));
                            ++var22;
                            var9 = -1204861341;
                            continue block33;
                        }
                        var9 = -469388219;
                        switch (var9 + 2065897643 + 1123890308 - 1270107305 - 168735623 + 1918113667 + 1498687654) {
                            case -1203279955: {
                                var19.klq(var27.toString());
                                this.qvr = ConfigAction.dsx;
                                this.ht = true;
                                break block33;
                            }
                        }
                        var19.klq(var27.toString());
                        this.qvr = ConfigAction.gix;
                        this.ht = true;
                    }
                }
                break;
            }
            var9 = 240637916;
        }
    }

    public void dhu(int var1) {
        this.sgh().ppu(var1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Loading...");
        this.lta("Loading...");
    }

    public void lsj(int var1, String var2) {
        this.sgh().ddc(var1, var2);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Saving...");
        this.lta("Saving...");
    }

    public void ien(int var1) {
        this.sgh().yt(var1);
    }

    public void nmn(int var1) {
        this.sgh().zr(var1);
    }

    public void wti(int var1) {
        this.sgh().djd(var1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Applying...");
        this.lta("Applying...");
    }

    public void wza() {
        Optional<String> var10000 = this.xvl.stream().filter(var0 -> var0.nby() == KryptonClient.fl).map(var0 -> var0.exs()).findFirst();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("My Config");
        String var1 = var10000.orElse("My Config");
        this.sgh().sp(var1);
        var10001 = false;
        var10002 = new StringBuilder("Sharing...");
        this.lta("Sharing...");
    }

    public void fwr(String var1) {
        this.sgh().by(var1);
        this.git = true;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Importing...");
        this.lta("Importing...");
    }

    public void yn() {
        this.sgh().ghp();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Reset to defaults.");
        this.lta("Reset to defaults.");
    }

    public void afx() {
        int var2 = -585894037;
        String var1 = this.em.tl().trim();
        if (!var1.isEmpty()) {
            var2 = 261370032;
            block4: while (true) {
                switch ((var2 + 574402972 - 1018790801 ^ 0x2A41BB41) + 1626203286 - 147622650 + 1945235938) {
                    case -1975816487: {
                        this.ht = false;
                        this.em.xkj();
                        this.qvr = ConfigAction.ev;
                        return;
                    }
                    default: {
                        if (this.qvr != ConfigAction.dsx) {
                            var2 = -1608142395;
                            continue block4;
                        }
                        this.fwr(var1.toUpperCase());
                        break;
                    }
                    case 2080157711: {
                        this.lsj(0, var1);
                    }
                }
                var2 = -1360631281;
            }
        }
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Please enter a value.");
        this.lta("Please enter a value.");
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var10 = -22615498;
        int var9 = (int)(var7 * 68.0);
        var10 = switch ((this.wpn ^ 0x3A07DE2B ^ 0x43DEB277 ^ 0x4F4B9BAF ^ 0x6ABB2A36) + 2052049126 - 1221292906) {
            case -1917963456 -> -1270111739;
            case -1917963455 -> 119852773;
            default -> -577456721;
        };
        while (true) {
            switch ((var10 - 937685757 + 1260016691 ^ 0x1F0EBE9C) - 1306571916 + 1592702748 - 485266183) {
                case -861000400: {
                    this.xv -= var9;
                    break;
                }
                default: {
                    return super.method_25401(var1, var3, var5, var7);
                }
                case -109642224: {
                    this.qdu -= var9;
                }
            }
            var10 = -577456721;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var3 = 1973342392;
        int var2 = var1.comp_4795();
        if (this.ikh != null) {
            if (var2 == 256) {
                this.ikh = null;
            }
            var3 = 150652328;
        } else {
            var3 = -1437502253;
        }
        block8: while (true) {
            switch (var3 + 1811404522 ^ 0x72E3A81D ^ 0x1B7AFD14 ^ 0x96444A3 ^ 0x2DE6F9B5 ^ 0x1D106E31) {
                default: {
                    this.em.dg(var1);
                    return true;
                }
                case 283145643: {
                    if (var2 != 257 && var2 != 335) {
                        var3 = 1242870405;
                        continue block8;
                    }
                    var3 = -174566066;
                    continue block8;
                }
                case 620305084: {
                    return true;
                }
                case 832285206: {
                    this.afx();
                    return true;
                }
                case 1088237240: {
                    if (var2 == 256) {
                        this.method_25419();
                        return true;
                    }
                    var3 = -1213430328;
                    continue block8;
                }
                case 1178783123: {
                    if (this.ht) {
                        if (var2 == 256) {
                            this.ht = false;
                            this.em.xkj();
                            this.qvr = ConfigAction.ev;
                            return true;
                        }
                        var3 = -722199397;
                        continue block8;
                    }
                    var3 = -1528901204;
                    continue block8;
                }
                case 1940904604: 
            }
            break;
        }
        return super.method_25404(var1);
    }

    public boolean method_25400(class_11905 var1) {
        int var2 = 253072399;
        if (this.ht) {
            if (var1.method_74227()) {
                this.em.wto(var1);
                if (this.qvr == ConfigAction.dsx) {
                    this.em.omw(this.em.tl().toUpperCase());
                }
            }
            var2 = 110357518;
        } else {
            var2 = -846595592;
        }
        switch ((var2 ^ 0x778FD776 ^ 0x4EE23E10) - 24777007 + 143101140 + 1045039483 ^ 0x31B88531) {
            case -1259532359: {
                return true;
            }
        }
        return super.method_25400(var1);
    }

    public void bg(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, String var8, KryptonColor var9, KryptonColor var10) {
        boolean var11 = this.yib(var2, var3, var4, var5, var6, var7);
        GlBatch.so.svl();
        FontRenderer.nkq().bj();
        DrawHelper.vhu(var1.sds(), var4, var5, var4 + var6, var5 + var7, 5.0, 5.0, 5.0, 5.0, var11 ? var10 : var9, uq, uq, 0.0);
        FontRenderer.nkq().rzn(0.82);
        GlBatch.so.mxl();
        double var12 = var1.sqz();
        double var14 = var1.yuj(var8);
        var1.gh(var8, (double)(var4 + var6 / 2) - var14 / 2.0, (double)var5 + ((double)var7 - var12) / 2.0 + 1.0, zve);
        GlBatch.so.svl();
        FontRenderer.nkq().bj();
        FontRenderer.nkq().znx();
        GlBatch.so.mxl();
    }

    public double kbd(RenderContext var1, String var2, double var3, double var5, KryptonColor var7, double var8) {
        GlBatch.so.svl();
        FontRenderer.nkq().bj();
        FontRenderer.nkq().rzn(var8);
        GlBatch.so.mxl();
        double var10 = var1.gh(var2, var3, var5, var7);
        GlBatch.so.svl();
        FontRenderer.nkq().bj();
        FontRenderer.nkq().znx();
        GlBatch.so.mxl();
        return var10;
    }

    public void ilp(class_332 var1, int var2, int var3, KryptonColor var4) {
        DrawHelper.vhu(var1, var2, var3, var2 + 108, var3 + 24, 6.0, 6.0, 6.0, 6.0, var4, uq, uq, 0.0);
    }

    public void ro(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        KryptonColor var8 = KryptonPlus.duf.hh();
        int var9 = Math.max(20, var5 * var5 / (var5 + var7));
        int var10 = var3 + (int)((double)var6 / (double)var7 * (double)(var5 - var9));
        var1.fhp(new KryptonColor(var8.jtr(), var8.kj(), var8.lgv(), 60), var2, var10, var2 + var4, var10 + var9, 2.0);
    }

    public boolean yib(int var1, int var2, int var3, int var4, int var5, int var6) {
        return var1 >= var3 && var1 < var3 + var5 && var2 >= var4 && var2 < var4 + var6;
    }
}

