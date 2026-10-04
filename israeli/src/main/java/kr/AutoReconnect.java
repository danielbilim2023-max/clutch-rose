/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_639
 *  net.minecraft.class_642
 */
package kr;

import java.util.Objects;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.ServerConnectEvent;
import kr.StringSetting;
import kr.WorldTickEvent;
import net.minecraft.class_639;
import net.minecraft.class_642;

public class AutoReconnect
extends Module {
    public NumberSetting wb;
    public BooleanSetting icx;
    public BooleanSetting jd;
    public StringSetting avt;
    public class_639 wxd;
    public class_642 fc;
    public int rqu;

    /*
     * Enabled aggressive block sorting
     */
    public AutoReconnect() {
        super("", "", -1, ModuleCategory.MISC);
        int var10001;
        int var1 = 1989611165;
        StringBuilder var10002 = new StringBuilder("\u3382\u0381\uff81\ueb81\uaf82\u7782\uc381\ubb81\ueb81\ue781\ue781\uc381\ubb81\uff81");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            int var39 = var10002.charAt(var10001) + 73;
            int var10005 = (var39 & 0x8000) >> 15;
            int var40 = ((var39 & 0x8000) >> 15 | var39 << 1) ^ 0x6B;
            int var110 = ((((var39 & 0x8000) >> 15 | var39 << 1) ^ 0x6B) & 0xF800) >> 11;
            char var41 = (char)(((((var10005 | var39 << 1) ^ 0x6B) & 0xF800) >> 11 | (((var39 & 0x8000) >> 15 | var39 << 1) ^ 0x6B) << 5) + 149);
            var10002.setCharAt(var10001, (char)((var110 | var40 << 5) + 149));
        }
        String var6 = var10002.toString();
        StringBuilder var43 = new StringBuilder("\u80e8\u80f7\u40f7\u00f4\u80f5\u80f0\u40f7\u80f2\u00f3\u80f0\u40f5\u40f5\u80f6\u40e0\uc0f4\u80f3\u00f3\u00f4\uc0f5\uc0f5\u80f3\u00f3\u40f7\u00f7\u40e0\u00f6\u40f2\u80f3\uc0f5\u40e0\u40f3\u80f2\u00f7\u00f3\u00f4\uc0f5\uc0f5\u80f3\u00f3\u40f7\u80f3\u40f3\u40e0\uc0f3\uc0f4\u00f4\u80f5\u40e0\u80f0\u40e0\u00f7\u80f3\uc0f4\uc0f7\u80f3\uc0f4");
        for (int var21 = 0; var21 < 56; ++var21) {
            int var72 = var43.charAt(var21) ^ 0xC1;
            int var10006 = (var72 & 0xFFFE) >> 1;
            int var73 = (var72 & 0xFFFE) >> 1 | var72 << 15;
            int var132 = (((var72 & 0xFFFE) >> 1 | var72 << 15) & 0xE000) >> 13;
            char var74 = (char)((((var10006 | var72 << 15) & 0xE000) >> 13 | ((var72 & 0xFFFE) >> 1 | var72 << 15) << 3) - 46 - 55);
            var43.setCharAt(var21, (char)((var132 | var73 << 3) - 46 - 55));
        }
        this.name = var6;
        this.description = var43.toString();
        var10002 = new StringBuilder("\u401f\u6023\u4024\ue022\ue025");
        for (var10001 = 0; var10001 < 5; ++var10001) {
            int var46 = var10002.charAt(var10001) + 179 - 179;
            char var47 = (char)(((var46 & 0xE000) >> 13 | var46 << 3) + 72 - 254);
            var10002.setCharAt(var10001, (char)(((var46 & 0xE000) >> 13 | var46 << 3) + 72 - 254));
        }
        NumberSetting var9 = new NumberSetting(var10002.toString(), 3.5, 60.0, 0.0, 0.1);
        var43 = new StringBuilder("\u32ab\u352b\u34cb\u2c2b\u344b\u35cb\u360b\u36cb\u35eb\u36ab\u2c2b\u360b\u34eb\u2c2b\u368b\u34cb\u348b\u360b\u35eb\u34ab\u368b\u2c2b\u36ab\u360b\u2c2b\u370b\u344b\u354b\u36ab\u2c2b\u346b\u34cb\u34eb\u360b\u366b\u34cb\u2c2b\u366b\u34cb\u348b\u360b\u35eb\u35eb\u34cb\u348b\u36ab\u354b\u35eb\u350b\u2c2b\u36ab\u360b\u2c2b\u36ab\u352b\u34cb\u2c2b\u368b\u34cb\u366b\u36eb\u34cb\u366b");
        for (int var25 = 0; var25 < 63; ++var25) {
            char var78 = var43.charAt(var25);
            char var81 = (char)((((((((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) & 0xFFF8) >> 3 | (((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) << 13) & 0xFFC0) >> 6 | (((((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) & 0xFFF8) >> 3 | (((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) << 13) << 10) - 65);
            var43.setCharAt(var25, (char)((((((((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) & 0xFFF8) >> 3 | (((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) << 13) & 0xFFC0) >> 6 | (((((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) & 0xFFF8) >> 3 | (((var78 & 0xF000) >> 12 | var78 << 4) ^ 0xB2) << 13) << 10) - 65));
        }
        this.wb = var9.oih(var43.toString());
        AutoReconnect var10000 = this;
        var10002 = new StringBuilder("\uff98\uffb9\uffac\uffad\uff70\uff92\uffbd\uffbc\uffbc\uffb7\uffb6\uffc3");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 180 ^ 0x4D ^ 0xD4 ^ 0xF0 ^ 0x6D));
        }
        BooleanSetting var12 = new BooleanSetting(var10002.toString(), false);
        int var29 = 0;
        var43 = new StringBuilder("\uc015\u401a\u001b\u001b\b\u001a\u401a\u0019\u4019\b\u001d\u001a\u4019\b\u8018\u401d\u001d\u001d\uc01b\u801b\uc01c\b\u801c\u4019\u001b\u4018\u001d\u4019\u0019\b\u001d\uc01b\b\u4010\u401d\u001d\uc01b\b\u8014\u4019\uc018\uc01b\u801b\u801b\u4019\uc018\u001d");
        block11: while (true) {
            var1 = 1873109433;
            while (true) {
                block21: {
                    switch (((var1 + 1040312038 ^ 0x78978578) - 1606658469 ^ 0x5EA6521E) + 1781921680 - 1268745932) {
                        default: {
                            var10002 = var43;
                            if (var29 < 47) {
                                char var105 = var43.charAt(var29);
                                char var108 = (char)((((((((var105 & 0xFE00) >> 9 | var105 << 7) & 0xFFE0) >> 5 | ((var105 & 0xFE00) >> 9 | var105 << 7) << 11) ^ 0xC) & 0xFFFE) >> 1 | (((((var105 & 0xFE00) >> 9 | var105 << 7) & 0xFFE0) >> 5 | ((var105 & 0xFE00) >> 9 | var105 << 7) << 11) ^ 0xC) << 15) + 27);
                                var43.setCharAt(var29, (char)((((((((var105 & 0xFE00) >> 9 | var105 << 7) & 0xFFE0) >> 5 | ((var105 & 0xFE00) >> 9 | var105 << 7) << 11) ^ 0xC) & 0xFFFE) >> 1 | (((((var105 & 0xFE00) >> 9 | var105 << 7) & 0xFFE0) >> 5 | ((var105 & 0xFE00) >> 9 | var105 << 7) << 11) ^ 0xC) << 15) + 27));
                                ++var29;
                                break block21;
                            } else {
                                var1 = 1606506016;
                                break;
                            }
                        }
                        case 1247930144: {
                            var10002 = var43;
                            if (var29 < 47) {
                                char var84 = var43.charAt(var29);
                                char var89 = (char)((((((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) & 0xF000) >> 12 | ((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) << 4) & 0xFFC0) >> 6 | ((((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) & 0xF000) >> 12 | ((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) << 4) << 10);
                                var43.setCharAt(var29, (char)((((((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) & 0xF000) >> 12 | ((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) << 4) & 0xFFC0) >> 6 | ((((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) & 0xF000) >> 12 | ((((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) & 0) >> 16 | ((((var84 & 0xFFFC) >> 2 | var84 << 14) & 0xFC00) >> 10 | ((var84 & 0xFFFC) >> 2 | var84 << 14) << 6) << 0) << 4) << 10));
                                ++var29;
                                continue block11;
                            }
                            var1 = -1552398316;
                        }
                    }
                    switch ((var1 ^ 0x5453010D ^ 0x4C7EB502 ^ 0x29F65D1B) - 184923280 + 1764420937 ^ 0x62771AEB) {
                        case -1832926382: {
                            var10000.icx = var12.aud(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u1334\ucb34\uaf34\ud734\ue4cb\u2334\uaf34\ue4cb\u3f34\ua334\ubb34\uaf34");
                            for (var10001 = 0; var10001 < 12; ++var10001) {
                                int var66 = var10002.charAt(var10001) ^ 0xB4;
                                int var127 = (var66 & 0xFF80) >> 7;
                                int var67 = ((var66 & 0xFF80) >> 7 | var66 << 9) ^ 0xF7;
                                int var128 = ((((var66 & 0xFF80) >> 7 | var66 << 9) ^ 0xF7) & 0xFFF8) >> 3;
                                char var68 = (char)(((((var127 | var66 << 9) ^ 0xF7) & 0xFFF8) >> 3 | (((var66 & 0xFF80) >> 7 | var66 << 9) ^ 0xF7) << 13) + 57);
                                var10002.setCharAt(var10001, (char)((var128 | var67 << 13) + 57));
                            }
                            var12 = new BooleanSetting(var10002.toString(), false);
                            var29 = 0;
                            var43 = new StringBuilder("\u001f&\u802a\u8027\u8001 \u8001')** \u802a\u8027\u8001-\u8025&\u802a\u8001,).\u8001\u8028&')\u802a\u802a&'\u802f\u8001\u802f)\u8001\u802f\u8025&\u8001/&\u8028\u802e&\u8028");
                            break;
                        }
                        default: {
                            var10000.jd = var12.aud(var10002.toString());
                            var10002 = new StringBuilder("\u06f4\u0770\u0638\u06e0\u0774\u075c\u0770\u0638\u06c4\u0774\u076c\u076c\u073c\u0770\u0748");
                            for (var10001 = 0; var10001 < 15; ++var10001) {
                                char var57 = var10002.charAt(var10001);
                                int var122 = (var57 & 0xFFFC) >> 2;
                                int var58 = ((var57 & 0xFFFC) >> 2 | var57 << 14) - 248 + 25;
                                int var123 = (((var57 & 0xFFFC) >> 2 | var57 << 14) - 248 + 25 & 0xFFFF) >> 0;
                                char var59 = (char)((((var122 | var57 << 14) - 248 + 25 & 0xFFFF) >> 0 | ((var57 & 0xFFFC) >> 2 | var57 << 14) - 248 + 25 << 16) - 143);
                                var10002.setCharAt(var10001, (char)((var123 | var58 << 16) - 143));
                            }
                            String var15 = var10002.toString();
                            var43 = new StringBuilder("\u7f79\u1f62\u7f61\ubf61\ubf5e\u1f77\u3f79");
                            for (int var33 = 0; var33 < 7; ++var33) {
                                int var95 = var43.charAt(var33) + 111;
                                char var96 = (char)((((var95 & 0xE000) >> 13 | var95 << 3) + 150 ^ 0x8E) + 216);
                                var43.setCharAt(var33, (char)((((var95 & 0xE000) >> 13 | var95 << 3) + 150 ^ 0x8E) + 216));
                            }
                            StringSetting var16 = new StringSetting(var15, var43.toString());
                            int var35 = 0;
                            var43 = new StringBuilder("\u018e\u01a2\u019f\u015a\u019d\u01a9\u01a7\u01a7\u019b\u01a8\u019e\u015a\u01ae\u01a9\u015a\u01ad\u019f\u01a8\u019e\u015a\u01b1\u01a2\u019f\u01a8\u015a\u01b3\u01a9\u01af\u015a\u01ac\u019f\u019d\u01a9\u01a8\u01a8\u019f\u019d\u01ae");
                            while (true) {
                                if (var35 >= 38) {
                                    this.avt = var16.ql(var43.toString());
                                    this.rqu = -1;
                                    StringSetting var4 = this.avt;
                                    BooleanSetting var17 = this.jd;
                                    Objects.requireNonNull(var17);
                                    var4.visible(var17::ax);
                                    this.addSettings(this.wb, this.icx, this.jd, this.avt);
                                    return;
                                }
                                int var99 = var43.charAt(var35) + 57 - 144 - 227;
                                int var142 = (var99 & 0) >> 16;
                                int var100 = (var99 & 0) >> 16 | var99 << 0;
                                int var143 = (((var99 & 0) >> 16 | var99 << 0) & 0xFFFF) >> 0;
                                char var101 = (char)(((var142 | var99 << 0) & 0xFFFF) >> 0 | ((var99 & 0) >> 16 | var99 << 0) << 16);
                                var43.setCharAt(var35, (char)(var143 | var100 << 16));
                                ++var35;
                            }
                        }
                    }
                }
                var1 = 401827689;
            }
            break;
        }
    }

    public double xbd() {
        return this.wb.apn();
    }

    public boolean dyh() {
        return this.icx.ax();
    }

    @EventHandler
    public void er(ServerConnectEvent var1) {
        this.wxd = var1.gwe();
        this.fc = var1.wye();
    }

    @EventHandler
    public void aw(GameJoinEvent var1) {
        int var2 = 113145317;
        if (this.jd.ax()) {
            var2 = 2089278310;
            while (true) {
                switch (((var2 + 1036145400 ^ 0x305AF0F0) - 769628238 + 741393067 ^ 0x482B94B1) - 1620939718) {
                    case 1560698227: {
                        this.rqu = 20;
                        return;
                    }
                }
                if (this.avt.kk().isEmpty()) {
                    return;
                }
                var2 = -1985251101;
            }
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var3 = 1589556068;
        if (this.rqu >= 0) {
            var3 = 376345773;
            block8: while (true) {
                switch ((var3 + 1798965846 + 933428808 - 384531288 - 1709105259 ^ 0x43F74879) + 1643883039) {
                    case -512642032: {
                        if (this.rqu > 0) {
                            --this.rqu;
                            return;
                        }
                        var3 = 1846435615;
                        continue block8;
                    }
                }
                break;
            }
            this.rqu = -1;
            String var2 = this.avt.kk();
            var3 = this.mc.field_1724 != null && !var2.isEmpty() ? -1752203136 : -1238117558;
            block9: while (true) {
                switch (var3 - 1381868914 - 364383453 - 1122096950 - 483226564 - 592896893 + 778813161) {
                    case -1417776512: {
                        return;
                    }
                    case -622895453: {
                        if (!var2.startsWith("/")) {
                            var3 = -693602805;
                            continue block9;
                        }
                        this.mc.field_1724.field_3944.method_45730(var2.substring(1));
                        break;
                    }
                    default: {
                        return;
                    }
                    case 435704878: {
                        this.mc.field_1724.field_3944.method_45729(var2);
                    }
                }
                var3 = 1747883101;
            }
        }
    }

    public class_639 btr() {
        return this.wxd;
    }

    public class_642 mwv() {
        return this.fc;
    }
}

