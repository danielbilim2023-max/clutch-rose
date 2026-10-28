package dev.opengrim.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import dev.opengrim.settings.Setting;

/**
 * Base class for all modules. Mirrors the observable contract of the original
 * client: id, display name, description, category, keybind, enable/disable
 * lifecycle and an owned settings tree.
 */
public abstract class Module {
	private final String id;
	private final String name;
	private final String description;
	private final ModuleCategory category;
	private final List<Setting<?>> settings = new ArrayList<>();
	private boolean enabled;
	private int bind = -999;
	private boolean showInArrayList = true;
	private boolean showKeybindInArrayList;

	protected Module(String id, String name, String description, ModuleCategory category) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.category = category;
	}

	public final String getId() {
		return id;
	}

	public final String getName() {
		return name;
	}

	public final String getDescription() {
		return description;
	}

	public final ModuleCategory getCategory() {
		return category;
	}

	public final List<Setting<?>> getSettings() {
		return Collections.unmodifiableList(settings);
	}

	protected final <S extends Setting<?>> S register(S setting) {
		settings.add(setting);
		return setting;
	}

	/**
	 * Public registration hook for shared setting trees owned by helper
	 * components (e.g. the {@code eL} placement base used by Auto Trap/Auto
	 * Web). Ownership stays with the module; order is declaration order.
	 */
	public final <S extends Setting<?>> S registerSetting(S setting) {
		return register(setting);
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		if (this.enabled == enabled) {
			return;
		}
		this.enabled = enabled;
		dev.opengrim.config.ConfigStore.markDirty();
		if (enabled) {
			dev.opengrim.event.EventBus.get().register(this);
			onEnable();
		} else {
			dev.opengrim.event.EventBus.get().unregister(this);
			onDisable();
		}
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	public int getBind() {
		return bind;
	}

	public void setBind(int bind) {
		this.bind = bind;
		dev.opengrim.config.ConfigStore.markDirty();
	}

	/** gg.bai: whether the array list renders this module. */
	public boolean isShownInArrayList() {
		return showInArrayList;
	}

	public void setShownInArrayList(boolean shown) {
		this.showInArrayList = shown;
		dev.opengrim.config.ConfigStore.markDirty();
	}

	/** gg.baj: whether the array list appends the module bind. */
	public boolean isShowKeybindInArrayList() {
		return showKeybindInArrayList;
	}

	public void setShowKeybindInArrayList(boolean show) {
		this.showKeybindInArrayList = show;
		dev.opengrim.config.ConfigStore.markDirty();
	}

	/**
	 * Whether the module boots enabled at client start (the original metadata
	 * bool {@code gf.aZL(id, <bool>, category)}; e.g. sixtwo.fO Discord Activity
	 * is registered with {@code true} — analysis/specs/casesafe/handlers/fO_.md
	 * "Runtime model"). Applied before config load so a saved config still wins.
	 */
	public boolean bootEnabled() {
		return false;
	}

	protected void onEnable() {
	}

	protected void onDisable() {
	}

	/**
	 * Called at the start of the client tick, before the player/world tick.
	 * Stand-in for the original pre-motion phases ({@code gH$th}/{@code gv});
	 * timing-sensitive modules (Auto MLG) override this instead of
	 * {@link #onTick()} so the action is sent before this tick's movement.
	 */
	public void onPreTick() {
	}

	/** Called every client tick while enabled. */
	public void onTick() {
	}
}