/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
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
 *  net.minecraft.class_5321
 *  net.minecraft.class_5819
 *  net.minecraft.class_638
 */
package kr;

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
import kr.BlockEntry;
import kr.BlockEntrySetSetting;
import kr.BlockUpdateEvent;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.OreFeature;
import kr.RenderState;
import kr.StringSetting;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1923;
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
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_638;

public class OreSim
extends Module {
    public Map<Long, Map<OreFeature, Set<class_243>>> wa;
    public StringSetting xee;
    public NumberSetting hv;
    public BooleanSetting wy;
    public BooleanSetting rq;
    public BooleanSetting zv;
    public BlockEntrySetSetting tv;
    public long tac;
    public Map ll;

    public OreSim() {
        super("Ore Sim", "Find ores using server seed", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Ore Sim");
        String var2 = "Ore Sim";
        boolean var16 = false;
        StringBuilder var31 = new StringBuilder("Find ores using server seed");
        this.wa = new ConcurrentHashMap<Long, Map<OreFeature, Set<class_243>>>();
        var10001 = false;
        var10002 = new StringBuilder("Server Seed");
        this.xee = new StringSetting("Server Seed", "");
        var10001 = false;
        var10002 = new StringBuilder("Chunk Range");
        this.hv = new NumberSetting("Chunk Range", 1.0, 10.0, 5.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Air Check On Load");
        this.wy = new BooleanSetting("Air Check On Load", false);
        var10001 = false;
        var10002 = new StringBuilder("Air Check Recheck");
        this.rq = new BooleanSetting("Air Check Recheck", true);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        this.zv = new BooleanSetting("Tracers", false);
        var10001 = false;
        var10002 = new StringBuilder("Selected Ores");
        this.tv = new BlockEntrySetSetting("Selected Ores", new HashSet());
        this.addSettings(this.xee, this.hv, this.wy, this.rq, this.zv, this.tv);
    }

    @Override
    public void onEnable() {
        int var2 = 715096099;
        if (this.mc.field_1724 != null && this.mc.field_1687 != null) {
            try {
                var2 = 404856056;
            }
            catch (NumberFormatException var4) {
                this.setEnabled(false);
                return;
            }
        } else {
            var2 = 1488371960;
        }
        block9: while (true) {
            switch ((var2 ^ 0xDA23E68 ^ 0x3B95C118 ^ 0x4BEFC454) + 1138834203 ^ 0x35F70C4 ^ 0x1D95E440) {
                case -1223657869: {
                    try {
                        this.tac = Long.parseLong(this.xee.kk());
                    }
                    catch (NumberFormatException var3) {
                        this.setEnabled(false);
                        return;
                    }
                    var2 = 1238646134;
                    continue block9;
                }
                case -299550710: {
                    this.vku();
                    super.onEnable();
                    return;
                }
                case 1764218345: {
                    var2 = -791262633;
                    continue block9;
                }
            }
            break;
        }
        this.setEnabled(false);
    }

    @Override
    public void onDisable() {
        this.wa.clear();
        this.ll = null;
        super.onDisable();
    }

    @EventHandler
    public void jlm(WorldRenderEvent var1) {
        int var7 = -987492546;
        var7 = this.mc.field_1724 != null && this.ll != null ? 337091872 : 1058421623;
        switch ((var7 - 55091107 - 358183395 - 1047809136 + 4262916 ^ 0x6BD954FE) - 1717637759) {
            default: {
                return;
            }
            case 1882852689: 
        }
        int var2 = this.mc.field_1724.method_31476().field_9181;
        int var3 = this.mc.field_1724.method_31476().field_9180;
        int var4 = this.hv.fzg();
        int var5 = 0;
        block11: while (true) {
            var7 = -938401952;
            while (true) {
                switch (var7 - 684344927 + 1553142691 - 521074600 - 1758520471 ^ 0x760C1B01 ^ 0x16AFEE3E) {
                    case 45025503: {
                        return;
                    }
                }
                if (var5 <= var4) {
                    int var6 = -var5 + var2;
                    block13: while (true) {
                        var7 = 1313215522;
                        block14: while (true) {
                            switch ((var7 - 176785242 - 450617490 ^ 0x6F5A190D) + 465743647 - 701586868 + 555176949) {
                                case -1138226383: {
                                    ++var5;
                                    continue block11;
                                }
                                case 324042718: {
                                    var6 = -var5 + 1 + var2;
                                    break;
                                }
                                default: {
                                    if (var6 <= var5 + var2) {
                                        this.ir(var6, var3 + var5 - var4, var1);
                                        ++var6;
                                        continue block13;
                                    }
                                    var7 = -1803343009;
                                    continue block14;
                                }
                                case 1910862688: {
                                    if (var6 >= var5 + var2) {
                                        var7 = -341121848;
                                        continue block14;
                                    }
                                    this.ir(var6, var3 - var5 + var4 + 1, var1);
                                    ++var6;
                                }
                            }
                            var7 = 1458323193;
                        }
                        break;
                    }
                }
                var7 = -1239151397;
            }
            break;
        }
    }

    public void ir(int var1, int var2, WorldRenderEvent var3) {
        int var16 = 1788508959;
        long var4 = class_1923.method_8331((int)var1, (int)var2);
        if (this.wa.containsKey(var4)) {
            Map<OreFeature, Set<class_243>> var6 = this.wa.get(var4);
            block7: for (Map.Entry<OreFeature, Set<class_243>> var8 : var6.entrySet()) {
                OreFeature var9 = var8.getKey();
                boolean var10 = false;
                Iterator var11 = this.tv.he().iterator();
                block8: while (true) {
                    var16 = 1449680262;
                    block9: while (true) {
                        switch (((var16 + 1896233624 ^ 0x10FAA192 ^ 0x60E33094) + 1500201419 ^ 0x1EDA34A3) + 1126792763) {
                            default: {
                                KryptonColor var17 = var9.kfp;
                                KryptonColor var18 = new KryptonColor(var17.kfl, var17.smq, var17.gx, 150);
                                Iterator<class_243> var13 = var8.getValue().iterator();
                                block10: while (true) {
                                    var16 = 1593555036;
                                    while (true) {
                                        switch (((var16 ^ 0xFFF2C28) + 1910207629 - 1890177865 + 537607978 ^ 0x13BAD848) - 1258907136) {
                                            default: {
                                                continue block7;
                                            }
                                            case 384976554: 
                                        }
                                        if (var13.hasNext()) {
                                            class_243 var14 = var13.next();
                                            var3.xhi.vqo(var14.field_1352, var14.field_1351, var14.field_1350, var14.field_1352 + 1.0, var14.field_1351 + 1.0, var14.field_1350 + 1.0, var18, var18, EspStyle.fqw, 0);
                                            if (!this.zv.ax()) continue block10;
                                            KryptonColor var15 = new KryptonColor(var17.kfl, var17.smq, var17.gx, 255);
                                            var3.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, var14.field_1352 + 0.5, var14.field_1351 + 0.5, var14.field_1350 + 0.5, var15);
                                            continue block10;
                                        }
                                        var16 = 479199814;
                                    }
                                    break;
                                }
                            }
                            case 1365376123: {
                                if (var11.hasNext()) {
                                    BlockEntry var12 = (BlockEntry)var11.next();
                                    if (var9.kfp.lil() != var12.fsg().lil()) continue block8;
                                    var10 = true;
                                }
                                var16 = 1010191060;
                                continue block9;
                            }
                            case 1802756305: 
                        }
                        if (!var10) continue block7;
                        var16 = -258700083;
                    }
                    break;
                }
            }
        }
    }

    @EventHandler
    public void sdw(BlockUpdateEvent var1) {
        int var7 = -463860941;
        var7 = this.rq.ax() && !var1.mj.method_26225() ? -339914524 : 1958675992;
        switch (var7 + 1531933200 - 1263661575 + 966686171 + 1947039068 - 2029951162 ^ 0x5FFC1470) {
            case -426390290: {
                return;
            }
        }
        long var2 = new class_1923(var1.ae).method_8324();
        if (this.wa.containsKey(var2)) {
            class_243 var4 = class_243.method_24954((class_2382)var1.ae);
            for (Set<class_243> var6 : this.wa.get(var2).values()) {
                var6.remove(var4);
            }
        }
    }

    public void tk() {
        int var3 = 482401732;
        if (this.mc.field_1724 != null) {
            Iterator var1 = WorldHelper.zo().iterator();
            block3: while (true) {
                var3 = -1914215419;
                while (true) {
                    switch ((var3 ^ 0x629298C4) + 128956758 + 764261907 + 433036742 - 692791110 ^ 0x400E7921) {
                        case -1302474264: {
                            return;
                        }
                    }
                    if (var1.hasNext()) {
                        class_2818 var2 = (class_2818)var1.next();
                        this.rqb((class_2791)var2);
                        continue block3;
                    }
                    var3 = -1375512028;
                }
                break;
            }
        }
    }

    public void vku() {
        this.ll = OreFeature.buz();
        this.wa.clear();
        if (this.mc.field_1687 != null && this.tac != 0L) {
            this.tk();
        }
    }

    @EventHandler
    public void gfr(ChunkDataEvent var1) {
        class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        this.rqb((class_2791)var2);
    }

    public void rqb(class_2791 var1) {
        int var24 = -1406229686;
        if (this.ll != null) {
            class_1923 var2 = var1.method_12004();
            long var3 = var2.method_8324();
            class_638 var5 = this.mc.field_1687;
            var24 = !this.wa.containsKey(var3) && var5 != null ? 889727249 : 749486280;
            switch ((var24 ^ 0xE9BD7CE) + 2025890840 - 908376782 + 302519060 + 1853150790 + 1414970521) {
                case 967255619: {
                    return;
                }
            }
            HashSet var6 = new HashSet();
            class_1923.method_19280((class_1923)var2, (int)1).forEach(var2x -> {
                int var8x = 1886593525;
                class_2791 var3x = var5.method_8402(var2x.field_9181, var2x.field_9180, class_2806.field_12794, false);
                if (var3x != null) {
                    class_2826[] var4 = var3x.method_12006();
                    int var5x = var4.length;
                    int var6x = 0;
                    block3: while (true) {
                        var8x = 1062817471;
                        block4: while (true) {
                            switch ((var8x ^ 0xCCE6B45) + 151607890 - 916013309 - 1026317809 ^ 0x4706796 ^ 0x355482B8) {
                                case -100793232: {
                                    if (var6x < var5x) {
                                        class_2826 var7x = var4[var6x];
                                        var7x.method_38294().method_39793(var1xx -> var6.add((class_5321)var1xx.method_40230().get()));
                                        ++var6x;
                                        continue block3;
                                    }
                                    var8x = -862789105;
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
            long var11 = var10.method_12661(this.tac, var8, var9);
            HashMap var13 = new HashMap();
            Iterator var14 = var7.iterator();
            block14: while (true) {
                var24 = -328366513;
                while (true) {
                    switch (((var24 + 679322912 ^ 0x7FAF75CF) - 1940294631 ^ 0x55C6E82) - 2104045881 - 800420559) {
                        default: {
                            this.wa.put(var3, var13);
                            return;
                        }
                        case 1168316467: 
                    }
                    if (var14.hasNext()) {
                        OreFeature var15 = (OreFeature)var14.next();
                        HashSet var16 = new HashSet();
                        var10.method_12664(var11, var15.dy, var15.tuj);
                        int var17 = var15.emg.method_35008((class_5819)var10);
                        int var18 = 0;
                        while (true) {
                            var24 = 987139316;
                            block17: while (true) {
                                switch (((var24 ^ 0x20F709B0) - 268362645 ^ 0x19E2CFA ^ 0x71256AD) + 1379797275 + 1855701324) {
                                    case -1946483171: {
                                        int var19 = var10.method_43048(16) + var8;
                                        int var20 = var10.method_43048(16) + var9;
                                        int var21 = var15.oug.method_35391((class_5819)var10, var15.feb);
                                        class_2338 var22 = new class_2338(var19, var21, var20);
                                        class_5321 var23 = (class_5321)var1.method_16359(var19, var21, var20).method_40230().get();
                                        if (!this.vh(var23).contains(var15)) break block17;
                                        var24 = 1127389069;
                                        block18: while (true) {
                                            switch ((var24 - 1650895700 + 1076839665 ^ 0x61CCA6B6) - 2072039225 - 320291309 ^ 0x48AEC5EA) {
                                                case -97434724: {
                                                    if (var15.oou) {
                                                        var16.addAll(this.ky(var5, var10, var22, var15.xbn));
                                                        break block17;
                                                    }
                                                    var24 = -534344954;
                                                    continue block18;
                                                }
                                            }
                                            break;
                                        }
                                        var16.addAll(this.uf(var5, var10, var22, var15.xbn, var15.rkj));
                                        break block17;
                                    }
                                    case -846682529: {
                                        if (var18 < var17) {
                                            if (var15.mwl != 1.0f && var10.method_43057() >= 1.0f / var15.mwl) break block17;
                                            var24 = -44356410;
                                            continue block17;
                                        }
                                        var24 = -1758935050;
                                        continue block17;
                                    }
                                    default: {
                                        continue block14;
                                    }
                                    case 1648778061: {
                                        if (!var16.isEmpty()) {
                                            var13.put(var15, var16);
                                        }
                                        var24 = -1882553710;
                                        continue block17;
                                    }
                                }
                                break;
                            }
                            ++var18;
                        }
                    }
                    var24 = 683221229;
                }
                break;
            }
        }
    }

    public List vh(class_5321 var1) {
        return this.ll.containsKey(var1) ? (List)this.ll.get(var1) : (List)this.ll.values().stream().findAny().get();
    }

    public ArrayList uf(class_638 var1, class_2919 var2, class_2338 var3, int var4, float var5) {
        int var28 = 587398068;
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
            var28 = 120251287;
            block8: while (true) {
                switch (var28 + 1012691690 + 514645950 ^ 0x2FCEDF52 ^ 0x2A55FCD5 ^ 0x1B9541B1 ^ 0x698AA400) {
                    default: {
                        if (var26 <= var21 + var24) {
                            int var27 = var23;
                            block9: while (true) {
                                var28 = -505382354;
                                while (true) {
                                    switch ((var28 - 1840749090 + 1460681442 ^ 0x386D519C ^ 0x69FE12AD) - 545885772 ^ 0xAC64B14) {
                                        default: {
                                            ++var26;
                                            continue block7;
                                        }
                                        case 1263004010: {
                                            ++var27;
                                            continue block9;
                                        }
                                        case 1894154375: 
                                    }
                                    if (var27 <= var23 + var24) {
                                        if (var22 <= var1.method_8624(class_2902.class_2903.field_13197, var26, var27)) {
                                            return this.kfg(var1, var2, var4, var9, var11, var13, var15, var17, var19, var21, var22, var23, var24, var25, var5);
                                        }
                                        var28 = 1245696827;
                                        continue;
                                    }
                                    var28 = -2133276215;
                                }
                                break;
                            }
                        }
                        var28 = -699801686;
                        continue block8;
                    }
                    case 1188557924: 
                }
                break;
            }
            break;
        }
        return new ArrayList();
    }

    public ArrayList kfg(class_638 var1, class_2919 var2, int var3, double var4, double var6, double var8, double var10, double var12, double var14, int var16, int var17, int var18, int var19, int var20, float var21) {
        int var60 = -707038895;
        BitSet var22 = new BitSet(var19 * var20 * var19);
        class_2338.class_2339 var23 = new class_2338.class_2339();
        double[] var24 = new double[var3 * 4];
        ArrayList<class_243> var25 = new ArrayList<class_243>();
        int var26 = 0;
        block11: while (true) {
            var60 = 1271580756;
            block12: while (true) {
                block26: {
                    switch (((var60 ^ 0x4034F9C1) + 1352433541 + 1578543804 + 511342625 ^ 0x383AA974) - 1276200285) {
                        case -1795148506: {
                            if (var26 < var3) {
                                float var66 = (float)var26 / (float)var3;
                                double var61 = class_3532.method_16436((double)var66, (double)var4, (double)var6);
                                double var62 = class_3532.method_16436((double)var66, (double)var12, (double)var14);
                                double var63 = class_3532.method_16436((double)var66, (double)var8, (double)var10);
                                double var64 = var2.method_43058() * (double)var3 / 16.0;
                                double var36 = ((double)(class_3532.method_15374((double)(Math.PI * (double)var66)) + 1.0f) * var64 + 1.0) / 2.0;
                                var24[var26 * 4] = var61;
                                var24[var26 * 4 + 1] = var62;
                                var24[var26 * 4 + 2] = var63;
                                var24[var26 * 4 + 3] = var36;
                                ++var26;
                                continue block11;
                            }
                            var60 = -876079890;
                            continue block12;
                        }
                        default: {
                            return var25;
                        }
                        case -1358236995: {
                            var26 = 0;
                            break block26;
                        }
                        case 352248200: {
                            var26 = 0;
                            break;
                        }
                        case 1219554760: {
                            ++var26;
                            break;
                        }
                        case 1379422773: {
                            if (var26 >= var3) {
                                var60 = 1164840487;
                                continue block12;
                            }
                            double var65 = var24[var26 * 4 + 3];
                            if (!(var65 < 0.0)) {
                                double var37 = var24[var26 * 4];
                                double var39 = var24[var26 * 4 + 1];
                                double var41 = var24[var26 * 4 + 2];
                                int var43 = Math.max(class_3532.method_15357((double)(var37 - var65)), var16);
                                int var44 = Math.max(class_3532.method_15357((double)(var39 - var65)), var17);
                                int var45 = Math.max(class_3532.method_15357((double)(var41 - var65)), var18);
                                int var46 = Math.max(class_3532.method_15357((double)(var37 + var65)), var43);
                                int var47 = Math.max(class_3532.method_15357((double)(var39 + var65)), var44);
                                int var48 = Math.max(class_3532.method_15357((double)(var41 + var65)), var45);
                                for (int var49 = var43; var49 <= var46; ++var49) {
                                    double var50 = ((double)var49 + 0.5 - var37) / var65;
                                    if (!(var50 * var50 < 1.0)) continue;
                                    for (int var52 = var44; var52 <= var47; ++var52) {
                                        double var53 = ((double)var52 + 0.5 - var39) / var65;
                                        if (!(var50 * var50 + var53 * var53 < 1.0)) continue;
                                        for (int var55 = var45; var55 <= var48; ++var55) {
                                            boolean var59;
                                            int var58;
                                            double var56 = ((double)var55 + 0.5 - var41) / var65;
                                            if (!(var50 * var50 + var53 * var53 + var56 * var56 < 1.0) || var22.get(var58 = var49 - var16 + (var52 - var17) * var19 + (var55 - var18) * var19 * var20)) continue;
                                            var22.set(var58);
                                            var23.method_10103(var49, var52, var55);
                                            boolean bl = var59 = !this.wy.ax();
                                            if (var52 < var1.method_31607() || var52 >= var1.method_31607() + var1.method_31605() || !var59 && !var1.method_8320((class_2338)var23).method_26225() || !this.yjp(var1, (class_2338)var23, var21, var2)) continue;
                                            var25.add(new class_243((double)var49, (double)var52, (double)var55));
                                        }
                                    }
                                }
                            }
                            ++var26;
                            break block26;
                        }
                        case 1866398350: {
                            if (var26 < var3 - 1) {
                                if (!(var24[var26 * 4 + 3] <= 0.0)) {
                                    int var35 = var26 + 1;
                                    block16: while (true) {
                                        var60 = -1430089502;
                                        block17: while (true) {
                                            switch (var60 - 1783327279 + 1026768393 - 410585677 + 1963884507 - 520769941 ^ 0x3B9995DF) {
                                                case -2136203926: {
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
                                                    var60 = -791386925;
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
                                var60 = -1610740178;
                                continue block12;
                            }
                            var60 = -1244916019;
                            continue block12;
                        }
                    }
                    var60 = -167244292;
                    continue;
                }
                var60 = -1720621755;
            }
            break;
        }
    }

    public boolean yjp(class_638 var1, class_2338 var2, float var3, class_2919 var4) {
        int var9 = 649617235;
        var9 = !(var3 == 0.0f || var3 != 1.0f && var4.method_43057() >= var3) ? -1385382177 : -1521387389;
        switch ((var9 + 479810962 + 772209412 + 739427718 ^ 0x603B283C ^ 0x264180F4) + 1484664143) {
            default: {
                return true;
            }
            case -1159485054: 
        }
        class_2350[] var5 = class_2350.values();
        int var6 = var5.length;
        int var7 = 0;
        block6: while (true) {
            var9 = 1156832829;
            while (true) {
                switch ((var9 - 73346445 - 1295802553 ^ 0x4134AA53 ^ 0x28D3D954) + 348341091 - 1747251959) {
                    case 1117382789: {
                        return true;
                    }
                }
                if (var7 < var6) {
                    class_2350 var8 = var5[var7];
                    if (!var1.method_8320(var2.method_10081(var8.method_62675())).method_26225() && var3 != 1.0f) {
                        return false;
                    }
                    ++var7;
                    continue block6;
                }
                var9 = 1303935332;
            }
            break;
        }
    }

    public ArrayList ky(class_638 var1, class_2919 var2, class_2338 var3, int var4) {
        int var12 = 2055787138;
        ArrayList<class_243> var5 = new ArrayList<class_243>();
        int var6 = var2.method_43048(var4 + 1);
        int var7 = 0;
        block6: while (true) {
            var12 = -40046651;
            block7: while (true) {
                switch ((var12 - 1303214171 - 1501949173 + 1978364594 ^ 0x53359940) + 263044782 ^ 0x39F8F833) {
                    default: {
                        if (var7 < var6) {
                            var4 = Math.min(var7, 7);
                            int var8 = this.fuf(var2, var4) + var3.method_10263();
                            int var9 = this.fuf(var2, var4) + var3.method_10264();
                            int var10 = this.fuf(var2, var4) + var3.method_10260();
                            boolean var11 = !this.wy.ax();
                            var12 = !var11 && !var1.method_8320(new class_2338(var8, var9, var10)).method_26225() ? -1030643810 : -2026736026;
                            while (true) {
                                switch (((var12 + 1324783181 ^ 0x503FE855) - 1976717418 ^ 0x30E97F81) + 172845334 + 309480442) {
                                    default: {
                                        ++var7;
                                        continue block6;
                                    }
                                    case 1030594829: 
                                }
                                if (this.yjp(var1, new class_2338(var8, var9, var10), 1.0f, var2)) {
                                    var5.add(new class_243((double)var8, (double)var9, (double)var10));
                                }
                                var12 = -1030643810;
                            }
                        }
                        var12 = -1215448258;
                        continue block7;
                    }
                    case -588846915: 
                }
                break;
            }
            break;
        }
        return var5;
    }

    public int fuf(class_2919 var1, int var2) {
        return Math.round((var1.method_43057() - var1.method_43057()) * (float)var2);
    }
}

