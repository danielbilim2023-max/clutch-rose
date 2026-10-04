/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 */
package kr;

import java.util.Objects;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.KeyEvent;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class KeyWindCharge
extends Module {
    public KeybindSetting rd;
    public NumberSetting wb;
    public BooleanSetting ks;
    public NumberSetting oht;
    public BooleanSetting oau;
    public boolean wr;
    public boolean xbr;
    public int yaj;
    public int wdn;
    public int dl;
    public int fd;
    public class_1799 tfa;

    public KeyWindCharge() {
        super("Key Wind Charge", "Uses Wind Charge when you press the assigned key.", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Key Wind Charge");
        String var2 = "Key Wind Charge";
        boolean var17 = false;
        StringBuilder var38 = new StringBuilder("Uses Wind Charge when you press the assigned key.");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        this.rd = new KeybindSetting("Activate Key", -1, false);
        var10001 = false;
        var10002 = new StringBuilder("Use Delay");
        this.wb = new NumberSetting("Use Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Switch Back");
        this.ks = new BooleanSetting("Switch Back", true);
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        NumberSetting var11 = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        boolean var27 = false;
        var38 = new StringBuilder("Delay after using Wind Charge before switching back.");
        this.oht = var11.oih("Delay after using Wind Charge before switching back.");
        var10001 = false;
        var10002 = new StringBuilder("Silent Switch");
        BooleanSetting var14 = new BooleanSetting("Silent Switch", false);
        boolean var31 = false;
        var38 = new StringBuilder("Prevents Switching to another slot when Using Wind Charges.");
        this.oau = var14.aud("Prevents Switching to another slot when Using Wind Charges.");
        this.wr = false;
        this.xbr = false;
        this.yaj = 0;
        this.wdn = 0;
        this.dl = 0;
        this.fd = -1;
        this.tfa = null;
        NumberSetting var10000 = this.oht;
        BooleanSetting var15 = this.ks;
        Objects.requireNonNull(var15);
        var10000.visible(var15::ax);
        this.addSettings(this.rd, this.wb, this.ks, this.oht, this.oau);
    }

    @Override
    public void onEnable() {
        this.zim();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void yup(KeyEvent var1) {
        if (var1.ubd.comp_4795() == this.rd.fh() && var1.wad == 1) {
            this.wr = true;
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var3 = -848795899;
        var3 = this.mc.field_1755 == null && this.mc.field_1724 != null && this.mc.field_1761 != null ? -671449492 : -1097707352;
        block10: while (true) {
            switch (((var3 ^ 0x78E35581) - 1667245018 + 242234748 - 630030452 ^ 0x443DA449) + 967389203) {
                case -1986312373: {
                    return;
                }
                case -1437644443: {
                    if (this.dl > 0) {
                        --this.dl;
                        return;
                    }
                    var3 = 1592300600;
                    continue block10;
                }
                case -429517088: {
                    if (!this.xbr) {
                        class_1269 var2 = this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                        if (var2.method_23665() && var2.method_23665() && !this.oau.ax()) {
                            this.mc.field_1724.method_6104(class_1268.field_5808);
                        }
                        this.xbr = true;
                        if (!this.ks.ax()) {
                            this.zim();
                        }
                    }
                    var3 = -1860473891;
                    continue block10;
                }
                case 693970625: {
                    if (!this.wr) {
                        return;
                    }
                    var3 = 1267295034;
                    continue block10;
                }
                case 914002867: {
                    if (this.fd == -1) {
                        this.fd = this.mc.field_1724.method_31548().method_67532();
                        this.tfa = this.mc.field_1724.method_6047();
                    }
                    var3 = -1451914492;
                    continue block10;
                }
                default: {
                    return;
                }
                case 1288567821: {
                    if (!InventoryUtil.vzb(class_1802.field_49098)) {
                        this.zim();
                        return;
                    }
                    var3 = -1609479517;
                    continue block10;
                }
                case 1408386092: {
                    if (this.yaj < this.wb.fzg()) {
                        ++this.yaj;
                        return;
                    }
                    var3 = 438166743;
                    continue block10;
                }
                case 1693490134: 
            }
            if (this.ks.ax()) {
                this.bxm();
            }
            var3 = -22120510;
        }
    }

    public void bxm() {
        int var1 = -686398102;
        if (this.wdn < this.oht.fzg()) {
            ++this.wdn;
        } else {
            var1 = -2005742357;
            block4: while (true) {
                switch ((var1 ^ 0x3AE61B40) + 81171150 - 270863031 - 1053408422 + 81108867 - 1991330970) {
                    case -1859724441: {
                        this.zim();
                        return;
                    }
                    default: {
                        if (this.tfa == null) {
                            var1 = -289767106;
                            continue block4;
                        }
                        InventoryUtil.qzk(var1x -> var1x == this.tfa.method_7909());
                        break;
                    }
                    case 409516248: {
                        if (this.fd == -1) break;
                        InventoryUtil.vtj(this.fd);
                    }
                }
                var1 = 2013046349;
            }
        }
    }

    public void zim() {
        this.fd = -1;
        this.tfa = null;
        this.yaj = 0;
        this.wdn = 0;
        this.dl = 4;
        this.wr = false;
        this.xbr = false;
    }
}

