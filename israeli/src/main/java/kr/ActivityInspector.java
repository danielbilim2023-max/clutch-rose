/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_1923
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2661
 *  net.minecraft.class_2672
 *  net.minecraft.class_2676
 *  net.minecraft.class_368
 *  net.minecraft.class_370
 *  net.minecraft.class_370$class_9037
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import kr.BooleanSetting;
import kr.ChunkLightCache;
import kr.ChunkLightSnapshot;
import kr.ChunkPacketIntake;
import kr.EnumSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.KryptonEnum;
import kr.LightSectionStatus;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import kr.StringSetting;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_124;
import net.minecraft.class_1923;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2661;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_368;
import net.minecraft.class_370;

public class ActivityInspector
extends Module {
    public EnumSetting boxStyle;
    public NumberSetting opacity;
    public BooleanSetting alertToast;
    public BooleanSetting chatOnSpotted;
    public BooleanSetting showCoordinates;
    public BooleanSetting rtpEast;
    public BooleanSetting rtpWest;
    public BooleanSetting rtpEuWest;
    public BooleanSetting rtpEuCentral;
    public BooleanSetting rtpAsia;
    public BooleanSetting rtpOceania;
    public NumberSetting rtpDelay;
    public BooleanSetting startRtp;
    public BooleanSetting stopRtp;
    public BooleanSetting crownAccount;
    public StringSetting crownUsername;
    public BooleanSetting crownChatFeedback;
    public NumberSetting rtpAfterTpaTimeout;
    private boolean isRtpRunning = false;
    private int rtpTimer = 0;
    private int rtpIndex = 0;
    private CrownState crownState = CrownState.IDLE;
    private int crownWaitTicks = 0;
    private int crownCountdownTicks = 0;

    public ActivityInspector() {
        super("Activity Inspector", "Base detection via light data with RTP loop", -1, ModuleCategory.BASEFINDING);
        this.boxStyle = new EnumSetting<BoxStyle>("Box Style", BoxStyle.Default, BoxStyle.class);
        this.opacity = new NumberSetting("Opacity", 10.0, 255.0, 140.0, 1.0);
        this.alertToast = new BooleanSetting("Toast On Spotted", true);
        this.chatOnSpotted = new BooleanSetting("Chat On Spotted", true);
        this.showCoordinates = new BooleanSetting("Show Coordinates", true);
        this.rtpEast = new BooleanSetting("RTP East", false);
        this.rtpWest = new BooleanSetting("RTP West", false);
        this.rtpEuWest = new BooleanSetting("RTP EU West", false);
        this.rtpEuCentral = new BooleanSetting("RTP EU Central", false);
        this.rtpAsia = new BooleanSetting("RTP Asia", false);
        this.rtpOceania = new BooleanSetting("RTP Oceania", false);
        this.rtpDelay = new NumberSetting("RTP Delay", 0.0, 200.0, 40.0, 1.0);
        this.startRtp = new BooleanSetting("Start RTP", false);
        this.stopRtp = new BooleanSetting("Stop RTP", false);
        this.crownAccount = new BooleanSetting("Enable Crown", false);
        this.crownUsername = new StringSetting("Crown Username", "");
        this.crownChatFeedback = new BooleanSetting("Crown Chat Feedback", true);
        this.rtpAfterTpaTimeout = new NumberSetting("TPA Timeout Seconds", 0.0, 120.0, 20.0, 1.0);
        this.addSettings(this.boxStyle, this.opacity, this.alertToast, this.chatOnSpotted, this.showCoordinates, this.rtpEast, this.rtpWest, this.rtpEuWest, this.rtpEuCentral, this.rtpAsia, this.rtpOceania, this.rtpDelay, this.startRtp, this.stopRtp, this.crownAccount, this.crownUsername, this.crownChatFeedback, this.rtpAfterTpaTimeout);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.isRtpRunning = false;
        this.rtpTimer = 0;
        this.rtpIndex = 0;
        this.resetCrownState();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.isRtpRunning = false;
        this.resetCrownState();
    }

    private void resetCrownState() {
        this.crownState = CrownState.IDLE;
        this.crownWaitTicks = 0;
        this.crownCountdownTicks = 0;
    }

    private void info(String msg) {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353((class_2561)class_2561.method_43470((String)msg), false);
        }
    }

    private void toast(String title, String body, class_124 color) {
        try {
            this.mc.method_1566().method_1999((class_368)new class_370(class_370.class_9037.field_47588, (class_2561)class_2561.method_43470((String)title).method_27692(color), (class_2561)class_2561.method_43470((String)body)));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void startRtp() {
        this.isRtpRunning = true;
        this.rtpTimer = 0;
        this.rtpIndex = 0;
        this.resetCrownState();
        this.info("(Activity Inspector) Starting RTP...");
        if (this.getActiveRtpCommands().isEmpty()) {
            this.info("(Activity Inspector) Warning: No RTP regions are enabled in Activity Inspector settings!");
        }
    }

    public void stopRtp() {
        this.isRtpRunning = false;
        this.rtpTimer = 0;
        this.rtpIndex = 0;
        this.resetCrownState();
        this.info("(Activity Inspector) Stopped RTP.");
    }

    private List<String> getActiveRtpCommands() {
        ArrayList<String> cmds = new ArrayList<String>();
        if (this.rtpEast.ax()) {
            cmds.add("/rtp east");
        }
        if (this.rtpWest.ax()) {
            cmds.add("/rtp west");
        }
        if (this.rtpEuWest.ax()) {
            cmds.add("/rtp eu west");
        }
        if (this.rtpEuCentral.ax()) {
            cmds.add("/rtp eu central");
        }
        if (this.rtpAsia.ax()) {
            cmds.add("/rtp asia");
        }
        if (this.rtpOceania.ax()) {
            cmds.add("/rtp oceania");
        }
        return cmds;
    }

    private void sendChatCommand(String cmd) {
        try {
            String c = cmd.startsWith("/") ? cmd.substring(1) : cmd;
            this.mc.field_1724.field_3944.method_45730(c);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        List<String> cmds;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        if (this.startRtp.ax()) {
            this.startRtp.obi(false);
            this.startRtp();
        }
        if (this.stopRtp.ax()) {
            this.stopRtp.obi(false);
            this.stopRtp();
        }
        if (this.crownAccount.ax()) {
            if (this.crownState == CrownState.WAITING_CONFIRMATION) {
                if (this.crownWaitTicks > 0) {
                    --this.crownWaitTicks;
                }
                if (this.crownWaitTicks <= 0) {
                    String user = "";
                    try {
                        user = this.crownUsername.kk().trim();
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    if (user.isEmpty()) {
                        if (this.crownChatFeedback.ax()) {
                            this.info("(Activity Inspector) [Crown] Crown username is empty. Aborting /tpahere.");
                        }
                        this.crownState = CrownState.IDLE;
                    } else {
                        if (this.crownChatFeedback.ax()) {
                            this.info("(Activity Inspector) [Crown] 1s wait complete. Dispatching /tpahere " + user + "...");
                        }
                        this.sendChatCommand("/tpahere " + user);
                        this.startCountdown();
                    }
                }
                return;
            }
            if (this.crownState == CrownState.COUNTDOWN) {
                if (this.crownCountdownTicks > 0) {
                    --this.crownCountdownTicks;
                    if (this.crownCountdownTicks == 0) {
                        int timeout = (int)this.rtpAfterTpaTimeout.ati();
                        if (timeout > 0) {
                            if (this.crownChatFeedback.ax()) {
                                this.info("(Activity Inspector) [Crown] Countdown finished! Repeating RTP cycle...");
                            }
                            this.crownState = CrownState.IDLE;
                            this.isRtpRunning = true;
                            this.rtpTimer = 0;
                            this.rtpIndex = 0;
                        } else if (this.crownChatFeedback.ax()) {
                            this.info("(Activity Inspector) [Crown] Holding position at base indefinitely.");
                            this.crownState = CrownState.IDLE;
                        } else {
                            this.crownState = CrownState.IDLE;
                        }
                    }
                }
                return;
            }
            this.crownState = CrownState.IDLE;
            this.crownWaitTicks = 0;
            this.crownCountdownTicks = 0;
        }
        if (this.isRtpRunning && !(cmds = this.getActiveRtpCommands()).isEmpty()) {
            if (this.rtpTimer <= 0) {
                if (this.rtpIndex >= cmds.size()) {
                    this.rtpIndex = 0;
                }
                this.sendChatCommand(cmds.get(this.rtpIndex));
                this.rtpIndex = (this.rtpIndex + 1) % cmds.size();
                this.rtpTimer = Math.max(0, (int)this.rtpDelay.ati());
            } else {
                --this.rtpTimer;
            }
        }
        ChunkLightCache.tick(this.mc.field_1687);
    }

    private void startCountdown() {
        int seconds = (int)this.rtpAfterTpaTimeout.ati();
        if (this.crownChatFeedback.ax()) {
            if (seconds > 0) {
                this.info("(Activity Inspector) [Crown] /tpahere sent! Repeating RTP in " + seconds + "s...");
            } else {
                this.info("(Activity Inspector) [Crown] /tpahere sent! Holding position indefinitely (timeout is 0).");
            }
        }
        this.crownState = CrownState.COUNTDOWN;
        this.crownCountdownTicks = seconds * 20;
    }

    public void onChunkSpotted(int cx, int cz2) {
        int centerX = (cx << 4) + 8;
        int centerZ = (cz2 << 4) + 8;
        if (this.chatOnSpotted.ax()) {
            if (this.showCoordinates.ax()) {
                this.info("(Activity Inspector) Base detected: " + centerX + ", " + centerZ);
            } else {
                this.info("(Activity Inspector) Base detected");
            }
        }
        if (this.alertToast.ax()) {
            this.toast("Activity Inspector: base detected", centerX + ", " + centerZ, class_124.field_1061);
        }
        boolean wasRtp = this.isRtpRunning;
        this.isRtpRunning = false;
        this.rtpTimer = 0;
        if (this.crownAccount.ax()) {
            if (this.crownState != CrownState.IDLE) {
                return;
            }
            String user = "";
            try {
                user = this.crownUsername.kk().trim();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (user.isEmpty()) {
                if (this.crownChatFeedback.ax()) {
                    this.info("(Activity Inspector) [Crown] Base detected, RTP stopped. Crown Username is empty!");
                }
                return;
            }
            if (wasRtp && this.crownChatFeedback.ax()) {
                this.info("(Activity Inspector) [Crown] Base detected! Stopped RTP immediately.");
            }
            if (this.crownChatFeedback.ax()) {
                this.info("(Activity Inspector) [Crown] Waiting 1.0s to confirm chunk and settle position before /tpahere...");
            }
            this.crownState = CrownState.WAITING_CONFIRMATION;
            this.crownWaitTicks = 20;
        } else if (wasRtp) {
            this.info("(Activity Inspector) Base detected! Disconnecting and pausing RTP.");
            try {
                this.mc.execute(() -> {
                    try {
                        if (this.mc.field_1724 != null) {
                            this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)class_2561.method_43470((String)String.format("Activity Inspector: Base detected at %d, %d", centerX, centerZ))));
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                });
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    @EventHandler
    public void ae(PacketReceiveEvent var1) {
        if (this.mc.field_1687 == null) {
            return;
        }
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2672) {
            class_2672 chunk = (class_2672)class_25962;
            try {
                ChunkPacketIntake.offer(chunk.method_11523(), chunk.method_11524(), chunk.method_38599());
            }
            catch (Throwable throwable) {}
        } else {
            class_25962 = var1.emx;
            if (class_25962 instanceof class_2676) {
                class_2676 light = (class_2676)class_25962;
                try {
                    ChunkPacketIntake.offer(light.method_11558(), light.method_11554(), light.method_38600());
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (ChunkLightCache.SNAPSHOTS.isEmpty()) {
            return;
        }
        int playerCx = (int)Math.floor(this.mc.field_1724.method_23317()) >> 4;
        int playerCz = (int)Math.floor(this.mc.field_1724.method_23321()) >> 4;
        int alphaLine = Math.max(20, Math.min(255, (int)this.opacity.ati()));
        int alphaFill = Math.max(8, Math.min(255, (int)this.opacity.ati() / 3));
        KryptonColor fill = new KryptonColor(255, 40, 40, alphaFill);
        KryptonColor line = new KryptonColor(255, 40, 40, alphaLine);
        for (int cx = playerCx - 16; cx <= playerCx + 16; ++cx) {
            for (int cz2 = playerCz - 16; cz2 <= playerCz + 16; ++cz2) {
                long key = class_1923.method_8331((int)cx, (int)cz2);
                ChunkLightSnapshot snap = (ChunkLightSnapshot)ChunkLightCache.SNAPSHOTS.get(key);
                if (snap == null || !ChunkLightCache.isActivityAlerted(key) && !ActivityInspector.hasBaseSignal(snap)) continue;
                double x = cx << 4;
                double z2 = cz2 << 4;
                var1.xhi.vqo(x, 64.0, z2, x + 16.0, 65.0, z2 + 16.0, fill, line, EspStyle.mko, 0);
            }
        }
    }

    private static boolean hasBaseSignal(ChunkLightSnapshot snap) {
        int last = snap.sectionCount + 1;
        for (int i = 1; i < last; ++i) {
            int sectionTopY = (snap.bottomSectionY + i - 1) * 16 + 15;
            if (sectionTopY >= 62 || snap.sky[i] != LightSectionStatus.ZEROED_PRESENT) continue;
            return true;
        }
        return false;
    }

    private static enum CrownState {
        IDLE,
        WAITING_CONFIRMATION,
        COUNTDOWN;

    }

    public static enum BoxStyle implements KryptonEnum
    {
        Default,
        Rounded;


        public String toString() {
            return this.name();
        }
    }
}

