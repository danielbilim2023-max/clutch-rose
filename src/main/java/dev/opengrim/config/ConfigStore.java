package dev.opengrim.config;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import dev.opengrim.gui.ui.ColorF;
import dev.opengrim.gui.ui.Theme;
import dev.opengrim.module.Module;
import dev.opengrim.module.ModuleManager;
import dev.opengrim.settings.GroupSetting;
import dev.opengrim.settings.Setting;
import dev.opengrim.util.FriendsManager;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Named-config store with autosave and original-client import/export.
 *
 * <p>Layout under {@code config/opengrim/}:
 * <ul>
 *   <li>{@code profiles/<slug>.json} — editable named configs (this format).</li>
 *   <li>{@code public/<slug>.json} — imported/shared read-only configs
 *       (the original's "Public Configs" surface, kept local because the
 *       original backend is account-gated).</li>
 *   <li>{@code exports/<slug>.json} — original {@code iO}/{@code iM} JSON
 *       envelope exports.</li>
 *   <li>{@code state.json} — active profile name and last-save timestamp.</li>
 * </ul>
 *
 * <p>Legacy {@code config/opengrim.json} is migrated once into
 * {@code profiles/default.json} and renamed to {@code opengrim.legacy.json}.
 */
public final class ConfigStore {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
	private static final Gson COMPACT = new GsonBuilder().disableHtmlEscaping().create();
	private static final TypeToken<Map<String, ConfigProfile.ModuleState>> MODULE_MAP =
			new TypeToken<Map<String, ConfigProfile.ModuleState>>() {
			};
	private static final TypeToken<List<String>> STRING_LIST = new TypeToken<List<String>>() {
	};

	private static final long AUTOSAVE_DELAY_MS = 1500L;
	private static volatile ConfigStore instance;

	private final Path baseDir;
	private final Path profilesDir;
	private final Path publicDir;
	private final Path exportsDir;
	private final Path statePath;
	private final Path legacyPath;

	private String activeName = "default";
	private boolean loaded;
	private boolean applying;
	private volatile boolean dirty;
	private long lastChangeMs;
	private String lastError = "";
	private List<ConfigProfile> profileCache;
	private List<ConfigProfile> publicCache;

	private ConfigStore(Path configDir) {
		this.baseDir = configDir.resolve("opengrim");
		this.profilesDir = baseDir.resolve("profiles");
		this.publicDir = baseDir.resolve("public");
		this.exportsDir = baseDir.resolve("exports");
		this.statePath = baseDir.resolve("state.json");
		this.legacyPath = configDir.resolve("opengrim.json");
	}

	public static ConfigStore get() {
		ConfigStore local = instance;
		if (local == null) {
			synchronized (ConfigStore.class) {
				local = instance;
				if (local == null) {
					local = new ConfigStore(FabricLoader.getInstance().getConfigDir());
					instance = local;
				}
			}
		}
		return local;
	}

	/** Marks the live state dirty; no-op before the store is first touched. */
	public static void markDirty() {
		ConfigStore local = instance;
		if (local != null && !local.applying) {
			local.touch();
		}
	}

	/** Called from the client tick; writes the active profile after a quiet period. */
	public static void autoSaveTick() {
		ConfigStore local = instance;
		if (local != null) {
			local.tick();
		}
	}

	public Path baseDir() {
		return baseDir;
	}

	public Path profilesDir() {
		return profilesDir;
	}

	public Path publicDir() {
		return publicDir;
	}

	public Path exportsDir() {
		return exportsDir;
	}

	public String activeName() {
		return activeName;
	}

	public String lastError() {
		return lastError;
	}

	public synchronized void loadActive() {
		if (loaded) {
			return;
		}
		loaded = true;
		ensureDirectories();
		readState();
		migrateLegacyIfNeeded();

		ConfigProfile profile = findByName(activeName);
		if (profile == null) {
			profile = findByName("default");
		}
		if (profile == null) {
			profile = captureLive("default", "Default configuration");
			profile.id = uniqueId("default", null);
			writeProfile(profile);
			activeName = profile.name;
		} else {
			activeName = profile.name;
		}
		apply(profile);
		writeState();
		dirty = false;
	}

