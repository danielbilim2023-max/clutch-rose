/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.io.PrintStream;
import java.lang.invoke.LambdaMetafactory;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import kr.AdvancedPlayer;
import kr.ClientTickEvent;
import kr.EnumSetting;
import kr.EventHandler;
import kr.FactoryRegistry;
import kr.JavaLayerException;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RadioPlaybackListener;
import kr.RadioStation;
import kr.VolumeAudioDevice;

public class Radio
extends Module {
    public NumberSetting fnr;
    public EnumSetting oir;
    public volatile AdvancedPlayer ang;
    public RadioStation gi;
    public int bgt;
    public volatile VolumeAudioDevice dxb;
    public volatile boolean kyp;

    public Radio() {
        super("Radio", "Plays fire music straight from German radio stations", -1, ModuleCategory.CLIENT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Radio");
        String var2 = "Radio";
        boolean var8 = false;
        StringBuilder var18 = new StringBuilder("Plays fire music straight from German radio stations");
        var10001 = false;
        var10002 = new StringBuilder("Volume");
        this.fnr = new NumberSetting("Volume", 0.0, 100.0, 50.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Chanel");
        this.oir = new EnumSetting<RadioStation>("Chanel", RadioStation.oio, RadioStation.class);
        this.kyp = false;
        this.addSettings(this.fnr, this.oir);
    }

    @Override
    public void onEnable() {
        this.kyp = false;
        this.xxq();
    }

    @Override
    public void onDisable() {
        this.kyp = true;
        this.eee();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void xxq() {
        block16: {
            var8 = -2033255960;
            if (this.kyp || (var1 = (String)KryptonClient.bu) == null) break block16;
            var8 = -1687828340;
            block11: while (true) {
                switch ((var8 ^ 300722325) + 22357734 - 1729456366 - 1569320849 + 1609792073 + 888100347) {
                    case -1923891369: {
                        var7 = this.oir.ew().name();
                        var6 = var1;
                        var10000 /* !! */  = new StringBuilder();
                        var10001 = 0;
                        var10002 = new StringBuilder("\ua002\ua008\ua008\ua006\ubfeb\u3fe6\u3fe6\u3fe7\ubfe7\u3fea\ubfe5\ubfe6\ubfe5\ubfe6\ubfe5\u3fe7\ubfeb\u3fe8\ubfe6\u3fe8\u3fe7\u3fe6\ua007\u3fff\ua000\u2003\u2006\u3fee\u2008\u2001\u2008\u2008\u2003\u2006\ua005\u3fed");
                        block12: while (true) {
                            var8 = -2132249359;
                            while (true) {
                                switch (((var8 + 580937868 ^ 232166627) + 2033771918 ^ 1862378902 ^ 1781481951) - 274182637) {
                                    default: {
                                        var22 = var10002;
                                        if (var10001 < 36) {
                                            var37 = var10002.charAt(var10001);
                                            var47 = (var37 & 57344) >> 13;
                                            var38 = ((var37 & 57344) >> 13 | var37 << 3) + 135 + 12 + 248;
                                            var48 = (((var37 & 57344) >> 13 | var37 << 3) + 135 + 12 + 248 & 65532) >> 2;
                                            var37 = (char)(((var47 | var37 << 3) + 135 + 12 + 248 & 65532) >> 2 | ((var37 & 57344) >> 13 | var37 << 3) + 135 + 12 + 248 << 14);
                                            var10002.setCharAt(var10001, (char)(var48 | var38 << 14));
                                            ++var10001;
                                            continue block12;
                                        }
                                        var8 = 1494085841;
                                        break;
                                    }
                                    case 476578679: {
                                        var22 = var10002;
                                        if (var10001 >= 9) ** GOTO lbl40
                                        var28 = var10002.charAt(var10001);
                                        var10005 = (var28 & 61440) >> 12;
                                        var29 = ((var28 & 61440) >> 12 | var28 << 4) + 21;
                                        var45 = (((var28 & 61440) >> 12 | var28 << 4) + 21 & 65408) >> 7;
                                        var28 = (char)((((var10005 | var28 << 4) + 21 & 65408) >> 7 | ((var28 & 61440) >> 12 | var28 << 4) + 21 << 9) + 91 - 247);
                                        var10002.setCharAt(var10001, (char)((var45 | var29 << 9) + 91 - 247));
                                        ++var10001;
                                        ** GOTO lbl63
lbl40:
                                        // 1 sources

                                        var8 = -507718416;
                                    }
                                }
                                switch (((var8 - 851790796 ^ 1792265899 ^ 1214336726) - 241561976 ^ 665142901) + 1218419076) {
                                    case -1558582504: {
                                        try {
                                            var2 = var10000 /* !! */ .append(var22.toString()).append(var7).toString();
                                            var3 = new URL(var2);
                                            var4 = new VolumeAudioDevice(FactoryRegistry.igh().createAudioDevice());
                                            var4.ouba((float)this.fnr.fzg() / 100.0f);
                                            this.dxb = var4;
                                            this.ang = var5 = new AdvancedPlayer(var3.openStream(), var4);
                                            var5.ibm(new RadioPlaybackListener(this));
                                            this.bgt = this.fnr.fzg();
                                            this.gi = (RadioStation)this.oir.ew();
                                            CompletableFuture.runAsync((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$xxq$0(kr.AdvancedPlayer ), ()V)((Radio)this, (AdvancedPlayer)var5));
                                            return;
                                        }
                                        catch (IOException | JavaLayerException var9) {
                                            var10000 /* !! */  = System.out;
                                            var10002 = new StringBuilder("\u01bf\u0183\u01d7\u01ab\u01f7\u01cf\u0187\u00db\u015f\u01cf\u01f3\u01f3\u01a7\u01df\u01eb\u01f7\u01cf\u01f3\u00db\u01a7\u0003\u0003\u01cf\u0003");
                                            break block11;
                                        }
                                    }
                                }
                                var10000 /* !! */  = var10000 /* !! */ .append(var22.toString()).append(var6);
                                var10001 = 0;
                                var10002 = new StringBuilder("\ub60e\ub7f6\ub81e\ub7e6\ub84e\ub84e\ub806\ub83e\ub6c6");
lbl63:
                                // 2 sources

                                var8 = -1695639824;
                            }
                            break;
                        }
                    }
                    default: {
                        this.eee();
                        var8 = -1437104071;
                        continue block11;
                    }
                }
                break;
            }
            for (var10001 = 0; var10001 < 24; ++var10001) {
                var34 = ((var10002.charAt(var10001) ^ 237) - 203 ^ 233) + 254;
                var35 = (char)((var34 & 65532) >> 2 | var34 << 14);
                var10002.setCharAt(var10001, (char)((var34 & 65532) >> 2 | var34 << 14));
            }
            ((PrintStream)var10000 /* !! */ ).println(var10002.toString());
            this.kyp = true;
            this.setEnabled(false);
            return;
        }
    }

    public void wyw() {
        this.eee();
        this.xxq();
    }

    @EventHandler
    public void vvz(ClientTickEvent var1) {
        int var2 = -1989222578;
        if (this.isEnabled()) {
            var2 = 824167589;
            block4: while (true) {
                switch ((var2 + 927661810 ^ 0x616BADE9) + 1362189073 + 104564517 - 217436147 + 596938623) {
                    default: {
                        return;
                    }
                    case 1997342784: {
                        if (this.gi == this.oir.ew()) {
                            var2 = 863309607;
                            continue block4;
                        }
                        this.wyw();
                        break;
                    }
                    case 2042054066: {
                        if ((double)this.bgt == this.fnr.apn()) break;
                        this.bgt = this.fnr.fzg();
                        if (this.dxb == null) break;
                        this.dxb.ouba((float)this.fnr.fzg() / 100.0f);
                    }
                }
                var2 = -1573381156;
            }
        }
    }

    public void eee() {
    }

    private /* synthetic */ void lambda$xxq$0(AdvancedPlayer var5) {
        int var3x = -678357213;
        var3x = 151935111;
        while (true) {
            switch (var3x - 819400252 - 1410579155 - 1060503550 + 224322804 ^ 0x7258C405 ^ 0x7D157BC5) {
                case -473546380: {
                    return;
                }
            }
            try {
                var5.es();
            }
            catch (JavaLayerException var4x) {
                if (!this.kyp) break;
                return;
            }
            var3x = -1555176755;
        }
        PrintStream var10000x = System.out;
        boolean var10001x = false;
        StringBuilder var10002x = new StringBuilder("[Radio] Playback error");
        var10000x.println("[Radio] Playback error");
        this.kyp = true;
        this.setEnabled(false);
    }
}

