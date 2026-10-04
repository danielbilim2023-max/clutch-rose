/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kr.Bitstream;
import kr.Decoder;
import kr.DecoderParams;
import kr.Header;
import kr.JavaLayerException;
import kr.Obuffer;
import kr.PrintWriterProgressListener;
import kr.ProgressListener;
import kr.WaveFileObuffer;

public class Converter {
    public synchronized void kuv(String sourceName, String destName) throws JavaLayerException {
        this.tq(sourceName, destName, null, null);
    }

    public synchronized void hig(String sourceName, String destName, ProgressListener progressListener) throws JavaLayerException {
        this.tq(sourceName, destName, progressListener, null);
    }

    public void tq(String sourceName, String destName, ProgressListener progressListener, DecoderParams decoderParams) throws JavaLayerException {
        if (destName.length() == 0) {
            destName = null;
        }
        try {
            InputStream in = this.khh(sourceName);
            this.zkh(in, destName, progressListener, decoderParams);
            in.close();
        }
        catch (IOException ioe) {
            throw new JavaLayerException(ioe.getLocalizedMessage(), ioe);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void zkh(InputStream sourceStream, String destName, ProgressListener progressListener, DecoderParams decoderParams) throws JavaLayerException {
        if (progressListener == null) {
            progressListener = PrintWriterProgressListener.twz(0);
        }
        try {
            int frame;
            if (!(sourceStream instanceof BufferedInputStream)) {
                sourceStream = new BufferedInputStream(sourceStream);
            }
            int frameCount = -1;
            if (sourceStream.markSupported()) {
                sourceStream.mark(-1);
                frameCount = this.amg(sourceStream);
                sourceStream.reset();
            }
            progressListener.converterUpdate(1, frameCount, 0);
            Obuffer output = null;
            Decoder decoder = new Decoder(decoderParams);
            Bitstream stream = new Bitstream(sourceStream);
            if (frameCount == -1) {
                frameCount = Integer.MAX_VALUE;
            }
            long startTime = System.currentTimeMillis();
            try {
                for (frame = 0; frame < frameCount; ++frame) {
                    try {
                        Obuffer decoderOutput;
                        Header header = stream.lno();
                        if (header == null) {
                            break;
                        }
                        progressListener.readFrame(frame, header);
                        if (output == null) {
                            int channels = header.pol() == 3 ? 1 : 2;
                            int freq = header.thk();
                            output = new WaveFileObuffer(channels, freq, destName);
                            decoder.bjv(output);
                        }
                        if ((decoderOutput = decoder.vey(header, stream)) != output) {
                            throw new InternalError("Output buffers are different.");
                        }
                        progressListener.decodedFrame(frame, header, output);
                        stream.web();
                        continue;
                    }
                    catch (Exception ex) {
                        boolean stop;
                        boolean bl = stop = !progressListener.converterException(ex);
                        if (!stop) continue;
                        throw new JavaLayerException(ex.getLocalizedMessage(), ex);
                    }
                }
            }
            finally {
                if (output != null) {
                    output.close();
                }
            }
            int time = (int)(System.currentTimeMillis() - startTime);
            progressListener.converterUpdate(2, time, frame);
        }
        catch (IOException ex) {
            throw new JavaLayerException(ex.getLocalizedMessage(), ex);
        }
    }

    protected int amg(InputStream in) {
        return -1;
    }

    protected InputStream khh(String fileName) throws IOException {
        File file = new File(fileName);
        FileInputStream fileIn = new FileInputStream(file);
        return new BufferedInputStream(fileIn);
    }
}

