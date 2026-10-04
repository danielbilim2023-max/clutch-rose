/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URL;
import kr.AudioDevice;
import kr.FactoryRegistry;
import kr.JavaLayerException;
import kr.Player;

public class ManagedWorker
implements Runnable {
    public static final String eu = "audioURL";
    private Player hsj = null;
    private Thread jak = null;
    private String fvc = null;

    protected URL getDocumentBase() {
        return null;
    }

    protected String getParameter(String var0) {
        return null;
    }

    protected AudioDevice zi() throws JavaLayerException {
        return FactoryRegistry.igh().createAudioDevice();
    }

    protected InputStream dzw() {
        InputStream in = null;
        try {
            URL url = this.trq();
            if (url != null) {
                in = url.openStream();
            }
        }
        catch (IOException ex) {
            System.err.println(ex);
        }
        return in;
    }

    protected String dq() {
        String urlString = this.fvc;
        if (urlString == null) {
            urlString = this.getParameter(eu);
        }
        return urlString;
    }

    protected URL trq() {
        String urlString = this.dq();
        URL url = null;
        if (urlString != null) {
            try {
                url = new URL(this.getDocumentBase(), urlString);
            }
            catch (Exception ex) {
                System.err.println(ex);
            }
        }
        return url;
    }

    public void cn(String name) {
        this.fvc = name;
    }

    public String ue() {
        return this.fvc;
    }

    protected void xa() throws JavaLayerException {
        if (this.hsj != null) {
            this.hsj.tjv();
            this.hsj = null;
            this.jak = null;
        }
    }

    protected void pj(InputStream in, AudioDevice dev) throws JavaLayerException {
        this.xa();
        if (in != null && dev != null) {
            this.hsj = new Player(in, dev);
            this.jak = this.mt();
            this.jak.start();
        }
    }

    protected Thread mt() {
        return new Thread(this, "Audio player thread");
    }

    public void init() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void start() {
        String name = this.dq();
        try {
            InputStream in = this.dzw();
            AudioDevice dev = this.zi();
            this.pj(in, dev);
        }
        catch (JavaLayerException var6) {
            JavaLayerException ex = var6;
            PrintStream printStream = System.err;
            synchronized (printStream) {
                System.err.println("Unable to play " + name);
                ex.printStackTrace(System.err);
            }
        }
    }

    public void stop() {
        try {
            this.xa();
        }
        catch (JavaLayerException ex) {
            System.err.println(ex);
        }
    }

    public void destroy() {
    }

    @Override
    public void run() {
        if (this.hsj != null) {
            try {
                this.hsj.xho();
            }
            catch (JavaLayerException ex) {
                System.err.println("Problem playing audio: " + String.valueOf(ex));
            }
        }
    }
}

