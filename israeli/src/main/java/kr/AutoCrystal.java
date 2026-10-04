/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1511
 *  net.minecraft.class_1621
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_3965
 *  net.minecraft.class_3966
 */
package kr;

import java.util.List;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.ItemUseEvent;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1621;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

public class AutoCrystal
extends Module {
    public KeybindSetting vi;
    public BooleanSetting vhv;
    public NumberSetting oh;
    public NumberSetting ak;
    public boolean wr;
    public int az;
    public int dm;

    public AutoCrystal() {
        super("Auto Crystal", "Automatically crystals fast for you", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Crystal");
        String var2 = "Auto Crystal";
        boolean var14 = false;
        StringBuilder var34 = new StringBuilder("Automatically crystals fast for you");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        KeybindSetting var5 = new KeybindSetting("Activate Key", 1, false);
        boolean var18 = false;
        var34 = new StringBuilder("Key that does the crystalling");
        this.vi = var5.cs("Key that does the crystalling");
        var10001 = false;
        var10002 = new StringBuilder("Stop on Kill");
        BooleanSetting var8 = new BooleanSetting("Stop on Kill", false);
        boolean var22 = false;
        var34 = new StringBuilder("Won't crystal if a dead player is nearby");
        this.vhv = var8.aud("Won't crystal if a dead player is nearby");
        var10001 = false;
        var10002 = new StringBuilder("Place Delay");
        this.oh = new NumberSetting("Place Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Break Delay");
        this.ak = new NumberSetting("Break Delay", 0.0, 20.0, 0.0, 1.0);
        this.addSettings(this.vhv, this.vi, this.oh, this.ak);
    }

    @Override
    public void onEnable() {
        this.nz();
        this.wr = false;
        super.onEnable();
    }

    public void nz() {
        this.az = 0;
        this.dm = 0;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = -1349285583;
        if (this.mc.field_1755 == null) {
            var2 = 1583827991;
            block6: while (true) {
                switch ((var2 ^ 0x350D4072) - 1909631046 - 1159673962 - 1696415096 + 829644424 + 366041430) {
                    case -1767922149: {
                        if (this.vhv.ax() && WorldHelper.wb()) {
                            return;
                        }
                        var2 = -845915817;
                        continue block6;
                    }
                    case -891635658: {
                        this.lq();
                        return;
                    }
                    default: {
                        this.wi();
                        if (this.mc.field_1724.method_6115()) {
                            return;
                        }
                        var2 = 405912990;
                        continue block6;
                    }
                    case 1483904930: {
                        if (!this.msk()) {
                            return;
                        }
                        var2 = 30661696;
                        continue block6;
                    }
                    case 1611937256: 
                }
                if (this.mc.field_1724.method_6047().method_7909() != class_1802.field_8301) {
                    return;
                }
                var2 = -1431806222;
            }
        }
    }

    public void wi() {
        int var1 = 10018818;
        if (this.az > 0) {
            --this.az;
        }
        var1 = -889730843;
        while (true) {
            switch (var1 - 994504596 + 1946687147 + 1658871619 + 197826897 - 611259188 - 1461141926) {
                case -1715370032: {
                    return;
                }
            }
            if (this.dm > 0) {
                --this.dm;
            }
            var1 = 1843117311;
        }
    }

    public boolean msk() {
        int var1 = this.vi.fh();
        if (var1 != -1 && !InputUtil.mc(var1)) {
            this.nz();
            this.wr = false;
            return false;
        }
        this.wr = true;
        return true;
    }

    public void lq() {
        int var4 = -420918397;
        class_239 class_2392 = this.mc.field_1765;
        if (class_2392 instanceof class_3965) {
            class_3965 var1 = (class_3965)class_2392;
            this.fbc(var1);
            var4 = 500345545;
        } else {
            var4 = -696114761;
        }
        block3: while (true) {
            switch ((var4 - 723057399 ^ 0x16ABF92E) - 368370900 - 2138744023 - 1353819242 ^ 0x49801FA1) {
                case -1641959816: {
                    class_2392 = this.mc.field_1765;
                    if (class_2392 instanceof class_3966) {
                        class_3966 var2 = (class_3966)class_2392;
                        this.rz(var2);
                    }
                    var4 = 500345545;
                    continue block3;
                }
            }
            break;
        }
    }

    public void fbc(class_3965 var1) {
        int var4 = 350110065;
        if (var1.method_17783() == class_239.class_240.field_1332) {
            boolean var3;
            var4 = -1220541647;
            block6: while (true) {
                switch ((var4 + 1140494202 ^ 0x3F58522C ^ 0xB52A726) - 547309506 ^ 0x46B0B2B2 ^ 0x242940D) {
                    default: {
                        if (this.az > 0) {
                            return;
                        }
                        var4 = 490307276;
                        continue block6;
                    }
                    case 1886229813: 
                }
                break;
            }
            class_2338 var2 = var1.method_17777();
            var4 = !WorldHelper.zz(var2, class_2246.field_10540) && !WorldHelper.zz(var2, class_2246.field_9987) ? -581343192 : -668515512;
            switch ((var4 + 440400794 ^ 0x6AB3D090 ^ 0xDF6BB4A) - 379357293 + 126550364 ^ 0x4E0759C2) {
                default: {
                    boolean bl = true;
                    break;
                }
                case -808593211: {
                    boolean bl = var3 = false;
                }
            }
            if (var3 && this.un(var2)) {
                WorldHelper.cy(var1, true);
                this.az = this.oh.fzg();
            }
            return;
        }
    }

    public void rz(class_3966 var1) {
        class_1297 var2;
        if (this.dm <= 0 && ((var2 = var1.method_17782()) instanceof class_1511 || var2 instanceof class_1621)) {
            this.mc.field_1761.method_2918((class_1657)this.mc.field_1724, var2);
            this.mc.field_1724.method_6104(class_1268.field_5808);
            this.dm = this.ak.fzg();
        }
    }

    @EventHandler
    public void lrl(ItemUseEvent var1) {
        class_239 class_2392;
        int var5 = 1682662647;
        if (this.mc.field_1724.method_6047().method_7909() == class_1802.field_8301 && (class_2392 = this.mc.field_1765) instanceof class_3965) {
            boolean var4;
            class_3965 var2 = (class_3965)class_2392;
            var5 = 771251244;
            block6: while (true) {
                switch (var5 + 1186801679 + 506941758 - 825994930 + 1076129158 + 1345163148 + 459715361) {
                    case 225040122: {
                        if (var2.method_17783() != class_239.class_240.field_1332) {
                            return;
                        }
                        var5 = 1702560563;
                        continue block6;
                    }
                }
                break;
            }
            class_2338 var6 = var2.method_17777();
            var5 = !WorldHelper.zz(var6, class_2246.field_10540) && !WorldHelper.zz(var6, class_2246.field_9987) ? 689901925 : -2072197539;
            switch ((var5 - 1068006831 + 1711638955 + 788056110 + 606846371 ^ 0x5F3AEA4B) - 1109070125) {
                case -1149290420: {
                    boolean bl = false;
                    break;
                }
                default: {
                    boolean bl = var4 = true;
                }
            }
            if (var4) {
                var1.li();
            }
            return;
        }
    }

    public boolean un(class_2338 var1) {
        class_2338 var2 = var1.method_10084();
        if (!this.mc.field_1687.method_22347(var2)) {
            return false;
        }
        double var3 = var2.method_10263();
        double var5 = var2.method_10264();
        double var7 = var2.method_10260();
        double var9 = var3 + 1.0;
        double var11 = var5 + 2.0;
        double var13 = var7 + 1.0;
        class_238 var15 = new class_238(var3, var5, var7, var9, var11, var13);
        List var16 = this.mc.field_1687.method_8335(null, var15);
        return var16.isEmpty();
    }
}

