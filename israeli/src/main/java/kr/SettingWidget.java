/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_310
 */
package kr;

import java.util.HashMap;
import java.util.Map;
import kr.BlockColorSetting;
import kr.BlockColorWidget;
import kr.BlockEntrySetSetting;
import kr.BlockEntryWidget;
import kr.BlockSetSetting;
import kr.BlockSetWidget;
import kr.BooleanSetting;
import kr.BooleanWidget;
import kr.ColorSetting;
import kr.ColorUtil;
import kr.ColorWidget;
import kr.EntityColorSetting;
import kr.EntityColorWidget;
import kr.EnumSetting;
import kr.EnumWidget;
import kr.ItemSetting;
import kr.ItemWidget;
import kr.KeybindSetting;
import kr.KeybindWidget;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.MacroListSetting;
import kr.MacroListWidget;
import kr.MathUtil;
import kr.ModuleButton;
import kr.MultiSelectSetting;
import kr.MultiSelectWidget;
import kr.NumberSetting;
import kr.NumberWidget;
import kr.RangeSetting;
import kr.RangeWidget;
import kr.RenderContext;
import kr.Setting;
import kr.StringListSetting;
import kr.StringListWidget;
import kr.StringSetting;
import kr.StringWidget;
import kr.WaypointListSetting;
import kr.WaypointListWidget;
import kr.WidgetFactory;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_310;

public abstract class SettingWidget {
    public static KryptonColor ka = new KryptonColor(230, 230, 230);
    public static KryptonColor jdg = null;
    public static float pur = 0.25f;
    public static Map<Class, WidgetFactory> hol = new HashMap<Class, WidgetFactory>();
    public class_310 lr = class_310.method_1551();
    public ModuleButton luu;
    public Setting svl;
    public int krs;
    public boolean zhk;
    public KryptonColor kvk;
    public float qfl = 0.0f;
    public int la;
    public int uf;
    public int od;
    public int rf;
    public KryptonColor she;

    public SettingWidget(ModuleButton var1, Setting var2, int var3) {
        this.luu = var1;
        this.svl = var2;
        this.krs = var3;
        this.la = this.xpx();
        this.uf = this.qrn() + this.mmf() + var3;
        this.od = this.xpx() + this.jh();
        this.rf = this.qrn() + this.mmf() + var3 + this.oq();
    }

    public static SettingWidget bto(ModuleButton var0, Setting var1, int var2) {
        WidgetFactory var3 = hol.get(var1.getClass());
        return var3 != null ? var3.create(var0, var1, var2) : null;
    }

    public int xpx() {
        return this.luu.kdw.vt();
    }

    public int qrn() {
        return this.luu.kdw.zy();
    }

    public int jh() {
        return this.luu.kdw.agm();
    }

    public int oq() {
        return this.luu.kdw.ya();
    }

    public int mmf() {
        return this.luu.krs;
    }

    public int wdn() {
        return this.qrn() + this.mmf() + this.krs;
    }

    public void dny(RenderContext var1, int var2, int var3, float var4) {
        this.zgz(var2, var3);
        this.psa(var2, var3);
        this.la = this.xpx();
        this.uf = this.wdn();
        this.od = this.xpx() + this.jh();
        this.rf = this.uf + this.oq();
        var1.zl(this.la, this.uf, this.od, this.rf, this.she != null ? this.she.lil() : 0);
        float var5 = var4 * 0.05f;
        float var6 = this.gxu(var2, var3) && !this.luu.kdw.hw ? 1.0f : 0.0f;
        this.qfl = (float)MathUtil.wvk(this.qfl, var6, 0.25, var5);
        if (!this.luu.kdw.hw && this.qfl > 0.001f) {
            KryptonColor var7 = jdg != null ? new KryptonColor((float)jdg.jtr(), (float)jdg.kj(), (float)jdg.lgv(), (float)jdg.ly() * this.qfl) : new KryptonColor(30, 30, 40, (int)(200.0f * this.qfl));
            var1.wte(this.la, this.uf, this.od, this.rf, var7);
        }
        this.vk(var1, var2, var3, var4);
    }

    public abstract void vk(RenderContext var1, int var2, int var3, float var4);