	/** Captures the current live state into the active profile and writes it. */
	public synchronized void saveActive() {
		ensureDirectories();
		ConfigProfile profile = findByName(activeName);
		if (profile != null && (profile.publicProfile || profile.metadataOnly)) {
			if (!dirty) {
				return;
			}
			// Never overwrite a read-only/public or metadata-only import. Fork
			// the live state into a normal local profile instead.
			String forkName = uniqueName(profile.name + " (local)");
			ConfigProfile fork = captureLive(forkName, profile.description);
			fork.visibility = profile.visibility;
			fork.favorite = profile.favorite;
			fork.id = uniqueId(forkName, null);
			if (!writeProfile(fork)) {
				return;
			}
			activeName = fork.name;
			writeState();
			dirty = false;
			return;
		}
		if (profile == null) {
			profile = captureLive(activeName, "");
			profile.id = uniqueId(profile.name, null);
		} else {
			captureInto(profile);
			profile.publicProfile = false;
		}
		profile.updatedAt = Instant.now().toString();
		if (!writeProfile(profile)) {
			return;
		}
		writeState();
		dirty = false;
	}

	public synchronized void tick() {
		if (!loaded || applying || !dirty) {
			return;
		}
		long now = System.currentTimeMillis();
		if (now - lastChangeMs >= AUTOSAVE_DELAY_MS) {
			saveActive();
		}
	}

	/** Saves a snapshot of the current state under {@code name}. */
	public synchronized ConfigProfile saveAs(String name, String description) {
		return saveAs(name, description, null, null);
	}

	/**
	 * Saves a snapshot with explicit metadata. {@code null} visibility/favourite
	 * keeps the existing value (or the profile defaults for a new profile).
	 */
	public synchronized ConfigProfile saveAs(String name, String description,
			String visibility, Boolean favorite) {
		ensureDirectories();
		String cleanName = sanitizeName(name);
		ConfigProfile existing = findByName(cleanName);
		if (existing == null) {
			ConfigProfile fileCollision = findCollision(cleanName, null);
			if (fileCollision != null) {
				cleanName = uniqueName(cleanName, null);
			}
		}
		if (existing != null && existing.publicProfile) {
			// Do not shadow a read-only public profile with a private duplicate.
			String localName = uniqueName(existing.name + " (local)");
			ConfigProfile local = captureLive(localName,
					description == null || description.isBlank() ? existing.description : description);
			local.visibility = visibility == null ? existing.visibility : visibility;
			local.favorite = favorite == null ? existing.favorite : favorite;
			local.id = uniqueId(localName, null);
			if (!writeProfile(local)) {
				return null;
			}
			activeName = local.name;
			writeState();
			dirty = false;
			return local;
		}
		if (existing != null) {
			existing.publicProfile = false;
			captureInto(existing);
			if (description != null && !description.isBlank()) {
				existing.description = description;
			}
			if (visibility != null) {
				existing.visibility = visibility;
			}
			if (favorite != null) {
				existing.favorite = favorite;
			}
			existing.updatedAt = Instant.now().toString();
			if (!writeProfile(existing)) {
				return null;
			}
			activeName = existing.name;
			writeState();
			dirty = false;
			return existing;
		}
		ConfigProfile profile = captureLive(cleanName, description == null ? "" : description);
		if (visibility != null) {
			profile.visibility = visibility;
		}
		if (favorite != null) {
			profile.favorite = favorite;
		}
		profile.id = uniqueId(cleanName, null);
		profile.createdAt = Instant.now().toString();
		profile.updatedAt = profile.createdAt;
		if (!writeProfile(profile)) {
			return null;
		}
		activeName = profile.name;
		writeState();
		dirty = false;
		return profile;
	}

