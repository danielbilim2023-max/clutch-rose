/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AudioDevice;
import kr.Decoder;
import kr.JavaLayerException;

public class VolumeAudioDevice
implements AudioDevice {
    public AudioDevice hgm;
    public float hes = 1.0f;

    public VolumeAudioDevice(AudioDevice var1) {
        this.hgm = var1;
    }

    public void ouba(float var1) {
        this.hes = Math.max(0.0f, Math.min(1.0f, var1));
    }

    @Override
    public void open(Decoder var1) throws JavaLayerException {
        this.hgm.open(var1);
    }

    @Override
    public boolean isOpen() {
        return this.hgm.isOpen();
    }

    @Override
    public void write(short[] var1, int var2, int var3) throws JavaLayerException {
        int var6;
        block11: {
            var6 = 1424084260;
            if (this.hes < 1.0f) {
                short[] var4 = new short[var3];
                int var5 = 0;
                block6: while (true) {
                    var6 = 11663680;
                    while (true) {
                        switch (var6 + 1082292010 - 373794142 - 605947113 ^ 0x6CF80F18 ^ 0x65EB8E9 ^ 0x7BFACCCC) {
                            case 349375729: {
                                this.hgm.write(var4, 0, var3);
                                var6 = 954557823;
                                break block11;
                            }
                            default: {
                                if (var5 < var3) {
                                    var4[var5] = (short)((float)var1[var2 + var5] * this.hes);
                                    ++var5;
                                    continue block6;
                                }
                                var6 = -9262359;
                                break;
                            }
                        }
                    }
                    break;
                }
            }
            var6 = -457200447;
        }
        block8: while (true) {
            switch (var6 + 514053170 + 764562291 - 616794255 - 632782003 - 597517469 - 353570880) {
                case -1379249593: {
                    this.hgm.write(var1, var2, var3);
                    var6 = 954557823;
                    continue block8;
                }
            }
            break;
        }
    }

    @Override
    public void close() {
        this.hgm.close();
    }

    @Override
    public void flush() {
        this.hgm.flush();
    }

    @Override
    public int getPosition() {
        return this.hgm.getPosition();
    }
}

