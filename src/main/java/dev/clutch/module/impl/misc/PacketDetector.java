package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.ModeSetting;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

@ModuleAnnotation(
    name = "PacketDetector",
    category = Category.OTHER,
    desc = "Advanced packet anomaly detection for player presence — logs sounds, entity spawns, block events, explosions, custom channels"
)
@Environment(EnvType.CLIENT)
public class PacketDetector extends Module {

    // ── Settings ──────────────────────────────────────────────────────────────
    public final BooleanSetting logSounds       = new BooleanSetting(this, "Log Sounds",        true);
    public final BooleanSetting logBlockUpdates = new BooleanSetting(this, "Log Block Updates",  true);
    public final BooleanSetting logEntitySpawns = new BooleanSetting(this, "Log Entity Spawns",  true);
    public final BooleanSetting logExplosions   = new BooleanSetting(this, "Log Explosions",     true);
    public final BooleanSetting logCustomPayload= new BooleanSetting(this, "Log Custom Payload", true);
    public final BooleanSetting logVelocity     = new BooleanSetting(this, "Log Velocity Spike", false);
    public final BooleanSetting logPlayerList   = new BooleanSetting(this, "Log Player List",    false);
    public final BooleanSetting onlyPlayerSounds= new BooleanSetting(this, "Player Sounds Only", true);
    public final BooleanSetting onlyUnderground = new BooleanSetting(this, "Underground Only",   true);
    public final BooleanSetting chatAlert       = new BooleanSetting(this, "Chat Alert",         true);
    public final BooleanSetting dedupEnabled    = new BooleanSetting(this, "Dedup (5s)",         true);
    public final SliderSetting  undergroundY    = new SliderSetting(this,  "Underground Y",  16f, -64f, 128f, 1f);
    public final SliderSetting  soundRadius     = new SliderSetting(this,  "Sound Radius",   48f,  8f, 128f, 1f);
    public final SliderSetting  flushInterval   = new SliderSetting(this,  "Flush Ticks",    20f,  1f, 100f, 1f);

    // ── Internals ─────────────────────────────────────────────────────────────
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private PrintWriter logWriter;
    private File        logFile;
    private int         tickCounter   = 0;
    private int         totalLogged   = 0;
    private final Queue<String>       writeQueue    = new ConcurrentLinkedQueue<>();
    private final Map<String, Long>   dedupMap      = new HashMap<>();
    private final Map<String, AtomicInteger> freqMap = new HashMap<>();

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    // Player-presence sound keywords — bypass obfuscation, untouched by AntiXray
    private static final String[] PLAYER_SOUNDS = {
        "step", "walk", "run", "sprint",
        "eat", "drink", "burp",
        "item", "equip", "break",
        "breath", "hurt", "death",
        "dig", "place",
        "sword", "attack", "hit",
        "pearl", "crystal", "totem",
        "xp", "levelup",
        "bow", "arrow", "crossbow",
        "shield", "armor"
    };

    // ── Lifecycle ─────────────────────────────────────────────────────────────
    @Override
    protected void onEnable() {
        super.onEnable();
        openLog();
        writeQueue.clear();
        dedupMap.clear();
        freqMap.clear();
        tickCounter = 0;
        totalLogged = 0;
        log("SESSION", "PacketDetector enabled — listening for anomalies");
    }

    @Override
    protected void onDisable() {
        super.onDisable();
        log("SESSION", "PacketDetector disabled — total events: " + totalLogged);
        flushNow();
        if (logWriter != null) {
            logWriter.close();
            logWriter = null;
        }
    }

    // ── Tick: periodic flush + dedup cleanup ──────────────────────────────────
    @EventTarget
    public void onTick(EventTick event) {
        tickCounter++;
        int interval = Math.max(1, Math.round(flushInterval.getValue()));
        if (tickCounter % interval == 0) {
            flushNow();
        }
        // Clean dedup map every 5 real seconds (~100 ticks)
        if (tickCounter % 100 == 0 && dedupEnabled.getValue()) {
            long now = System.currentTimeMillis();
            dedupMap.entrySet().removeIf(e -> now - e.getValue() > 5000L);
        }
    }

