package dev.opengrim.config;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import dev.opengrim.module.Module;
import dev.opengrim.module.ModuleManager;
import dev.opengrim.settings.BoolSetting;
import dev.opengrim.settings.ColorSetting;
import dev.opengrim.settings.DoubleSetting;
import dev.opengrim.settings.EntityListSetting;
import dev.opengrim.settings.GroupSetting;
import dev.opengrim.settings.IntSetting;
import dev.opengrim.settings.ItemListSetting;
import dev.opengrim.settings.KeybindSetting;
import dev.opengrim.settings.ModeSetting;
import dev.opengrim.settings.RangeSetting;
import dev.opengrim.settings.Setting;
import dev.opengrim.settings.StringSetting;

/**
 * Reads and writes the original client's config envelope.
 *
 * <p>Original schema (recovered offline with {@code ConfigProbe}, see
 * {@code analysis/tools/decryptor/ConfigProbe.java}):
 *
 * <pre>
 * {
 *   "id": "...",
 *   "name": [76, 105, ...],          // UTF-16 code units, not a string
 *   "description": [80, 118, ...],   // UTF-16 code units
 *   "visibility": "PUBLIC" | "PRIVATE" | "UNLISTED",
 *   "authorId": "...",
 *   "createdOn": "...",
 *   "likes": 0, "dislikes": 0, "downloads": 0,
 *   "createdAt": "2026-01-01T00:00:00Z",
 *   "updatedAt": "2026-01-01T00:00:00Z",
 *   "content": "..."                 // settings payload (JSON / base64 / gzip)
 * }
 * </pre>
 *
 * <p>The original settings map keys are
 * {@code Arrays.toString(settingName.toCharArray())} (sixtwo/cH.SR), e.g.
 * {@code "[76, 105, 110, 101, 32, 67, 111, 108, 111, 114]"}. The generated
 * name index ({@link OriginalSettingsIndex}) translates those keys to the
 * rebuild's setting ids. Mode settings are stored as ordinals (sixtwo/cD.SR),
 * colour settings as {@code {color, gradientColor, gradient, rainbow}}
 * (sixtwo/cG.SR) and numeric ranges as {@code {left, right}} (sixtwo/cA.SR).
 */
final class OriginalConfigIO {
	private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();
	private static final Gson PRETTY = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

	private OriginalConfigIO() {
	}

	static ConfigProfile read(Path path) {
		try {
			String text = Files.readString(path);
			JsonElement element = JsonParser.parseString(text);
			return read(element, stripExtension(path.getFileName().toString()));
		} catch (IOException | RuntimeException ex) {
			return null;
		}
	}

	static ConfigProfile read(JsonElement element, String fallbackName) {
		if (element == null || element.isJsonNull()) {
			return null;
		}
		if (element.isJsonArray()) {
			JsonArray array = element.getAsJsonArray();
			for (JsonElement child : array) {
				ConfigProfile profile = read(child, fallbackName);
				if (profile != null) {
					return profile;
				}
			}
			return null;
		}
		if (!element.isJsonObject()) {
			return null;
		}
		JsonObject root = element.getAsJsonObject();
		if (root.has("configs") && root.get("configs").isJsonArray()) {
			return read(root.get("configs"), fallbackName);
		}
		// The account-state object (sixtwo.iu: userId, loadedConfigId,
		// createdConfigs, favouriteConfigs, …) carries ids only, not configs.
		if (root.has("createdConfigs") || root.has("favouriteConfigs")
				|| root.has("loadedConfigId")) {
			return null;
		}
		if (isOurFormat(root)) {
			return readOurProfile(root);
		}
		return readOriginal(root, fallbackName);
	}

	private static boolean isOurFormat(JsonObject root) {
		if (root.has("openGrim") && root.get("openGrim").isJsonObject()) {
			return true;
		}
		return root.has("format") && ConfigProfile.FORMAT.equalsIgnoreCase(root.get("format").getAsString());
	}

