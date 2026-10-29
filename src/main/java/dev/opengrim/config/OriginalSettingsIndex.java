package dev.opengrim.config;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

import dev.opengrim.module.Module;
import dev.opengrim.settings.GroupSetting;
import dev.opengrim.settings.Setting;

/**
 * Index of the original client's setting display names, generated from the
 * runtime settings oracle.
 *
 * <p>Source: {@code analysis/traces/2026-10-26/settings-oracle.jsonl} (943
 * live settings) joined with {@code analysis/specs/registry.tsv}; the build
 * resource {@code assets/opengrim/config/original-settings.json} is a direct
 * dump of that join. The original serializes each setting under
 * {@code Arrays.toString(name.toCharArray())} (sixtwo/cH.SR), so this index
 * lets the importer translate those keys back to our setting ids.
 */
final class OriginalSettingsIndex {
	private static final Gson GSON = new Gson();
	private static final Map<String, ModuleInfo> BY_CLASS = new LinkedHashMap<>();
	private static final Map<String, ModuleInfo> BY_NAME = new LinkedHashMap<>();

	static {
		try (InputStream in = OriginalSettingsIndex.class.getResourceAsStream(
				"/assets/opengrim/config/original-settings.json")) {
			if (in != null) {
				Root root = GSON.fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), Root.class);
				if (root != null && root.modules != null) {
					for (Map.Entry<String, ModuleInfo> entry : root.modules.entrySet()) {
						ModuleInfo info = entry.getValue();
						if (info == null) {
							continue;
						}
						info.classId = entry.getKey();
						if (info.name == null) {
							info.name = entry.getKey();
						}
						if (info.settings == null) {
							info.settings = List.of();
						}
						BY_CLASS.put(normalize(info.classId), info);
						BY_NAME.put(normalize(info.name), info);
					}
				}
			}
		} catch (Exception ignored) {
			// The importer still works for plain id/name keys without the index.
		}
	}

	private OriginalSettingsIndex() {
	}

	static ModuleInfo byModule(Module module) {
		ModuleInfo info = BY_NAME.get(normalize(module.getName()));
		if (info == null) {
			info = BY_CLASS.get(normalize(module.getId()));
		}
		return info;
	}

	static ModuleInfo byKey(String key) {
		if (key == null) {
			return null;
		}
		ModuleInfo info = BY_CLASS.get(normalize(key));
		if (info == null) {
			info = BY_NAME.get(normalize(key));
		}
		return info;
	}

	/** Java {@code Arrays.toString(char[])} form used by the original cB.SR. */
	static String codePointKey(String text) {
		StringBuilder out = new StringBuilder("[");
		for (int i = 0; i < text.length(); i++) {
			if (i > 0) {
				out.append(", ");
			}
			out.append((int) text.charAt(i));
		}
		return out.append(']').toString();
	}

	/** Decodes an original int[] text key ({@code [76, 105, ...]}). */
	static String decodeTextArray(String key) {
		if (key == null || key.length() < 2 || key.charAt(0) != '[' || key.charAt(key.length() - 1) != ']') {
			return null;
		}
		String body = key.substring(1, key.length() - 1).trim();
		if (body.isEmpty()) {
			return "";
		}
		StringBuilder out = new StringBuilder();
		for (String part : body.split(",")) {
			String trimmed = part.trim();
			if (trimmed.isEmpty()) {
				continue;
			}
			try {
				out.append((char) Integer.parseInt(trimmed));
			} catch (NumberFormatException ignored) {
				return null;
			}
		}
		return out.toString();
	}

	/** All leaf settings of a module in declaration order (groups flattened). */
	static List<Setting<?>> flatten(List<Setting<?>> settings) {
		List<Setting<?>> out = new ArrayList<>();
		for (Setting<?> setting : settings) {
			if (setting instanceof GroupSetting group) {
				out.add(setting);
				out.addAll(flatten(group.getChildren()));
			} else {
				out.add(setting);
			}
		}
		return out;
	}

	static String normalize(String value) {
		if (value == null) {
			return "";
		}
		return value.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
	}

	static final class Root {
		@SerializedName("modules")
		Map<String, ModuleInfo> modules;
	}

	static final class ModuleInfo {
		String classId;
		String name;
		List<SettingInfo> settings = List.of();
	}

	static final class SettingInfo {
		String name;
		String type;
	}
}
