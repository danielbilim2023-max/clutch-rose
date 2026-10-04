/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.PlaybackAdapter;
import kr.PlaybackEvent;
import kr.Radio;

public class RadioPlaybackListener
extends PlaybackAdapter {
    protected Radio wx;

    public RadioPlaybackListener(Radio var1) {
        this.wx = var1;
    }

    @Override
    public void hm(PlaybackEvent var1) {
        if (!this.wx.kyp && this.wx.isEnabled() && var1.qcj() == Integer.MAX_VALUE) {
            this.wx.xxq();
        }
    }
}

