/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  net.minecraft.class_124
 *  net.minecraft.class_1297
 *  net.minecraft.class_1922
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2351
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_2394
 *  net.minecraft.class_2396
 *  net.minecraft.class_2398
 *  net.minecraft.class_2457
 *  net.minecraft.class_2561
 *  net.minecraft.class_2586
 *  net.minecraft.class_2596
 *  net.minecraft.class_2616
 *  net.minecraft.class_2626
 *  net.minecraft.class_2675
 *  net.minecraft.class_2676
 *  net.minecraft.class_2680
 *  net.minecraft.class_2741
 *  net.minecraft.class_2744
 *  net.minecraft.class_2767
 *  net.minecraft.class_2769
 *  net.minecraft.class_2791
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_368
 *  net.minecraft.class_370
 *  net.minecraft.class_370$class_9037
 *  net.minecraft.class_3962
 *  net.minecraft.class_6908
 *  net.minecraft.class_7923
 *  org.joml.Matrix3x2fStack
 *  org.joml.Vector3f
 */
package kr;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.ColorSetting;
import kr.EnumSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.KryptonEnum;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import kr.PacketSendEvent;
import kr.RenderState;
import kr.StringListSetting;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_2398;
import net.minecraft.class_2457;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2596;
import net.minecraft.class_2616;
import net.minecraft.class_2626;
import net.minecraft.class_2675;
import net.minecraft.class_2676;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2744;
import net.minecraft.class_2767;
import net.minecraft.class_2769;
import net.minecraft.class_2791;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2846;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_368;
import net.minecraft.class_370;
import net.minecraft.class_3962;
import net.minecraft.class_6908;
import net.minecraft.class_7923;
import org.joml.Matrix3x2fStack;
import org.joml.Vector3f;

