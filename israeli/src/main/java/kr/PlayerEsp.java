/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_3532
 */
package kr;

import java.util.Iterator;
import kr.BooleanSetting;
import kr.ColorUtil;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldRenderEvent;
import net.minecraft.class_1657;
import net.minecraft.class_3532;

public class PlayerEsp
extends Module {
    public NumberSetting jv;
    public NumberSetting ldf;
    public BooleanSetting zv;

    public PlayerEsp() {
        super("Player ESP", "Renders players through walls", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Player ESP");
        String var2 = "Player ESP";
        boolean var11 = false;
        StringBuilder var27 = new StringBuilder("Renders players through walls");
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 0.0, 255.0, 100.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Line width");
        this.ldf = new NumberSetting("Line width", 1.0, 10.0, 1.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        BooleanSetting var9 = new BooleanSetting("Tracers", false);
        boolean var19 = false;
        var27 = new StringBuilder("Draws a line from your player to the other");
        this.zv = var9.aud("Draws a line from your player to the other");
        this.addSettings(this.jv, this.ldf, this.zv);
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
        int var11 = 1224006980;
        float var2 = var1.vl;
        Iterator var3 = this.mc.field_1687.method_18456().iterator();
        block3: while (true) {
            var11 = 1861857876;
            while (true) {
                switch (((var11 + 2033301705 - 1959210459 ^ 0x38BCFDD4) - 2039121828 ^ 0x8861F59) - 383143800) {
                    case -2068449980: {
                        return;
                    }
                }
                if (var3.hasNext()) {
                    class_1657 var4 = (class_1657)var3.next();
                    if (var4 == this.mc.field_1724) continue block3;
                    double var5 = class_3532.method_16436((double)var2, (double)var4.field_6038, (double)var4.method_23317());
                    double var7 = class_3532.method_16436((double)var2, (double)var4.field_5971, (double)var4.method_23318());
                    double var9 = class_3532.method_16436((double)var2, (double)var4.field_5989, (double)var4.method_23321());
                    var1.xhi.vqo(var5 - (double)(var4.method_17681() / 2.0f), var7, var9 - (double)(var4.method_17681() / 2.0f), var5 + (double)(var4.method_17681() / 2.0f), var7 + (double)var4.method_17682(), var9 + (double)(var4.method_17681() / 2.0f), ColorUtil.ruo(this.jv.fzg(), 1).rhj(), ColorUtil.ruo(this.jv.fzg(), 1).rhj(), EspStyle.kg, 0);
                    if (!this.zv.ax()) continue block3;
                    var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, var5, var7 + (double)(var4.method_17682() / 2.0f), var9, new KryptonColor(ColorUtil.ruo(255, 1)));
                    continue block3;
                }
                var11 = 800953199;
            }
            break;
        }
    }
}

