/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AdvancedPlayer;

public class PlaybackEvent {
    public static int mqt = 1;
    public static int lhr = 2;
    private AdvancedPlayer cxv;
    private int bxf;
    private int sl;

    public PlaybackEvent(AdvancedPlayer source, int id, int frame) {
        this.sl = id;
        this.cxv = source;
        this.bxf = frame;
    }

    public int igj() {
        return this.sl;
    }

    public void ogt(int id) {
        this.sl = id;
    }

    public int qcj() {
        return this.bxf;
    }

    public void emr(int frame) {
        this.bxf = frame;
    }

    public AdvancedPlayer ozq() {
        return this.cxv;
    }

    public void ai(AdvancedPlayer source) {
        this.cxv = source;
    }
}

