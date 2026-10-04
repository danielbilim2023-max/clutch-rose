/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1657
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1893
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2595
 *  net.minecraft.class_2596
 *  net.minecraft.class_2605
 *  net.minecraft.class_2611
 *  net.minecraft.class_2627
 *  net.minecraft.class_2636
 *  net.minecraft.class_2661
 *  net.minecraft.class_2818
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 *  net.minecraft.class_310
 *  net.minecraft.class_3719
 *  net.minecraft.class_3866
 *  net.minecraft.class_5250
 *  net.minecraft.class_634
 *  org.joml.Vector3fc
 */
package kr;

import dev.krypton.mixin.MobSpawnerLogicAccessor;
import dev.krypton.nativ.Loader;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Random;
import kr.AutoEat;
import kr.AutoTotem;
import kr.BooleanSetting;
import kr.DiscordWebhook;
import kr.EnchantmentUtil;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.ServerRegion;
import kr.StringSetting;
import kr.Waypoint;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2595;
import net.minecraft.class_2596;
import net.minecraft.class_2605;
import net.minecraft.class_2611;
import net.minecraft.class_2627;
import net.minecraft.class_2636;
import net.minecraft.class_2661;
import net.minecraft.class_2818;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_3719;
import net.minecraft.class_3866;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import org.joml.Vector3fc;