	/**
	 * Writes an edited profile (name/description/favorite/settings) to disk.
	 *
	 * @param previousName the profile's display name before the editor mutated
	 *                     it; used to detect an active-profile rename without
	 *                     confusing it with a collision on the new name
	 */
	public synchronized boolean saveProfile(ConfigProfile profile, String previousName) {
		ensureDirectories();
		String oldId = profile.id == null ? "" : profile.id;
		String cleanName = sanitizeName(profile.name);
		ConfigProfile collision = findCollision(cleanName, oldId);
		if (collision != null) {
			cleanName = uniqueName(cleanName, oldId);
		}
		profile.name = cleanName;
		profile.id = safeFile(cleanName);
		if (profile.createdAt == null || profile.createdAt.isBlank()) {
			profile.createdAt = Instant.now().toString();
		}
		profile.updatedAt = Instant.now().toString();
		profile.publicProfile = false;
		if (!writeProfile(profile)) {
			profile.name = previousName;
			profile.id = oldId;
			invalidate();
			return false;
		}
		deleteStaleFile(oldId, profile.id);
		boolean wasActive = (previousName != null && previousName.equalsIgnoreCase(activeName))
				|| (oldId != null && oldId.equalsIgnoreCase(safeFile(activeName)));
		if (wasActive) {
			activeName = profile.name;
			writeState();
			dirty = false;
		}
		return true;
	}

	private void deleteStaleFile(String oldId, String newId) {
		if (oldId == null || oldId.isBlank() || oldId.equalsIgnoreCase(newId)) {
			return;
		}
		try {
			Files.deleteIfExists(profilesDir.resolve(safeFile(oldId) + ".json"));
		} catch (IOException ex) {
			lastError = ex.toString();
		}
	}

	/** Re-applies the active profile from disk (discarding unsaved edits). */
	public synchronized boolean reloadActive() {
		invalidate();
		ConfigProfile profile = findByName(activeName);
		if (profile == null) {
			return false;
		}
		apply(profile);
		dirty = false;
		return true;
	}

	/** Imports a config into the read-only "Public Configs" folder. */
	public synchronized ConfigProfile importPublic(Path path) {
		ConfigProfile profile = OriginalConfigIO.read(path);
		if (profile == null) {
			lastError = "Not a recognised config: " + path;
			return null;
		}
		ensureDirectories();
		if (dirty) {
			saveActive();
			if (dirty) {
				return null;
			}
		}
		String cleanName = sanitizeName(profile.name == null || profile.name.isBlank()
				? stripExtension(path.getFileName().toString())
				: profile.name);
		String candidate = cleanName;
		int i = 2;
		while (findCollision(candidate, null) != null) {
			candidate = cleanName + " " + i++;
		}
		profile.name = candidate;
		profile.id = safeFile(candidate);
		profile.publicProfile = true;
		profile.friendsKnown = false;
		profile.friends = null;
		applyImportedSettings(profile);
		if (profile.createdAt == null || profile.createdAt.isBlank()) {
			profile.createdAt = Instant.now().toString();
		}
		if (profile.updatedAt == null || profile.updatedAt.isBlank()) {
			profile.updatedAt = Instant.now().toString();
		}
		if (!writeProfileTo(publicDir, profile)) {
			return null;
		}
		dirty = false;
		return profile;
	}

	/** Loads a named profile and makes it active. */
	public synchronized boolean loadByName(String name) {
		return load(findByName(name));
	}

	/** Loads a specific profile object (avoids public/private name ambiguity). */
	public synchronized boolean load(ConfigProfile profile) {
		if (profile == null) {
			return false;
		}
		if (dirty) {
			// Preserve edits to the outgoing profile before switching.
			saveActive();
			if (dirty) {
				return false;
			}
		}
		apply(profile);
		activeName = profile.name;
		writeState();
		dirty = false;
		return true;
	}

	public synchronized boolean deleteByName(String name) {
		ConfigProfile profile = findByName(name);
		if (profile == null || profile.publicProfile) {
			return false;
		}
		try {
			Files.deleteIfExists(profilePath(profile));
		} catch (IOException ex) {
			lastError = ex.toString();
			return false;
		}
		invalidate();
		if (profile.name.equals(activeName)) {
			ConfigProfile fallback = findByName("default");
			if (fallback == null) {
				fallback = captureLive("default", "Default configuration");
				fallback.id = uniqueId("default", null);
				writeProfile(fallback);
			}
			apply(fallback);
			activeName = fallback.name;
			writeState();
		}
		return true;
	}

