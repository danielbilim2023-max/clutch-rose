/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2676
 */
package kr;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import kr.BooleanSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.Notifications;
import kr.PacketReceiveEvent;
import kr.RenderState;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2676;

public class PrimeChunkFinder
extends Module {
    public static int ach = 5;
    public static long lqq = 1000L;
    public static int crt = 50;
    public BooleanSetting zv;
    public ConcurrentHashMap<class_1923, Integer> doa;
    public ConcurrentHashMap<class_1923, Long> hu;
    public Set pvh;
    public Set gl;

    public PrimeChunkFinder() {
        super("Prime Chunk Finder", "ChunkFinder prime version", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Prime Chunk Finder");
        String var2 = "Prime Chunk Finder";
        boolean var7 = false;
        StringBuilder var19 = new StringBuilder("ChunkFinder prime version");
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        BooleanSetting var5 = new BooleanSetting("Tracers", true);
        boolean var11 = false;
        var19 = new StringBuilder("Draw a line to each flagged chunk");
        this.zv = var5.aud("Draw a line to each flagged chunk");
        this.doa = new ConcurrentHashMap();
        this.hu = new ConcurrentHashMap();
        this.pvh = ConcurrentHashMap.newKeySet();
        this.gl = ConcurrentHashMap.newKeySet();
        this.addSettings(this.zv);
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.doa.clear();
        this.hu.clear();
        this.pvh.clear();
        this.gl.clear();
    }

    public int whs(class_1923 var1) {
        return var1.field_9181 * 16 + 8;
    }

    public int ucj(class_1923 var1) {
        return var1.field_9180 * 16 + 8;
    }

    public void hmq(class_1923 var1) {
        int var5 = 831882015;
        int var2 = -3;
        block6: while (true) {
            var5 = 1287036718;
            while (true) {
                switch (((var5 ^ 0x4D9DD2A5 ^ 0x560460D8) + 1018135859 ^ 0x1C03037E) + 776848956 - 1366188433) {
                    case -1981347827: {
                        return;
                    }
                }
                if (var2 <= 3) {
                    int var3 = -3;
                    block8: while (true) {
                        var5 = -2012735608;
                        while (true) {
                            switch (((var5 + 961212578 ^ 0x72544547) - 1894632397 + 521668188 ^ 0x2B885979) - 658298975) {
                                default: {
                                    ++var2;
                                    continue block6;
                                }
                                case 595396134: 
                            }
                            if (var3 <= 3) {
                                class_1923 var4 = new class_1923(var1.field_9181 + var2, var1.field_9180 + var3);
                                this.pvh.add(var4);
                                this.hu.remove(var4);
                                ++var3;
                                continue block8;
                            }
                            var5 = 264208639;
                        }
                        break;
                    }
                }
                var5 = 1875683476;
            }
            break;
        }
    }

    @EventHandler
    public void mia(PacketReceiveEvent var1) {
        int var4;
        class_2676 var2;
        class_1923 var5;
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2676 && !this.pvh.contains(var5 = new class_1923((var2 = (class_2676)class_25962).method_11558(), var2.method_11554())) && (var4 = this.doa.merge(var5, 1, Integer::sum).intValue()) >= 5) {
            this.hu.putIfAbsent(var5, System.currentTimeMillis());
        }
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        block26: {
            var18 = -523802307;
            if (this.mc.field_1724 == null) break block26;
            var2 = this.mc.field_1724.method_18798();
            var3 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350) * 20.0;
            if (var3 > 10.0) {
                var10001 = new StringBuilder("\ufffc\u1ffe\ubffe\ubffe\u9ffe\udff7\u1ff4\ubff6\u5ff6\udff8\u5fff\u1ff4\udffe\u1ffe\ue020");
                for (var10000 = 0; var10000 < 15; ++var10000) {
                    var35 = var10001.charAt(var10000);
                    var36 = (char)((((var35 & 57344) >> 13 | var35 << 3) + 74 + 58 ^ 138) - 142);
                    var10001.setCharAt(var10000, (char)((((var35 & 57344) >> 13 | var35 << 3) + 74 + 58 ^ 138) - 142));
                }
                var5 = String.format(var10001.toString(), new Object[]{var3});
                if (var3 > 18.0) {
                    var15 = var5;
                    var25 = new StringBuilder().append(var15);
                    var38 = new StringBuilder("\u001e\u001e\u001e\u001e\u001e\u001e\u001e\u001e\u001e\u001e\u00a7[Kbow\u001eZow`\u001d");
                    for (var30 = 0; var30 < 22; ++var30) {
                        var38.setCharAt(var30, (char)((var38.charAt(var30) ^ 7) + 96 - 9 + 121 - 201));
                    }
                    var5 = var25.append(var38.toString()).toString();
                }
                this.mc.field_1724.method_7353((class_2561)class_2561.method_43470((String)var5), true);
            }
            var18 = 184891975;
            block15: while (true) {
                switch ((var18 + 318984174 + 1152772657 ^ 1499407584 ^ 1421233127) - 1723269004 - 1626487867) {
                    case -1481777254: {
                        if (this.hu.isEmpty()) {
                            return;
                        }
                        var18 = -1073714077;
                        continue block15;
                    }
                    case 78871830: {
                        var19 = System.currentTimeMillis();
                        var7 = this.hu.entrySet().iterator();
                        block16: while (true) {
                            var18 = -811386543;
                            block17: while (true) {
                                switch (var18 - 86879214 + 1481527154 + 1061601304 - 864146613 - 1236918642 - 141136060) {
                                    case -597338614: {
                                        if (!var7.hasNext()) ** GOTO lbl103
                                        var8 = var7.next();
                                        if (var19 - var8.getValue() < 1000L) continue block16;
                                        var7.remove();
                                        var9 = var8.getKey();
                                        if (!this.pvh.add(var9)) continue block16;
                                        var10 = ThreadLocalRandom.current().nextInt(-1, 2);
                                        var11 = ThreadLocalRandom.current().nextInt(-1, 2);
                                        var12 = new class_1923(var9.field_9181 + var10, var9.field_9180 + var11);
                                        this.gl.add(var12);
                                        var13 = this.whs(var12);
                                        var14 = this.ucj(var12);
                                        var32 = new StringBuilder("\u0004\u0110\u00c8\u00e8\u00ac\ufe87\uff9f\u00c0\u0128\u00f0\u00d8\ufe87\uffb7\u00c8\u00f0\u00a4\u00ac\u0110");
                                        for (var26 = 0; var26 < 18; ++var26) {
                                            var41 = var32.charAt(var26);
                                            var54 = (var41 & 65532) >> 2;
                                            var42 = ((var41 & 65532) >> 2 | var41 << 14) - 228 + 182;
                                            var55 = (((var41 & 65532) >> 2 | var41 << 14) - 228 + 182 & 65534) >> 1;
                                            var41 = (char)((((var54 | var41 << 14) - 228 + 182 & 65534) >> 1 | ((var41 & 65532) >> 2 | var41 << 14) - 228 + 182 << 15) + 103);
                                            var32.setCharAt(var26, (char)((var55 | var42 << 15) + 103));
                                        }
                                        var28 = var32.toString();
                                        var17 = var14;
                                        var16 = var13;
                                        var32 = new StringBuilder();
                                        var45 = 0;
                                        var51 = new StringBuilder("\uffe9\uffcf\ufe21");
                                        block19: while (true) {
                                            var18 = 848879256;
                                            while (true) {
                                                switch ((var18 - 1204970166 + 315655616 ^ 1544007813) + 1017563564 + 2046272581 + 1045297153) {
                                                    case -1770186983: {
                                                        var46 = var51;
                                                        if (var45 < 3) {
                                                            var62 = (var51.charAt(var45) ^ 251) + 67 ^ 164;
                                                            var63 = (char)(((var62 & 65535) >> 0 | var62 << 16) + 103);
                                                            var51.setCharAt(var45, (char)(((var62 & 65535) >> 0 | var62 << 16) + 103));
                                                            ++var45;
                                                            continue block19;
                                                        }
                                                        var18 = 2112466566;
                                                        break;
                                                    }
                                                    default: {
                                                        var46 = var51;
                                                        if (var45 >= 4) ** GOTO lbl91
                                                        var57 = var51.charAt(var45) - 224 ^ 45;
                                                        var10006 = (var57 & 65472) >> 6;
                                                        var58 = (var57 & 65472) >> 6 | var57 << 10;
                                                        var67 = (((var57 & 65472) >> 6 | var57 << 10) & 32768) >> 15;
                                                        var59 = (char)((((var10006 | var57 << 10) & 32768) >> 15 | ((var57 & 65472) >> 6 | var57 << 10) << 1) - 224);
                                                        var51.setCharAt(var45, (char)((var67 | var58 << 1) - 224));
                                                        ++var45;
                                                        ** GOTO lbl101
lbl91:
                                                        // 1 sources

                                                        var18 = -1958100201;
                                                    }
                                                }
                                                switch (((var18 ^ 535451320 ^ 517940688) + 346688276 ^ 1787830030) + 137209797 - 421393883) {
                                                    default: {
                                                        Notifications.lyi(var28, var32.append(var46.toString()).append(var17).toString());
                                                        this.hmq(var9);
                                                        continue block16;
                                                    }
                                                    case -366565386: 
                                                }
                                                var32 = var32.append(var46.toString()).append(var16);
                                                var45 = 0;
                                                var51 = new StringBuilder("\u210d\u284d\u244d\u210d");
lbl101:
                                                // 2 sources

                                                var18 = -1219055802;
                                            }
                                            break;
                                        }
lbl103:
                                        // 1 sources

                                        var18 = 1561274666;
                                        continue block17;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        return;
                    }
                }
                if (this.mc.field_1724.method_23318() <= 30.0) {
                    return;
                }
                var18 = 1778163131;
            }
        }
    }

    @EventHandler
    public void jlm(WorldRenderEvent var1) {
        int var17 = -1956693020;
        var17 = this.mc.field_1687 != null && !this.gl.isEmpty() ? -991470391 : -1139189547;
        switch (((var17 ^ 0x57894113 ^ 0x797FB328) - 195964031 ^ 0x62085AA3 ^ 0x3304A432) - 72217945) {
            default: {
                KryptonColor var2 = new KryptonColor(0, 255, 0, 40);
                KryptonColor var3 = new KryptonColor(0, 255, 0, 180);
                KryptonColor var4 = new KryptonColor(0, 255, 0, 200);
                int var5 = this.mc.field_1724.method_31477() >> 4;
                int var6 = this.mc.field_1724.method_31479() >> 4;
                Iterator var7 = this.gl.iterator();
                block6: while (true) {
                    var17 = -1295941526;
                    while (true) {
                        switch ((var17 + 1565033853 ^ 0x3141675C) + 247491781 - 586993211 - 1820258806 ^ 0x4A427579) {
                            default: {
                                return;
                            }
                            case -355304906: 
                        }
                        if (var7.hasNext()) {
                            class_1923 var8 = (class_1923)var7.next();
                            if (Math.abs(var8.field_9181 - var5) > 50 || Math.abs(var8.field_9180 - var6) > 50) continue block6;
                            double var9 = (var8.field_9181 - 1) * 16;
                            double var11 = (var8.field_9180 - 1) * 16;
                            double var13 = var9 + 48.0;
                            double var15 = var11 + 48.0;
                            var1.xhi.vqo(var9, 63.0, var11, var13, 63.1, var15, var2, var3, EspStyle.mko, 0);
                            if (!this.zv.ax() || RenderState.oeg == null) continue block6;
                            var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, this.whs(var8), 63.05, this.ucj(var8), var4);
                            continue block6;
                        }
                        var17 = -1159801327;
                    }
                    break;
                }
            }
            case -771781723: 
        }
    }
}

