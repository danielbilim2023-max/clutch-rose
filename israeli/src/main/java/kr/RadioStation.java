/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonEnum;

public class RadioStation
implements KryptonEnum {
    private final String kryptonName;
    private final int kryptonOrdinal;
    public static RadioStation oio;
    public static RadioStation ma;
    public static RadioStation yx;
    public static RadioStation qrg;
    public static RadioStation jbh;
    public static RadioStation zmw;
    public static RadioStation joe;
    public static RadioStation vtd;
    public static RadioStation pw;
    public static RadioStation cu;
    public static RadioStation dlb;
    public static RadioStation rzw;
    public static RadioStation rah;
    public static RadioStation hif;

    public RadioStation(String var1, int var2) {
        this.kryptonName = var1;
        this.kryptonOrdinal = var2;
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

    public static RadioStation[] values() {
        return new RadioStation[]{oio, ma, yx, qrg, jbh, zmw, joe, vtd, pw, cu, dlb, rzw, rah, hif};
    }

    public static RadioStation valueOf(String name) {
        for (RadioStation v : RadioStation.values()) {
            if (!v.name().equals(name)) continue;
            return v;
        }
        throw new IllegalArgumentException("No enum constant " + name);
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("CMRadio");
        oio = new RadioStation("CMRadio", 0);
        var10000 = false;
        var10001 = new StringBuilder("BaseRadio");
        ma = new RadioStation("BaseRadio", 1);
        var10000 = false;
        var10001 = new StringBuilder("My105DJRadio");
        yx = new RadioStation("My105DJRadio", 2);
        var10000 = false;
        var10001 = new StringBuilder("My105TodaysBestMusic");
        qrg = new RadioStation("My105TodaysBestMusic", 3);
        var10000 = false;
        var10001 = new StringBuilder("My105Chill");
        jbh = new RadioStation("My105Chill", 4);
        var10000 = false;
        var10001 = new StringBuilder("My105AllTheHits");
        zmw = new RadioStation("My105AllTheHits", 5);
        var10000 = false;
        var10001 = new StringBuilder("ILRadio");
        joe = new RadioStation("ILRadio", 6);
        var10000 = false;
        var10001 = new StringBuilder("IL2Dance");
        vtd = new RadioStation("IL2Dance", 7);
        var10000 = false;
        var10001 = new StringBuilder("ILHipHop");
        pw = new RadioStation("ILHipHop", 8);
        var10000 = false;
        var10001 = new StringBuilder("ILHitHistory");
        cu = new RadioStation("ILHitHistory", 9);
        var10000 = false;
        var10001 = new StringBuilder("ILTheSun");
        dlb = new RadioStation("ILTheSun", 10);
        var10000 = false;
        var10001 = new StringBuilder("ILTheGreatestHits");
        rzw = new RadioStation("ILTheGreatestHits", 11);
        var10000 = false;
        var10001 = new StringBuilder("ILChillHop");
        rah = new RadioStation("ILChillHop", 12);
        var10000 = false;
        var10001 = new StringBuilder("ILHipHophistory");
        hif = new RadioStation("ILHipHophistory", 13);
    }
}

