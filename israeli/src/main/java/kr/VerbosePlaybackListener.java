/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Jlap;
import kr.PlaybackAdapter;
import kr.PlaybackEvent;

public class VerbosePlaybackListener
extends PlaybackAdapter {
    protected Jlap dzy;

    public VerbosePlaybackListener(Jlap var1) {
        this.dzy = var1;
    }

    @Override
    public void wmb(PlaybackEvent evt) {
        System.out.println("Play started from frame " + evt.qcj());
    }

    @Override
    public void hm(PlaybackEvent evt) {
        System.out.println("Play completed at frame " + evt.qcj());
        System.exit(0);
    }
}

