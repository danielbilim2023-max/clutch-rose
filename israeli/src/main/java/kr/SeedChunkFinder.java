/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2818
 *  net.minecraft.class_5819
 *  net.minecraft.class_6574
 *  net.minecraft.class_6677
 */
package kr;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.Notifications;
import kr.SeedBlockCache;
import kr.StringSetting;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2818;
import net.minecraft.class_5819;
import net.minecraft.class_6574;
import net.minecraft.class_6677;

public class SeedChunkFinder
extends Module {
    public double[] do_;
    public StringSetting xee;
    public class_6574 tr;
    public ExecutorService hmv;
    public HashSet snf;

    public SeedChunkFinder() {
        super("Seed Chunk Finder", "Finds suspicious chunks using configurable server seed", -1, ModuleCategory.BASEFINDING);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Seed Chunk Finder");
        String var2 = "Seed Chunk Finder";
        boolean var6 = false;
        StringBuilder var14 = new StringBuilder("Finds suspicious chunks using configurable server seed");
        var10001 = false;
        var10002 = new StringBuilder("Server Seed");
        this.xee = new StringSetting("Server Seed", "");
        this.do_ = new double[]{1.0, 0.875, 0.75, 0.625, 0.5, 0.375, 0.25, 0.125};
        this.addSettings(this.xee);
    }

    @Override
    public void onEnable() {
        long var1;
        int var4 = 696410269;
        try {
            var1 = Long.parseLong(this.xee.kk());
        }
        catch (NumberFormatException var5) {
            this.setEnabled(false);
            return;
        }
        var4 = 1067581009;
        block6: while (true) {
            switch (var4 - 780315246 + 1539758760 - 1601679140 - 2106028782 - 1170175708 - 1206659747) {
                default: {
                    var4 = -1170313358;
                    continue block6;
                }
                case 1824536964: {
                    super.onEnable();
                    return;
                }
                case 2094521371: 
            }
            this.hmv = Executors.newSingleThreadExecutor();
            class_6574 var10001 = new class_6677(var1).method_38421();
            StringBuilder var10003 = new StringBuilder("\u0209\u020d\u0218\u0201\u0203\u0214\u0205\u0210\u0212\u01dc\u0202\u0201\u0201\u0216\u0213\u020a\u0205\u0212\u0201");
            for (int var10002 = 0; var10002 < 19; ++var10002) {
                char var9 = var10003.charAt(var10002);
                char var10 = (char)((((var9 & '\u0000') >> 16 | var9 << 0) - 49 ^ 0x87) - 39 - 203);
                var10003.setCharAt(var10002, (char)((((var9 & '\u0000') >> 16 | var9 << 0) - 49 ^ 0x87) - 39 - 203));
            }
            this.tr = var10001.method_38995(var10003.toString()).method_38421();
            this.snf = new HashSet();
            if (this.mc.field_1724 != null && this.mc.field_1687 != null) {
                this.nox();
            }
            var4 = -1440297765;
        }
    }

    @Override
    public void onDisable() {
        if (this.hmv != null && !this.hmv.isShutdown()) {
            this.hmv.shutdownNow();
        }
        super.onDisable();
    }

    @EventHandler
    public void aw(GameJoinEvent var1) {
        this.snf.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        this.su(var2);
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int var13 = -323731275;
        Iterator var2 = this.snf.iterator();
        block3: while (true) {
            var13 = 531401324;
            while (true) {
                switch ((var13 ^ 0x5657E4BB ^ 0x115C50C4) + 1916040250 - 1066482680 + 633799606 - 2115034225) {
                    case -714739564: {
                        return;
                    }
                }
                if (var2.hasNext()) {
                    class_1923 var3 = (class_1923)var2.next();
                    if (!this.mc.field_1687.method_8393(var3.field_9181, var3.field_9180)) {
                        var2.remove();
                        continue block3;
                    }
                    double var4 = var3.method_8326();
                    double var6 = var3.method_8328();
                    double var8 = var4 + 16.0;
                    double var10 = var6 + 16.0;
                    KryptonColor var12 = new KryptonColor(0, 255, 0, 100);
                    var1.xhi.vqo(var4, 63.0, var6, var8, 63.1f, var10, var12, var12, EspStyle.kg, 0);
                    continue block3;
                }
                var13 = -1140382350;
            }
            break;
        }
    }

    public void nox() {
        int var3 = 1719782327;
        Iterator var1 = WorldHelper.zo().iterator();
        block3: while (true) {
            var3 = 1840793572;
            block4: while (true) {
                switch ((var3 ^ 0x1AC044D5) + 1731703898 - 114234276 + 1471429261 ^ 0xF8F043F ^ 0x25DA7330) {
                    case 96577915: {
                        if (var1.hasNext()) {
                            class_2818 var2 = (class_2818)var1.next();
                            this.su(var2);
                            continue block3;
                        }
                        var3 = -1487767104;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    public void su(class_2818 var1) {
        this.hmv.submit(() -> this.lambda$su$0(var1));
    }

    public boolean dv(int var1, int var2, int var3) {
        int var7 = 1582999938;
        if (var2 >= 8) {
            return false;
        }
        var7 = -2024666517;
        block3: while (true) {
            switch ((var7 ^ 0x544D8313) - 1743227779 + 583359486 - 605789142 - 1983288538 + 747462531) {
                case 540575942: {
                    if (var2 <= 0) {
                        return true;
                    }
                    var7 = 1080670922;
                    continue block3;
                }
            }
            break;
        }
        double var4 = this.do_[var2];
        class_5819 var6 = this.tr.method_38418(var1, var2, var3);
        return (double)var6.method_43057() < var4;
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ void lambda$su$0(class_2818 var1) {
        var12 = 1092259371;
        var2 = var1.method_12004();
        var3 = var2.method_8326();
        var4 = var2.method_8328();
        var5 = new SeedBlockCache();
        var6 = var3;
        block19: while (true) {
            var12 = 873008957;
            while (true) {
                block30: {
                    switch (((var12 ^ 1524926685 ^ 1332861344) + 1022162506 ^ 1643186309) - 1718008595 - 2059249314) {
                        case -1634917515: {
                            return;
                        }
                    }
                    if (var6 >= var3 + 16) break block30;
                    var7 = var4;
                    block21: while (true) {
                        var12 = -599150592;
                        while (true) {
                            block31: {
                                switch (((var12 ^ 924595119) + 1371633020 - 704879837 ^ 1044946732) + 528825409 + 795682865) {
                                    default: {
                                        ++var6;
                                        continue block19;
                                    }
                                    case 2085496788: 
                                }
                                if (var7 >= var4 + 16) break block31;
                                var8 = 1;
                                block23: while (true) {
                                    var12 = 1911327052;
                                    while (true) {
                                        block32: {
                                            switch (((var12 + 368561518 ^ 1325172840) - 759535179 ^ 400125044) - 195689042 - 2145514116) {
                                                default: {
                                                    ++var7;
                                                    continue block21;
                                                }
                                                case 8271901: 
                                            }
                                            if (var8 >= 7) break block32;
                                            var9 = var5.uks(var6, var8, var7).method_26204();
                                            var12 = this.dv(var6, var8, var7) == false && var9 == class_2246.field_28888 ? -860161106 : 121239754;
                                            block25: while (true) {
                                                switch (((var12 - 646411226 - 951359196 ^ 250701093) - 592068604 ^ 824984707) + 524911885) {
                                                    case -1867344273: {
                                                        if (!this.snf.add(var2)) ** GOTO lbl89
                                                        var10001 = new StringBuilder("\uc085\u1088\ue088\u7088\u4088\uf085\u2088\u7088\ud087\ue087\ub088");
                                                        for (var10000 = 0; var10000 < 11; ++var10000) {
                                                            var23 = var10001.charAt(var10000);
                                                            var10004 = (var23 & 32768) >> 15;
                                                            var24 = ((var23 & 32768) >> 15 | var23 << 1) - 251;
                                                            var33 = (((var23 & 32768) >> 15 | var23 << 1) - 251 & 57344) >> 13;
                                                            var23 = (char)((((var10004 | var23 << 1) - 251 & 57344) >> 13 | ((var23 & 32768) >> 15 | var23 << 1) - 251 << 3) - 24 - 41);
                                                            var10001.setCharAt(var10000, (char)((var33 | var24 << 3) - 24 - 41));
                                                        }
                                                        var20 = var10001.toString();
                                                        var11 = var4;
                                                        var10 = var3;
                                                        var10001 = new StringBuilder();
                                                        var27 = 0;
                                                        var30 = new StringBuilder("\u0117\u01d3\u01e7");
                                                        block27: while (true) {
                                                            var12 = -731932463;
                                                            while (true) {
                                                                switch (var12 - 1150348043 - 325142932 - 1402769824 - 2005119361 - 1784665383 - 1105984316) {
                                                                    default: {
                                                                        var28 = var30;
                                                                        if (var27 < 3) {
                                                                            var37 = var30.charAt(var27);
                                                                            var10006 = (var37 & 49152) >> 14;
                                                                            var38 = ((var37 & 49152) >> 14 | var37 << 2) - 66 + 86;
                                                                            var42 = (((var37 & 49152) >> 14 | var37 << 2) - 66 + 86 & 65528) >> 3;
                                                                            var37 = (char)((((var10006 | var37 << 2) - 66 + 86 & 65528) >> 3 | ((var37 & 49152) >> 14 | var37 << 2) - 66 + 86 << 13) ^ 214);
                                                                            var30.setCharAt(var27, (char)((var42 | var38 << 13) ^ 214));
                                                                            ++var27;
                                                                            continue block27;
                                                                        }
                                                                        var12 = 1253808470;
                                                                        break;
                                                                    }
                                                                    case 1281448228: {
                                                                        var28 = var30;
                                                                        if (var27 >= 4) ** GOTO lbl78
                                                                        var30.setCharAt(var27, (char)(var30.charAt(var27) - 75 - 149 - 97 + 115 + 16));
                                                                        ++var27;
                                                                        ** GOTO lbl87
lbl78:
                                                                        // 1 sources

                                                                        var12 = 1122934547;
                                                                    }
                                                                }
                                                                switch (var12 - 501620157 - 1535205994 + 652868533 - 1183489547 + 479127050 ^ 847288944) {
                                                                    case -185206576: {
                                                                        Notifications.lyi(var20, var10001.append(var28.toString()).append(var11).toString());
                                                                        break block27;
                                                                    }
                                                                    default: {
                                                                        var10001 = var10001.append(var28.toString()).append(var10);
                                                                        var27 = 0;
                                                                        var30 = new StringBuilder("\u00de\u0118\u00f8\u00de");
                                                                    }
                                                                }
lbl87:
                                                                // 2 sources

                                                                var12 = 465543495;
                                                            }
                                                            break;
                                                        }
lbl89:
                                                        // 2 sources

                                                        var12 = -1874954629;
                                                        continue block25;
                                                    }
                                                    case -734554941: {
                                                        ++var8;
                                                        continue block23;
                                                    }
                                                }
                                                break;
                                            }
                                            return;
                                        }
                                        var12 = 182556595;
                                    }
                                    break;
                                }
                            }
                            var12 = -967125143;
                        }
                        break;
                    }
                }
                var12 = -188299752;
            }
            break;
        }
    }
}

