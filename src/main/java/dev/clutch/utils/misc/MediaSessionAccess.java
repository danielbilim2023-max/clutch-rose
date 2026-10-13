package dev.clutch.utils.misc;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

public final class MediaSessionAccess {
   private static final boolean WINDOWS = System.getProperty("os.name", "")
      .toLowerCase(Locale.ROOT)
      .startsWith("windows");
   private static final AtomicBoolean WINDOWS_WARNING_REPORTED = new AtomicBoolean();

   private MediaSessionAccess() {
   }

   public static boolean isSupported() {
      if (WINDOWS) {
         if (WINDOWS_WARNING_REPORTED.compareAndSet(false, true)) {
            System.err.println("[Clutch Media] Windows media-session polling is disabled to prevent a native crash.");
         }
         return false;
      }
      return true;
   }

   public static List<IMediaSession> getMediaSessions() {
      if (!isSupported()) {
         return List.of();
      }

      try {
         List<IMediaSession> sessions = MediaPlayerInfo.Instance.getMediaSessions();
         return sessions == null ? List.of() : sessions;
      } catch (Throwable ignored) {
         return List.of();
      }
   }
}