public class FullChunkFinder
extends Module {
    public BooleanSetting verbose;
    public NumberSetting griefOceanPercent;
    public NumberSetting griefLandPercent;
    public BooleanSetting griefShow;
    public NumberSetting griefMinRequired;
    public BooleanSetting griefFilterEnable;
    public BooleanSetting larpEnable;
    public NumberSetting larpSpreadRadius;
    public NumberSetting larpSensitivity;
    public BooleanSetting larpNumbers;
    public BooleanSetting larpAutoAdjust;
    public BooleanSetting larpAmethyst;
    public BooleanSetting larpBeeNest;
    public BooleanSetting larpRotatedDeepslate;
    public BooleanSetting larpChat;
    public BooleanSetting larpToast;
    public BooleanSetting larpStopRtp;
    public BooleanSetting shurraEnable;
    public NumberSetting shurraBeaconDuration;
    public BooleanSetting shurraChat;
    public BooleanSetting shurraToast;
    public BooleanSetting shurraStopRtp;
    public BooleanSetting shurraItemBreak;
    public BooleanSetting shurraSweep;
    public BooleanSetting shurraInstant;
    public BooleanSetting shurraEnchant;
    public BooleanSetting shurraSmoke;
    public BooleanSetting shurraLargeSmoke;
    public BooleanSetting shurraHappy;
    public BooleanSetting shurraHeart;
    public BooleanSetting shurraDebugParticles;
    public BooleanSetting shurraNote;
    public BooleanSetting shurraRedstone;
    public BooleanSetting shurraComposter;
    public BooleanSetting shurraExternalBreak;
    public BooleanSetting shurraSubYSounds;
    public BooleanSetting shurraSubYEquip;
    public BooleanSetting shurraSubYSwing;
    public BooleanSetting shurraSubYLight;
    public BooleanSetting shurraSubYBreakParticles;
    public NumberSetting shurraSubYThreshold;
    public ColorSetting shurraBeaconColor;
    public ColorSetting shurraSubYColor;
    public NumberSetting shurraWidth;
    public EnumSetting shurraShape;
    public BooleanSetting holeEnable;
    public BooleanSetting hole1x1;
    public BooleanSetting hole3x3Drill;
    public BooleanSetting holeOnlyAir;
    public NumberSetting holeMinDepth;
    public NumberSetting holeMaxChunksPerTick;
    public ColorSetting hole1x1Line;
    public ColorSetting hole1x1Side;
    public ColorSetting hole3x3Line;
    public ColorSetting hole3x3Side;
    public EnumSetting holeShape;
    public BooleanSetting holeChat;
    public BooleanSetting holeToast;
    public BooleanSetting holeStopRtp;
    public BooleanSetting semiEnable;
    public BooleanSetting semiNotif;
    public BooleanSetting semiRender;
    public BooleanSetting semiRenderGreen;
    public ColorSetting semiSideColor;
    public ColorSetting semiLineColor;
    public NumberSetting semiRadius;
    public BooleanSetting semiChat;
    public BooleanSetting semiToast;
    public BooleanSetting semiStopRtp;
    public BooleanSetting signalEnable;
    public NumberSetting signalServerRadius;
    public NumberSetting signalScanRadius;
    public NumberSetting signalInterval;
    public NumberSetting signalMinIntensity;
    public ColorSetting signalSide;
    public ColorSetting signalLine;
    public EnumSetting signalShape;
    public BooleanSetting signalFullHeight;
    public NumberSetting signalYPadding;
    public BooleanSetting signalHighEntity;
    public ColorSetting signalHighColor;
    public NumberSetting signalHighRadius;
    public NumberSetting signalHighY;
    public StringListSetting signalExtraBlocks;
    public BooleanSetting signalAutoDiscover;
    public BooleanSetting signalChat;
    public BooleanSetting signalToast;
    public BooleanSetting signalStopRtp;
    public BooleanSetting activityEnable;
    public NumberSetting activityOpacity;
    public EnumSetting activityBoxStyle;
    public NumberSetting activityRenderDistance;
    public NumberSetting activityAlertMinY;
    public NumberSetting activityAlertMaxY;
    public NumberSetting activityBaseCeiling;
    public BooleanSetting activityChat;
    public BooleanSetting activityToast;
    public BooleanSetting activityShowCoords;
    public BooleanSetting activityStopRtp;
    public ColorSetting activitySide;
    public ColorSetting activityLine;
    public BooleanSetting amethystEnable;
    public NumberSetting amethystSpread;
    public NumberSetting amethystSensitivity;
    public BooleanSetting amethystNumbers;
    public BooleanSetting amethystAutoAdjust;
    public ColorSetting amethystSide;
    public ColorSetting amethystLine;
    public BooleanSetting amethystChat;
    public BooleanSetting amethystToast;
    public BooleanSetting amethystStopRtp;
    public BooleanSetting rtpEast;
    public BooleanSetting rtpWest;
    public BooleanSetting rtpEuWest;
    public BooleanSetting rtpEuCentral;
    public BooleanSetting rtpAsia;
    public BooleanSetting rtpOceania;
    public NumberSetting rtpDelayMs;
    public BooleanSetting rtpStartTrigger;
    private boolean isRtpRunning = false;
    private int rtpTimerTicks = 0;
    private int rtpIndex = 0;
    private final Map<class_1923, Integer> larpHeat = new ConcurrentHashMap<class_1923, Integer>();
    private final Map<class_1923, Integer> larpVetoes = new ConcurrentHashMap<class_1923, Integer>();
    private final Map<class_1923, Integer> larpChunkScore = new ConcurrentHashMap<class_1923, Integer>();
    private final Map<class_1923, Boolean> larpChunkUngrown = new ConcurrentHashMap<class_1923, Boolean>();
    private final Map<class_1923, Set<class_2338>> larpChunkRotated = new ConcurrentHashMap<class_1923, Set<class_2338>>();
    private final Set<class_2338> larpRotatedPositions = ConcurrentHashMap.newKeySet();
    private final Set<class_1923> larpScannedChunks = ConcurrentHashMap.newKeySet();
    private ExecutorService larpScanner;
    private final Set<class_1923> larpAnnounced = ConcurrentHashMap.newKeySet();
    private final Map<class_1923, Long> shurraActiveBeacons = new ConcurrentHashMap<class_1923, Long>();
    private final Map<class_1923, Long> shurraExternalCooldown = new ConcurrentHashMap<class_1923, Long>();
    private class_2338 shurraLastOwnBreakPos = null;
    private long shurraLastOwnBreakTime = 0L;
    private final Map<Long, Long> shurraSubYActivityTicks = new ConcurrentHashMap<Long, Long>();
    private final Map<class_1923, Long> shurraSubYBeacons = new ConcurrentHashMap<class_1923, Long>();
    private final Set<class_1923> shurraAnnounced = ConcurrentHashMap.newKeySet();
    private final Queue<DetectedParticle> shurraParticles = new ArrayDeque<DetectedParticle>();
    private final Long2ObjectMap<TChunk> holeChunks = new Long2ObjectOpenHashMap();
    private final Queue<class_2791> holeQueue = new LinkedList<class_2791>();
    private final Set<Long> holeQueueKeys = ConcurrentHashMap.newKeySet();
    private final Set<class_238> holeSet1x1 = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<class_238> holeSet3x3 = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<class_238> holeSet3x1 = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<Long> holeLoadedKeys = new HashSet<Long>();
    private int holeCleanupTicks = 0;
    private static final int HOLE_CLEANUP_INTERVAL = 20;
    private final Set<class_1923> holeAnnouncedChunks = ConcurrentHashMap.newKeySet();
    private int holeTickCounter = 0;
    private final Map<Long, Map<Integer, int[]>> semiSnapshots = new ConcurrentHashMap<Long, Map<Integer, int[]>>();
    private class_1923 semiLastPos = null;
    private List<class_1923> semiChunksJustSent = new ArrayList<class_1923>();
    private List<class_1923> semiPrevChunks = new ArrayList<class_1923>();
    private final List<class_2338> semiRenderPos = new ArrayList<class_2338>();
    private final Set<class_1923> semiFlaggedChunks = ConcurrentHashMap.newKeySet();
    private static final Set<class_2248> semiBlacklistedOld = Set.of(class_2246.field_27159, class_2246.field_10340, class_2246.field_10110);
    private static final Set<class_2248> semiOreBlocks = Set.of(class_2246.field_10036, class_2246.field_10110, class_2246.field_10418, class_2246.field_29219, class_2246.field_10212, class_2246.field_29027, class_2246.field_27120, class_2246.field_29221, class_2246.field_10571, class_2246.field_29026, class_2246.field_10080, class_2246.field_29030, class_2246.field_10013, class_2246.field_29220, class_2246.field_10090, class_2246.field_29028, class_2246.field_10442, class_2246.field_29029, class_2246.field_10503, class_2246.field_10098, class_2246.field_10539, class_2246.field_10335, class_2246.field_10035, class_2246.field_54714, class_2246.field_42731, class_2246.field_28673, class_2246.field_28674, class_2246.field_9989, class_2246.field_33509, class_2246.field_10340, class_2246.field_10282, class_2246.field_10450, class_2246.field_10377, class_2246.field_10523, class_2246.field_10524, class_2246.field_10091, class_2246.field_10228);
    private volatile Map<class_1923, Signal> signalSignals = Collections.emptyMap();
    private final Set<Long> signalAnnouncedKeys = ConcurrentHashMap.newKeySet();
    private final Set<Long> signalAnnouncedDiscoverKeys = ConcurrentHashMap.newKeySet();
    private final Set<Long> signalSeenNearby = ConcurrentHashMap.newKeySet();
    private final Set<Long> signalClearedSearchChunks = ConcurrentHashMap.newKeySet();
    private final AtomicBoolean signalScanRunning = new AtomicBoolean(false);
    private ExecutorService signalExecutor;
    private int signalTickCounter = 0;
    private static final class_2248[] SIGNAL_AUTO_CANDIDATES = new class_2248[]{class_2246.field_22109, class_2246.field_10442, class_2246.field_29029, class_2246.field_10013, class_2246.field_29220, class_2246.field_10571, class_2246.field_29026, class_2246.field_23077, class_2246.field_10213, class_2246.field_10260, class_2246.field_47336, class_2246.field_48851};
    private final Set<class_1923> activityFlagged = ConcurrentHashMap.newKeySet();
    private final Set<Long> activityAlerted = ConcurrentHashMap.newKeySet();
    private final Long2ObjectMap<class_2818> activityChunksCache = new Long2ObjectOpenHashMap();
    private final Map<class_1923, Integer> amethystHeat = new ConcurrentHashMap<class_1923, Integer>();
    private final Map<class_1923, Integer> amethystSelfHeat = new ConcurrentHashMap<class_1923, Integer>();
    private final Set<class_1923> amethystTracked = ConcurrentHashMap.newKeySet();
    private ExecutorService amethystScanner;
    private final Set<class_1923> amethystAnnounced = ConcurrentHashMap.newKeySet();
    private int amethystSessionId = 0;
    private class_1923 amethystLogoffPos = null;
    private class_1923 amethystLastUnderground = null;
    private static final KryptonColor LARP_FILL = new KryptonColor(255, 255, 255, 80);
    private static final KryptonColor LARP_EDGE = new KryptonColor(255, 255, 255, 255);
    private static final KryptonColor LARP_OUTLINE = new KryptonColor(128, 128, 128, 255);
    private static final double LARP_OUTLINE_STEP = 0.12;
    private static final int LABEL_WHITE = 0xFFFFFF;
    private static final double LABEL_SCALE = 2.0;
    private Set<class_1923> cachedLarpVisible = Set.of();
    private Set<class_1923> cachedAmethystVisible = Set.of();
    private long cachedLarpFrame = -1L;
    private long cachedAmethystFrame = -1L;
    private final Map<Long, Integer> griefCache = new ConcurrentHashMap<Long, Integer>();
    private long griefCacheTick = -1L;
    private int griefCachePerHole = -1;
    private final AtomicLong holeVersion = new AtomicLong();
    private long larpComputeCooldown = 0L;
    private long amethystComputeCooldown = 0L;
    private static final int VISIBLE_RECOMPUTE_EVERY_TICKS = 5;

    public FullChunkFinder() {
        super("FullChunkFinder", "All-in-one chunk finder: larp, shurra, holes, semi, signal, activity, amethyst, RTP", -1, ModuleCategory.BASEFINDING);
        this.verbose = new BooleanSetting("Verbose", false);
        this.griefOceanPercent = new NumberSetting("Grief Ocean Percent", 1.0, 100.0, 25.0, 1.0);
        this.griefLandPercent = new NumberSetting("Grief Land Percent", 1.0, 100.0, 15.0, 1.0);
        this.griefShow = new BooleanSetting("Show Grief Percent", true);
        this.griefMinRequired = new NumberSetting("Grief Min Required", 0.0, 100.0, 50.0, 1.0);
        this.griefFilterEnable = new BooleanSetting("Grief Filter Enable", true);
        this.larpEnable = new BooleanSetting("Larp Enable", true);
        this.larpSpreadRadius = new NumberSetting("Larp Spread Radius", 2.0, 16.0, 4.0, 1.0);
        this.larpSensitivity = new NumberSetting("Larp Sensitivity", 1.0, 20.0, 3.0, 1.0);
        this.larpNumbers = new BooleanSetting("Larp Numbers", true);
        this.larpAutoAdjust = new BooleanSetting("Larp Auto Adjust", false);
        this.larpAmethyst = new BooleanSetting("Larp Amethyst", true);
        this.larpBeeNest = new BooleanSetting("Larp Bee Nest", true);
        this.larpRotatedDeepslate = new BooleanSetting("Larp Rotated Deepslate", true);
        this.larpChat = new BooleanSetting("Larp Chat Notify", true);
        this.larpToast = new BooleanSetting("Larp Toast Notify", false);
        this.larpStopRtp = new BooleanSetting("Larp Stop On Rtp", false);
        this.shurraEnable = new BooleanSetting("Shurra Enable", true);
        this.shurraBeaconDuration = new NumberSetting("Shurra Beacon Duration", 1.0, 60.0, 3.0, 1.0);
        this.shurraChat = new BooleanSetting("Shurra Chat Notify", true);
        this.shurraToast = new BooleanSetting("Shurra Toast Notify", false);
        this.shurraStopRtp = new BooleanSetting("Shurra Stop On Rtp", false);
        this.shurraItemBreak = new BooleanSetting("Shurra Item Break", true);
        this.shurraSweep = new BooleanSetting("Shurra Sweep Attack", true);
        this.shurraInstant = new BooleanSetting("Shurra Instant Effect", true);
        this.shurraEnchant = new BooleanSetting("Shurra Enchant", true);
        this.shurraSmoke = new BooleanSetting("Shurra Smoke", true);
        this.shurraLargeSmoke = new BooleanSetting("Shurra Large Smoke", true);
        this.shurraHappy = new BooleanSetting("Shurra Happy Villager", true);
        this.shurraHeart = new BooleanSetting("Shurra Heart", true);
        this.shurraDebugParticles = new BooleanSetting("Shurra Debug Particles", false);
        this.shurraNote = new BooleanSetting("Shurra Note Blocks", true);
        this.shurraRedstone = new BooleanSetting("Shurra Redstone Wire", true);
        this.shurraComposter = new BooleanSetting("Shurra Composter", true);
        this.shurraExternalBreak = new BooleanSetting("Shurra External Break", true);
        this.shurraSubYSounds = new BooleanSetting("Shurra Sub Y Sounds", true);
        this.shurraSubYEquip = new BooleanSetting("Shurra Sub Y Equipment", true);
        this.shurraSubYSwing = new BooleanSetting("Shurra Sub Y Swing", true);
        this.shurraSubYLight = new BooleanSetting("Shurra Sub Y Light", true);
        this.shurraSubYBreakParticles = new BooleanSetting("Shurra Sub Y Break Particles", true);
        this.shurraSubYThreshold = new NumberSetting("Shurra Sub Y Threshold", 1.0, 128.0, 64.0, 1.0);
        this.shurraBeaconColor = new ColorSetting("Shurra Beacon Color", 255, 50, 50, 200);
        this.shurraSubYColor = new ColorSetting("Shurra Sub Y Color", 255, 200, 0, 200);
        this.shurraWidth = new NumberSetting("Shurra Beacon Width", 0.1, 4.0, 0.5, 0.1);
        this.shurraShape = new EnumSetting<EspStyle>("Shurra Shape Mode", EspStyle.mko, EspStyle.class);
        this.holeEnable = new BooleanSetting("Hole Enable", true);
        this.hole1x1 = new BooleanSetting("1x1 Holes", true);
        this.hole3x3Drill = new BooleanSetting("3x3 Drill Holes", true);
        this.holeOnlyAir = new BooleanSetting("Only Air Passable", false);
        this.holeMinDepth = new NumberSetting("Hole Min Depth", 1.0, 20.0, 4.0, 1.0);
        this.holeMaxChunksPerTick = new NumberSetting("Hole Chunks Per Tick", 1.0, 100.0, 10.0, 1.0);
        this.hole1x1Line = new ColorSetting("Hole 1x1 Line", 120, 200, 255, 255);
        this.hole1x1Side = new ColorSetting("Hole 1x1 Side", 120, 200, 255, 80);
        this.hole3x3Line = new ColorSetting("Hole 3x3 Line", 40, 110, 220, 255);
        this.hole3x3Side = new ColorSetting("Hole 3x3 Side", 40, 110, 220, 80);
        this.holeShape = new EnumSetting<EspStyle>("Hole Shape Mode", EspStyle.mko, EspStyle.class);
        this.holeChat = new BooleanSetting("Hole Chat Notify", false);
        this.holeToast = new BooleanSetting("Hole Toast Notify", false);
        this.holeStopRtp = new BooleanSetting("Hole Stop On Rtp", false);
        this.semiEnable = new BooleanSetting("Semi Enable", true);
        this.semiNotif = new BooleanSetting("Semi Notif", false);
        this.semiRender = new BooleanSetting("Semi Render", true);
        this.semiRenderGreen = new BooleanSetting("Semi Render Green Chunks", true);
        this.semiSideColor = new ColorSetting("Semi Side Color", 255, 40, 40, 40);
        this.semiLineColor = new ColorSetting("Semi Line Color", 255, 40, 40, 255);
        this.semiRadius = new NumberSetting("Semi Scan Radius", 3.0, 16.0, 8.0, 1.0);
        this.semiChat = new BooleanSetting("Semi Chat Notify", true);
        this.semiToast = new BooleanSetting("Semi Toast Notify", false);
        this.semiStopRtp = new BooleanSetting("Semi Stop On Rtp", false);
        this.signalEnable = new BooleanSetting("Signal Enable", true);
        this.signalServerRadius = new NumberSetting("Signal Server Radius", 1.0, 16.0, 4.0, 1.0);
        this.signalScanRadius = new NumberSetting("Signal Scan Radius", 5.0, 32.0, 12.0, 1.0);
        this.signalInterval = new NumberSetting("Signal Scan Interval", 1.0, 100.0, 20.0, 1.0);
        this.signalMinIntensity = new NumberSetting("Signal Min Intensity", 1.0, 64.0, 1.0, 1.0);
        this.signalSide = new ColorSetting("Signal Side Color", 255, 50, 50, 40);
        this.signalLine = new ColorSetting("Signal Line Color", 255, 50, 50, 220);
        this.signalShape = new EnumSetting<EspStyle>("Signal Shape Mode", EspStyle.mko, EspStyle.class);
        this.signalFullHeight = new BooleanSetting("Signal Full Height", true);
        this.signalYPadding = new NumberSetting("Signal Y Padding", 0.0, 32.0, 2.0, 1.0);
        this.signalHighEntity = new BooleanSetting("Signal High Entity", false);
        this.signalHighColor = new ColorSetting("Signal High Entity Color", 120, 0, 255, 100);
        this.signalHighRadius = new NumberSetting("Signal High Entity Radius", 1.0, 5.0, 2.0, 1.0);
        this.signalHighY = new NumberSetting("Signal High Entity Y", -64.0, 320.0, 0.0, 1.0);
        this.signalExtraBlocks = new StringListSetting("Signal Extra Blocks", new ArrayList());
        this.signalAutoDiscover = new BooleanSetting("Signal Auto Discover", false);
        this.signalChat = new BooleanSetting("Signal Chat Notify", true);
        this.signalToast = new BooleanSetting("Signal Toast Notify", false);
        this.signalStopRtp = new BooleanSetting("Signal Stop On Rtp", false);
        this.activityEnable = new BooleanSetting("Activity Enable", true);
        this.activityOpacity = new NumberSetting("Activity Opacity", 10.0, 255.0, 140.0, 1.0);
        this.activityBoxStyle = new EnumSetting<ActivityBoxStyle>("Activity Box Style", ActivityBoxStyle.Default, ActivityBoxStyle.class);
        this.activityRenderDistance = new NumberSetting("Activity Render Distance", 4.0, 32.0, 16.0, 1.0);
        this.activityAlertMinY = new NumberSetting("Activity Alert Min Y", -64.0, 320.0, -64.0, 1.0);
        this.activityAlertMaxY = new NumberSetting("Activity Alert Max Y", -64.0, 320.0, 184.0, 1.0);
        this.activityBaseCeiling = new NumberSetting("Activity Base Ceiling Y", 0.0, 320.0, 62.0, 1.0);
        this.activityChat = new BooleanSetting("Activity Chat Notify", true);
        this.activityToast = new BooleanSetting("Activity Toast Notify", true);
        this.activityShowCoords = new BooleanSetting("Activity Show Coords", true);
        this.activityStopRtp = new BooleanSetting("Activity Stop On Rtp", true);
        this.activitySide = new ColorSetting("Activity Side Color", 60, 255, 90, 12);
        this.activityLine = new ColorSetting("Activity Line Color", 60, 255, 90, 255);
        this.amethystEnable = new BooleanSetting("Amethyst Enable", true);
        this.amethystSpread = new NumberSetting("Amethyst Spread Radius", 2.0, 16.0, 4.0, 1.0);
        this.amethystSensitivity = new NumberSetting("Amethyst Sensitivity", 1.0, 20.0, 3.0, 1.0);
        this.amethystNumbers = new BooleanSetting("Amethyst Numbers", true);
        this.amethystAutoAdjust = new BooleanSetting("Amethyst Auto Adjust", false);
        this.amethystSide = new ColorSetting("Amethyst Side Color", 200, 130, 255, 80);
        this.amethystLine = new ColorSetting("Amethyst Line Color", 200, 130, 255, 255);
        this.amethystChat = new BooleanSetting("Amethyst Chat Notify", true);
        this.amethystToast = new BooleanSetting("Amethyst Toast Notify", false);
        this.amethystStopRtp = new BooleanSetting("Amethyst Stop On Rtp", false);
        this.rtpEast = new BooleanSetting("Rtp East", false);
        this.rtpWest = new BooleanSetting("Rtp West", false);
        this.rtpEuWest = new BooleanSetting("Rtp Eu West", false);
        this.rtpEuCentral = new BooleanSetting("Rtp Eu Central", false);
        this.rtpAsia = new BooleanSetting("Rtp Asia", false);
        this.rtpOceania = new BooleanSetting("Rtp Oceania", false);
        this.rtpDelayMs = new NumberSetting("Rtp Delay Ms", 0.0, 10000.0, 5000.0, 100.0);
        this.rtpStartTrigger = new BooleanSetting("Start Rtp", false);
        this.addSettings(this.verbose, this.griefOceanPercent, this.griefLandPercent, this.griefShow, this.griefMinRequired, this.griefFilterEnable, this.larpEnable, this.larpSpreadRadius, this.larpSensitivity, this.larpNumbers, this.larpAutoAdjust, this.larpAmethyst, this.larpBeeNest, this.larpRotatedDeepslate, this.larpChat, this.larpToast, this.larpStopRtp, this.shurraEnable, this.shurraBeaconDuration, this.shurraChat, this.shurraToast, this.shurraStopRtp, this.shurraItemBreak, this.shurraSweep, this.shurraInstant, this.shurraEnchant, this.shurraSmoke, this.shurraLargeSmoke, this.shurraHappy, this.shurraHeart, this.shurraDebugParticles, this.shurraNote, this.shurraRedstone, this.shurraComposter, this.shurraExternalBreak, this.shurraSubYSounds, this.shurraSubYEquip, this.shurraSubYSwing, this.shurraSubYLight, this.shurraSubYBreakParticles, this.shurraSubYThreshold, this.shurraBeaconColor, this.shurraSubYColor, this.shurraWidth, this.shurraShape, this.holeEnable, this.hole1x1, this.hole3x3Drill, this.holeOnlyAir, this.holeMinDepth, this.holeMaxChunksPerTick, this.hole1x1Line, this.hole1x1Side, this.hole3x3Line, this.hole3x3Side, this.holeShape, this.holeChat, this.holeToast, this.holeStopRtp, this.semiEnable, this.semiNotif, this.semiRender, this.semiRenderGreen, this.semiSideColor, this.semiLineColor, this.semiRadius, this.semiChat, this.semiToast, this.semiStopRtp, this.signalEnable, this.signalServerRadius, this.signalScanRadius, this.signalInterval, this.signalMinIntensity, this.signalSide, this.signalLine, this.signalShape, this.signalFullHeight, this.signalYPadding, this.signalHighEntity, this.signalHighColor, this.signalHighRadius, this.signalHighY, this.signalExtraBlocks, this.signalAutoDiscover, this.signalChat, this.signalToast, this.signalStopRtp, this.activityEnable, this.activityOpacity, this.activityBoxStyle, this.activityRenderDistance, this.activityAlertMinY, this.activityAlertMaxY, this.activityBaseCeiling, this.activityChat, this.activityToast, this.activityShowCoords, this.activityStopRtp, this.activitySide, this.activityLine, this.amethystEnable, this.amethystSpread, this.amethystSensitivity, this.amethystNumbers, this.amethystAutoAdjust, this.amethystSide, this.amethystLine, this.amethystChat, this.amethystToast, this.amethystStopRtp, this.rtpEast, this.rtpWest, this.rtpEuWest, this.rtpEuCentral, this.rtpAsia, this.rtpOceania, this.rtpDelayMs, this.rtpStartTrigger);
    }

    private void info(String msg) {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353((class_2561)class_2561.method_43470((String)msg), false);
        }
    }

    private void info(class_2561 text) {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353(text, false);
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEnable() {
        int cz2;
        int cx;
        class_1923 pc;
        super.onEnable();
        this.clearLarp();
        this.larpScanner = Executors.newSingleThreadExecutor(r -> {
            Thread t2 = new Thread(r, "FullChunk-LarpScan");
            t2.setDaemon(true);
            return t2;
        });
        if (this.mc.field_1687 != null && this.mc.field_1724 != null) {
            int vd = (Integer)this.mc.field_1690.method_42503().method_41753();
            pc = this.mc.field_1724.method_31476();
            for (cx = pc.field_9181 - vd; cx <= pc.field_9181 + vd; ++cx) {
                for (cz2 = pc.field_9180 - vd; cz2 <= pc.field_9180 + vd; ++cz2) {
                    if (!this.mc.field_1687.method_8393(cx, cz2)) continue;
                    this.submitLarpScan(this.mc.field_1687.method_8497(cx, cz2));
                }
            }
        }
        this.larpAnnounced.clear();
        this.shurraActiveBeacons.clear();
        this.shurraExternalCooldown.clear();
        this.shurraLastOwnBreakPos = null;
        this.shurraLastOwnBreakTime = 0L;
        this.shurraSubYActivityTicks.clear();
        this.shurraSubYBeacons.clear();
        this.shurraAnnounced.clear();
        Long2ObjectMap<TChunk> vd = this.holeChunks;
        synchronized (vd) {
            this.holeChunks.clear();
            this.holeQueue.clear();
            this.holeQueueKeys.clear();
        }
        this.holeSet1x1.clear();
        this.holeSet3x3.clear();
        this.holeSet3x1.clear();
        this.holeLoadedKeys.clear();
        this.holeCleanupTicks = 0;
        this.holeAnnouncedChunks.clear();
        this.holeTickCounter = 0;
        this.semiSnapshots.clear();
        this.semiLastPos = null;
        this.semiPrevChunks.clear();
        this.semiChunksJustSent.clear();
        this.semiRenderPos.clear();
        this.semiFlaggedChunks.clear();
        this.signalSignals = Collections.emptyMap();
        this.signalAnnouncedKeys.clear();
        this.signalAnnouncedDiscoverKeys.clear();
        this.signalSeenNearby.clear();
        this.signalClearedSearchChunks.clear();
        this.signalScanRunning.set(false);
        this.signalTickCounter = 0;
        if (this.signalExecutor == null || this.signalExecutor.isShutdown()) {
            this.signalExecutor = Executors.newSingleThreadExecutor(r -> {
                Thread t2 = new Thread(r, "FullChunk-Signal");
                t2.setDaemon(true);
                t2.setPriority(1);
                return t2;
            });
        }
        this.activityFlagged.clear();
        this.activityAlerted.clear();
        this.activityChunksCache.clear();
        this.clearAmethyst();
        if (this.amethystScanner == null || this.amethystScanner.isShutdown()) {
            this.amethystScanner = Executors.newSingleThreadExecutor(r -> {
                Thread t2 = new Thread(r, "FullChunk-Amethyst");
                t2.setDaemon(true);
                return t2;
            });
        }
        this.amethystAnnounced.clear();
        if (this.mc.field_1687 != null && this.mc.field_1724 != null) {
            int vd2 = (Integer)this.mc.field_1690.method_42503().method_41753() + 2;
            pc = this.mc.field_1724.method_31476();
            for (cx = pc.field_9181 - vd2; cx <= pc.field_9181 + vd2; ++cx) {
                for (cz2 = pc.field_9180 - vd2; cz2 <= pc.field_9180 + vd2; ++cz2) {
                    if (!this.mc.field_1687.method_8393(cx, cz2)) continue;
                    this.submitAmethystScan(this.mc.field_1687.method_8497(cx, cz2));
                }
            }
        }
        ++this.amethystSessionId;
        this.isRtpRunning = false;
        this.rtpTimerTicks = 0;
        this.rtpIndex = 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onDisable() {
        super.onDisable();
        if (this.larpScanner != null) {
            this.larpScanner.shutdownNow();
            this.larpScanner = null;
        }
        this.clearLarp();
        this.shurraActiveBeacons.clear();
        this.shurraExternalCooldown.clear();
        this.shurraSubYBeacons.clear();
        this.shurraSubYActivityTicks.clear();
        Long2ObjectMap<TChunk> long2ObjectMap = this.holeChunks;
        synchronized (long2ObjectMap) {
            this.holeChunks.clear();
            this.holeQueue.clear();
            this.holeQueueKeys.clear();
        }
        this.holeSet1x1.clear();
        this.holeSet3x3.clear();
        this.holeSet3x1.clear();
        if (this.signalExecutor != null) {
            this.signalExecutor.shutdownNow();
            this.signalExecutor = null;
        }
        this.signalSignals = Collections.emptyMap();
        if (this.amethystScanner != null) {
            this.amethystScanner.shutdownNow();
            this.amethystScanner = null;
        }
        this.clearAmethyst();
        this.isRtpRunning = false;
        this.semiSnapshots.clear();
        this.semiFlaggedChunks.clear();
        this.activityFlagged.clear();
    }

    private void clearLarp() {
        this.larpHeat.clear();
        this.larpVetoes.clear();
        this.larpChunkScore.clear();
        this.larpChunkUngrown.clear();
        this.larpChunkRotated.clear();
        this.larpRotatedPositions.clear();
        this.larpScannedChunks.clear();
    }

    private void clearAmethyst() {
        this.amethystHeat.clear();
        this.amethystSelfHeat.clear();
        this.amethystTracked.clear();
    }

    @EventHandler
    public void ej(GameJoinEvent var1) {
        this.clearLarp();
        this.clearAmethyst();
        this.larpAnnounced.clear();
        this.amethystAnnounced.clear();
        this.activityAlerted.clear();
        this.signalAnnouncedKeys.clear();
        this.semiSnapshots.clear();
        this.semiFlaggedChunks.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        class_2818 chunk = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        if (chunk == null) {
            return;
        }
        this.submitLarpScan(chunk);
        this.handleSemiChunkData(chunk);
        this.handleActivityChunkData(chunk);
        this.submitAmethystScan(chunk);
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (this.rtpStartTrigger.ax()) {
            List<String> cmds = this.getActiveRtpCommands();
            if (!cmds.isEmpty()) {
                this.isRtpRunning = true;
                this.rtpTimerTicks = 0;
                this.rtpIndex = 0;
                this.info("(FullChunkFinder) Starting RTP...");
            }
            this.rtpStartTrigger.obi(false);
        }
        this.rebuildGriefCacheIfNeeded();
        if (this.shurraEnable.ax()) {
            this.processShurraParticles();
        }
        this.handleHoleTick();
        this.handleSemiTick();
        this.handleSignalTick();
        this.handleRtpTick();
        this.handleAmethystTick();
        if (this.mc.field_1724.field_6012 % 5 == 0) {
            this.cachedLarpFrame = -1L;
            this.cachedAmethystFrame = -1L;
        }
    }

    private static long chunkKey(int x, int z2) {
        return (long)x << 32 | (long)z2 & 0xFFFFFFFFL;
    }

    private void rebuildGriefCacheIfNeeded() {
        int perHole;
        if (!this.griefShow.ax() && !this.griefFilterEnable.ax()) {
            if (!this.griefCache.isEmpty()) {
                this.griefCache.clear();
            }
            return;
        }
        long version = this.holeVersion.get();
        int n = perHole = this.isInOceanBiome() ? (int)this.griefOceanPercent.ati() : (int)this.griefLandPercent.ati();
        if (version == this.griefCacheTick && perHole == this.griefCachePerHole && !this.griefCache.isEmpty()) {
            return;
        }
        HashMap<Long, Integer> counts = new HashMap<Long, Integer>();
        for (class_238 class_2382 : this.holeSet1x1) {
            counts.merge(class_1923.method_8331((int)((int)Math.floor(class_2382.field_1323) >> 4), (int)((int)Math.floor(class_2382.field_1321) >> 4)), 1, Integer::sum);
        }
        for (class_238 class_2383 : this.holeSet3x1) {
            counts.merge(class_1923.method_8331((int)((int)Math.floor(class_2383.field_1323) >> 4), (int)((int)Math.floor(class_2383.field_1321) >> 4)), 1, Integer::sum);
        }
        for (class_238 class_2384 : this.holeSet3x3) {
            counts.merge(class_1923.method_8331((int)((int)Math.floor(class_2384.field_1323) >> 4), (int)((int)Math.floor(class_2384.field_1321) >> 4)), 1, Integer::sum);
        }
        this.griefCache.clear();
        this.griefCacheTick = version;
        this.griefCachePerHole = perHole;
        for (Map.Entry entry : counts.entrySet()) {
            this.griefCache.put((Long)entry.getKey(), Math.min(100, (Integer)entry.getValue() * perHole));
        }
    }

    private int getCachedGrief(class_1923 cp) {
        return this.griefCache.getOrDefault(class_1923.method_8331((int)cp.field_9181, (int)cp.field_9180), 0);
    }

    private boolean passesGriefFilter(class_1923 cp) {
        if (!this.griefFilterEnable.ax()) {
            return true;
        }
        int need = (int)this.griefMinRequired.ati();
        if (need <= 0) {
            return true;
        }
        return this.getCachedGrief(cp) >= need;
    }

    @EventHandler
    public void ou(PacketSendEvent var1) {
        class_2846 p;
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2846 && (p = (class_2846)class_25962).method_12363() == class_2846.class_2847.field_12973) {
            this.shurraLastOwnBreakPos = p.method_12362();
            this.shurraLastOwnBreakTime = System.currentTimeMillis();
        }
    }

    @EventHandler
    public void ae(PacketReceiveEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (this.shurraEnable.ax()) {
            class_2596 class_25962 = var1.emx;
            if (class_25962 instanceof class_2626) {
                class_2626 pkt = (class_2626)class_25962;
                this.handleShurraBlockUpdate(pkt);
            }
            if (this.shurraSubYSounds.ax() && (class_25962 = var1.emx) instanceof class_2767) {
                class_2767 sp = (class_2767)class_25962;
                this.handleShurraSubYSound(sp);
            }
            if (this.shurraSubYEquip.ax() && (class_25962 = var1.emx) instanceof class_2744) {
                class_2744 ep = (class_2744)class_25962;
                this.handleShurraSubYEquip(ep);
            }
            if (this.shurraSubYSwing.ax() && (class_25962 = var1.emx) instanceof class_2616) {
                class_2616 ap = (class_2616)class_25962;
                this.handleShurraSubYSwing(ap);
            }
            if (this.shurraSubYLight.ax() && (class_25962 = var1.emx) instanceof class_2676) {
                class_2676 lp = (class_2676)class_25962;
                this.handleShurraSubYLight(lp);
            }
            if ((class_25962 = var1.emx) instanceof class_2675) {
                class_2675 pp = (class_2675)class_25962;
                this.onParticlePacket(pp);
            }
        }
        if (this.activityEnable.ax() && var1.emx instanceof class_2676) {
            this.handleActivityLightPacket();
        }
    }

    private void onParticlePacket(class_2675 pp) {
        double z2;
        double y;
        double x;
        class_2394 effect;
        try {
            effect = pp.method_11551();
            x = pp.method_11544();
            y = pp.method_11547();
            z2 = pp.method_11546();
        }
        catch (Throwable ignored) {
            return;
        }
        if (effect == null) {
            return;
        }
        class_2396 type = effect.method_10295();
        class_1923 cp = new class_1923((int)Math.floor(x) >> 4, (int)Math.floor(z2) >> 4);
        if (this.shurraDebugParticles.ax()) {
            this.info("Particle: %s at chunk %d, %d".formatted(String.valueOf(type), cp.field_9181, cp.field_9180));
            this.shurraMark(cp, "Debug particle", this.shurraBeaconColor.hh());
        }
        if (this.shurraSubYBreakParticles.ax() && type == class_2398.field_11217 && y < -1.0) {
            double py = this.mc.field_1724.method_23318();
            if (py - y > (double)this.shurraSubYThreshold.ati()) {
                return;
            }
            this.shurraMark(cp, "Sub-Y block break particle", this.shurraSubYColor.hh());
            return;
        }
        if (this.shurraItemBreak.ax() && type == class_2398.field_11218) {
            this.shurraMark(cp, "Item break particle", this.shurraBeaconColor.hh());
        } else if (this.shurraSweep.ax() && type == class_2398.field_11227) {
            this.shurraMark(cp, "Sweep attack particle", this.shurraBeaconColor.hh());
        } else if (this.shurraInstant.ax() && type == class_2398.field_11213) {
            this.shurraMark(cp, "Instant effect particle", this.shurraBeaconColor.hh());
        } else if (this.shurraEnchant.ax() && type == class_2398.field_11215) {
            this.shurraMark(cp, "Enchant particle", this.shurraBeaconColor.hh());
        } else if (this.shurraSmoke.ax() && type == class_2398.field_11251) {
            this.shurraMark(cp, "Smoke particle", this.shurraBeaconColor.hh());
        } else if (this.shurraLargeSmoke.ax() && type == class_2398.field_11237) {
            this.shurraMark(cp, "Large smoke particle", this.shurraBeaconColor.hh());
        } else if (this.shurraHappy.ax() && type == class_2398.field_11211) {
            this.shurraMark(cp, "Happy villager particle", this.shurraBeaconColor.hh());
        } else if (this.shurraHeart.ax() && type == class_2398.field_11201) {
            this.shurraMark(cp, "Heart particle", this.shurraBeaconColor.hh());
        }
    }

    private void handleShurraBlockUpdate(class_2626 packet) {
        class_2680 state = packet.method_11308();
        class_1923 cp = new class_1923(packet.method_11309());
        KryptonColor beacon = this.shurraBeaconColor.hh();
        if (this.shurraNote.ax() && state.method_27852(class_2246.field_10179)) {
            this.shurraMark(cp, "Note block tuned", beacon);
            return;
        }
        if (this.shurraRedstone.ax() && state.method_27852(class_2246.field_10091)) {
            int power;
            int n = power = state.method_28498((class_2769)class_2457.field_11432) ? (Integer)state.method_11654((class_2769)class_2457.field_11432) : 0;
            if (power > 0) {
                this.shurraMark(cp, "Redstone wire powered", beacon);
            }
            return;
        }
        if (this.shurraComposter.ax() && state.method_27852(class_2246.field_17563)) {
            int lvl;
            int n = lvl = state.method_28498((class_2769)class_3962.field_17565) ? (Integer)state.method_11654((class_2769)class_3962.field_17565) : 0;
            if (lvl > 0 && lvl < 8) {
                this.shurraMark(cp, "Composter level changed", beacon);
            }
            return;
        }
        if (this.shurraExternalBreak.ax() && state.method_26215()) {
            boolean isOwn;
            class_2338 pos = packet.method_11309();
            if (this.mc.field_1724.method_24515().method_10262((class_2382)pos) <= 225.0) {
                return;
            }
            boolean bl = isOwn = this.shurraLastOwnBreakPos != null && pos.equals((Object)this.shurraLastOwnBreakPos) && System.currentTimeMillis() - this.shurraLastOwnBreakTime < 2000L;
            if (isOwn) {
                return;
            }
            class_2680 old = this.mc.field_1687.method_8320(pos);
            if (!old.method_26215() && (old.method_27852(class_2246.field_9993) || old.method_27852(class_2246.field_10463) || old.method_27852(class_2246.field_27161) || old.method_27852(class_2246.field_27164) || old.method_27852(class_2246.field_27163) || old.method_27852(class_2246.field_27162) || old.method_27852(class_2246.field_27160))) {
                return;
            }
            boolean nearby = false;
            for (class_1297 other : this.mc.field_1687.method_18456()) {
                if (other == this.mc.field_1724 || !(other.method_5649((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260()) <= 1024.0)) continue;
                nearby = true;
                break;
            }
            if (!nearby) {
                return;
            }
            Long last = this.shurraExternalCooldown.get(cp);
            long now = System.currentTimeMillis();
            if (last == null || now - last > 2000L) {
                this.shurraExternalCooldown.put(cp, now);
                this.shurraMark(cp, "External block break", beacon);
            } else {
                this.shurraActiveBeacons.put(cp, now);
            }
        }
    }

    private void processShurraParticles() {
        DetectedParticle dp;
        if (this.mc.field_1687 == null) {
            return;
        }
        while ((dp = this.shurraParticles.poll()) != null) {
            this.onParticlePacket(dp.packet());
        }
    }

    private void handleShurraSubYSound(class_2767 packet) {
        String n;
        double z2;
        double x;
        double y;
        try {
            y = packet.method_11889();
            x = packet.method_11890();
            z2 = packet.method_11893();
            n = packet.method_11894().method_40230().map(k -> k.method_29177().toString()).orElse("");
        }
        catch (Throwable ignored) {
            return;
        }
        if (y < -1.0) {
            double py = this.mc.field_1724.method_23318();
            if (py - y > (double)this.shurraSubYThreshold.ati()) {
                return;
            }
            class_2338 sp = new class_2338((int)x, (int)y, (int)z2);
            class_1923 cp = new class_1923(sp);
            this.shurraMark(cp, this.classifyShurraSound(n), this.shurraSubYColor.hh());
        }
    }

    private String classifyShurraSound(String n) {
        if (n.contains("break") || n.contains("mine") || n.contains("stone") || n.contains("deepslate") || n.contains("block.")) {
            return "Sub-Y block break sound";
        }
        if (n.contains("step") || n.contains("footstep") || n.contains("surface") || n.contains("land")) {
            return "Sub-Y footstep sound";
        }
        if (n.contains("hurt") || n.contains("death") || n.contains("damage") || n.contains("attack")) {
            return "Sub-Y combat sound";
        }
        if (n.contains("explosion") || n.contains("creeper")) {
            return "Sub-Y explosion sound";
        }
        if (n.contains("entity.")) {
            return "Sub-Y entity sound";
        }
        return "Sub-Y sound activity";
    }

    private void handleShurraSubYEquip(class_2744 packet) {
        class_1297 e = this.mc.field_1687.method_8469(packet.method_11820());
        if (e == null) {
            return;
        }
        if (e.method_23318() < -1.0) {
            if (this.mc.field_1724.method_23318() - e.method_23318() > (double)this.shurraSubYThreshold.ati()) {
                return;
            }
            this.shurraMark(new class_1923(e.method_24515()), "Sub-Y equipment swap", this.shurraSubYColor.hh());
        }
    }

    private void handleShurraSubYSwing(class_2616 packet) {
        class_1297 e = this.mc.field_1687.method_8469(packet.method_11269());
        if (e == null) {
            return;
        }
        if (e.method_23318() < -1.0) {
            if (this.mc.field_1724.method_23318() - e.method_23318() > (double)this.shurraSubYThreshold.ati()) {
                return;
            }
            this.shurraMark(new class_1923(e.method_24515()), "Sub-Y arm swing", this.shurraSubYColor.hh());
        }
    }

    private void handleShurraSubYLight(class_2676 packet) {
        double dz;
        int cx = packet.method_11558();
        int cz2 = packet.method_11554();
        class_2338 pp = this.mc.field_1724.method_24515();
        class_1923 cp = new class_1923(cx, cz2);
        double dx = (double)cp.method_8326() + 8.0 - (double)pp.method_10263();
        if (dx * dx + (dz = (double)cp.method_8328() + 8.0 - (double)pp.method_10260()) * dz > 160000.0) {
            return;
        }
        if (this.shurraSubYActivityTicks.containsKey(cp.method_8324())) {
            this.shurraMark(cp, "Sub-Y light update", this.shurraSubYColor.hh());
        }
    }

    private void shurraMark(class_1923 cp, String label, KryptonColor color) {
        long now = System.currentTimeMillis();
        this.shurraActiveBeacons.put(cp, now);
        if (label.startsWith("Sub-Y")) {
            this.shurraSubYBeacons.put(cp, now);
            this.shurraSubYActivityTicks.put(cp.method_8324(), now);
        }
        boolean isNew = this.shurraAnnounced.add(cp);
        if (this.shurraChat.ax()) {
            Object msg = "%s at chunk %d, %d".formatted(label, cp.field_9181, cp.field_9180);
            if (this.verbose.ax()) {
                msg = (String)msg + " | color=" + color.toString() + " y=" + this.mc.field_1724.method_23318();
            }
            this.info((class_2561)class_2561.method_43470((String)msg));
        }
        if (this.shurraToast.ax() && isNew) {
            this.toast("Shurra Debug", label + " " + cp.field_9181 + "," + cp.field_9180, class_124.field_1061);
        }
        this.maybeStopRtp(this.shurraStopRtp.ax(), "Shurra");
        if (this.verbose.ax() && this.shurraEnable.ax()) {
            this.info((class_2561)class_2561.method_43470((String)("[verbose Shurra] " + label + " cp=" + cp.field_9181 + "," + cp.field_9180 + " dist=" + (int)this.mc.field_1724.method_24515().method_40081((double)(cp.method_8326() + 8), this.mc.field_1724.method_23318(), (double)(cp.method_8328() + 8)))));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void handleHoleTick() {
        if (!this.holeEnable.ax()) {
            return;
        }
        if (++this.holeTickCounter % 2 != 0) {
            Long2ObjectMap<TChunk> long2ObjectMap = this.holeChunks;
            synchronized (long2ObjectMap) {
                this.processHoleQueue();
            }
            if (++this.holeCleanupTicks >= 40) {
                this.holeCleanupTicks = 0;
                this.removeHoleBoxesOutsideRenderDistance();
            }
            return;
        }
        Long2ObjectMap<TChunk> long2ObjectMap = this.holeChunks;
        synchronized (long2ObjectMap) {
            for (TChunk t3 : this.holeChunks.values()) {
                t3.marked = false;
            }
            class_1923 center = this.mc.field_1724.method_31476();
            int radius = Math.min((Integer)this.mc.field_1690.method_42503().method_41753(), 16);
            for (int dx = -radius; dx <= radius; ++dx) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    int cx = center.field_9181 + dx;
                    int cz2 = center.field_9180 + dz;
                    class_2818 chunk = this.mc.field_1687.method_8497(cx, cz2);
                    if (chunk == null) continue;
                    long key = class_1923.method_8331((int)cx, (int)cz2);
                    TChunk t4 = (TChunk)this.holeChunks.get(key);
                    if (t4 != null) {
                        t4.marked = true;
                        continue;
                    }
                    if (!this.holeQueueKeys.add(key)) continue;
                    this.holeQueue.add((class_2791)chunk);
                }
            }
            this.processHoleQueue();
            this.holeChunks.values().removeIf(t2 -> !t2.marked);
        }
        if (++this.holeCleanupTicks >= 40) {
            this.holeCleanupTicks = 0;
            this.removeHoleBoxesOutsideRenderDistance();
        }
    }

    private void processHoleQueue() {
        int max = Math.min((int)this.holeMaxChunksPerTick.ati(), 8);
        int processed = 0;
        while (!this.holeQueue.isEmpty() && processed < max) {
            class_2818 worldChunk;
            class_2791 chunk = this.holeQueue.poll();
            if (chunk == null) continue;
            long k = class_1923.method_8331((int)chunk.method_12004().field_9181, (int)chunk.method_12004().field_9180);
            this.holeQueueKeys.remove(k);
            TChunk t2 = new TChunk(chunk.method_12004().field_9181, chunk.method_12004().field_9180);
            this.holeChunks.put(t2.getKey(), (Object)t2);
            class_2818 wc = chunk instanceof class_2818 ? (worldChunk = (class_2818)chunk) : null;
            this.searchHoleChunk(chunk, t2, wc);
            ++processed;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void searchHoleChunk(class_2791 chunk, TChunk t2, class_2818 wc) {
        block10: {
            try {
                class_2826[] sections = chunk.method_12006();
                int bottomY = this.mc.field_1687.method_31607();
                int topY = bottomY + this.mc.field_1687.method_31605();
                boolean hasData = false;
                for (int si = 0; si < sections.length; ++si) {
                    class_2826 sec = sections[si];
                    if (sec == null || sec.method_38292()) continue;
                    hasData = true;
                    int baseY = bottomY + si * 16;
                    for (int y = 0; y < 16; ++y) {
                        int curY = baseY + y;
                        if (curY <= bottomY || curY >= topY) continue;
                        for (int z2 = 0; z2 < 16; ++z2) {
                            for (int x = 0; x < 16; ++x) {
                                boolean passable;
                                class_2680 st = sec.method_12254(x, y, z2);
                                class_2338 pos = new class_2338(chunk.method_12004().field_9181 * 16 + x, curY, chunk.method_12004().field_9180 * 16 + z2);
                                boolean bl = passable = this.holeOnlyAir.ax() ? st.method_26215() : st.method_26220((class_1922)this.mc.field_1687, pos).method_1110();
                                if (!passable) continue;
                                if (this.hole1x1.ax()) {
                                    this.checkHole1x1(pos);
                                }
                                if (!this.hole3x3Drill.ax()) continue;
                                this.checkHole3x1(pos);
                                this.checkHole3x3(pos);
                            }
                        }
                    }
                }
                if (hasData) break block10;
                Long2ObjectMap<TChunk> long2ObjectMap = this.holeChunks;
                synchronized (long2ObjectMap) {
                    this.holeChunks.remove(t2.getKey());
                }
                this.holeQueueKeys.remove(t2.getKey());
            }
            catch (Throwable t22) {
                t22.printStackTrace();
            }
        }
    }

    private boolean isHolePassable(class_2338 pos) {
        class_2680 st = this.mc.field_1687.method_8320(pos);
        if (this.holeOnlyAir.ax()) {
            return st.method_26215();
        }
        return st.method_26220((class_1922)this.mc.field_1687, pos).method_1110();
    }

    private void checkHole1x1(class_2338 pos) {
        if (!this.isValidHole1x1(pos)) {
            return;
        }
        class_2338.class_2339 m = pos.method_25503();
        while (this.isValidHole1x1((class_2338)m)) {
            m.method_10098(class_2350.field_11036);
        }
        if (m.method_10264() - pos.method_10264() >= (int)this.holeMinDepth.ati()) {
            class_238 b = new class_238((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260(), (double)(pos.method_10263() + 1), (double)m.method_10264(), (double)(pos.method_10260() + 1));
            if (this.holeSet1x1.contains(b)) {
                return;
            }
            for (class_238 e : this.holeSet1x1) {
                if (!e.method_994(b)) continue;
                return;
            }
            this.holeSet1x1.add(b);
            this.holeVersion.incrementAndGet();
            if (this.holeChat.ax()) {
                this.info("Hole 1x1 at " + pos.method_10263() + "," + pos.method_10264() + "," + pos.method_10260());
            }
            if (this.holeToast.ax()) {
                this.toast("Hole 1x1", pos.method_23854(), class_124.field_1075);
            }
            this.maybeStopRtp(this.holeStopRtp.ax(), "Hole1x1");
        }
    }

    private void checkHole3x1(class_2338 pos) {
        boolean overlap;
        class_238 b;
        class_2338.class_2339 m;
        if (this.isValidHole3x1X(pos)) {
            m = pos.method_25503();
            while (this.isValidHole3x1X((class_2338)m)) {
                m.method_10098(class_2350.field_11036);
            }
            if (m.method_10264() - pos.method_10264() >= (int)this.holeMinDepth.ati() && !this.holeSet3x1.contains(b = new class_238((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260(), (double)(pos.method_10263() + 3), (double)m.method_10264(), (double)(pos.method_10260() + 1)))) {
                overlap = false;
                for (class_238 e : this.holeSet3x1) {
                    if (!e.method_994(b)) continue;
                    overlap = true;
                    break;
                }
                if (!overlap) {
                    this.holeSet3x1.add(b);
                    this.holeVersion.incrementAndGet();
                    if (this.holeChat.ax()) {
                        this.info("Hole 3x1 X at " + pos.method_23854());
                    }
                    this.maybeStopRtp(this.holeStopRtp.ax(), "Hole3x1");
                }
            }
        }
        if (this.isValidHole3x1Z(pos)) {
            m = pos.method_25503();
            while (this.isValidHole3x1Z((class_2338)m)) {
                m.method_10098(class_2350.field_11036);
            }
            if (m.method_10264() - pos.method_10264() >= (int)this.holeMinDepth.ati() && !this.holeSet3x1.contains(b = new class_238((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260(), (double)(pos.method_10263() + 1), (double)m.method_10264(), (double)(pos.method_10260() + 3)))) {
                overlap = false;
                for (class_238 e : this.holeSet3x1) {
                    if (!e.method_994(b)) continue;
                    overlap = true;
                    break;
                }
                if (!overlap) {
                    this.holeSet3x1.add(b);
                    this.holeVersion.incrementAndGet();
                    if (this.holeChat.ax()) {
                        this.info("Hole 3x1 Z at " + pos.method_23854());
                    }
                    this.maybeStopRtp(this.holeStopRtp.ax(), "Hole3x1");
                }
            }
        }
    }

    private void checkHole3x3(class_2338 pos) {
        if (!this.isValidHole3x3(pos)) {
            return;
        }
        class_2338.class_2339 m = pos.method_25503();
        while (this.isValidHole3x3((class_2338)m)) {
            m.method_10098(class_2350.field_11036);
        }
        if (m.method_10264() - pos.method_10264() >= (int)this.holeMinDepth.ati()) {
            class_238 b = new class_238((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260(), (double)(pos.method_10263() + 3), (double)m.method_10264(), (double)(pos.method_10260() + 3));
            if (this.holeSet3x3.contains(b)) {
                return;
            }
            for (class_238 e : this.holeSet3x3) {
                if (!e.method_994(b)) continue;
                return;
            }
            this.holeSet3x3.add(b);
            this.holeVersion.incrementAndGet();
            if (this.holeChat.ax()) {
                this.info("Hole 3x3 drill at " + pos.method_23854());
            }
            this.maybeStopRtp(this.holeStopRtp.ax(), "Hole3x3");
        }
    }

    private boolean isValidHole1x1(class_2338 pos) {
        return this.isHolePassable(pos) && !this.isHolePassable(pos.method_10095()) && !this.isHolePassable(pos.method_10072()) && !this.isHolePassable(pos.method_10078()) && !this.isHolePassable(pos.method_10067());
    }

    private boolean isValidHole3x1X(class_2338 pos) {
        return this.isHolePassable(pos) && this.isHolePassable(pos.method_10078()) && this.isHolePassable(pos.method_10089(2)) && !this.isHolePassable(pos.method_10095()) && !this.isHolePassable(pos.method_10072()) && !this.isHolePassable(pos.method_10089(3)) && !this.isHolePassable(pos.method_10067()) && !this.isHolePassable(pos.method_10078().method_10095()) && !this.isHolePassable(pos.method_10078().method_10072()) && !this.isHolePassable(pos.method_10089(2).method_10095()) && !this.isHolePassable(pos.method_10089(2).method_10072());
    }

    private boolean isValidHole3x1Z(class_2338 pos) {
        return this.isHolePassable(pos) && this.isHolePassable(pos.method_10072()) && this.isHolePassable(pos.method_10077(2)) && !this.isHolePassable(pos.method_10078()) && !this.isHolePassable(pos.method_10067()) && !this.isHolePassable(pos.method_10077(3)) && !this.isHolePassable(pos.method_10095()) && !this.isHolePassable(pos.method_10072().method_10078()) && !this.isHolePassable(pos.method_10072().method_10067()) && !this.isHolePassable(pos.method_10077(2).method_10078()) && !this.isHolePassable(pos.method_10077(2).method_10067());
    }

    private boolean isValidHole3x3(class_2338 pos) {
        int dz;
        int dx;
        for (dx = 0; dx < 3; ++dx) {
            for (dz = 0; dz < 3; ++dz) {
                if (this.isHolePassable(new class_2338(pos.method_10263() + dx, pos.method_10264(), pos.method_10260() + dz))) continue;
                return false;
            }
        }
        for (dx = -1; dx <= 3; ++dx) {
            for (dz = -1; dz <= 3; ++dz) {
                if (dx >= 0 && dx < 3 && dz >= 0 && dz < 3 || !this.isHolePassable(new class_2338(pos.method_10263() + dx, pos.method_10264(), pos.method_10260() + dz))) continue;
                return false;
            }
        }
        return true;
    }

    private void removeHoleBoxesOutsideRenderDistance() {
        this.holeLoadedKeys.clear();
        class_1923 center = this.mc.field_1724.method_31476();
        int radius = Math.min((Integer)this.mc.field_1690.method_42503().method_41753(), 16);
        for (int dx = -radius; dx <= radius; ++dx) {
            for (int dz = -radius; dz <= radius; ++dz) {
                if (!this.mc.field_1687.method_8393(center.field_9181 + dx, center.field_9180 + dz)) continue;
                this.holeLoadedKeys.add(class_1923.method_8331((int)(center.field_9181 + dx), (int)(center.field_9180 + dz)));
            }
        }
        if (this.holeLoadedKeys.isEmpty()) {
            return;
        }
        this.removeHoleBoxesOutside(this.holeSet1x1);
        this.removeHoleBoxesOutside(this.holeSet3x1);
        this.removeHoleBoxesOutside(this.holeSet3x3);
    }

    private void removeHoleBoxesOutside(Set<class_238> set) {
        if (set.removeIf(b -> !this.holeLoadedKeys.contains(class_1923.method_8331((int)((int)Math.floor(b.field_1323) >> 4), (int)((int)Math.floor(b.field_1321) >> 4))))) {
            this.holeVersion.incrementAndGet();
        }
    }

    private boolean isInOceanBiome() {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return false;
        }
        try {
            return this.mc.field_1687.method_23753(this.mc.field_1724.method_24515()).method_40220(class_6908.field_36509);
        }
        catch (Exception e) {
            return false;
        }
    }

    private void handleSemiTick() {
        if (!this.semiEnable.ax()) {
            return;
        }
        if (this.mc.field_1687.method_27983() != class_1937.field_25179) {
            return;
        }
        if (this.semiLastPos != null && !this.semiLastPos.equals((Object)this.mc.field_1724.method_31476())) {
            List<class_1923> chunks = this.updateSemiRange();
            for (class_1923 cp2 : chunks) {
                if (this.semiPrevChunks.contains(cp2)) continue;
                this.storeSemiSnapshot(cp2);
            }
            this.semiChunksJustSent.removeIf(cp -> !chunks.contains(cp));
            this.semiPrevChunks = chunks;
        }
        this.semiLastPos = this.mc.field_1724.method_31476();
    }

    private void handleSemiChunkData(class_2818 chunk) {
        int[][] newSections;
        List<BlockChange> changes;
        class_1923 pos;
        if (!this.semiEnable.ax()) {
            return;
        }
        if (this.mc.field_1687.method_27983() != class_1937.field_25179) {
            return;
        }
        List<class_1923> chunks = this.updateSemiRange();
        if (chunks.contains(pos = chunk.method_12004()) && !(changes = this.compareSemiSections(pos.field_9181, pos.field_9180, newSections = this.extractSemiSections(chunk))).isEmpty()) {
            for (BlockChange bc : changes) {
                class_2248 newBlock = class_2248.method_9531((int)bc.newState).method_26204();
                class_2248 oldBlock = class_2248.method_9531((int)bc.oldState).method_26204();
                if (semiOreBlocks.contains(newBlock) || semiBlacklistedOld.contains(oldBlock)) continue;
                if (this.semiNotif.ax()) {
                    this.info("Semi detected new " + String.valueOf(newBlock) + " old " + String.valueOf(oldBlock) + " at " + pos.field_9181 + "," + pos.field_9180);
                } else if (this.semiChat.ax()) {
                    this.info("Semi chunk at: " + pos.field_9181 + " " + pos.field_9180);
                }
                if (this.semiToast.ax()) {
                    this.toast("SemiPlayer Found", pos.field_9181 + "," + pos.field_9180, class_124.field_1061);
                }
                if (this.verbose.ax()) {
                    this.info((class_2561)class_2561.method_43470((String)("[verbose Semi] change " + String.valueOf(oldBlock) + " -> " + String.valueOf(newBlock) + " at " + bc.worldX + "," + bc.worldY + "," + bc.worldZ)));
                }
                this.maybeStopRtp(this.semiStopRtp.ax(), "Semi");
                this.semiRenderPos.add(new class_2338(bc.worldX, bc.worldY, bc.worldZ));
                ArrayList<class_1923> square = new ArrayList<class_1923>();
                for (int dx = -9; dx <= 9; ++dx) {
                    for (int dz = -9; dz <= 9; ++dz) {
                        square.add(new class_1923(pos.field_9181 + dx, pos.field_9180 + dz));
                    }
                }
                if (this.semiFlaggedChunks.isEmpty()) {
                    this.semiFlaggedChunks.addAll(square);
                    break;
                }
                ArrayList<class_1923> intersect = new ArrayList<class_1923>();
                for (class_1923 c : square) {
                    if (!this.semiFlaggedChunks.contains(c)) continue;
                    intersect.add(c);
                }
                this.semiFlaggedChunks.clear();
                if (!intersect.isEmpty()) {
                    this.semiFlaggedChunks.addAll(intersect);
                    break;
                }
                this.semiFlaggedChunks.addAll(square);
                break;
            }
            this.semiChunksJustSent.add(pos);
            this.semiSnapshots.remove(FullChunkFinder.chunkKey(pos.field_9181, pos.field_9180));
        }
    }

    private List<class_1923> updateSemiRange() {
        int radius = (int)this.semiRadius.ati();
        ArrayList<class_1923> out = new ArrayList<class_1923>();
        for (int dz = -radius; dz <= radius; ++dz) {
            int distFromZ = radius - Math.abs(dz);
            int cut = Math.max(0, 3 - distFromZ);
            int maxX = radius - cut;
            for (int dx = -maxX; dx <= maxX; ++dx) {
                out.add(new class_1923(this.mc.field_1724.method_31476().field_9181 + dx, this.mc.field_1724.method_31476().field_9180 + dz));
            }
        }
        return out;
    }

    private void storeSemiSnapshot(class_1923 cp) {
        if (this.mc.field_1687 == null) {
            return;
        }
        class_2818 chunk = this.mc.field_1687.method_8497(cp.field_9181, cp.field_9180);
        if (chunk == null) {
            return;
        }
        this.semiSnapshots.put(FullChunkFinder.chunkKey(cp.field_9181, cp.field_9180), this.extractSemiSectionsToMap((class_2791)chunk));
    }

    private Map<Integer, int[]> extractSemiSectionsToMap(class_2791 chunk) {
        HashMap<Integer, int[]> map = new HashMap<Integer, int[]>();
        class_2826[] secs = chunk.method_12006();
        for (int s = 6; s <= 23; ++s) {
            class_2826 sec;
            if (s < 0 || s >= secs.length || (sec = secs[s]) == null || sec.method_38292()) continue;
            int[] arr = new int[4096];
            int idx = 0;
            for (int y = 0; y < 16; ++y) {
                for (int z2 = 0; z2 < 16; ++z2) {
                    for (int x = 0; x < 16; ++x) {
                        arr[idx++] = class_2248.method_9507((class_2680)sec.method_12254(x, y, z2));
                    }
                }
            }
            map.put(s, arr);
        }
        return map;
    }

    private int[][] extractSemiSections(class_2818 chunk) {
        class_2826[] secs = chunk.method_12006();
        int[][] res = new int[secs.length][];
        for (int s = 6; s <= 23; ++s) {
            class_2826 sec;
            if (s < 0 || s >= secs.length || (sec = secs[s]) == null || sec.method_38292()) continue;
            int[] arr = new int[4096];
            int idx = 0;
            for (int y = 0; y < 16; ++y) {
                for (int z2 = 0; z2 < 16; ++z2) {
                    for (int x = 0; x < 16; ++x) {
                        arr[idx++] = class_2248.method_9507((class_2680)sec.method_12254(x, y, z2));
                    }
                }
            }
            res[s] = arr;
        }
        return res;
    }

    private List<BlockChange> compareSemiSections(int cx, int cz2, int[][] newSections) {
        long key = FullChunkFinder.chunkKey(cx, cz2);
        Map<Integer, int[]> prev = this.semiSnapshots.get(key);
        if (prev == null || this.isSemiEmpty(prev)) {
            return List.of();
        }
        ArrayList<BlockChange> out = new ArrayList<BlockChange>();
        for (int s = 6; s <= 23; ++s) {
            int i;
            int[] c;
            int[] p = prev.get(s);
            int[] nArray = c = s < newSections.length ? newSections[s] : null;
            if (p == null && c == null) continue;
            if (p != null && c != null) {
                if (Arrays.equals(p, c)) continue;
                for (i = 0; i < 4096; ++i) {
                    if (p[i] == c[i]) continue;
                    out.add(this.toBlockChange(cx, cz2, s, i, c[i], p[i]));
                }
                continue;
            }
            for (i = 0; i < 4096; ++i) {
                int cv;
                int pv = p != null ? p[i] : 0;
                int n = cv = c != null ? c[i] : 0;
                if (pv == cv) continue;
                out.add(this.toBlockChange(cx, cz2, s, i, cv, pv));
            }
        }
        return out;
    }

    private boolean isSemiEmpty(Map<Integer, int[]> m) {
        if (m == null || m.isEmpty()) {
            return true;
        }
        for (int[] arr : m.values()) {
            for (int v : arr) {
                if (v == 0) continue;
                return false;
            }
        }
        return true;
    }

    private BlockChange toBlockChange(int cx, int cz2, int section, int localIdx, int newState, int oldState) {
        int x = localIdx & 0xF;
        int z2 = localIdx >> 4 & 0xF;
        int y = localIdx >> 8 & 0xF;
        int sectionY = section - 4;
        int wx = cx * 16 + x;
        int wy = sectionY * 16 + y;
        int wz = cz2 * 16 + z2;
        return new BlockChange(wx, wy, wz, newState, oldState);
    }

    private void handleSignalTick() {
        if (!this.signalEnable.ax()) {
            return;
        }
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        int serverR = (int)this.signalServerRadius.ati();
        class_1923 pc = this.mc.field_1724.method_31476();
        for (int cx = -serverR; cx <= serverR; ++cx) {
            for (int cz2 = -serverR; cz2 <= serverR; ++cz2) {
                this.signalSeenNearby.add(FullChunkFinder.chunkKey(pc.field_9181 + cx, pc.field_9180 + cz2));
            }
        }
        if (++this.signalTickCounter < (int)this.signalInterval.ati()) {
            return;
        }
        this.signalTickCounter = 0;
        this.dispatchSignalScan();
    }

    private Set<class_2248> buildSignalSet() {
        HashSet<class_2248> set = new HashSet<class_2248>();
        set.add(class_2246.field_27160);
        for (Object id : this.signalExtraBlocks.tz()) {
            try {
                String s = String.valueOf(id);
                Object full = s.contains(":") ? s : "minecraft:" + s;
                class_2248 b = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654((String)full));
                if (b == null || b == class_2246.field_10124) continue;
                set.add(b);
            }
            catch (Exception exception) {}
        }
        return set;
    }

    private Set<class_2248> buildScanSet(Set<class_2248> signalSet) {
        if (!this.signalAutoDiscover.ax()) {
            return signalSet;
        }
        HashSet<class_2248> full = new HashSet<class_2248>(signalSet);
        full.addAll(Arrays.asList(SIGNAL_AUTO_CANDIDATES));
        return full;
    }

    private void dispatchSignalScan() {
        if (this.signalExecutor == null || this.signalExecutor.isShutdown()) {
            return;
        }
        if (!this.signalScanRunning.compareAndSet(false, true)) {
            return;
        }
        class_1923 playerChunk = new class_1923(this.mc.field_1724.method_24515());
        int serverR = (int)this.signalServerRadius.ati();
        int scanR = Math.max((int)this.signalScanRadius.ati(), serverR + 1);
        int worldBottom = this.mc.field_1687.method_31607();
        Set<class_2248> signalSet = this.buildSignalSet();
        Set<class_2248> scanSet = this.buildScanSet(signalSet);
        ArrayList<class_2818> chunks = new ArrayList<class_2818>();
        for (int cx = -scanR; cx <= scanR; ++cx) {
            for (int cz2 = -scanR; cz2 <= scanR; ++cz2) {
                class_2818 ch;
                int wx = playerChunk.field_9181 + cx;
                int wz = playerChunk.field_9180 + cz2;
                if (Math.max(Math.abs(cx), Math.abs(cz2)) <= serverR || this.signalSeenNearby.contains(FullChunkFinder.chunkKey(wx, wz)) || (ch = this.mc.field_1687.method_8497(wx, wz)) == null || ch.method_12223()) continue;
                chunks.add(ch);
            }
        }
        this.signalExecutor.submit(() -> {
            try {
                this.runSignalScan(chunks, playerChunk, worldBottom, signalSet, scanSet);
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
            finally {
                this.signalScanRunning.set(false);
            }
        });
    }

    private void runSignalScan(List<class_2818> chunks, class_1923 playerChunk, int worldBottom, Set<class_2248> signalSet, Set<class_2248> scanSet) {
        HashMap<class_1923, Signal> found = new HashMap<class_1923, Signal>();
        HashMap discoverHits = new HashMap();
        for (class_2818 chunk : chunks) {
            class_2826[] secs = chunk.method_12006();
            HashMap<class_2248, Integer> counts = new HashMap<class_2248, Integer>();
            int minY = Integer.MAX_VALUE;
            int maxY = Integer.MIN_VALUE;
            for (int i = 0; i < secs.length; ++i) {
                Iterator sec = secs[i];
                if (sec == null || sec.method_38292() || !sec.method_19523(s -> scanSet.contains(s.method_26204()))) continue;
                int baseY = worldBottom + (i << 4);
                for (int dy = 0; dy < 16; ++dy) {
                    for (int dx = 0; dx < 16; ++dx) {
                        for (int dz = 0; dz < 16; ++dz) {
                            class_2248 b = sec.method_12254(dx, dy, dz).method_26204();
                            if (!scanSet.contains(b)) continue;
                            int wy = baseY + dy;
                            counts.merge(b, 1, Integer::sum);
                            if (wy < minY) {
                                minY = wy;
                            }
                            if (wy <= maxY) continue;
                            maxY = wy;
                        }
                    }
                }
            }
            if (counts.isEmpty()) continue;
            boolean hasSignal = false;
            for (class_2248 b : counts.keySet()) {
                if (!signalSet.contains(b)) continue;
                hasSignal = true;
                break;
            }
            int dist = Math.max(Math.abs(chunk.method_12004().field_9181 - playerChunk.field_9181), Math.abs(chunk.method_12004().field_9180 - playerChunk.field_9180));
            int totalSignal = 0;
            for (Map.Entry e : counts.entrySet()) {
                if (!signalSet.contains(e.getKey())) continue;
                totalSignal += ((Integer)e.getValue()).intValue();
            }
            if (totalSignal < (int)this.signalMinIntensity.ati()) {
                hasSignal = false;
            }
            if (hasSignal) {
                HashMap<class_2248, Integer> sigCounts = new HashMap<class_2248, Integer>(counts);
                sigCounts.keySet().retainAll(signalSet);
                found.put(chunk.method_12004(), new Signal(chunk.method_12004(), minY, maxY, dist, sigCounts));
            }
            if (!this.signalAutoDiscover.ax()) continue;
            ArrayList<class_2248> discovered = new ArrayList<class_2248>();
            for (class_2248 b : counts.keySet()) {
                if (signalSet.contains(b)) continue;
                discovered.add(b);
            }
            if (discovered.isEmpty()) continue;
            discoverHits.put(chunk.method_12004(), discovered);
        }
        HashMap<class_1923, Signal> merged = new HashMap<class_1923, Signal>(this.signalSignals);
        ArrayList<Signal> newSignals = new ArrayList<Signal>();
        for (Signal s2 : found.values()) {
            if (merged.put(s2.pos, s2) != null || !this.signalAnnouncedKeys.add(FullChunkFinder.chunkKey(s2.pos.field_9181, s2.pos.field_9180))) continue;
            newSignals.add(s2);
        }
        this.signalSignals = merged;
        ArrayList<String[]> newDiscoveries = new ArrayList<String[]>();
        for (Map.Entry e : discoverHits.entrySet()) {
            class_1923 cp = (class_1923)e.getKey();
            for (class_2248 b : (List)e.getValue()) {
                long key = FullChunkFinder.chunkKey(cp.field_9181, cp.field_9180) ^ (long)class_7923.field_41175.method_10206((Object)b);
                if (!this.signalAnnouncedDiscoverKeys.add(key)) continue;
                newDiscoveries.add(new String[]{"[" + cp.field_9181 + ", " + cp.field_9180 + "]", class_7923.field_41175.method_10221((Object)b).toString()});
            }
        }
        if (!(!this.signalChat.ax() && !this.signalToast.ax() || newSignals.isEmpty() && newDiscoveries.isEmpty())) {
            this.mc.execute(() -> this.announceSignals(newSignals, newDiscoveries));
        }
    }

    private void announceSignals(List<Signal> newSignals, List<String[]> newDiscoveries) {
        if (!this.isEnabled() || this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (!newSignals.isEmpty() && this.signalChat.ax()) {
            for (Signal s : newSignals) {
                int total = 0;
                for (int c : s.blockCounts.values()) {
                    total += c;
                }
                String msg = "\u00a7cSignal \u00a77\u00bb \u00a7fchunk \u00a77[" + s.pos.field_9181 + ", " + s.pos.field_9180 + "] \u00a7f\u2014 \u00a7eIntensity: " + total + " \u00a77(" + s.chunkDistance + " chunks out)";
                if (this.verbose.ax()) {
                    msg = msg + " | blocks=" + s.blockCounts.toString();
                }
                this.info((class_2561)class_2561.method_43470((String)msg));
                if (this.signalToast.ax()) {
                    this.toast("Signal Found", s.pos.field_9181 + "," + s.pos.field_9180 + " int=" + total, class_124.field_1061);
                }
                this.maybeStopRtp(this.signalStopRtp.ax(), "Signal");
            }
        }
        for (String[] d : newDiscoveries) {
            if (!this.signalChat.ax()) continue;
            this.info("\u00a7eNew frequency trace: \u00a7f#%04X \u00a77in chunk \u00a7f%s \u00a77\u2014 anomalous signal".formatted(d[1].hashCode() & 0xFFFF, d[0]));
        }
    }

    private void handleActivityChunkData(class_2818 ch) {
        if (!this.activityEnable.ax()) {
            return;
        }
        boolean hasSpawner = false;
        try {
            for (Object be : ch.method_12214().values()) {
                int y;
                class_2586 e = (class_2586)be;
                class_2680 st = ch.method_8320(e.method_11016());
                if (!st.method_27852(class_2246.field_10260) && !st.method_27852(class_2246.field_47336) && !st.method_27852(class_2246.field_48851) || (y = e.method_11016().method_10264()) >= (int)this.activityBaseCeiling.ati() || y < (int)this.activityAlertMinY.ati() || y > (int)this.activityAlertMaxY.ati()) continue;
                hasSpawner = true;
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!hasSpawner) {
            for (class_2826 sec : ch.method_12006()) {
                if (sec == null || sec.method_38292()) continue;
                try {
                    if (!sec.method_19523(s -> s.method_27852(class_2246.field_10260) || s.method_27852(class_2246.field_47336) || s.method_27852(class_2246.field_48851))) continue;
                    hasSpawner = true;
                    break;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        if (hasSpawner) {
            class_1923 cp = ch.method_12004();
            long key = FullChunkFinder.chunkKey(cp.field_9181, cp.field_9180);
            if (this.activityAlerted.contains(key)) {
                return;
            }
            this.activityAlerted.add(key);
            this.activityFlagged.add(cp);
            if (this.activityChat.ax()) {
                Object msg;
                Object object = msg = this.activityShowCoords.ax() ? "(Activity Inspector) Base detected: " + ((cp.field_9181 << 4) + 8) + ", " + ((cp.field_9180 << 4) + 8) : "(Activity Inspector) Base detected";
                if (this.verbose.ax()) {
                    msg = (String)msg + " | chunk " + cp.field_9181 + "," + cp.field_9180 + " spawner";
                }
                this.info((String)msg);
            }
            if (this.activityToast.ax()) {
                this.toast("Activity Inspector: base detected", cp.field_9181 + "," + cp.field_9180, class_124.field_1061);
            }
            this.maybeStopRtp(this.activityStopRtp.ax(), "Activity");
        }
    }

    private void handleActivityLightPacket() {
        if (!this.activityEnable.ax()) {
            return;
        }
    }

    private void submitAmethystScan(class_2818 chunk) {
        if (!this.amethystEnable.ax()) {
            return;
        }
        if (this.amethystScanner == null || this.amethystScanner.isShutdown() || chunk == null) {
            return;
        }
        class_1923 cp = chunk.method_12004();
        int sid = this.amethystSessionId;
        this.amethystScanner.submit(() -> {
            try {
                int dz;
                int dx;
                if (this.mc.field_1687 == null || sid != this.amethystSessionId) {
                    return;
                }
                this.amethystTracked.add(cp);
                int prev = this.amethystSelfHeat.getOrDefault(cp, 0);
                int heat = this.computeAmethystHeat(cp, chunk);
                int spread = (int)this.amethystSpread.ati();
                if (prev > 0) {
                    for (dx = -spread; dx <= spread; ++dx) {
                        for (dz = -spread; dz <= spread; ++dz) {
                            class_1923 nb = new class_1923(cp.field_9181 + dx, cp.field_9180 + dz);
                            this.amethystHeat.compute(nb, (k, v) -> {
                                int left = (v == null ? 0 : v) - prev;
                                return left <= 0 ? null : Integer.valueOf(left);
                            });
                        }
                    }
                }
                if (heat > 0) {
                    for (dx = -spread; dx <= spread; ++dx) {
                        for (dz = -spread; dz <= spread; ++dz) {
                            this.amethystHeat.merge(new class_1923(cp.field_9181 + dx, cp.field_9180 + dz), heat, Integer::sum);
                        }
                    }
                }
                this.amethystSelfHeat.put(cp, heat);
                if (heat > 0 && this.amethystAnnounced.add(cp)) {
                    if (this.amethystChat.ax()) {
                        String msg = "Amethyst chunk " + cp.field_9181 + "," + cp.field_9180 + " heat=" + heat;
                        if (this.verbose.ax()) {
                            msg = msg + " | spread=" + spread + " intensity=" + heat;
                        }
                        this.info((class_2561)class_2561.method_43470((String)msg));
                    }
                    if (this.amethystToast.ax()) {
                        this.toast("Amethyst Found", cp.field_9181 + "," + cp.field_9180, class_124.field_1076);
                    }
                    this.maybeStopRtp(this.amethystStopRtp.ax(), "Amethyst");
                }
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
        });
    }

    private int computeAmethystHeat(class_1923 cp, class_2818 chunk) {
        for (class_2826 sec : chunk.method_12006()) {
            if (sec == null || sec.method_38292()) continue;
            try {
                if (!sec.method_19523(s -> {
                    class_2248 b = s.method_26204();
                    return b == class_2246.field_27164 || b == class_2246.field_27163 || b == class_2246.field_27162;
                })) continue;
                return 1;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return 0;
    }

    private void handleAmethystTick() {
        if (!this.amethystEnable.ax()) {
            return;
        }
        this.amethystTracked.removeIf(cp -> !this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180));
        if (this.mc.field_1724 != null && this.mc.field_1724.method_23318() <= 0.0) {
            this.amethystLastUnderground = this.mc.field_1724.method_31476();
        }
    }

    private Set<class_1923> amethystVisibleCached() {
        long frame;
        long l = frame = this.mc.field_1687 == null ? -1L : this.mc.field_1687.method_75260();
        if (this.cachedAmethystFrame == frame && !this.cachedAmethystVisible.isEmpty()) {
            return this.cachedAmethystVisible;
        }
        if (frame - this.amethystComputeCooldown < 5L && !this.cachedAmethystVisible.isEmpty()) {
            return this.cachedAmethystVisible;
        }
        this.amethystComputeCooldown = frame;
        this.cachedAmethystVisible = this.amethystVisibleCompute();
        this.cachedAmethystFrame = frame;
        return this.cachedAmethystVisible;
    }

    private Set<class_1923> amethystVisibleCompute() {
        if (this.mc.field_1687 == null) {
            return Set.of();
        }
        int min = (int)this.amethystSensitivity.ati();
        boolean filter = this.griefFilterEnable.ax() && (int)this.griefMinRequired.ati() > 0;
        HashMap<class_1923, Integer> ok = new HashMap<class_1923, Integer>(Math.min(this.amethystHeat.size(), 256));
        class_1923 pc = this.mc.field_1724 == null ? null : this.mc.field_1724.method_31476();
        for (Map.Entry<class_1923, Integer> e : this.amethystHeat.entrySet()) {
            class_1923 cp = e.getKey();
            if (e.getValue() < min || !this.amethystTracked.contains(cp) || !this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180) || filter && !this.passesGriefFilter(cp) || pc != null && Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 50) continue;
            if (this.amethystLogoffPos != null) {
                int r = 1 + (int)this.amethystSpread.ati();
                if (Math.abs(cp.field_9181 - this.amethystLogoffPos.field_9181) <= r && Math.abs(cp.field_9180 - this.amethystLogoffPos.field_9180) <= r) continue;
            }
            int neigh = 0;
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 - 1, cp.field_9180 - 1))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181, cp.field_9180 - 1))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 + 1, cp.field_9180 - 1))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 - 1, cp.field_9180))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 + 1, cp.field_9180))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 - 1, cp.field_9180 + 1))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181, cp.field_9180 + 1))) {
                ++neigh;
            }
            if (this.amethystTracked.contains(new class_1923(cp.field_9181 + 1, cp.field_9180 + 1))) {
                ++neigh;
            }
            if (neigh < 3) continue;
            ok.put(cp, e.getValue());
        }
        if (!this.amethystAutoAdjust.ax()) {
            return ok.keySet();
        }
        HashSet<class_1923> seen = new HashSet<class_1923>(ok.size() * 2);
        HashSet<class_1923> out = new HashSet<class_1923>(ok.size());
        ArrayDeque<class_1923> q = new ArrayDeque<class_1923>(16);
        for (class_1923 start : ok.keySet()) {
            if (!seen.add(start)) continue;
            ArrayList<class_1923> comp = new ArrayList<class_1923>(8);
            q.clear();
            q.add(start);
            while (!q.isEmpty()) {
                class_1923 c = (class_1923)q.poll();
                comp.add(c);
                class_1923 n = new class_1923(c.field_9181 + 1, c.field_9180);
                if (ok.containsKey(n) && seen.add(n)) {
                    q.add(n);
                }
                if (ok.containsKey(n = new class_1923(c.field_9181 - 1, c.field_9180)) && seen.add(n)) {
                    q.add(n);
                }
                if (ok.containsKey(n = new class_1923(c.field_9181, c.field_9180 + 1)) && seen.add(n)) {
                    q.add(n);
                }
                if (!ok.containsKey(n = new class_1923(c.field_9181, c.field_9180 - 1)) || !seen.add(n)) continue;
                q.add(n);
            }
            int best = Integer.MIN_VALUE;
            for (class_1923 c : comp) {
                best = Math.max(best, (Integer)ok.get(c));
            }
            for (class_1923 c : comp) {
                if ((Integer)ok.get(c) != best) continue;
                out.add(c);
            }
        }
        return out;
    }

    private Set<class_1923> amethystVisible() {
        return this.amethystVisibleCached();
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

    private void handleRtpTick() {
        List<String> cmds = this.getActiveRtpCommands();
        if (!this.isRtpRunning || cmds.isEmpty()) {
            return;
        }
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        int delayTicks = Math.max(1, (int)Math.ceil((double)((int)this.rtpDelayMs.ati()) / 50.0));
        if (this.rtpTimerTicks <= 0) {
            if (this.rtpIndex >= cmds.size()) {
                this.rtpIndex = 0;
            }
            String cmd = cmds.get(this.rtpIndex);
            try {
                this.mc.field_1724.field_3944.method_45730(cmd.substring(1));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.rtpIndex = (this.rtpIndex + 1) % cmds.size();
            this.rtpTimerTicks = delayTicks;
        } else {
            --this.rtpTimerTicks;
        }
    }

    private void maybeStopRtp(boolean stopSetting, String source) {
        if (stopSetting && this.isRtpRunning) {
            this.isRtpRunning = false;
            this.info("(FullChunkFinder) " + source + " detected! Pausing RTP.");
            if (this.verbose.ax()) {
                this.info((class_2561)class_2561.method_43470((String)("[verbose RTP] stopped by " + source)));
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        Set<class_1923> vis;
        Map<class_1923, Signal> cur;
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        double yCarpet = 63.0;
        double yTop = 63.1;
        class_1923 pc = this.mc.field_1724.method_31476();
        if (this.larpEnable.ax()) {
            Set<class_1923> vis2 = this.larpVisibleCached();
            if (!vis2.isEmpty()) {
                for (class_1923 class_19232 : vis2) {
                    if (Math.max(Math.abs(class_19232.field_9181 - pc.field_9181), Math.abs(class_19232.field_9180 - pc.field_9180)) > 32) continue;
                    double x1 = class_19232.method_8326();
                    double z1 = class_19232.method_8328();
                    double x2 = x1 + 16.0;
                    double z2 = z1 + 16.0;
                    var1.xhi.vqo(x1, yCarpet, z1, x2, yTop, z2, LARP_FILL, LARP_FILL, EspStyle.kg, 0);
                    var1.xhi.vqo(x1, yCarpet, z1, x2, yTop, z2, LARP_EDGE, LARP_EDGE, EspStyle.fqw, 0);
                    var1.xhi.vqo(x1 + 0.12, yCarpet, z1 + 0.12, x2 - 0.12, yTop, z2 - 0.12, LARP_OUTLINE, LARP_OUTLINE, EspStyle.fqw, 0);
                }
            }
            if (!this.larpRotatedPositions.isEmpty()) {
                this.larpRotatedPositions.removeIf(p -> !this.mc.field_1687.method_8393(p.method_10263() >> 4, p.method_10260() >> 4));
                KryptonColor c = new KryptonColor(0, 255, 255, 80);
                for (class_2338 p2 : this.larpRotatedPositions) {
                    if (p2.method_40081(this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321()) > 16384.0) continue;
                    var1.xhi.vqo(p2.method_10263(), p2.method_10264(), p2.method_10260(), p2.method_10263() + 1, p2.method_10264() + 1, p2.method_10260() + 1, c, c, EspStyle.kg, 0);
                }
            }
        }
        if (this.shurraEnable.ax()) {
            double z1;
            double x1;
            long now = System.currentTimeMillis();
            long l = (long)((int)this.shurraBeaconDuration.ati()) * 1000L;
            KryptonColor mainC = this.shurraBeaconColor.hh();
            KryptonColor fillMain = new KryptonColor(mainC.kfl, mainC.smq, mainC.gx, Math.min(mainC.qg, 80));
            EspStyle shurraMode = (EspStyle)this.shurraShape.ew();
            for (Map.Entry<class_1923, Long> e : new ArrayList<Map.Entry<class_1923, Long>>(this.shurraActiveBeacons.entrySet())) {
                class_1923 cp = e.getKey();
                long age = now - e.getValue();
                if (age > l) {
                    this.shurraActiveBeacons.remove(cp);
                    this.shurraAnnounced.remove(cp);
                    continue;
                }
                if (Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 24 || !this.passesGriefFilter(cp)) continue;
                x1 = cp.method_8326();
                z1 = cp.method_8328();
                var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, fillMain, mainC, shurraMode, 0);
            }
            KryptonColor subC = this.shurraSubYColor.hh();
            KryptonColor fillSub = new KryptonColor(subC.kfl, subC.smq, subC.gx, Math.min(subC.qg, 90));
            for (Map.Entry<class_1923, Long> e : new ArrayList<Map.Entry<class_1923, Long>>(this.shurraSubYBeacons.entrySet())) {
                class_1923 cp = e.getKey();
                if (now - e.getValue() > l) {
                    this.shurraSubYBeacons.remove(cp);
                    continue;
                }
                if (Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 24 || !this.passesGriefFilter(cp)) continue;
                x1 = cp.method_8326();
                z1 = cp.method_8328();
                var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, fillSub, subC, shurraMode, 0);
            }
            if (this.mc.field_1724.field_6012 % 20 == 0) {
                this.shurraSubYActivityTicks.entrySet().removeIf(entry -> now - (Long)entry.getValue() > expiry);
            }
        }
        if (this.holeEnable.ax()) {
            KryptonColor s1 = this.hole1x1Side.hh();
            KryptonColor l1 = this.hole1x1Line.hh();
            KryptonColor kryptonColor = this.hole3x3Side.hh();
            KryptonColor l3 = this.hole3x3Line.hh();
            EspStyle hm = (EspStyle)this.holeShape.ew();
            for (class_238 b : this.holeSet1x1) {
                if (Math.abs((int)Math.floor(b.field_1323) >> 4 - pc.field_9181) > 12 || Math.abs((int)Math.floor(b.field_1321) >> 4 - pc.field_9180) > 12) continue;
                var1.xhi.vqo(b.field_1323, b.field_1322, b.field_1321, b.field_1320, b.field_1325, b.field_1324, s1, l1, hm, 0);
            }
            for (class_238 b : this.holeSet3x1) {
                if (Math.abs((int)Math.floor(b.field_1323) >> 4 - pc.field_9181) > 12 || Math.abs((int)Math.floor(b.field_1321) >> 4 - pc.field_9180) > 12) continue;
                var1.xhi.vqo(b.field_1323, b.field_1322, b.field_1321, b.field_1320, b.field_1325, b.field_1324, kryptonColor, l3, hm, 0);
            }
            for (class_238 b : this.holeSet3x3) {
                if (Math.abs((int)Math.floor(b.field_1323) >> 4 - pc.field_9181) > 12 || Math.abs((int)Math.floor(b.field_1321) >> 4 - pc.field_9180) > 12) continue;
                var1.xhi.vqo(b.field_1323, b.field_1322, b.field_1321, b.field_1320, b.field_1325, b.field_1324, kryptonColor, l3, hm, 0);
            }
        }
        if (this.semiEnable.ax() && this.semiRender.ax()) {
            KryptonColor sSide = this.semiSideColor.hh();
            KryptonColor sLine = this.semiLineColor.hh();
            for (class_1923 cp : this.semiFlaggedChunks) {
                if (!this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180) || Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 24 || !this.passesGriefFilter(cp)) continue;
                double x1 = cp.method_8326();
                double z1 = cp.method_8328();
                var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, sSide, sLine, EspStyle.mko, 0);
            }
            if (this.semiRenderGreen.ax()) {
                KryptonColor kryptonColor = new KryptonColor(0, 255, 0, 40);
                KryptonColor line = new KryptonColor(0, 255, 0, 255);
                for (class_1923 cp : this.semiChunksJustSent) {
                    if (this.semiFlaggedChunks.contains(cp) || Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 24 || !this.passesGriefFilter(cp)) continue;
                    double x1 = cp.method_8326();
                    double z1 = cp.method_8328();
                    var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, kryptonColor, line, EspStyle.mko, 0);
                }
            }
            KryptonColor kryptonColor = new KryptonColor(sSide.kfl, sSide.smq, sSide.gx, 40);
            KryptonColor rsLine = new KryptonColor(sLine.kfl, sLine.smq, sLine.gx, 255);
            for (class_2338 bp2 : this.semiRenderPos) {
                if (bp2.method_40081(this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321()) > 9216.0) continue;
                var1.xhi.vqo(bp2.method_10263(), bp2.method_10264(), bp2.method_10260(), bp2.method_10263() + 1, bp2.method_10264() + 1, bp2.method_10260() + 1, kryptonColor, rsLine, EspStyle.mko, 0);
            }
        }
        if (this.signalEnable.ax() && !(cur = this.signalSignals).isEmpty()) {
            HashMap<class_1923, Integer> entityCounts;
            int worldBottom = this.mc.field_1687.method_31607();
            int n = worldBottom + this.mc.field_1687.method_31605();
            boolean doHigh = this.signalHighEntity.ax() && this.mc.field_1724.field_6012 % 10 == 0;
            HashMap<class_1923, Integer> hashMap = entityCounts = doHigh ? new HashMap<class_1923, Integer>() : null;
            if (doHigh) {
                for (class_1297 e : this.mc.field_1687.method_18112()) {
                    class_1923 ecp = new class_1923(e.method_24515());
                    entityCounts.merge(ecp, 1, Integer::sum);
                }
            }
            EspStyle mode = (EspStyle)this.signalShape.ew();
            KryptonColor side = this.signalSide.hh();
            KryptonColor line = this.signalLine.hh();
            for (Signal s : cur.values()) {
                if (Math.max(Math.abs(s.pos.field_9181 - pc.field_9181), Math.abs(s.pos.field_9180 - pc.field_9180)) > (int)this.signalScanRadius.ati() + 2) continue;
                double x1 = s.pos.field_9181 << 4;
                double z1 = s.pos.field_9180 << 4;
                double y1 = this.signalFullHeight.ax() ? (double)worldBottom : (double)((float)s.minY - this.signalYPadding.ati());
                double y2 = this.signalFullHeight.ax() ? (double)n : (double)((float)(s.maxY + 1) + this.signalYPadding.ati());
                var1.xhi.vqo(x1, y1, z1, x1 + 16.0, y2, z1 + 16.0, side, line, mode, 0);
            }
            if (this.signalHighEntity.ax() && entityCounts != null) {
                int n2 = (int)this.signalHighRadius.ati();
                HashSet<class_1923> uniq = new HashSet<class_1923>();
                for (Signal s : cur.values()) {
                    if (Math.max(Math.abs(s.pos.field_9181 - pc.field_9181), Math.abs(s.pos.field_9180 - pc.field_9180)) > 32) continue;
                    class_1923 best = null;
                    int max = -1;
                    for (int dx = -n2; dx <= n2; ++dx) {
                        for (int dz = -n2; dz <= n2; ++dz) {
                            class_1923 p3 = new class_1923(s.pos.field_9181 + dx, s.pos.field_9180 + dz);
                            int c = entityCounts.getOrDefault(p3, 0);
                            if (c <= max) continue;
                            max = c;
                            best = p3;
                        }
                    }
                    if (best == null) continue;
                    uniq.add(best);
                }
                double ey = this.signalHighY.ati();
                KryptonColor he = this.signalHighColor.hh();
                for (class_1923 cp : uniq) {
                    var1.xhi.vqo(cp.field_9181 << 4, ey, cp.field_9180 << 4, (cp.field_9181 << 4) + 16, ey + 0.1, (cp.field_9180 << 4) + 16, he, he, EspStyle.mko, 0);
                }
            }
        }
        if (this.activityEnable.ax() && !this.activityFlagged.isEmpty()) {
            int alphaLine = Math.max(20, Math.min(255, (int)this.activityOpacity.ati()));
            int alphaFill = Math.max(8, Math.min(255, (int)this.activityOpacity.ati() / 3));
            KryptonColor kryptonColor = this.activitySide.hh();
            KryptonColor baseLine = this.activityLine.hh();
            KryptonColor fill = new KryptonColor(kryptonColor.kfl, kryptonColor.smq, kryptonColor.gx, alphaFill);
            KryptonColor lcol = new KryptonColor(baseLine.kfl, baseLine.smq, baseLine.gx, alphaLine);
            for (class_1923 cp : this.activityFlagged) {
                if (!this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180) || Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > (int)this.activityRenderDistance.ati()) continue;
                double x1 = cp.method_8326();
                double z1 = cp.method_8328();
                var1.xhi.vqo(x1, 64.0, z1, x1 + 16.0, 65.0, z1 + 16.0, fill, lcol, EspStyle.mko, 0);
            }
        }
        if (this.amethystEnable.ax() && !(vis = this.amethystVisibleCached()).isEmpty()) {
            KryptonColor side = this.amethystSide.hh();
            KryptonColor kryptonColor = this.amethystLine.hh();
            for (class_1923 cp : vis) {
                if (Math.max(Math.abs(cp.field_9181 - pc.field_9181), Math.abs(cp.field_9180 - pc.field_9180)) > 32) continue;
                double x1 = cp.method_8326();
                double z1 = cp.method_8328();
                var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, side, side, EspStyle.kg, 0);
                var1.xhi.vqo(x1, yCarpet, z1, x1 + 16.0, yTop, z1 + 16.0, kryptonColor, kryptonColor, EspStyle.fqw, 0);
            }
        }
    }

    @EventHandler
    public void nk(HudRenderEvent var1) {
        HashMap<Integer, List> byHeat;
        class_1923 c;
        ArrayDeque<class_1923> q;
        ArrayList<class_1923> comp;
        HashSet<class_1923> seen;
        Set<class_1923> vis;
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (this.larpEnable.ax() && this.larpNumbers.ax() && !(vis = this.larpVisibleCached()).isEmpty()) {
            seen = new HashSet<class_1923>();
            for (class_1923 start : vis) {
                class_1923[] ns;
                if (seen.contains(start)) continue;
                comp = new ArrayList<class_1923>();
                q = new ArrayDeque<class_1923>();
                q.add(start);
                seen.add(start);
                while (!q.isEmpty()) {
                    c = (class_1923)q.poll();
                    comp.add(c);
                    for (class_1923 n : ns = new class_1923[]{new class_1923(c.field_9181 + 1, c.field_9180), new class_1923(c.field_9181 - 1, c.field_9180), new class_1923(c.field_9181, c.field_9180 + 1), new class_1923(c.field_9181, c.field_9180 - 1)}) {
                        if (!vis.contains(n) || !seen.add(n)) continue;
                        q.add(n);
                    }
                }
                byHeat = new HashMap<Integer, List>();
                ns = comp.iterator();
                while (ns.hasNext()) {
                    class_1923 cp = (class_1923)ns.next();
                    byHeat.computeIfAbsent(this.larpHeat.getOrDefault(cp, 0), k -> new ArrayList()).add(cp);
                }
                if (byHeat.size() == 1) {
                    int heat = (Integer)byHeat.keySet().iterator().next();
                    double[] centroid = FullChunkFinder.centroid(comp);
                    Object label = String.valueOf(heat);
                    if (this.griefShow.ax()) {
                        class_1923 n;
                        int grief = 0;
                        n = comp.iterator();
                        while (n.hasNext()) {
                            class_1923 cp = (class_1923)n.next();
                            grief = Math.max(grief, this.griefPercentForChunk(cp));
                        }
                        if (grief > 0) {
                            label = (String)label + " \u00a77" + grief + "% grief";
                        }
                    }
                    this.drawLabel(var1, centroid[0], 64.5, centroid[1], (String)label, 0xFFFFFF);
                    continue;
                }
                for (Map.Entry e : byHeat.entrySet()) {
                    double[] centroid = FullChunkFinder.centroid((List)e.getValue());
                    Object label = String.valueOf(e.getKey());
                    if (this.griefShow.ax()) {
                        int grief = 0;
                        for (class_1923 cp : (List)e.getValue()) {
                            grief = Math.max(grief, this.griefPercentForChunk(cp));
                        }
                        if (grief > 0) {
                            label = (String)label + " \u00a77" + grief + "%";
                        }
                    }
                    this.drawLabel(var1, centroid[0], 64.5, centroid[1], (String)label, 0xFFFFFF);
                }
            }
        }
        if (this.amethystEnable.ax() && this.amethystNumbers.ax() && !(vis = this.amethystVisibleCached()).isEmpty()) {
            seen = new HashSet();
            for (class_1923 start : vis) {
                if (seen.contains(start)) continue;
                comp = new ArrayList();
                q = new ArrayDeque();
                q.add(start);
                seen.add(start);
                while (!q.isEmpty()) {
                    class_1923[] ns;
                    c = (class_1923)q.poll();
                    comp.add(c);
                    for (class_1923 n : ns = new class_1923[]{new class_1923(c.field_9181 + 1, c.field_9180), new class_1923(c.field_9181 - 1, c.field_9180), new class_1923(c.field_9181, c.field_9180 + 1), new class_1923(c.field_9181, c.field_9180 - 1)}) {
                        if (!vis.contains(n) || !seen.add(n)) continue;
                        q.add(n);
                    }
                }
                byHeat = new HashMap();
                for (class_1923 cp : comp) {
                    byHeat.computeIfAbsent(this.amethystHeat.getOrDefault(cp, 0), k -> new ArrayList()).add(cp);
                }
                int pink = 16755390;
                if (byHeat.size() == 1) {
                    int heat = (Integer)byHeat.keySet().iterator().next();
                    double[] centroid = FullChunkFinder.centroid(comp);
                    Object label = String.valueOf(heat);
                    if (this.griefShow.ax()) {
                        int grief = 0;
                        for (class_1923 cp : comp) {
                            grief = Math.max(grief, this.griefPercentForChunk(cp));
                        }
                        if (grief > 0) {
                            label = (String)label + " \u00a77" + grief + "%";
                        }
                    }
                    this.drawLabel(var1, centroid[0], 64.5, centroid[1], (String)label, pink);
                    continue;
                }
                for (Map.Entry e : byHeat.entrySet()) {
                    double[] centroid = FullChunkFinder.centroid((List)e.getValue());
                    Object label = String.valueOf(e.getKey());
                    if (this.griefShow.ax()) {
                        int grief = 0;
                        for (class_1923 cp : (List)e.getValue()) {
                            grief = Math.max(grief, this.griefPercentForChunk(cp));
                        }
                        if (grief > 0) {
                            label = (String)label + " \u00a77" + grief + "%";
                        }
                    }
                    this.drawLabel(var1, centroid[0], 64.5, centroid[1], (String)label, pink);
                }
            }
        }
        if (this.shurraEnable.ax() && this.griefShow.ax() && !this.shurraActiveBeacons.isEmpty()) {
            vis = new HashSet<class_1923>(this.shurraActiveBeacons.keySet());
            HashSet<class_1923> seen2 = new HashSet<class_1923>();
            for (class_1923 start : vis) {
                if (seen2.contains(start)) continue;
                comp = new ArrayList();
                q = new ArrayDeque();
                q.add(start);
                seen2.add(start);
                while (!q.isEmpty()) {
                    class_1923[] ns;
                    c = (class_1923)q.poll();
                    comp.add(c);
                    for (class_1923 n : ns = new class_1923[]{new class_1923(c.field_9181 + 1, c.field_9180), new class_1923(c.field_9181 - 1, c.field_9180), new class_1923(c.field_9181, c.field_9180 + 1), new class_1923(c.field_9181, c.field_9180 - 1)}) {
                        if (!vis.contains(n) || !seen2.add(n)) continue;
                        q.add(n);
                    }
                }
                double[] centroid = FullChunkFinder.centroid(comp);
                int grief = 0;
                for (class_1923 cp : comp) {
                    grief = Math.max(grief, this.griefPercentForChunk(cp));
                }
                if (grief <= 0) continue;
                this.drawLabel(var1, centroid[0], 64.5, centroid[1], grief + "% grief", 0xFFFFFF);
            }
        }
    }

    private static double[] centroid(List<class_1923> comp) {
        double avgX = 0.0;
        double avgZ = 0.0;
        for (class_1923 cp : comp) {
            avgX += (double)(cp.method_8326() + 8);
            avgZ += (double)(cp.method_8328() + 8);
        }
        return new double[]{avgX /= (double)comp.size(), avgZ /= (double)comp.size()};
    }

    private void drawLabel(HudRenderEvent event, double x, double y, double z2, String label, int color) {
        try {
            Vector3f sp = RenderState.myky(x, y, z2);
            if (sp == null) {
                return;
            }
            class_332 ctx = event.sqx;
            float scale = 2.0f;
            int w = this.mc.field_1772.method_1727(label);
            Matrix3x2fStack matrices = ctx.method_51448();
            matrices.pushMatrix();
            matrices.translate(sp.x, sp.y);
            matrices.scale(scale, scale);
            matrices.translate(-sp.x, -sp.y);
            ctx.method_51433(this.mc.field_1772, label, (int)(sp.x - (float)w * scale / 2.0f), (int)(sp.y - 4.0f * scale), color, true);
            matrices.popMatrix();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void submitLarpScan(class_2818 chunk) {
        if (!this.larpEnable.ax()) {
            return;
        }
        if (this.larpScanner == null || this.larpScanner.isShutdown() || chunk == null) {
            return;
        }
        class_1923 pos = chunk.method_12004();
        this.larpScanner.submit(() -> {
            try {
                if (this.mc.field_1687 == null) {
                    return;
                }
                this.updateLarpChunk(pos, chunk);
                this.larpScannedChunks.add(pos);
                this.checkLarpAnnounce();
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
        });
    }

    private void updateLarpChunk(class_1923 pos, class_2818 chunk) {
        int dx;
        int dz;
        int dx2;
        int distance = (int)this.larpSpreadRadius.ati();
        int prevScore = this.larpChunkScore.getOrDefault(pos, 0);
        boolean prevUngrown = Boolean.TRUE.equals(this.larpChunkUngrown.get(pos));
        Set<class_2338> prevRotated = this.larpChunkRotated.remove(pos);
        if (prevScore > 0) {
            for (dx2 = -distance; dx2 <= distance; ++dx2) {
                for (dz = -distance; dz <= distance; ++dz) {
                    class_1923 k = new class_1923(pos.field_9181 + dx2, pos.field_9180 + dz);
                    this.larpHeat.compute(k, (kk, v) -> {
                        int left = (v == null ? 0 : v) - prevScore;
                        return left <= 0 ? null : Integer.valueOf(left);
                    });
                }
            }
        }
        if (prevUngrown) {
            for (dx2 = -distance; dx2 <= distance; ++dx2) {
                for (dz = -distance; dz <= distance; ++dz) {
                    this.removeLarpVeto(new class_1923(pos.field_9181 + dx2, pos.field_9180 + dz));
                }
            }
        }
        if (prevRotated != null && !prevRotated.isEmpty()) {
            this.larpRotatedPositions.removeAll(prevRotated);
        }
        LarpScore score = this.scoreLarpChunk(pos, chunk);
        this.larpChunkScore.put(pos, score.selfHeat);
        this.larpChunkUngrown.put(pos, score.hasUngrown);
        if (score.hasUngrown) {
            for (dx = -distance; dx <= distance; ++dx) {
                for (int dz2 = -distance; dz2 <= distance; ++dz2) {
                    this.addLarpVeto(new class_1923(pos.field_9181 + dx, pos.field_9180 + dz2));
                }
            }
        }
        if (score.selfHeat > 0) {
            for (dx = -distance; dx <= distance; ++dx) {
                for (int dz3 = -distance; dz3 <= distance; ++dz3) {
                    this.larpHeat.merge(new class_1923(pos.field_9181 + dx, pos.field_9180 + dz3), score.selfHeat, Integer::sum);
                }
            }
        }
        if (!score.rotated.isEmpty()) {
            this.larpChunkRotated.put(pos, score.rotated);
            this.larpRotatedPositions.addAll(score.rotated);
        }
    }

    private void addLarpVeto(class_1923 p) {
        this.larpVetoes.merge(p, 1, Integer::sum);
    }

    private void removeLarpVeto(class_1923 p) {
        this.larpVetoes.compute(p, (k, v) -> {
            if (v == null) {
                return null;
            }
            int left = v - 1;
            return left <= 0 ? null : Integer.valueOf(left);
        });
    }

    private boolean isLarpVetoed(class_1923 p) {
        return this.larpVetoes.containsKey(p);
    }

    private LarpScore scoreLarpChunk(class_1923 pos, class_2818 chunk) {
        class_2826[] sections = chunk.method_12006();
        int bottom = chunk.method_32891();
        int sx = pos.method_8326();
        int sz = pos.method_8328();
        int grownA = 0;
        int ungrownA = 0;
        int grownB = 0;
        int ungrownB = 0;
        boolean donut = this.larpAmethyst.ax() && this.isDonutFolia();
        boolean anyBud = false;
        boolean anyCluster = false;
        ConcurrentHashMap.KeySetView rotated = ConcurrentHashMap.newKeySet();
        for (int i = 0; i < sections.length; ++i) {
            class_2826 sec = sections[i];
            if (sec == null || sec.method_38292()) continue;
            int secY = bottom + i << 4;
            if (donut) {
                if (!anyBud) {
                    try {
                        if (sec.method_19523(s -> {
                            class_2248 b = s.method_26204();
                            return b == class_2246.field_27164 || b == class_2246.field_27163 || b == class_2246.field_27162;
                        })) {
                            anyBud = true;
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                if (!anyCluster) {
                    try {
                        if (sec.method_19523(s -> s.method_27852(class_2246.field_27161))) {
                            anyCluster = true;
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
            }
            for (int lx = 0; lx < 16; ++lx) {
                for (int ly = 0; ly < 16; ++ly) {
                    for (int lz = 0; lz < 16; ++lz) {
                        class_2680 st;
                        try {
                            st = sec.method_12254(lx, ly, lz);
                        }
                        catch (Throwable ignored) {
                            continue;
                        }
                        int x = sx + lx;
                        int y = secY + ly;
                        int z2 = sz + lz;
                        if (this.larpAmethyst.ax() && !donut) {
                            if (st.method_27852(class_2246.field_27161)) {
                                ++grownA;
                            } else if ((st.method_27852(class_2246.field_27164) || st.method_27852(class_2246.field_27163) || st.method_27852(class_2246.field_27162)) && st.method_28498((class_2769)class_2741.field_12525)) {
                                class_2350 f = (class_2350)st.method_11654((class_2769)class_2741.field_12525);
                                class_2338 behind = new class_2338(x, y, z2).method_10093(f.method_10153());
                                try {
                                    if (this.mc.field_1687.method_8320(behind).method_27852(class_2246.field_27160)) {
                                        ++ungrownA;
                                    } else {
                                        ++grownA;
                                    }
                                }
                                catch (Throwable ignored) {
                                    ++grownA;
                                }
                            }
                        }
                        if (this.larpBeeNest.ax() && st.method_27852(class_2246.field_20421) && st.method_28498((class_2769)class_2741.field_20432)) {
                            try {
                                if ((Integer)st.method_11654((class_2769)class_2741.field_20432) == 5) {
                                    ++grownB;
                                } else {
                                    ++ungrownB;
                                }
                            }
                            catch (Throwable f) {
                                // empty catch block
                            }
                        }
                        if (!this.larpRotatedDeepslate.ax() || !st.method_27852(class_2246.field_28888) || !st.method_28498((class_2769)class_2741.field_12496)) continue;
                        try {
                            if (st.method_11654((class_2769)class_2741.field_12496) == class_2350.class_2351.field_11052 || y < 0 || y > 60) continue;
                            class_2338 self = new class_2338(x, y, z2);
                            boolean buried = true;
                            for (class_2350 d : class_2350.values()) {
                                if (!this.mc.field_1687.method_8320(self.method_10093(d)).method_26215()) continue;
                                buried = false;
                                break;
                            }
                            if (!buried) continue;
                            rotated.add(self);
                            continue;
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                    }
                }
            }
        }
        if (donut) {
            if (anyBud) {
                ++ungrownA;
            } else if (anyCluster) {
                ++grownA;
            }
        }
        int ungrown = (this.larpAmethyst.ax() ? ungrownA : 0) + (this.larpBeeNest.ax() ? ungrownB : 0);
        int grown = (this.larpAmethyst.ax() ? grownA : 0) + (this.larpBeeNest.ax() ? grownB : 0);
        return new LarpScore(grown, ungrown > 0, rotated);
    }

    private Set<class_1923> larpVisibleCached() {
        long frame;
        long l = frame = this.mc.field_1687 == null ? -1L : this.mc.field_1687.method_75260();
        if (this.cachedLarpFrame == frame && !this.cachedLarpVisible.isEmpty()) {
            return this.cachedLarpVisible;
        }
        if (frame - this.larpComputeCooldown < 5L && !this.cachedLarpVisible.isEmpty()) {
            return this.cachedLarpVisible;
        }
        this.larpComputeCooldown = frame;
        this.cachedLarpVisible = this.larpVisibleCompute();
        this.cachedLarpFrame = frame;
        return this.cachedLarpVisible;
    }

    private Set<class_1923> larpVisibleCompute() {
        if (this.mc.field_1687 == null) {
            return Set.of();
        }
        int min = (int)this.larpSensitivity.ati();
        boolean filter = this.griefFilterEnable.ax() && (int)this.griefMinRequired.ati() > 0;
        HashMap<class_1923, Integer> ok = new HashMap<class_1923, Integer>(Math.min(this.larpHeat.size(), 256));
        for (Map.Entry<class_1923, Integer> e : this.larpHeat.entrySet()) {
            class_1923 cp = e.getKey();
            if (e.getValue() < min || this.isLarpVetoed(cp) || !this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180) || filter && !this.passesGriefFilter(cp)) continue;
            int scannedNeigh = 0;
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 - 1, cp.field_9180 - 1))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181, cp.field_9180 - 1))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 + 1, cp.field_9180 - 1))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 - 1, cp.field_9180))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 + 1, cp.field_9180))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 - 1, cp.field_9180 + 1))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181, cp.field_9180 + 1))) {
                ++scannedNeigh;
            }
            if (this.larpScannedChunks.contains(new class_1923(cp.field_9181 + 1, cp.field_9180 + 1))) {
                ++scannedNeigh;
            }
            if (scannedNeigh < 3) continue;
            ok.put(cp, e.getValue());
        }
        if (!this.larpAutoAdjust.ax()) {
            return ok.keySet();
        }
        HashSet<class_1923> seen = new HashSet<class_1923>(ok.size() * 2);
        HashSet<class_1923> out = new HashSet<class_1923>(ok.size());
        ArrayDeque<class_1923> q = new ArrayDeque<class_1923>(16);
        for (class_1923 start : ok.keySet()) {
            if (!seen.add(start)) continue;
            ArrayList<class_1923> comp = new ArrayList<class_1923>(8);
            q.clear();
            q.add(start);
            while (!q.isEmpty()) {
                class_1923 c = (class_1923)q.poll();
                comp.add(c);
                class_1923 n = new class_1923(c.field_9181 + 1, c.field_9180);
                if (ok.containsKey(n) && seen.add(n)) {
                    q.add(n);
                }
                if (ok.containsKey(n = new class_1923(c.field_9181 - 1, c.field_9180)) && seen.add(n)) {
                    q.add(n);
                }
                if (ok.containsKey(n = new class_1923(c.field_9181, c.field_9180 + 1)) && seen.add(n)) {
                    q.add(n);
                }
                if (!ok.containsKey(n = new class_1923(c.field_9181, c.field_9180 - 1)) || !seen.add(n)) continue;
                q.add(n);
            }
            int best = Integer.MIN_VALUE;
            for (class_1923 c : comp) {
                best = Math.max(best, (Integer)ok.get(c));
            }
            for (class_1923 c : comp) {
                if ((Integer)ok.get(c) != best) continue;
                out.add(c);
            }
        }
        return out;
    }

    private void checkLarpAnnounce() {
        if (!this.larpEnable.ax()) {
            return;
        }
        Set<class_1923> vis = this.larpVisible();
        if (vis == null) {
            return;
        }
        for (class_1923 cp : vis) {
            if (this.larpAnnounced.contains(cp)) continue;
            this.larpAnnounced.add(cp);
            String base = "LarpSus chunk " + cp.field_9181 + "," + cp.field_9180 + " heat=" + String.valueOf(this.larpHeat.getOrDefault(cp, 0));
            if (this.verbose.ax()) {
                base = base + " | veto=" + this.isLarpVetoed(cp) + " rotated=" + this.larpChunkRotated.getOrDefault(cp, Set.of()).size() + " scannedNeigh ok";
            }
            if (this.larpChat.ax()) {
                this.info((class_2561)class_2561.method_43470((String)base));
            }
            if (this.larpToast.ax()) {
                this.toast("LarpSus Found", cp.field_9181 + "," + cp.field_9180, class_124.field_1068);
            }
            if (this.larpToast.ax() && this.verbose.ax()) {
                this.info((class_2561)class_2561.method_43470((String)("[verbose] " + base)));
            }
            this.maybeStopRtp(this.larpStopRtp.ax(), "LarpSus");
        }
    }

    private Set<class_1923> larpVisible() {
        return this.larpVisibleCached();
    }

    private boolean isDonutFolia() {
        if (this.mc.method_1562() == null) {
            return false;
        }
        try {
            String brand = this.mc.method_1562().method_52790();
            return brand != null && brand.contains("DonutFolia");
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private int computeExclusion(Set<class_1923> vis, class_1923 cp) {
        int ex = 0;
        if (vis.contains(new class_1923(cp.field_9181, cp.field_9180 - 1))) {
            ex |= 8;
        }
        if (vis.contains(new class_1923(cp.field_9181, cp.field_9180 + 1))) {
            ex |= 0x10;
        }
        if (vis.contains(new class_1923(cp.field_9181 - 1, cp.field_9180))) {
            ex |= 0x20;
        }
        if (vis.contains(new class_1923(cp.field_9181 + 1, cp.field_9180))) {
            ex |= 0x40;
        }
        return ex;
    }

    private int griefPercentForChunk(class_1923 cp) {
        return this.getCachedGrief(cp);
    }

    public static enum ActivityBoxStyle implements KryptonEnum
    {
        Default,
        Tile;


        public String toString() {
            return this.name();
        }
    }

    private static final class DetectedParticle {
        private final class_2675 packet;

        DetectedParticle(class_2675 packet) {
            this.packet = packet;
        }

        class_2675 packet() {
            return this.packet;
        }
    }

    private static final class TChunk {
        int x;
        int z;
        boolean marked;

        TChunk(int x, int z2) {
            this.x = x;
            this.z = z2;
            this.marked = true;
        }

        long getKey() {
            return class_1923.method_8331((int)this.x, (int)this.z);
        }
    }

    private static final class BlockChange {
        int worldX;
        int worldY;
        int worldZ;
        int newState;
        int oldState;

        BlockChange(int wx, int wy, int wz, int ns, int os) {
            this.worldX = wx;
            this.worldY = wy;
            this.worldZ = wz;
            this.newState = ns;
            this.oldState = os;
        }
    }

    private static final class Signal {
        final class_1923 pos;
        final int minY;
        final int maxY;
        final int chunkDistance;
        final Map<class_2248, Integer> blockCounts;

        Signal(class_1923 p, int mn, int mx, int d, Map<class_2248, Integer> c) {
            this.pos = p;
            this.minY = mn;
            this.maxY = mx;
            this.chunkDistance = d;
            this.blockCounts = c;
        }
    }

    private static final class LarpScore {
        final int selfHeat;
        final boolean hasUngrown;
        final Set<class_2338> rotated;

        LarpScore(int h, boolean u, Set<class_2338> r) {
            this.selfHeat = h;
            this.hasUngrown = u;
            this.rotated = r;
        }
    }
}

