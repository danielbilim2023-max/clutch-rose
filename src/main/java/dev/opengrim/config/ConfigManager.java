package dev.opengrim.config;

/**
 * Compatibility facade over {@link ConfigStore}.
 *
 * <p>The original client's config root is the native singleton {@code fZ}
 * (binary {@code int[]/long[]} codec); this rebuild keeps the observable
 * contract — one active config with per-module enabled state, bind and
 * settings plus the friend list — in JSON, and adds named profiles,
 * autosave and original-envelope import/export in {@link ConfigStore}.
 *
 * <p>{@link #load()} runs once at client start (after boot-enabled defaults,
 * so a saved config still wins). {@link #save()} is called on ClickGUI close,
 * on client stop and by {@code /reset}; ordinary edits are also flushed by
 * {@link ConfigStore#autoSaveTick()} after a short quiet period.
 */
public class ConfigManager {
	public void load() {
		ConfigStore.get().loadActive();
	}

	public void save() {
		ConfigStore.get().saveActive();
	}
}