	public synchronized boolean rename(String oldName, String newName) {
		ConfigProfile profile = findByName(oldName);
		if (profile == null || profile.publicProfile) {
			return false;
		}
		String clean = sanitizeName(newName);
		if (findCollision(clean, profile.id) != null) {
			return false;
		}
		Path oldPath = profilePath(profile);
		String previousName = profile.name;
		String previousId = profile.id;
		boolean wasActive = profile.name.equalsIgnoreCase(activeName)
				|| (profile.id != null && profile.id.equalsIgnoreCase(activeName));
		profile.name = clean;
		profile.id = safeFile(clean);
		profile.updatedAt = Instant.now().toString();
		if (!writeProfile(profile)) {
			profile.name = previousName;
			profile.id = previousId;
			return false;
		}
		try {
			if (!oldPath.equals(profilePath(profile))) {
				Files.deleteIfExists(oldPath);
			}
		} catch (IOException ex) {
			lastError = ex.toString();
		}
		if (wasActive) {
			activeName = profile.name;
			writeState();
		}
		return true;
	}

	public synchronized boolean toggleFavorite(String name) {
		ConfigProfile profile = findByName(name);
		if (profile == null || profile.publicProfile) {
			return false;
		}
		profile.favorite = !profile.favorite;
		profile.updatedAt = Instant.now().toString();
		if (!writeProfile(profile)) {
			profile.favorite = !profile.favorite;
			return false;
		}
		return true;
	}

	public synchronized List<ConfigProfile> listProfiles() {
		if (profileCache == null) {
			ensureDirectories();
			profileCache = new ArrayList<>();
			readProfiles(profilesDir, profileCache);
			profileCache.sort(Comparator
					.comparing((ConfigProfile p) -> p.favorite).reversed()
					.thenComparing(p -> p.name, String.CASE_INSENSITIVE_ORDER));
		}
		return profileCache;
	}

	public synchronized List<ConfigProfile> listPublicProfiles() {
		if (publicCache == null) {
			ensureDirectories();
			publicCache = new ArrayList<>();
			readProfiles(publicDir, publicCache);
			publicCache.sort(Comparator.comparing(p -> p.name, String.CASE_INSENSITIVE_ORDER));
		}
		return publicCache;
	}

	/** Drops the directory caches so external edits are picked up. */
	public synchronized void invalidate() {
		profileCache = null;
		publicCache = null;
	}

	public ConfigProfile findByName(String name) {
		if (name == null) {
			return null;
		}
		for (ConfigProfile profile : listProfiles()) {
			if (profile.name.equalsIgnoreCase(name) || profile.id.equalsIgnoreCase(name)) {
				return profile;
			}
		}
		for (ConfigProfile profile : listPublicProfiles()) {
			if (profile.name.equalsIgnoreCase(name) || profile.id.equalsIgnoreCase(name)) {
				return profile;
			}
		}
		return null;
	}

	/** Imports a profile JSON file (our format or the original iO/iM envelope). */
	public synchronized ConfigProfile importFile(Path path, boolean makeActive) {
		ConfigProfile profile = OriginalConfigIO.read(path);
		if (profile == null) {
			lastError = "Not a recognised config: " + path;
			return null;
		}
		if ((profile.name == null || profile.name.isBlank()) && path.getFileName() != null) {
			profile.name = stripExtension(path.getFileName().toString());
		}
		return importProfile(profile, makeActive);
	}

