package dev.opengrim.modules.utility;

import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import dev.opengrim.event.Subscribe;
import dev.opengrim.event.impl.DisconnectEvent;
import dev.opengrim.event.impl.PacketReceiveEvent;
import dev.opengrim.event.impl.WorldRenderEvent;
import dev.opengrim.module.Module;
import dev.opengrim.module.ModuleCategory;
import dev.opengrim.modules.render.ParticleTextures;
import dev.opengrim.settings.BoolSetting;
import dev.opengrim.settings.ColorSetting;
import dev.opengrim.settings.DoubleSetting;
import dev.opengrim.settings.ModeSetting;
import dev.opengrim.settings.RangeSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

/**
 * Ambience (registry sixtwo.dh, module id 123): "Changes the world ambience".
 *
 * <p>1:1 reconstruction of sixtwo.dh. Evidence: constructor
 * {@code payload-decrypted/sixtwo/dh.java:125-449} (settings 128-365,
 * visibility wiring 367-447, gradient stash 448), packet handler
 * {@code aes(gL.tk)} dh.java:649-787, disconnect {@code aep(gM)}
 * dh.java:1161-1165 (wired through {@code DisconnectEvent}, the
 * {@code ClientWorld.disconnect} bridge), pre-motion tick
 * {@code aeq(gH.th)} dh.java:1170 (CFR failure; recovered from
 * {@code javap -c} bytecode - the method the rebuild runs as
 * {@code onPreTick}),
 * world render {@code aer(go.sX)} dh.java:1241-1475, inner classes
 * {@code dh$sy} (gradient stash) / {@code dh$sz} (ambient particle). Decrypted
 * pool: full-dump.jsonl {@code sixtwo.dh} records confirm the " ticks"/" blocks"
 * suffixes ({@code afq}) and the char arrays. Trace 2026-10-17: {@code aeq}
 * ran once (single tour tick), {@code aet} returned 23000 (preset case),
 * {@code aes} ×16 calls, {@code aer} ×1, {@code YO} on disable.
 *
 * <p>Settings (wrappers per the original): Particles {@code cJ mfkLN} false;
 * Particle Type {@code ct jabvB} Triangles ({@code GBNpt}) / Cubes
 * ({@code CqmWf}); Particles Color {@code cG GGEeK} = theme accent
 * {@code rD.dlM().bjG().bis()} = {@code mG.yHyOB} (151,71,255) of the default
 * theme (ig.java:238); Change Time {@code cJ yFtsJ} true; Time Mode
 * {@code ct qpOXm} Presets ({@code BoBPt}) / Custom ({@code aZAwH}); Time
 * {@code ct JQMui} Dawn/Morning/Day/Evening/Sunset/Night/Real Time; Time Value
 * {@code cC WEVIb} 100/0-24000/0 " ticks"; Change Weather {@code cJ YdEwv}
 * true; Weather {@code ct pJzyP} Clear/Rain/Thunder/Snow; Fog {@code ct tOEQJ}
 * None/Clear/Override ({@code uxQGU} {@code .SY()} default); Fog Color
 * {@code cG UipTW} = theme accent; Fog Range {@code cA MbiQi}
 * step 1/0-256/default handles 64,128 " blocks" ({@link RangeSetting});
 * Sync With Sky {@code cJ VkfWt} true.
 *
 * <p>Behavior: the packet handler cancels rain/thunder game-state changes into
 * the {@code dh$sy} stash and cancels {@code WorldTimeUpdateS2CPacket} while
 * Change Time holds ({@code aes}, dh.java:649-787); the tick handler
 * (dh.java:1170, javap) removes expired particles
 * ({@code JiVPB.dhj() == 0 && WWClU}), integrates the rest
 * ({@code dh$sz.doB}: pos += vel × 0.04, rot += spin × 0.04, both damped
 * × 0.98), spawns one particle per tick at the player plus
 * (±20, 0..5, ±20) with random rotation/velocity (× 0.04 in the ctor),
 * applies the Weather switch (Clear rain 0; Rain/Snow rain 1 thunder 0;
 * Thunder rain 1 thunder 1), restores the stashed gradients
 * ({@code doz} = rain ≥ 0 || thunder ≥ 1 → {@code doy} + {@code dox}) and
 * applies the time from {@code aet} via {@code ClientWorld.setTime(t, t,
 * false)}.
 *
 * <p>Constants recovered 2026-10-26 through the repaired native decryptor
 * ({@code analysis/tools/decryptor/PoolDump}, label/branch fix + Wine/JDK
 * oracle): the six preset times are 23000/1000/6000/11000/12000/18000 (slots
 * 15705/25151/3125/29143/19360/27458), {@code aeu} adds 18000 before the
 * modulo 24000 (slots 25634/2212/15426), the particle cap is 100 (slot 2577),
 * the spawn interval is 1500–4500 ms (slots 15922/12446), the fade duration
 * is 1000 ms ({@code dh$sz.IWwlL}, inline-DES clinit field read by the probe)
 * and the billboard texture is {@code "glow"} (string slot 3717).
 * {@code aer}'s billboard batch and {@code kH}/{@code kC} box pass are drawn
 * through {@link RenderLayers} with the recovered transforms and alpha curve
 * ({@code 255*fade*0.4} fill/billboard, {@code 205*fade} outline); only the
 * distinct {@code kI}/{@code kN} pipeline states have no framework equivalent.
 * [U] the Fog settings are
 * consumed by the original shell's fog pipeline, which this rebuild does not
 * have; Fog Range is now the exact {@link RangeSetting} two-handle widget
 * (64/128) even though the port has no fog consumer. [U] the original's category constant is
 * {@code gh.nOCvV} (same as the render modules) while this file sits in
 * {@code utility} - see the batch report. [N] {@code ro.diF}-style preset
 * tables do not exist here; no native calls are involved in this class.
 */
