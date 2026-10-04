/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2487
 *  net.minecraft.class_2561
 *  net.minecraft.class_2591
 *  net.minecraft.class_2596
 *  net.minecraft.class_2622
 *  net.minecraft.class_2672
 *  net.minecraft.class_7923
 */
package kr;

import dev.krypton.nativ.Loader;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kr.BooleanSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.PacketReceiveEvent;
import kr.RenderState;
import kr.Setting;
import kr.StorageEsp;
import kr.WorldRenderEvent;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2596;
import net.minecraft.class_2622;
import net.minecraft.class_2672;
import net.minecraft.class_7923;

public class BlockEntityDebug
extends Module {
    public BooleanSetting yb;
    public BooleanSetting qd;
    public BooleanSetting zv;
    public BooleanSetting storageColors = new BooleanSetting("Colors", true);
    public Map df;

    public KryptonColor dc(class_2338 var1, String var2, int var3) {
        try {
            Module var4;
            if (this.storageColors != null && this.storageColors.ax() && this.mc.field_1687 != null && (var4 = KryptonClient.euq.xp().is(StorageEsp.class)) instanceof StorageEsp) {
                KryptonColor var6;
                StorageEsp var5 = (StorageEsp)var4;
                if (var5.ue != null && (var6 = var5.ue.gps(this.mc.field_1687.method_8320(var1).method_26204())) != null) {
                    return new KryptonColor(var6.kfl, var6.smq, var6.gx, var3);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return BlockEntityDebug.zp(var2, var3);
    }

    /*
     * Unable to fully structure code
     */
    public BlockEntityDebug() {
        super("", "", -1, ModuleCategory.DONUT);
        this.addSettings(new Setting[]{this.storageColors});
        var1 = 2058081492;
        var10002 = new StringBuilder("\ufb1f\ufc6f\ufc87\ufc27\ufc67\ufa0f\ufb37\ufc7f\ufcaf\ufc57\ufcaf\ufcd7\ufa0f\ufb2f\ufc37\ufc1f\ufcb7\ufc47");
        for (var10001 = 0; var10001 < 18; ++var10001) {
            var24 = var10002.charAt(var10001);
            var27 = (char)(((((((var24 & 61440) >> 12 | var24 << 4) & 65535) >> 0 | ((var24 & 61440) >> 12 | var24 << 4) << 16) & 65408) >> 7 | ((((var24 & 61440) >> 12 | var24 << 4) & 65535) >> 0 | ((var24 & 61440) >> 12 | var24 << 4) << 16) << 9) + 103 + 120);
            var10002.setCharAt(var10001, (char)(((((((var24 & 61440) >> 12 | var24 << 4) & 65535) >> 0 | ((var24 & 61440) >> 12 | var24 << 4) << 16) & 65408) >> 7 | ((((var24 & 61440) >> 12 | var24 << 4) & 65535) >> 0 | ((var24 & 61440) >> 12 | var24 << 4) << 16) << 9) + 103 + 120));
        }
        var5 = var10002.toString();
        var29 = new StringBuilder("\uac02\uee02\ucc02\uee02\ue202\ucc02\uc202\u6402\ue602\uf802\uec02\u6402\uc002\uee02\uf802\uec02\uee02\uc002\uc202\u6402\ue002\ufc02\ufa02\ue202\uf202\u6402\uee02\uf802\ucc02\uf602\ucc02\uf602\uee02\uc202\u6402\ue002\uee02\ufc02\ufa02\uca02\u6402\ue602\u6402\u9602\u6402\ucc02\uf402\uc002\uee02\uc202\uf402\ufa02\ufc02\uec02\u6402\ue802\uc002\ufa02\ufe02\u6402\uc002\ue602\uca02\u6402\uc202\uee02\uc002\uc802\uee02\uc002\u6402\uc402\ue602\ue202\uf202\uee02\ucc02\uc202");
        for (var14 = 0; var14 < 78; ++var14) {
            var49 = var29.charAt(var14);
            var10006 = (var49 & '\u0000') >> 16;
            var50 = (var49 & '\u0000') >> 16 | var49 << 0;
            var83 = (((var49 & '\u0000') >> 16 | var49 << 0) & 63488) >> 11;
            var49 = ((var10006 | var49 << 0) & 63488) >> 11 | ((var49 & '\u0000') >> 16 | var49 << 0) << 5;
            var10006 = ((var83 | var50 << 5) & 32768) >> 15;
            var52 = (((var83 | var50 << 5) & 32768) >> 15 | var49 << 1) ^ 137;
            var85 = (((((var83 | var50 << 5) & 32768) >> 15 | var49 << 1) ^ 137) & 32768) >> 15;
            var53 = (char)((((var10006 | var49 << 1) ^ 137) & 32768) >> 15 | ((((var83 | var50 << 5) & 32768) >> 15 | var49 << 1) ^ 137) << 1);
            var29.setCharAt(var14, (char)(var85 | var52 << 1));
        }
        this.name = var5;
        this.description = var29.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u0314\u0368\u0384\u03a4\u0248\u0300\u02d0\u0318");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var32 = var10002.charAt(var10001) + 120;
            var33 = (char)(((var32 & 65532) >> 2 | var32 << 14) + 112 - 195 - 61);
            var10002.setCharAt(var10001, (char)(((var32 & 65532) >> 2 | var32 << 14) + 112 - 195 - 61));
        }
        var8 = new BooleanSetting(var10002.toString(), true);
        var18 = 0;
        var29 = new StringBuilder("[\u0204\u01f9\u01fe\u0227\u01f6\u01f7RdX\u0206R\u01f6\u0213\u0226\u0213R\u01fb\u0204R\u0226\u01fa\u01f7R\u01f9\u01fa\u0213\u0226R\u0213\u01fe\u01f7\u0228\u0226");
        block11: while (true) {
            var1 = 164359347;
            while (true) {
                block17: {
                    block16: {
                        switch ((var1 - 578829038 - 531082376 - 1532552697 ^ 416231267) + 846160932 + 1633578795) {
                            case -1820607889: {
                                var10002 = var29;
                                if (var18 >= 34) ** GOTO lbl52
                                var66 = var29.charAt(var18) + 124 + 50 - 86;
                                var88 = (var66 & 65520) >> 4;
                                var67 = (var66 & 65520) >> 4 | var66 << 12;
                                var89 = (((var66 & 65520) >> 4 | var66 << 12) & 64512) >> 10;
                                var68 = (char)(((var88 | var66 << 12) & 64512) >> 10 | ((var66 & 65520) >> 4 | var66 << 12) << 6);
                                var29.setCharAt(var18, (char)(var89 | var67 << 6));
                                ++var18;
                                break block16;
lbl52:
                                // 1 sources

                                var1 = 1717123753;
                                break;
                            }
                            case 139592566: {
                                var10002 = var29;
                                if (var18 < 34) {
                                    var29.setCharAt(var18, (char)((var29.charAt(var18) - 223 + 169 ^ 210) - 61 - 113));
                                    ++var18;
                                    continue block11;
                                }
                                var1 = 596332879;
                                break;
                            }
                            default: {
                                var10002 = var29;
                                if (var18 >= 44) ** GOTO lbl73
                                var57 = var29.charAt(var18);
                                var86 = (var57 & 65408) >> 7;
                                var58 = (var57 & 65408) >> 7 | var57 << 9;
                                var87 = (((var57 & 65408) >> 7 | var57 << 9) & 65532) >> 2;
                                var57 = (char)((((var86 | var57 << 9) & 65532) >> 2 | ((var57 & 65408) >> 7 | var57 << 9) << 14) - 208 - 85 + 176);
                                var29.setCharAt(var18, (char)((var87 | var58 << 14) - 208 - 85 + 176));
                                ++var18;
                                break block17;
lbl73:
                                // 1 sources

                                var1 = -284387726;
                            }
                        }
                        switch ((var1 + 539056668 + 1880314355 - 400974299 - 1167610728 ^ 444042389) - 1517845918) {
                            default: {
                                var10000.zv = var8.aud(var10002.toString());
                                this.df = new ConcurrentHashMap<K, V>();
                                this.addSettings(new Setting[]{this.yb, this.qd, this.zv});
                                return;
                            }
                            case -239188240: {
                                var10000.yb = var8.aud(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\ucc04\ud405\ucc05\u5406\u2c06\u0c06\uf405\uc405\ub405\u4c06\ud405");
                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                    var42 = var10002.charAt(var10001);
                                    var79 = (var42 & 64512) >> 10;
                                    var43 = ((var42 & 64512) >> 10 | var42 << 6) + 106 - 149 - 128;
                                    var80 = (((var42 & 64512) >> 10 | var42 << 6) + 106 - 149 - 128 & 65534) >> 1;
                                    var44 = (char)(((var79 | var42 << 6) + 106 - 149 - 128 & 65534) >> 1 | ((var42 & 64512) >> 10 | var42 << 6) + 106 - 149 - 128 << 15);
                                    var10002.setCharAt(var10001, (char)(var80 | var43 << 15));
                                }
                                var8 = new BooleanSetting(var10002.toString(), true);
                                var18 = 0;
                                var29 = new StringBuilder("\ubfbb\u7fc3\uffc3\u3fc6\uffb0\u3fc0\uffc3\u3fc1\u7fc4\uffc5\uffb0\ubfc3\u7fc3\ubfc0\u3fc1\uffb0\uffc4\u3fc1\u7fc4\uffb0\u7fc0\uffc3\ubfc3\ubfc0\ubfc2\uffb0\uffc4\ubfc3\ubfc4\u3fc2\uffc5\u3fc2\ubfc3\u7fc3");
                                break;
                            }
                            case 687882306: {
                                var10000.qd = var8.aud(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u0166\u014c\u0159\u015b\u0155\u014c\u014b");
                                for (var10001 = 0; var10001 < 7; ++var10001) {
                                    var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 233 ^ 125) + 114 + 80 - 110));
                                }
                                var8 = new BooleanSetting(var10002.toString(), true);
                                var18 = 0;
                                var29 = new StringBuilder("\u7201\uce01\uac01\ud801\u2a01\ud201\uce01\uac01\ub001\ub401\uce01\u2a01\uc201\ubc01\uc601\ub401\ud001\u2a01\ud201\uc801\u2a01\ub201\ub401\ud201\ub401\ub001\ud201\ub401\ub201\u2a01\uae01\uc201\uc801\ub001\uc001\u2a01\ub401\uc601\ud201\ubc01\ud201\ubc01\ub401\ud001");
                                break block17;
                            }
                        }
                    }
                    var1 = -2065459790;
                    continue;
                }
                var1 = -1744427170;
            }
            break;
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.df.clear();
    }

    @EventHandler
    public void jlm(WorldRenderEvent var1) {
        int var12 = -637750416;
        var12 = this.mc.field_1724 != null && !this.df.isEmpty() ? -1779004104 : -1713487845;
        switch (((var12 - 1816608214 - 1079583049 ^ 0x6CFAD2CF) + 1263314571 ^ 0x54E5B2B) + 1108749618) {
            case 175354055: {
                return;
            }
        }
        int var2 = this.mc.field_1690.method_38521();
        int var3 = this.mc.field_1724.method_31477() >> 4;
        int var4 = this.mc.field_1724.method_31479() >> 4;
        Iterator var5 = this.df.entrySet().iterator();
        block6: while (true) {
            var12 = 1280667217;
            while (true) {
                switch ((var12 + 966878128 - 316470290 + 891700609 ^ 0x4F41472C ^ 0x6F205B5) - 1651817726) {
                    default: {
                        return;
                    }
                    case 2139006187: 
                }
                if (var5.hasNext()) {
                    Map.Entry var6 = var5.next();
                    class_2338 var7 = (class_2338)var6.getKey();
                    if (BlockEntityDebug.isSculk(String.valueOf(var6.getValue()))) continue block6;
                    int var8 = var7.method_10263() >> 4;
                    int var9 = var7.method_10260() >> 4;
                    if (Math.abs(var8 - var3) > var2 || Math.abs(var9 - var4) > var2) continue block6;
                    KryptonColor var10 = this.dc(var7, (String)var6.getValue(), 125);
                    KryptonColor var11 = this.dc(var7, (String)var6.getValue(), 255);
                    var1.xhi.vqo(var7.method_10263(), var7.method_10264(), var7.method_10260(), var7.method_10263() + 1, var7.method_10264() + 1, var7.method_10260() + 1, var10, var10, EspStyle.kg, 0);
                    if (!this.zv.ax() || RenderState.oeg == null) continue block6;
                    var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, (double)var7.method_10263() + 0.5, (double)var7.method_10264() + 0.5, (double)var7.method_10260() + 0.5, var11);
                    continue block6;
                }
                var12 = 540271489;
            }
            break;
        }
    }

    @EventHandler
    public void wy(PacketReceiveEvent var1) {
        int var5 = -1554197588;
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2622) {
            class_2622 var2 = (class_2622)class_25962;
            this.bur(var2);
            var5 = -464382166;
        } else {
            var5 = 1566560417;
        }
        while (true) {
            switch (((var5 ^ 0xE8B4F55 ^ 0x74C3E157) + 1662386804 ^ 0x79B03518 ^ 0x4DE4CA4) + 1078740363) {
                case -1129642069: {
                    return;
                }
            }
            class_25962 = var1.emx;
            if (class_25962 instanceof class_2672) {
                class_2672 var3 = (class_2672)class_25962;
                this.jp(var3, var3.method_11523(), var3.method_11524());
            }
            var5 = -464382166;
        }
    }

    public static boolean isSculk(String var0) {
        return var0 != null && var0.contains("sculk");
    }

    /*
     * Unable to fully structure code
     */
    public void bur(class_2622 var1) {
        block18: {
            var8 = 1401005034;
            var2 = var1.method_11293();
            if (var2.method_10264() >= -10) break block18;
            var3 = var1.method_11291();
            var4 = class_7923.field_41181.method_10221((Object)var3);
            if (var4 != null) {
                var10000 = var4.toString();
            } else {
                var10001 = new StringBuilder("\uff97\uff5f\uff47\uff5f\uff67\uffa7\uff5f");
                for (var11 = 0; var11 < 7; ++var11) {
                    var23 = var10001.charAt(var11);
                    var24 = (char)(((var23 & 65528) >> 3 | var23 << 13) + 29 - 16 - 13 + 131);
                    var10001.setCharAt(var11, (char)(((var23 & 65528) >> 3 | var23 << 13) + 29 - 16 - 13 + 131));
                }
                var10000 = var10001.toString();
            }
            var5 = var10000;
            if (BlockEntityDebug.isSculk(var5)) {
                return;
            }
            if (this.qd.ax() && this.df.containsKey(var2)) break block18;
            this.df.put(var2, var5);
            var17 = new StringBuilder("\u8034\uc037\u2033\ua035\u4035\ua033\uc035\uc034\u200d");
            for (var13 = 0; var13 < 9; ++var13) {
                var27 = var17.charAt(var13);
                var59 = (var27 & 61440) >> 12;
                var28 = ((var27 & 61440) >> 12 | var27 << 4) - 2;
                var60 = (((var27 & 61440) >> 12 | var27 << 4) - 2 & 65534) >> 1;
                var27 = (char)(((((var59 | var27 << 4) - 2 & 65534) >> 1 | ((var27 & 61440) >> 12 | var27 << 4) - 2 << 15) ^ 176) - 184);
                var17.setCharAt(var13, (char)(((var60 | var28 << 15) ^ 176) - 184));
            }
            var15 = new StringBuilder(var17.toString()).append(var5);
            var19 = 0;
            var31 = new StringBuilder("0\u4020%02");
            block10: while (true) {
                var8 = 1113605694;
                while (true) {
                    block20: {
                        block19: {
                            switch ((var8 + 1175707981 - 1108936817 + 422085128 + 1629668822 ^ 1326266100) + 81112906) {
                                default: {
                                    var17 = var31;
                                    if (var19 >= 2) ** GOTO lbl44
                                    var31.setCharAt(var19, (char)(var31.charAt(var19) + 235 - 10 - 116 + 4 + 94));
                                    ++var19;
                                    break block19;
lbl44:
                                    // 1 sources

                                    var8 = 1046945034;
                                    break;
                                }
                                case -1803485354: {
                                    var17 = var31;
                                    if (var19 < 5) {
                                        var46 = var31.charAt(var19) ^ 186 ^ 130;
                                        var49 = (char)((((((var46 & 65024) >> 9 | var46 << 7) & 32768) >> 15 | ((var46 & 65024) >> 9 | var46 << 7) << 1) & 65472) >> 6 | ((((var46 & 65024) >> 9 | var46 << 7) & 32768) >> 15 | ((var46 & 65024) >> 9 | var46 << 7) << 1) << 10);
                                        var31.setCharAt(var19, (char)((((((var46 & 65024) >> 9 | var46 << 7) & 32768) >> 15 | ((var46 & 65024) >> 9 | var46 << 7) << 1) & 65472) >> 6 | ((((var46 & 65024) >> 9 | var46 << 7) & 32768) >> 15 | ((var46 & 65024) >> 9 | var46 << 7) << 1) << 10));
                                        ++var19;
                                        continue block10;
                                    }
                                    var8 = 1411272769;
                                    break;
                                }
                                case 588113979: {
                                    var17 = var31;
                                    if (var19 >= 2) ** GOTO lbl64
                                    var40 = var31.charAt(var19);
                                    var43 = (char)(((((((var40 & 32768) >> 15 | var40 << 1) & 65504) >> 5 | ((var40 & 32768) >> 15 | var40 << 1) << 11) & 65024) >> 9 | ((((var40 & 32768) >> 15 | var40 << 1) & 65504) >> 5 | ((var40 & 32768) >> 15 | var40 << 1) << 11) << 7) - 171 - 166);
                                    var31.setCharAt(var19, (char)(((((((var40 & 32768) >> 15 | var40 << 1) & 65504) >> 5 | ((var40 & 32768) >> 15 | var40 << 1) << 11) & 65024) >> 9 | ((((var40 & 32768) >> 15 | var40 << 1) & 65504) >> 5 | ((var40 & 32768) >> 15 | var40 << 1) << 11) << 7) - 171 - 166));
                                    ++var19;
                                    break block20;
lbl64:
                                    // 1 sources

                                    var8 = 2039891759;
                                }
                            }
                            switch (var8 + 970346557 ^ 1689467074 ^ 1192927099 ^ 1534177431 ^ 1306374170 ^ 90880496) {
                                default: {
                                    var15 = var15.append(var17.toString()).append(var2.method_10264());
                                    var19 = 0;
                                    var31 = new StringBuilder("\uff5d\uff51");
                                    break;
                                }
                                case -1113866566: {
                                    var15 = var15.append(var17.toString()).append(var2.method_10263());
                                    var19 = 0;
                                    var31 = new StringBuilder("\ua02f\u202e");
                                    break block20;
                                }
                                case 1213363075: {
                                    var6 = var15.append(var17.toString()).append(var2.method_10260()).append(")");
                                    if (this.yb.ax() && var1.method_11290() != null) {
                                        var31 = new StringBuilder("\uf817\u01b88\u0278\ufbb7");
                                        for (var21 = 0; var21 < 5; ++var21) {
                                            var53 = var31.charAt(var21) + 40;
                                            var56 = (char)(((((((var53 & 63488) >> 11 | var53 << 5) & 65534) >> 1 | ((var53 & 63488) >> 11 | var53 << 5) << 15) & 65024) >> 9 | ((((var53 & 63488) >> 11 | var53 << 5) & 65534) >> 1 | ((var53 & 63488) >> 11 | var53 << 5) << 15) << 7) + 95);
                                            var31.setCharAt(var21, (char)(((((((var53 & 63488) >> 11 | var53 << 5) & 65534) >> 1 | ((var53 & 63488) >> 11 | var53 << 5) << 15) & 65024) >> 9 | ((((var53 & 63488) >> 11 | var53 << 5) & 65534) >> 1 | ((var53 & 63488) >> 11 | var53 << 5) << 15) << 7) + 95));
                                        }
                                        var6.append(var31.toString()).append(var1.method_11290());
                                    }
                                    var7 = var6.toString();
                                    this.mc.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$bur$0(java.lang.String ), ()V)((BlockEntityDebug)this, (String)var7));
                                    return;
                                }
                            }
                        }
                        var8 = -1277650250;
                        continue;
                    }
                    var8 = -756093621;
                }
                break;
            }
        }
    }

    public void jp(class_2672 var1, int var2, int var3) {
        int var12 = -1874090859;
        Object var4 = null;
        block30: for (Field var6 : BlockEntityDebug.hxr(var1.getClass())) {
            Object var7;
            if (var6.getType().isPrimitive()) continue;
            try {
                var6.setAccessible(true);
                var7 = var6.get(var1);
            }
            catch (Exception var15) {
                continue;
            }
            var12 = 1769296723;
            while (true) {
                switch ((var12 - 204502038 ^ 0x1BD17F56) - 1234381194 ^ 0x76D284E7 ^ 0x44979582 ^ 0x2FDF306B) {
                    case -2138035823: {
                        boolean var8 = false;
                        boolean var9 = false;
                        Iterator var10 = BlockEntityDebug.hxr(var7.getClass()).iterator();
                        block32: while (true) {
                            var12 = -188699989;
                            block33: while (true) {
                                switch ((var12 ^ 0x646BD550) + 905039711 - 1231039055 + 796126099 - 1564239923 - 1250883192) {
                                    case -1964977625: {
                                        continue block30;
                                    }
                                    default: {
                                        if (var10.hasNext()) {
                                            Field var11 = (Field)var10.next();
                                            if (var11.getType() == byte[].class) {
                                                var8 = true;
                                            }
                                            var12 = -755377245;
                                            while (true) {
                                                switch (((var12 + 1326826101 ^ 0x5AC2EBF7) - 1320256024 ^ 0x729366A1) + 1828226005 ^ 0x1C2C1199) {
                                                    default: {
                                                        continue block32;
                                                    }
                                                    case -642971438: 
                                                }
                                                if (List.class.isAssignableFrom(var11.getType())) {
                                                    var9 = true;
                                                }
                                                var12 = -328272817;
                                            }
                                        }
                                        var12 = -1996345936;
                                        continue block33;
                                    }
                                    case 1638148824: 
                                }
                                if (var8 && var9) {
                                    var4 = var7;
                                    break block30;
                                }
                                var12 = 1926067583;
                            }
                            break;
                        }
                    }
                    case -1010246572: {
                        if (var7 == null) continue block30;
                        var12 = 159170965;
                        break;
                    }
                    default: {
                        var12 = 1214762440;
                        break;
                    }
                }
            }
        }
        var12 = 759026558;
        block35: while (true) {
            switch ((var12 - 881792573 - 1956435236 ^ 0x6F283F6) - 535215563 - 185373245 ^ 0x599E2E1F) {
                default: {
                    if (var4 == null) {
                        return;
                    }
                    var12 = 1046909255;
                    continue block35;
                }
                case 826996759: 
            }
            break;
        }
        List var16 = null;
        Iterator var17 = BlockEntityDebug.hxr(var4.getClass()).iterator();
        block36: while (true) {
            var12 = -64771060;
            block37: while (true) {
                switch (((var12 ^ 0x64E8E09F) + 1944504806 ^ 0x6AB8F1E) - 1578713053 + 1145139335 ^ 0x718ECF52) {
                    case -2117139133: {
                        if (var17.hasNext()) {
                            Field var19 = (Field)var17.next();
                            if (!List.class.isAssignableFrom(var19.getType())) continue block36;
                            try {
                                var12 = -1141986011;
                            }
                            catch (Exception var14) {
                                continue block36;
                            }
                            block38: while (true) {
                                switch (((var12 ^ 0x69528314 ^ 0x61031DD4) + 1786396248 - 347873176 ^ 0x31CCCCD6) - 38043656) {
                                    case -2002542654: {
                                        break block38;
                                    }
                                    default: {
                                        try {
                                            var19.setAccessible(true);
                                            var16 = (List)var19.get(var4);
                                        }
                                        catch (Exception var13) {
                                            continue block36;
                                        }
                                        var12 = 1832331932;
                                        continue block38;
                                    }
                                }
                                break;
                            }
                        }
                        var12 = 1201577621;
                        continue block37;
                    }
                    case -688118255: {
                        return;
                    }
                    case -221199850: {
                        return;
                    }
                    case 31024100: {
                        var17 = var16.iterator();
                        break;
                    }
                    default: {
                        if (var16 != null && !var16.isEmpty()) {
                            var12 = 2088159667;
                            continue block37;
                        }
                        var12 = 1130326273;
                        continue block37;
                    }
                    case 2129945750: {
                        if (!var17.hasNext()) {
                            var12 = 923962686;
                            continue block37;
                        }
                        Object var18 = var17.next();
                        this.hp(var18, var2, var3);
                    }
                }
                var12 = -654587263;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void hp(Object var1, int var2, int var3) {
        var16 = -1445803188;
        var4 = new ArrayList<Integer>(2);
        var5 = null;
        var6 = null;
        var7 = BlockEntityDebug.hxr(var1.getClass()).iterator();
        block32: while (true) {
            var16 = 1204304528;
            block33: while (true) {
                switch (((var16 - 662511248 ^ 1317646427) + 404127861 ^ 919506773) - 1476897780 ^ 785519194) {
                    default: {
                        if (var4.size() < 2) {
                            return;
                        }
                        var16 = -2004353736;
                        continue block33;
                    }
                    case 933078547: {
                        var23 = (Integer)var4.get(0);
                        var24 = (Integer)var4.get(1);
                        if (var24 >= -10) {
                            return;
                        }
                        var25 = var2 * 16 + (var23 >> 4 & 15);
                        var26 = var3 * 16 + (var23 & 15);
                        var11 = new class_2338(var25, var24, var26);
                        v0 = var12 = var5 != null ? class_7923.field_41181.method_10221((Object)var5) : null;
                        if (var12 != null) {
                            var10000 = var12.toString();
                        } else {
                            var10001 = new StringBuilder("\u3b63\u37e3\u3663\u37e3\u3863\u3c63\u37e3");
                            for (var32 = 0; var32 < 7; ++var32) {
                                var44 = (var10001.charAt(var32) - 158 ^ 86) - 246 + 227;
                                var45 = (char)((var44 & 65408) >> 7 | var44 << 9);
                                var10001.setCharAt(var32, (char)((var44 & 65408) >> 7 | var44 << 9));
                            }
                            var10000 = var10001.toString();
                        }
                        var13 = var10000;
                        if (BlockEntityDebug.isSculk(var13)) {
                            return;
                        }
                        if (this.qd.ax() && this.df.containsKey(var11)) {
                            return;
                        }
                        this.df.put(var11, var13);
                        var38 = new StringBuilder("\u03a7\u02e7\u040f\u0477\u043f\u0427\u03b7\u01cf");
                        for (var34 = 0; var34 < 8; ++var34) {
                            var48 = var38.charAt(var34) - 231;
                            var51 = (char)(((((((var48 & 65532) >> 2 | var48 << 14) & 61440) >> 12 | ((var48 & 65532) >> 2 | var48 << 14) << 4) & 65504) >> 5 | ((((var48 & 65532) >> 2 | var48 << 14) & 61440) >> 12 | ((var48 & 65532) >> 2 | var48 << 14) << 4) << 11) + 3);
                            var38.setCharAt(var34, (char)(((((((var48 & 65532) >> 2 | var48 << 14) & 61440) >> 12 | ((var48 & 65532) >> 2 | var48 << 14) << 4) & 65504) >> 5 | ((((var48 & 65532) >> 2 | var48 << 14) & 61440) >> 12 | ((var48 & 65532) >> 2 | var48 << 14) << 4) << 11) + 3));
                        }
                        var36 = new StringBuilder(var38.toString()).append(var13);
                        var40 = 0;
                        var53 = new StringBuilder("\u06ea\u16ee\u46ef\u06ea\u86ea");
                        block36: while (true) {
                            var16 = -1570603421;
                            while (true) {
                                switch (((var16 ^ 1592708324 ^ 1028746041) - 1724078760 ^ 767579520) - 154030708 - 625830599) {
                                    default: {
                                        var38 = var53;
                                        if (var40 >= 2) ** GOTO lbl62
                                        var78 = var53.charAt(var40) - 234 + 150;
                                        var79 = (char)(((var78 & 0) >> 16 | var78 << 0) ^ 169 ^ 40);
                                        var53.setCharAt(var40, (char)(((var78 & 0) >> 16 | var78 << 0) ^ 169 ^ 40));
                                        ++var40;
                                        ** GOTO lbl111
lbl62:
                                        // 1 sources

                                        var16 = 1791234595;
                                        break;
                                    }
                                    case -164973946: {
                                        var38 = var53;
                                        if (var40 >= 2) ** GOTO lbl72
                                        var68 = var53.charAt(var40) + 225 ^ 64;
                                        var69 = (char)(((var68 & 0) >> 16 | var68 << 0) - 100 - 61);
                                        var53.setCharAt(var40, (char)(((var68 & 0) >> 16 | var68 << 0) - 100 - 61));
                                        ++var40;
                                        ** GOTO lbl113
lbl72:
                                        // 1 sources

                                        var16 = -1835493905;
                                        break;
                                    }
                                    case 1214147931: {
                                        var38 = var53;
                                        if (var40 < 5) {
                                            var63 = var53.charAt(var40) + 105 + 39;
                                            var10005 = (var63 & 65528) >> 3;
                                            var64 = ((var63 & 65528) >> 3 | var63 << 13) - 239;
                                            var91 = (((var63 & 65528) >> 3 | var63 << 13) - 239 & 65024) >> 9;
                                            var65 = (char)(((var10005 | var63 << 13) - 239 & 65024) >> 9 | ((var63 & 65528) >> 3 | var63 << 13) - 239 << 7);
                                            var53.setCharAt(var40, (char)(var91 | var64 << 7));
                                            ++var40;
                                            continue block36;
                                        }
                                        var16 = 1504751418;
                                    }
                                }
                                switch (((var16 + 148973975 ^ 153983782) + 876932775 ^ 603893929) + 1211438226 ^ 1815068982) {
                                    default: {
                                        var36 = var36.append(var38.toString()).append(var25);
                                        var40 = 0;
                                        var53 = new StringBuilder("\u0101\u00f5");
                                        break;
                                    }
                                    case -1186491062: {
                                        var36 = var36.append(var38.toString()).append(var24);
                                        var40 = 0;
                                        var53 = new StringBuilder("\uffac\uffa0");
                                        ** GOTO lbl113
                                    }
                                    case 1102281142: {
                                        var14 = var36.append(var38.toString()).append(var26).append(")");
                                        if (this.yb.ax() && var6 != null) {
                                            var53 = new StringBuilder("\u8157\u81f3\u81db\u81ff\u8191");
                                            for (var42 = 0; var42 < 5; ++var42) {
                                                var73 = var53.charAt(var42);
                                                var76 = (char)((((((var73 & 65532) >> 2 | var73 << 14) - 43 & 57344) >> 13 | ((var73 & 65532) >> 2 | var73 << 14) - 43 << 3) - 215 & 65532) >> 2 | ((((var73 & 65532) >> 2 | var73 << 14) - 43 & 57344) >> 13 | ((var73 & 65532) >> 2 | var73 << 14) - 43 << 3) - 215 << 14);
                                                var53.setCharAt(var42, (char)((((((var73 & 65532) >> 2 | var73 << 14) - 43 & 57344) >> 13 | ((var73 & 65532) >> 2 | var73 << 14) - 43 << 3) - 215 & 65532) >> 2 | ((((var73 & 65532) >> 2 | var73 << 14) - 43 & 57344) >> 13 | ((var73 & 65532) >> 2 | var73 << 14) - 43 << 3) - 215 << 14));
                                            }
                                            var14.append(var53.toString()).append(var6);
                                        }
                                        var15 = var14.toString();
                                        this.mc.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$hp$0(java.lang.String ), ()V)((BlockEntityDebug)this, (String)var15));
                                        return;
                                    }
                                }
lbl111:
                                // 2 sources

                                var16 = 1529792696;
                                continue;
lbl113:
                                // 2 sources

                                var16 = 328610612;
                            }
                            break;
                        }
                    }
                    case 1994253771: 
                }
                if (var7.hasNext()) {
                    block51: {
                        var8 = (Field)var7.next();
                        try {
                            var16 = 20777723;
                        }
                        catch (Exception var22) {
                            var16 = -69744419;
                            break block51;
                        }
                        block39: while (true) {
                            switch ((var16 - 2132715942 + 1561859507 - 1642085821 - 1275667109 ^ 1221478359) + 1413185773) {
                                case -843132322: {
                                    try {
                                        var8.setAccessible(true);
                                    }
                                    catch (Exception var21) {
                                        var16 = -69744419;
                                        break block39;
                                    }
                                    var16 = -1506670703;
                                    continue block39;
                                }
                                default: {
                                    try {
                                        var16 = 423786088;
                                        continue block39;
                                    }
                                    catch (Exception var20) {
                                        var16 = -1306848500;
                                        break block39;
                                    }
                                }
                                case 210405466: {
                                    try {
                                        if (class_2591.class.isAssignableFrom(var8.getType())) {
                                            var5 = (class_2591)var8.get(var1);
                                            continue block32;
                                        }
                                        var16 = 2045494746;
                                        continue block39;
                                    }
                                    catch (Exception var19) {
                                        var16 = -1306848500;
                                        break block39;
                                    }
                                }
                                case 896603967: {
                                    try {
                                        var11_19 = var8.get(var1);
                                        if (!(var11_19 instanceof class_2487)) continue block32;
                                        var6 = var9 = (class_2487)var11_19;
                                        continue block32;
                                    }
                                    catch (Exception var17) {
                                        var16 = -1306848500;
                                        break block39;
                                    }
                                }
                                case 1440237233: {
                                    try {
                                        if (var8.getType() == Integer.TYPE) {
                                            var4.add(var8.getInt(var1));
                                            continue block32;
                                        }
                                        var16 = -1066322673;
                                        continue block39;
                                    }
                                    catch (Exception var18) {
                                        var16 = -1306848500;
                                        ** break;
lbl172:
                                        // 1 sources

                                        break block39;
                                    }
                                }
                            }
                        }
                    }
                    switch ((var16 ^ 220380210 ^ 324903432 ^ 598216618) - 1542058245 - 1324326660 + 624829538) {
                        default: 
                    }
                    continue block32;
                }
                var16 = -1917848563;
            }
            break;
        }
    }

    public static KryptonColor zp(String var0, int var1) {
        StringBuilder var9 = null;
        int var4 = -150875246;
        String var2 = var0;
        int var3 = -1;
        var4 = switch ((var2.hashCode() - 1121447700 ^ 0x3725A719 ^ 0x6E84B98E ^ 0x212304E9) - 657821470 + 1043807489) {
            case -1903011700 -> 136834545;
            case -1079121838 -> 1698951097;
            case -523794023 -> -996605702;
            case -370212544 -> 1932346851;
            case 129294479 -> 1616150336;
            case 388629377 -> -539580242;
            case 778025572 -> -496478265;
            case 978914554 -> 786757598;
            case 1160809708 -> 1154411402;
            default -> -19843376;
        };
        block63: while (true) {
            StringBuilder var10002;
            int var10001;
            String var10000;
            switch ((var4 + 1336103350 + 2008853692 - 1124207964 ^ 0x331B293C) - 2028100117 + 814870881) {
                case -1889996618: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\uff5b\uff4b\uff5f\uff3b\uff33\uff6f\uff2b\uff3f\uff77\ufe8f\uff67\uff4b\uff73\uff77\uff63\uff5f");
                    var4 = -448992924;
                    break;
                }
                case -1838522049: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u045e\u046e\u045a\u043e\u0446\u048a\u044e\u043a\u0482\u02aa\u043e\u045a\u0446\u0472\u044e\u045a\u0482\u046e\u045a\u0436\u0416\u0482\u044e\u044a\u0462\u043e");
                    var4 = 940501977;
                    break;
                }
                case -1310225176: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u1b26\u1a26\u1b66\u1926\u19a6\u1c66\u1826\u1966\u1de6\u0e66\u1966\u1d26\u1c66\u1b66\u1826\u19a6\u1926");
                    var4 = -839590221;
                    break;
                }
                case -903198212: {
                    return new KryptonColor(138, 126, 166, var1);
                }
                case -739807265: {
                    return new KryptonColor(125, 125, 125, var1);
                }
                case -200858652: {
                    return new KryptonColor(255, 140, 140, var1);
                }
                case -137429455: {
                    return new KryptonColor(134, 0, 158, var1);
                }
                case 26208412: {
                    return new KryptonColor(255, 255, 255, var1);
                }
                case 199672105: {
                    return new KryptonColor(156, 91, 0, var1);
                }
                case 227342637: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u2e00\u2a00\u3100\u3600\u3400\u2500\u3200\u3900\u2700\u5d00\u3500\u3200\u2500\u2500\u3600\u2f00");
                    var4 = -1981253929;
                    break;
                }
                case 249514052: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u5863\u3863\u6063\u1863\u0863\u8063\uf862\u2063\u9063\uc061\u0863\u3063\u1863\u8863\u9063");
                    var4 = -738212376;
                    break;
                }
                case 384271492: {
                    return new KryptonColor(200, 91, 0, var1);
                }
                case 398326632: {
                    return new KryptonColor(35, 226, 0, var1);
                }
                case 840794518: {
                    return new KryptonColor(80, 80, 255, var1);
                }
                case 865956472: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u97e8\u77e8\uafe8\u57e8\u47e8\ucfe8\u37e8\u6fe8\udfe8\u0fe7\u97e8\ua7e8\u4fe8\u27e8\uc7e8\ubfe8\u37e8\ue7e8\uafe8\u57e8\ucfe8");
                    var4 = 1161091351;
                    break;
                }
                case 940136724: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u80f3\u80ef\u80f4\u80eb\u80e9\u80f8\u80e7\u80ec\u80fa\u80c0\u80eb\u80f4\u80ea\u80eb\u80f8\u80e5\u80e9\u80ee\u80eb\u80f9\u80fa");
                    var4 = -1096389017;
                    break;
                }
                case 972111017: {
                    return new KryptonColor(117, 0, 255, var1);
                }
                default: {
                    switch ((var3 - 1746692161 - 1463769288 ^ 0x773D2AEF) + 602234621 - 767726183 ^ 0x2816384A) {
                        case 95279328: {
                            var4 = -291086653;
                            continue block63;
                        }
                        case 95279329: {
                            var4 = -1660704138;
                            continue block63;
                        }
                        case 95279330: {
                            var4 = -1964067698;
                            continue block63;
                        }
                        case 95279331: {
                            var4 = -1429274471;
                            continue block63;
                        }
                        case 95279332: {
                            var4 = -405875986;
                            continue block63;
                        }
                        case 95279334: {
                            var4 = 754752331;
                            continue block63;
                        }
                        case 95279335: {
                            var4 = -489812021;
                            continue block63;
                        }
                        case 95279340: {
                            var4 = -826844150;
                            continue block63;
                        }
                        case 95279341: {
                            var4 = -988229024;
                            continue block63;
                        }
                    }
                    var4 = -157448362;
                    continue block63;
                }
                case 2001636743: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u08b0\u08f0\u0940\u0830\u0810\u0900\u0870\u08c0\u0920\u0d80\u0910\u08e0\u0930\u08a0\u0890\u0830\u0900\u0850\u0800\u0950\u09e0");
                    var4 = -930777301;
                    break;
                }
                case 2084550417: {
                    var10000 = var2;
                    var10001 = 0;
                    var10002 = new StringBuilder("\uffaf\uffab\uffb0\uffa7\uffa5\uffb4\uffa3\uffa8\uffb6\uff7c\uffb6\uffb4\uffa3\uffb2\uffb2\uffa7\uffa6\uffa1\uffa5\uffaa\uffa7\uffb5\uffb6");
                    var4 = 1369667632;
                }
            }
            block64: while (true) {
                switch (((var4 ^ 0x67E79B8B) - 1972633642 ^ 0x22BEABC8 ^ 0x19405FA3) - 607201596 ^ 0x6DC0208A) {
                    case -2037339997: {
                        var9 = var10002;
                        if (var10001 >= 17) {
                            var4 = 1111428034;
                            break block64;
                        }
                        int var63 = (var10002.charAt(var10001) ^ 0xBC) - 90;
                        char var66 = (char)((((((var63 & 0xC000) >> 14 | var63 << 2) & 0xFFE0) >> 5 | ((var63 & 0xC000) >> 14 | var63 << 2) << 11) & 0xFFF8) >> 3 | ((((var63 & 0xC000) >> 14 | var63 << 2) & 0xFFE0) >> 5 | ((var63 & 0xC000) >> 14 | var63 << 2) << 11) << 13);
                        var10002.setCharAt(var10001, (char)((((((var63 & 0xC000) >> 14 | var63 << 2) & 0xFFE0) >> 5 | ((var63 & 0xC000) >> 14 | var63 << 2) << 11) & 0xFFF8) >> 3 | ((((var63 & 0xC000) >> 14 | var63 << 2) & 0xFFE0) >> 5 | ((var63 & 0xC000) >> 14 | var63 << 2) << 11) << 13));
                        ++var10001;
                        var4 = -839590221;
                        continue block64;
                    }
                    case -1937137252: {
                        var9 = var10002;
                        if (var10001 >= 15) {
                            var4 = 18931086;
                            break block64;
                        }
                        char var58 = var10002.charAt(var10001);
                        int var107 = (var58 & 0xFFE0) >> 5;
                        int var59 = ((var58 & 0xFFE0) >> 5 | var58 << 11) - 105 + 182 + 48;
                        int var108 = (((var58 & 0xFFE0) >> 5 | var58 << 11) - 105 + 182 + 48 & 0xFFC0) >> 6;
                        var58 = (char)(((var107 | var58 << 11) - 105 + 182 + 48 & 0xFFC0) >> 6 | ((var58 & 0xFFE0) >> 5 | var58 << 11) - 105 + 182 + 48 << 10);
                        var10002.setCharAt(var10001, (char)(var108 | var59 << 10));
                        ++var10001;
                        var4 = -738212376;
                        continue block64;
                    }
                    case -1338061205: {
                        var9 = var10002;
                        if (var10001 >= 21) {
                            var4 = 1698767272;
                            break block64;
                        }
                        char var54 = var10002.charAt(var10001);
                        char var55 = (char)(((((var54 & 0xFFF0) >> 4 | var54 << 12) ^ 0x7A) - 130 ^ 0x3E) + 28);
                        var10002.setCharAt(var10001, (char)(((((var54 & 0xFFF0) >> 4 | var54 << 12) ^ 0x7A) - 130 ^ 0x3E) + 28));
                        ++var10001;
                        var4 = -930777301;
                        continue block64;
                    }
                    default: {
                        var9 = var10002;
                        if (var10001 >= 23) {
                            var4 = -1602267110;
                            break block64;
                        }
                        int var47 = var10002.charAt(var10001);
                        int var102 = (var47 & 0xE000) >> 13;
                        int var48 = (var47 & 0xE000) >> 13 | var47 << 3;
                        int var103 = (((var47 & 0xE000) >> 13 | var47 << 3) & 0xFFFF) >> 0;
                        var47 = ((var102 | var47 << 3) & 0xFFFF) >> 0 | ((var47 & 0xE000) >> 13 | var47 << 3) << 16;
                        var102 = ((var103 | var48 << 16) & 0xFFFC) >> 2;
                        int var50 = ((var103 | var48 << 16) & 0xFFFC) >> 2 | var47 << 14;
                        int var105 = ((((var103 | var48 << 16) & 0xFFFC) >> 2 | var47 << 14) & 0xFFFE) >> 1;
                        char var51 = (char)((((var102 | var47 << 14) & 0xFFFE) >> 1 | (((var103 | var48 << 16) & 0xFFFC) >> 2 | var47 << 14) << 15) + 190);
                        var10002.setCharAt(var10001, (char)((var105 | var50 << 15) + 190));
                        ++var10001;
                        var4 = 1369667632;
                        continue block64;
                    }
                    case -1061520499: {
                        var9 = var10002;
                        if (var10001 >= 26) {
                            var4 = -1637362782;
                            break block64;
                        }
                        int var43 = (var10002.charAt(var10001) - 225 - 178 ^ 0x9F) - 160;
                        char var44 = (char)((var43 & 0xFFFC) >> 2 | var43 << 14);
                        var10002.setCharAt(var10001, (char)((var43 & 0xFFFC) >> 2 | var43 << 14));
                        ++var10001;
                        var4 = 940501977;
                        continue block64;
                    }
                    case 525380695: {
                        var9 = var10002;
                        if (var10001 >= 21) {
                            var4 = 806394069;
                            break block64;
                        }
                        char var37 = var10002.charAt(var10001);
                        char var40 = (char)((((((var37 & 0xFFC0) >> 6 | var37 << 10) & 0xFFC0) >> 6 | ((var37 & 0xFFC0) >> 6 | var37 << 10) << 10) + 184 + 245 & 0x8000) >> 15 | ((((var37 & 0xFFC0) >> 6 | var37 << 10) & 0xFFC0) >> 6 | ((var37 & 0xFFC0) >> 6 | var37 << 10) << 10) + 184 + 245 << 1);
                        var10002.setCharAt(var10001, (char)((((((var37 & 0xFFC0) >> 6 | var37 << 10) & 0xFFC0) >> 6 | ((var37 & 0xFFC0) >> 6 | var37 << 10) << 10) + 184 + 245 & 0x8000) >> 15 | ((((var37 & 0xFFC0) >> 6 | var37 << 10) & 0xFFC0) >> 6 | ((var37 & 0xFFC0) >> 6 | var37 << 10) << 10) + 184 + 245 << 1));
                        ++var10001;
                        var4 = 1161091351;
                        continue block64;
                    }
                    case 1507981543: {
                        var9 = var10002;
                        if (var10001 >= 21) {
                            var4 = -819253087;
                            break block64;
                        }
                        char var31 = var10002.charAt(var10001);
                        char var34 = (char)((((((var31 & 0xC000) >> 14 | var31 << 2) & 0xFFFE) >> 1 | ((var31 & 0xC000) >> 14 | var31 << 2) << 15) - 90 - 179 & 0xFFFE) >> 1 | ((((var31 & 0xC000) >> 14 | var31 << 2) & 0xFFFE) >> 1 | ((var31 & 0xC000) >> 14 | var31 << 2) << 15) - 90 - 179 << 15);
                        var10002.setCharAt(var10001, (char)((((((var31 & 0xC000) >> 14 | var31 << 2) & 0xFFFE) >> 1 | ((var31 & 0xC000) >> 14 | var31 << 2) << 15) - 90 - 179 & 0xFFFE) >> 1 | ((((var31 & 0xC000) >> 14 | var31 << 2) & 0xFFFE) >> 1 | ((var31 & 0xC000) >> 14 | var31 << 2) << 15) - 90 - 179 << 15));
                        ++var10001;
                        var4 = -1096389017;
                        continue block64;
                    }
                    case 1922289815: {
                        var9 = var10002;
                        if (var10001 >= 16) {
                            var4 = 1417484717;
                            break block64;
                        }
                        char var25 = var10002.charAt(var10001);
                        char var28 = (char)(((((((var25 & '\u0000') >> 16 | var25 << 0) & 0xFE00) >> 9 | ((var25 & '\u0000') >> 16 | var25 << 0) << 7) + 3 & 0x8000) >> 15 | ((((var25 & '\u0000') >> 16 | var25 << 0) & 0xFE00) >> 9 | ((var25 & '\u0000') >> 16 | var25 << 0) << 7) + 3 << 1) ^ 0x59);
                        var10002.setCharAt(var10001, (char)(((((((var25 & '\u0000') >> 16 | var25 << 0) & 0xFE00) >> 9 | ((var25 & '\u0000') >> 16 | var25 << 0) << 7) + 3 & 0x8000) >> 15 | ((((var25 & '\u0000') >> 16 | var25 << 0) & 0xFE00) >> 9 | ((var25 & '\u0000') >> 16 | var25 << 0) << 7) + 3 << 1) ^ 0x59));
                        ++var10001;
                        var4 = -1981253929;
                        continue block64;
                    }
                    case 2135457272: {
                        var9 = var10002;
                        if (var10001 >= 16) {
                            var4 = -1706136526;
                            break block64;
                        }
                        char var19 = var10002.charAt(var10001);
                        char var22 = (char)(((((((var19 & 0xFFF0) >> 4 | var19 << 12) & 0xF800) >> 11 | ((var19 & 0xFFF0) >> 4 | var19 << 12) << 5) & 0xFFF8) >> 3 | ((((var19 & 0xFFF0) >> 4 | var19 << 12) & 0xF800) >> 11 | ((var19 & 0xFFF0) >> 4 | var19 << 12) << 5) << 13) + 51 + 100);
                        var10002.setCharAt(var10001, (char)(((((((var19 & 0xFFF0) >> 4 | var19 << 12) & 0xF800) >> 11 | ((var19 & 0xFFF0) >> 4 | var19 << 12) << 5) & 0xFFF8) >> 3 | ((((var19 & 0xFFF0) >> 4 | var19 << 12) & 0xF800) >> 11 | ((var19 & 0xFFF0) >> 4 | var19 << 12) << 5) << 13) + 51 + 100));
                        ++var10001;
                        var4 = -448992924;
                        continue block64;
                    }
                }
                break;
            }
            var3 = switch (var4 + 1470293010 - 2026803009 + 1560344551 + 1032866433 + 543278922 - 233830661) {
                case -1929886964 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 1;
                    }
                    yield var3;
                }
                case -1142423981 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 3;
                    }
                    yield var3;
                }
                case -837390016 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 5;
                    }
                    yield var3;
                }
                case -531333333 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 6;
                    }
                    yield var3;
                }
                default -> {
                    if (var10000.equals(var9.toString())) {
                        yield 4;
                    }
                    yield var3;
                }
                case 640012720 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 8;
                    }
                    yield var3;
                }
                case 708786464 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 7;
                    }
                    yield var3;
                }
                case 743882136 -> {
                    if (var10000.equals(var9.toString())) {
                        yield 0;
                    }
                    yield var3;
                }
                case 1526896159 -> var10000.equals(var9.toString()) ? 2 : var3;
            };
            var4 = -19843376;
        }
    }

    public static List hxr(Class var0) {
        int var7 = -1656287711;
        ArrayList<Field> var1 = new ArrayList<Field>();
        Class var2 = var0;
        block6: while (true) {
            var7 = -1932375794;
            while (true) {
                switch ((var7 + 53052960 ^ 0xA490221) - 87158747 + 832584377 + 1810253349 ^ 0x4983A8C5) {
                    case 1285115119: {
                        return var1;
                    }
                }
                if (var2 != null && var2 != Object.class) {
                    Field[] var3 = var2.getDeclaredFields();
                    int var4 = var3.length;
                    int var5 = 0;
                    block8: while (true) {
                        var7 = 1711234180;
                        while (true) {
                            switch (((var7 ^ 0x23C3BBBB) + 1190735795 ^ 0x6679B998 ^ 0x28F265BB) - 851855580 - 1409758051) {
                                default: {
                                    var2 = var2.getSuperclass();
                                    continue block6;
                                }
                                case 1022381714: 
                            }
                            if (var5 < var4) {
                                Field var6 = var3[var5];
                                if (!Modifier.isStatic(var6.getModifiers()) && !var6.isSynthetic()) {
                                    var1.add(var6);
                                }
                                ++var5;
                                continue block8;
                            }
                            var7 = -2009859986;
                        }
                        break;
                    }
                }
                var7 = 1667615462;
            }
            break;
        }
    }

    public static native void guard();

    private /* synthetic */ void lambda$hp$0(String var15) {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353((class_2561)class_2561.method_43470((String)var15), false);
        }
    }

    private /* synthetic */ void lambda$bur$0(String var7) {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353(class_2561.method_30163((String)var7), false);
        }
    }

    static {
        Loader.init(BlockEntityDebug.class);
    }
}

