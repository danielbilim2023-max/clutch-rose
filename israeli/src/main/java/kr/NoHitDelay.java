/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1802
 *  net.minecraft.class_2248
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_3965
 */
package kr;

import java.util.HashSet;
import kr.AttackEvent;
import kr.BlockBreakingEvent;
import kr.BlockSetSetting;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.ItemSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.t;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_239;
import net.minecraft.class_3965;

public class NoHitDelay
extends Module {
    public BooleanSetting me;
    public ItemSetting hi;
    public BooleanSetting wpl;
    public BooleanSetting avo;
    public BlockSetSetting hrc;

    /*
     * Enabled aggressive block sorting
     */
    public NoHitDelay() {
        super("", "", -1, ModuleCategory.COMBAT);
        int var10001;
        int var1 = 1421100648;
        StringBuilder var10002 = new StringBuilder("\u801e\uc026\u0013\u001d\u4025(\u0013\u001c\u4024&\u4023\u4029");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            int var32 = var10002.charAt(var10001) + 70;
            int var10005 = (var32 & 0xFFE0) >> 5;
            int var33 = (var32 & 0xFFE0) >> 5 | var32 << 11;
            int var92 = (((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xFE00) >> 9;
            char var34 = (char)((((var10005 | var32 << 11) & 0xFE00) >> 9 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 7) - 204 - 120);
            var10002.setCharAt(var10001, (char)((var92 | var33 << 7) - 204 - 120));
        }
        String var5 = var10002.toString();
        StringBuilder var36 = new StringBuilder("\uf757\uf823\uf8db\uf813\uf8ff\uf803\uf817\uf7e7\uf8f7\uf8db\uf817\uf7e7\uf84b\uf823\uf81b\uf7e7\uf8fb\uf90b\uf813\uf813\uf7e7\uf84b\uf823\uf81b\uf82f\uf7e7\uf813\uf843\uf823\uf82f\uf8d7\uf723\uf8eb\uf847\uf8db\uf7e7\uf907\uf90b\uf817\uf813");
        for (int var18 = 0; var18 < 40; ++var18) {
            char var67 = var36.charAt(var18);
            int var10006 = (var67 & 0xFFF0) >> 4;
            int var68 = ((var67 & 0xFFF0) >> 4 | var67 << 12) - 49 ^ 0xA9;
            int var110 = ((((var67 & 0xFFF0) >> 4 | var67 << 12) - 49 ^ 0xA9) & 0xC000) >> 14;
            var67 = (char)(((((var10006 | var67 << 12) - 49 ^ 0xA9) & 0xC000) >> 14 | (((var67 & 0xFFF0) >> 4 | var67 << 12) - 49 ^ 0xA9) << 2) + 143);
            var36.setCharAt(var18, (char)((var110 | var68 << 2) + 143));
        }
        this.name = var5;
        this.description = var36.toString();
        var10002 = new StringBuilder("\uf43f\uf85f\uf89f\uf9ff\uef1f\uf3ff\uf99f\uf77f\uf87f");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var39 = var10002.charAt(var10001) - 141 + 207 ^ 0x7E;
            char var40 = (char)(((var39 & 0xFFE0) >> 5 | var39 << 11) + 168);
            var10002.setCharAt(var10001, (char)(((var39 & 0xFFE0) >> 5 | var39 << 11) + 168));
        }
        this.me = new BooleanSetting(var10002.toString(), true);
        var10002 = new StringBuilder("\u1fce\u7fd3\u9fd1\u9fd2");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            int var43 = var10002.charAt(var10001) + 205;
            char var46 = (char)((((((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 & 0xFFFC) >> 2 | ((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 << 14) & 0xFC00) >> 10 | ((((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 & 0xFFFC) >> 2 | ((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 << 14) << 6);
            var10002.setCharAt(var10001, (char)((((((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 & 0xFFFC) >> 2 | ((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 << 14) & 0xFC00) >> 10 | ((((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 & 0xFFFC) >> 2 | ((var43 & 0xFFFE) >> 1 | var43 << 15) - 73 << 14) << 6));
        }
        this.hi = new ItemSetting(var10002.toString(), class_1802.field_8162);
        NoHitDelay var10000 = this;
        var10002 = new StringBuilder("\u00c9\u00dd\u80d1");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            char var49 = var10002.charAt(var10001);
            char var50 = (char)((((var49 & 0x8000) >> 15 | var49 << 1) ^ 0x14) - 178 - 143 ^ 4);
            var10002.setCharAt(var10001, (char)((((var49 & 0x8000) >> 15 | var49 << 1) ^ 0x14) - 178 - 143 ^ 4));
        }
        BooleanSetting var12 = new BooleanSetting(var10002.toString(), true);
        int var26 = 0;
        var36 = new StringBuilder("\u97f9\u0ff9\u27f9\uaff8\u0ff9\u27f9\ubff8\u4fff\uaff8\ud7f8\u4fff\ub7f8\uaff8\ud7f8\ucff8\u4fff\u0ff9\u07f9\uaff8\ub7f8\u4fff\u2ff9\u07f9\ubff8\u27f9\u37f9\uaff8\u27f9\u2ff9\u4fff\uaff8\ud7f8\u4fff\uaff8\u0ff9\u27f9\u4fff\u47f9\u07f9\ubff8");
        block11: while (true) {
            var1 = 1421865980;
            while (true) {
                block19: {
                    switch ((var1 - 870193665 + 1673518215 - 1724477317 - 699725908 ^ 0x1E5D3548) + 1783743547) {
                        default: {
                            var10002 = var36;
                            if (var26 < 39) {
                                char var87 = var36.charAt(var26);
                                char var90 = (char)(((((((var87 & 0xF000) >> 12 | var87 << 4) + 61 & 0xFFF8) >> 3 | ((var87 & 0xF000) >> 12 | var87 << 4) + 61 << 13) ^ 0xF2) & 0xFFE0) >> 5 | (((((var87 & 0xF000) >> 12 | var87 << 4) + 61 & 0xFFF8) >> 3 | ((var87 & 0xF000) >> 12 | var87 << 4) + 61 << 13) ^ 0xF2) << 11);
                                var36.setCharAt(var26, (char)(((((((var87 & 0xF000) >> 12 | var87 << 4) + 61 & 0xFFF8) >> 3 | ((var87 & 0xF000) >> 12 | var87 << 4) + 61 << 13) ^ 0xF2) & 0xFFE0) >> 5 | (((((var87 & 0xF000) >> 12 | var87 << 4) + 61 & 0xFFF8) >> 3 | ((var87 & 0xF000) >> 12 | var87 << 4) + 61 << 13) ^ 0xF2) << 11));
                                ++var26;
                                break block19;
                            } else {
                                var1 = -1498130621;
                                break;
                            }
                        }
                        case 1422934044: {
                            var10002 = var36;
                            if (var26 < 40) {
                                char var77 = var36.charAt(var26);
                                char var80 = (char)((((((((var77 & 0xFFE0) >> 5 | var77 << 11) & 0xFE00) >> 9 | ((var77 & 0xFFE0) >> 5 | var77 << 11) << 7) & 0xE000) >> 13 | ((((var77 & 0xFFE0) >> 5 | var77 << 11) & 0xFE00) >> 9 | ((var77 & 0xFFE0) >> 5 | var77 << 11) << 7) << 3) ^ 0xBF) + 202);
                                var36.setCharAt(var26, (char)((((((((var77 & 0xFFE0) >> 5 | var77 << 11) & 0xFE00) >> 9 | ((var77 & 0xFFE0) >> 5 | var77 << 11) << 7) & 0xE000) >> 13 | ((((var77 & 0xFFE0) >> 5 | var77 << 11) & 0xFE00) >> 9 | ((var77 & 0xFFE0) >> 5 | var77 << 11) << 7) << 3) ^ 0xBF) + 202));
                                ++var26;
                                continue block11;
                            }
                            var1 = -88410935;
                        }
                    }
                    switch ((var1 ^ 0x1AE43551) - 729918346 + 783067502 ^ 0x77DEC5A4 ^ 0x15C95744 ^ 0x27EF2F03) {
                        case -1502543201: {
                            var10000.wpl = var12.aud(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u7bda\u23db\u37db\u07db\u27db\u47db");
                            for (var10001 = 0; var10001 < 6; ++var10001) {
                                int var61 = var10002.charAt(var10001) ^ 0x25;
                                int var105 = (var61 & 0xFFFE) >> 1;
                                int var62 = (var61 & 0xFFFE) >> 1 | var61 << 15;
                                int var106 = (((var61 & 0xFFFE) >> 1 | var61 << 15) & 0xFE00) >> 9;
                                char var63 = (char)(((((var105 | var61 << 15) & 0xFE00) >> 9 | ((var61 & 0xFFFE) >> 1 | var61 << 15) << 7) ^ 0x41) + 163);
                                var10002.setCharAt(var10001, (char)(((var106 | var62 << 7) ^ 0x41) + 163));
                            }
                            var12 = new BooleanSetting(var10002.toString(), false);
                            var26 = 0;
                            var36 = new StringBuilder("\u3505\u36f5\u3625\u3735\u36f5\u3625\u3755\u3275\u3735\u3685\u3275\u3745\u3735\u3685\u3775\u3275\u36f5\u36e5\u3735\u3745\u3275\u3635\u36e5\u3755\u3625\u3645\u3735\u3625\u3635\u3275\u3735\u3685\u3275\u3655\u36b5\u3685\u3645\u36c5\u3745");
                            break;
                        }
                        default: {
                            var10000.avo = var12.aud(var10002.toString());
                            var10001 = 0;
                            var10002 = new StringBuilder("\u16d5\u1a15\u1a55\u1d15\u1955\u1b15\u1a55\u1dd5\u1d15\u0815\u1195\u1b15\u1cd5\u19d5\u1bd5\u1dd5");
                            while (true) {
                                if (var10001 >= 16) {
                                    this.hrc = new BlockSetSetting(var10002.toString(), new HashSet());
                                    this.addSettings(this.me, this.hi, this.wpl, this.avo, this.hrc);
                                    return;
                                }
                                int var56 = (var10002.charAt(var10001) ^ 0x99) - 174 + 34;
                                int var103 = (var56 & 0xFFF8) >> 3;
                                int var57 = (var56 & 0xFFF8) >> 3 | var56 << 13;
                                int var104 = (((var56 & 0xFFF8) >> 3 | var56 << 13) & 0xFFF8) >> 3;
                                char var58 = (char)(((var103 | var56 << 13) & 0xFFF8) >> 3 | ((var56 & 0xFFF8) >> 3 | var56 << 13) << 13);
                                var10002.setCharAt(var10001, (char)(var104 | var57 << 13));
                                ++var10001;
                            }
                        }
                    }
                }
                var1 = -895847321;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public boolean bq() {
        int var1 = 552619404;
        if (this.me.ax()) {
            if (this.mc.field_1724.method_6047().method_7909() == this.hi.lpw()) {
                return true;
            }
            var1 = -1486039361;
        } else {
            var1 = 1585541923;
        }
        switch ((var1 ^ 0x67CFAA9E ^ 0xE231761) - 1254588616 - 848065112 - 1142706791 ^ 0x6978F261) {
            default: {
                return true;
            }
            case 1684592600: 
        }
        return false;
    }

    @EventHandler
    public void dws(AttackEvent var1) {
        int var4 = -414145131;
        if (this.bq()) {
            var4 = -2009135735;
            block10: while (true) {
                switch ((var4 ^ 0x6C12D230 ^ 0x17727C90) - 659056696 - 980165781 ^ 0x2A1A1CAA ^ 0xC238C2B) {
                    case -2024311100: {
                        var1.li();
                        break;
                    }
                    case -1674171323: {
                        class_239 class_2392;
                        if (!this.avo.ax()) break;
                        if (!this.hrc.he().isEmpty() && (class_2392 = this.mc.field_1765) instanceof class_3965) {
                            class_3965 var2 = (class_3965)class_2392;
                            class_2248 var5 = this.mc.field_1687.method_8320(var2.method_17777()).method_26204();
                            if (this.hrc.he().contains(var5)) {
                                return;
                            }
                        }
                        var4 = 2017713586;
                        continue block10;
                    }
                    case -1215131939: {
                        switch (t.ghg[this.mc.field_1765.method_17783().ordinal()] + 1066591849 + 1884124144 - 1462968070 + 1433937930 + 599734654 - 1466329066) {
                            case 2055091442: {
                                var4 = -2030252813;
                                continue block10;
                            }
                            case 2055091443: {
                                var4 = 1621419825;
                                continue block10;
                            }
                        }
                        break;
                    }
                    default: {
                        if (!this.wpl.ax()) break;
                        var1.li();
                        break;
                    }
                    case 1308173289: {
                        return;
                    }
                }
                var4 = -1240076651;
            }
        }
    }

    @EventHandler
    public void dno(BlockBreakingEvent var1) {
        int var4 = -1867511149;
        if (this.bq()) {
            var4 = 1004163927;
            block4: while (true) {
                switch ((var4 ^ 0x6DA51C46) + 1964554832 - 1351605632 - 1291038406 - 915131696 ^ 0x1FFC22B7) {
                    default: {
                        var1.li();
                        break;
                    }
                    case -395014820: {
                        class_239 class_2392;
                        if (this.mc.field_1765.method_17783() != class_239.class_240.field_1332 || !this.avo.ax()) break;
                        if (!this.hrc.he().isEmpty() && (class_2392 = this.mc.field_1765) instanceof class_3965) {
                            class_3965 var2 = (class_3965)class_2392;
                            class_2248 var5 = this.mc.field_1687.method_8320(var2.method_17777()).method_26204();
                            if (this.hrc.he().contains(var5)) {
                                return;
                            }
                        }
                        var4 = -1688722601;
                        continue block4;
                    }
                    case 1484318176: {
                        return;
                    }
                }
                var4 = -874612165;
            }
        }
    }
}