	private static ConfigProfile readOurProfile(JsonObject root) {
		JsonObject source = root.has("openGrim") && root.get("openGrim").isJsonObject()
				? root.getAsJsonObject("openGrim")
				: root;
		try {
			ConfigProfile profile = GSON.fromJson(source, ConfigProfile.class);
			if (profile == null) {
				return null;
			}
			if (profile.modules == null) {
				profile.modules = new LinkedHashMap<>();
			}
			if (profile.friends == null) {
				profile.friends = new ArrayList<>();
			}
			if (profile.format == null) {
				profile.format = ConfigProfile.FORMAT;
			}
			profile.friendsKnown = source.has("friends") && !source.get("friends").isJsonNull();
			if (!profile.friendsKnown) {
				profile.friends = null;
			}
			return profile;
		} catch (RuntimeException ex) {
			return null;
		}
	}

	private static ConfigProfile readOriginal(JsonObject root, String fallbackName) {
		ConfigProfile profile = new ConfigProfile();
		profile.format = ConfigProfile.FORMAT;
		profile.id = string(root, "id", "");
		profile.name = decodeTextArray(root.get("name"));
		profile.description = decodeTextArray(root.get("description"));
		profile.visibility = string(root, "visibility", "PRIVATE").toUpperCase(Locale.ROOT);
		profile.author = string(root, "authorId", "");
		profile.createdOn = string(root, "createdOn", "");
		profile.likes = integer(root, "likes", 0);
		profile.dislikes = integer(root, "dislikes", 0);
		profile.downloads = integer(root, "downloads", 0);
		profile.createdAt = string(root, "createdAt", "");
		profile.updatedAt = string(root, "updatedAt", "");
		profile.favorite = false;
		profile.friendsKnown = false;
		profile.friends = null;
		profile.original = GSON.fromJson(root, Map.class);

		// "content" is the only field that can carry the settings payload in the
		// recovered envelope. It may also be a plain display string.
		String plainContent = null;
		JsonElement settings = null;
		if (root.has("settings")) {
			settings = root.get("settings");
		} else if (root.has("modules") && root.get("modules").isJsonObject()
				&& !isOurFormat(root)) {
			settings = root.get("modules");
		}
		if (settings == null && !root.has("id") && !root.has("visibility") && !root.has("content")) {
			// Bare settings map (some third-party exporters omit the envelope).
			settings = root;
		}
		if (settings == null && root.has("content")) {
			JsonElement content = root.get("content");
			if (content.isJsonObject() || content.isJsonArray()) {
				settings = content;
			} else if (content.isJsonPrimitive() && content.getAsJsonPrimitive().isString()) {
				String text = content.getAsString();
				settings = parsePayload(text);
				if (settings == null && !text.isBlank()) {
					plainContent = text;
				}
			}
		}

		if (profile.name == null || profile.name.isBlank() || looksLikeGarbage(profile.name)) {
			if (looksLikeDisplayText(plainContent)) {
				profile.name = plainContent;
			} else if (!profile.id.isBlank()) {
				profile.name = profile.id;
			} else {
				profile.name = fallbackName;
			}
		}
		if (profile.name == null || profile.name.isBlank() || profile.name.length() > 80) {
			profile.name = profile.id == null || profile.id.isBlank() ? fallbackName : profile.id;
		}

		if (settings != null) {
			// Do not touch the live modules here: import is a two-step operation
			// (parse, then ConfigStore applies under its `applying` guard and
			// captures/restores the previous profile). Reading a file must be
			// side-effect-free.
			profile.pendingSettings = settings;
			profile.settingsFound = true;
			profile.metadataOnly = false;
		} else if (root.has("content") && root.get("content").isJsonPrimitive()
				&& root.get("content").getAsJsonPrimitive().isString()) {
			String content = root.get("content").getAsString();
			profile.importWarning = content.isBlank() || looksLikeDisplayText(content)
					? "metadata only (original settings are stored server-side or in an unrecovered payload)"
					: "original settings payload is not JSON (preserved, not applied)";
		} else {
			profile.importWarning = "metadata only (no settings payload in this file)";
			profile.metadataOnly = true;
		}
		// Some exporters embed the rebuild's lossless profile as an extra field.
		if (root.has("openGrim") && root.get("openGrim").isJsonObject()) {
			ConfigProfile embedded = readOurProfile(root);
			if (embedded != null) {
				mergeMissing(profile, embedded);
			}
		}
		return profile;
	}

	/** Applies the parsed original settings payload to the live modules. */
	static boolean applyPending(ConfigProfile profile) {
		if (profile == null || profile.pendingSettings == null) {
			return false;
		}
		boolean applied = applySettings(profile, profile.pendingSettings);
		profile.pendingSettings = null;
		profile.settingsFound = applied;
		profile.metadataOnly = !applied;
		return applied;
	}

