/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.mixin.KeyBindingAccessor;
import dev.krypton.mixin.MinecraftClientAccessor;
import kr.AutoEat;
import kr.ClientHolder;
import kr.EventHandler;
import kr.KryptonClient;
import kr.WorldTickEvent;

public class AttackKeyHandler
extends ClientHolder {
    public static AttackKeyHandler hzy;
    public boolean gw = false;
    public boolean aj = false;
    public int jhk = 0;
    public int ayk = 0;

    public AttackKeyHandler() {
        hzy = this;
    }

    public void xkh() {
        this.gw = true;
        this.aj = false;
        this.jhk = 0;
        this.ayk = 0;
        this.fnj();
        if (this.lr.field_1690 != null) {
            this.lr.field_1690.field_1886.method_23481(true);
        }
    }

    public void qdx() {
        int var1 = 2114397966;
        this.gw = false;
        this.aj = false;
        this.jhk = 0;
        this.ayk = 0;
        if (this.lr.field_1690 != null) {
            this.lr.field_1690.field_1886.method_23481(false);
        }
        var1 = 880153084;
        while (true) {
            switch ((var1 ^ 0x66C31388) + 677395881 - 902362913 - 821607445 - 197911308 - 1177757788) {
                default: {
                    return;
                }
                case -1034649217: 
            }
            if (this.lr.field_1761 != null) {
                this.lr.field_1761.method_2925();
            }
            var1 = 878089730;
        }
    }

    public boolean ra() {
        int var1 = -176495373;
        var1 = !this.aj && this.jhk <= 0 ? 1078641044 : -1849398761;
        return switch ((var1 + 1608317677 - 181220174 ^ 0x5579A367) + 1054592189 - 706009628 + 97557086) {
            case -834330672 -> true;
            default -> false;
        };
    }

    @EventHandler
    public void kwh(WorldTickEvent var1) {
        int var4 = 1727780494;
        var4 = this.gw && this.lr.field_1690 != null ? -1219064778 : -1568912155;
        switch ((var4 + 1420594994 ^ 0xF9657F4) + 1826482994 - 962194700 + 284282193 ^ 0x480EFC60) {
            case 386163: {
                boolean var10000;
                AutoEat var2 = (AutoEat)KryptonClient.euq.bs.is(AutoEat.class);
                if (var2 != null && var2.isEnabled() && var2.kzi()) {
                    this.lr.field_1690.field_1886.method_23481(false);
                    return;
                }
                var4 = 281907023;
                block13: while (true) {
                    switch (((var4 ^ 0xE8665F6) - 942377618 ^ 0x305BD326) + 1066233547 - 726300325 ^ 0x69C17AC7) {
                        default: {
                            if (this.lr.field_1755 != null) {
                                var10000 = true;
                                break block13;
                            }
                            var4 = 1866825684;
                            continue block13;
                        }
                        case 1204694555: {
                            var10000 = false;
                            break block13;
                        }
                    }
                    break;
                }
                boolean var3 = var10000;
                if (var3) {
                    this.aj = true;
                    this.lr.field_1690.field_1886.method_23481(false);
                    if (this.lr.field_1761 != null) {
                        this.lr.field_1761.method_2925();
                    }
                    var4 = 1909169244;
                } else {
                    var4 = 1557172251;
                }
                block14: while (true) {
                    switch (var4 - 1575989890 + 870101621 + 1322193818 - 334471439 - 1785713686 + 1307396304) {
                        case 167716956: {
                            if (this.jhk > 0) {
                                --this.jhk;
                                this.lr.field_1690.field_1886.method_23481(false);
                                if (this.jhk == 0) {
                                    this.xnf();
                                }
                                var4 = 1228903635;
                                continue block14;
                            }
                            var4 = 715424470;
                            continue block14;
                        }
                        case 518941198: {
                            this.lr.field_1690.field_1886.method_23481(true);
                            ++this.ayk;
                            if (this.ayk >= 40) {
                                this.ayk = 0;
                                ((MinecraftClientAccessor)this.lr).setAttackCooldown(0);
                                this.fnj();
                            }
                            var4 = -1987255504;
                            continue block14;
                        }
                        case 1032420363: {
                            return;
                        }
                        default: {
                            if (this.aj) {
                                this.aj = false;
                                this.jhk = 5;
                                this.lr.field_1690.field_1886.method_23481(false);
                                return;
                            }
                            var4 = 364200228;
                            continue block14;
                        }
                        case 1712685972: {
                            this.ayk = 0;
                            return;
                        }
                        case 2111228520: 
                    }
                    break;
                }
                return;
            }
        }
    }

    public void xnf() {
        int var1 = -1749398675;
        if (this.lr.field_1761 != null) {
            this.lr.field_1761.method_2925();
        }
        var1 = 853624133;
        while (true) {
            switch (((var1 + 757818423 ^ 0x58F6507E) + 283355860 ^ 0x6F89C6AB) + 417304125 + 422335205) {
                case -1589687554: {
                    return;
                }
            }
            ((MinecraftClientAccessor)this.lr).setAttackCooldown(0);
            this.fnj();
            if (this.lr.field_1690 != null) {
                this.lr.field_1690.field_1886.method_23481(true);
            }
            var1 = -1980370778;
        }
    }

    public void fnj() {
        KeyBindingAccessor var1 = (KeyBindingAccessor)this.lr.field_1690.field_1886;
        var1.setTimesPressed(var1.getTimesPressed() + 1);
    }
}