public class RtpBaseFinder
extends Module {
    public EnumSetting lk;
    public BooleanSetting fk;
    public NumberSetting jx;
    public BooleanSetting abf;
    public BooleanSetting uyk;
    public NumberSetting mt;
    public BooleanSetting ikf;
    public NumberSetting cn;
    public BooleanSetting eog;
    public StringSetting tq;
    public BooleanSetting dlx;
    public NumberSetting hp;
    public NumberSetting vyv;
    public class_243 rj;
    public class_243 rg;
    public double eb;
    public double tlx;
    public boolean jo;
    public boolean qb;
    public boolean zz;
    public boolean sh;
    public int cpr;
    public int dpw;
    public int hb;
    public int hl;
    public int uaj;

    public RtpBaseFinder() {
        super("Rtp Base Finder", "Automatically searches for bases on DonutSMP", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Rtp Base Finder");
        String var5 = "Rtp Base Finder";
        boolean var38 = false;
        StringBuilder var72 = new StringBuilder("Automatically searches for bases on DonutSMP");
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.lk = new EnumSetting<ServerRegion>("Mode", ServerRegion.frt, ServerRegion.class);
        var10001 = false;
        var10002 = new StringBuilder("Spawners");
        this.fk = new BooleanSetting("Spawners", true);
        var10001 = false;
        var10002 = new StringBuilder("Minimum Storage");
        this.jx = new NumberSetting("Minimum Storage", 1.0, 500.0, 100.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Auto Totem Buy");
        this.abf = new BooleanSetting("Auto Totem Buy", true);
        var10001 = false;
        var10002 = new StringBuilder("Auto Shift in Water");
        this.uyk = new BooleanSetting("Auto Shift in Water", true);
        var10001 = false;
        var10002 = new StringBuilder("Totem Slot");
        this.mt = new NumberSetting("Totem Slot", 1.0, 9.0, 8.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Auto Mend");
        BooleanSetting var20 = new BooleanSetting("Auto Mend", true);
        boolean var54 = false;
        var72 = new StringBuilder("Automatically repairs pickaxe.");
        this.ikf = var20.aud("Automatically repairs pickaxe.");
        var10001 = false;
        var10002 = new StringBuilder("XP Bottle Slot");
        this.cn = new NumberSetting("XP Bottle Slot", 1.0, 9.0, 9.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Discord Notification");
        this.eog = new BooleanSetting("Discord Notification", false);
        var10001 = false;
        var10002 = new StringBuilder("Webhook");
        this.tq = new StringSetting("Webhook", "").eu();
        var10001 = false;
        var10002 = new StringBuilder("Totem Check");
        this.dlx = new BooleanSetting("Totem Check", true);
        var10001 = false;
        var10002 = new StringBuilder("Totem Check Time");
        this.hp = new NumberSetting("Totem Check Time", 1.0, 120.0, 20.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Dig To Y");
        this.vyv = new NumberSetting("Dig To Y", -59.0, 30.0, -20.0, 1.0);
        this.tlx = 0.0;
        this.jo = false;
        this.qb = false;
        this.zz = false;
        this.sh = false;
        this.cpr = 0;
        this.dpw = 0;
        this.hb = 0;
        this.hl = 0;
        this.uaj = 0;
        NumberSetting var10000 = this.mt;
        BooleanSetting var33 = this.abf;
        Objects.requireNonNull(var33);
        var10000.visible(var33::ax);
        var10000 = this.cn;
        BooleanSetting var34 = this.ikf;
        Objects.requireNonNull(var34);
        var10000.visible(var34::ax);
        StringSetting var2 = this.tq;
        BooleanSetting var35 = this.eog;
        Objects.requireNonNull(var35);
        var2.visible(var35::ax);
        var10000 = this.hp;
        BooleanSetting var36 = this.dlx;
        Objects.requireNonNull(var36);
        var10000.visible(var36::ax);
        this.addSettings(this.lk, this.fk, this.jx, this.abf, this.uyk, this.mt, this.ikf, this.cn, this.eog, this.tq, this.dlx, this.hp, this.vyv);
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        block88: {
            int var6 = 194232724;
            if (this.mc.field_1724 == null) break block88;
            var6 = 556790287;
            block44: while (true) {
                block90: {
                    block89: {
                        switch ((var6 + 19141343 ^ 0x2C767D99) + 393680909 + 104500640 ^ 0x5F08F812 ^ 0x2A3EE836) {
                            case -2031788184: {
                                if (this.dlx.ax()) {
                                    boolean var9 = this.mc.field_1724.method_6079().method_7909().equals(class_1802.field_8288);
                                    AutoTotem var11 = (AutoTotem)KryptonClient.euq.bs.is(AutoTotem.class);
                                    if (var9) {
                                        this.tlx = 0.0;
                                        var6 = -1843059225;
                                    } else {
                                        var6 = -1946926672;
                                    }
                                    block45: while (true) {
                                        switch ((var6 + 1865134100 ^ 0x5AA97460) - 1374138472 + 1090663084 + 1867407373 + 197389500) {
                                            case -970559320: {
                                                if (!(this.tlx > this.hp.apn())) break block45;
                                                boolean var30 = false;
                                                StringBuilder var39 = new StringBuilder("Your totem exploded");
                                                this.wn("Your totem exploded", (int)this.mc.field_1724.method_23317(), (int)this.mc.field_1724.method_23318(), (int)this.mc.field_1724.method_23321());
                                                return;
                                            }
                                            case -89721063: {
                                                this.tlx += 1.0;
                                                var6 = -1843059225;
                                                continue block45;
                                            }
                                            default: {
                                                if (var11.isEnabled()) {
                                                    if (var11.pds(class_1802.field_8288) != -1) {
                                                        this.tlx = 0.0;
                                                        var6 = -1843059225;
                                                        continue block45;
                                                    }
                                                    var6 = 1537715288;
                                                    continue block45;
                                                }
                                                var6 = 1537715288;
                                                continue block45;
                                            }
                                        }
                                        break;
                                    }
                                }
                                var6 = -1338140814;
                                continue block44;
                            }
                            case -2000193299: {
                                if (this.rj == null || !(this.rj.method_1022(this.mc.field_1724.method_73189()) < 2.0)) {
                                    var6 = -582366998;
                                    continue block44;
                                }
                                this.eb += 1.0;
                                break;
                            }
                            case -1571045713: {
                                if (!this.uyk.ax() || this.mc.field_1724.method_5799()) break block89;
                                InputUtil.vn(false);
                                break block89;
                            }
                            case -1397204192: {
                                if (this.eb > 20.0 && this.jo) {
                                    this.qi();
                                    this.jo = false;
                                    return;
                                }
                                var6 = 2034675244;
                                continue block44;
                            }
                            case -864047377: {
                                this.hnq();
                                if (this.abf.ax()) {
                                    int var8 = this.mt.fzg() - 1;
                                    if (!this.mc.field_1724.method_31548().method_5438(var8).method_31574(class_1802.field_8288)) {
                                        if (this.hl < 30 && !this.sh) {
                                            ++this.hl;
                                            return;
                                        }
                                        var6 = -804440531;
                                    } else {
                                        var6 = -1565875739;
                                    }
                                    block46: while (true) {
                                        switch (var6 + 567999208 - 1190686279 + 2117352966 - 1085038754 - 1432022442 ^ 0x737E160A) {
                                            case -1334521646: {
                                                class_1707 var10;
                                                class_1703 var30 = this.mc.field_1724.field_7512;
                                                if (var30 instanceof class_1707 && (var10 = (class_1707)var30).method_17388() == 3) {
                                                    var6 = -1834715900;
                                                    block47: while (true) {
                                                        switch (var6 + 1949083833 + 337011630 + 189350517 + 1303489403 + 297699440 + 1601248366) {
                                                            case -956514596: {
                                                                class_634 var22 = this.mc.method_1562();
                                                                boolean var28 = false;
                                                                StringBuilder var37 = new StringBuilder("shop");
                                                                var22.method_45730("shop");
                                                                this.hb = 10;
                                                                return;
                                                            }
                                                            case -451800007: {
                                                                if (var10.method_7611(11).method_7677().method_31574(class_1802.field_20399)) {
                                                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                    this.hb = 10;
                                                                    return;
                                                                }
                                                                var6 = 110307347;
                                                                continue block47;
                                                            }
                                                            default: {
                                                                this.mc.field_1724.field_3944.method_52787((class_2596)new class_2846(class_2846.class_2847.field_12970, class_2338.field_10980, class_2350.field_11033));
                                                                if (var10.method_7611(23).method_7677().method_31574(class_1802.field_8581)) {
                                                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 23, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                    this.hb = 10;
                                                                    return;
                                                                }
                                                                var6 = 1955536807;
                                                                continue block47;
                                                            }
                                                            case 1493223240: 
                                                        }
                                                        if (var10.method_7611(16).method_7677().method_31574(class_1802.field_8287)) {
                                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                            this.hb = 10;
                                                            return;
                                                        }
                                                        var6 = -321674276;
                                                    }
                                                }
                                                class_634 var21 = this.mc.method_1562();
                                                boolean var26 = false;
                                                StringBuilder var35 = new StringBuilder("shop");
                                                var21.method_45730("shop");
                                                this.hb = 10;
                                                return;
                                            }
                                            default: {
                                                this.hl = 0;
                                                this.sh = true;
                                                if (this.mc.field_1724.method_31548().method_67532() != var8) {
                                                    InventoryUtil.vtj(var8);
                                                }
                                                var6 = -308611;
                                                continue block46;
                                            }
                                            case -317176431: {
                                                this.sh = false;
                                                this.hl = 0;
                                                break block46;
                                            }
                                            case 381945930: {
                                                if (!this.sh) break block46;
                                                if (this.mc.field_1755 != null) {
                                                    this.mc.field_1724.method_7346();
                                                    this.hb = 20;
                                                }
                                                var6 = -615065792;
                                                continue block46;
                                            }
                                        }
                                        break;
                                    }
                                }
                                var6 = 1205403672;
                                continue block44;
                            }
                            case -805343919: {
                                if (this.dpw <= 0) {
                                    var6 = -886723674;
                                    continue block44;
                                }
                                --this.dpw;
                                if (this.dpw < 1) {
                                    if (this.rg != null && this.rg.method_1022(this.mc.field_1724.method_73189()) < 100.0) {
                                        this.qi();
                                        return;
                                    }
                                    var6 = -1066859275;
                                    continue block44;
                                }
                                break block90;
                            }
                            case -162528492: {
                                return;
                            }
                            default: {
                                if (this.zz) {
                                    int var7 = this.cn.fzg() - 1;
                                    class_1799 var3 = this.mc.field_1724.method_31548().method_5438(var7);
                                    if (this.mc.field_1724.method_31548().method_67532() != var7) {
                                        InventoryUtil.vtj(var7);
                                    }
                                    var6 = 497654837;
                                    block48: while (true) {
                                        switch ((var6 ^ 0x476A42C6 ^ 0x773FE3B9) - 745000750 ^ 0x4EC7F03A ^ 0x4F24553B ^ 0x500E699A) {
                                            case -1322732626: {
                                                if (this.mc.field_1755 != null) {
                                                    this.mc.field_1724.method_7346();
                                                    this.hb = 20;
                                                    return;
                                                }
                                                var6 = -1392637831;
                                                continue block48;
                                            }
                                            case -1102292322: {
                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 36 + this.cpr, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                                this.zz = false;
                                                return;
                                            }
                                            case 565056835: {
                                                if (!EnchantmentUtil.cb(this.mc.field_1724.method_6079(), class_1893.field_9101)) {
                                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 36 + this.cpr, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                                    this.hb = 20;
                                                    return;
                                                }
                                                var6 = 1417494092;
                                                continue block48;
                                            }
                                            case 1350148743: {
                                                if (!var3.method_31574(class_1802.field_8287)) {
                                                    class_1707 var12;
                                                    class_1703 var35 = this.mc.field_1724.field_7512;
                                                    if (var35 instanceof class_1707 && (var12 = (class_1707)var35).method_17388() == 3) {
                                                        var6 = 1151684494;
                                                        block49: while (true) {
                                                            switch ((var6 - 2004265879 ^ 0x1E68325E ^ 0x658F11C8) + 1440863408 - 1590911321 ^ 0xCC3A4B5) {
                                                                case -1592502515: {
                                                                    if (var12.method_7611(11).method_7677().method_31574(class_1802.field_20399)) {
                                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                        this.hb = 10;
                                                                        return;
                                                                    }
                                                                    var6 = -1194669106;
                                                                    continue block49;
                                                                }
                                                                case -742752568: {
                                                                    class_634 var20 = this.mc.method_1562();
                                                                    boolean var24 = false;
                                                                    StringBuilder var33 = new StringBuilder("shop");
                                                                    var20.method_45730("shop");
                                                                    this.hb = 10;
                                                                    return;
                                                                }
                                                                case -3926770: {
                                                                    if (var12.method_7611(17).method_7677().method_31574(class_1802.field_8581)) {
                                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 17, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                        this.hb = 10;
                                                                        return;
                                                                    }
                                                                    var6 = -1455266022;
                                                                    continue block49;
                                                                }
                                                                case 1023595085: {
                                                                    if (var12.method_7611(16).method_7677().method_31574(class_1802.field_8287)) {
                                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 16, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                        this.hb = 10;
                                                                        return;
                                                                    }
                                                                    var6 = -141244023;
                                                                    continue block49;
                                                                }
                                                            }
                                                            this.mc.field_1724.field_3944.method_52787((class_2596)new class_2846(class_2846.class_2847.field_12970, class_2338.field_10980, class_2350.field_11033));
                                                            if (var12.method_7611(23).method_7677().method_31574(class_1802.field_8581)) {
                                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 23, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                this.hb = 10;
                                                                return;
                                                            }
                                                            var6 = 184741959;
                                                        }
                                                    }
                                                    class_634 var10000 = this.mc.method_1562();
                                                    boolean var10001 = false;
                                                    StringBuilder var10002 = new StringBuilder("shop");
                                                    var10000.method_45730("shop");
                                                    this.hb = 10;
                                                    return;
                                                }
                                                var6 = 1031335708;
                                                continue block48;
                                            }
                                        }
                                        if (this.mc.field_1724.method_6079().method_7919() > 0) {
                                            class_1269 var4 = this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                                            if (var4.method_23665() && var4.method_23665()) {
                                                this.mc.field_1724.method_6104(class_1268.field_5808);
                                            }
                                            this.hb = 1;
                                            return;
                                        }
                                        var6 = 744277068;
                                    }
                                }
                                var6 = 1920567564;
                                continue block44;
                            }
                            case 116945435: {
                                if (this.eb > 200.0) {
                                    this.qi();
                                    this.eb = 0.0;
                                    return;
                                }
                                var6 = 608517249;
                                continue block44;
                            }
                            case 145464379: {
                                if (!this.uyk.ax() || !this.mc.field_1724.method_5799() || this.mc.field_1724.method_5869()) {
                                    var6 = -1801035160;
                                    continue block44;
                                }
                                InputUtil.vn(true);
                                break block89;
                            }
                            case 472882778: {
                                return;
                            }
                            case 1140189890: {
                                if (this.qb) {
                                    this.dw();
                                }
                                var6 = -114048729;
                                continue block44;
                            }
                            case 1203709245: {
                                this.qb = true;
                                break block90;
                            }
                            case 1407633538: {
                                if (this.mc.field_1724.method_23318() < (double)this.vyv.fzg() && !this.jo) {
                                    this.jo = true;
                                    this.qb = false;
                                }
                                var6 = 1710064233;
                                continue block44;
                            }
                            case 1591873280: {
                                if (this.hb > 0) {
                                    --this.hb;
                                    return;
                                }
                                var6 = -1228254808;
                                continue block44;
                            }
                            case 2063293401: {
                                this.rj = this.mc.field_1724.method_73189();
                                this.eb = 0.0;
                                break;
                            }
                            case 2124095454: {
                                class_1799 var2;
                                this.mc.field_1724.method_36457(89.9f);
                                if (this.ikf.ax() && EnchantmentUtil.cb(var2 = this.mc.field_1724.method_6047(), class_1893.field_9101) && var2.method_7936() - var2.method_7919() < 100) {
                                    this.zz = true;
                                    this.cpr = this.mc.field_1724.method_31548().method_67532();
                                }
                                var6 = 930996246;
                                continue block44;
                            }
                        }
                        var6 = -1769552401;
                        continue;
                    }
                    var6 = 876615105;
                    continue;
                }
                var6 = 1218313531;
            }
        }
    }

    public void qi() {
        this.qb = false;
        class_634 var10000 = this.mc.method_1562();
        String var1 = this.gph((ServerRegion)this.lk.ew() == ServerRegion.frt ? this.sqc() : (ServerRegion)this.lk.ew());
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("rtp ");
        var10000.method_45730(var10001.append("rtp ").append(var1).toString());
        this.dpw = 150;
        this.eb = 0.0;
        this.rg = new class_243((Vector3fc)this.mc.field_1724.method_73189().method_46409());
    }

    public void gr(class_2561 var1) {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("[RTPBaseFinder] ");
        class_5250 var2 = class_2561.method_43470((String)"[RTPBaseFinder] ");
        var2.method_10852(var1);
        this.setEnabled(false);
        this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)var2));
    }

    public ServerRegion sqc() {
        ServerRegion[] var1 = new ServerRegion[]{ServerRegion.zumt, ServerRegion.rc, ServerRegion.xhg, ServerRegion.hnt, ServerRegion.ntr, ServerRegion.gkj};
        return var1[new Random().nextInt(var1.length)];
    }

    public String gph(ServerRegion var1) {
        StringBuilder var7;
        StringBuilder var10001;
        int var6;
        int var2 = -1529955683;
        switch (((switch ((var1.ordinal() ^ 0x5FF3C0B0) - 616779169 + 230672639 - 1500796601 - 458165479 - 160035166) {
            case -895293680 -> 992449073;
            case -895293679 -> -1256196724;
            default -> -163850595;
        }) + 1522723453 - 372065387 - 1120772914 ^ 0x72FD470C) - 990222329 ^ 0x27185764) {
            default: {
                var6 = 0;
                var10001 = new StringBuilder("\uee49\uee69\uedff\uee6d\uee49\uee65\uee67");
                var2 = 972542747;
                break;
            }
            case 873819456: {
                var6 = 0;
                var10001 = new StringBuilder("\uc8fc\ue8fc\u3efc\uc4fc\uc8fc\udafc\ue6fc\ue2fc\uc0fc\ud6fc");
                var2 = 1436825043;
                break;
            }
            case 1759596828: {
                return var1.name();
            }
        }
        block14: while (true) {
            switch ((var2 - 2009284341 + 485137719 ^ 0x26CF00B1) + 1859483651 - 1618055 ^ 0x585B742) {
                default: {
                    var7 = var10001;
                    if (var6 >= 10) {
                        var2 = 987805598;
                        break block14;
                    }
                    int var15 = var10001.charAt(var6) + 227 + 33;
                    char var18 = (char)((((((var15 & 0xF800) >> 11 | var15 << 5) & 0xF800) >> 11 | ((var15 & 0xF800) >> 11 | var15 << 5) << 5) & 0xFFF8) >> 3 | ((((var15 & 0xF800) >> 11 | var15 << 5) & 0xF800) >> 11 | ((var15 & 0xF800) >> 11 | var15 << 5) << 5) << 13);
                    var10001.setCharAt(var6, (char)((((((var15 & 0xF800) >> 11 | var15 << 5) & 0xF800) >> 11 | ((var15 & 0xF800) >> 11 | var15 << 5) << 5) & 0xFFF8) >> 3 | ((((var15 & 0xF800) >> 11 | var15 << 5) & 0xF800) >> 11 | ((var15 & 0xF800) >> 11 | var15 << 5) << 5) << 13));
                    ++var6;
                    var2 = 1436825043;
                    continue block14;
                }
                case 1829326378: {
                    var7 = var10001;
                    if (var6 >= 7) {
                        var2 = 929002703;
                        break block14;
                    }
                    char var10 = var10001.charAt(var6);
                    int var10004 = (var10 & 0xFFC0) >> 6;
                    int var11 = ((var10 & 0xFFC0) >> 6 | var10 << 10) + 93 - 189 + 170;
                    int var24 = (((var10 & 0xFFC0) >> 6 | var10 << 10) + 93 - 189 + 170 & 0xF800) >> 11;
                    var10 = (char)(((var10004 | var10 << 10) + 93 - 189 + 170 & 0xF800) >> 11 | ((var10 & 0xFFC0) >> 6 | var10 << 10) + 93 - 189 + 170 << 5);
                    var10001.setCharAt(var6, (char)(var24 | var11 << 5));
                    ++var6;
                    var2 = 972542747;
                    continue block14;
                }
            }
            break;
        }
        return switch ((var2 ^ 0x2EA9CAA0) + 700798654 - 1845943606 - 1307886927 - 37390444 + 755097584) {
            case -1394964229 -> var7.toString();
            default -> var7.toString();
        };
    }

    public void dw() {
        int var2 = 518374861;
        AutoEat var1 = (AutoEat)KryptonClient.euq.bs.is(AutoEat.class);
        if (var1.isEnabled()) {
            if (var1.kzi()) {
                return;
            }
            var2 = 1515103440;
        } else {
            var2 = -541638630;
        }
        switch (var2 - 296500146 - 710292130 - 488323293 + 1399200197 - 285665673 - 1459518875) {
            case -325996480: {
                this.br(true);
                return;
            }
        }
        this.br(true);
    }

    public void br(boolean var1) {
        if (this.mc.field_1724.method_36455() != 89.9f) {
            this.mc.field_1724.method_36457(89.9f);
        }
        WorldHelper.rvz(var1, false);
    }

    /*
     * Unable to fully structure code
     */
    public void hnq() {
        var14 = -1394650375;
        var1 = 0;
        var2 = 0;
        var3 = null;
        var4 = WorldHelper.zo().iterator();
        block29: while (true) {
            var14 = -282237538;
            block30: while (true) {
                block44: {
                    block43: {
                        block45: {
                            switch (var14 + 908341347 + 1226314137 - 1283486057 + 301599113 + 1074044177 + 2116303602) {
                                case -812994734: {
                                    if (var2 <= 0) ** GOTO lbl14
                                    ++this.uaj;
                                    break block44;
lbl14:
                                    // 1 sources

                                    var14 = 2006114593;
                                    continue block30;
                                }
                                case -234088515: {
                                    if (!var4.hasNext()) ** GOTO lbl96
                                    var5 = (class_2818)var4.next();
                                    var6 = var5.method_12021().iterator();
                                    block31: while (true) {
                                        var14 = -372443171;
                                        block32: while (true) {
                                            switch ((var14 + 60792350 + 2137142078 - 381961310 ^ 686706531) - 448368424 - 2030637402) {
                                                default: {
                                                    continue block29;
                                                }
                                                case -350082250: 
                                            }
                                            if (!var6.hasNext()) ** GOTO lbl80
                                            var7 = (class_2338)var6.next();
                                            var8 = this.mc.field_1687.method_8321(var7);
                                            if (!this.fk.ax() || !(var8 instanceof class_2636)) break;
                                            var9 = (class_2636)var8;
                                            var10 = var9.method_11390();
                                            var11 = ((MobSpawnerLogicAccessor)var10).getSpawnEntry();
                                            var12 = var11.method_38093();
                                            var10002 = new StringBuilder("\uffdd\uffee");
                                            for (var10001 = 0; var10001 < 2; ++var10001) {
                                                var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) ^ 53) + 72 + 125 ^ 160 ^ 100));
                                            }
                                            var13 = var12.method_10558(var10002.toString());
                                            if (var13.isEmpty()) continue block31;
                                            var23 = (String)var13.get();
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u0d88\u0d68\u0d90\u0d48\u0d38\u0db0\u0d28\u0d50\u0dc0\u0bf0\u0d38\u0d28\u0dd0\u0d48\u0d18\u0db8\u0da0\u0d68\u0d40\u0d48\u0db0");
                                            block34: while (true) {
                                                var14 = 390491312;
                                                while (true) {
                                                    switch (((var14 ^ 491108804) + 1847636818 ^ 635323421) - 923179678 + 192433470 - 1114285514) {
                                                        case -268314191: {
                                                            var29 = var10002;
                                                            if (var10001 < 21) {
                                                                var53 = var10002.charAt(var10001);
                                                                var54 = (char)(((var53 & 65528) >> 3 | var53 << 13) - 113 - 165 - 98 + 52);
                                                                var10002.setCharAt(var10001, (char)(((var53 & 65528) >> 3 | var53 << 13) - 113 - 165 - 98 + 52));
                                                                ++var10001;
                                                                continue block34;
                                                            }
                                                            var14 = -846305724;
                                                            break;
                                                        }
                                                        default: {
                                                            var29 = var10002;
                                                            if (var10001 >= 16) ** GOTO lbl66
                                                            var47 = var10002.charAt(var10001);
                                                            var50 = (char)(((((((var47 & 64512) >> 10 | var47 << 6) + 95 & 65535) >> 0 | ((var47 & 64512) >> 10 | var47 << 6) + 95 << 16) ^ 232) & 65504) >> 5 | (((((var47 & 64512) >> 10 | var47 << 6) + 95 & 65535) >> 0 | ((var47 & 64512) >> 10 | var47 << 6) + 95 << 16) ^ 232) << 11);
                                                            var10002.setCharAt(var10001, (char)(((((((var47 & 64512) >> 10 | var47 << 6) + 95 & 65535) >> 0 | ((var47 & 64512) >> 10 | var47 << 6) + 95 << 16) ^ 232) & 65504) >> 5 | (((((var47 & 64512) >> 10 | var47 << 6) + 95 & 65535) >> 0 | ((var47 & 64512) >> 10 | var47 << 6) + 95 << 16) ^ 232) << 11));
                                                            ++var10001;
                                                            ** GOTO lbl78
lbl66:
                                                            // 1 sources

                                                            var14 = -311512960;
                                                        }
                                                    }
                                                    switch (var14 - 1602274229 - 1544782742 - 1368576056 + 1456257798 ^ 677484496 ^ 276270848) {
                                                        case 251808979: {
                                                            if (var23.equals(var29.toString())) break block32;
                                                            ++var2;
                                                            var3 = var7;
                                                            break block32;
                                                        }
                                                        default: {
                                                            if (var23.equals(var29.toString())) break block32;
                                                            var23 = (String)var13.get();
                                                            var10001 = 0;
                                                            var10002 = new StringBuilder("\ua433\ua435\u2433\ua42f\ua430\u2439\ua431\u242f\u2438\u241d\ua438\u243a\ua435\u2430\ua42f\u2439");
                                                        }
                                                    }
lbl78:
                                                    // 2 sources

                                                    var14 = -1791737905;
                                                }
                                                break;
                                            }
lbl80:
                                            // 1 sources

                                            var14 = -1386516517;
                                        }
                                        var14 = -686806547;
                                        block36: while (true) {
                                            switch ((var14 ^ 1740535870) + 1447967228 + 1220171474 + 1750581525 ^ 23037352 ^ 370311955) {
                                                case -1354521331: {
                                                    if (!(var8 instanceof class_2595) && !(var8 instanceof class_2611) && !(var8 instanceof class_2627) && !(var8 instanceof class_3866) && !(var8 instanceof class_3719) && !(var8 instanceof class_2605)) break;
                                                    var14 = -1587287466;
                                                    continue block36;
                                                }
                                                default: {
                                                    ++var1;
                                                    break;
                                                }
                                                case 533593698: {
                                                    continue block31;
                                                }
                                            }
                                            var14 = 1721687752;
                                        }
                                        break;
                                    }
lbl96:
                                    // 1 sources

                                    var14 = -861143757;
                                    continue block30;
                                }
                                case 279241550: {
                                    if (this.uaj > 10) {
                                        var10000 = this;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u5ca9\u5cf1\u5c99\u5c4d\u5cd5\u5cf1\u5c99\u5cf5\u5cdd\u5c4d\u5c81\u5c8d\u5cc9\u5c91\u5cf5\u5cd9\u5c85");
                                        var14 = -877192720;
                                        break;
                                    }
                                    break block43;
                                }
                                case 1232835376: {
                                    return;
                                }
                                default: {
                                    if (var1 > this.jx.fzg()) {
                                        var10000 = this;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u01b7\u01ad\u01b3\u0180\u01a6\u01ad\u01b3\u01ae\u01a4\u0180\u01a2\u019f\u01b1\u01a3");
                                        var14 = 2115469020;
                                        break;
                                    }
                                    break block45;
                                }
                                case 2054263616: {
                                    this.uaj = 0;
                                    break block44;
                                }
                            }
                            block37: while (true) {
                                switch ((var14 - 2037900619 - 1898162931 ^ 602969746) + 1715548958 ^ 1787469117 ^ 1864317278) {
                                    default: {
                                        if (var10001 >= 14) {
                                            var14 = -1918672059;
                                            switch ((var14 + 41503773 - 1713652173 - 2073917576 ^ 1752268969) + 958582237 + 1072607814) {
                                                default: {
                                                    var10000.qc(var10002.toString(), var3.method_10263(), var3.method_10264(), var3.method_10260(), false);
                                                    this.uaj = 0;
                                                    break block43;
                                                }
                                                case 1060959687: {
                                                    var10000.qc(var10002.toString(), (int)this.mc.field_1724.method_73189().field_1352, (int)this.mc.field_1724.method_73189().field_1351, (int)this.mc.field_1724.method_73189().field_1350, true);
                                                    break;
                                                }
                                            }
                                            break block37;
                                        }
                                        var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 253 - 225 + 207 - 80 ^ 1));
                                        ++var10001;
                                        var14 = 2115469020;
                                        continue block37;
                                    }
                                    case 750384733: {
                                        if (var10001 >= 17) {
                                            var14 = -335755322;
                                            switch ((var14 + 41503773 - 1713652173 - 2073917576 ^ 1752268969) + 958582237 + 1072607814) {
                                                default: {
                                                    var10000.qc(var10002.toString(), var3.method_10263(), var3.method_10264(), var3.method_10260(), false);
                                                    this.uaj = 0;
                                                    break block43;
                                                }
                                                case 1060959687: {
                                                    var10000.qc(var10002.toString(), (int)this.mc.field_1724.method_73189().field_1352, (int)this.mc.field_1724.method_73189().field_1351, (int)this.mc.field_1724.method_73189().field_1350, true);
                                                    break;
                                                }
                                            }
                                            break block37;
                                        }
                                        var37 = var10002.charAt(var10001) ^ 77;
                                        var40 = (char)((((((var37 & 65408) >> 7 | var37 << 9) & 0) >> 16 | ((var37 & 65408) >> 7 | var37 << 9) << 0) - 183 & 63488) >> 11 | ((((var37 & 65408) >> 7 | var37 << 9) & 0) >> 16 | ((var37 & 65408) >> 7 | var37 << 9) << 0) - 183 << 5);
                                        var10002.setCharAt(var10001, (char)((((((var37 & 65408) >> 7 | var37 << 9) & 0) >> 16 | ((var37 & 65408) >> 7 | var37 << 9) << 0) - 183 & 63488) >> 11 | ((((var37 & 65408) >> 7 | var37 << 9) & 0) >> 16 | ((var37 & 65408) >> 7 | var37 << 9) << 0) - 183 << 5));
                                        ++var10001;
                                        var14 = -877192720;
                                        continue block37;
                                    }
                                }
                                break;
                            }
                        }
                        var14 = 1184686353;
                        continue;
                    }
                    var14 = 1289847346;
                    continue;
                }
                var14 = 231092527;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void qc(String var1, int var2, int var3, int var4, boolean var5) {
        block49: {
            var16 = -796736227;
            if (var5) {
                var10000 = 0;
                var10001 = new StringBuilder("\u08ae\u84ae\uccae\u94ae");
                var16 = 378659556;
            } else {
                var10000 = 0;
                var10001 = new StringBuilder("\u001d>/9 +<");
                var16 = 1989821062;
            }
            block33: while (true) {
                switch ((var16 ^ 2132898756 ^ 518041410) + 914938125 - 500785140 - 161518338 ^ 1312719308) {
                    default: {
                        var28 = var10001;
                        if (var10000 >= 4) {
                            var16 = 684000312;
                            break block33;
                        }
                        var43 = var10001.charAt(var10000) + 9 + 108 - 37 - 253;
                        var44 = (char)((var43 & 64512) >> 10 | var43 << 6);
                        var10001.setCharAt(var10000, (char)((var43 & 64512) >> 10 | var43 << 6));
                        ++var10000;
                        var16 = 378659556;
                        continue block33;
                    }
                    case 1750336987: {
                        var28 = var10001;
                        if (var10000 >= 7) {
                            var16 = -1064979794;
                            break block33;
                        }
                        var37 = var10001.charAt(var10000);
                        var40 = (char)(((((((var37 & 32768) >> 15 | var37 << 1) & 65532) >> 2 | ((var37 & 32768) >> 15 | var37 << 1) << 14) ^ 65 ^ 102) & 32768) >> 15 | (((((var37 & 32768) >> 15 | var37 << 1) & 65532) >> 2 | ((var37 & 32768) >> 15 | var37 << 1) << 14) ^ 65 ^ 102) << 1);
                        var10001.setCharAt(var10000, (char)(((((((var37 & 32768) >> 15 | var37 << 1) & 65532) >> 2 | ((var37 & 32768) >> 15 | var37 << 1) << 14) ^ 65 ^ 102) & 32768) >> 15 | (((((var37 & 32768) >> 15 | var37 << 1) & 65532) >> 2 | ((var37 & 32768) >> 15 | var37 << 1) << 14) ^ 65 ^ 102) << 1));
                        ++var10000;
                        var16 = 1989821062;
                        continue block33;
                    }
                }
                break;
            }
            switch ((var16 ^ 1546295612) + 1016533788 + 353295453 + 1400787125 + 1251524221 + 170562910) {
                default: {
                    v0 = var28.toString();
                    break;
                }
                case 1859596557: {
                    v0 = var6 = var28.toString();
                }
            }
            if (!this.eog.ax()) break block49;
            var7 = new DiscordWebhook(this.tq.ko);
            var8 = new Waypoint();
            var8.hhx(var6);
            var10 = String.valueOf(class_310.method_1551().method_1548().method_44717());
            var10001 = new StringBuilder();
            var46 = 0;
            var56 = new StringBuilder("n\u0086\u0086~\u0084\u0012\ufffd\ufffd\u0082hzfh\u0082\ufffbd\u0082`j\u0086\u0090\ufffbll\ufffd\u0004f\ufffdb\u0088\u0084\u0086\ufffd");
            block34: while (true) {
                var16 = 719353753;
                while (true) {
                    block50: {
                        switch ((var16 ^ 133748733) - 821486284 + 1725190071 - 2037224816 + 402204948 ^ 1260902437) {
                            default: {
                                var47 = var56;
                                if (var46 >= 12) ** GOTO lbl64
                                var95 = var56.charAt(var46) + 195;
                                var146 = (var95 & 65528) >> 3;
                                var96 = ((var95 & 65528) >> 3 | var95 << 13) ^ 44;
                                var147 = ((((var95 & 65528) >> 3 | var95 << 13) ^ 44) & 32768) >> 15;
                                var97 = (char)(((((var146 | var95 << 13) ^ 44) & 32768) >> 15 | (((var95 & 65528) >> 3 | var95 << 13) ^ 44) << 1) ^ 53);
                                var56.setCharAt(var46, (char)((var147 | var96 << 1) ^ 53));
                                ++var46;
                                break block50;
lbl64:
                                // 1 sources

                                var16 = -405979286;
                                break;
                            }
                            case 1252423894: {
                                var47 = var56;
                                if (var46 < 33) {
                                    var70 = var56.charAt(var46);
                                    var10006 = (var70 & 65534) >> 1;
                                    var71 = ((var70 & 65534) >> 1 | var70 << 15) - 53;
                                    var128 = (((var70 & 65534) >> 1 | var70 << 15) - 53 & 0) >> 16;
                                    var70 = (char)((((var10006 | var70 << 15) - 53 & 0) >> 16 | ((var70 & 65534) >> 1 | var70 << 15) - 53 << 0) - 53 + 155);
                                    var56.setCharAt(var46, (char)((var128 | var71 << 0) - 53 + 155));
                                    ++var46;
                                    continue block34;
                                }
                                var16 = -2065947155;
                            }
                        }
                        switch (((var16 - 1016200015 + 434663588 ^ 1035828943) + 1405935675 ^ 571217273) - 739412990) {
                            case 1112880084: {
                                var8.hoq(var10001.append(var47.toString()).toString());
                                var30 = var8;
                                var12 = class_310.method_1551().method_1548().method_1676();
                                var11 = var6;
                                var10001 = new StringBuilder().append(var11);
                                var46 = 0;
                                var56 = new StringBuilder("\ucff3\ufff2\uc7f1\u77f1\ubff1\ueff1\ucff3\ub7f3\ucff3");
                                block36: while (true) {
                                    var16 = -975509840;
                                    while (true) {
                                        switch ((var16 - 1924306227 ^ 1477309036) + 1693391401 - 1527247226 + 599255859 + 602114165) {
                                            default: {
                                                var49 = var56;
                                                if (var46 >= 8) ** GOTO lbl100
                                                var90 = var56.charAt(var46);
                                                var93 = (char)(((((((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) & 49152) >> 14 | (((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) << 2) & 65528) >> 3 | (((((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) & 49152) >> 14 | (((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) << 2) << 13);
                                                var56.setCharAt(var46, (char)(((((((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) & 49152) >> 14 | (((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) << 2) & 65528) >> 3 | (((((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) & 49152) >> 14 | (((var90 & 32768) >> 15 | var90 << 1) - 221 ^ 249) << 2) << 13));
                                                ++var46;
                                                ** GOTO lbl229
lbl100:
                                                // 1 sources

                                                var16 = 1881065349;
                                                break;
                                            }
                                            case 1554530152: {
                                                var49 = var56;
                                                if (var46 < 9) {
                                                    var76 = var56.charAt(var46);
                                                    var77 = (char)(((var76 & 63488) >> 11 | var76 << 5) + 146 + 210 + 123 ^ 120);
                                                    var56.setCharAt(var46, (char)(((var76 & 63488) >> 11 | var76 << 5) + 146 + 210 + 123 ^ 120));
                                                    ++var46;
                                                    continue block36;
                                                }
                                                var16 = -1376511657;
                                            }
                                        }
                                        switch ((var16 + 2007913276 + 159849958 - 1899855092 ^ 5549571) + 2141401245 + 1947496050) {
                                            default: {
                                                var30.njv(var10001.append(var49.toString()).append(var12).toString());
                                                var8.ahy(KryptonColor.olz);
                                                var36 = LocalTime.now();
                                                var56 = new StringBuilder("\u01c0\u01c0\u01a4\u020a\u020a");
                                                for (var46 = 0; var46 < 5; ++var46) {
                                                    var85 = var56.charAt(var46) - 206;
                                                    var88 = (char)(((((((var85 & 64512) >> 10 | var85 << 6) & 57344) >> 13 | ((var85 & 64512) >> 10 | var85 << 6) << 3) & 64512) >> 10 | ((((var85 & 64512) >> 10 | var85 << 6) & 57344) >> 13 | ((var85 & 64512) >> 10 | var85 << 6) << 3) << 6) - 49);
                                                    var56.setCharAt(var46, (char)(((((((var85 & 64512) >> 10 | var85 << 6) & 57344) >> 13 | ((var85 & 64512) >> 10 | var85 << 6) << 3) & 64512) >> 10 | ((((var85 & 64512) >> 10 | var85 << 6) & 57344) >> 13 | ((var85 & 64512) >> 10 | var85 << 6) << 3) << 6) - 49));
                                                }
                                                var8.mpx(var36.format(DateTimeFormatter.ofPattern(var56.toString())), null);
                                                var30 = var8;
                                                var12 = var6;
                                                var10001 = new StringBuilder().append(var12);
                                                var46 = 0;
                                                var56 = new StringBuilder("\u00a9\u0082x\u0081\u0087\u00cb\u008cw");
                                                break;
                                            }
                                            case 1945744575: {
                                                var35 = var10001.append(var49.toString()).toString();
                                                var15 = var4;
                                                var14 = var3;
                                                var13 = var2;
                                                var50 = new StringBuilder();
                                                var62 = 0;
                                                var80 = new StringBuilder("\uf022\u7422\u4022");
                                                block39: while (true) {
                                                    var16 = 292847867;
                                                    while (true) {
                                                        switch (var16 + 878230264 - 767690783 - 621006952 + 1678496788 + 666373526 - 1385127483) {
                                                            default: {
                                                                var56 = var80;
                                                                if (var62 >= 4) ** GOTO lbl155
                                                                var116 = var80.charAt(var62);
                                                                var155 = (var116 & 65528) >> 3;
                                                                var117 = (var116 & 65528) >> 3 | var116 << 13;
                                                                var156 = (((var116 & 65528) >> 3 | var116 << 13) & 65535) >> 0;
                                                                var116 = (char)(((((var155 | var116 << 13) & 65535) >> 0 | ((var116 & 65528) >> 3 | var116 << 13) << 16) ^ 196 ^ 175) - 123);
                                                                var80.setCharAt(var62, (char)(((var156 | var117 << 16) ^ 196 ^ 175) - 123));
                                                                ++var62;
                                                                ** GOTO lbl227
lbl155:
                                                                // 1 sources

                                                                var16 = -868960637;
                                                                break;
                                                            }
                                                            case 354936316: {
                                                                var56 = var80;
                                                                if (var62 >= 4) ** GOTO lbl172
                                                                var109 = var80.charAt(var62) - 38;
                                                                var151 = (var109 & 64512) >> 10;
                                                                var110 = (var109 & 64512) >> 10 | var109 << 6;
                                                                var152 = (((var109 & 64512) >> 10 | var109 << 6) & 61440) >> 12;
                                                                var109 = ((var151 | var109 << 6) & 61440) >> 12 | ((var109 & 64512) >> 10 | var109 << 6) << 4;
                                                                var151 = ((var152 | var110 << 4) & 0) >> 16;
                                                                var112 = ((var152 | var110 << 4) & 0) >> 16 | var109 << 0;
                                                                var154 = ((((var152 | var110 << 4) & 0) >> 16 | var109 << 0) & 61440) >> 12;
                                                                var113 = (char)(((var151 | var109 << 0) & 61440) >> 12 | (((var152 | var110 << 4) & 0) >> 16 | var109 << 0) << 4);
                                                                var80.setCharAt(var62, (char)(var154 | var112 << 4));
                                                                ++var62;
                                                                ** GOTO lbl225
lbl172:
                                                                // 1 sources

                                                                var16 = 1777302849;
                                                                break;
                                                            }
                                                            case 742123227: {
                                                                var56 = var80;
                                                                if (var62 < 3) {
                                                                    var102 = var80.charAt(var62);
                                                                    var10007 = (var102 & 57344) >> 13;
                                                                    var103 = (var102 & 57344) >> 13 | var102 << 3;
                                                                    var148 = (((var102 & 57344) >> 13 | var102 << 3) & 65528) >> 3;
                                                                    var102 = (((var10007 | var102 << 3) & 65528) >> 3 | ((var102 & 57344) >> 13 | var102 << 3) << 13) ^ 34;
                                                                    var10007 = (((var148 | var103 << 13) ^ 34) & 65408) >> 7;
                                                                    var105 = (((var148 | var103 << 13) ^ 34) & 65408) >> 7 | var102 << 9;
                                                                    var150 = (((((var148 | var103 << 13) ^ 34) & 65408) >> 7 | var102 << 9) & 65532) >> 2;
                                                                    var106 = (char)(((var10007 | var102 << 9) & 65532) >> 2 | ((((var148 | var103 << 13) ^ 34) & 65408) >> 7 | var102 << 9) << 14);
                                                                    var80.setCharAt(var62, (char)(var150 | var105 << 14));
                                                                    ++var62;
                                                                    continue block39;
                                                                }
                                                                var16 = -1881429518;
                                                            }
                                                        }
                                                        switch (((var16 ^ 1029716311) + 730590014 + 1595784698 ^ 453422063) - 1173235889 ^ 237148377) {
                                                            case -296226472: {
                                                                var50 = var50.append(var56.toString()).append(var13);
                                                                var62 = 0;
                                                                var80 = new StringBuilder("\u0780\u04f8\u06f0\u0780");
                                                                ** GOTO lbl227
                                                            }
                                                            default: {
                                                                var50 = var50.append(var56.toString()).append(var14);
                                                                var62 = 0;
                                                                var80 = new StringBuilder("\u00a6\u020e\u010e\u00a6");
                                                                break;
                                                            }
                                                            case 1886553385: {
                                                                var30.ypf(var35, var50.append(var56.toString()).append(var15).toString(), true);
                                                                var7.ym(var8);
                                                                try {
                                                                    var16 = -474932757;
                                                                }
                                                                catch (Exception var18) {
                                                                    var18.printStackTrace();
                                                                    break block34;
                                                                }
                                                                while (true) {
                                                                    switch ((var16 + 1673318655 - 1613406565 ^ 1405703223) + 901139937 + 1058754084 - 779090103) {
                                                                        case -1087953158: {
                                                                            break block34;
                                                                        }
                                                                        default: {
                                                                            try {
                                                                                var7.po();
                                                                            }
                                                                            catch (Exception var17) {
                                                                                var17.printStackTrace();
                                                                                break block34;
                                                                            }
                                                                            var16 = 662349825;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
lbl225:
                                                        // 2 sources

                                                        var16 = -94339044;
                                                        continue;
lbl227:
                                                        // 2 sources

                                                        var16 = 1828134536;
                                                    }
                                                    break;
                                                }
                                            }
                                        }
lbl229:
                                        // 2 sources

                                        var16 = 2120669271;
                                    }
                                    break;
                                }
                            }
                            default: {
                                var10001 = var10001.append(var47.toString()).append(var10);
                                var46 = 0;
                                var56 = new StringBuilder("\u0085\uff69\uff45\uffb9\uff3d\uff6d\uffa1}\uffa5\uff5d\uff79\uffb1");
                            }
                        }
                    }
                    var16 = -749078172;
                }
                break;
            }
        }
        this.gr(class_2561.method_30163((String)var1));
    }

    /*
     * Unable to fully structure code
     */
    public void wn(String var1, int var2, int var3, int var4) {
        block32: {
            var13 = 47696040;
            if (!this.eog.ax()) break block32;
            var5 = new DiscordWebhook(this.tq.ko);
            var6 = new Waypoint();
            var10002 = new StringBuilder("\u00cf\u00c4\u00af\u00be\u00c6{\u00de\u00b3\u00ab\u00c7\u00c4\u00bf\u00be\u00bf");
            for (var10001 = 0; var10001 < 14; ++var10001) {
                var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 164 - 204 + 138 + 254 ^ 179));
            }
            var6.hhx(var10002.toString());
            var8 = String.valueOf(class_310.method_1551().method_1548().method_44717());
            var22 = new StringBuilder();
            var29 = 0;
            var39 = new StringBuilder("\u9fa5\u1fa7\u1fa7\u9fa6\uffa6\udf9f\u7f9e\u7f9e\udfa6\u3fa5\u5fa6\u1fa5\u3fa5\udfa6\u5f9e\uffa4\udfa6\ubfa4\u5fa5\u1fa7\ubfa7\u5f9e\u7fa5\u7fa5\u7f9e\uff9e\u1fa5\u7f9e\udfa4\u3fa7\uffa6\u1fa7\u7f9e");
            block22: while (true) {
                var13 = 311778815;
                while (true) {
                    block33: {
                        switch (var13 - 1071712733 - 670705136 - 1233986996 - 1137708405 + 555593100 - 2025400099) {
                            default: {
                                var10002 = var39;
                                if (var29 < 33) {
                                    var78 = var39.charAt(var29) + 54;
                                    var123 = (var78 & 61440) >> 12;
                                    var79 = (var78 & 61440) >> 12 | var78 << 4;
                                    var124 = (((var78 & 61440) >> 12 | var78 << 4) & 65534) >> 1;
                                    var80 = (char)((((var123 | var78 << 4) & 65534) >> 1 | ((var78 & 61440) >> 12 | var78 << 4) << 15) + 250 + 146);
                                    var39.setCharAt(var29, (char)((var124 | var79 << 15) + 250 + 146));
                                    ++var29;
                                    continue block22;
                                }
                                var13 = 1749224028;
                                break;
                            }
                            case 233274578: {
                                var10002 = var39;
                                if (var29 >= 12) ** GOTO lbl40
                                var53 = var39.charAt(var29);
                                var56 = (char)(((((((var53 & 32768) >> 15 | var53 << 1) + 25 & 65528) >> 3 | ((var53 & 32768) >> 15 | var53 << 1) + 25 << 13) & 61440) >> 12 | ((((var53 & 32768) >> 15 | var53 << 1) + 25 & 65528) >> 3 | ((var53 & 32768) >> 15 | var53 << 1) + 25 << 13) << 4) + 61);
                                var39.setCharAt(var29, (char)(((((((var53 & 32768) >> 15 | var53 << 1) + 25 & 65528) >> 3 | ((var53 & 32768) >> 15 | var53 << 1) + 25 << 13) & 61440) >> 12 | ((((var53 & 32768) >> 15 | var53 << 1) + 25 & 65528) >> 3 | ((var53 & 32768) >> 15 | var53 << 1) + 25 << 13) << 4) + 61));
                                ++var29;
                                break block33;
lbl40:
                                // 1 sources

                                var13 = 1448828023;
                            }
                        }
                        switch (((var13 ^ 1712715229) - 1752077044 + 1476715538 ^ 1636706511) - 1826098745 - 1330276183) {
                            case -1035445129: {
                                var6.hoq(var22.append(var10002.toString()).toString());
                                var9 = class_310.method_1551().method_1548().method_1676();
                                var23 = new StringBuilder();
                                var39 = new StringBuilder("\u2900\u3200\u3f00\u3c80\u1580\u2f80\u3200\u3f80\u3700\u3300\u1580\u2700\u3980\u3d80\u3380\u3200\u3780\u3700\u3780\u1580\u1300\u1580");
                                for (var31 = 0; var31 < 22; ++var31) {
                                    var60 = var39.charAt(var31);
                                    var111 = (var60 & 65504) >> 5;
                                    var61 = ((var60 & 65504) >> 5 | var60 << 11) ^ 44;
                                    var112 = ((((var60 & 65504) >> 5 | var60 << 11) ^ 44) & 63488) >> 11;
                                    var60 = (((var111 | var60 << 11) ^ 44) & 63488) >> 11 | (((var60 & 65504) >> 5 | var60 << 11) ^ 44) << 5;
                                    var111 = ((var112 | var61 << 5) & 65024) >> 9;
                                    var63 = ((var112 | var61 << 5) & 65024) >> 9 | var60 << 7;
                                    var114 = ((((var112 | var61 << 5) & 65024) >> 9 | var60 << 7) & 49152) >> 14;
                                    var64 = (char)(((var111 | var60 << 7) & 49152) >> 14 | (((var112 | var61 << 5) & 65024) >> 9 | var60 << 7) << 2);
                                    var39.setCharAt(var31, (char)(var114 | var63 << 2));
                                }
                                var6.njv(var23.append(var39.toString()).append(var9).toString());
                                var6.ahy(KryptonColor.olz);
                                var24 = LocalTime.now();
                                var39 = new StringBuilder("\u9006\u9006\ub001\u4005\u4005");
                                for (var33 = 0; var33 < 5; ++var33) {
                                    var67 = var39.charAt(var33);
                                    var70 = (char)((((((((var67 & 64512) >> 10 | var67 << 6) & 65532) >> 2 | ((var67 & 64512) >> 10 | var67 << 6) << 14) ^ 165) & 0) >> 16 | (((((var67 & 64512) >> 10 | var67 << 6) & 65532) >> 2 | ((var67 & 64512) >> 10 | var67 << 6) << 14) ^ 165) << 0) - 132);
                                    var39.setCharAt(var33, (char)((((((((var67 & 64512) >> 10 | var67 << 6) & 65532) >> 2 | ((var67 & 64512) >> 10 | var67 << 6) << 14) ^ 165) & 0) >> 16 | (((((var67 & 64512) >> 10 | var67 << 6) & 65532) >> 2 | ((var67 & 64512) >> 10 | var67 << 6) << 14) ^ 165) << 0) - 132));
                                }
                                var6.mpx(var24.format(DateTimeFormatter.ofPattern(var39.toString())), null);
                                var10002 = new StringBuilder("\ua1f2\ua1b4\ua1dc\ua1d8\ua1a2\ua1c8\ua1b4\ua1b6");
                                for (var10001 = 0; var10001 < 8; ++var10001) {
                                    var47 = var10002.charAt(var10001);
                                    var91 = (var47 & 61440) >> 12;
                                    var48 = ((var47 & 61440) >> 12 | var47 << 4) ^ 138;
                                    var92 = ((((var47 & 61440) >> 12 | var47 << 4) ^ 138) & 65504) >> 5;
                                    var49 = (char)(((((var91 | var47 << 4) ^ 138) & 65504) >> 5 | (((var47 & 61440) >> 12 | var47 << 4) ^ 138) << 11) - 76 ^ 253);
                                    var10002.setCharAt(var10001, (char)((var92 | var48 << 11) - 76 ^ 253));
                                }
                                var27 = var10002.toString();
                                var12 = var4;
                                var11 = var3;
                                var10 = var2;
                                var10002 = new StringBuilder();
                                var51 = 0;
                                var74 = new StringBuilder("\u009faG");
                                block27: while (true) {
                                    var13 = -437132334;
                                    while (true) {
                                        switch ((var13 + 555042671 - 776597768 - 719539553 ^ 1694565722) + 1672726990 ^ 1350688397) {
                                            default: {
                                                var39 = var74;
                                                if (var51 >= 4) ** GOTO lbl104
                                                var103 = var74.charAt(var51) - 50;
                                                var127 = (var103 & 65534) >> 1;
                                                var104 = (var103 & 65534) >> 1 | var103 << 15;
                                                var128 = (((var103 & 65534) >> 1 | var103 << 15) & 65024) >> 9;
                                                var105 = (char)((((var127 | var103 << 15) & 65024) >> 9 | ((var103 & 65534) >> 1 | var103 << 15) << 7) - 146 + 188);
                                                var74.setCharAt(var51, (char)((var128 | var104 << 7) - 146 + 188));
                                                ++var51;
                                                ** GOTO lbl164
lbl104:
                                                // 1 sources

                                                var13 = -1034273930;
                                                break;
                                            }
                                            case 2048328222: {
                                                var39 = var74;
                                                if (var51 >= 4) ** GOTO lbl114
                                                var99 = var74.charAt(var51) - 252 - 197 - 175;
                                                var100 = (char)(((var99 & 65532) >> 2 | var99 << 14) ^ 224);
                                                var74.setCharAt(var51, (char)(((var99 & 65532) >> 2 | var99 << 14) ^ 224));
                                                ++var51;
                                                ** GOTO lbl162
lbl114:
                                                // 1 sources

                                                var13 = -343338620;
                                                break;
                                            }
                                            case 2081254877: {
                                                var39 = var74;
                                                if (var51 < 3) {
                                                    var94 = var74.charAt(var51);
                                                    var10007 = (var94 & 65535) >> 0;
                                                    var95 = ((var94 & 65535) >> 0 | var94 << 16) - 156 - 126;
                                                    var125 = (((var94 & 65535) >> 0 | var94 << 16) - 156 - 126 & 0) >> 16;
                                                    var94 = (char)((((var10007 | var94 << 16) - 156 - 126 & 0) >> 16 | ((var94 & 65535) >> 0 | var94 << 16) - 156 - 126 << 0) + 243);
                                                    var74.setCharAt(var51, (char)((var125 | var95 << 0) + 243));
                                                    ++var51;
                                                    continue block27;
                                                }
                                                var13 = -1320367351;
                                            }
                                        }
                                        switch ((var13 ^ 2051341525 ^ 1572800508 ^ 50245118 ^ 346299911) - 1581299909 - 827211887) {
                                            case -245462363: {
                                                var10002 = var10002.append(var39.toString()).append(var10);
                                                var51 = 0;
                                                var74 = new StringBuilder("\udc31\u3c33\u4032\udc31");
                                                ** GOTO lbl164
                                            }
                                            case 1251565600: {
                                                var6.ypf(var27, var10002.append(var39.toString()).append(var12).toString(), true);
                                                var5.ym(var6);
                                                try {
                                                    var13 = 701729868;
                                                }
                                                catch (Exception var15) {
                                                    var15.printStackTrace();
                                                    break block22;
                                                }
                                                while (true) {
                                                    switch ((var13 - 1594912588 ^ 1806153410) - 456004368 - 1944529780 + 1170299672 ^ 173080400) {
                                                        case -1963693893: {
                                                            break block22;
                                                        }
                                                        default: {
                                                            try {
                                                                var5.po();
                                                            }
                                                            catch (Exception var14) {
                                                                var14.printStackTrace();
                                                                break block22;
                                                            }
                                                            var13 = 24132833;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            default: {
                                                var10002 = var10002.append(var39.toString()).append(var11);
                                                var51 = 0;
                                                var74 = new StringBuilder("\u0570\u04d8\u05d8\u0570");
                                            }
                                        }
lbl162:
                                        // 2 sources

                                        var13 = -604369255;
                                        continue;
lbl164:
                                        // 2 sources

                                        var13 = 1878295016;
                                    }
                                    break;
                                }
                            }
                            default: {
                                var22 = var22.append(var10002.toString()).append(var8);
                                var29 = 0;
                                var39 = new StringBuilder("\u7ff4\ubffd\u0000\uc000\uffff\ufffc\u4001\ufff3\u0002\ufffd\ubffc\u4000");
                            }
                        }
                    }
                    var13 = 1522227551;
                }
                break;
            }
        }
        this.gr(class_2561.method_30163((String)var1));
    }

    public boolean nr() {
        return this.zz;
    }

    public static native void guard();

    static {
        Loader.init(RtpBaseFinder.class);
    }
}