    // ── Packet interception ───────────────────────────────────────────────────
    @EventTarget
    public void onPacket(EventStep event) {
        if (event.isSend()) return;
        if (mc.player == null || mc.world == null) return;

        Packet<?> pkt = event.getPacket();

        // ── Sound events — primary underground player signal ──────────────────
        if (pkt instanceof PlaySoundS2CPacket sound && logSounds.getValue()) {
            handleSound(sound);
            return;
        }

        // ── Block update — someone broke/placed a block ───────────────────────
        if (pkt instanceof BlockUpdateS2CPacket blockUpd && logBlockUpdates.getValue()) {
            handleBlockUpdate(blockUpd);
            return;
        }

        // ── Multi-block delta update (bulk break) ─────────────────────────────
        if (pkt instanceof ChunkDeltaUpdateS2CPacket delta && logBlockUpdates.getValue()) {
            handleChunkDelta(delta);
            return;
        }

        // ── Entity spawn — player entered render range ────────────────────────
        if (pkt instanceof EntitySpawnS2CPacket spawn && logEntitySpawns.getValue()) {
            handleEntitySpawn(spawn);
            return;
        }

        // ── Explosion — TNT, crystal, bed, anchor ────────────────────────────
        if (pkt instanceof ExplosionS2CPacket explosion && logExplosions.getValue()) {
            handleExplosion(explosion);
            return;
        }

        // ── Custom payload — plugin channel traffic ───────────────────────────
        if (pkt instanceof CustomPayloadS2CPacket payload && logCustomPayload.getValue()) {
            handleCustomPayload(payload);
            return;
        }

        // ── Velocity spike — possible crystal/explosion nearby ────────────────
        if (pkt instanceof EntityVelocityUpdateS2CPacket vel && logVelocity.getValue()) {
            handleVelocity(vel);
            return;
        }

        // ── Player list update — join/leave events ────────────────────────────
        if (pkt instanceof PlayerListS2CPacket list && logPlayerList.getValue()) {
            handlePlayerList(list);
            return;
        }

        // ── Server teleport — rubber-band / position correction ───────────────
        if (pkt instanceof PlayerPositionLookS2CPacket tpPkt) {
            handleServerTeleport(tpPkt);
        }
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void handleSound(PlaySoundS2CPacket pkt) {
        double sx = pkt.getX();
        double sy = pkt.getY();
        double sz = pkt.getZ();
        String soundId = "";
        try { soundId = pkt.getSound().value().id().getPath(); } catch (Throwable ignored) {}

        // Underground filter
        if (onlyUnderground.getValue() && sy > undergroundY.getValue()) return;

        // Radius filter
        if (mc.player != null) {
            double dist = mc.player.getEntityPos().distanceTo(new Vec3d(sx, sy, sz));
            if (dist > soundRadius.getValue()) return;
        }

        // Player-sound filter
        if (onlyPlayerSounds.getValue()) {
            boolean isPlayerSound = false;
            for (String kw : PLAYER_SOUNDS) {
                if (soundId.contains(kw)) { isPlayerSound = true; break; }
            }
            if (!isPlayerSound) return;
        }

        SoundCategory cat = pkt.getCategory();
        String key = "SND:" + soundId + ":" + (int)(sx/8) + ":" + (int)(sz/8);
        if (dedup(key)) return;

        String confidence = assessSoundConfidence(soundId);
        String msg = String.format("[SOUND] %-40s | XYZ: %.1f %.1f %.1f | Cat: %s | Vol: %.2f | Conf: %s",
            soundId, sx, sy, sz, cat, pkt.getVolume(), confidence);
        log("SOUND", msg);
        if (chatAlert.getValue() && confidence.equals("HIGH")) {
            chat("§c[PacketDetector] §fPlayer sound §e" + soundId + " §fat §b" + (int)sx + " " + (int)sy + " " + (int)sz);
        }
    }

    private void handleBlockUpdate(BlockUpdateS2CPacket pkt) {
        BlockPos pos = pkt.getPos();
        if (onlyUnderground.getValue() && pos.getY() > undergroundY.getValue()) return;

        String newBlock = "";
        try { newBlock = pkt.getState().getBlock().toString(); } catch (Throwable ignored) {}

        // Air = block was broken. Non-air = block placed
        boolean broken = pkt.getState().isAir();
        String type = broken ? "BREAK" : "PLACE";

        // Filter out boring natural updates (water/lava flow, grass spread)
        if (newBlock.contains("water") || newBlock.contains("lava") ||
            newBlock.contains("grass") || newBlock.contains("snow")) return;

        String key = "BLK:" + pos.getX() + ":" + pos.getY() + ":" + pos.getZ();
        if (dedup(key)) return;

        String msg = String.format("[BLOCK_%s] XYZ: %d %d %d | Block: %s",
            type, pos.getX(), pos.getY(), pos.getZ(), newBlock);
        log("BLOCK", msg);
        if (chatAlert.getValue()) {
            chat("§c[PacketDetector] §fBlock " + type.toLowerCase() + " at §b" + pos.getX() + " " + pos.getY() + " " + pos.getZ() + " §7(" + newBlock + ")");
        }
    }

    private void handleChunkDelta(ChunkDeltaUpdateS2CPacket pkt) {
        // Iterate all updated positions in the chunk delta
        pkt.visitUpdates((pos, state) -> {
            if (onlyUnderground.getValue() && pos.getY() > undergroundY.getValue()) return;
            boolean broken = state.isAir();
            String key = "DELTA:" + pos.getX() + ":" + pos.getY() + ":" + pos.getZ();
            if (!dedup(key)) {
                log("BULK_BLOCK", String.format("[BULK_%s] XYZ: %d %d %d | %s",
                    broken ? "BREAK" : "PLACE", pos.getX(), pos.getY(), pos.getZ(), state.getBlock()));
            }
        });
    }

    private void handleEntitySpawn(EntitySpawnS2CPacket pkt) {
        double ex = pkt.getX();
        double ey = pkt.getY();
        double ez = pkt.getZ();
        if (onlyUnderground.getValue() && ey > undergroundY.getValue()) return;

        String entityType = "";
        try { entityType = pkt.getEntityType().toString(); } catch (Throwable ignored) {}

        // Flag player-type entities specifically
        boolean isPlayer = entityType.contains("player");
        String flag = isPlayer ? "⚠ PLAYER" : "ENTITY";

        String key = "ENT:" + pkt.getEntityId();
        if (dedup(key)) return;

        String msg = String.format("[%s_SPAWN] ID: %d | Type: %s | XYZ: %.1f %.1f %.1f",
            flag, pkt.getEntityId(), entityType, ex, ey, ez);
        log("ENTITY", msg);
        if (chatAlert.getValue() && isPlayer) {
            chat("§c[PacketDetector] §6PLAYER ENTITY SPAWN §fat §b" + (int)ex + " " + (int)ey + " " + (int)ez);
        }
    }

    private void handleExplosion(ExplosionS2CPacket pkt) {
        Vec3d center = pkt.center();
        float ex = (float) center.x;
        float ey = (float) center.y;
        float ez = (float) center.z;
        float power = pkt.radius();
        if (onlyUnderground.getValue() && ey > undergroundY.getValue()) return;

        String key = "EXP:" + (int)(ex/4) + ":" + (int)(ey/4) + ":" + (int)(ez/4);
        if (dedup(key)) return;

        // Power assessment: crystal=6, bed=5, anchor=5, tnt=4
        String source = power >= 6 ? "CRYSTAL" : power >= 5 ? "BED/ANCHOR" : power >= 4 ? "TNT" : "UNKNOWN";
        String msg = String.format("[EXPLOSION] XYZ: %.1f %.1f %.1f | Power: %.1f | Source: %s",
            ex, ey, ez, power, source);
        log("EXPLOSION", msg);
        if (chatAlert.getValue()) {
            chat("§c[PacketDetector] §f" + source + " explosion at §b" + (int)ex + " " + (int)ey + " " + (int)ez + " §7(power " + power + ")");
        }
    }

    private void handleCustomPayload(CustomPayloadS2CPacket pkt) {
        String channel = "";
        try { channel = pkt.payload().getId().id().toString(); } catch (Throwable ignored) {}

        String key = "CHP:" + channel;
        // Track frequency instead of deduping — custom payload changes are interesting
        freqMap.computeIfAbsent(channel, k -> new AtomicInteger(0)).incrementAndGet();

        String msg = String.format("[CUSTOM_PAYLOAD] Channel: %s | Count: %d",
            channel, freqMap.get(channel).get());
        log("PAYLOAD", msg);
    }

    private void handleVelocity(EntityVelocityUpdateS2CPacket pkt) {
        if (mc.player == null) return;
        // Only log our own velocity updates (server pushing us)
        if (pkt.getEntityId() != mc.player.getId()) return;

        Vec3d vel = pkt.getVelocity();
        double vx = vel.x;
        double vy = vel.y;
        double vz = vel.z;
        double mag = Math.sqrt(vx*vx + vy*vy + vz*vz);

        // Only log significant velocity spikes
        if (mag < 0.3) return;

        String msg = String.format("[VELOCITY_SPIKE] Mag: %.3f | VX: %.3f VY: %.3f VZ: %.3f",
            mag, vx, vy, vz);
        log("VELOCITY", msg);
    }

    private void handlePlayerList(PlayerListS2CPacket pkt) {
        // Log player list actions (join/leave/update)
        String msg = "[PLAYER_LIST] Action: " + pkt.getActions().toString() + " | Entries: " + pkt.getEntries().size();
        log("PLAYER_LIST", msg);
    }

    private void handleServerTeleport(PlayerPositionLookS2CPacket pkt) {
        Vec3d pos = pkt.change().position();
        String msg = String.format("[SERVER_TP] XYZ: %.2f %.2f %.2f | Yaw: %.1f Pitch: %.1f",
            pos.x, pos.y, pos.z, pkt.change().yaw(), pkt.change().pitch());
        log("SERVER_TP", msg);
    }

    // ── Utilities ─────────────────────────────────────────────────────────────

    private String assessSoundConfidence(String soundId) {
        // Definite player actions
        if (soundId.contains("eat") || soundId.contains("drink") ||
            soundId.contains("totem") || soundId.contains("crystal") ||
            soundId.contains("pearl") || soundId.contains("levelup") ||
            soundId.contains("death") || soundId.contains("hurt"))
            return "HIGH";
        // Likely player
        if (soundId.contains("step") || soundId.contains("equip") ||
            soundId.contains("item") || soundId.contains("bow") ||
            soundId.contains("shield") || soundId.contains("break"))
            return "MEDIUM";
        return "LOW";
    }

    private boolean dedup(String key) {
        if (!dedupEnabled.getValue()) return false;
        long now = System.currentTimeMillis();
        Long last = dedupMap.get(key);
        if (last != null && now - last < 5000L) return true;
        dedupMap.put(key, now);
        return false;
    }

    private void log(String tag, String msg) {
        totalLogged++;
        String line = "[" + LocalDateTime.now().format(FMT) + "] [" + tag + "] " + msg;
        writeQueue.add(line);
    }

    private void chat(String msg) {
        try {
            if (mc.player != null) {
                mc.player.sendMessage(net.minecraft.text.Text.literal(msg), false);
            }
        } catch (Throwable ignored) {}
    }

    private void flushNow() {
        if (logWriter == null) return;
        String line;
        while ((line = writeQueue.poll()) != null) {
            logWriter.println(line);
        }
        logWriter.flush();
    }

    private void openLog() {
        try {
            File dir = new File("clutch-logs");
            if (!dir.exists()) dir.mkdirs();
            String ts = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss").format(LocalDateTime.now());
            logFile = new File(dir, "packetdetector_" + ts + ".log");
            logWriter = new PrintWriter(new FileWriter(logFile, true));
            logWriter.println("=== PacketDetector Session: " + ts + " ===");
            logWriter.flush();
        } catch (IOException e) {
            logWriter = null;
        }
    }
}