    public void gau() {
        int var3 = 1610601944;
        if (this.she == null) {
            this.she = new KryptonColor(0, 0, 0, 0);
            var3 = 736398795;
        } else {
            var3 = 728857209;
        }
        block7: while (true) {
            switch ((var3 ^ 0xB798621) + 525064726 + 533223941 - 618114383 + 501562612 ^ 0x73422095) {
                case 728293517: {
                    this.she = new KryptonColor(0, 0, 0, this.she.ly());
                    var3 = 736398795;
                    continue block7;
                }
                default: {
                    if (this.she.ly() != 120) {
                        this.she = ColorUtil.wzv(0.05f, 120, this.she);
                    }
                    var3 = 499656808;
                    continue block7;
                }
                case 1032934044: 
            }
            break;
        }
        KryptonColor var1 = ColorUtil.ruo(255, this.luu.ikj.indexOf(this));
        if (this.kvk == null) {
            this.kvk = new KryptonColor(var1.jtr(), var1.kj(), var1.lgv(), 0);
            var3 = -630944211;
        } else {
            var3 = -1324384785;
        }
        while (true) {
            switch ((var3 - 877205799 + 430449724 ^ 0x49999905 ^ 0x315F3068 ^ 0x86EAEA) + 692067412) {
                default: {
                    int var2 = 255;
                    if (this.kvk.ly() != var2) {
                        this.kvk = ColorUtil.wzv(0.05f, var2, this.kvk);
                    }
                    return;
                }
                case 393144023: 
            }
            this.kvk = new KryptonColor(var1.jtr(), var1.kj(), var1.lgv(), this.kvk.ly());
            var3 = -630944211;
        }
    }

    public void zxs() {
        this.kvk = null;
        this.she = null;
        this.qfl = 0.0f;
    }

    public void yz(class_11908 var1) {
    }

    public void yr(class_11909 var1, boolean var2) {
    }

    public void blk(class_11909 var1) {
    }

    public void oh(class_11909 var1, double var2, double var4) {
    }

    public boolean gxu(double var1, double var3) {
        return var1 > (double)this.xpx() && var1 < (double)(this.xpx() + this.jh()) && var3 > (double)(this.krs + this.mmf() + this.qrn()) && var3 < (double)(this.krs + this.mmf() + this.qrn() + this.oq());
    }

    public void zgz(double var1, double var3) {
        this.zhk = this.gxu(var1, var3);
    }

    public void psa(int var1, int var2) {
        if (this.gxu(var1, var2) && !this.luu.kdw.hw) {
            KryptonClient.euq.eag.chx(this.svl.getDescription(), var1 + 20, var2 + 20);
        }
    }

    static {
        hol.put(BooleanSetting.class, (var0, var1, var2) -> new BooleanWidget(var0, var1, var2));
        hol.put(NumberSetting.class, (var0, var1, var2) -> new NumberWidget(var0, var1, var2));
        hol.put(EnumSetting.class, (var0, var1, var2) -> new EnumWidget(var0, var1, var2));
        hol.put(KeybindSetting.class, (var0, var1, var2) -> new KeybindWidget(var0, var1, var2));
        hol.put(StringSetting.class, (var0, var1, var2) -> new StringWidget(var0, var1, var2));
        hol.put(StringListSetting.class, (var0, var1, var2) -> new StringListWidget(var0, var1, var2));
        hol.put(RangeSetting.class, (var0, var1, var2) -> new RangeWidget(var0, var1, var2));
        hol.put(ItemSetting.class, (var0, var1, var2) -> new ItemWidget(var0, var1, var2));
        hol.put(MultiSelectSetting.class, (var0, var1, var2) -> new MultiSelectWidget(var0, var1, var2));
        hol.put(BlockColorSetting.class, (var0, var1, var2) -> new BlockColorWidget(var0, var1, var2));
        hol.put(BlockSetSetting.class, (var0, var1, var2) -> new BlockSetWidget(var0, var1, var2));
        hol.put(BlockEntrySetSetting.class, (var0, var1, var2) -> new BlockEntryWidget(var0, var1, var2));
        hol.put(MacroListSetting.class, (var0, var1, var2) -> new MacroListWidget(var0, var1, var2));
        hol.put(ColorSetting.class, (var0, var1, var2) -> new ColorWidget(var0, var1, var2));
        hol.put(EntityColorSetting.class, (var0, var1, var2) -> new EntityColorWidget(var0, var1, var2));
        hol.put(WaypointListSetting.class, (var0, var1, var2) -> new WaypointListWidget(var0, var1, var2));
    }
}

