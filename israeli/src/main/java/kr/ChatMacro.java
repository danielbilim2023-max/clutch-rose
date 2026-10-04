/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_408
 */
package kr;

import java.util.Iterator;
import kr.BooleanSetting;
import kr.ClickGuiScreen;
import kr.EventHandler;
import kr.KeyEvent;
import kr.MacroEntry;
import kr.MacroListSetting;
import kr.ModScreen;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseEvent;
import net.minecraft.class_408;

public class ChatMacro
extends Module {
    public MacroListSetting xw;
    public BooleanSetting di;

    public ChatMacro() {
        super("Chat Macro", "Bind chat messages and commands to keys", -1, ModuleCategory.CLIENT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Chat Macro");
        String var2 = "Chat Macro";
        boolean var10 = false;
        StringBuilder var24 = new StringBuilder("Bind chat messages and commands to keys");
        var10001 = false;
        var10002 = new StringBuilder("Macros");
        MacroListSetting var5 = new MacroListSetting("Macros").yo();
        boolean var14 = false;
        var24 = new StringBuilder("Click to manage chat macros");
        this.xw = var5.ngr("Click to manage chat macros");
        var10001 = false;
        var10002 = new StringBuilder("Work in GUIs");
        BooleanSetting var8 = new BooleanSetting("Work in GUIs", false);
        boolean var18 = false;
        var24 = new StringBuilder("Allow macros to trigger while a GUI screen is open");
        this.di = var8.aud("Allow macros to trigger while a GUI screen is open");
        this.addSettings(this.xw, this.di);
    }

    @EventHandler
    public void yup(KeyEvent var1) {
        int var4 = 1205052796;
        if (this.mc.field_1724 != null) {
            var4 = -1966810837;
            block10: while (true) {
                switch ((var4 - 1769869165 + 91942807 ^ 0x3DEEA886) + 1266760161 ^ 0x7E0B20CE ^ 0x14EE5127) {
                    case -231933176: {
                        if (this.mc.field_1755 instanceof ClickGuiScreen) {
                            return;
                        }
                        var4 = 1484334000;
                        continue block10;
                    }
                    case 206912093: {
                        if (this.mc.field_1755 instanceof class_408) {
                            return;
                        }
                        var4 = 939738350;
                        continue block10;
                    }
                    default: {
                        if (var1.wad != 1) {
                            return;
                        }
                        var4 = -1762159063;
                        continue block10;
                    }
                    case 813263199: {
                        Iterator var2 = this.xw.ifyy().iterator();
                        block11: while (true) {
                            var4 = 1754912859;
                            while (true) {
                                switch (var4 + 685659720 - 1282530363 + 105302168 - 1874541514 + 1555593300 ^ 0x3F2A90AC) {
                                    default: {
                                        return;
                                    }
                                    case 123782950: 
                                }
                                if (var2.hasNext()) {
                                    MacroEntry var3 = (MacroEntry)var2.next();
                                    if (var3.upv != var1.ubd.comp_4795() || var3.upv == -1) continue block11;
                                    this.fc(var3.ke);
                                }
                                var4 = 472393088;
                            }
                            break;
                        }
                    }
                    case 1602926230: {
                        if (this.mc.field_1755 instanceof ModScreen) {
                            return;
                        }
                        var4 = -727049892;
                        continue block10;
                    }
                    case 2147259604: 
                }
                if (!this.di.ax() && this.mc.field_1755 != null) {
                    return;
                }
                var4 = 1930991557;
            }
        }
    }

    @EventHandler
    public void yj(MouseEvent var1) {
        int var4 = 1012504461;
        if (this.mc.field_1724 != null) {
            var4 = 447220933;
            block10: while (true) {
                switch (((var4 ^ 0x6C1388E8) - 1305999544 ^ 0x722887 ^ 0x55FBF906) - 1744234313 ^ 0x2DF89126) {
                    case -1875420784: {
                        if (!this.di.ax() && this.mc.field_1755 != null) {
                            return;
                        }
                        var4 = -1099324683;
                        continue block10;
                    }
                    case -650240952: {
                        if (this.mc.field_1755 instanceof ClickGuiScreen) {
                            return;
                        }
                        var4 = -768278562;
                        continue block10;
                    }
                    case 511188975: {
                        if (this.mc.field_1755 instanceof ModScreen) {
                            return;
                        }
                        var4 = 991892742;
                        continue block10;
                    }
                    default: {
                        if (this.mc.field_1755 instanceof class_408) {
                            return;
                        }
                        var4 = 1891969187;
                        continue block10;
                    }
                    case 1155295421: {
                        if (var1.wad != 1) {
                            return;
                        }
                        var4 = 1754398616;
                        continue block10;
                    }
                    case 1456756438: 
                }
                break;
            }
            Iterator var2 = this.xw.ifyy().iterator();
            block11: while (true) {
                var4 = -722236730;
                while (true) {
                    switch ((var4 - 1390514926 - 1246285527 ^ 0x6F9DA210) - 1297478165 - 1929943812 - 1029504723) {
                        case 1119020489: {
                            return;
                        }
                    }
                    if (var2.hasNext()) {
                        MacroEntry var3 = (MacroEntry)var2.next();
                        if (var3.upv != var1.dpy.method_74245() || var3.upv == -1) continue block11;
                        this.fc(var3.ke);
                    }
                    var4 = -853658262;
                }
                break;
            }
        }
    }

    public void fc(String var1) {
        int var2 = -315444776;
        var2 = var1 != null && !var1.isEmpty() ? -1070655014 : -2009218054;
        block5: while (true) {
            switch ((var2 + 935244190 - 1868556644 - 1422188913 + 426914314 ^ 0x52EC0F13) + 208087073) {
                case -1816823718: {
                    this.mc.method_1562().method_45729(var1);
                    break;
                }
                case -1160455520: {
                    return;
                }
                case 742286815: {
                    if (!var1.startsWith("/")) {
                        var2 = 1217807959;
                        continue block5;
                    }
                    this.mc.method_1562().method_45730(var1.substring(1));
                    break;
                }
                default: {
                    return;
                }
            }
            var2 = 1869980825;
        }
    }
}