public class Ambience extends Module {
	private final BoolSetting particles = register(new BoolSetting("particles", false));
	private final ModeSetting particleType = register(new ModeSetting("particle_type",
			List.of("triangles", "cubes"), "triangles"));
	private final ColorSetting particlesColor = register(new ColorSetting("particles_color", 0xFF9747FF, false));
	private final BoolSetting changeTime = register(new BoolSetting("change_time", true));
	private final ModeSetting timeMode = register(new ModeSetting("time_mode",
			List.of("presets", "custom"), "presets"));
	private final ModeSetting time = register(new ModeSetting("time",
			List.of("dawn", "morning", "day", "evening", "sunset", "night", "real_time"), "dawn"));
	private final DoubleSetting timeValue = register(new DoubleSetting("time_value", 100.0, 0.0, 24000.0, 0.0, " ticks"));
	private final BoolSetting changeWeather = register(new BoolSetting("change_weather", true));
	private final ModeSetting weather = register(new ModeSetting("weather",
			List.of("clear", "rain", "thunder", "snow"), "clear"));
	private final ModeSetting fog = register(new ModeSetting("fog",
			List.of("none", "clear", "override"), "override"));
	private final ColorSetting fogColor = register(new ColorSetting("fog_color", 0xFF9747FF, false));
	private final RangeSetting fogRange = register(new RangeSetting("fog_range", 1.0, 0.0, 256.0, 64.0, 128.0, " blocks"));
	private final BoolSetting syncWithSky = register(new BoolSetting("sync_with_sky", true));

	/** {@code dh$sy.cmcMI} - stashed rain gradient (0.0f initial). */
	private float stashedRain;
	/** {@code dh$sy.eIsxf} - stashed thunder gradient (0.0f initial). */
	private float stashedThunder;
	private final List<Particle> live = new ArrayList<>();

	/** Port of {@code dh$sz}: ambient particle state. */
	private static final class Particle {
		double x;
		double y;
		double z;
		double prevX;
		double prevY;
		double prevZ;
		/** {@code aoOwi}: position delta per tick (argument × 0.04). */
		double vx;
		double vy;
		double vz;
		/** {@code zgdiH}/{@code euQyK}: rotation and its previous value. */
		double rotX;
		double rotY;
		double rotZ;
		double prevRotX;
		double prevRotY;
		double prevRotZ;
		/** {@code FoYEg}: rotation delta per tick (argument × 0.04). */
		double spinX;
		double spinY;
		double spinZ;
		/** {@code uTzzU}: billboard/geometry scale. */
		float scale;
		/** {@code WWClU}: throttle fired, fade-out running. */
		boolean done;
		long nextAt;
		long interval;
		/** {@code JiVPB}: fade stopwatch value (rk.fjEKi). */
		float fade;
		/** {@code JiVPB.gESFz/egDEL/ZwnAr}: rk animation state. */
		private float fadeFrom;
		private float fadeTo;
		private long fadeStart;

