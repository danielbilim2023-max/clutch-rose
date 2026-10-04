/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.io.InputStream;
import kr.SeekableStream;

public class StreamAdapter
implements SeekableStream {
    private final InputStream gda;

    public StreamAdapter(InputStream in) {
        if (in == null) {
            throw new NullPointerException("in");
        }
        this.gda = in;
    }

    @Override
    public int read(byte[] b, int offs, int len) throws IOException {
        return this.gda.read(b, offs, len);
    }

    @Override
    public boolean willReadBlock() {
        return true;
    }

    @Override
    public boolean isSeekable() {
        return false;
    }

    @Override
    public long tell() {
        return -1L;
    }

    @Override
    public long seek(long to) {
        return -1L;
    }

    @Override
    public long length() {
        return -1L;
    }
}

