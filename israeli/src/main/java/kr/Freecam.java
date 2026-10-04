/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_5498
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package kr;

import kr.BooleanSetting;
import kr.EventHandler;
import kr.FreeLook;
import kr.InputUtil;
import kr.KeyEvent;
import kr.KryptonClient;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseEvent;
import kr.MouseScrollEvent;
import kr.NumberSetting;
import kr.ScreenOpenEvent;
import kr.WorldTickEvent;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class Freecam
extends Module {
    public Vector3d by;
    public Vector3d goi;
    public NumberSetting xk;
    public BooleanSetting ggl;
    public float om;
    public float chm;
    public float bc;
    public float djp;
    public class_5498 nyk;
    public double qx;
    public boolean vxz;
    public boolean lix;
    public boolean zvc;
    public boolean cve;
    public boolean vav;
    public boolean sib;
    public boolean ai;
    public boolean rzp;
    public boolean lzv;
    public boolean nf;
    public boolean as;
    public boolean lnr;

    public Freecam() {
        super("Freecam", "Lets you move freely around the world without actually moving", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Freecam");
        String var2 = "Freecam";
        boolean var9 = false;
        StringBuilder var21 = new StringBuilder("Lets you move freely around the world without actually moving");
        this.by = new Vector3d();
        this.goi = new Vector3d();
        var10001 = false;
        var10002 = new StringBuilder("Speed");
        this.xk = new NumberSetting("Speed", 1.0, 10.0, 1.0, 0.1);
        var10001 = false;
        var10002 = new StringBuilder("Continue Walking");
        BooleanSetting var7 = new BooleanSetting("Continue Walking", true);
        boolean var15 = false;
        var21 = new StringBuilder("Keeps the player moving if you enter freecam while holding a movement key");
        this.ggl = var7.aud("Keeps the player moving if you enter freecam while holding a movement key");
        this.addSettings(this.xk, this.ggl);
    }

    @Override
    public void onEnable() {
        int var2 = -350206390;
        if (this.mc.field_1724 != null) {
            FreeLook var1 = (FreeLook)KryptonClient.euq.bs.is(FreeLook.class);
            if (var1 != null && var1.isEnabled()) {
                var1.setEnabled(false);
            }
            var2 = 248133583;
            block5: while (true) {
                switch (var2 + 101041669 - 1389721558 + 1627731658 + 1779822632 ^ 0x3FAF9972 ^ 0x12BFEC1A) {
                    case -1610229352: {
                        this.mc.field_1690.method_42454().method_41748((Object)0.0);
                        this.mc.field_1690.method_42448().method_41748((Object)false);
                        this.om = this.mc.field_1724.method_36454();
                        this.chm = this.mc.field_1724.method_36455();
                        this.nyk = this.mc.field_1690.method_31044();
                        this.qx = this.xk.apn();
                        MathUtil.ytb(this.by, this.mc.field_1773.method_19418().method_71156());
                        MathUtil.ytb(this.goi, this.mc.field_1773.method_19418().method_71156());
                        if (this.mc.field_1690.method_31044() == class_5498.field_26666) {
                            this.om += 180.0f;
                            this.chm *= -1.0f;
                        }
                        var2 = 504308761;
                        continue block5;
                    }
                    case -1320489902: {
                        this.bc = this.om;
                        this.djp = this.chm;
                        if (!this.ggl.ax()) {
                            var2 = 1488639623;
                            continue block5;
                        }
                        this.ai = this.mc.field_1690.field_1894.method_1434();
                        this.rzp = this.mc.field_1690.field_1881.method_1434();
                        this.lzv = this.mc.field_1690.field_1849.method_1434();
                        this.nf = this.mc.field_1690.field_1913.method_1434();
                        this.as = this.mc.field_1690.field_1903.method_1434();
                        this.lnr = this.mc.field_1690.field_1832.method_1434();
                        this.sib = false;
                        this.vav = false;
                        this.cve = false;
                        this.zvc = false;
                        this.lix = false;
                        this.vxz = false;
                        break;
                    }
                    case -1183222078: {
                        super.onEnable();
                        return;
                    }
                    default: {
                        this.vxz = this.mc.field_1690.field_1894.method_1434();
                        this.lix = this.mc.field_1690.field_1881.method_1434();
                        this.zvc = this.mc.field_1690.field_1849.method_1434();
                        this.cve = this.mc.field_1690.field_1913.method_1434();
                        this.vav = this.mc.field_1690.field_1903.method_1434();
                        this.sib = this.mc.field_1690.field_1832.method_1434();
                        this.nti();
                    }
                }
                var2 = 371035785;
            }
        }
        this.setEnabled(false);
    }

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            this.lnr = false;
            this.as = false;
            this.nf = false;
            this.lzv = false;
            this.rzp = false;
            this.ai = false;
            this.nti();
            this.goi.set((Vector3dc)this.by);
            this.bc = this.om;
            this.djp = this.chm;
            super.onDisable();
        }
    }

    public void nti() {
        this.mc.field_1690.field_1894.method_23481(false);
        this.mc.field_1690.field_1881.method_23481(false);
        this.mc.field_1690.field_1849.method_23481(false);
        this.mc.field_1690.field_1913.method_23481(false);
        this.mc.field_1690.field_1903.method_23481(false);
        InputUtil.vn(false);
    }

    @EventHandler
    public void mo(ScreenOpenEvent var1) {
        this.nti();
        this.goi.set((Vector3dc)this.by);
        this.bc = this.om;
        this.djp = this.chm;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var16 = 237741048;
        if (this.mc.method_1560().method_5757()) {
            this.mc.method_1560().field_5960 = true;
        }
        var16 = -168681063;
        block18: while (true) {
            switch ((var16 + 757050755 ^ 0x5B0CF9F2 ^ 0x5722B67F) + 280436676 - 722224047 ^ 0x9F4DBDB) {
                case -1726049200: {
                    class_243 var2 = class_243.method_1030((float)0.0f, (float)this.om);
                    class_243 var3 = class_243.method_1030((float)0.0f, (float)(this.om + 90.0f));
                    double var4 = 0.0;
                    double var6 = 0.0;
                    double var8 = 0.0;
                    double var10 = 0.5;
                    if (this.mc.field_1690.field_1867.method_1434()) {
                        var10 = 1.0;
                    }
                    boolean var12 = false;
                    if (this.vxz) {
                        var4 += var2.field_1352 * var10 * this.qx;
                        var8 += var2.field_1350 * var10 * this.qx;
                        var12 = true;
                    }
                    var16 = -1111009803;
                    block19: while (true) {
                        switch ((var16 ^ 0x4133F765) + 1786086259 + 2054155892 - 901095935 - 1490778702 ^ 0x49D6DB0C) {
                            case 446571302: {
                                if (this.lix) {
                                    var4 -= var2.field_1352 * var10 * this.qx;
                                    var8 -= var2.field_1350 * var10 * this.qx;
                                    var12 = true;
                                }
                                var16 = 1425742007;
                                continue block19;
                            }
                        }
                        break;
                    }
                    boolean var13 = false;
                    if (this.zvc) {
                        var4 += var3.field_1352 * var10 * this.qx;
                        var8 += var3.field_1350 * var10 * this.qx;
                        var13 = true;
                    }
                    var16 = -1968990036;
                    block20: while (true) {
                        switch ((var16 ^ 0x4AEDAAD9) + 699127376 + 1840593582 + 942052685 - 769238796 ^ 0x6CAE1546) {
                            default: {
                                if (this.sib) {
                                    var6 -= var10 * this.qx;
                                }
                                var16 = 709463415;
                                continue block20;
                            }
                            case 43174880: {
                                if (var12 && var13) {
                                    double var14 = 1.0 / Math.sqrt(2.0);
                                    var4 *= var14;
                                    var8 *= var14;
                                }
                                var16 = -2074517155;
                                continue block20;
                            }
                            case 223487218: {
                                if (this.cve) {
                                    var4 -= var3.field_1352 * var10 * this.qx;
                                    var8 -= var3.field_1350 * var10 * this.qx;
                                    var13 = true;
                                }
                                var16 = -2040302146;
                                continue block20;
                            }
                            case 483188613: {
                                if (this.vav) {
                                    var6 += var10 * this.qx;
                                }
                                var16 = 2003262313;
                                continue block20;
                            }
                            case 1862022059: 
                        }
                        break;
                    }
                    this.goi.set((Vector3dc)this.by);
                    this.by.set(this.by.x + var4, this.by.y + var6, this.by.z + var8);
                    return;
                }
                default: {
                    if (this.rzp) {
                        this.mc.field_1690.field_1881.method_23481(true);
                    }
                    var16 = -1068514413;
                    continue block18;
                }
                case -886606064: {
                    if (!this.lnr) break;
                    this.mc.field_1690.field_1832.method_23481(true);
                    break;
                }
                case -820461205: {
                    if (this.lzv) {
                        this.mc.field_1690.field_1849.method_23481(true);
                    }
                    var16 = 1807432702;
                    continue block18;
                }
                case 176455121: {
                    if (!this.ggl.ax()) break;
                    if (this.ai) {
                        this.mc.field_1690.field_1894.method_23481(true);
                    }
                    var16 = -2034032317;
                    continue block18;
                }
                case 488540029: {
                    if (!this.nyk.method_31034()) {
                        this.mc.field_1690.method_31043(class_5498.field_26664);
                    }
                    var16 = -456402699;
                    continue block18;
                }
                case 1936415226: {
                    if (this.nf) {
                        this.mc.field_1690.field_1913.method_23481(true);
                    }
                    var16 = 1438562212;
                    continue block18;
                }
                case 2104483172: {
                    if (this.as) {
                        this.mc.field_1690.field_1903.method_23481(true);
                    }
                    var16 = -1545145928;
                    continue block18;
                }
            }
            var16 = 2045874040;
        }
    }

    @EventHandler
    public void qtk(KeyEvent var1) {
        int var3 = -1879103677;
        if (!InputUtil.mc(292)) {
            boolean var2 = true;
            if (this.mc.field_1690.field_1894.method_1417(var1.ubd)) {
                boolean var10001;
                if (var1.wad != 0) {
                    var10001 = true;
                    var3 = 404121047;
                } else {
                    var3 = 1328302052;
                    switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                        case -1935777152: {
                            var10001 = false;
                            var3 = 1595986644;
                            break;
                        }
                        default: {
                            var10001 = false;
                            var3 = -1570669964;
                            break;
                        }
                        case -113931436: {
                            var10001 = false;
                            var3 = 337568332;
                            break;
                        }
                        case 401630273: {
                            var10001 = false;
                            var3 = -2094687409;
                            break;
                        }
                        case 1210718202: {
                            var10001 = false;
                            var3 = 404121047;
                            break;
                        }
                        case 1271133071: {
                            var10001 = false;
                            var3 = 1373240793;
                        }
                    }
                }
                switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                    default: {
                        this.vxz = var10001;
                        this.mc.field_1690.field_1894.method_23481(false);
                        break;
                    }
                    case -983176282: {
                        this.cve = var10001;
                        this.mc.field_1690.field_1913.method_23481(false);
                        break;
                    }
                    case 811614883: {
                        this.zvc = var10001;
                        this.mc.field_1690.field_1849.method_23481(false);
                        break;
                    }
                    case 1361339262: {
                        this.lix = var10001;
                        this.mc.field_1690.field_1881.method_23481(false);
                        break;
                    }
                    case 2086927134: {
                        this.vav = var10001;
                        this.mc.field_1690.field_1903.method_23481(false);
                        break;
                    }
                    case 2142035989: {
                        this.sib = var10001;
                        InputUtil.vn(false);
                    }
                }
                var3 = 933152682;
            } else {
                var3 = -869879180;
            }
            block93: while (true) {
                switch ((var3 - 248352710 + 1665035328 + 290773209 - 802571291 ^ 0x13423151) + 988056685) {
                    case -1438345107: {
                        return;
                    }
                    case -1179609568: {
                        if (var2) {
                            var1.li();
                        }
                        var3 = 1177734169;
                        continue block93;
                    }
                    case -470707892: {
                        var2 = false;
                        var3 = 933152682;
                        continue block93;
                    }
                    case -242101388: {
                        if (this.mc.field_1690.field_1913.method_1417(var1.ubd)) {
                            boolean var21;
                            if (var1.wad != 0) {
                                var21 = true;
                                var3 = 337568332;
                            } else {
                                var3 = -2143452342;
                                switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                                    case -1935777152: {
                                        var21 = false;
                                        var3 = 1595986644;
                                        break;
                                    }
                                    default: {
                                        var21 = false;
                                        var3 = -1570669964;
                                        break;
                                    }
                                    case -113931436: {
                                        var21 = false;
                                        var3 = 337568332;
                                        break;
                                    }
                                    case 401630273: {
                                        var21 = false;
                                        var3 = -2094687409;
                                        break;
                                    }
                                    case 1210718202: {
                                        var21 = false;
                                        var3 = 404121047;
                                        break;
                                    }
                                    case 1271133071: {
                                        var21 = false;
                                        var3 = 1373240793;
                                    }
                                }
                            }
                            switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                                default: {
                                    this.vxz = var21;
                                    this.mc.field_1690.field_1894.method_23481(false);
                                    break;
                                }
                                case -983176282: {
                                    this.cve = var21;
                                    this.mc.field_1690.field_1913.method_23481(false);
                                    break;
                                }
                                case 811614883: {
                                    this.zvc = var21;
                                    this.mc.field_1690.field_1849.method_23481(false);
                                    break;
                                }
                                case 1361339262: {
                                    this.lix = var21;
                                    this.mc.field_1690.field_1881.method_23481(false);
                                    break;
                                }
                                case 2086927134: {
                                    this.vav = var21;
                                    this.mc.field_1690.field_1903.method_23481(false);
                                    break;
                                }
                                case 2142035989: {
                                    this.sib = var21;
                                    InputUtil.vn(false);
                                }
                            }
                            var3 = 933152682;
                            continue block93;
                        }
                        var3 = 155086044;
                        continue block93;
                    }
                    default: {
                        if (this.mc.field_1690.field_1832.method_1417(var1.ubd)) {
                            boolean var20;
                            if (var1.wad != 0) {
                                var20 = true;
                                var3 = 1373240793;
                            } else {
                                var3 = 1250814881;
                                switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                                    case -1935777152: {
                                        var20 = false;
                                        var3 = 1595986644;
                                        break;
                                    }
                                    default: {
                                        var20 = false;
                                        var3 = -1570669964;
                                        break;
                                    }
                                    case -113931436: {
                                        var20 = false;
                                        var3 = 337568332;
                                        break;
                                    }
                                    case 401630273: {
                                        var20 = false;
                                        var3 = -2094687409;
                                        break;
                                    }
                                    case 1210718202: {
                                        var20 = false;
                                        var3 = 404121047;
                                        break;
                                    }
                                    case 1271133071: {
                                        var20 = false;
                                        var3 = 1373240793;
                                    }
                                }
                            }
                            switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                                default: {
                                    this.vxz = var20;
                                    this.mc.field_1690.field_1894.method_23481(false);
                                    break;
                                }
                                case -983176282: {
                                    this.cve = var20;
                                    this.mc.field_1690.field_1913.method_23481(false);
                                    break;
                                }
                                case 811614883: {
                                    this.zvc = var20;
                                    this.mc.field_1690.field_1849.method_23481(false);
                                    break;
                                }
                                case 1361339262: {
                                    this.lix = var20;
                                    this.mc.field_1690.field_1881.method_23481(false);
                                    break;
                                }
                                case 2086927134: {
                                    this.vav = var20;
                                    this.mc.field_1690.field_1903.method_23481(false);
                                    break;
                                }
                                case 2142035989: {
                                    this.sib = var20;
                                    InputUtil.vn(false);
                                }
                            }
                            var3 = 933152682;
                            continue block93;
                        }
                        var3 = -2074098602;
                        continue block93;
                    }
                    case 1278779242: {
                        if (this.mc.field_1690.field_1881.method_1417(var1.ubd)) {
                            boolean var19;
                            if (var1.wad != 0) {
                                var19 = true;
                                var3 = -1570669964;
                            } else {
                                var3 = -1241687174;
                                switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                                    case -1935777152: {
                                        var19 = false;
                                        var3 = 1595986644;
                                        break;
                                    }
                                    default: {
                                        var19 = false;
                                        var3 = -1570669964;
                                        break;
                                    }
                                    case -113931436: {
                                        var19 = false;
                                        var3 = 337568332;
                                        break;
                                    }
                                    case 401630273: {
                                        var19 = false;
                                        var3 = -2094687409;
                                        break;
                                    }
                                    case 1210718202: {
                                        var19 = false;
                                        var3 = 404121047;
                                        break;
                                    }
                                    case 1271133071: {
                                        var19 = false;
                                        var3 = 1373240793;
                                    }
                                }
                            }
                            switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                                default: {
                                    this.vxz = var19;
                                    this.mc.field_1690.field_1894.method_23481(false);
                                    break;
                                }
                                case -983176282: {
                                    this.cve = var19;
                                    this.mc.field_1690.field_1913.method_23481(false);
                                    break;
                                }
                                case 811614883: {
                                    this.zvc = var19;
                                    this.mc.field_1690.field_1849.method_23481(false);
                                    break;
                                }
                                case 1361339262: {
                                    this.lix = var19;
                                    this.mc.field_1690.field_1881.method_23481(false);
                                    break;
                                }
                                case 2086927134: {
                                    this.vav = var19;
                                    this.mc.field_1690.field_1903.method_23481(false);
                                    break;
                                }
                                case 2142035989: {
                                    this.sib = var19;
                                    InputUtil.vn(false);
                                }
                            }
                            var3 = 933152682;
                            continue block93;
                        }
                        var3 = -816580014;
                        continue block93;
                    }
                    case 1357244232: {
                        if (this.mc.field_1690.field_1849.method_1417(var1.ubd)) {
                            boolean var18;
                            if (var1.wad != 0) {
                                var18 = true;
                                var3 = -2094687409;
                            } else {
                                var3 = 511876143;
                                switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                                    case -1935777152: {
                                        var18 = false;
                                        var3 = 1595986644;
                                        break;
                                    }
                                    default: {
                                        var18 = false;
                                        var3 = -1570669964;
                                        break;
                                    }
                                    case -113931436: {
                                        var18 = false;
                                        var3 = 337568332;
                                        break;
                                    }
                                    case 401630273: {
                                        var18 = false;
                                        var3 = -2094687409;
                                        break;
                                    }
                                    case 1210718202: {
                                        var18 = false;
                                        var3 = 404121047;
                                        break;
                                    }
                                    case 1271133071: {
                                        var18 = false;
                                        var3 = 1373240793;
                                    }
                                }
                            }
                            switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                                default: {
                                    this.vxz = var18;
                                    this.mc.field_1690.field_1894.method_23481(false);
                                    break;
                                }
                                case -983176282: {
                                    this.cve = var18;
                                    this.mc.field_1690.field_1913.method_23481(false);
                                    break;
                                }
                                case 811614883: {
                                    this.zvc = var18;
                                    this.mc.field_1690.field_1849.method_23481(false);
                                    break;
                                }
                                case 1361339262: {
                                    this.lix = var18;
                                    this.mc.field_1690.field_1881.method_23481(false);
                                    break;
                                }
                                case 2086927134: {
                                    this.vav = var18;
                                    this.mc.field_1690.field_1903.method_23481(false);
                                    break;
                                }
                                case 2142035989: {
                                    this.sib = var18;
                                    InputUtil.vn(false);
                                }
                            }
                            var3 = 933152682;
                            continue block93;
                        }
                        var3 = 1879049502;
                        continue block93;
                    }
                    case 1733589938: 
                }
                if (this.mc.field_1690.field_1903.method_1417(var1.ubd)) {
                    boolean var17;
                    if (var1.wad != 0) {
                        var17 = true;
                        var3 = 1595986644;
                    } else {
                        var3 = 181964398;
                        switch ((var3 - 1438966980 ^ 0x4C6D2616) + 1941507071 - 2068567966 + 588648011 + 2006749208) {
                            case -1935777152: {
                                var17 = false;
                                var3 = 1595986644;
                                break;
                            }
                            default: {
                                var17 = false;
                                var3 = -1570669964;
                                break;
                            }
                            case -113931436: {
                                var17 = false;
                                var3 = 337568332;
                                break;
                            }
                            case 401630273: {
                                var17 = false;
                                var3 = -2094687409;
                                break;
                            }
                            case 1210718202: {
                                var17 = false;
                                var3 = 404121047;
                                break;
                            }
                            case 1271133071: {
                                var17 = false;
                                var3 = 1373240793;
                            }
                        }
                    }
                    switch ((var3 + 1353404799 ^ 0x49721B19 ^ 0x5251DBF5 ^ 0x51FDB711) - 1916570933 + 160314533) {
                        default: {
                            this.vxz = var17;
                            this.mc.field_1690.field_1894.method_23481(false);
                            break;
                        }
                        case -983176282: {
                            this.cve = var17;
                            this.mc.field_1690.field_1913.method_23481(false);
                            break;
                        }
                        case 811614883: {
                            this.zvc = var17;
                            this.mc.field_1690.field_1849.method_23481(false);
                            break;
                        }
                        case 1361339262: {
                            this.lix = var17;
                            this.mc.field_1690.field_1881.method_23481(false);
                            break;
                        }
                        case 2086927134: {
                            this.vav = var17;
                            this.mc.field_1690.field_1903.method_23481(false);
                            break;
                        }
                        case 2142035989: {
                            this.sib = var17;
                            InputUtil.vn(false);
                        }
                    }
                    var3 = 933152682;
                    continue;
                }
                var3 = -1632548964;
            }
        }
    }

    @EventHandler
    public void dmk(MouseEvent var1) {
        int var3 = -1461538486;
        boolean var2 = true;
        if (this.mc.field_1690.field_1894.method_1433(var1.dpy)) {
            boolean var10001;
            if (var1.wad != 0) {
                var10001 = true;
                var3 = 1085956415;
            } else {
                var3 = 1776390847;
                switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                    default: {
                        var10001 = false;
                        var3 = 1085956415;
                        break;
                    }
                    case 102991600: {
                        var10001 = false;
                        var3 = 1115501855;
                        break;
                    }
                    case 1074880630: {
                        var10001 = false;
                        var3 = 1235812350;
                        break;
                    }
                    case 1181463091: {
                        var10001 = false;
                        var3 = 878516497;
                        break;
                    }
                    case 1590021354: {
                        var10001 = false;
                        var3 = 740714952;
                        break;
                    }
                    case 1913939978: {
                        var10001 = false;
                        var3 = -1811991803;
                    }
                }
            }
            switch ((var3 ^ 0x7B3C4F7A ^ 0xF94E8F1) + 1302522561 + 1963683482 + 1078004119 + 722272838) {
                case -2037697669: {
                    this.cve = var10001;
                    this.mc.field_1690.field_1913.method_23481(false);
                    break;
                }
                case 357824966: {
                    this.vav = var10001;
                    this.mc.field_1690.field_1903.method_23481(false);
                    break;
                }
                case 1645161452: {
                    this.vxz = var10001;
                    this.mc.field_1690.field_1894.method_23481(false);
                    break;
                }
                default: {
                    this.sib = var10001;
                    InputUtil.vn(false);
                    break;
                }
                case 1794948525: {
                    this.lix = var10001;
                    this.mc.field_1690.field_1881.method_23481(false);
                    break;
                }
                case 1861362642: {
                    this.zvc = var10001;
                    this.mc.field_1690.field_1849.method_23481(false);
                }
            }
            var3 = -141814005;
        } else {
            var3 = -284224625;
        }
        block79: while (true) {
            boolean var15;
            block14 : switch ((var3 - 633893874 - 445985502 - 792614894 ^ 0x4C82C84D) - 1456748974 - 1869569443) {
                case -1604405620: {
                    if (this.mc.field_1690.field_1849.method_1433(var1.dpy)) {
                        if (var1.wad != 0) {
                            var15 = true;
                            var3 = 878516497;
                        } else {
                            var3 = 1004319209;
                            switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                                default: {
                                    var15 = false;
                                    var3 = 1085956415;
                                    break;
                                }
                                case 102991600: {
                                    var15 = false;
                                    var3 = 1115501855;
                                    break;
                                }
                                case 1074880630: {
                                    var15 = false;
                                    var3 = 1235812350;
                                    break;
                                }
                                case 1181463091: {
                                    var15 = false;
                                    var3 = 878516497;
                                    break;
                                }
                                case 1590021354: {
                                    var15 = false;
                                    var3 = 740714952;
                                    break;
                                }
                                case 1913939978: {
                                    var15 = false;
                                    var3 = -1811991803;
                                }
                            }
                        }
                        switch ((var3 ^ 0x7B3C4F7A ^ 0xF94E8F1) + 1302522561 + 1963683482 + 1078004119 + 722272838) {
                            case -2037697669: {
                                this.cve = var15;
                                this.mc.field_1690.field_1913.method_23481(false);
                                break;
                            }
                            case 357824966: {
                                this.vav = var15;
                                this.mc.field_1690.field_1903.method_23481(false);
                                break;
                            }
                            case 1645161452: {
                                this.vxz = var15;
                                this.mc.field_1690.field_1894.method_23481(false);
                                break;
                            }
                            default: {
                                this.sib = var15;
                                InputUtil.vn(false);
                                break;
                            }
                            case 1794948525: {
                                this.lix = var15;
                                this.mc.field_1690.field_1881.method_23481(false);
                                break;
                            }
                            case 1861362642: {
                                this.zvc = var15;
                                this.mc.field_1690.field_1849.method_23481(false);
                            }
                        }
                        var3 = -141814005;
                        continue block79;
                    }
                    var3 = -1303659496;
                    continue block79;
                }
                case -1578826925: {
                    if (!this.mc.field_1690.field_1832.method_1433(var1.dpy)) {
                        var3 = 1286725364;
                        continue block79;
                    }
                    Freecam var10000 = this;
                    if (var1.wad != 0) {
                        var15 = true;
                        var3 = 1115501855;
                        break;
                    }
                    var3 = -74193132;
                    switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                        default: {
                            var15 = false;
                            var3 = 1085956415;
                            break block14;
                        }
                        case 102991600: {
                            var15 = false;
                            var3 = 1115501855;
                            break block14;
                        }
                        case 1074880630: {
                            var15 = false;
                            var3 = 1235812350;
                            break block14;
                        }
                        case 1181463091: {
                            var15 = false;
                            var3 = 878516497;
                            break block14;
                        }
                        case 1590021354: {
                            var15 = false;
                            var3 = 740714952;
                            break block14;
                        }
                        case 1913939978: 
                    }
                    var15 = false;
                    var3 = -1811991803;
                    break;
                }
                case -883715798: {
                    var2 = false;
                    var3 = -141814005;
                    continue block79;
                }
                default: {
                    if (this.mc.field_1690.field_1903.method_1433(var1.dpy)) {
                        if (var1.wad != 0) {
                            var15 = true;
                            var3 = -1811991803;
                        } else {
                            var3 = 675466222;
                            switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                                default: {
                                    var15 = false;
                                    var3 = 1085956415;
                                    break;
                                }
                                case 102991600: {
                                    var15 = false;
                                    var3 = 1115501855;
                                    break;
                                }
                                case 1074880630: {
                                    var15 = false;
                                    var3 = 1235812350;
                                    break;
                                }
                                case 1181463091: {
                                    var15 = false;
                                    var3 = 878516497;
                                    break;
                                }
                                case 1590021354: {
                                    var15 = false;
                                    var3 = 740714952;
                                    break;
                                }
                                case 1913939978: {
                                    var15 = false;
                                    var3 = -1811991803;
                                }
                            }
                        }
                        switch ((var3 ^ 0x7B3C4F7A ^ 0xF94E8F1) + 1302522561 + 1963683482 + 1078004119 + 722272838) {
                            case -2037697669: {
                                this.cve = var15;
                                this.mc.field_1690.field_1913.method_23481(false);
                                break;
                            }
                            case 357824966: {
                                this.vav = var15;
                                this.mc.field_1690.field_1903.method_23481(false);
                                break;
                            }
                            case 1645161452: {
                                this.vxz = var15;
                                this.mc.field_1690.field_1894.method_23481(false);
                                break;
                            }
                            default: {
                                this.sib = var15;
                                InputUtil.vn(false);
                                break;
                            }
                            case 1794948525: {
                                this.lix = var15;
                                this.mc.field_1690.field_1881.method_23481(false);
                                break;
                            }
                            case 1861362642: {
                                this.zvc = var15;
                                this.mc.field_1690.field_1849.method_23481(false);
                            }
                        }
                        var3 = -141814005;
                        continue block79;
                    }
                    var3 = -1807330905;
                    continue block79;
                }
                case 86980783: {
                    if (var2) {
                        var1.li();
                    }
                    var3 = -1232541998;
                    continue block79;
                }
                case 1143638280: {
                    return;
                }
                case 1206508998: {
                    if (!this.mc.field_1690.field_1913.method_1433(var1.dpy)) {
                        var3 = 1811933716;
                        continue block79;
                    }
                    Freecam var10000 = this;
                    if (var1.wad != 0) {
                        var15 = true;
                        var3 = 740714952;
                        break;
                    }
                    var3 = 888320270;
                    switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                        default: {
                            var15 = false;
                            var3 = 1085956415;
                            break block14;
                        }
                        case 102991600: {
                            var15 = false;
                            var3 = 1115501855;
                            break block14;
                        }
                        case 1074880630: {
                            var15 = false;
                            var3 = 1235812350;
                            break block14;
                        }
                        case 1181463091: {
                            var15 = false;
                            var3 = 878516497;
                            break block14;
                        }
                        case 1590021354: {
                            var15 = false;
                            var3 = 740714952;
                            break block14;
                        }
                        case 1913939978: 
                    }
                    var15 = false;
                    var3 = -1811991803;
                    break;
                }
                case 1840137547: {
                    if (!this.mc.field_1690.field_1881.method_1433(var1.dpy)) {
                        var3 = -1715698610;
                        continue block79;
                    }
                    Freecam var10000 = this;
                    if (var1.wad != 0) {
                        var15 = true;
                        var3 = 1235812350;
                        break;
                    }
                    var3 = 1446888618;
                    switch ((var3 - 2020755302 - 317950943 + 744422915 - 2086857708 ^ 0x30A35269) - 174452895) {
                        default: {
                            var15 = false;
                            var3 = 1085956415;
                            break block14;
                        }
                        case 102991600: {
                            var15 = false;
                            var3 = 1115501855;
                            break block14;
                        }
                        case 1074880630: {
                            var15 = false;
                            var3 = 1235812350;
                            break block14;
                        }
                        case 1181463091: {
                            var15 = false;
                            var3 = 878516497;
                            break block14;
                        }
                        case 1590021354: {
                            var15 = false;
                            var3 = 740714952;
                            break block14;
                        }
                        case 1913939978: 
                    }
                    var15 = false;
                    var3 = -1811991803;
                }
            }
            switch ((var3 ^ 0x7B3C4F7A ^ 0xF94E8F1) + 1302522561 + 1963683482 + 1078004119 + 722272838) {
                case -2037697669: {
                    var10000.cve = var15;
                    this.mc.field_1690.field_1913.method_23481(false);
                    break;
                }
                case 357824966: {
                    var10000.vav = var15;
                    this.mc.field_1690.field_1903.method_23481(false);
                    break;
                }
                case 1645161452: {
                    var10000.vxz = var15;
                    this.mc.field_1690.field_1894.method_23481(false);
                    break;
                }
                default: {
                    var10000.sib = var15;
                    InputUtil.vn(false);
                    break;
                }
                case 1794948525: {
                    var10000.lix = var15;
                    this.mc.field_1690.field_1881.method_23481(false);
                    break;
                }
                case 1861362642: {
                    var10000.zvc = var15;
                    this.mc.field_1690.field_1849.method_23481(false);
                }
            }
            var3 = -141814005;
        }
    }

    @EventHandler
    public void nbe(MouseScrollEvent var1) {
        int var2 = 478584480;
        if (this.mc.field_1755 == null) {
            this.qx += var1.hf * 0.25 * this.qx;
            if (this.qx < 0.1) {
                this.qx = 0.1;
            }
            var2 = -2040857580;
        } else {
            var2 = 1434133068;
        }
        block3: while (true) {
            switch (((var2 - 2059777633 - 157610560 ^ 0x2B5581F0) + 362122022 ^ 0x29D5A4ED) + 116464117) {
                default: {
                    var1.li();
                    var2 = 1434133068;
                    continue block3;
                }
                case 759120225: 
            }
            break;
        }
    }

    public void bi(double var1, double var3) {
        this.bc = this.om;
        this.djp = this.chm;
        this.om = (float)((double)this.om + var1);
        this.chm = (float)((double)this.chm + var3);
        this.chm = class_3532.method_15363((float)this.chm, (float)-90.0f, (float)90.0f);
    }

    public double lh(float var1) {
        return class_3532.method_16436((double)var1, (double)this.goi.x, (double)this.by.x);
    }

    public double tx(float var1) {
        return class_3532.method_16436((double)var1, (double)this.goi.y, (double)this.by.y);
    }

    public double osc(float var1) {
        return class_3532.method_16436((double)var1, (double)this.goi.z, (double)this.by.z);
    }

    public double ykl(float var1) {
        return class_3532.method_16439((float)var1, (float)this.bc, (float)this.om);
    }

    public double fue(float var1) {
        return class_3532.method_16439((float)var1, (float)this.djp, (float)this.chm);
    }
}