		/**
		 * {@code rk#dhc(boolean)} via {@code rk#dhd(float)}: {@code target =
		 * done ? 0 : 1}; a changed target restarts the tween from the current
		 * value over {@code dh$sz.IWwlL} = 1000 ms.
		 */
		void setFadeTarget(boolean flag, long now) {
			float target = flag ? 0.0f : 1.0f;
			if (target != fadeTo) {
				fadeFrom = fade;
				fadeTo = target;
				fadeStart = now;
			}
			if (now - fadeStart >= PARTICLE_FADE_MS) {
				fade = fadeTo;
			} else {
				float t = (float) (now - fadeStart) / (float) PARTICLE_FADE_MS;
				// rj.UPXqT: -(cos(pi*t) - 1) / 2 (ease-in-out sine).
				float eased = (float) (-(Math.cos(Math.PI * t) - 1.0) / 2.0);
				fade = fadeFrom + (fadeTo - fadeFrom) * eased;
			}
		}
	}

	/** Bounding box drawn per particle ({@code dh.UEYnO}, dh.java:448). */
	private static final Box PARTICLE_BOX = new Box(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5);
	/** {@code dh$sz.IWwlL} low 32 bits (rk duration) = 1000 ms. */
	private static final int PARTICLE_FADE_MS = 1000;
	/** Particle cap, recovered site 2577 = 100. */
	private static final int PARTICLE_CAP = 100;
	/** Spawn interval bounds, recovered sites 15922/12446 = 1500/4500 ms. */
	private static final int PARTICLE_INTERVAL_MIN_MS = 1500;
	private static final int PARTICLE_INTERVAL_MAX_MS = 4500;
	/** Billboard texture, recovered string site 3717 = "glow". */
	private static final String PARTICLE_TEXTURE = "glow";

	public Ambience() {
		super("ambience", "Ambience", "Changes the world ambience", ModuleCategory.VISUALS);
	}

