/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Header;
import kr.Obuffer;

public interface ProgressListener {
    public static final int UPDATE_FRAME_COUNT = 1;
    public static final int UPDATE_CONVERT_COMPLETE = 2;

    public void converterUpdate(int var1, int var2, int var3);

    public void parsedFrame(int var1, Header var2);

    public void readFrame(int var1, Header var2);

    public void decodedFrame(int var1, Header var2, Obuffer var3);

    public boolean converterException(Throwable var1);
}

