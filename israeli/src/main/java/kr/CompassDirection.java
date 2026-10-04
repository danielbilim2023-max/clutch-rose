/*
 * Decompiled with CFR 0.152.
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.KryptonEnum;

public class CompassDirection
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static CompassDirection wkt;
    public static CompassDirection yem;
    public static CompassDirection dmx;
    public static CompassDirection ysq;
    public static CompassDirection ner;
    public static CompassDirection gra;
    public static CompassDirection haf;
    public static CompassDirection zwf;

    public CompassDirection(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
    }

    public CompassDirection ngq() {
        int var1 = 306851407;
        return switch (((switch (((this.ordinal() - 925593684 ^ 0x609BA940) - 1336195340 ^ 0x24931B46) - 900863004 + 2108631989) {
            case -1003057607 -> -1452683164;
            case -1003057606 -> 1770339918;
            case -1003057605 -> 266566070;
            case -1003057604 -> -332834944;
            case -1003057603 -> 1937406750;
            case -1003057602 -> -933142591;
            case -1003057601 -> 783972929;
            case -1003057600 -> 480992180;
            default -> -57291959;
        }) - 1558679404 - 1094660230 - 402991802 ^ 0x45666E41) - 510699357 - 1912256820) {
            case -1939439430 -> gra;
            default -> dmx;
            case -1384283837 -> ysq;
            case -957891901 -> yem;
            case -533749244 -> zwf;
            case 636496744 -> ner;
            case 1708383570 -> haf;
            case 1740479906 -> wkt;
            case 1923362379 -> throw new MatchException(null, null);
        };
    }

    public CompassDirection ef() {
        int var1 = 272706629;
        return switch ((switch (this.ordinal() + 497324218 + 411328617 - 2137840299 ^ 0x7FE1304 ^ 0x3E5CE46B ^ 0x2F1C1386) {
            case -1610419568 -> 1576977764;
            case -1610419567 -> -1484084203;
            case -1610419566 -> 1802995918;
            case -1610419565 -> -1375533984;
            case -1610419564 -> 264073589;
            case -1610419563 -> -271862716;
            case -1610419562 -> 1138345522;
            case -1610419561 -> 788101351;
            default -> -1441793943;
        }) - 651854914 + 390292683 + 1749889950 - 1197240173 ^ 0x4DF80ABE ^ 0x43463F77) {
            case -1310548781 -> yem;
            case -1244157718 -> throw new MatchException(null, null);
            case -1235589882 -> dmx;
            case 261844279 -> haf;
            default -> ner;
            case 1324165224 -> zwf;
            case 1535991589 -> gra;
            case 1642487767 -> ysq;
            case 1919883329 -> wkt;
        };
    }

    @Override
    public String name() {
        return this.kryptonName;
    }

    @Override
    public int ordinal() {
        return this.kryptonOrdinal;
    }

    public String toString() {
        return this.name();
    }

    public static CompassDirection[] values() {
        return new CompassDirection[]{wkt, yem, dmx, ysq, ner, gra, haf, zwf};
    }

    public static CompassDirection valueOf(String name) {
        for (CompassDirection v : CompassDirection.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    public static native void guard();

    static {
        Loader.init(CompassDirection.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("north");
        wkt = new CompassDirection("north", 0);
        var10000 = false;
        var10001 = new StringBuilder("south");
        yem = new CompassDirection("south", 1);
        var10000 = false;
        var10001 = new StringBuilder("east");
        dmx = new CompassDirection("east", 2);
        var10000 = false;
        var10001 = new StringBuilder("west");
        ysq = new CompassDirection("west", 3);
        var10000 = false;
        var10001 = new StringBuilder("northeast");
        ner = new CompassDirection("northeast", 4);
        var10000 = false;
        var10001 = new StringBuilder("northwest");
        gra = new CompassDirection("northwest", 5);
        var10000 = false;
        var10001 = new StringBuilder("southeast");
        haf = new CompassDirection("southeast", 6);
        var10000 = false;
        var10001 = new StringBuilder("southwest");
        zwf = new CompassDirection("southwest", 7);
    }
}

