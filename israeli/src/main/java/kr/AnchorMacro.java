/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1802
 *  net.minecraft.class_1819
 *  net.minecraft.class_2246
 *  net.minecraft.class_239
 *  net.minecraft.class_3965
 *  net.minecraft.class_9334
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1802;
import net.minecraft.class_1819;
import net.minecraft.class_2246;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_9334;
import org.lwjgl.glfw.GLFW;

public class AnchorMacro
extends Module {
    public NumberSetting duo;
    public NumberSetting zj;
    public NumberSetting kig;
    public NumberSetting mt;
    public int ut;
    public int hju;
    public int jid;

    public AnchorMacro() {
        super("Anchor Macro", "Automatically blows up respawn anchors for you", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Anchor Macro");
        String var2 = "Anchor Macro";
        boolean var12 = false;
        StringBuilder var26 = new StringBuilder("Automatically blows up respawn anchors for you");
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.duo = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Glowstone Delay");
        this.zj = new NumberSetting("Glowstone Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Explode Delay");
        this.kig = new NumberSetting("Explode Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Totem Slot");
        this.mt = new NumberSetting("Totem Slot", 1.0, 9.0, 1.0, 1.0);
        this.ut = 0;
        this.hju = 0;
        this.jid = 0;
        this.addSettings(this.duo, this.zj, this.kig, this.mt);
    }

    @Override
    public void onEnable() {
        this.nz();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = -201374394;
        if (this.mc.field_1755 == null) {
            var2 = -1644820949;
            block4: while (true) {
                switch (((var2 ^ 0x680B308A) - 63675963 + 337847822 - 2059294649 ^ 0x1FF7E847) - 1781111493) {
                    default: {
                        return;
                    }
                    case -94287251: {
                        if (InputUtil.mc(1)) {
                            this.qip();
                        }
                        var2 = -387895000;
                        continue block4;
                    }
                    case 708310071: 
                }
                if (this.dgn()) {
                    return;
                }
                var2 = -1914114607;
            }
        }
    }

    public boolean dgn() {
        boolean var3;
        int var4 = 1300244510;
        var4 = !this.mc.field_1724.method_6047().method_7909().method_57347().method_57832(class_9334.field_50075) && !this.mc.field_1724.method_6079().method_7909().method_57347().method_57832(class_9334.field_50075) ? 786103922 : -1584195228;
        boolean var1 = switch (((var4 ^ 0x6CD867D0) + 428170686 ^ 0x2287193C ^ 0x2482E50C ^ 0x126E188D) - 2110319909) {
            case -769448264 -> false;
            default -> true;
        };
        var4 = !(this.mc.field_1724.method_6047().method_7909() instanceof class_1819) && !(this.mc.field_1724.method_6079().method_7909() instanceof class_1819) ? -1889153359 : -917674127;
        boolean var2 = switch (((var4 - 825553558 ^ 0x2F78049A) - 925738544 ^ 0x179B3FFB ^ 0x48D7291B) - 1487936367) {
            case -2033270398 -> true;
            default -> false;
        };
        boolean bl = var3 = GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)1) == 1;
        var4 = !var1 ? (var2 ? 897769554 : 1018047933) : 897769554;
        while (true) {
            switch ((var4 + 698645063 + 1900610420 - 1075337033 - 333605580 ^ 0x7DA47953) - 1495138163) {
                default: {
                    return false;
                }
                case -1464605896: 
            }
            if (var3) {
                return true;
            }
            var4 = 1018047933;
        }
    }

    public void qip() {
        int var3 = 836685006;
        class_239 class_2392 = this.mc.field_1765;
        if (class_2392 instanceof class_3965) {
            class_3965 var1 = (class_3965)class_2392;
            var3 = 2078295168;
            block5: while (true) {
                switch (var3 + 1428479052 + 1183368326 - 997417110 - 184801356 + 1223841366 ^ 0x49C6B8CB) {
                    case -2075388602: {
                        this.mc.field_1690.field_1904.method_23481(false);
                        if (!WorldHelper.jy(var1.method_17777())) {
                            var3 = -1447254816;
                            continue block5;
                        }
                        this.lye(var1);
                        break;
                    }
                    case -1103035839: {
                        return;
                    }
                    case 237231085: {
                        if (!WorldHelper.gor(var1.method_17777())) break;
                        this.whx(var1);
                        break;
                    }
                    default: {
                        if (!WorldHelper.zz(var1.method_17777(), class_2246.field_23152)) {
                            return;
                        }
                        var3 = 794947399;
                        continue block5;
                    }
                }
                var3 = 1499397188;
            }
        }
    }

    public void lye(class_3965 var1) {
        int var2 = -1150785779;
        if (!this.mc.field_1724.method_6047().method_31574(class_1802.field_8801)) {
            if (this.ut < this.duo.fzg()) {
                ++this.ut;
                return;
            }
            var2 = -415915349;
        } else {
            var2 = 2040174735;
        }
        block5: while (true) {
            switch ((var2 + 1714446757 + 325327999 + 689444208 - 422320588 ^ 0x3687480A) - 376972167) {
                default: {
                    this.hju = 0;
                    WorldHelper.cy(var1, true);
                    var2 = 693549549;
                    continue block5;
                }
                case 522467030: {
                    if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8801)) {
                        if (this.hju < this.zj.fzg()) {
                            ++this.hju;
                            return;
                        }
                        var2 = -1712704895;
                        continue block5;
                    }
                    var2 = 693549549;
                    continue block5;
                }
                case 800665842: {
                    this.ut = 0;
                    InventoryUtil.vzb(class_1802.field_8801);
                    var2 = 2040174735;
                    continue block5;
                }
                case 1842894904: 
            }
            break;
        }
    }

    public void whx(class_3965 var1) {
        int var3 = 757276557;
        int var2 = this.mt.fzg() - 1;
        if (this.mc.field_1724.method_31548().method_67532() != var2) {
            if (this.ut < this.duo.fzg()) {
                ++this.ut;
                return;
            }
            var3 = 840493785;
        } else {
            var3 = -1732792885;
        }
        block5: while (true) {
            switch (var3 + 421599165 + 457456925 + 1247576131 - 114558156 - 20351697 - 603014795) {
                case -2065765938: {
                    this.ut = 0;
                    this.mc.field_1724.method_31548().method_61496(var2);
                    var3 = -1732792885;
                    continue block5;
                }
                case -344085312: {
                    if (this.mc.field_1724.method_31548().method_67532() == var2) {
                        if (this.jid < this.kig.fzg()) {
                            ++this.jid;
                            return;
                        }
                        var3 = -1319347146;
                        continue block5;
                    }
                    var3 = -581334851;
                    continue block5;
                }
                default: {
                    this.jid = 0;
                    WorldHelper.cy(var1, true);
                    var3 = -581334851;
                    continue block5;
                }
                case 807372722: 
            }
            break;
        }
    }

    public void nz() {
        this.ut = 0;
        this.hju = 0;
        this.jid = 0;
    }
}

