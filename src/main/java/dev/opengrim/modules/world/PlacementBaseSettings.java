package dev.opengrim.modules.world;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import dev.opengrim.event.impl.WorldRenderEvent;
import dev.opengrim.gui.ui.Theme;
import dev.opengrim.module.Module;
import dev.opengrim.settings.BoolSetting;
import dev.opengrim.settings.ColorSetting;
import dev.opengrim.settings.DoubleSetting;
import dev.opengrim.settings.GroupSetting;
import dev.opengrim.settings.ModeSetting;
import dev.opengrim.util.FriendsManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

/**
 * Shared {@code sixtwo.eL} placement settings, used by Auto Trap ({@code eJ})
 * and Auto Web ({@code eK}). The original modules inherit these 15 settings
 * from {@code eL}; here they are registered through the owning module in the
 * same declaration order so the ClickGUI tree matches.
 *
 * <p>Names/options/visibility/bounds recovered from the live settings oracle
 * (`analysis/traces/2026-10-26/settings-oracle.jsonl`) and the {@code eL}
 * constructor. Defaults that are config-dependent in the dump (e.g. live
 * numeric values) are taken from the decompiled builder chain.
 *
 * <p>Behavioural helpers cover the recovered, non-native parts: target filters
 * ({@code cv Target Options}: Include Invisibles / Ignore Friends / Ignore
 * Moving), place ordering, hand choice and the Show Possible Placements
 * preview. Rotation/placement geometry remains the module's own port.
 */
public final class PlacementBaseSettings {
	public final DoubleSetting range;
	public final DoubleSetting placeDelay;
	public final ModeSetting switchMode;
	public final BoolSetting showPossiblePlacements;
	public final ColorSetting outlineColor;
	public final ColorSetting fillColor;
	public final BoolSetting filled;
	public final ModeSetting handToUse;
	public final ModeSetting mode;
	public final ModeSetting placeOrder;
	public final ModeSetting placeHitPoint;
	public final ModeSetting interactMode;
	public final ModeSetting slotChangeMode;
	public final GroupSetting targetOptions;
	public final BoolSetting includeInvisibles;
	public final BoolSetting ignoreFriends;
	public final BoolSetting ignoreMoving;
	public final BoolSetting cancelInScreens;

	public PlacementBaseSettings(Module owner) {
		range = owner.registerSetting(new DoubleSetting("range", 0.01, 2.0, 6.0, 4.5, " blocks"));
		placeDelay = owner.registerSetting(new DoubleSetting("place_delay", 1.0, 0.0, 10.0, 0.0, " ticks"));
		switchMode = owner.registerSetting(new ModeSetting("switch_mode",
				List.of("auto", "manual"), "auto"));
		showPossiblePlacements = owner.registerSetting(new BoolSetting("show_possible_placements", false));
		outlineColor = owner.registerSetting(new ColorSetting("outline_color",
				Theme.get().accent().argb(), false));
		fillColor = owner.registerSetting(new ColorSetting("fill_color",
				(Theme.get().accent().argb() & 0x00FFFFFF) | 0x80000000, true));
		filled = owner.registerSetting(new BoolSetting("filled", false));
		handToUse = owner.registerSetting(new ModeSetting("hand_to_use",
				List.of("main_hand", "off_hand"), "main_hand"));
		mode = owner.registerSetting(new ModeSetting("mode", List.of("blatant", "legit"), "blatant"));
		placeOrder = owner.registerSetting(new ModeSetting("place_order",
				List.of("closest", "furthest"), "closest"));
		placeHitPoint = owner.registerSetting(new ModeSetting("place_hit_point",
				List.of("closest", "random"), "closest"));
		interactMode = owner.registerSetting(new ModeSetting("interact_mode",
				List.of("walls", "legit", "air"), "walls"));
		slotChangeMode = owner.registerSetting(new ModeSetting("slot_change_mode",
				List.of("swap", "silent"), "swap"));
		targetOptions = owner.registerSetting(new GroupSetting("target_options"));
		includeInvisibles = new BoolSetting("include_invisibles", true);
		ignoreFriends = new BoolSetting("ignore_friends", true);
		ignoreMoving = new BoolSetting("ignore_moving", true);
		targetOptions.add(includeInvisibles);
		targetOptions.add(ignoreFriends);
		targetOptions.add(ignoreMoving);
		cancelInScreens = owner.registerSetting(new BoolSetting("cancel_in_screens", false));
	}

	/** Mode-dependent visibility from the original {@code Vf} predicates. */
	public void updateVisibility() {
		boolean show = showPossiblePlacements.getValue();
		outlineColor.setVisible(show);
		fillColor.setVisible(show);
		filled.setVisible(show);
	}

	public boolean cancel(MinecraftClient client) {
		return cancelInScreens.getValue() && client.currentScreen != null;
	}

	/**
	 * {@code cv Target Options} filters: Include Invisibles / Ignore Friends /
	 * Ignore Moving. The caller supplies the already-alive, non-self target.
	 */
	public boolean acceptsTarget(ClientPlayerEntity player, PlayerEntity target) {
		if (target == player || !target.isAlive() || target.isSpectator()) {
			return false;
		}
		if (!includeInvisibles.getValue() && target.isInvisible()) {
			return false;
		}
		if (ignoreFriends.getValue() && FriendsManager.isFriend(target.getGameProfile().name())) {
			return false;
		}
		if (ignoreMoving.getValue()) {
			Vec3d velocity = target.getVelocity();
			if (velocity.x * velocity.x + velocity.z * velocity.z > 1.0E-4) {
				return false;
			}
		}
		return true;
	}

