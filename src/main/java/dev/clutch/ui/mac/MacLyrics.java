package dev.clutch.ui.mac;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Lyrics engine for the Now Playing view. It reads standard {@code .lrc} files
 * from {@code config/clutch-lyrics/} (matching the track title or artist) and
 * exposes timed lines that the view highlights against the live playback
 * position. When nothing is found the view shows a clear, honest empty state.
 *
 * <p>Also supports plain-text {@code .txt} lyric files, which are shown
 * unsynced.</p>
 */
@Environment(EnvType.CLIENT)
public final class MacLyrics {
    /** One timestamped line. */
    public record Line(long atMillis, String text) {}

    private static String loadedKey = "";
    private static List<Line> lines = new ArrayList<>();
    private static boolean unsynced;
    private static String source = "";

    private static final Set<String> ATTEMPTED = ConcurrentHashMap.newKeySet();
    private static final ExecutorService FETCH = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "clutch-lyrics");
        thread.setDaemon(true);
        return thread;
    });
    private static volatile boolean looking;

    private MacLyrics() {}

    /** True while a remote lookup is in flight (the view shows a hint). */
    public static boolean looking() {
        return looking;
    }

    private static Path directory() {
        return FabricLoader.getInstance().getConfigDir().resolve("clutch-lyrics");
    }

    /** Sanitises a track/artist string for use as a file name. */
    private static String slug(String value) {
        if (value == null) return "";
        return value.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_").replaceAll("^_+|_+$", "");
    }

    /** Loads lyrics for the given track, caching by title+artist. */
    public static void load(String title, String artist) {
        String key = String.valueOf(title) + "|" + String.valueOf(artist);
        if (key.equals(loadedKey)) return;
        loadedKey = key;
        lines = new ArrayList<>();
        unsynced = false;
        source = "";
        if (title == null || title.isBlank()) return;
        Path dir = directory();
        List<Path> candidates = new ArrayList<>();
        for (String candidate : new String[]{slug(title), slug(title) + "_" + slug(artist), slug(artist)}) {
            if (candidate.isEmpty()) continue;
            candidates.add(dir.resolve(candidate + ".lrc"));
            candidates.add(dir.resolve(candidate + ".txt"));
        }
        for (Path path : candidates) {
            if (!Files.isRegularFile(path)) continue;
            try {
                parse(Files.readString(path, StandardCharsets.UTF_8), path.getFileName().toString());
                return;
            } catch (IOException error) { MacLog.once("MacLyrics", error);
                // Try the next candidate.
            }
        }
        fetchRemote(key, title, artist);
    }

    /**
     * Looks the track up on lrclib.net (open, key-less lyrics API), writes the
     * result into the lyrics folder as an .lrc and lets the next frame pick it
     * up. One attempt per track per session; failures are silent.
     */
    private static void fetchRemote(String key, String title, String artist) {
        if (title == null || title.isBlank() || !ATTEMPTED.add(key)) return;
        looking = true;
        FETCH.submit(() -> {
            try {
                String url = "https://lrclib.net/api/search?track_name=" + encode(title)
                    + "&artist_name=" + encode(artist == null ? "" : artist);
                HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6)).build();
                HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .header("User-Agent", "ClutchClient/1.0 (Minecraft launcher)")
                    .header("Accept", "application/json")
                    .timeout(Duration.ofSeconds(8))
                    .GET()
                    .build();
                String body = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).body();
                String lyrics = extract(body, "syncedLyrics");
                boolean synced = lyrics != null;
                if (lyrics == null || lyrics.isBlank()) {
                    lyrics = extract(body, "plainLyrics");
                }
                if (lyrics == null || lyrics.isBlank()) return;
                Path directory = directory();
                Files.createDirectories(directory);
                StringBuilder out = new StringBuilder();
                String name = slug(title);
                if (synced) {
                    // Re-emit as standard LRC so the parser handles it.
                    for (String line : lyrics.split("\r?\n")) out.append(line).append('\n');
                } else {
                    out.append("[ar:").append(artist == null ? "" : artist).append("]\n");
                    out.append("[ti:").append(title).append("]\n");
                    for (String line : lyrics.split("\r?\n")) out.append(line).append('\n');
                }
                Path target = directory.resolve((name.isEmpty() ? "track" : name) + ".lrc");
                Files.writeString(target, out.toString(), StandardCharsets.UTF_8);
                loadedKey = "";
            } catch (Throwable error) { MacLog.once("MacLyrics", error);
                // Offline or no match: the view keeps its empty state.
            } finally {
                looking = false;
            }
        });
    }

    private static String encode(String value) {
        return URLEncoder.encode(value == null ? "" : value, StandardCharsets.UTF_8);
    }

    /** Pulls a JSON string field out of a small response without a parser. */
    private static String extract(String json, String field) {
        if (json == null) return null;
        String needle = "\"" + field + "\":";
        int at = json.indexOf(needle);
        if (at < 0) return null;
        int start = json.indexOf('"', at + needle.length());
        if (start < 0) return null;
        StringBuilder out = new StringBuilder();
        for (int i = start + 1; i < json.length(); i++) {
            char ch = json.charAt(i);
            if (ch == '\\' && i + 1 < json.length()) {
                char next = json.charAt(++i);
                switch (next) {
                    case 'n' -> out.append('\n');
                    case 'r' -> out.append('\r');
                    case 't' -> out.append('\t');
                    case 'u' -> {
                        if (i + 4 < json.length()) {
                            try {
                                out.append((char) Integer.parseInt(json.substring(i + 1, i + 5), 16));
                                i += 4;
                            } catch (NumberFormatException error) { MacLog.once("MacLyrics", error);
                            }
                        }
                    }
                    default -> out.append(next);
                }
            } else if (ch == '"') {
                break;
            } else {
                out.append(ch);
            }
        }
        return out.toString();
    }

    private static void parse(String content, String name) {
        source = name;
        List<Line> parsed = new ArrayList<>();
        boolean sawTimestamps = false;
        for (String raw : content.split("\r?\n")) {
            String line = raw.trim();
            if (line.isEmpty()) continue;
            // Metadata tags such as [ar:...], [ti:...], [offset:...]
            if (line.startsWith("[") && line.indexOf(']') == line.indexOf('[') + 4
                && !Character.isDigit(line.charAt(Math.min(1, line.length() - 1)))) {
                continue;
            }
            long at = -1L;
            String text = line;
            while (text.startsWith("[")) {
                int close = text.indexOf(']');
                if (close < 0) break;
                String tag = text.substring(1, close);
                long millis = parseTimestamp(tag);
                if (millis >= 0L) {
                    at = millis;
                    sawTimestamps = true;
                }
                text = text.substring(close + 1).trim();
            }
            if (text.isEmpty()) continue;
            parsed.add(new Line(Math.max(0L, at), text));
        }
        parsed.sort((a, b) -> Long.compare(a.atMillis(), b.atMillis()));
        lines = parsed;
        unsynced = !sawTimestamps;
    }

    /** Parses {@code mm:ss.xx} or {@code hh:mm:ss.xx} into milliseconds. */
    private static long parseTimestamp(String tag) {
        String value = tag.trim();
        String[] parts = value.split(":");
        if (parts.length < 2) return -1L;
        try {
            long total = 0L;
            for (int i = 0; i < parts.length - 1; i++) {
                total = total * 60L + Long.parseLong(parts[i].trim());
            }
            String last = parts[parts.length - 1].replace(',', '.').trim();
            double seconds = Double.parseDouble(last);
            total = total * 60L + (long) seconds;
            long millis = Math.round((seconds - Math.floor(seconds)) * 1000.0);
            return total * 1000L + millis;
        } catch (NumberFormatException error) { MacLog.once("MacLyrics", error);
            return -1L;
        }
    }

    public static boolean available() {
        return !lines.isEmpty();
    }

    public static boolean synced() {
        return available() && !unsynced;
    }

    public static List<Line> lines() {
        return lines;
    }

    public static String source() {
        return source;
    }

    /** Index of the active line for a playback position, or -1 before the first. */
    public static int activeIndex(long positionMillis) {
        int index = -1;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).atMillis() <= positionMillis) index = i;
            else break;
        }
        return index;
    }

    /** 0..1 progress within the active line, for a karaoke-style highlight. */
    public static float lineProgress(long positionMillis) {
        int index = activeIndex(positionMillis);
        if (index < 0 || index + 1 >= lines.size()) return index >= 0 ? 1.0F : 0.0F;
        long start = lines.get(index).atMillis();
        long end = lines.get(index + 1).atMillis();
        if (end <= start) return 1.0F;
        return MacAnim.clamp((positionMillis - start) / (float) (end - start));
    }

    /** Writes a starter {@code .lrc} so the feature is discoverable. */
    public static void ensureExample() {
        try {
            Path dir = directory();
            Files.createDirectories(dir);
            Path readme = dir.resolve("README.txt");
            if (Files.exists(readme)) return;
            Files.writeString(readme, """
                Clutch lyrics
                =============

                Drop .lrc or .txt files in this folder to show lyrics in the
                Now Playing view. Name a file after the track title (lowercase,
                spaces replaced with underscores), for example:

                    the_midnight_verse.lrc
                    the_midnight_verse_artist_name.lrc

                Synced .lrc example:

                    [00:12.40] First line
                    [00:16.05] Second line
                    [00:20.90] Chorus

                Plain .txt files are shown unsynced.
                """, StandardCharsets.UTF_8);
        } catch (IOException error) { MacLog.once("MacLyrics", error);
            // Lyrics are optional; never surface an error to the player.
        }
    }
}