	/** Imports every {@code *.json} config in a folder (bulk original migration). */
	public synchronized List<ConfigProfile> importDirectory(Path directory, boolean makeActive) {
		List<ConfigProfile> imported = new ArrayList<>();
		if (directory == null || !Files.isDirectory(directory)) {
			lastError = "Not a directory: " + directory;
			return imported;
		}
		if (dirty) {
			saveActive();
			if (dirty) {
				return imported;
			}
		}
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory, "*.json")) {
			for (Path path : stream) {
				ConfigProfile profile = OriginalConfigIO.read(path);
				if (profile == null) {
					continue;
				}
				if (profile.name == null || profile.name.isBlank()) {
					profile.name = stripExtension(path.getFileName().toString());
				}
				ConfigProfile stored = importProfile(profile, false);
				if (stored != null) {
					imported.add(stored);
				}
			}
		} catch (IOException ex) {
			lastError = ex.toString();
		}
		if (makeActive && !imported.isEmpty()) {
			loadByName(imported.get(0).name);
		} else {
			// importProfile applies original payloads to read their settings;
			// restore the active profile so a bulk import has no live side effect.
			ConfigProfile active = findByName(activeName);
			if (active != null) {
				apply(active);
			}
		}
		return imported;
	}

	/** Imports every {@code *.json} config in a folder into Public Configs. */
	public synchronized List<ConfigProfile> importPublicDirectory(Path directory) {
		List<ConfigProfile> imported = new ArrayList<>();
		if (directory == null || !Files.isDirectory(directory)) {
			lastError = "Not a directory: " + directory;
			return imported;
		}
		if (dirty) {
			saveActive();
			if (dirty) {
				return imported;
			}
		}
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory, "*.json")) {
			for (Path path : stream) {
				ConfigProfile profile = importPublic(path);
				if (profile != null) {
					imported.add(profile);
				}
			}
		} catch (IOException ex) {
			lastError = ex.toString();
		}
		return imported;
	}

	/** Imports a profile object (used by the original JSON reader). */
	public synchronized ConfigProfile importProfile(ConfigProfile profile, boolean makeActive) {
		ensureDirectories();
		if (makeActive && dirty) {
			saveActive();
			if (dirty) {
				return null;
			}
		}
		// Configs do not own the live friend list; external imports must not
		// replace it (and exports never carry it).
		profile.friendsKnown = false;
		profile.friends = null;
		applyImportedSettings(profile);
		String cleanName = sanitizeName(profile.name == null || profile.name.isBlank() ? "imported" : profile.name);
		if (findCollision(cleanName, null) != null) {
			cleanName = uniqueName(cleanName);
		}
		profile.name = cleanName;
		profile.id = uniqueId(cleanName, null);
		profile.publicProfile = false;
		if (profile.createdAt == null || profile.createdAt.isBlank()) {
			profile.createdAt = Instant.now().toString();
		}
		if (profile.updatedAt == null || profile.updatedAt.isBlank()) {
			profile.updatedAt = Instant.now().toString();
		}
		if (!writeProfile(profile)) {
			return null;
		}
		if (makeActive) {
			apply(profile);
			activeName = profile.name;
			writeState();
			dirty = false;
		}
		return profile;
	}

	/** Writes an original iO/iM envelope export and returns its path. */
	public synchronized Path exportOriginal(ConfigProfile profile) {
		ensureDirectories();
		Path out = exportsDir.resolve(uniqueFileBase(sanitizeName(profile.name)) + ".json");
		if (!OriginalConfigIO.write(profile, out)) {
			lastError = "failed to write " + out;
			return null;
		}
		return out;
	}

	// ------------------------------------------------------------------
	// Capture / apply
	// ------------------------------------------------------------------

	public ConfigProfile captureLive(String name, String description) {
		ConfigProfile profile = new ConfigProfile();
		profile.name = sanitizeName(name);
		profile.description = description == null ? "" : description;
		profile.id = uniqueId(profile.name, null);
		profile.createdAt = Instant.now().toString();
		profile.updatedAt = profile.createdAt;
		profile.author = localAuthor();
		captureInto(profile);
		return profile;
	}

	public void captureInto(ConfigProfile profile) {
		profile.metadataOnly = false;
		profile.friendsKnown = true;
		profile.modules.clear();
		for (Module module : ModuleManager.get().getModules()) {
			ConfigProfile.ModuleState state = new ConfigProfile.ModuleState();
			state.enabled = module.isEnabled();
			state.bind = module.getBind();
			state.shownInArrayList = module.isShownInArrayList();
			state.showKeybindInArrayList = module.isShowKeybindInArrayList();
			captureSettings(module.getSettings(), state.settings);
			profile.modules.put(module.getId(), state);
		}
		profile.friends = new ArrayList<>(FriendsManager.all());
		profile.theme = captureTheme();
	}

	private static Map<String, Object> captureTheme() {
		Map<String, Object> out = new LinkedHashMap<>();
		Theme theme = Theme.get();
		Theme.ColorProps colors = theme.colorProps();
		out.put("backgroundStyle", theme.backgroundStyle().name());
		out.put("text", colors.text().argb());
		out.put("accentStrong", colors.accentStrong().argb());
		out.put("background", colors.background().argb());
		out.put("panel", colors.panel().argb());
		out.put("accent", colors.accent().argb());
		return out;
	}

	private static void captureSettings(List<Setting<?>> settings, Map<String, Object> out) {
		for (Setting<?> setting : settings) {
			if (setting instanceof GroupSetting group) {
				Object serialized = group.serialize();
				if (serialized != null) {
					out.put(setting.getId(), serialized);
				}
			} else {
				Object serialized = setting.serialize();
				if (serialized != null) {
					out.put(setting.getId(), serialized);
				}
			}
		}
	}

	/**
	 * Applies a parsed original settings payload under the store's suppression
	 * guard, snapshots the result into the imported profile, and restores the
	 * previously active profile. Original configs do not own the friend list.
	 */
	private boolean applyImportedSettings(ConfigProfile profile) {
		if (profile == null || profile.pendingSettings == null) {
			return false;
		}
		// Snapshot the live state itself, not the active profile object: the
		// active profile may be metadata-only (empty module map) and would not
		// restore anything after the imported payload is applied.
		ConfigProfile before = captureLive("__import_restore", "");
		applying = true;
		boolean applied = false;
		try {
			applied = OriginalConfigIO.applyPending(profile);
			if (applied) {
				captureInto(profile);
			} else {
				profile.metadataOnly = true;
				profile.importWarning = "no recognised settings in the payload (preserved, not applied)";
			}
		} finally {
			applying = false;
			apply(before);
			profile.friendsKnown = false;
			profile.friends = null;
		}
		return applied;
	}

	public void apply(ConfigProfile profile) {
		if (profile == null) {
			return;
		}
		if (profile.modules == null) {
			profile.modules = new LinkedHashMap<>();
		}
		applying = true;
		try {
			for (Module module : ModuleManager.get().getModules()) {
				ConfigProfile.ModuleState state = profile.modules.get(module.getId());
				if (state == null) {
					continue;
				}
				if (state.settings != null) {
					for (Setting<?> setting : module.getSettings()) {
						Object raw = state.settings.get(setting.getId());
						if (raw != null) {
							setting.deserialize(raw);
						}
					}
				}
				dev.opengrim.keybind.KeybindManager.setBind(module, state.bind);
				module.setShownInArrayList(state.shownInArrayList);
				module.setShowKeybindInArrayList(state.showKeybindInArrayList);
				module.setEnabled(state.enabled);
			}
			if (profile.friendsKnown) {
				FriendsManager.clear();
				if (profile.friends != null) {
					for (String friend : profile.friends) {
						FriendsManager.add(friend);
					}
				}
			}
			applyTheme(profile.theme);
		} finally {
			applying = false;
		}
	}

	// ------------------------------------------------------------------
	// Persistence helpers
	// ------------------------------------------------------------------

	private static void applyTheme(Map<String, Object> theme) {
		if (theme == null || theme.isEmpty()) {
			return;
		}
		Theme target = Theme.get();
		Theme.ColorProps current = target.colorProps();
		ColorF text = color(theme.get("text"), current.text());
		ColorF accentStrong = color(theme.get("accentStrong"), current.accentStrong());
		ColorF background = color(theme.get("background"), current.background());
		ColorF panel = color(theme.get("panel"), current.panel());
		ColorF accent = color(theme.get("accent"), current.accent());
		target.setColorProps(new Theme.ColorProps(text, accentStrong, background, panel, accent));
		Object style = theme.get("backgroundStyle");
		if (style instanceof String name) {
			try {
				target.setBackgroundStyle(Theme.BackgroundStyle.valueOf(name));
			} catch (IllegalArgumentException ignored) {
			}
		}
	}

	private static ColorF color(Object raw, ColorF fallback) {
		if (raw instanceof Number number) {
			return ColorF.fromArgb(number.intValue());
		}
		return fallback;
	}

	private void ensureDirectories() {
		try {
			Files.createDirectories(profilesDir);
			Files.createDirectories(publicDir);
			Files.createDirectories(exportsDir);
		} catch (IOException ex) {
			lastError = ex.toString();
		}
	}

	private void readProfiles(Path dir, List<ConfigProfile> out) {
		if (!Files.isDirectory(dir)) {
			return;
		}
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.json")) {
			for (Path path : stream) {
				ConfigProfile profile = readProfile(path);
				if (profile != null) {
					profile.publicProfile = dir.equals(publicDir);
					out.add(profile);
				}
			}
		} catch (IOException ex) {
			lastError = ex.toString();
		}
	}

	private ConfigProfile readProfile(Path path) {
		try {
			String json = Files.readString(path);
			JsonObject root = JsonParser.parseString(json).getAsJsonObject();
			ConfigProfile profile = GSON.fromJson(root, ConfigProfile.class);
			if (profile == null) {
				return null;
			}
			profile.friendsKnown = root.has("friends") && !root.get("friends").isJsonNull();
			if (!profile.friendsKnown) {
				profile.friends = null;
			}
			if (profile.format == null) {
				profile.format = ConfigProfile.FORMAT;
			}
			if (profile.name == null || profile.name.isBlank()) {
				profile.name = stripExtension(path.getFileName().toString());
			}
			if (profile.modules == null) {
				profile.modules = new LinkedHashMap<>();
			}
			if (profile.friendsKnown && profile.friends == null) {
				profile.friends = new ArrayList<>();
			}
			// An empty module map can only be a metadata-only import (or a
			// profile captured before the first module registration); treat it
			// as read-only until the user edits it so a GUI close cannot
			// overwrite the original payload.
			profile.metadataOnly = profile.modules.isEmpty();
			profile.id = stripExtension(path.getFileName().toString());
			return profile;
		} catch (IOException | RuntimeException ex) {
			lastError = path + ": " + ex;
			return null;
		}
	}

	private boolean writeProfile(ConfigProfile profile) {
		return writeProfileTo(profilesDir, profile);
	}

	private Path profilePath(ConfigProfile profile) {
		return profilesDir.resolve(safeFile(profile.name) + ".json");
	}

	private boolean writeProfileTo(Path dir, ConfigProfile profile) {
		ensureDirectories();
		Path path = dir.resolve(safeFile(profile.name) + ".json");
		try {
			Files.createDirectories(path.getParent());
			Path tmp = path.resolveSibling(path.getFileName() + ".tmp");
			List<String> savedFriends = profile.friends;
			if (!profile.friendsKnown) {
				profile.friends = null;
			}
			String json;
			try {
				json = GSON.toJson(profile);
			} finally {
				profile.friends = savedFriends;
			}
			Files.writeString(tmp, json);
			try {
				Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
			} catch (IOException atomicUnsupported) {
				Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING);
			}
			invalidate();
			return true;
		} catch (IOException ex) {
			lastError = ex.toString();
			return false;
		}
	}

	private void readState() {
		if (!Files.exists(statePath)) {
			return;
		}
		try {
			JsonObject state = JsonParser.parseString(Files.readString(statePath)).getAsJsonObject();
			if (state.has("active")) {
				activeName = state.get("active").getAsString();
			}
		} catch (IOException | RuntimeException ex) {
			lastError = ex.toString();
		}
	}

	private void writeState() {
		try {
			Files.createDirectories(baseDir);
			JsonObject state = new JsonObject();
			state.addProperty("active", activeName);
			state.addProperty("savedAt", Instant.now().toString());
			Files.writeString(statePath, GSON.toJson(state));
		} catch (IOException ex) {
			lastError = ex.toString();
		}
	}

	private void migrateLegacyIfNeeded() {
		if (!Files.exists(legacyPath)) {
			return;
		}
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(profilesDir, "*.json")) {
			if (stream.iterator().hasNext()) {
				return;
			}
		} catch (IOException ex) {
			lastError = ex.toString();
			return;
		}
		try {
			JsonObject root = JsonParser.parseString(Files.readString(legacyPath)).getAsJsonObject();
			JsonObject modules = root.has("modules") ? root.getAsJsonObject("modules") : root;
			Map<String, ConfigProfile.ModuleState> parsed = GSON.fromJson(modules, MODULE_MAP.getType());
			ConfigProfile profile = new ConfigProfile();
			profile.name = "default";
			profile.id = "default";
			profile.description = "Migrated from opengrim.json";
			profile.author = localAuthor();
			profile.createdAt = Instant.now().toString();
			profile.updatedAt = profile.createdAt;
			if (parsed != null) {
				profile.modules.putAll(parsed);
			}
			profile.friendsKnown = root.has("friends") && !root.get("friends").isJsonNull();
			if (profile.friendsKnown) {
				List<String> friends = GSON.fromJson(root.get("friends"), STRING_LIST.getType());
				profile.friends = new ArrayList<>();
				if (friends != null) {
					profile.friends.addAll(friends);
				}
			} else {
				profile.friends = null;
			}
			if (!writeProfile(profile)) {
				return;
			}
			Path backup = legacyPath.resolveSibling("opengrim.legacy.json");
			Files.move(legacyPath, backup, StandardCopyOption.REPLACE_EXISTING);
			activeName = "default";
			writeState();
		} catch (IOException | RuntimeException ex) {
			lastError = "legacy migration: " + ex;
		}
	}

	// ------------------------------------------------------------------
	// Small utilities
	// ------------------------------------------------------------------

	private void touch() {
		dirty = true;
		lastChangeMs = System.currentTimeMillis();
	}

	private String uniqueId(String name, String ignoreId) {
		String base = safeFile(name);
		String candidate = base;
		int i = 2;
		while (findCollision(candidate, ignoreId) != null) {
			candidate = base + "-" + i++;
		}
		return candidate;
	}

	private String uniqueName(String name) {
		return uniqueName(name, null);
	}

	private String uniqueName(String name, String excludeId) {
		String base = sanitizeName(name);
		String candidate = base;
		int i = 2;
		while (findCollision(candidate, excludeId) != null) {
			candidate = base + " " + i++;
		}
		return candidate;
	}

	/** Finds a profile whose display name or normalized file slug collides. */
	private ConfigProfile findCollision(String name, String excludeId) {
		String slug = safeFile(name);
		for (ConfigProfile profile : listProfiles()) {
			if (excludeId != null && profile.id.equalsIgnoreCase(excludeId)) {
				continue;
			}
			if (profile.name.equalsIgnoreCase(name) || safeFile(profile.name).equals(slug)) {
				return profile;
			}
		}
		for (ConfigProfile profile : listPublicProfiles()) {
			if (excludeId != null && profile.id.equalsIgnoreCase(excludeId)) {
				continue;
			}
			if (profile.name.equalsIgnoreCase(name) || safeFile(profile.name).equals(slug)) {
				return profile;
			}
		}
		return null;
	}

	/** Public duplicate check used by the editor before creating a profile. */
	public synchronized boolean nameOrFileTaken(String name) {
		return findCollision(name, null) != null;
	}

	private String uniqueFileBase(String name) {
		String base = safeFile(name);
		String candidate = base;
		int i = 2;
		while (Files.exists(exportsDir.resolve(candidate + ".json"))) {
			candidate = base + "-" + i++;
		}
		return candidate;
	}

	public static String sanitizeName(String name) {
		if (name == null || name.isBlank()) {
			return "default";
		}
		return name.trim().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_");
	}

	private static String safeFile(String name) {
		return sanitizeName(name).toLowerCase(Locale.ROOT).replace(' ', '_');
	}

	private static String stripExtension(String name) {
		int dot = name.lastIndexOf('.');
		return dot > 0 ? name.substring(0, dot) : name;
	}

	private static String localAuthor() {
		// Deliberately not the Minecraft username: profiles can be exported and
		// shared, and privacy.md forbids leaking account names in shared files.
		return "OpenGrim";
	}

	/** Debug/command helper: compact JSON of a profile. */
	public static String toJson(ConfigProfile profile) {
		return COMPACT.toJson(profile);
	}
}
