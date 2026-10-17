package dev.clutch.utils;

import java.util.HashMap;
import java.util.Map;

/** Throttled stdout diagnostics for the first-person hand render chain. Shows in Prism logs. */
public final class HandLog {
   private HandLog() {
   }

   private static final Map<String, Long> LAST = new HashMap<>();

   public static synchronized void log(String key, long minIntervalMs, String msg) {
      long now = System.currentTimeMillis();
      Long prev = LAST.get(key);
      if (prev != null && now - prev < minIntervalMs) return;
      LAST.put(key, now);
      // stdout diagnostics disabled
   }
}
