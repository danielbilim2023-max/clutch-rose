package dev.clutch.ui.mac;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * One logger for the macOS desktop, with per-site rate limiting so a failure
 * inside a per-frame render path can never spam the log. Replaces the package's
 * silent {@code catch (…) {}} blocks: nothing fails quietly any more, but
 * nothing floods either.
 */
@Environment(EnvType.CLIENT)
public final class MacLog {
    private static final Logger LOGGER = LoggerFactory.getLogger("clutch-desktop");
    private static final Set<String> REPORTED = ConcurrentHashMap.newKeySet();

    private MacLog() {}

    /** Logs the first failure per site, then stays quiet. */
    public static void once(String site, Throwable error) {
        if (site == null || !REPORTED.add(site)) return;
        LOGGER.error("[{}] {}", site, describe(error));
    }

    /** Logs at debug level, rate limited the same way. */
    public static void soft(String site, Throwable error) {
        if (site == null || !REPORTED.add(site)) return;
        LOGGER.warn("[{}] {}", site, describe(error));
    }

    /** Number of distinct failures seen this session (diagnostics). */
    public static int failureSites() {
        return REPORTED.size();
    }

    private static String describe(Throwable error) {
        if (error == null) return "unknown error";
        String message = error.getMessage();
        return error.getClass().getSimpleName() + (message == null ? "" : ": " + message);
    }
}