	/**
	 * {@code YO()} (dh.java, javap): super teardown, then — when a world is
	 * loaded — {@code dh$sy.doy(world)} (re-apply the stashed gradients),
	 * {@code dh$sy.dox()} (reset the stash) and {@code ZlHFA.clear()}.
	 *
	 * <p>{@code dh$sy.doy} writes each gradient when its stashed value is
	 * {@code >= 0}; the fields default to {@code 0.0f}, so disable always
	 * restores both to the stash (normally 0) — the original's observed
	 * behavior.
	 */
	@Override
	protected void onDisable() {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client.world != null) {
			applyStashedGradients(client.world);
		}
		stashedRain = 0.0f;
		stashedThunder = 0.0f;
		live.clear();
	}

	/**
	 * {@code aep(gM)} (dh.java, javap): on {@code ClientWorld.disconnect}
	 * clear the gradient stash and the particle list — no world restore (the
	 * world is going away).
	 */
	@Subscribe
	public void onDisconnect(DisconnectEvent event) {
		stashedRain = 0.0f;
		stashedThunder = 0.0f;
		live.clear();
	}

	/** {@code dh$sy.doy(World)}: write both gradients when each is {@code >= 0}. */
	private void applyStashedGradients(ClientWorld world) {
		if (stashedRain >= 0.0f) {
			world.setRainGradient(stashedRain);
		}
		if (stashedThunder >= 0.0f) {
			world.setThunderGradient(stashedThunder);
		}
	}

	/**
	 * Packet handler {@code aes(gL.tk)} (dh.java:649-787): rain/thunder reasons
	 * stash the gradient and cancel; {@code WorldTimeUpdateS2CPacket} cancels
	 * while Change Time holds; {@code DisconnectS2CPacket} resets the stash.
	 */
	@Subscribe
	public void onPacketReceive(PacketReceiveEvent event) {
		if (event.packet() instanceof GameStateChangeS2CPacket packet) {
			GameStateChangeS2CPacket.Reason reason = packet.getReason();
			if (reason == GameStateChangeS2CPacket.RAIN_STARTED) {
				stashedRain = 1.0f;
				event.setCancelled(true);
			} else if (reason == GameStateChangeS2CPacket.RAIN_STOPPED) {
				stashedRain = 0.0f;
				event.setCancelled(true);
			} else if (reason == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED) {
				stashedRain = packet.getValue();
				event.setCancelled(true);
			} else if (reason == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED) {
				stashedThunder = packet.getValue();
				event.setCancelled(true);
			}
			return;
		}
		if (event.packet() instanceof WorldTimeUpdateS2CPacket) {
			if (changeTime.getValue()) {
				event.setCancelled(true);
			}
			return;
		}
		if (event.packet() instanceof DisconnectS2CPacket) {
			stashedRain = 0.0f;
			stashedThunder = 0.0f;
		}
	}

	/**
	 * Pre-motion tick handler {@code aeq(gH.th)} (dh.java:1170, javap offsets
	 * 0-568; {@code gH$th} is the HEAD of {@code MinecraftClient.tick}, i.e.
	 * {@code START_CLIENT_TICK}). Visibility predicates first (the original
	 * wires them in the constructor, dh.java:367-447), then the {@code bab()}
	 * gate and the recovered order: particles, weather, stash restore, time.
	 */
	@Override
	public void onPreTick() {
		particleType.setVisible(particles.getValue());
		particlesColor.setVisible(particles.getValue());
		timeMode.setVisible(changeTime.getValue());
		time.setVisible(changeTime.getValue() && "presets".equals(timeMode.getValue()));
		timeValue.setVisible(changeTime.getValue() && "custom".equals(timeMode.getValue()));
		weather.setVisible(changeWeather.getValue());
		boolean fogOverride = "override".equals(fog.getValue());
		fogColor.setVisible(fogOverride);
		fogRange.setVisible(fogOverride);
		syncWithSky.setVisible(fogOverride);

		MinecraftClient client = MinecraftClient.getInstance();
		ClientWorld world = client.world;
		// bab(): player, world, interaction manager and network handler present.
		if (client.player == null || world == null || client.interactionManager == null
				|| client.getNetworkHandler() == null) {
			return;
		}
		if (particles.getValue()) {
			tickParticles(client);
		}
		if (changeWeather.getValue()) {
			applyWeather(world);
		}
		// dh$sy.doz() = rain >= 0.0f || thunder >= 1.0f; the fields start at 0
		// and dox() zeroes them, so this restore runs every tick - after the
		// weather switch above, which it therefore overwrites with the stashed
		// (0,0) gradients. That ordering is the original's own quirk
		// (javap aeq 344-519) and is kept 1:1.
		if (stashedRain >= 0.0f || stashedThunder >= 1.0f) {
			applyStashedGradients(world);
			stashedRain = 0.0f;
			stashedThunder = 0.0f;
		}
		if (changeTime.getValue()) {
			Long tick = resolveTime();
			if (tick != null) {
				world.setTime(tick, tick, false);
			}
		}
	}

	/** Weather switch, javap offsets 344-465 (dh.java:1170). */
	private void applyWeather(ClientWorld world) {
		switch (weather.getValue()) {
			case "clear" -> world.setRainGradient(0.0f);
			case "rain", "snow" -> {
				world.setRainGradient(1.0f);
				world.setThunderGradient(0.0f);
			}
			case "thunder" -> {
				world.setRainGradient(1.0f);
				world.setThunderGradient(1.0f);
			}
			default -> {
			}
		}
	}

	/**
	 * Time source {@code aet()} (javap offsets 0-212): Time Mode Presets
	 * switches on the Time selection — the six preset longs are now recovered
	 * through the native decryptor (sites 15705/25151/3125/29143/19360/27458 =
	 * 23000/1000/6000/11000/12000/18000); case 6/default Real Time =
	 * {@code aeu}. Custom reads Time Value ({@code cC.VC()}, an int cast).
	 */
	private Long resolveTime() {
		if ("presets".equals(timeMode.getValue())) {
			return switch (time.getValue()) {
				case "dawn" -> 23000L;
				case "morning" -> 1000L;
				case "day" -> 6000L;
				case "evening" -> 11000L;
				case "sunset" -> 12000L;
				case "night" -> 18000L;
				case "real_time" -> realTimeTick(ZoneId.systemDefault());
				default -> null;
			};
		}
		return (long) timeValue.getValue().intValue();
	}

	/**
	 * Real-time mapping {@code aeu(ZoneId)} (dh.java:974-998):
	 * {@code (round(minutes-of-day / 1440 × 24000) + 18000) % 24000} with the
	 * negative wrap adding 24000. Recovered constants: site 16020 = 60
	 * (minutes/hour), 25634 = 18000 (MC midnight offset), 2212 = 24000,
	 * 15426 = 24000.
	 */
	static long realTimeTick(ZoneId zone) {
		LocalTime now = LocalTime.now(zone);
		int minutes = now.getHour() * 60 + now.getMinute();
		long tick = Math.round(minutes / 1440.0 * 24000.0) + 18000L;
		tick %= 24000L;
		if (tick < 0L) {
			tick += 24000L;
		}
		return tick;
	}

	/**
	 * Particle tick, javap offsets 55-322: {@code removeIf(dh::afe)} then
	 * {@code doB()} per particle, then one spawn while under the recovered cap
	 * (100, slot 2577). {@code afe} = {@code JiVPB.dhj() == 0.0f && WWClU}.
	 */
	private void tickParticles(MinecraftClient client) {
		live.removeIf(p -> p.done && p.fade <= 0.0f);
		for (Particle p : live) {
			p.prevX = p.x;
			p.prevY = p.y;
			p.prevZ = p.z;
			p.prevRotX = p.rotX;
			p.prevRotY = p.rotY;
			p.prevRotZ = p.rotZ;
			p.x += p.vx;
			p.y += p.vy;
			p.z += p.vz;
			p.rotX += p.spinX;
			p.rotY += p.spinY;
			p.rotZ += p.spinZ;
			p.vx *= 0.98;
			p.vy *= 0.98;
			p.vz *= 0.98;
			p.spinX *= 0.98;
			p.spinY *= 0.98;
			p.spinZ *= 0.98;
		}
		if (live.size() >= PARTICLE_CAP) {
			return;
		}
		ThreadLocalRandom random = ThreadLocalRandom.current();
		Particle spawned = new Particle();
		Vec3d pos = client.player.getEntityPos().add(random.nextDouble(-20.0, 20.0),
				random.nextDouble(0.0, 5.0), random.nextDouble(-20.0, 20.0));
		spawned.x = pos.x;
		spawned.y = pos.y;
		spawned.z = pos.z;
		spawned.prevX = spawned.x;
		spawned.prevY = spawned.y;
		spawned.prevZ = spawned.z;
		// dh$sz ctor multiplies both argument vectors by 0.04 (dh$sz.java:44-45).
		spawned.vx = random.nextDouble(-1.0, 1.0) * 0.04;
		spawned.vy = random.nextDouble(0.0, 2.0) * 0.04;
		spawned.vz = random.nextDouble(-1.0, 1.0) * 0.04;
		spawned.spinX = random.nextDouble(-1.0, 1.0) * 0.04;
		spawned.spinY = random.nextDouble(-1.0, 1.0) * 0.04;
		spawned.spinZ = random.nextDouble(-1.0, 1.0) * 0.04;
		// mU.cpQ (nextFloat-based) and mU.cpO (inclusive int range).
		spawned.scale = random.nextFloat() * (0.3f - 0.1f) + 0.1f;
		spawned.interval = PARTICLE_INTERVAL_MIN_MS
				+ random.nextInt(PARTICLE_INTERVAL_MAX_MS - PARTICLE_INTERVAL_MIN_MS + 1);
		spawned.nextAt = System.currentTimeMillis() + spawned.interval;
		spawned.fade = 0.0f;
		live.add(spawned);
	}

	/**
	 * Render pass {@code aer(go.sX)} (dh.java:1241-1475, javap 5722-6130).
	 *
	 * <p>The original runs two batches: a textured billboard
	 * ({@code kM.startBatch(ob.cBv("glow"), XRoTS)} with {@code 4.0f *
	 * uTzzU} quads) and a box batch over {@code UEYnO = Box(-0.5..0.5)}
	 * scaled by {@code uTzzU} — Triangles ({@code kI}) or Cubes ({@code kN})
	 * depending on {@code GBNpt}. Both are drawn here through
	 * {@link RenderLayers} with the exact recovered transforms and alpha
	 * curve: billboard/fill {@code 255 * fade * 0.4}, outline
	 * {@code 205 * fade}. The distinct {@code kI}/{@code kN} pipeline states
	 * remain a stack adaptation.
	 */
	@Subscribe
	public void onWorldRender(WorldRenderEvent event) {
		if (event.phase() != WorldRenderEvent.Phase.AFTER_ENTITIES || !isEnabled() || !particles.getValue()) {
			return;
		}
		long now = System.currentTimeMillis();
		// dh.java:406-516 — throttle, then JiVPB.dhc(!WWClU), then read fade.
		for (Particle p : live) {
			// mT.cpC(interval) is strictly greater-than (mT.java javap).
			if (!p.done && now > p.nextAt) {
				p.done = true;
			}
			p.setFadeTarget(p.done, now);
		}

		MinecraftClient client = MinecraftClient.getInstance();
		if (client.world == null) {
			return;
		}
		MatrixStack matrices = event.context().matrices();
		VertexConsumerProvider consumers = event.context().consumers();
		Vec3d camera = event.camera().getCameraPos();
		Quaternionf cameraRotation = event.camera().getRotation();
		float tickDelta = client.getRenderTickCounter().getTickProgress(true);
		int argb = particlesColor.getValue();
		float red = ((argb >> 16) & 0xFF) / 255.0f;
		float green = ((argb >> 8) & 0xFF) / 255.0f;
		float blue = (argb & 0xFF) / 255.0f;

		// First aer batch: textured billboards (kM.startBatch(ob.cBv("glow"),
		// XRoTS), kG.bTv quad of 4.0f * uTzzU, camera-facing).
		Identifier glow = ParticleTextures.get(PARTICLE_TEXTURE);
		if (glow != null) {
			VertexConsumer quads = consumers.getBuffer(RenderLayers.entityTranslucent(glow));
			for (Particle p : live) {
				float fade = p.fade;
				if (fade <= 0.0f) {
					continue;
				}
				double px = p.prevX + (p.x - p.prevX) * tickDelta;
				double py = p.prevY + (p.y - p.prevY) * tickDelta;
				double pz = p.prevZ + (p.z - p.prevZ) * tickDelta;
				float half = 4.0f * p.scale * 0.5f;
				float alpha = fade * 0.4f;
				matrices.push();
				try {
					matrices.translate(px - camera.x, py - camera.y, pz - camera.z);
					matrices.multiply(cameraRotation);
					MatrixStack.Entry entry = matrices.peek();
					quads.vertex(entry, -half, -half, 0.0f).color(red, green, blue, alpha)
							.texture(0.0f, 1.0f).overlay(OverlayTexture.DEFAULT_UV)
							.light(0xF000F0).normal(entry, 0.0f, 0.0f, 1.0f);
					quads.vertex(entry, half, -half, 0.0f).color(red, green, blue, alpha)
							.texture(1.0f, 1.0f).overlay(OverlayTexture.DEFAULT_UV)
							.light(0xF000F0).normal(entry, 0.0f, 0.0f, 1.0f);
					quads.vertex(entry, half, half, 0.0f).color(red, green, blue, alpha)
							.texture(1.0f, 0.0f).overlay(OverlayTexture.DEFAULT_UV)
							.light(0xF000F0).normal(entry, 0.0f, 0.0f, 1.0f);
					quads.vertex(entry, -half, half, 0.0f).color(red, green, blue, alpha)
							.texture(0.0f, 0.0f).overlay(OverlayTexture.DEFAULT_UV)
							.light(0xF000F0).normal(entry, 0.0f, 0.0f, 1.0f);
				} finally {
					matrices.pop();
				}
			}
		}

		// Second aer batch: the kH/kC box over UEYnO.
		for (Particle p : live) {
			// mG.coa(f) replaces the alpha channel with f: the draw alpha is
			// absolute, not scaled by the setting's own alpha.
			float fade = p.fade;
			if (fade <= 0.0f) {
				continue;
			}
			double px = p.prevX + (p.x - p.prevX) * tickDelta;
			double py = p.prevY + (p.y - p.prevY) * tickDelta;
			double pz = p.prevZ + (p.z - p.prevZ) * tickDelta;
			float rx = (float) (p.prevRotX + (p.rotX - p.prevRotX) * tickDelta);
			float ry = (float) (p.prevRotY + (p.rotY - p.prevRotY) * tickDelta);
			float rz = (float) (p.prevRotZ + (p.rotZ - p.prevRotZ) * tickDelta);

			matrices.push();
			try {
				matrices.translate(px - camera.x, py - camera.y, pz - camera.z);
				// dh aer: new Quaternionf().rotationXYZ(rx, ry, rz).
				matrices.multiply(new Quaternionf().rotationXYZ(rx, ry, rz));
				matrices.scale(p.scale, p.scale, p.scale);
				drawParticleBox(matrices, consumers, red, green, blue,
						fade * 0.4f, fade * (205.0f / 255.0f));
			} finally {
				matrices.pop();
			}
		}
	}

	/** Filled + outlined unit box (kH.bTJ / kC.bSK over {@code UEYnO}). */
	private static void drawParticleBox(MatrixStack matrices, VertexConsumerProvider consumers,
			float red, float green, float blue, float fillAlpha, float outlineAlpha) {
		MatrixStack.Entry entry = matrices.peek();
		float x0 = (float) PARTICLE_BOX.minX, y0 = (float) PARTICLE_BOX.minY, z0 = (float) PARTICLE_BOX.minZ;
		float x1 = (float) PARTICLE_BOX.maxX, y1 = (float) PARTICLE_BOX.maxY, z1 = (float) PARTICLE_BOX.maxZ;
		VertexConsumer fill = consumers.getBuffer(RenderLayers.debugFilledBox());
		quad(entry, fill, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, red, green, blue, fillAlpha);
		quad(entry, fill, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, red, green, blue, fillAlpha);
		quad(entry, fill, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0, red, green, blue, fillAlpha);
		quad(entry, fill, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, red, green, blue, fillAlpha);
		quad(entry, fill, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, red, green, blue, fillAlpha);
		quad(entry, fill, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0, red, green, blue, fillAlpha);

		VertexConsumer lines = consumers.getBuffer(RenderLayers.lines());
		line(entry, lines, x0, y0, z0, x1, y0, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y0, z0, x1, y0, z1, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y0, z1, x0, y0, z1, red, green, blue, outlineAlpha);
		line(entry, lines, x0, y0, z1, x0, y0, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x0, y1, z0, x1, y1, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y1, z0, x1, y1, z1, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y1, z1, x0, y1, z1, red, green, blue, outlineAlpha);
		line(entry, lines, x0, y1, z1, x0, y1, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x0, y0, z0, x0, y1, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y0, z0, x1, y1, z0, red, green, blue, outlineAlpha);
		line(entry, lines, x1, y0, z1, x1, y1, z1, red, green, blue, outlineAlpha);
		line(entry, lines, x0, y0, z1, x0, y1, z1, red, green, blue, outlineAlpha);
	}

	private static void quad(MatrixStack.Entry entry, VertexConsumer vc, float ax, float ay, float az,
			float bx, float by, float bz, float cx, float cy, float cz, float dx, float dy, float dz,
			float r, float g, float b, float a) {
		vc.vertex(entry, ax, ay, az).color(r, g, b, a);
		vc.vertex(entry, bx, by, bz).color(r, g, b, a);
		vc.vertex(entry, cx, cy, cz).color(r, g, b, a);
		vc.vertex(entry, dx, dy, dz).color(r, g, b, a);
	}

	private static void line(MatrixStack.Entry entry, VertexConsumer vc, float x1, float y1, float z1,
			float x2, float y2, float z2, float r, float g, float b, float a) {
		float dx = x2 - x1, dy = y2 - y1, dz = z2 - z1;
		vc.vertex(entry, x1, y1, z1).color(r, g, b, a).normal(entry, dx, dy, dz).lineWidth(1.0f);
		vc.vertex(entry, x2, y2, z2).color(r, g, b, a).normal(entry, dx, dy, dz).lineWidth(1.0f);
	}
}
