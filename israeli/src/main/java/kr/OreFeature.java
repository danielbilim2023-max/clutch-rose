/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1959
 *  net.minecraft.class_2246
 *  net.minecraft.class_2975
 *  net.minecraft.class_3037
 *  net.minecraft.class_3124
 *  net.minecraft.class_5317
 *  net.minecraft.class_5321
 *  net.minecraft.class_5363
 *  net.minecraft.class_5539
 *  net.minecraft.class_5868
 *  net.minecraft.class_5875
 *  net.minecraft.class_6016
 *  net.minecraft.class_6017
 *  net.minecraft.class_6122
 *  net.minecraft.class_6793
 *  net.minecraft.class_6795
 *  net.minecraft.class_6796
 *  net.minecraft.class_6797
 *  net.minecraft.class_6799
 *  net.minecraft.class_6816
 *  net.minecraft.class_6880
 *  net.minecraft.class_6885
 *  net.minecraft.class_7145
 *  net.minecraft.class_7225$class_7226
 *  net.minecraft.class_7225$class_7874
 *  net.minecraft.class_7510
 *  net.minecraft.class_7510$class_6827
 *  net.minecraft.class_7887
 *  net.minecraft.class_7924
 */
package kr;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import kr.BlockEntry;
import kr.KryptonColor;
import net.minecraft.class_1959;
import net.minecraft.class_2246;
import net.minecraft.class_2975;
import net.minecraft.class_3037;
import net.minecraft.class_3124;
import net.minecraft.class_5317;
import net.minecraft.class_5321;
import net.minecraft.class_5363;
import net.minecraft.class_5539;
import net.minecraft.class_5868;
import net.minecraft.class_5875;
import net.minecraft.class_6016;
import net.minecraft.class_6017;
import net.minecraft.class_6122;
import net.minecraft.class_6793;
import net.minecraft.class_6795;
import net.minecraft.class_6796;
import net.minecraft.class_6797;
import net.minecraft.class_6799;
import net.minecraft.class_6816;
import net.minecraft.class_6880;
import net.minecraft.class_6885;
import net.minecraft.class_7145;
import net.minecraft.class_7225;
import net.minecraft.class_7510;
import net.minecraft.class_7887;
import net.minecraft.class_7924;

public class OreFeature {
    public static List<BlockEntry> ncd;
    public int tuj;
    public int dy;
    public class_6017 emg;
    public class_6122 oug;
    public class_5868 feb;
    public float mwl;
    public float rkj;
    public int xbn;
    public KryptonColor kfp;
    public boolean oou;

    private static Object gfd(Object var0, String var1) {
        try {
            Field var2 = var0.getClass().getDeclaredField(var1);
            var2.setAccessible(true);
            return var2.get(var0);
        }
        catch (Exception var3) {
            throw new RuntimeException(var3);
        }
    }

    public OreFeature(class_6796 var1, int var2, int var3, KryptonColor var4, int var5, int var6) {
        int var10 = -595016443;
        this.emg = class_6016.method_34998((int)1);
        this.mwl = 1.0f;
        this.tuj = var2;
        this.dy = var3;
        this.kfp = var4;
        this.feb = new class_5868(null, class_5539.method_39034((int)var5, (int)var6));
        Iterator var7 = var1.comp_335().iterator();
        block10: while (true) {
            var10 = 377962459;
            block11: while (true) {
                switch (((var10 ^ 0x23985D12 ^ 0x2FD5A72) - 1396561439 - 1347044951 ^ 0x6863E468) - 117016005) {
                    default: {
                        if (var7.hasNext()) {
                            class_6797 var12 = (class_6797)var7.next();
                            if (var12 instanceof class_6793) {
                                this.emg = (class_6017)OreFeature.gfd(var12, "count");
                                var10 = 515404196;
                            } else {
                                var10 = 1449031648;
                            }
                            block12: while (true) {
                                switch (var10 - 1659984372 - 9291714 - 1956493618 + 325159698 ^ 0x1CD6AD97 ^ 0x14A6A42E) {
                                    case -1714216525: {
                                        if (var12 instanceof class_6795) {
                                            this.oug = (class_6122)OreFeature.gfd(var12, "height");
                                            break;
                                        }
                                        var10 = 529593308;
                                        continue block12;
                                    }
                                    default: {
                                        continue block10;
                                    }
                                    case 1386589631: {
                                        if (!(var12 instanceof class_6799)) break;
                                        this.mwl = ((Integer)OreFeature.gfd(var12, "chance")).intValue();
                                    }
                                }
                                var10 = 515404196;
                            }
                        }
                        var10 = -1994025061;
                        continue block11;
                    }
                    case 1709312808: 
                }
                break;
            }
            break;
        }
        class_3037 class_30372 = ((class_2975)var1.comp_334().comp_349()).comp_333();
        if (class_30372 instanceof class_3124) {
            class_3124 var8 = (class_3124)class_30372;
            this.rkj = var8.field_29064;
            this.xbn = var8.field_13723;
            var10 = 1522285151;
            block13: while (true) {
                switch ((var10 + 1606238489 ^ 0x6D7BA457 ^ 0x7ADA256B) + 401424400 - 1656887425 + 1912595890) {
                    case -721156219: {
                        if (((class_2975)var1.comp_334().comp_349()).comp_332() instanceof class_5875) {
                            this.oou = true;
                        }
                        var10 = -1318535965;
                        continue block13;
                    }
                }
                break;
            }
            return;
        }
        String var9 = String.valueOf(var1);
        StringBuilder var10000 = new StringBuilder();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("config for ");
        var10000 = var10000.append("config for ").append(var9);
        var10001 = false;
        var10002 = new StringBuilder("is not OreFeatureConfig.class");
        throw new IllegalStateException(var10000.append("is not OreFeatureConfig.class").toString());
    }

