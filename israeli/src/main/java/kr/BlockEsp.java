/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2561
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_2874
 *  net.minecraft.class_7923
 */
package kr;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr.BlockColorSetting;
import kr.BlockUpdateEvent;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.Notifications;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2874;
import net.minecraft.class_7923;

public class BlockEsp
extends Module {
    public NumberSetting jv;
    public BooleanSetting zv;
    public BlockColorSetting ue;
    public BooleanSetting notifyFind;
    public Map kfs;
    public Set tz;
    public ExecutorService hmv;
    public class_2874 esb;
    private final Set announced = Collections.newSetFromMap(new ConcurrentHashMap());

    public BlockEsp() {
        super("Block ESP", "Highlights specific blocks through walls", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Block ESP");
        String var2 = "Block ESP";
        boolean var11 = false;
        StringBuilder var27 = new StringBuilder("Highlights specific blocks through walls");
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 125.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        BooleanSetting var7 = new BooleanSetting("Tracers", false);
        boolean var17 = false;
        var27 = new StringBuilder("Draws a line from your crosshair to the block");
        this.zv = var7.aud("Draws a line from your crosshair to the block");
        var10001 = false;
        var10002 = new StringBuilder("Blocks");
        this.ue = new BlockColorSetting("Blocks");
        this.notifyFind = new BooleanSetting("Notify On Find", false);
        this.kfs = new ConcurrentHashMap();
        this.tz = ConcurrentHashMap.newKeySet();
        this.addSettings(this.jv, this.zv, this.ue, this.notifyFind);
        this.ue.onChanged(() -> {
            if (this.isEnabled()) {
                this.onEnable();
            }
        });
    }

    @Override
    public void onEnable() {
        int var3 = 1969791938;
        super.onEnable();
        this.hmv = Executors.newSingleThreadExecutor();
        this.kfs.clear();
        this.tz.clear();
        this.announced.clear();
        var3 = this.mc.field_1724 != null && this.mc.field_1687 != null ? -2140862072 : -660430227;
        switch ((var3 - 1331352385 - 279904412 ^ 0xAB62778 ^ 0x32F02CF8) - 698412026 - 570431251) {
            case -864273634: {
                this.esb = this.mc.field_1687.method_8597();
                Iterator var1 = WorldHelper.zo().iterator();
                block6: while (true) {
                    var3 = 1329513131;
                    while (true) {
                        switch ((var3 - 629190683 + 1931086874 ^ 0xC1DED87) + 477049139 + 1526157769 + 1557089445) {
                            case 1005674920: {
                                return;
                            }
                        }
                        if (var1.hasNext()) {
                            class_2818 var2 = (class_2818)var1.next();
                            this.rbu(var2);
                            continue block6;
                        }
                        var3 = 504177537;
                    }
                    break;
                }
            }
        }
    }

    @Override
    public void onDisable() {
        this.kfs.clear();
        this.tz.clear();
        this.announced.clear();
        if (this.hmv != null && !this.hmv.isShutdown()) {
            this.hmv.shutdownNow();
        }
        super.onDisable();
    }

    private void putFound(class_2338 var1, class_2248 var2) {
        this.kfs.put(var1, var2);
        try {
            if (this.notifyFind != null && this.notifyFind.ax() && this.announced.add(var1)) {
                String var3 = class_7923.field_41175.method_10221((Object)var2).toString();
                int var4 = var1.method_10263();
                int var5 = var1.method_10264();
                int var6 = var1.method_10260();
                this.mc.execute(() -> {
                    if (this.mc.field_1724 != null) {
                        this.mc.field_1724.method_7353(class_2561.method_30163((String)("\u00a7e[BlockESP] \u00a7ffound " + var3 + " at " + var4 + ", " + var5 + ", " + var6)), false);
                    }
                    Notifications.lyi("BlockESP", var3 + " at " + var4 + ", " + var5 + ", " + var6);
                });
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @EventHandler
    public void fu(WorldTickEvent var1) {
        if (this.mc.field_1687 != null) {
            class_2874 var2 = this.mc.field_1687.method_8597();
            if (this.esb != var2) {
                this.onEnable();
            }
            this.esb = var2;
        }
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        class_1923 var2 = new class_1923(var1.jn.method_11523(), var1.jn.method_11524());
        class_2818 var3 = this.mc.field_1687.method_8497(var2.field_9181, var2.field_9180);
        this.rbu(var3);
    }

    @EventHandler
    public void sdw(BlockUpdateEvent var1) {
        int var10 = -296381482;
        Set var2 = this.ue.lol();
        if (!var2.isEmpty()) {
            boolean var9;
            int var3 = var1.ae.method_10263();
            int var4 = var1.ae.method_10264();
            int var5 = var1.ae.method_10260();
            class_2248 var6 = var1.fra.method_26204();
            class_2248 var7 = var1.mj.method_26204();
            boolean var8 = var2.contains(var7) && !var2.contains(var6);
            boolean bl = var9 = !var8 && !var2.contains(var7) && var2.contains(var6);
            var10 = !var8 ? (var9 ? 938666978 : 1454854233) : 938666978;
            while (true) {
                switch ((var10 ^ 0x4E8D1D28 ^ 0xA488055 ^ 0x1C5743CC ^ 0x64ADAF0A) + 1153802463 ^ 0x4A254E32) {
                    case -446133005: {
                        return;
                    }
                }
                this.hmv.submit(() -> {
                    int var12 = 1832573709;
                    class_2338 var6x = new class_2338(var3, var4, var5);
                    if (var8) {
                        this.putFound(var6x, var7);
                        var12 = 582013286;
                    } else {
                        var12 = 272017139;
                    }
                    while (true) {
                        switch ((var12 - 1378275793 + 1756116153 - 118828968 ^ 0x37B430CA) - 481334784 - 953956878) {
                            case -1341627298: {
                                int var7x = -1;
                                block14: while (true) {
                                    var12 = 2141079577;
                                    block15: while (true) {
                                        switch (var12 + 1230322928 - 378952422 + 177422160 - 352480230 - 2119482058 - 1402574348) {
                                            case -704664393: {
                                                if (var7x <= 1) {
                                                    int var8x = -1;
                                                    block16: while (true) {
                                                        var12 = -366694736;
                                                        while (true) {
                                                            switch (var12 + 713950036 + 1252571705 + 1494286663 - 1490178745 ^ 0x4C169656 ^ 0x44CCD488) {
                                                                case 472125487: {
                                                                    ++var7x;
                                                                    continue block14;
                                                                }
                                                            }
                                                            if (var8x <= 1) {
                                                                int var9x = -1;
                                                                while (true) {
                                                                    var12 = -364157516;
                                                                    block19: while (true) {
                                                                        switch ((var12 ^ 0x61E7EF4B) - 989123524 - 744691541 + 739754254 + 2003506539 ^ 0x7453571) {
                                                                            case -1064156370: {
                                                                                if (var9x <= 1) {
                                                                                    if (var7x == 0 && var8x == 0 && var9x == 0) break block19;
                                                                                    var12 = 565229197;
                                                                                    continue block19;
                                                                                }
                                                                                var12 = 2057124196;
                                                                                continue block19;
                                                                            }
                                                                            case 1356920062: {
                                                                                ++var8x;
                                                                                continue block16;
                                                                            }
                                                                            default: {
                                                                                class_2338 var10x = new class_2338(var3 + var7x, var4 + var8x, var5 + var9x);
                                                                                if (!this.kfs.containsKey(var10x)) break block19;
                                                                                class_2248 var11x = (class_2248)this.kfs.get(var10x);
                                                                                this.kfs.put(var10x, var11x);
                                                                                break block19;
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                    ++var9x;
                                                                }
                                                            }
                                                            var12 = -1618417962;
                                                        }
                                                        break;
                                                    }
                                                }
                                                var12 = -835355813;
                                                continue block15;
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                return;
                            }
                        }
                        this.kfs.remove(var6x);
                        var12 = 582013286;
                    }
                });
                var10 = 1454854233;
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        this.vpn(var1);
    }

    public void rbu(class_2818 var1) {
        this.hmv.submit(() -> {
            Set var2;
            int var17 = 1776186255;
            if (this.isEnabled() && !(var2 = this.ue.lol()).isEmpty()) {
                class_1923 var3 = var1.method_12004();
                this.tz.add(var3);
                class_2826[] var4 = var1.method_12006();
                int var5 = var1.method_32891();
                int var6 = var3.method_8326();
                int var7 = var3.method_8328();
                int var8 = 0;
                block12: while (true) {
                    var17 = 1483270696;
                    while (true) {
                        switch ((var17 + 1926454867 - 245684357 ^ 0x1EA976AE ^ 0x39C70EC) - 1732889009 - 900886654) {
                            case 21955166: {
                                this.wcq(var3.field_9181 - 1, var3.field_9180);
                                this.wcq(var3.field_9181 + 1, var3.field_9180);
                                this.wcq(var3.field_9181, var3.field_9180 - 1);
                                this.wcq(var3.field_9181, var3.field_9180 + 1);
                                return;
                            }
                        }
                        if (var8 < var4.length) {
                            class_2826 var9 = var4[var8];
                            var17 = var9 != null && !var9.method_38292() ? -444542287 : -1898191405;
                            while (true) {
                                switch ((var17 + 2134940812 - 227873631 - 1706815035 ^ 0x2BAD4AC8 ^ 0x4082A88B) - 1427686070) {
                                    default: {
                                        ++var8;
                                        continue block12;
                                    }
                                    case 1162267946: 
                                }
                                int var10 = var5 + var8 << 4;
                                for (int var11 = 0; var11 < 16; ++var11) {
                                    int var12 = 0;
                                    var17 = -1565326622;
                                    block16: while (true) {
                                        switch (((var17 ^ 0x6EFB3D67) - 1314630663 ^ 0x1F909C93) - 870313203 + 757817355 - 1681790583) {
                                            default: {
                                                if (var12 < 16) {
                                                    int var13 = 0;
                                                    var17 = -1361335899;
                                                    block17: while (true) {
                                                        switch (((var17 ^ 0x27B0EFD3) + 0xD1FD1DF + 1734272793 ^ 0x7B23596E) - 51526232 - 1511814938) {
                                                            default: {
                                                                if (var13 < 16) {
                                                                    class_2680 var14 = var9.method_12254(var11, var12, var13);
                                                                    class_2248 var15 = var14.method_26204();
                                                                    if (var2.contains(var15)) {
                                                                        class_2338 var16 = new class_2338(var6 + var11, var10 + var12, var7 + var13);
                                                                        this.putFound(var16, var15);
                                                                    }
                                                                    ++var13;
                                                                    var17 = -1361335899;
                                                                    continue block17;
                                                                }
                                                                var17 = 2052422089;
                                                                continue block17;
                                                            }
                                                            case 1276667146: 
                                                        }
                                                        break;
                                                    }
                                                    ++var12;
                                                    var17 = -1565326622;
                                                    continue block16;
                                                }
                                                var17 = -1265957265;
                                                continue block16;
                                            }
                                            case 680620083: 
                                        }
                                        break;
                                    }
                                }
                                var17 = -1898191405;
                            }
                        }
                        var17 = 525317377;
                    }
                    break;
                }
            }
        });
    }

    public void wcq(int var1, int var2) {
        int var7 = -2047022389;
        class_1923 var3 = new class_1923(var1, var2);
        if (this.tz.contains(var3)) {
            Iterator var4 = this.kfs.entrySet().iterator();
            block3: while (true) {
                var7 = -1251692778;
                while (true) {
                    switch ((var7 + 1743039583 - 1704518928 - 1572513382 ^ 0x1C0D071D) + 1139133128 - 881003058) {
                        default: {
                            return;
                        }
                        case 1432062328: 
                    }
                    if (var4.hasNext()) {
                        Map.Entry var5 = var4.next();
                        class_2338 var6 = (class_2338)var5.getKey();
                        if (var6.method_10263() >> 4 != var1 || var6.method_10260() >> 4 != var2) continue block3;
                        this.kfs.put(var6, var5.getValue());
                        continue block3;
                    }
                    var7 = 933515499;
                }
                break;
            }
        }
    }

    public KryptonColor ydu(class_2248 var1, int var2) {
        KryptonColor var3 = this.ue.gps(var1);
        if (var3 != null) {
            return new KryptonColor(var3.kfl, var3.smq, var3.gx, var2);
        }
        int var4 = class_7923.field_41175.method_10221((Object)var1).hashCode();
        Random var5 = new Random(var4);
        int var6 = 100 + var5.nextInt(156);
        int var7 = 100 + var5.nextInt(156);
        int var8 = 100 + var5.nextInt(156);
        return new KryptonColor(var6, var7, var8, var2);
    }

    public void vpn(WorldRenderEvent var1) {
        int var14 = -1362623201;
        var14 = this.mc.field_1687 != null && this.mc.field_1724 != null && !this.kfs.isEmpty() ? 341541594 : -1146160779;
        switch (var14 + 362549411 + 1862208956 - 568238192 ^ 0x573F426E ^ 0x1D0EAF5D ^ 0x66B53BAA) {
            case 854565373: {
                return;
            }
        }
        int var2 = this.mc.field_1690.method_38521();
        int var3 = this.mc.field_1724.method_31477() >> 4;
        int var4 = this.mc.field_1724.method_31479() >> 4;
        int var5 = this.jv.fzg();
        boolean var6 = this.zv.ax();
        Iterator var7 = this.kfs.entrySet().iterator();
        block6: while (true) {
            var14 = 186023737;
            while (true) {
                switch ((var14 - 2038557413 - 1042220476 - 368348746 ^ 0x7B1FAF65) - 1262503281 + 1597324024) {
                    case -2128911080: {
                        return;
                    }
                }
                if (var7.hasNext()) {
                    Map.Entry var8 = var7.next();
                    class_2338 var9 = (class_2338)var8.getKey();
                    int var10 = var9.method_10263() >> 4;
                    int var11 = var9.method_10260() >> 4;
                    if (Math.abs(var10 - var3) > var2 || Math.abs(var11 - var4) > var2) continue block6;
                    class_2248 var12 = (class_2248)var8.getValue();
                    KryptonColor var13 = this.ydu(var12, var5);
                    var1.xhi.vqo(var9.method_10263(), var9.method_10264(), var9.method_10260(), var9.method_10263() + 1, var9.method_10264() + 1, var9.method_10260() + 1, var13, var13, EspStyle.kg, 0);
                    if (!var6) continue block6;
                    var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, (double)var9.method_10263() + 0.5, (double)var9.method_10264() + 0.5, (double)var9.method_10260() + 0.5, this.ydu(var12, 255));
                    continue block6;
                }
                var14 = -472956961;
            }
            break;
        }
    }
}

