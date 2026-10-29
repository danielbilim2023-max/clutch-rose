package dev.opengrim.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * One named client configuration.
 *
 * <p>The original client stores configs as {@code sixtwo.iO}/{@code iM}
 * metadata objects (id, name/description as UTF-16 code-unit arrays,
 * visibility enum, author, counters, timestamps) plus a settings payload
 * fetched from its API. This class is the rebuild's lossless on-disk profile
 * format; {@link OriginalConfigIO} converts it to and from the original
 * {@code iO}/{@code iM} JSON envelope.
 *
 * <p>Field names in the JSON file are intentionally stable:
 * {@code format}, {@code version}, {@code id}, {@code name},
 * {@code description}, {@code visibility}, {@code author}, timestamps,
 * {@code modules}, {@code friends}. Earlier {@code opengrim.json} files are
 * migrated by {@link ConfigStore}.
 */
public final class ConfigProfile {
	/** File-format tag written by this rebuild. */
	public static final String FORMAT = "opengrim-config";
	public static final int VERSION = 1;

	public String format = FORMAT;
	public int version = VERSION;
	/** Stable file id (slug); display name is {@link #name}. */
	public String id = "";
	public String name = "default";
	public String description = "";
	/** {@code iO.visibility}: PUBLIC, PRIVATE or UNLISTED. */
	public String visibility = "PRIVATE";
	public String author = "";
	/** {@code iO.createdOn} (free-form original string). */
	public String createdOn = "";
	public int likes;
	public int dislikes;
	public int downloads;
	/** ISO-8601 instants, as in the original JSON. */
	public String createdAt = "";
	public String updatedAt = "";
	public boolean favorite;

	/** Per-module enabled state, bind and serialized setting values. */
	public Map<String, ModuleState> modules = new LinkedHashMap<>();
	public List<String> friends = new ArrayList<>();
	/** UI theme snapshot (colors + background style); optional for old files. */
	public Map<String, Object> theme = new LinkedHashMap<>();

	/** Lossless copy of an imported original {@code iO}/{@code iM} object. */
	public Map<String, Object> original;

	/**
	 * Transient import marker: the source carried a settings payload that was
	 * applied to the live modules. Gson skips transient fields, so this never
	 * lands in a profile file.
	 */
	public transient boolean settingsFound;

	/** Transient import diagnostic (shown by the import command). */
	public transient String importWarning = "";

	/** Transient: the profile lives in the read-only Public Configs folder. */
	public transient boolean publicProfile;

	/** Transient: imported original metadata without a decodable settings payload. */
	public transient boolean metadataOnly;

	/** Transient: the source carried no friend list, so loading must not clear it. */
	public transient boolean friendsKnown;

	/** Transient: parsed original settings payload awaiting application. */
	public transient com.google.gson.JsonElement pendingSettings;

	public ConfigProfile copy() {
		ConfigProfile out = new ConfigProfile();
		out.format = format;
		out.version = version;
		out.id = id;
		out.name = name;
		out.description = description;
		out.visibility = visibility;
		out.author = author;
		out.createdOn = createdOn;
		out.likes = likes;
		out.dislikes = dislikes;
		out.downloads = downloads;
		out.createdAt = createdAt;
		out.updatedAt = updatedAt;
		out.favorite = favorite;
		out.modules = modules == null ? new LinkedHashMap<>() : new LinkedHashMap<>(modules);
		out.friends = friends == null ? null : new ArrayList<>(friends);
		out.theme = theme == null ? new LinkedHashMap<>() : new LinkedHashMap<>(theme);
		out.original = original;
		return out;
	}

	/** Serialized module state, mirroring the legacy {@code opengrim.json} shape. */
	public static final class ModuleState {
		public boolean enabled;
		public int bind = -999;
		public boolean shownInArrayList = true;
		public boolean showKeybindInArrayList;
		public Map<String, Object> settings = new LinkedHashMap<>();

		public ModuleState copy() {
			ModuleState out = new ModuleState();
			out.enabled = enabled;
			out.bind = bind;
			out.shownInArrayList = shownInArrayList;
			out.showKeybindInArrayList = showKeybindInArrayList;
			out.settings = new LinkedHashMap<>(settings);
			return out;
		}
	}
}
