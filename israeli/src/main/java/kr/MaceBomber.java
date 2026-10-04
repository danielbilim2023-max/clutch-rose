/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_243
 *  net.minecraft.class_304
 *  net.minecraft.class_3532
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_3675$class_307
 *  net.minecraft.class_746
 */
package kr;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kr.BooleanSetting;
import kr.EnchantmentUtil;
import kr.EnumSetting;
import kr.EventHandler;
import kr.Friends;
import kr.HudRenderEvent;
import kr.InventoryUtil;
import kr.KryptonClient;
import kr.MaceState;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;
import kr.TargetPriority;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_746;

public class MaceBomber
extends Module {
    public EnumSetting xcf;
    public StringSetting zsz;
    public BooleanSetting xd;
    public MaceState cph;
    public class_1657 vda;
    public class_243 rsk;
    public class_243 epi;
    public int jae;
    public float ziv;
    public float tap;
    public float qqb;
    public boolean bfm;

    public MaceBomber() {
        super("Mace Bomber", "Dive bomb targets with mace using elytra", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Mace Bomber");
        String var2 = "Mace Bomber";
        boolean var13 = false;
        StringBuilder var32 = new StringBuilder("Dive bomb targets with mace using elytra");
        var10001 = false;
        var10002 = new StringBuilder("Target Priority");
        EnumSetting<TargetPriority> var5 = new EnumSetting<TargetPriority>("Target Priority", TargetPriority.vaj, TargetPriority.class);
        boolean var17 = false;
        var32 = new StringBuilder("How to prioritize targets");
        this.xcf = var5.nx("How to prioritize targets");
        var10001 = false;
        var10002 = new StringBuilder("Target Name");
        StringSetting var8 = new StringSetting("Target Name", "");
        boolean var21 = false;
        var32 = new StringBuilder("Specific player name (Named mode)");
        this.zsz = var8.ql("Specific player name (Named mode)");
        var10001 = false;
        var10002 = new StringBuilder("Ignore Friends");
        BooleanSetting var11 = new BooleanSetting("Ignore Friends", true);
        boolean var25 = false;
        var32 = new StringBuilder("Don't target friends");
        this.xd = var11.aud("Don't target friends");
        this.cph = MaceState.ee;
        this.vda = null;
        this.rsk = null;
        this.epi = class_243.field_1353;
        this.jae = 0;
        this.ziv = 0.0f;
        this.tap = 0.0f;
        this.qqb = 0.5f;
        this.bfm = false;
        this.addSettings(this.xcf, this.zsz, this.xd);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.ul();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.ul();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = 2143884694;
        var2 = this.mc.field_1724 != null && this.mc.field_1687 != null ? -359614949 : 1390256586;
        block13: while (true) {
            switch ((var2 - 2065062128 + 1854763779 - 1778180818 ^ 0x10D99700) + 2088530765 + 1144859249) {
                default: {
                    return;
                }
                case -1698088921: {
                    this.slb();
                    break;
                }
                case -1246992311: {
                    ++this.jae;
                    switch (((this.cph.ordinal() - 41416023 ^ 0x163B1C9C) + 794280472 - 2005099098 ^ 0x608C3445) - 1447856307) {
                        case 1824438525: {
                            var2 = 1096537640;
                            continue block13;
                        }
                        case 1824438526: {
                            var2 = -587902922;
                            continue block13;
                        }
                        case 1824438531: {
                            var2 = -1088739368;
                            continue block13;
                        }
                    }
                    break;
                }
                case 234263255: {
                    return;
                }
                case 419849687: {
                    this.crv();
                    break;
                }
                case 630003738: {
                    if (this.mc.field_1755 != null) {
                        return;
                    }
                    var2 = 1521559114;
                    continue block13;
                }
                case 930065973: {
                    this.hso();
                }
            }
            var2 = -731174184;
        }
    }

    @EventHandler
    public void ysy(HudRenderEvent var1) {
        int var2 = -501329610;
        var2 = this.mc.field_1724 != null && this.mc.field_1687 != null ? -1772452640 : -797572111;
        block4: while (true) {
            switch (((var2 ^ 0x324789F0 ^ 0x6CF046B3) + 375951452 + 317250446 ^ 0x7183237) - 1852889132) {
                case -2034913906: {
                    if (!this.bfm) {
                        return;
                    }
                    var2 = 363477688;
                    continue block4;
                }
                default: {
                    this.mc.field_1724.method_36456(this.txs(this.qqb, this.mc.field_1724.method_36454(), this.ziv));
                    this.mc.field_1724.method_36457(this.txs(this.qqb, this.mc.field_1724.method_36455(), this.tap));
                    return;
                }
                case 1352282751: 
            }
            break;
        }
    }

    public void crv() {
        int var1 = 1610343599;
        this.bfm = false;
        if (!this.mc.field_1724.method_24828()) {
            var1 = 1228959613;
            block4: while (true) {
                switch ((var1 ^ 0x7B9F618E ^ 0x184AE96B ^ 0x313562A0 ^ 0x7CA4AAC ^ 0x4DFC9AC) + 1928938602) {
                    default: {
                        if (!this.mc.field_1724.method_6128()) {
                            return;
                        }
                        var1 = 1904517842;
                        continue block4;
                    }
                    case -1821700095: {
                        this.vda = this.ijh();
                        if (this.vda != null) {
                            this.lgy(MaceState.io);
                        }
                        var1 = -3673144;
                        continue block4;
                    }
                    case 556523255: 
                }
                break;
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void hso() {
        block41: {
            var30 = 423408528;
            if (this.mc.field_1724.method_24828()) break block41;
            var30 = -1771927650;
            block22: while (true) {
                switch ((var30 - 889704649 + 412283721 ^ 361848344 ^ 532009403) + 166802383 ^ 246124303) {
                    case -2001797301: {
                        this.xvc();
                        var1 = this.mc.field_1724.method_73189();
                        var2 = this.vda.method_73189();
                        var3 = this.mc.field_1724.method_18798();
                        var4 = var1.field_1351 - var2.field_1351;
                        var6 = this.egc(var1, var2);
                        var8 = var3.method_37267();
                        var10 = Math.sqrt(2.0 * Math.max(var4, 1.0) / 0.08);
                        var12 = new class_243(var1.field_1352 + var3.field_1352 * var10 * 0.7, var2.field_1351, var1.field_1350 + var3.field_1350 * var10 * 0.7);
                        var13 = var2.method_1031(this.epi.field_1352 * var10, 0.0, this.epi.field_1350 * var10);
                        var14 = this.egc(var12, var13);
                        var16 = var4 > 5.0 && var4 < 14.0;
                        v0 = var17 = var14 < 2.5;
                        if (var17 && var16) {
                            this.cpj();
                            this.jz();
                            this.lgy(MaceState.nra);
                            return;
                        }
                        var30 = -184720545;
                        block23: while (true) {
                            switch ((var30 ^ 796762118 ^ 1467117617) + 1849154930 - 1444584623 - 485097346 - 1595634339) {
                                default: {
                                    var10000 = false;
                                    break block23;
                                }
                                case 688554502: {
                                    if (!(var6 > 15.0 || var6 > 8.0 && var8 < 0.5)) {
                                        var30 = 841796085;
                                        continue block23;
                                    }
                                    var30 = -1017781825;
                                    continue block23;
                                }
                                case 1467088934: {
                                    var10000 = true;
                                    break block23;
                                }
                            }
                            break;
                        }
                        var18 = var10000;
                        if (!var18) ** GOTO lbl48
                        if (!(var8 > 0.2)) ** GOTO lbl46
                        var40 = var6 / var8;
                        ** GOTO lbl81
lbl46:
                        // 1 sources

                        var30 = 1786824339;
                        ** GOTO lbl49
lbl48:
                        // 1 sources

                        var30 = 1746683074;
lbl49:
                        // 2 sources

                        switch (((var30 - 1652642773 ^ 907512670) + 2069581727 + 1039681145 ^ 450025530) - 792207839) {
                            case -1028246045: {
                                var40 = 40.0;
                                break;
                            }
                            default: {
                                var21 = var13.field_1352 - var12.field_1352;
                                var23 = var13.field_1350 - var12.field_1350;
                                var19 = (float)Math.toDegrees(Math.atan2(var23, var21)) - 90.0f;
                                if (var8 > 1.0) {
                                    var20 = 75.0f;
                                } else {
                                    var30 = -799762835;
                                    block24: while (true) {
                                        switch ((var30 ^ 223135320) + 1169479736 - 738549334 + 1018168431 - 1896344177 + 1340521050) {
                                            case -1963585650: {
                                                if (var8 > 0.3) {
                                                    var20 = 55.0f;
                                                    break block24;
                                                }
                                                var30 = 1709842676;
                                                continue block24;
                                            }
                                            default: {
                                                var20 = 45.0f;
                                                break block24;
                                            }
                                            case 307666543: {
                                                if (var8 > 0.6) {
                                                    var20 = 65.0f;
                                                    break block24;
                                                }
                                                var30 = 1492846348;
                                                continue block24;
                                            }
                                        }
                                        break;
                                    }
                                }
                                if (var14 > 8.0 && var8 < 0.4) {
                                    var20 = 35.0f;
                                }
                                ** GOTO lbl109
                            }
                        }
lbl81:
                        // 2 sources

                        var31 = var40;
                        var31 = Math.min(var31, 50.0);
                        var33 = var2.method_1031(this.epi.field_1352 * var31, 0.0, this.epi.field_1350 * var31);
                        var24 = var33.field_1352 - var1.field_1352;
                        var26 = var33.field_1350 - var1.field_1350;
                        var19 = (float)Math.toDegrees(Math.atan2(var26, var24)) - 90.0f;
                        var28 = this.egc(var1, var33);
                        if (var28 > 40.0) {
                            var20 = 20.0f;
                        } else {
                            var30 = -1905515929;
                            block25: while (true) {
                                switch ((var30 + 23287119 - 1186155616 ^ 921020108 ^ 1509507006) - 1979794329 + 667485049) {
                                    case -1583896361: {
                                        var20 = 50.0f;
                                        break block25;
                                    }
                                    default: {
                                        if (var28 > 15.0) {
                                            var20 = 40.0f;
                                            break block25;
                                        }
                                        var30 = -970757994;
                                        continue block25;
                                    }
                                    case -674729468: {
                                        if (var28 > 25.0) {
                                            var20 = 30.0f;
                                            break block25;
                                        }
                                        var30 = -487919541;
                                        continue block25;
                                    }
                                }
                                break;
                            }
                        }
lbl109:
                        // 5 sources

                        var30 = 1760583725;
                        while (true) {
                            switch (((var30 ^ 1597205871) - 764648859 ^ 1523882061) - 1582087536 - 1906640938 - 2053480221) {
                                default: {
                                    return;
                                }
                                case 111448883: 
                            }
                            this.qqb = (float)class_3532.method_15350((double)(0.3 + var8 * 0.2), (double)0.3, (double)0.6);
                            this.ziv = var19;
                            this.tap = var20;
                            this.bfm = true;
                            if (this.jae > 400) {
                                this.cpj();
                                this.lgy(MaceState.nra);
                            }
                            var30 = -300343956;
                        }
                    }
                    case 1930548867: {
                        if (!this.mc.field_1724.method_6128()) {
                            this.lgy(MaceState.nra);
                            return;
                        }
                        var30 = -2135485976;
                        continue block22;
                    }
                }
                this.vda = this.ijh();
                if (this.vda == null) {
                    this.lgy(MaceState.ee);
                    return;
                }
                var30 = -1834643114;
            }
        }
        this.ul();
    }

    public void slb() {
        int var12 = 1349914833;
        if (this.mc.field_1724.method_6128()) {
            this.cpj();
        }
        var12 = 1865966005;
        block4: while (true) {
            switch ((var12 + 1460502572 - 1870240970 + 345431373 ^ 0x82C938D ^ 0x6E37D4F5) + 1187764491) {
                default: {
                    class_304.method_1420((class_3675.class_306)class_3675.class_307.field_1672.method_1447(0));
                    if (this.mc.field_1724.method_24828()) {
                        this.ul();
                    }
                    var12 = -385147122;
                    continue block4;
                }
                case -906333744: {
                    return;
                }
                case 1413758503: 
            }
            this.vda = this.ijh();
            this.jz();
            this.xvc();
            if (this.vda != null && !this.vda.method_29504() && !this.vda.method_31481()) {
                class_243 var1 = this.mc.field_1724.method_73189();
                class_243 var2 = this.vda.method_73189();
                class_243 var3 = this.mc.field_1724.method_18798();
                double var4 = var1.field_1351 - var2.field_1351;
                double var6 = Math.abs(var3.field_1351);
                if (var6 < 0.5) {
                    var6 = 0.5;
                }
                double var8 = var4 / var6;
                var8 = Math.min(var8, 20.0);
                class_243 var10 = var2.method_1031(this.epi.field_1352 * var8, 0.0, this.epi.field_1350 * var8);
                class_243 var11 = var10.method_1031(0.0, (double)(this.vda.method_17682() / 2.0f), 0.0);
                this.cmm(var11);
            }
            var12 = 1021666181;
        }
    }

    public void cmm(class_243 var1) {
        class_243 var2 = var1.method_1020(this.mc.field_1724.method_33571());
        double var3 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350);
        double var5 = var2.method_1033();
        float var7 = (float)Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0f;
        float var8 = (float)(-Math.toDegrees(Math.atan2(var2.field_1351, var3)));
        var8 = class_3532.method_15363((float)var8, (float)-90.0f, (float)90.0f);
        this.qqb = var5 < 5.0 ? 0.7f : 0.5f;
        this.ziv = var7;
        this.tap = var8;
        this.bfm = true;
    }

    public float txs(float var1, float var2, float var3) {
        return var2 + class_3532.method_15393((float)(var3 - var2)) * var1;
    }

    public void cpj() {
        int var1;
        if (this.cue() && (var1 = this.jc()) != -1) {
            int var2 = this.mc.field_1724.method_31548().method_67532();
            this.mc.field_1724.method_31548().method_61496(var1);
            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
            this.mc.field_1724.method_31548().method_61496(var2);
        }
    }

    public int jc() {
        int var3 = -749400112;
        int var1 = 0;
        block3: while (true) {
            var3 = 2058525986;
            while (true) {
                switch (((var3 ^ 0x5D1A0E77 ^ 0x340010D3) + 492734714 ^ 0x58A6DD57 ^ 0x5BE9F6D9) - 1261273088) {
                    case -1129257016: {
                        return -1;
                    }
                }
                if (var1 < 9) {
                    class_1799 var2 = this.mc.field_1724.method_31548().method_5438(var1);
                    if (EnchantmentUtil.eq(var2.method_7909())) {
                        return var1;
                    }
                    ++var1;
                    continue block3;
                }
                var3 = -1909924376;
            }
            break;
        }
    }

    public boolean cue() {
        return this.mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
    }

    public boolean jz() {
        return this.mc.field_1724.method_6047().method_31574(class_1802.field_49814) ? true : InventoryUtil.vzb(class_1802.field_49814);
    }

    public void xvc() {
        if (this.vda != null) {
            class_243 var1 = this.vda.method_73189();
            if (this.rsk != null) {
                this.epi = var1.method_1020(this.rsk);
            }
            this.rsk = var1;
        }
    }

    public double egc(class_243 var1, class_243 var2) {
        double var3 = var1.field_1352 - var2.field_1352;
        double var5 = var1.field_1350 - var2.field_1350;
        return Math.sqrt(var3 * var3 + var5 * var5);
    }

    public class_1657 ijh() {
        class_1657 var10000;
        int var2 = -1419511552;
        if (this.xcf.zke(TargetPriority.td)) {
            return this.hb();
        }
        List var1 = this.mc.field_1687.method_18456().stream().filter(var1x -> var1x != this.mc.field_1724).filter(var0 -> !var0.method_29504() && !var0.method_31481()).filter(var1x -> !this.vo((class_1657)var1x)).collect(Collectors.toList());
        if (var1.isEmpty()) {
            return null;
        }
        var2 = -1876480206;
        block9: while (true) {
            switch ((var2 + 715612274 + 970424459 ^ 0x777A4E79) - 528503165 - 1689968207 + 256625289) {
                default: {
                    Stream var4 = var1.stream();
                    class_746 var10001 = this.mc.field_1724;
                    Objects.requireNonNull(var10001);
                    var10000 = var4.min(Comparator.comparingDouble(arg_0 -> ((class_746)var10001).method_5739(arg_0))).orElse(null);
                    break block9;
                }
                case 250411283: {
                    switch ((this.xcf.ew().ordinal() ^ 0x133D9FFD) + 605068565 + 2074604044 - 1095266232 ^ 0x488336D4 ^ 0x662DF394) {
                        case 1594063397: {
                            var2 = -2007349677;
                            continue block9;
                        }
                        case 1594063398: {
                            var2 = -1647897696;
                            continue block9;
                        }
                    }
                    var2 = 1047877659;
                    continue block9;
                }
                case 649331686: {
                    var10000 = null;
                    break block9;
                }
                case 1621037598: {
                    throw new MatchException(null, null);
                }
            }
            break;
        }
        return var10000;
    }

    public class_1657 hb() {
        int var2 = 2096029821;
        String var1 = this.zsz.kk();
        var2 = var1 != null && !var1.isEmpty() ? -2002114735 : -511875839;
        switch ((var2 - 1899749581 + 357231398 - 870999833 ^ 0x6C120D7) - 1485945540 ^ 0x41DECBD6) {
            default: {
                return null;
            }
            case -459217836: 
        }
        return this.mc.field_1687.method_18456().stream().filter(var1x -> var1x != this.mc.field_1724).filter(var0 -> !var0.method_29504() && !var0.method_31481()).filter(var1x -> var1x.method_5477().getString().equalsIgnoreCase(var1)).filter(var1x -> !this.vo((class_1657)var1x)).findFirst().orElse(null);
    }

    public void lgy(MaceState var1) {
        this.cph = var1;
        this.jae = 0;
    }

    public void ul() {
        this.cph = MaceState.ee;
        this.vda = null;
        this.rsk = null;
        this.epi = class_243.field_1353;
        this.jae = 0;
        this.bfm = false;
    }

    public boolean vo(class_1657 var1) {
        if (!this.xd.ax()) {
            return false;
        }
        Friends var2 = (Friends)KryptonClient.euq.bs.is(Friends.class);
        return var2 != null && var2.kd.ax() ? var2.vo(var1) : false;
    }
}