    public static Map buz() {
        class_7225.class_7874 var0 = class_7887.method_46817();
        class_7225.class_7226 var1 = var0.method_46762(class_7924.field_41245);
        Map var2 = ((class_7145)var0.method_46762(class_7924.field_41250).method_46747(class_5317.field_25050).comp_349()).method_45546().comp_1014();
        HashMap var3 = new HashMap();
        class_5363 var4 = (class_5363)var2.get(class_5363.field_25412);
        Set var5 = var4.comp_1013().method_12098().method_28443();
        List var6 = var5.stream().toList();
        List var7 = class_7510.method_44210(var6, var0x -> ((class_1959)var0x.comp_349()).method_30970().method_30983(), (boolean)true);
        HashMap var8 = new HashMap();
        OreFeature.ysc(var8, var7, var1, class_6816.field_36070, 6, new KryptonColor(47, 44, 54), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36069, 6, new KryptonColor(47, 44, 54), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36072, 6, new KryptonColor(236, 173, 119), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36073, 6, new KryptonColor(236, 173, 119), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36071, 6, new KryptonColor(236, 173, 119), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36075, 6, new KryptonColor(247, 229, 30), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36076, 6, new KryptonColor(247, 229, 30), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36074, 6, new KryptonColor(247, 229, 30), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36077, 6, new KryptonColor(245, 7, 23), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36039, 6, new KryptonColor(245, 7, 23), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36040, 6, new KryptonColor(33, 244, 255), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36042, 6, new KryptonColor(33, 244, 255), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36041, 6, new KryptonColor(33, 244, 255), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_45664, 6, new KryptonColor(33, 244, 255), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36043, 6, new KryptonColor(8, 26, 189), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36044, 6, new KryptonColor(8, 26, 189), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36049, 6, new KryptonColor(239, 151, 0), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36050, 6, new KryptonColor(239, 151, 0), -64, 384);
        OreFeature.ysc(var8, var7, var1, class_6816.field_36046, 6, new KryptonColor(27, 209, 45), -64, 384);
        var6.forEach(var2x -> {
            var3.put(var2x.method_40230().get(), new ArrayList());
            Stream<class_6796> var10000 = ((class_1959)var2x.comp_349()).method_30970().method_30983().stream().flatMap(class_6885::method_40239).map(class_6880::comp_349);
            Objects.requireNonNull(var8);
            var10000.filter(var8::containsKey).forEach(var3x -> ((ArrayList)var3.get(var2x.method_40230().get())).add(var8.get(var3x)));
        });
        class_5363 var9 = (class_5363)var2.get(class_5363.field_25413);
        Set var10 = var9.comp_1013().method_12098().method_28443();
        List var11 = var10.stream().toList();
        List var12 = class_7510.method_44210(var11, var0x -> ((class_1959)var0x.comp_349()).method_30970().method_30983(), (boolean)true);
        HashMap var13 = new HashMap();
        OreFeature.ysc(var13, var12, var1, class_6816.field_36056, 7, new KryptonColor(255, 200, 0), 0, 128);
        OreFeature.ysc(var13, var12, var1, class_6816.field_36054, 7, new KryptonColor(255, 200, 0), 0, 128);
        OreFeature.ysc(var13, var12, var1, class_6816.field_36048, 7, new KryptonColor(130, 98, 83), 0, 128);
        OreFeature.ysc(var13, var12, var1, class_6816.field_36047, 7, new KryptonColor(130, 98, 83), 0, 128);
        OreFeature.ysc(var13, var12, var1, class_6816.field_36057, 7, new KryptonColor(230, 225, 215), 0, 128);
        OreFeature.ysc(var13, var12, var1, class_6816.field_36055, 7, new KryptonColor(230, 225, 215), 0, 128);
        var11.forEach(var2x -> {
            var3.put(var2x.method_40230().get(), new ArrayList());
            Stream<class_6796> var10000 = ((class_1959)var2x.comp_349()).method_30970().method_30983().stream().flatMap(class_6885::method_40239).map(class_6880::comp_349);
            Objects.requireNonNull(var13);
            var10000.filter(var13::containsKey).forEach(var3x -> ((ArrayList)var3.get(var2x.method_40230().get())).add(var13.get(var3x)));
        });
        return var3;
    }

