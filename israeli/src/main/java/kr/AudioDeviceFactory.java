/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AudioDevice;
import kr.JavaLayerException;

public abstract class AudioDeviceFactory {
    public abstract AudioDevice createAudioDevice() throws JavaLayerException;

    protected AudioDevice instantiate(ClassLoader loader, String name) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        Object dev = null;
        Class<?> cls = null;
        cls = loader == null ? Class.forName(name) : loader.loadClass(name);
        Object o = cls.newInstance();
        return (AudioDevice)o;
    }
}

