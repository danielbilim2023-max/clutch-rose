/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import java.util.List;
import kr.KryptonColor;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import kr.StringListScreen;
import kr.StringListSetting;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class StringListWidget
extends SettingWidget {
    public StringListSetting mz;
    public KryptonColor ury = new KryptonColor(30, 30, 35);
    public KryptonColor uph = new KryptonColor(60, 60, 65);
    public float ce = 4.0f;
    public int yl = 15;

    public StringListWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.mz = (StringListSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + 9;
        String var15 = this.mz.getName();
        String var7 = var15 + ":";
        var1.gh(var7, var5, var6, SettingWidget.ka);
        String var16 = this.mz.getName();
        StringBuilder var10000 = new StringBuilder().append(var16);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var8 = var10000.append(": ").toString();
        double var9 = (double)var5 + var1.yuj(var8) + 5.0;
        int var11 = (int)((double)this.jh() - var9 + (double)this.xpx() - 5.0);
        int var12 = var6 - 2;
        int var13 = 18;
        var1.ncd(this.uph, var9, var12, var9 + (double)var11, var12 + var13, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(this.ury, var9 + 1.0, var12 + 1, var9 + (double)var11 - 1.0, var12 + var13 - 1, 3.5, 3.5, 3.5, 3.5);
        String var14 = this.ak();
        var1.gh(var14, var9 + 4.0, var12 + 3, this.kvk);
    }

    public String ak() {
        String var2;
        int var9;
        block25: {
            StringBuilder var10001;
            int var10000;
            var9 = 1862533629;
            List var1 = this.mz.jk();
            if (var1.isEmpty()) {
                var10000 = 0;
                var10001 = new StringBuilder("\ueb93\ueb93\ueb93");
                var9 = 1690205857;
            } else {
                var9 = -1398486476;
                block15: while (true) {
                    switch ((var9 + 529027590 - 1165955308 ^ 0x6280BEB6 ^ 0x1EB2A359 ^ 0x119A54CA) - 1593892659) {
                        case -1945803976: {
                            if (var1.size() == 1) {
                                var2 = (String)var1.get(0);
                                if (var2.length() <= 15) {
                                    return var2;
                                }
                                var9 = -798164455;
                                break block25;
                            }
                            var9 = -133696062;
                            continue block15;
                        }
                        default: {
                            var10000 = 0;
                            var10001 = new StringBuilder("\ubc2f\ubbcf");
                            var9 = -1239616188;
                            break block15;
                        }
                    }
                    break;
                }
            }
            block16: while (true) {
                switch (((var9 - 796778719 ^ 0x1E799F06) - 305244763 ^ 0x19B0B596) - 1479792081 ^ 0x6EAD0047) {
                    default: {
                        if (var10000 >= 3) {
                            var9 = -848309740;
                            switch ((var9 ^ 0x402D31C2 ^ 0x56BFECAD) - 1154255836 + 1569726375 ^ 0x1A9CF93C ^ 0x2A35A8D7) {
                                case -1566652292: {
                                    var2 = String.join((CharSequence)var10001.toString(), var1);
                                    if (var2.length() <= 15) {
                                        return var2;
                                    }
                                    var9 = 492857375;
                                    break block16;
                                }
                            }
                            return var10001.toString();
                        }
                        int var26 = var10001.charAt(var10000) + 27;
                        int var48 = (var26 & 0xFFF0) >> 4;
                        int var27 = ((var26 & 0xFFF0) >> 4 | var26 << 12) ^ 0xBA;
                        int var49 = ((((var26 & 0xFFF0) >> 4 | var26 << 12) ^ 0xBA) & 0xFE00) >> 9;
                        char var28 = (char)(((((var48 | var26 << 12) ^ 0xBA) & 0xFE00) >> 9 | (((var26 & 0xFFF0) >> 4 | var26 << 12) ^ 0xBA) << 7) - 73);
                        var10001.setCharAt(var10000, (char)((var49 | var27 << 7) - 73));
                        ++var10000;
                        var9 = 1690205857;
                        continue block16;
                    }
                    case 679313034: {
                        if (var10000 >= 2) {
                            var9 = 1877399715;
                            switch ((var9 ^ 0x402D31C2 ^ 0x56BFECAD) - 1154255836 + 1569726375 ^ 0x1A9CF93C ^ 0x2A35A8D7) {
                                case -1566652292: {
                                    var2 = String.join((CharSequence)var10001.toString(), var1);
                                    if (var2.length() <= 15) {
                                        return var2;
                                    }
                                    var9 = 492857375;
                                    break block16;
                                }
                            }
                            return var10001.toString();
                        }
                        char var21 = var10001.charAt(var10000);
                        int var10004 = (var21 & 0xC000) >> 14;
                        int var22 = ((var21 & 0xC000) >> 14 | var21 << 2) + 91 + 166;
                        int var47 = (((var21 & 0xC000) >> 14 | var21 << 2) + 91 + 166 & 0xFFE0) >> 5;
                        var21 = (char)((((var10004 | var21 << 2) + 91 + 166 & 0xFFE0) >> 5 | ((var21 & 0xC000) >> 14 | var21 << 2) + 91 + 166 << 11) + 159);
                        var10001.setCharAt(var10000, (char)((var47 | var22 << 11) + 159));
                        ++var10000;
                        var9 = -1239616188;
                        continue block16;
                    }
                }
                break;
            }
        }
        switch ((var9 - 718022495 + 38532767 - 938207244 ^ 0x54AADD7A ^ 0x2D9CF46B) + 1191716528) {
            default: {
                String var4 = var2.substring(0, 12);
                StringBuilder var14 = new StringBuilder().append(var4);
                boolean var19 = false;
                StringBuilder var32 = new StringBuilder("...");
                return var14.append("...").toString();
            }
            case 1346301708: 
        }
        String var3 = var2.substring(0, 12);
        StringBuilder var13 = new StringBuilder().append(var3);
        boolean var17 = false;
        StringBuilder var30 = new StringBuilder("...");
        return var13.append("...").toString();
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new StringListScreen(this, this.mz));
        }
        super.yr(var1, var2);
    }
}