    public static void ysc(Map var0, List var1, class_7225.class_7226 var2, class_5321 var3, int var4, KryptonColor var5, int var6, int var7) {
        try {
            class_6796 var8 = (class_6796)var2.method_46747(var3).comp_349();
            int var9 = ((class_7510.class_6827)var1.get(var4)).comp_304().applyAsInt(var8);
            OreFeature var10 = new OreFeature(var8, var4, var9, var5, var6, var7);
            var0.put(var8, var10);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    static {
        BlockEntry[] var10000 = new BlockEntry[11];
        boolean var10003 = false;
        StringBuilder var10004 = new StringBuilder("Coal Ore");
        var10000[0] = new BlockEntry("Coal Ore", new KryptonColor(47, 44, 54), class_2246.field_10418);
        var10003 = false;
        var10004 = new StringBuilder("Iron Ore");
        var10000[1] = new BlockEntry("Iron Ore", new KryptonColor(236, 173, 119), class_2246.field_10212);
        var10003 = false;
        var10004 = new StringBuilder("Gold Ore");
        var10000[2] = new BlockEntry("Gold Ore", new KryptonColor(247, 229, 30), class_2246.field_10571);
        var10003 = false;
        var10004 = new StringBuilder("Diamond Ore");
        var10000[3] = new BlockEntry("Diamond Ore", new KryptonColor(33, 244, 255), class_2246.field_10442);
        var10003 = false;
        var10004 = new StringBuilder("Emerald Ore");
        var10000[4] = new BlockEntry("Emerald Ore", new KryptonColor(27, 209, 45), class_2246.field_10013);
        var10003 = false;
        var10004 = new StringBuilder("Lapis Ore");
        var10000[5] = new BlockEntry("Lapis Ore", new KryptonColor(8, 26, 189), class_2246.field_10090);
        var10003 = false;
        var10004 = new StringBuilder("Redstone Ore");
        var10000[6] = new BlockEntry("Redstone Ore", new KryptonColor(245, 7, 23), class_2246.field_10080);
        var10003 = false;
        var10004 = new StringBuilder("Copper Ore");
        var10000[7] = new BlockEntry("Copper Ore", new KryptonColor(239, 151, 0), class_2246.field_27120);
        var10003 = false;
        var10004 = new StringBuilder("Nether Gold Ore");
        var10000[8] = new BlockEntry("Nether Gold Ore", new KryptonColor(255, 200, 0), class_2246.field_23077);
        var10003 = false;
        var10004 = new StringBuilder("Ancient Debris");
        var10000[9] = new BlockEntry("Ancient Debris", new KryptonColor(130, 98, 83), class_2246.field_22109);
        var10003 = false;
        var10004 = new StringBuilder("Nether Quartz Ore");
        var10000[10] = new BlockEntry("Nether Quartz Ore", new KryptonColor(230, 225, 215), class_2246.field_10213);
        ncd = Arrays.asList(var10000);
    }
}

