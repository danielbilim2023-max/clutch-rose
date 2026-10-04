/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.Enumeration;
import java.util.Hashtable;
import kr.AudioDevice;
import kr.AudioDeviceFactory;
import kr.JavaLayerException;
import kr.JavaSoundAudioDeviceFactory;

public class FactoryRegistry
extends AudioDeviceFactory {
    private static FactoryRegistry bwi = null;
    protected Hashtable rrj = new Hashtable();

    public static synchronized FactoryRegistry igh() {
        if (bwi == null) {
            bwi = new FactoryRegistry();
            bwi.rpl();
        }
        return bwi;
    }

    public void vtcw(AudioDeviceFactory factory) {
        this.rrj.put(factory.getClass(), factory);
    }

    public void olk(Class cls) {
        this.rrj.remove(cls);
    }

    public void mcr(AudioDeviceFactory factory) {
        this.rrj.remove(factory.getClass());
    }

    @Override
    public AudioDevice createAudioDevice() throws JavaLayerException {
        AudioDevice device = null;
        AudioDeviceFactory[] factories = this.aqn();
        if (factories == null) {
            throw new JavaLayerException(String.valueOf(this) + ": no factories registered");
        }
        JavaLayerException lastEx = null;
        for (int i = 0; device == null && i < factories.length; ++i) {
            try {
                device = factories[i].createAudioDevice();
                continue;
            }
            catch (JavaLayerException ex) {
                lastEx = ex;
            }
        }
        if (device == null && lastEx != null) {
            throw new JavaLayerException("Cannot create AudioDevice", lastEx);
        }
        return device;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected AudioDeviceFactory[] aqn() {
        AudioDeviceFactory[] fa = null;
        Hashtable hashtable = this.rrj;
        synchronized (hashtable) {
            int size = this.rrj.size();
            if (size != 0) {
                fa = new AudioDeviceFactory[size];
                int idx = 0;
                Enumeration e = this.rrj.elements();
                while (e.hasMoreElements()) {
                    AudioDeviceFactory factory = (AudioDeviceFactory)e.nextElement();
                    fa[idx++] = factory;
                }
            }
            return fa;
        }
    }

    protected void rpl() {
        this.vtcw(new JavaSoundAudioDeviceFactory());
    }
}

