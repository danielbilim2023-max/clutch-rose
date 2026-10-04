/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2350
 */
package kr;

import kr.am;
import net.minecraft.class_2350;

public class DirectionUtil {
    public static byte mdf = (byte)2;
    public static byte mln = (byte)4;
    public static byte tsu = (byte)8;
    public static byte zjb = (byte)16;
    public static byte ms = (byte)32;
    public static byte zoj = (byte)64;

    public static byte xkf(class_2350 var0) {
        int var1 = -2089290602;
        return switch (((switch (am.cuj[var0.ordinal()] - 1702433927 + 205042660 - 1929582472 - 992781781 + 1607948429 + 215823339) {
            case 1698983545 -> -1071831119;
            case 1698983546 -> 1904521064;
            case 1698983547 -> -896672828;
            case 1698983548 -> -202853549;
            case 1698983549 -> -153419306;
            case 1698983550 -> -649306036;
            default -> -530441558;
        }) - 854405061 ^ 0x652279D3 ^ 0x12B7D7A3) + 2116404773 ^ 0x602B2F31 ^ 0x3450835) {
            case -1538871044 -> 4;
            case 462305477 -> 2;
            case 748569112 -> 64;
            case 979971518 -> throw new MatchException(null, null);
            case 1026878640 -> 8;
            default -> 32;
            case 1459475239 -> 16;
        };
    }

    public static boolean av(int var0, byte var1) {
        return (var0 & var1) == var1;
    }

    public static boolean fcx(int var0, byte var1) {
        return (var0 & var1) != var1;
    }
}

