/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import kr.KryptonClient;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.glfw.GLFW;

public class InputUtil {
    public static String zbg(int var0) {
        switch (var0) {
            case -1: {
                boolean var149 = false;
                StringBuilder var298 = new StringBuilder("Unknown");
                return "Unknown";
            }
            case 0: {
                boolean var147 = false;
                StringBuilder var296 = new StringBuilder("LMB");
                return "LMB";
            }
            case 1: {
                boolean var145 = false;
                StringBuilder var294 = new StringBuilder("RMB");
                return "RMB";
            }
            case 2: {
                boolean var143 = false;
                StringBuilder var292 = new StringBuilder("MMB");
                return "MMB";
            }
            case 3: {
                boolean var141 = false;
                StringBuilder var290 = new StringBuilder("Mouse 4");
                return "Mouse 4";
            }
            case 4: {
                boolean var139 = false;
                StringBuilder var288 = new StringBuilder("Mouse 5");
                return "Mouse 5";
            }
            case 5: {
                boolean var137 = false;
                StringBuilder var286 = new StringBuilder("Mouse 6");
                return "Mouse 6";
            }
            case 6: {
                boolean var135 = false;
                StringBuilder var284 = new StringBuilder("Mouse 7");
                return "Mouse 7";
            }
            case 7: {
                boolean var133 = false;
                StringBuilder var282 = new StringBuilder("Mouse 8");
                return "Mouse 8";
            }
            default: {
                String var1 = GLFW.glfwGetKeyName((int)var0, (int)0);
                if (var1 != null) {
                    return StringUtils.capitalize((String)var1);
                }
                boolean var131 = false;
                StringBuilder var280 = new StringBuilder("None");
                return "None";
            }
            case 32: {
                boolean var129 = false;
                StringBuilder var278 = new StringBuilder("Space");
                return "Space";
            }
            case 39: {
                boolean var127 = false;
                StringBuilder var276 = new StringBuilder("Apostrophe");
                return "Apostrophe";
            }
            case 44: {
                boolean var125 = false;
                StringBuilder var274 = new StringBuilder("Comma");
                return "Comma";
            }
            case 59: {
                boolean var123 = false;
                StringBuilder var272 = new StringBuilder("Semicolon");
                return "Semicolon";
            }
            case 61: {
                boolean var121 = false;
                StringBuilder var270 = new StringBuilder("Equals");
                return "Equals";
            }
            case 91: {
                boolean var119 = false;
                StringBuilder var268 = new StringBuilder("Left Bracket");
                return "Left Bracket";
            }
            case 92: {
                boolean var117 = false;
                StringBuilder var266 = new StringBuilder("Backslash");
                return "Backslash";
            }
            case 93: {
                boolean var115 = false;
                StringBuilder var264 = new StringBuilder("Right Bracket");
                return "Right Bracket";
            }
            case 96: {
                boolean var113 = false;
                StringBuilder var262 = new StringBuilder("Grave Accent");
                return "Grave Accent";
            }
            case 161: {
                boolean var111 = false;
                StringBuilder var260 = new StringBuilder("World 1");
                return "World 1";
            }
            case 162: {
                boolean var109 = false;
                StringBuilder var258 = new StringBuilder("World 2");
                return "World 2";
            }
            case 256: {
                boolean var107 = false;
                StringBuilder var256 = new StringBuilder("Esc");
                return "Esc";
            }
            case 257: {
                boolean var105 = false;
                StringBuilder var254 = new StringBuilder("Enter");
                return "Enter";
            }
            case 258: {
                boolean var103 = false;
                StringBuilder var252 = new StringBuilder("Tab");
                return "Tab";
            }
            case 259: {
                boolean var101 = false;
                StringBuilder var250 = new StringBuilder("Backspace");
                return "Backspace";
            }
            case 260: {
                boolean var99 = false;
                StringBuilder var248 = new StringBuilder("Insert");
                return "Insert";
            }
            case 261: {
                boolean var97 = false;
                StringBuilder var246 = new StringBuilder("Delete");
                return "Delete";
            }
            case 262: {
                boolean var95 = false;
                StringBuilder var244 = new StringBuilder("Arrow Right");
                return "Arrow Right";
            }
            case 263: {
                boolean var93 = false;
                StringBuilder var242 = new StringBuilder("Arrow Left");
                return "Arrow Left";
            }
            case 264: {
                boolean var91 = false;
                StringBuilder var240 = new StringBuilder("Arrow Down");
                return "Arrow Down";
            }
            case 265: {
                boolean var89 = false;
                StringBuilder var238 = new StringBuilder("Arrow Up");
                return "Arrow Up";
            }
            case 266: {
                boolean var87 = false;
                StringBuilder var236 = new StringBuilder("Page Up");
                return "Page Up";
            }
            case 267: {
                boolean var85 = false;
                StringBuilder var234 = new StringBuilder("Page Down");
                return "Page Down";
            }
            case 268: {
                boolean var83 = false;
                StringBuilder var232 = new StringBuilder("Home");
                return "Home";
            }
            case 269: {
                boolean var81 = false;
                StringBuilder var230 = new StringBuilder("End");
                return "End";
            }
            case 280: {
                boolean var79 = false;
                StringBuilder var228 = new StringBuilder("Caps Lock");
                return "Caps Lock";
            }
            case 281: {
                boolean var77 = false;
                StringBuilder var226 = new StringBuilder("Scroll Lock");
                return "Scroll Lock";
            }
            case 282: {
                boolean var75 = false;
                StringBuilder var224 = new StringBuilder("Num Lock");
                return "Num Lock";
            }
            case 283: {
                boolean var73 = false;
                StringBuilder var222 = new StringBuilder("Print Screen");
                return "Print Screen";
            }
            case 284: {
                boolean var71 = false;
                StringBuilder var220 = new StringBuilder("Pause");
                return "Pause";
            }
            case 290: {
                boolean var69 = false;
                StringBuilder var218 = new StringBuilder("F1");
                return "F1";
            }
            case 291: {
                boolean var67 = false;
                StringBuilder var216 = new StringBuilder("F2");
                return "F2";
            }
            case 292: {
                boolean var65 = false;
                StringBuilder var214 = new StringBuilder("F3");
                return "F3";
            }
            case 293: {
                boolean var63 = false;
                StringBuilder var212 = new StringBuilder("F4");
                return "F4";
            }
            case 294: {
                boolean var61 = false;
                StringBuilder var210 = new StringBuilder("F5");
                return "F5";
            }
            case 295: {
                boolean var59 = false;
                StringBuilder var208 = new StringBuilder("F6");
                return "F6";
            }
            case 296: {
                boolean var57 = false;
                StringBuilder var206 = new StringBuilder("F7");
                return "F7";
            }
            case 297: {
                boolean var55 = false;
                StringBuilder var204 = new StringBuilder("F8");
                return "F8";
            }
            case 298: {
                boolean var53 = false;
                StringBuilder var202 = new StringBuilder("F9");
                return "F9";
            }
            case 299: {
                boolean var51 = false;
                StringBuilder var200 = new StringBuilder("F10");
                return "F10";
            }
            case 300: {
                boolean var49 = false;
                StringBuilder var198 = new StringBuilder("F11");
                return "F11";
            }
            case 301: {
                boolean var47 = false;
                StringBuilder var196 = new StringBuilder("F12");
                return "F12";
            }
            case 302: {
                boolean var45 = false;
                StringBuilder var194 = new StringBuilder("F13");
                return "F13";
            }
            case 303: {
                boolean var43 = false;
                StringBuilder var192 = new StringBuilder("F14");
                return "F14";
            }
            case 304: {
                boolean var41 = false;
                StringBuilder var190 = new StringBuilder("F15");
                return "F15";
            }
            case 305: {
                boolean var39 = false;
                StringBuilder var188 = new StringBuilder("F16");
                return "F16";
            }
            case 306: {
                boolean var37 = false;
                StringBuilder var186 = new StringBuilder("F17");
                return "F17";
            }
            case 307: {
                boolean var35 = false;
                StringBuilder var184 = new StringBuilder("F18");
                return "F18";
            }
            case 308: {
                boolean var33 = false;
                StringBuilder var182 = new StringBuilder("F19");
                return "F19";
            }
            case 309: {
                boolean var31 = false;
                StringBuilder var180 = new StringBuilder("F20");
                return "F20";
            }
            case 310: {
                boolean var29 = false;
                StringBuilder var178 = new StringBuilder("F21");
                return "F21";
            }
            case 311: {
                boolean var27 = false;
                StringBuilder var176 = new StringBuilder("F22");
                return "F22";
            }
            case 312: {
                boolean var25 = false;
                StringBuilder var174 = new StringBuilder("F23");
                return "F23";
            }
            case 313: {
                boolean var23 = false;
                StringBuilder var172 = new StringBuilder("F24");
                return "F24";
            }
            case 314: {
                boolean var21 = false;
                StringBuilder var170 = new StringBuilder("F25");
                return "F25";
            }
            case 335: {
                boolean var19 = false;
                StringBuilder var168 = new StringBuilder("Numpad Enter");
                return "Numpad Enter";
            }
            case 340: {
                boolean var17 = false;
                StringBuilder var166 = new StringBuilder("Left Shift");
                return "Left Shift";
            }
            case 341: {
                boolean var15 = false;
                StringBuilder var164 = new StringBuilder("Left Control");
                return "Left Control";
            }
            case 342: {
                boolean var13 = false;
                StringBuilder var162 = new StringBuilder("Left Alt");
                return "Left Alt";
            }
            case 343: {
                boolean var11 = false;
                StringBuilder var160 = new StringBuilder("Left Super");
                return "Left Super";
            }
            case 344: {
                boolean var9 = false;
                StringBuilder var158 = new StringBuilder("Right Shift");
                return "Right Shift";
            }
            case 345: {
                boolean var7 = false;
                StringBuilder var156 = new StringBuilder("Right Control");
                return "Right Control";
            }
            case 346: {
                boolean var5 = false;
                StringBuilder var154 = new StringBuilder("Right Alt");
                return "Right Alt";
            }
            case 347: {
                boolean var3 = false;
                StringBuilder var152 = new StringBuilder("Right Super");
                return "Right Super";
            }
            case 348: 
        }
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Menu");
        return "Menu";
    }

    public static boolean mc(int var0) {
        return var0 <= 8 ? GLFW.glfwGetMouseButton((long)KryptonClient.lr.method_22683().method_4490(), (int)var0) == 1 : GLFW.glfwGetKey((long)KryptonClient.lr.method_22683().method_4490(), (int)var0) == 1;
    }

    public static void vn(boolean var0) {
        KryptonClient.lr.field_1690.field_1832.method_23481(((Boolean)KryptonClient.lr.field_1690.method_42449().method_41753()).booleanValue() ? KryptonClient.lr.field_1690.field_1832.method_1434() != var0 : var0);
    }
}