	private static void mergeMissing(ConfigProfile target, ConfigProfile source) {
		if (target.modules.isEmpty() && source.modules != null) {
			target.modules.putAll(source.modules);
		}
		if ((target.friends == null || target.friends.isEmpty()) && source.friends != null) {
			target.friends = new ArrayList<>(source.friends);
			target.friendsKnown = source.friendsKnown;
		}
		if (target.description == null || target.description.isBlank()) {
			target.description = source.description;
		}
		if (target.author == null || target.author.isBlank()) {
			target.author = source.author;
		}
	}

	private static boolean applySettings(ConfigProfile profile, JsonElement settings) {
		if (settings == null || settings.isJsonNull()) {
			return false;
		}
		if (settings.isJsonArray()) {
			// Older exports sometimes wrap the settings map in a single-element array.
			boolean applied = false;
			for (JsonElement child : settings.getAsJsonArray()) {
				applied |= applySettings(profile, child);
			}
			return applied;
		}
		if (!settings.isJsonObject()) {
			return false;
		}
		JsonObject root = settings.getAsJsonObject();
		if (root.has("modules") && root.get("modules").isJsonObject()) {
			root = root.getAsJsonObject("modules");
		} else if (root.has("settings") && root.get("settings").isJsonObject()) {
			root = root.getAsJsonObject("settings");
		}

		boolean moduleMatched = false;
		boolean applied = false;
		for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
			String key = entry.getKey();
			Module module = moduleForKey(key);
			if (module != null && entry.getValue().isJsonObject()) {
				applied |= applyModuleSettings(module, entry.getValue().getAsJsonObject());
				moduleMatched = true;
			}
		}
		if (moduleMatched) {
			return applied;
		}

