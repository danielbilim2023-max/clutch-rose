/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1501
 *  net.minecraft.class_1604
 *  net.minecraft.class_1641
 *  net.minecraft.class_1646
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350$class_2351
 *  net.minecraft.class_238
 *  net.minecraft.class_2393
 *  net.minecraft.class_243
 *  net.minecraft.class_2541
 *  net.minecraft.class_2680
 *  net.minecraft.class_2741
 *  net.minecraft.class_2769
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_3989
 *  net.minecraft.class_4776
 *  net.minecraft.class_4777
 *  net.minecraft.class_4865
 *  net.minecraft.class_4950
 *  net.minecraft.class_4951
 */
package kr;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr.BlockUpdateEvent;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.SusEntity;
import kr.SuspectBlock;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1501;
import net.minecraft.class_1604;
import net.minecraft.class_1641;
import net.minecraft.class_1646;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2393;
import net.minecraft.class_243;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3989;
import net.minecraft.class_4776;
import net.minecraft.class_4777;
import net.minecraft.class_4865;
import net.minecraft.class_4950;
import net.minecraft.class_4951;

public class SuspiciousEsp
extends Module {
    public static int xkm = 10;
    public BooleanSetting wlg;
    public BooleanSetting rs;
    public BooleanSetting mmz;
    public BooleanSetting nuv;
    public BooleanSetting ynd;
    public BooleanSetting fjd;
    public BooleanSetting pu;
    public BooleanSetting kk;
    public BooleanSetting wuf;
    public NumberSetting jv;
    public BooleanSetting zv;
    public NumberSetting zjv;
    public NumberSetting zfv;
    public Map<class_2338, SuspectBlock> kfs;
    public Set hfi;
    public Set dtp;
    public ExecutorService ur;

    public SuspiciousEsp() {
        super("Suspicious ESP", "Detects suspicious entities and blocks", -1, ModuleCategory.BASEFINDING);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Suspicious ESP");
        String var2 = "Suspicious ESP";
        boolean var30 = false;
        StringBuilder var61 = new StringBuilder("Detects suspicious entities and blocks");
        var10001 = false;
        var10002 = new StringBuilder("Wandering Traders");
        this.wlg = new BooleanSetting("Wandering Traders", true);
        var10001 = false;
        var10002 = new StringBuilder("Villagers");
        this.rs = new BooleanSetting("Villagers", true);
        var10001 = false;
        var10002 = new StringBuilder("Llamas");
        this.mmz = new BooleanSetting("Llamas", true);
        var10001 = false;
        var10002 = new StringBuilder("Pillagers");
        this.nuv = new BooleanSetting("Pillagers", true);
        var10001 = false;
        var10002 = new StringBuilder("Deepslate");
        this.ynd = new BooleanSetting("Deepslate", true);
        var10001 = false;
        var10002 = new StringBuilder("Rotated Deepslate");
        this.fjd = new BooleanSetting("Rotated Deepslate", true);
        var10001 = false;
        var10002 = new StringBuilder("Vines");
        this.pu = new BooleanSetting("Vines", true);
        var10001 = false;
        var10002 = new StringBuilder("Kelp");
        this.kk = new BooleanSetting("Kelp", true);
        var10001 = false;
        var10002 = new StringBuilder("Amethyst Clusters");
        this.wuf = new BooleanSetting("Amethyst Clusters", true);
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 100.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        this.zv = new BooleanSetting("Tracers", false);
        var10001 = false;
        var10002 = new StringBuilder("Deepslate Min Y");
        this.zjv = new NumberSetting("Deepslate Min Y", -64.0, 128.0, 16.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Deepslate Max Y");
        this.zfv = new NumberSetting("Deepslate Max Y", -64.0, 320.0, 128.0, 1.0);
        this.kfs = new ConcurrentHashMap<class_2338, SuspectBlock>();
        this.hfi = ConcurrentHashMap.newKeySet();
        this.dtp = ConcurrentHashMap.newKeySet();
        this.ur = Executors.newFixedThreadPool(2);
        this.zjv.visible(() -> {
            int var1 = 672993457;
            var1 = !this.ynd.ax() && !this.fjd.ax() ? 705547065 : -1568706898;
            return switch ((var1 - 917304790 + 643789969 ^ 0x32033AB9) + 1552664327 + 646277335 ^ 0x1C7F1815) {
                default -> false;
                case 1060839355 -> true;
            };
        });
        this.zfv.visible(() -> {
            int var1 = 672993457;
            var1 = !this.ynd.ax() && !this.fjd.ax() ? 705547065 : -1568706898;
            return switch ((var1 - 917304790 + 643789969 ^ 0x32033AB9) + 1552664327 + 646277335 ^ 0x1C7F1815) {
                default -> false;
                case 1060839355 -> true;
            };
        });
        this.addSettings(this.wlg, this.rs, this.mmz, this.nuv, this.ynd, this.fjd, this.pu, this.kk, this.wuf, this.jv, this.zv, this.zjv, this.zfv);
    }

    @Override
    public void onEnable() {
        int var3 = 928527992;
        var3 = this.mc.field_1724 != null && this.mc.field_1687 != null ? -1807378733 : 2087410763;
        switch ((var3 + 1761157195 + 17719749 - 603039687 ^ 0x7B36B37) + 807556834 - 842185476) {
            case -1021183615: {
                return;
            }
        }
        this.kfs.clear();
        this.hfi.clear();
        this.dtp.clear();
        Iterator var1 = WorldHelper.zo().iterator();
        block6: while (true) {
            var3 = 645228277;
            while (true) {
                switch (((var3 ^ 0x66BB3410) - 1330929330 + 1271382227 + 1629270439 ^ 0x9A6210E) + 1826605613) {
                    case -828811614: {
                        super.onEnable();
                        return;
                    }
                }
                if (var1.hasNext()) {
                    class_2818 var2 = (class_2818)var1.next();
                    this.ur.submit(() -> this.su(var2));
                    continue block6;
                }
                var3 = 1815391651;
            }
            break;
        }
    }

    @Override
    public void onDisable() {
        this.kfs.clear();
        this.hfi.clear();
        this.dtp.clear();
        super.onDisable();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.mc.field_1687 != null) {
            class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
            this.ur.submit(() -> this.su(var2));
        }
    }

    @EventHandler
    public void sdw(BlockUpdateEvent var1) {
        int var6 = 743587564;
        if (this.mc.field_1687 != null) {
            class_2338 var2 = var1.ae.method_10062();
            class_2680 var3 = var1.mj;
            class_2248 var4 = var3.method_26204();
            if (this.wuf.ax() && var4 == class_2246.field_27161) {
                this.kfs.put(var2, SuspectBlock.npv);
            } else {
                var6 = 1284336366;
                block5: while (true) {
                    switch (((var6 + 280255325 ^ 0x8B276F2 ^ 0x5C44DB45) + 401894987 ^ 0xAC2C6AA) - 923851208) {
                        default: {
                            if (this.pu.ax() && this.cm(var4)) {
                                this.kfs.put(var2, SuspectBlock.xoj);
                                return;
                            }
                            var6 = 44956057;
                            continue block5;
                        }
                        case -195542235: {
                            int var5;
                            if (this.ynd.ax() && var4 == class_2246.field_28888 && (var5 = var2.method_10264()) >= this.zjv.fzg() && var5 <= this.zfv.fzg()) {
                                this.kfs.put(var2, SuspectBlock.slo);
                                return;
                            }
                            var6 = -840860656;
                            continue block5;
                        }
                        case 507168606: {
                            this.kfs.remove(var2);
                            return;
                        }
                        case 1904498119: 
                    }
                    if (this.fjd.ax() && this.yh(var3, var2.method_10264())) {
                        this.kfs.put(var2, SuspectBlock.zdr);
                        return;
                    }
                    var6 = 1928987359;
                }
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        this.vpn(var1);
        this.zps(var1);
    }

    public void su(class_2818 var1) {
        int var19 = 444709249;
        var19 = this.mc.field_1687 != null && var1 != null ? 1355203167 : 1957345809;
        switch (var19 - 1299373738 - 2036587305 + 1409536606 - 1256612135 + 1217362244 - 693546224) {
            case -1304017385: {
                class_2826[] var2 = var1.method_12006();
                int var3 = var1.method_32891();
                int var4 = var1.method_12004().method_8326();
                int var5 = var1.method_12004().method_8328();
                class_1923 var6 = var1.method_12004();
                HashMap<class_2338, SuspectBlock> var7 = new HashMap<class_2338, SuspectBlock>();
                int var8 = 0;
                int var9 = 0;
                block23: while (true) {
                    var19 = 2082819792;
                    block24: while (true) {
                        switch ((var19 ^ 0x2EB0E6D6 ^ 0x7D853861 ^ 0x500C9917) - 1733474677 - 1789545180 ^ 0x15A04C34) {
                            case -1195423445: {
                                if (var9 < var2.length) {
                                    class_2826 var10 = var2[var9];
                                    var19 = var10 != null && !var10.method_38292() ? -443657605 : 2013689068;
                                    while (true) {
                                        switch ((var19 - 2133309195 - 231068290 ^ 0x4615C715 ^ 0x538AF844) + 408284395 + 1967001862) {
                                            case -1944333825: {
                                                ++var9;
                                                continue block23;
                                            }
                                        }
                                        int var11 = var3 + var9 << 4;
                                        block26: for (int var12 = 0; var12 < 16; ++var12) {
                                            int var13 = 0;
                                            var19 = -33130993;
                                            block27: while (true) {
                                                switch ((var19 ^ 0xE5CCA80) - 784301623 - 1929652501 + 837269978 + 694489709 ^ 0x54DD3875) {
                                                    default: {
                                                        continue block26;
                                                    }
                                                    case -46212609: {
                                                        if (var13 < 16) {
                                                            int var14 = 0;
                                                            var19 = -592065818;
                                                            block28: while (true) {
                                                                switch ((var19 + 1121856777 + 658399623 ^ 0x78B37991) - 1969571570 + 326954675 ^ 0x24415480) {
                                                                    default: {
                                                                        ++var13;
                                                                        var19 = -33130993;
                                                                        continue block27;
                                                                    }
                                                                    case -130442200: 
                                                                }
                                                                if (var14 < 16) {
                                                                    class_2680 var15 = var10.method_12254(var12, var14, var13);
                                                                    class_2248 var16 = var15.method_26204();
                                                                    class_2338 var17 = new class_2338(var4 + var12, var11 + var14, var5 + var13);
                                                                    if (this.wuf.ax() && var16 == class_2246.field_27161) {
                                                                        var7.put(var17, SuspectBlock.npv);
                                                                    }
                                                                    var19 = 2132641318;
                                                                    block29: while (true) {
                                                                        switch ((var19 - 809622234 ^ 0x6FA7DF39 ^ 0x6C75E66F) - 1526557780 + 340329445 - 309499152) {
                                                                            case -1951448863: {
                                                                                if (this.pu.ax() && this.cm(var16)) {
                                                                                    var7.put(var17, SuspectBlock.xoj);
                                                                                }
                                                                                var19 = -814796357;
                                                                                continue block29;
                                                                            }
                                                                            case -746413706: {
                                                                                if (this.fjd.ax() && this.yh(var15, var17.method_10264())) {
                                                                                    var7.put(var17, SuspectBlock.zdr);
                                                                                }
                                                                                var19 = 390455824;
                                                                                continue block29;
                                                                            }
                                                                            case -203254629: {
                                                                                int var18;
                                                                                if (this.ynd.ax() && var16 == class_2246.field_28888 && (var18 = var17.method_10264()) >= this.zjv.fzg() && var18 <= this.zfv.fzg()) {
                                                                                    var7.put(var17, SuspectBlock.slo);
                                                                                }
                                                                                var19 = 1606255229;
                                                                                continue block29;
                                                                            }
                                                                            default: {
                                                                                ++var14;
                                                                                var19 = -592065818;
                                                                                continue block28;
                                                                            }
                                                                            case 1138258488: 
                                                                        }
                                                                        if (this.kk.ax() && var16 instanceof class_2393 && (Integer)var15.method_11654((class_2769)class_4865.field_22509) == 25) {
                                                                            ++var8;
                                                                        }
                                                                        var19 = -1611252351;
                                                                    }
                                                                }
                                                                var19 = 755350061;
                                                            }
                                                        }
                                                        var19 = -124391052;
                                                        continue block27;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        var19 = 2013689068;
                                    }
                                }
                                var19 = -1097672381;
                                continue block24;
                            }
                            case -407059096: {
                                return;
                            }
                            default: {
                                this.kfs.entrySet().removeIf(var2x -> new class_1923((class_2338)var2x.getKey()).equals((Object)var6) && !var7.containsKey(var2x.getKey()));
                                this.kfs.putAll(var7);
                                if (!this.kk.ax() || var8 < 10) {
                                    var19 = 1108991420;
                                    continue block24;
                                }
                                this.hfi.add(var6);
                                break;
                            }
                            case 2055461375: {
                                this.hfi.remove(var6);
                            }
                        }
                        var19 = -954152435;
                    }
                    break;
                }
            }
        }
    }

    public boolean yh(class_2680 var1, int var2) {
        int var5 = -1862640781;
        var5 = var2 >= this.zjv.fzg() && var2 <= this.zfv.fzg() ? 870910950 : 437599570;
        block7: while (true) {
            switch (((var5 ^ 0x7A9D38AD) - 578961306 + 2071040165 ^ 0x3B73879) - 860201854 ^ 0x23D17480) {
                case -1532248203: {
                    return false;
                }
                default: {
                    if (!var1.method_28498((class_2769)class_2741.field_12496)) {
                        return false;
                    }
                    var5 = 1399977187;
                    continue block7;
                }
                case 1844770082: 
            }
            break;
        }
        class_2350.class_2351 var3 = (class_2350.class_2351)var1.method_11654((class_2769)class_2741.field_12496);
        if (var3 == class_2350.class_2351.field_11052) {
            return false;
        }
        class_2248 var4 = var1.method_26204();
        var5 = var4 != class_2246.field_28888 && var4 != class_2246.field_28892 && var4 != class_2246.field_28900 && var4 != class_2246.field_28896 && var4 != class_2246.field_28904 ? -874004688 : -1009909315;
        return switch (var5 - 1564415343 - 851388532 + 1520193220 - 1628893499 - 1666918324 + 875850248) {
            default -> true;
            case 105390378 -> false;
        };
    }

    public boolean cm(class_2248 var1) {
        int var2 = 2106992837;
        var2 = !(var1 instanceof class_2541) && !(var1 instanceof class_4777) && !(var1 instanceof class_4950) && !(var1 instanceof class_4776) && !(var1 instanceof class_4951) ? 766735916 : -195610672;
        return switch (var2 + 255562682 - 442441572 + 1653245935 ^ 0x37B2177C ^ 0x3CFAC7A5 ^ 0x5AB54094) {
            default -> false;
            case 440640600 -> true;
        };
    }

    public KryptonColor oib(SuspectBlock var1, int var2) {
        int var3 = 1991286474;
        return switch ((switch ((var1.ordinal() - 776003377 - 280792436 ^ 0x1AD1A54A) + 2069655589 - 426036186 - 887434997) {
            case 149269351 -> -466536109;
            case 149269354 -> 1745754388;
            case 149269356 -> -1918055444;
            case 149269357 -> -2108749732;
            default -> 1721613662;
        }) - 47868859 + 1066875330 - 93393818 - 647560369 - 1668964251 ^ 0x7C1A443D) {
            case -313273527 -> new KryptonColor(0, 200, 255, var2);
            case 1189047856 -> new KryptonColor(255, 0, 255, var2);
            case 1400709696 -> new KryptonColor(0, 255, 0, var2);
            case 1765552904 -> new KryptonColor(180, 0, 255, var2);
            default -> throw new MatchException(null, null);
        };
    }

    public KryptonColor zn(SusEntity var1, int var2) {
        int var3 = -537699367;
        return switch (((switch (((var1.ordinal() + 591841155 ^ 0x3825032E) - 221138464 ^ 0x1CE789F) + 223227779 - 985755766) {
            case -494416609 -> -696289149;
            case -494416607 -> -1039624009;
            case -494416606 -> -1954909951;
            case -494416605 -> 313415696;
            case -494416604 -> -1851457751;
            default -> 1880482404;
        }) + 303885588 + 106944947 ^ 0x26E6462E) + 606495055 - 1615831702 - 631693628) {
            case -1701644595 -> new KryptonColor(255, 0, 0, var2);
            case -1409468810 -> new KryptonColor(255, 0, 0, var2);
            case 591482723 -> new KryptonColor(0, 255, 0, var2);
            default -> new KryptonColor(255, 165, 0, var2);
            case 1285868674 -> throw new MatchException(null, null);
            case 1716147937 -> new KryptonColor(0, 255, 0, var2);
        };
    }

    public void vpn(WorldRenderEvent var1) {
        int var12 = -1329569739;
        var12 = this.mc.field_1687 != null && this.mc.field_1724 != null ? -1210169787 : 1815216740;
        block7: while (true) {
            switch (((var12 ^ 0x2AACF6D6) - 270037159 ^ 0x6797B794) - 1405093239 + 1267068045 ^ 0x4E26D76C) {
                default: {
                    if (this.kfs.isEmpty() && this.hfi.isEmpty()) {
                        return;
                    }
                    var12 = 124074194;
                    continue block7;
                }
                case 116510169: {
                    return;
                }
                case 1070204595: 
            }
            break;
        }
        int var2 = this.mc.field_1724.method_31477() >> 4;
        int var3 = this.mc.field_1724.method_31479() >> 4;
        int var4 = this.mc.field_1690.method_38521();
        Iterator<Map.Entry<class_2338, SuspectBlock>> var5 = this.kfs.entrySet().iterator();
        block8: while (true) {
            var12 = 67688818;
            while (true) {
                switch ((var12 ^ 0x6C6076FF ^ 0x3C8DD1FC ^ 0x1844C6) - 661536113 + 1296643193 ^ 0x449C15DB) {
                    case 156067648: {
                        if (this.kk.ax()) {
                            KryptonColor var13 = new KryptonColor(0, 255, 255, this.jv.fzg());
                            for (class_1923 var15 : this.hfi) {
                                if (Math.abs(var15.field_9181 - var2) > var4 || Math.abs(var15.field_9180 - var3) > var4) continue;
                                var1.xhi.vqo(var15.method_8326(), 63.0, var15.method_8328(), var15.method_8326() + 16, 63.0, var15.method_8328() + 16, var13, var13, EspStyle.kg, 0);
                            }
                        }
                        return;
                    }
                }
                if (var5.hasNext()) {
                    Map.Entry<class_2338, SuspectBlock> var6 = var5.next();
                    class_2338 var7 = var6.getKey();
                    int var8 = var7.method_10263() >> 4;
                    int var9 = var7.method_10260() >> 4;
                    if (Math.abs(var8 - var2) > var4 || Math.abs(var9 - var3) > var4) continue block8;
                    SuspectBlock var10 = var6.getValue();
                    KryptonColor var11 = this.oib(var10, this.jv.fzg());
                    var1.xhi.vqo(var7.method_10263(), var7.method_10264(), var7.method_10260(), (float)var7.method_10263() + 1.0f, (float)var7.method_10264() + 1.0f, (float)var7.method_10260() + 1.0f, var11, var11, EspStyle.kg, 0);
                    if (!this.zv.ax()) continue block8;
                    var1.xhi.fzs(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, (double)var7.method_10263() + 0.5, (double)var7.method_10264() + 0.5, (double)var7.method_10260() + 0.5, this.oib(var10, 255), this.oib(var10, 255));
                    continue block8;
                }
                var12 = 1996724310;
            }
            break;
        }
    }

    public void zps(WorldRenderEvent var1) {
        int var8 = 1174419603;
        var8 = this.mc.field_1687 != null && this.mc.field_1724 != null ? 1402085301 : -357318404;
        switch (((var8 ^ 0x42C5058E) + 394981097 ^ 0x38201545) + 466226311 + 1446792775 ^ 0x3FB0B7FC) {
            default: {
                this.dtp.clear();
                Iterator var2 = this.mc.field_1687.method_18112().iterator();
                block14: while (true) {
                    var8 = -509660819;
                    while (true) {
                        switch ((var8 ^ 0x6B4B5BA8 ^ 0x4279FFAA) - 1412746179 - 2612784 - 1199178033 - 1318820828) {
                            default: {
                                return;
                            }
                            case -566538641: 
                        }
                        if (var2.hasNext()) {
                            class_1297 var3 = (class_1297)var2.next();
                            SusEntity var4 = null;
                            if (this.wlg.ax() && var3 instanceof class_3989) {
                                var4 = SusEntity.brw;
                            } else {
                                var8 = 1878807599;
                                block16: while (true) {
                                    switch (var8 - 1531966069 + 2033663940 + 140935267 - 912469150 + 799275336 + 487894257) {
                                        default: {
                                            if (this.rs.ax() && var3 instanceof class_1646) {
                                                var4 = SusEntity.mmf;
                                                break block16;
                                            }
                                            var8 = -1614298765;
                                            continue block16;
                                        }
                                        case -888878672: {
                                            if (this.mmz.ax() && var3 instanceof class_1501) {
                                                var4 = SusEntity.xz;
                                                break block16;
                                            }
                                            var8 = 1039540113;
                                            continue block16;
                                        }
                                        case -596965184: {
                                            if (this.rs.ax() && var3 instanceof class_1641) {
                                                var4 = SusEntity.sb;
                                                break block16;
                                            }
                                            var8 = -1906212253;
                                            continue block16;
                                        }
                                        case 2056873694: {
                                            if (!this.nuv.ax() || !(var3 instanceof class_1604)) break block16;
                                            var4 = SusEntity.lks;
                                            break block16;
                                        }
                                    }
                                    break;
                                }
                            }
                            var8 = 2091285548;
                            while (true) {
                                switch (var8 - 1871913018 + 1798512075 - 1545532987 + 110993772 - 8445310 ^ 0x59BE729C) {
                                    case -77746630: {
                                        continue block14;
                                    }
                                }
                                if (var4 != null) {
                                    this.dtp.add(var3.method_5628());
                                    class_238 var5 = var3.method_5829();
                                    KryptonColor var6 = this.zn(var4, this.jv.fzg());
                                    var1.xhi.vqo(var5.field_1323, var5.field_1322, var5.field_1321, var5.field_1320, var5.field_1325, var5.field_1324, var6, var6, EspStyle.kg, 0);
                                    if (this.zv.ax()) {
                                        class_243 var7 = var3.method_73189().method_1031(0.0, (double)(var3.method_17682() / 2.0f), 0.0);
                                        var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, var7.field_1352, var7.field_1351, var7.field_1350, this.zn(var4, 255));
                                    }
                                }
                                var8 = -45739678;
                            }
                        }
                        var8 = -1236203545;
                    }
                    break;
                }
            }
            case 1435978768: 
        }
    }
}

