/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1299
 *  net.minecraft.class_3532
 *  net.minecraft.class_7923
 */
package kr;

import java.util.Iterator;
import java.util.Random;
import kr.BooleanSetting;
import kr.EntityColorSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldRenderEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_3532;
import net.minecraft.class_7923;

public class MobEsp
extends Module {
    public NumberSetting jv;
    public BooleanSetting zv;
    public EntityColorSetting eoc;

    public MobEsp() {
        super("Mob ESP", "Highlights mobs through walls", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Mob ESP");
        String var2 = "Mob ESP";
        boolean var11 = false;
        StringBuilder var25 = new StringBuilder("Highlights mobs through walls");
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 100.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        BooleanSetting var7 = new BooleanSetting("Tracers", false);
        boolean var17 = false;
        var25 = new StringBuilder("Draws a line from your crosshair to the mob");
        this.zv = var7.aud("Draws a line from your crosshair to the mob");
        var10001 = false;
        var10002 = new StringBuilder("Mobs");
        this.eoc = new EntityColorSetting("Mobs");
        this.addSettings(this.jv, this.zv, this.eoc);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int var14 = 1930838081;
        var14 = this.mc.field_1687 != null && this.mc.field_1724 != null ? 1844959304 : 82320641;
        block7: while (true) {
            switch ((var14 + 1085886623 - 2107290929 ^ 0x7DF15555) + 1098672605 - 340418759 + 1668388663) {
                case -578107600: {
                    if (this.eoc.xqe().isEmpty()) {
                        return;
                    }
                    var14 = 422254679;
                    continue block7;
                }
                case 844924637: {
                    float var2 = var1.vl;
                    Iterator var3 = this.mc.field_1687.method_18112().iterator();
                    block8: while (true) {
                        var14 = -1423297493;
                        block9: while (true) {
                            switch (((var14 + 1169951092 ^ 0x172D95F1) - 334454593 ^ 0x684338CF) + 1039798141 - 1831663441) {
                                case -1939043826: {
                                    if (var3.hasNext()) {
                                        class_1299 var5;
                                        class_1297 var4 = (class_1297)var3.next();
                                        if (var4 == this.mc.field_1724 || !this.eoc.pky(var5 = var4.method_5864())) continue block8;
                                        KryptonColor var6 = this.bk(var5, this.jv.fzg());
                                        double var7 = class_3532.method_16436((double)var2, (double)var4.field_6038, (double)var4.method_23317());
                                        double var9 = class_3532.method_16436((double)var2, (double)var4.field_5971, (double)var4.method_23318());
                                        double var11 = class_3532.method_16436((double)var2, (double)var4.field_5989, (double)var4.method_23321());
                                        float var13 = var4.method_17681() / 2.0f;
                                        var1.xhi.vqo(var7 - (double)var13, var9, var11 - (double)var13, var7 + (double)var13, var9 + (double)var4.method_17682(), var11 + (double)var13, var6, var6, EspStyle.kg, 0);
                                        if (!this.zv.ax()) continue block8;
                                        var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, var7, var9 + (double)(var4.method_17682() / 2.0f), var11, this.bk(var5, 255));
                                        continue block8;
                                    }
                                    var14 = 117114744;
                                    continue block9;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    return;
                }
            }
            break;
        }
    }

    public KryptonColor bk(class_1299 var1, int var2) {
        KryptonColor var3 = this.eoc.ltp(var1);
        if (var3 != null) {
            return new KryptonColor(var3.kfl, var3.smq, var3.gx, var2);
        }
        int var4 = class_7923.field_41177.method_10221((Object)var1).hashCode();
        Random var5 = new Random(var4);
        int var6 = 100 + var5.nextInt(156);
        int var7 = 100 + var5.nextInt(156);
        int var8 = 100 + var5.nextInt(156);
        return new KryptonColor(var6, var7, var8, var2);
    }
}