		// Flat settings map: try every module. Name collisions are harmless
		// because values only apply where the setting exists.
		for (Module module : ModuleManager.get().getModules()) {
			applied |= applyModuleSettings(module, root);
		}
		return applied;
	}

	private static Module moduleForKey(String key) {
		String decoded = OriginalSettingsIndex.decodeTextArray(key);
		String candidate = decoded == null ? key : decoded;
		OriginalSettingsIndex.ModuleInfo info = OriginalSettingsIndex.byKey(candidate);
		String name = info == null ? candidate : info.name;
		String normalized = OriginalSettingsIndex.normalize(name);
		for (Module module : ModuleManager.get().getModules()) {
			if (module.getId().equalsIgnoreCase(candidate)
					|| module.getName().equalsIgnoreCase(candidate)
					|| OriginalSettingsIndex.normalize(module.getId()).equals(normalized)
					|| OriginalSettingsIndex.normalize(module.getName()).equals(normalized)) {
				return module;
			}
		}
		return null;
	}

	private static boolean applyModuleSettings(Module module, JsonObject settings) {
		OriginalSettingsIndex.ModuleInfo info = OriginalSettingsIndex.byModule(module);
		List<Setting<?>> flat = OriginalSettingsIndex.flatten(module.getSettings());
		List<OriginalSettingsIndex.SettingInfo> originalSettings = info == null ? List.of() : info.settings;
		boolean applied = false;

		for (Map.Entry<String, JsonElement> entry : settings.entrySet()) {
			String rawKey = entry.getKey();
			String decoded = OriginalSettingsIndex.decodeTextArray(rawKey);
			String candidate = decoded == null ? rawKey : decoded;
			JsonElement value = entry.getValue();
			if (value == null || value.isJsonNull()) {
				continue;
			}

			Setting<?> setting = findSetting(module, flat, originalSettings, candidate);
			if (setting == null) {
				// Could be a group that was flattened differently; recurse.
				if (value.isJsonObject()) {
					applied |= applyModuleSettings(module, value.getAsJsonObject());
				}
				continue;
			}
			if (setting instanceof GroupSetting group && value.isJsonObject()) {
				applied |= applyGroup(group, value.getAsJsonObject());
			} else {
				applied |= applyValue(setting, value);
			}
		}
		return applied;
	}

	private static boolean applyGroup(GroupSetting group, JsonObject settings) {
		boolean applied = false;
		for (Map.Entry<String, JsonElement> entry : settings.entrySet()) {
			String rawKey = entry.getKey();
			String decoded = OriginalSettingsIndex.decodeTextArray(rawKey);
			String candidate = decoded == null ? rawKey : decoded;
			Setting<?> setting = findSetting(null, OriginalSettingsIndex.flatten(group.getChildren()),
					List.of(), candidate);
			if (setting == null) {
				continue;
			}
			if (setting instanceof GroupSetting nested && entry.getValue().isJsonObject()) {
				applied |= applyGroup(nested, entry.getValue().getAsJsonObject());
			} else {
				applied |= applyValue(setting, entry.getValue());
			}
		}
		return applied;
	}

	private static Setting<?> findSetting(Module module, List<Setting<?>> flat,
			List<OriginalSettingsIndex.SettingInfo> originalSettings, String candidate) {
		String normalized = OriginalSettingsIndex.normalize(candidate);
		if (normalized.isEmpty()) {
			return null;
		}
		for (Setting<?> setting : flat) {
			if (OriginalSettingsIndex.normalize(setting.getId()).equals(normalized)) {
				return setting;
			}
		}
		// Original display-name key.
		if (originalSettings != null) {
			for (int i = 0; i < originalSettings.size(); i++) {
				OriginalSettingsIndex.SettingInfo info = originalSettings.get(i);
				if (info == null || info.name == null) {
					continue;
				}
				if (OriginalSettingsIndex.normalize(info.name).equals(normalized)) {
					if (i < flat.size() && compatible(info.type, flat.get(i))) {
						return flat.get(i);
					}
					// Fall back to the same normalized name among our settings.
					String target = OriginalSettingsIndex.normalize(info.name);
					for (Setting<?> setting : flat) {
						if (OriginalSettingsIndex.normalize(setting.getId()).equals(target)) {
							return setting;
						}
					}
				}
			}
		}
		// Last resort: groups are named in the same style; scan children paths.
		for (Setting<?> setting : flat) {
			if (setting instanceof GroupSetting group) {
				for (Setting<?> child : OriginalSettingsIndex.flatten(group.getChildren())) {
					if (OriginalSettingsIndex.normalize(child.getId()).equals(normalized)) {
						return child;
					}
				}
			}
		}
		return null;
	}

	/** Whether our setting type can consume the original widget type's value. */
	private static boolean compatible(String originalType, Setting<?> setting) {
		if (originalType == null || originalType.isBlank()) {
			return true;
		}
		return switch (originalType) {
			case "cJ" -> setting instanceof BoolSetting;
			case "cA" -> setting instanceof RangeSetting || setting instanceof DoubleSetting;
			case "cD" -> setting instanceof ModeSetting;
			case "cG", "cx" -> setting instanceof ColorSetting;
			case "cK" -> setting instanceof ItemListSetting;
			case "cF" -> setting instanceof EntityListSetting;
			case "cy" -> setting instanceof StringSetting;
			case "cB", "cH", "cv", "cw" -> setting instanceof GroupSetting;
			default -> true;
		};
	}

	private static boolean applyValue(Setting<?> setting, JsonElement value) {
		try {
			if (setting instanceof BoolSetting bool) {
				bool.setValue(boolValue(value));
			} else if (setting instanceof IntSetting integer) {
				integer.setValue(numberValue(value).intValue());
			} else if (setting instanceof DoubleSetting number) {
				number.setValue(doubleValue(value));
			} else if (setting instanceof RangeSetting range) {
				double[] pair = pairValue(value);
				range.setHandles(pair[0], pair[1]);
			} else if (setting instanceof ModeSetting mode) {
				if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
					int index = value.getAsInt();
					if (index >= 0 && index < mode.getModes().size()) {
						mode.setValue(mode.getModes().get(index));
					}
				} else if (value.isJsonPrimitive()) {
					String text = value.getAsString();
					try {
						int index = Integer.parseInt(text);
						if (index >= 0 && index < mode.getModes().size()) {
							mode.setValue(mode.getModes().get(index));
							return true;
						}
					} catch (NumberFormatException ignored) {
					}
					mode.setValue(text);
				}
			} else if (setting instanceof ColorSetting color) {
				color.setValue(colorValue(value));
			} else if (setting instanceof StringSetting string) {
				string.setValue(stringValue(value));
			} else if (setting instanceof KeybindSetting keybind) {
				keybind.setValue(numberValue(value).intValue());
			} else if (setting instanceof ItemListSetting || setting instanceof EntityListSetting) {
				JsonElement payload = value;
				if (value.isJsonObject()) {
					JsonObject object = value.getAsJsonObject();
					for (String key : new String[]{"items", "entities", "value", "values"}) {
						if (object.has(key)) {
							payload = object.get(key);
							break;
						}
					}
				}
				setting.deserialize(toJava(payload));
			} else {
				setting.deserialize(toJava(value));
			}
			return true;
		} catch (RuntimeException ignored) {
			// Bad/unknown value: keep the current one rather than aborting the import.
			return false;
		}
	}

	private static boolean boolValue(JsonElement value) {
		if (value.isJsonPrimitive()) {
			JsonPrimitive primitive = value.getAsJsonPrimitive();
			if (primitive.isBoolean()) {
				return primitive.getAsBoolean();
			}
			if (primitive.isNumber()) {
				return primitive.getAsInt() != 0;
			}
			return Boolean.parseBoolean(primitive.getAsString());
		}
		return false;
	}

	private static Number numberValue(JsonElement value) {
		if (value.isJsonPrimitive()) {
			JsonPrimitive primitive = value.getAsJsonPrimitive();
			if (primitive.isNumber()) {
				return primitive.getAsNumber();
			}
			if (primitive.isBoolean()) {
				return primitive.getAsBoolean() ? 1 : 0;
			}
			try {
				return Double.parseDouble(primitive.getAsString());
			} catch (NumberFormatException ignored) {
				return 0;
			}
		}
		return 0;
	}

	private static double doubleValue(JsonElement value) {
		if (value.isJsonObject()) {
			double[] pair = pairValue(value);
			return (pair[0] + pair[1]) / 2.0;
		}
		return numberValue(value).doubleValue();
	}

	private static double[] pairValue(JsonElement value) {
		if (value.isJsonObject()) {
			JsonObject object = value.getAsJsonObject();
			double left = object.has("left") ? object.get("left").getAsDouble()
					: object.has("low") ? object.get("low").getAsDouble() : 0;
			double right = object.has("right") ? object.get("right").getAsDouble()
					: object.has("high") ? object.get("high").getAsDouble() : left;
			return new double[]{left, right};
		}
		if (value.isJsonArray() && value.getAsJsonArray().size() >= 2) {
			return new double[]{value.getAsJsonArray().get(0).getAsDouble(),
					value.getAsJsonArray().get(1).getAsDouble()};
		}
		double single = numberValue(value).doubleValue();
		return new double[]{single, single};
	}

	private static int colorValue(JsonElement value) {
		if (value.isJsonObject()) {
			JsonObject object = value.getAsJsonObject();
			for (String key : new String[]{"color", "argb", "value", "rgb"}) {
				if (object.has(key) && object.get(key).isJsonPrimitive()) {
					return object.get(key).getAsInt();
				}
			}
			return 0xFFFFFFFF;
		}
		if (value.isJsonArray()) {
			JsonArray array = value.getAsJsonArray();
			if (array.size() >= 4) {
				return (array.get(0).getAsInt() << 24) | (array.get(1).getAsInt() << 16)
						| (array.get(2).getAsInt() << 8) | array.get(3).getAsInt();
			}
			if (array.size() == 3) {
				return 0xFF000000 | (array.get(0).getAsInt() << 16)
						| (array.get(1).getAsInt() << 8) | array.get(2).getAsInt();
			}
		}
		return numberValue(value).intValue();
	}

	private static String stringValue(JsonElement value) {
		if (value.isJsonArray()) {
			String decoded = decodeTextArray(value);
			if (decoded != null) {
				return decoded;
			}
		}
		if (value.isJsonPrimitive()) {
			return value.getAsString();
		}
		return "";
	}

	private static Object toJava(JsonElement element) {
		if (element == null || element.isJsonNull()) {
			return null;
		}
		if (element.isJsonPrimitive()) {
			JsonPrimitive primitive = element.getAsJsonPrimitive();
			if (primitive.isBoolean()) {
				return primitive.getAsBoolean();
			}
			if (primitive.isNumber()) {
				return primitive.getAsNumber();
			}
			return primitive.getAsString();
		}
		if (element.isJsonArray()) {
			List<Object> list = new ArrayList<>();
			for (JsonElement child : element.getAsJsonArray()) {
				list.add(toJava(child));
			}
			return list;
		}
		Map<String, Object> map = new LinkedHashMap<>();
		for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
			map.put(entry.getKey(), toJava(entry.getValue()));
		}
		return map;
	}

	/** Decodes {@code content} in every shape the original client can emit. */
	private static JsonElement parsePayload(String text) {
		if (text == null || text.isBlank()) {
			return null;
		}
		String trimmed = text.trim();
		JsonElement direct = tryJson(trimmed);
		if (direct != null) {
			return unwrapJsonString(direct);
		}
		byte[] decoded = tryBase64(trimmed);
		if (decoded != null) {
			JsonElement fromBytes = tryJson(new String(decoded, StandardCharsets.UTF_8));
			if (fromBytes != null) {
				return unwrapJsonString(fromBytes);
			}
			for (byte[] inflated : new byte[][]{gunzip(decoded), inflate(decoded)}) {
				if (inflated != null) {
					JsonElement element = tryJson(new String(inflated, StandardCharsets.UTF_8));
					if (element != null) {
						return unwrapJsonString(element);
					}
				}
			}
		}
		return null;
	}

	private static JsonElement unwrapJsonString(JsonElement element) {
		if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
			JsonElement nested = tryJson(element.getAsString());
			if (nested != null) {
				return nested;
			}
		}
		return element;
	}

	private static JsonElement tryJson(String text) {
		if (text == null || text.isBlank()) {
			return null;
		}
		String trimmed = text.trim();
		char first = trimmed.charAt(0);
		if (first != '{' && first != '[' && first != '"') {
			return null;
		}
		try {
			return JsonParser.parseString(trimmed);
		} catch (RuntimeException ex) {
			return null;
		}
	}

	private static byte[] tryBase64(String text) {
		String compact = text.replaceAll("\\s", "");
		if (compact.length() < 8 || !compact.matches("[A-Za-z0-9+/=_-]+")) {
			return null;
		}
		try {
			return Base64.getDecoder().decode(compact);
		} catch (IllegalArgumentException ignored) {
		}
		try {
			return Base64.getUrlDecoder().decode(compact);
		} catch (IllegalArgumentException ignored) {
			return null;
		}
	}

	private static byte[] gunzip(byte[] data) {
		if (data.length < 2 || (data[0] & 0xFF) != 0x1F || (data[1] & 0xFF) != 0x8B) {
			return null;
		}
		try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(data))) {
			return readAll(in);
		} catch (IOException ex) {
			return null;
		}
	}

	private static byte[] inflate(byte[] data) {
		try (InflaterInputStream in = new InflaterInputStream(new ByteArrayInputStream(data))) {
			return readAll(in);
		} catch (IOException | RuntimeException ex) {
			return null;
		}
	}

	private static byte[] readAll(java.io.InputStream in) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		byte[] buffer = new byte[8192];
		int read;
		while ((read = in.read(buffer)) != -1) {
			out.write(buffer, 0, read);
			if (out.size() > 8 * 1024 * 1024) {
				throw new IOException("config payload too large");
			}
		}
		return out.toByteArray();
	}

	// ------------------------------------------------------------------
	// Writing
	// ------------------------------------------------------------------

	static boolean write(ConfigProfile profile, Path path) {
		try {
			Files.createDirectories(path.getParent());
			Files.writeString(path, PRETTY.toJson(toOriginal(profile)));
			return true;
		} catch (IOException ex) {
			return false;
		}
	}

	static JsonObject toOriginal(ConfigProfile profile) {
		JsonObject out = new JsonObject();
		if (profile.original != null) {
			try {
				JsonElement original = GSON.toJsonTree(profile.original);
				if (original.isJsonObject()) {
					for (Map.Entry<String, JsonElement> entry : original.getAsJsonObject().entrySet()) {
						out.add(entry.getKey(), entry.getValue());
					}
				}
			} catch (RuntimeException ignored) {
			}
		}
		String exportId = profile.id == null || profile.id.isBlank() ? profile.name : profile.id;
		if (profile.original != null && profile.original.get("id") instanceof String originalId
				&& !originalId.isBlank()) {
			exportId = originalId;
		}
		out.addProperty("id", exportId);
		out.add("name", encodeText(profile.name));
		out.add("description", encodeText(profile.description));
		out.addProperty("visibility", profile.visibility == null ? "PRIVATE" : profile.visibility);
		out.addProperty("authorId", profile.author == null ? "" : profile.author);
		out.addProperty("createdOn", profile.createdOn == null ? "" : profile.createdOn);
		out.addProperty("likes", profile.likes);
		out.addProperty("dislikes", profile.dislikes);
		out.addProperty("downloads", profile.downloads);
		out.addProperty("createdAt", profile.createdAt == null ? "" : profile.createdAt);
		out.addProperty("updatedAt", profile.updatedAt == null ? "" : profile.updatedAt);

		// The settings payload: our engine's exact module map, compacted into the
		// original "content" string so a round-trip through this importer keeps
		// every setting. A metadata-only import (no settings decoded) keeps the
		// original content untouched instead of destroying it.
		boolean hasModules = profile.modules != null && !profile.modules.isEmpty();
		if (hasModules) {
			JsonObject payload = new JsonObject();
			payload.addProperty("format", ConfigProfile.FORMAT);
			payload.addProperty("version", ConfigProfile.VERSION);
			payload.addProperty("name", profile.name);
			payload.addProperty("description", profile.description);
			payload.add("modules", GSON.toJsonTree(profile.modules));
			out.addProperty("content", GSON.toJson(payload));
		} else if (!out.has("content")) {
			out.addProperty("content", "");
		}

		if (hasModules) {
			out.addProperty("format", ConfigProfile.FORMAT);
			out.addProperty("version", ConfigProfile.VERSION);
			out.add("modules", GSON.toJsonTree(profile.modules));
			// Friend lists stay local: never put them in a shareable config.
			ConfigProfile sanitized = profile.copy();
			sanitized.friends = null;
			sanitized.friendsKnown = false;
			// The lossless original map can contain a legacy friends array;
			// top-level fields are already copied above, so drop the nested copy.
			sanitized.original = null;
			out.add("openGrim", GSON.toJsonTree(sanitized));
		}
		out.remove("friends");
		return out;
	}

	static JsonArray encodeText(String text) {
		JsonArray array = new JsonArray();
		if (text == null) {
			return array;
		}
		for (int i = 0; i < text.length(); i++) {
			array.add((int) text.charAt(i));
		}
		return array;
	}

	static String decodeTextArray(JsonElement element) {
		if (element == null || element.isJsonNull()) {
			return null;
		}
		if (element.isJsonArray()) {
			StringBuilder out = new StringBuilder();
			for (JsonElement child : element.getAsJsonArray()) {
				if (child.isJsonPrimitive() && child.getAsJsonPrimitive().isNumber()) {
					out.append((char) child.getAsInt());
				}
			}
			return out.toString();
		}
		if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
			return element.getAsString();
		}
		return null;
	}

	private static boolean looksLikeDisplayText(String text) {
		if (text == null || text.isBlank() || text.length() > 64) {
			return false;
		}
		// Reject base64/hex blobs: a human config name has whitespace or a
		// reasonable letter mix and does not match the base64 alphabet.
		if (text.matches("[A-Za-z0-9+/=_-]{16,}")) {
			return false;
		}
		int letters = 0;
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (Character.isLetter(c) || c == ' ' || c == '-' || c == '_' || c == '.') {
				letters++;
			}
		}
		return letters >= text.length() * 3 / 4;
	}

	private static boolean looksLikeGarbage(String text) {
		if (text == null || text.isEmpty()) {
			return true;
		}
		int control = 0;
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (c < 32 && c != '\n' && c != '\r' && c != '\t') {
				control++;
			}
		}
		return control > text.length() / 4;
	}

	private static String string(JsonObject object, String key, String fallback) {
		if (object.has(key) && object.get(key).isJsonPrimitive()) {
			return object.get(key).getAsString();
		}
		return fallback;
	}

	private static int integer(JsonObject object, String key, int fallback) {
		if (object.has(key) && object.get(key).isJsonPrimitive()
				&& object.get(key).getAsJsonPrimitive().isNumber()) {
			return object.get(key).getAsInt();
		}
		return fallback;
	}

	private static String stripExtension(String name) {
		int dot = name.lastIndexOf('.');
		return dot > 0 ? name.substring(0, dot) : name;
	}
}