	public Comparator<net.minecraft.util.math.BlockPos> order(Vec3d center) {
		Comparator<net.minecraft.util.math.BlockPos> comparator =
				Comparator.comparingDouble(pos -> pos.toCenterPos().squaredDistanceTo(center));
		return "furthest".equals(placeOrder.getValue()) ? comparator.reversed() : comparator;
	}

	public boolean wallsGate(ClientPlayerEntity player, net.minecraft.entity.Entity target) {
		return "air".equals(interactMode.getValue()) || (target != null && player.canSee(target));
	}

	/** Configured hand when it holds {@code item}; otherwise the other hand. */
	public Hand hand(ClientPlayerEntity player, Item item) {
		boolean main = player.getMainHandStack().getItem() == item;
		boolean off = player.getOffHandStack().getItem() == item;
		if ("off_hand".equals(handToUse.getValue())) {
			return off ? Hand.OFF_HAND : Hand.MAIN_HAND;
		}
		return main ? Hand.MAIN_HAND : Hand.OFF_HAND;
	}

	/** {@code cz/place_hit_point}: closest support-face hit or a random one. */
	public boolean closestHitPoint() {
		return !"random".equals(placeHitPoint.getValue());
	}

	public int randomIndex(int size) {
		return size <= 0 ? 0 : ThreadLocalRandom.current().nextInt(size);
	}

	/** Show Possible Placements preview (outline + optional fill). */
	public void renderPreview(WorldRenderEvent event, List<net.minecraft.util.math.BlockPos> positions) {
		if (!showPossiblePlacements.getValue() || positions.isEmpty()
				|| event.phase() != WorldRenderEvent.Phase.AFTER_ENTITIES) {
			return;
		}
		MatrixStack matrices = event.context().matrices();
		VertexConsumerProvider consumers = event.context().consumers();
		Vec3d camera = event.camera().getCameraPos();
		int outline = outlineColor.getValue();
		int fill = fillColor.getValue();
		float oa = ((outline >>> 24) & 0xFF) / 255.0f;
		float or = ((outline >> 16) & 0xFF) / 255.0f;
		float og = ((outline >> 8) & 0xFF) / 255.0f;
		float ob = (outline & 0xFF) / 255.0f;
		float fa = ((fill >>> 24) & 0xFF) / 255.0f;
		float fr = ((fill >> 16) & 0xFF) / 255.0f;
		float fg = ((fill >> 8) & 0xFF) / 255.0f;
		float fb = (fill & 0xFF) / 255.0f;

		VertexConsumer lines = consumers.getBuffer(RenderLayers.lines());
		VertexConsumer quads = filled.getValue() ? consumers.getBuffer(RenderLayers.debugFilledBox()) : null;
		MatrixStack.Entry entry = matrices.peek();
		for (net.minecraft.util.math.BlockPos pos : positions) {
			Box box = new Box(pos).offset(-camera.x, -camera.y, -camera.z);
			if (quads != null) {
				float x0 = (float) box.minX, y0 = (float) box.minY, z0 = (float) box.minZ;
				float x1 = (float) box.maxX, y1 = (float) box.maxY, z1 = (float) box.maxZ;
				quad(entry, quads, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, fr, fg, fb, fa);
				quad(entry, quads, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, fr, fg, fb, fa);
				quad(entry, quads, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0, fr, fg, fb, fa);
				quad(entry, quads, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, fr, fg, fb, fa);
				quad(entry, quads, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, fr, fg, fb, fa);
				quad(entry, quads, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0, fr, fg, fb, fa);
			}
			float x0 = (float) box.minX, y0 = (float) box.minY, z0 = (float) box.minZ;
			float x1 = (float) box.maxX, y1 = (float) box.maxY, z1 = (float) box.maxZ;
			line(entry, lines, x0, y0, z0, x1, y0, z0, or, og, ob, oa);
			line(entry, lines, x1, y0, z0, x1, y0, z1, or, og, ob, oa);
			line(entry, lines, x1, y0, z1, x0, y0, z1, or, og, ob, oa);
			line(entry, lines, x0, y0, z1, x0, y0, z0, or, og, ob, oa);
			line(entry, lines, x0, y1, z0, x1, y1, z0, or, og, ob, oa);
			line(entry, lines, x1, y1, z0, x1, y1, z1, or, og, ob, oa);
			line(entry, lines, x1, y1, z1, x0, y1, z1, or, og, ob, oa);
			line(entry, lines, x0, y1, z1, x0, y1, z0, or, og, ob, oa);
			line(entry, lines, x0, y0, z0, x0, y1, z0, or, og, ob, oa);
			line(entry, lines, x1, y0, z0, x1, y1, z0, or, og, ob, oa);
			line(entry, lines, x1, y0, z1, x1, y1, z1, or, og, ob, oa);
			line(entry, lines, x0, y0, z1, x0, y1, z1, or, og, ob, oa);
		}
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
