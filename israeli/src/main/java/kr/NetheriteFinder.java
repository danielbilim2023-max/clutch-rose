/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2350
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_2791
 *  net.minecraft.class_2806
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_2902$class_2903
 *  net.minecraft.class_2919
 *  net.minecraft.class_2919$class_6675
 *  net.minecraft.class_3532
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_5321
 *  net.minecraft.class_5819
 *  net.minecraft.class_638
 *  net.minecraft.class_7833
 *  org.joml.Quaternionfc
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import kr.BlockUpdateEvent;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.OreFeature;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2791;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2902;
import net.minecraft.class_2919;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_7833;
import org.joml.Quaternionfc;

public class NetheriteFinder
extends Module {
    public static KryptonColor eyz = new KryptonColor(130, 98, 83);
    public NumberSetting jv;
    public NumberSetting nr;
    public Map<Long, Map<OreFeature, Set<class_243>>> wa;
    public Map ll;

    public NetheriteFinder() {
        super("Netherite Finder", "Finds netherites", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Netherite Finder");
        String var2 = "Netherite Finder";
        boolean var8 = false;
        StringBuilder var17 = new StringBuilder("Finds netherites");
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 125.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Range");
        this.nr = new NumberSetting("Range", 1.0, 10.0, 5.0, 1.0);
        this.wa = new ConcurrentHashMap<Long, Map<OreFeature, Set<class_243>>>();
        this.addSettings(this.jv, this.nr);
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int var8 = -1944542406;
        var8 = this.mc.field_1724 != null && this.ll != null ? 866648603 : -1205086620;
        switch ((var8 + 649383694 + 1799231951 ^ 0x28C118F) + 1960421471 - 1506365493 ^ 0x69A0AE48) {
            case -1954021911: {
                class_4184 var2 = this.mc.field_1773.method_19418();
                if (var2 != null) {
                    class_4587 var3 = var1.vtg;
                    var3.method_22903();
                    class_243 var4 = var2.method_71156();
                    var3.method_22907((Quaternionfc)class_7833.field_40714.rotationDegrees(var2.method_19329()));
                    var3.method_22907((Quaternionfc)class_7833.field_40716.rotationDegrees(var2.method_19330() + 180.0f));
                    var3.method_22904(-var4.field_1352, -var4.field_1351, -var4.field_1350);
                }
                int var9 = this.mc.field_1724.method_31476().field_9181;
                int var10 = this.mc.field_1724.method_31476().field_9180;
                int var5 = this.nr.fzg();
                int var6 = 0;
                block11: while (true) {
                    var8 = -1695748363;
                    block12: while (true) {
                        switch ((var8 - 2096366603 - 1475341670 ^ 0x3FAEB3C3) - 1716400843 - 1664726522 - 1967718045) {
                            default: {
                                if (var6 <= var5) {
                                    int var7 = -var6 + var9;
                                    block13: while (true) {
                                        var8 = 54317552;
                                        block14: while (true) {
                                            switch ((var8 - 380731619 - 1024364828 ^ 0x42B65713 ^ 0x1D540AFD) - 1173392560 - 1719006572) {
                                                case -1761067792: {
                                                    if (var7 >= var6 + var9) {
                                                        var8 = -447367994;
                                                        continue block14;
                                                    }
                                                    this.ir(var7, var10 - var6 + var5 + 1, var1);
                                                    ++var7;
                                                    break;
                                                }
                                                default: {
                                                    var7 = -var6 + 1 + var9;
                                                    break;
                                                }
                                                case 571571469: {
                                                    ++var6;
                                                    continue block11;
                                                }
                                                case 1144545283: {
                                                    if (var7 <= var6 + var9) {
                                                        this.ir(var7, var10 + var6 - var5, var1);
                                                        ++var7;
                                                        continue block13;
                                                    }
                                                    var8 = -1980340948;
                                                    continue block14;
                                                }
                                            }
                                            var8 = 1884091617;
                                        }
                                        break;
                                    }
                                }
                                var8 = 1487130433;
                                continue block12;
                            }
                            case 2101380785: 
                        }
                        break;
                    }
                    break;
                }
                class_4587 var11 = var1.vtg;
                var11.method_22909();
                return;
            }
        }
    }

    public void ir(int var1, int var2, WorldRenderEvent var3) {
        int var11 = 607620517;
        long var4 = class_1923.method_8331((int)var1, (int)var2);
        if (this.wa.containsKey(var4)) {
            Map<OreFeature, Set<class_243>> var6 = this.wa.get(var4);
            for (Map.Entry<OreFeature, Set<class_243>> var8 : var6.entrySet()) {
                if (var8.getKey().kfp.lil() != eyz.lil()) continue;
                Iterator<class_243> var9 = var8.getValue().iterator();
                block4: while (true) {
                    var11 = -445083982;
                    block5: while (true) {
                        switch (var11 - 378789890 - 1555685719 + 1910366009 + 1406837147 - 47508969 + 1451981739) {
                            case -1952850961: {
                                if (var9.hasNext()) {
                                    class_243 var10 = var9.next();
                                    var3.xhi.vqo(var10.field_1352, var10.field_1351, var10.field_1350, var10.field_1352 + 1.0, var10.field_1351 + 1.0, var10.field_1350 + 1.0, this.hmpt(this.jv.fzg()), this.hmpt(this.jv.fzg()), EspStyle.kg, 0);
                                    continue block4;
                                }
                                var11 = -1435187952;
                                continue block5;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
    }

    public void vku() {
        this.wa.clear();
        if (this.mc.field_1687 != null) {
            this.ll = OreFeature.buz();
            this.tk();
        }
    }

    public KryptonColor hmpt(int var1) {
        return new KryptonColor(191, 64, 191, var1);
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.ll == null && this.mc.field_1687 != null) {
            this.ll = OreFeature.buz();
        }
        class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        this.rqb((class_2791)var2);
    }

    @EventHandler
    public void sdw(BlockUpdateEvent var1) {
        long var2;
        if (var1.mj.method_26204().equals(class_2246.field_10124) && this.wa.containsKey(var2 = class_1923.method_37232((class_2338)var1.ae))) {
            class_243 var4 = class_243.method_24954((class_2382)var1.ae);
            for (Set<class_243> var6 : this.wa.get(var2).values()) {
                var6.remove(var4);
            }
        }
    }

    public void tk() {
        int var3 = 930038270;
        if (this.mc.field_1724 != null) {
            Iterator var1 = WorldHelper.zo().iterator();
            block3: while (true) {
                var3 = 1862532258;
                while (true) {
                    switch ((var3 + 1539399835 - 478119209 + 1913960322 ^ 0x3F4CAB1E) + 489274581 ^ 0x12592C91) {
                        case 214956163: {
                            return;
                        }
                    }
                    if (var1.hasNext()) {
                        class_2818 var2 = (class_2818)var1.next();
                        this.rqb((class_2791)var2);
                        continue block3;
                    }
                    var3 = -1932842705;
                }
                break;
            }
        }
    }

    public void rqb(class_2791 var1) {
        int var24 = -320202358;
        if (this.ll != null) {
            class_1923 var2 = var1.method_12004();
            long var3 = var2.method_8324();
            class_638 var5 = this.mc.field_1687;
            var24 = !this.wa.containsKey(var3) && var5 != null ? 149771374 : -2033738075;
            switch (((var24 ^ 0x1013D9FA) - 694011892 - 1319987370 ^ 0x7214BCE3) - 1337254848 - 280172780) {
                default: {
                    return;
                }
                case 1920983913: 
            }
            HashSet var6 = new HashSet();
            class_1923.method_19280((class_1923)var2, (int)1).forEach(var2x -> {
                int var8x = 234269288;
                class_2791 var3x = var5.method_8402(var2x.field_9181, var2x.field_9180, class_2806.field_12794, false);
                if (var3x != null) {
                    class_2826[] var4 = var3x.method_12006();
                    int var5x = var4.length;
                    int var6x = 0;
                    block3: while (true) {
                        var8x = -534636694;
                        block4: while (true) {
                            switch (((var8x ^ 0x7C1730D0) + 894369913 ^ 0x24909BB1) - 997972464 + 1354023895 - 640179808) {
                                case -467321079: {
                                    if (var6x < var5x) {
                                        class_2826 var7x = var4[var6x];
                                        var7x.method_38294().method_39793(var1xx -> var6.add((class_5321)var1xx.method_40230().get()));
                                        ++var6x;
                                        continue block3;
                                    }
                                    var8x = -1906697404;
                                    continue block4;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    return;
                }
            });
            Set var7 = var6.stream().flatMap(var1x -> this.vh((class_5321)var1x).stream()).collect(Collectors.toSet());
            int var8 = var2.field_9181 << 4;
            int var9 = var2.field_9180 << 4;
            class_2919 var10 = new class_2919(class_2919.class_6675.field_35143.method_39006(0L));
            long var11 = var10.method_12661(6608149111735331168L, var8, var9);
            HashMap var13 = new HashMap();
            Iterator var14 = var7.iterator();
            block14: while (true) {
                var24 = 193655585;
                block15: while (true) {
                    switch ((var24 + 367791886 ^ 0x75455D76) - 582758349 - 848913083 - 1880567090 + 879946947) {
                        default: {
                            if (var14.hasNext()) {
                                OreFeature var15 = (OreFeature)var14.next();
                                HashSet var16 = new HashSet();
                                var10.method_12664(var11, var15.dy, var15.tuj);
                                int var17 = var15.emg.method_35008((class_5819)var10);
                                int var18 = 0;
                                while (true) {
                                    var24 = 1311837234;
                                    block17: while (true) {
                                        switch ((var24 ^ 0x764C9109) + 2117577991 + 1799057063 + 404967144 + 1155307926 + 1234768161) {
                                            case -930499960: {
                                                if (var18 < var17) {
                                                    if (var15.mwl != 1.0f && var10.method_43057() >= 1.0f / var15.mwl) break block17;
                                                    var24 = 535236533;
                                                    continue block17;
                                                }
                                                var24 = 460694221;
                                                continue block17;
                                            }
                                            case -105401335: {
                                                int var19 = var10.method_43048(16) + var8;
                                                int var20 = var10.method_43048(16) + var9;
                                                int var21 = var15.oug.method_35391((class_5819)var10, var15.feb);
                                                class_2338 var22 = new class_2338(var19, var21, var20);
                                                class_5321 var23 = (class_5321)var1.method_16359(var19, var21, var20).method_40230().get();
                                                if (!this.vh(var23).contains(var15)) break block17;
                                                var24 = 2009532326;
                                                block18: while (true) {
                                                    switch (((var24 ^ 0x5425B287) - 1931979641 + 834835126 - 80220786 ^ 0x7E7A06CE) + 1552672787) {
                                                        case 5994293: {
                                                            if (var15.oou) {
                                                                var16.addAll(this.ky(var5, var10, var22, var15.xbn));
                                                                break block17;
                                                            }
                                                            var24 = -2134875476;
                                                            continue block18;
                                                        }
                                                    }
                                                    break;
                                                }
                                                var16.addAll(this.uf(var5, var10, var22, var15.xbn, var15.rkj));
                                                break block17;
                                            }
                                            default: {
                                                if (!var16.isEmpty()) {
                                                    var13.put(var15, var16);
                                                }
                                                var24 = 157899832;
                                                continue block17;
                                            }
                                            case 254927486: {
                                                continue block14;
                                            }
                                        }
                                        break;
                                    }
                                    ++var18;
                                }
                            }
                            var24 = -541781268;
                            continue block15;
                        }
                        case -269833835: 
                    }
                    break;
                }
                break;
            }
            this.wa.put(var3, var13);
            return;
        }
    }

    public List vh(class_5321 var1) {
        int var2 = 872606352;
        if (this.ll == null) {
            this.ll = OreFeature.buz();
        }
        var2 = 1563759411;
        while (true) {
            switch (var2 - 1608452656 + 1647529770 + 2105838002 - 941592004 ^ 0x20ECE118 ^ 0x6F8FBD10) {
                default: {
                    return (List)this.ll.values().stream().findAny().get();
                }
                case -343078893: 
            }
            if (this.ll.containsKey(var1)) {
                return (List)this.ll.get(var1);
            }
            var2 = 1648087528;
        }
    }

    public ArrayList uf(class_638 var1, class_2919 var2, class_2338 var3, int var4, float var5) {
        int var28 = 1336769734;
        float var6 = var2.method_43057() * (float)Math.PI;
        float var7 = (float)var4 / 8.0f;
        int var8 = class_3532.method_15386((float)(((float)var4 / 16.0f * 2.0f + 1.0f) / 2.0f));
        double var9 = (double)var3.method_10263() + Math.sin(var6) * (double)var7;
        double var11 = (double)var3.method_10263() - Math.sin(var6) * (double)var7;
        double var13 = (double)var3.method_10260() + Math.cos(var6) * (double)var7;
        double var15 = (double)var3.method_10260() - Math.cos(var6) * (double)var7;
        double var17 = var3.method_10264() + var2.method_43048(3) - 2;
        double var19 = var3.method_10264() + var2.method_43048(3) - 2;
        int var21 = var3.method_10263() - class_3532.method_15386((float)var7) - var8;
        int var22 = var3.method_10264() - 2 - var8;
        int var23 = var3.method_10260() - class_3532.method_15386((float)var7) - var8;
        int var24 = 2 * (class_3532.method_15386((float)var7) + var8);
        int var25 = 2 * (2 + var8);
        int var26 = var21;
        block7: while (true) {
            var28 = -2032796958;
            block8: while (true) {
                switch (((var28 ^ 0x673E0B72) + 1447635362 ^ 0xC253044 ^ 0x756816C5) + 1997534672 - 867173327) {
                    case -2066206796: {
                        if (var26 <= var21 + var24) {
                            int var27 = var23;
                            while (true) {
                                var28 = 981143969;
                                block10: while (true) {
                                    switch (((var28 ^ 0x42BCD3F3 ^ 0x57F16493) + 1429802233 ^ 0x7DA5E643) + 2017423818 ^ 0x3AA02940) {
                                        case -878530936: {
                                            ++var26;
                                            continue block7;
                                        }
                                        case 1219096195: {
                                            if (var27 <= var23 + var24) {
                                                if (var22 <= var1.method_8624(class_2902.class_2903.field_13197, var26, var27)) {
                                                    return this.kfg(var1, var2, var4, var9, var11, var13, var15, var17, var19, var21, var22, var23, var24, var25, var5);
                                                }
                                                var28 = 652542477;
                                                continue block10;
                                            }
                                            var28 = -1520414300;
                                            continue block10;
                                        }
                                    }
                                    break;
                                }
                                ++var27;
                            }
                        }
                        var28 = -1619168061;
                        continue block8;
                    }
                }
                break;
            }
            break;
        }
        return new ArrayList();
    }

    public ArrayList kfg(class_638 var1, class_2919 var2, int var3, double var4, double var6, double var8, double var10, double var12, double var14, int var16, int var17, int var18, int var19, int var20, float var21) {
        int var59 = 1979269108;
        BitSet var22 = new BitSet(var19 * var20 * var19);
        class_2338.class_2339 var23 = new class_2338.class_2339();
        double[] var24 = new double[var3 * 4];
        ArrayList<class_243> var25 = new ArrayList<class_243>();
        int var26 = 0;
        block11: while (true) {
            var59 = 1161719990;
            block12: while (true) {
                block26: {
                    switch ((var59 - 1287531785 ^ 0x31DDFE99) - 588877280 + 2056552322 + 1161301374 + 973300939) {
                        case -1609293537: {
                            if (var26 < var3) {
                                float var65 = (float)var26 / (float)var3;
                                double var60 = class_3532.method_16436((double)var65, (double)var4, (double)var6);
                                double var61 = class_3532.method_16436((double)var65, (double)var12, (double)var14);
                                double var62 = class_3532.method_16436((double)var65, (double)var8, (double)var10);
                                double var63 = var2.method_43058() * (double)var3 / 16.0;
                                double var36 = ((double)(class_3532.method_15374((double)(Math.PI * (double)var65)) + 1.0f) * var63 + 1.0) / 2.0;
                                var24[var26 * 4] = var60;
                                var24[var26 * 4 + 1] = var61;
                                var24[var26 * 4 + 2] = var62;
                                var24[var26 * 4 + 3] = var36;
                                ++var26;
                                continue block11;
                            }
                            var59 = -1189605184;
                            continue block12;
                        }
                        case -1509480864: {
                            return var25;
                        }
                        case 459631862: {
                            var26 = 0;
                            break;
                        }
                        case 672608935: {
                            ++var26;
                            break block26;
                        }
                        case 876249369: {
                            var26 = 0;
                            break block26;
                        }
                        case 1160079148: {
                            if (var26 >= var3) {
                                var59 = 1263233525;
                                continue block12;
                            }
                            double var64 = var24[var26 * 4 + 3];
                            if (!(var64 < 0.0)) {
                                double var37 = var24[var26 * 4];
                                double var39 = var24[var26 * 4 + 1];
                                double var41 = var24[var26 * 4 + 2];
                                int var43 = Math.max(class_3532.method_15357((double)(var37 - var64)), var16);
                                int var44 = Math.max(class_3532.method_15357((double)(var39 - var64)), var17);
                                int var45 = Math.max(class_3532.method_15357((double)(var41 - var64)), var18);
                                int var46 = Math.max(class_3532.method_15357((double)(var37 + var64)), var43);
                                int var47 = Math.max(class_3532.method_15357((double)(var39 + var64)), var44);
                                int var48 = Math.max(class_3532.method_15357((double)(var41 + var64)), var45);
                                for (int var49 = var43; var49 <= var46; ++var49) {
                                    double var50 = ((double)var49 + 0.5 - var37) / var64;
                                    if (!(var50 * var50 < 1.0)) continue;
                                    for (int var52 = var44; var52 <= var47; ++var52) {
                                        double var53 = ((double)var52 + 0.5 - var39) / var64;
                                        if (!(var50 * var50 + var53 * var53 < 1.0)) continue;
                                        for (int var55 = var45; var55 <= var48; ++var55) {
                                            int var58;
                                            double var56 = ((double)var55 + 0.5 - var41) / var64;
                                            if (!(var50 * var50 + var53 * var53 + var56 * var56 < 1.0) || var22.get(var58 = var49 - var16 + (var52 - var17) * var19 + (var55 - var18) * var19 * var20)) continue;
                                            var22.set(var58);
                                            var23.method_10103(var49, var52, var55);
                                            if (var52 < -64 || var52 >= 320 || !var1.method_8320((class_2338)var23).method_26225() || !this.yjp(var1, (class_2338)var23, var21, var2)) continue;
                                            var25.add(new class_243((double)var49, (double)var52, (double)var55));
                                        }
                                    }
                                }
                            }
                            ++var26;
                            break;
                        }
                        default: {
                            if (var26 >= var3 - 1) {
                                var59 = -1036966757;
                                continue block12;
                            }
                            if (!(var24[var26 * 4 + 3] <= 0.0)) {
                                int var35 = var26 + 1;
                                block16: while (true) {
                                    var59 = -2061030624;
                                    block17: while (true) {
                                        switch ((var59 ^ 0x7FA62730) + 414394082 + 1006065833 + 663333090 + 525480837 - 1974339763) {
                                            case 542728015: {
                                                double var31;
                                                double var29;
                                                double var27;
                                                double var33;
                                                if (var35 >= var3) break block16;
                                                if (!(var24[var35 * 4 + 3] <= 0.0) && (var33 = var24[var26 * 4 + 3] - var24[var35 * 4 + 3]) * var33 > (var27 = var24[var26 * 4] - var24[var35 * 4]) * var27 + (var29 = var24[var26 * 4 + 1] - var24[var35 * 4 + 1]) * var29 + (var31 = var24[var26 * 4 + 2] - var24[var35 * 4 + 2]) * var31) {
                                                    if (var33 > 0.0) {
                                                        var24[var35 * 4 + 3] = -1.0;
                                                    } else {
                                                        var24[var26 * 4 + 3] = -1.0;
                                                    }
                                                }
                                                var59 = 1661540266;
                                                continue block17;
                                            }
                                            default: {
                                                ++var35;
                                                continue block16;
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                            }
                            var59 = -1384424146;
                            continue block12;
                        }
                    }
                    var59 = -1401869599;
                    continue;
                }
                var59 = -322933352;
            }
            break;
        }
    }

    public boolean yjp(class_638 var1, class_2338 var2, float var3, class_2919 var4) {
        int var9 = 1696912206;
        var9 = !(var3 == 0.0f || var3 != 1.0f && var4.method_43057() >= var3) ? 1703807909 : 1958299046;
        switch ((var9 + 1674078574 ^ 0x78E659AD) + 40616180 - 773087213 + 468099593 + 552298537) {
            default: {
                return true;
            }
            case -1025927177: 
        }
        class_2350[] var5 = class_2350.values();
        int var6 = var5.length;
        int var7 = 0;
        block6: while (true) {
            var9 = -95202153;
            block7: while (true) {
                switch (var9 - 67965944 - 2099284942 - 1340061783 - 1249029664 ^ 0x2218EE61 ^ 0x3DA5CBFF) {
                    default: {
                        if (var7 < var6) {
                            class_2350 var8 = var5[var7];
                            if (!var1.method_8320(var2.method_10081(var8.method_62675())).method_26225() && var3 != 1.0f) {
                                return false;
                            }
                            ++var7;
                            continue block6;
                        }
                        var9 = 909816617;
                        continue block7;
                    }
                    case 84380018: 
                }
                break;
            }
            break;
        }
        return true;
    }

    public ArrayList ky(class_638 var1, class_2919 var2, class_2338 var3, int var4) {
        int var11 = 1776581473;
        ArrayList<class_243> var5 = new ArrayList<class_243>();
        int var6 = var2.method_43048(var4 + 1);
        int var7 = 0;
        block3: while (true) {
            var11 = -1446780537;
            while (true) {
                switch (((var11 ^ 0x1E38015B) + 643405660 ^ 0x78BC6C45 ^ 0x6ADADA23) + 1552026470 + 1456953383) {
                    case -278091678: {
                        return var5;
                    }
                }
                if (var7 < var6) {
                    int var10;
                    int var9;
                    var4 = Math.min(var7, 7);
                    int var8 = this.fuf(var2, var4) + var3.method_10263();
                    if (var1.method_8320(new class_2338(var8, var9 = this.fuf(var2, var4) + var3.method_10264(), var10 = this.fuf(var2, var4) + var3.method_10260())).method_26225() && this.yjp(var1, new class_2338(var8, var9, var10), 1.0f, var2)) {
                        var5.add(new class_243((double)var8, (double)var9, (double)var10));
                    }
                    ++var7;
                    continue block3;
                }
                var11 = 371481100;
            }
            break;
        }
    }

    public int fuf(class_2919 var1, int var2) {
        return Math.round((var1.method_43057() - var1.method_43057()) * (float)var2);
    }

    public static native void guard();

    static {
        Loader.init(NetheriteFinder.class);
    }
}

