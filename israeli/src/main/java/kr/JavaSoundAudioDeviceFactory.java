/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AudioDevice;
import kr.AudioDeviceFactory;
import kr.JavaLayerException;
import kr.JavaSoundAudioDevice;

public class JavaSoundAudioDeviceFactory
extends AudioDeviceFactory {
    private boolean uwo = false;
    private static final String wg = "javazoom.jl.player.JavaSoundAudioDevice";

    @Override
    public synchronized AudioDevice createAudioDevice() throws JavaLayerException {
        if (!this.uwo) {
            this.hvr();
            this.uwo = true;
        }
        try {
            return this.zby();
        }
        catch (Exception ex) {
            throw new JavaLayerException("unable to create JavaSound device: " + String.valueOf(ex));
        }
        catch (LinkageError ex) {
            throw new JavaLayerException("unable to create JavaSound device: " + String.valueOf(ex));
        }
    }

    protected JavaSoundAudioDevice zby() throws JavaLayerException {
        ClassLoader loader = this.getClass().getClassLoader();
        try {
            return (JavaSoundAudioDevice)this.instantiate(loader, wg);
        }
        catch (Exception ex) {
            throw new JavaLayerException("Cannot create JavaSound device", ex);
        }
        catch (LinkageError ex) {
            throw new JavaLayerException("Cannot create JavaSound device", ex);
        }
    }

    public void hvr() throws JavaLayerException {
        JavaSoundAudioDevice dev = this.zby();
        dev.ujt();
    }
}

