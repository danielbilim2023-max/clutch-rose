package dev.clutch.module.impl.display.interfaceimpl;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public enum nh {
   SOUNDCLOUD(
      "SoundCloud",
      Identifier.of("client", "textures/music/soundcloud.png"),
      new Color(255, 85, 0)
   ),
   OTHER("Music", null, new Color(255, 125, 165)),
   YANDEX_MUSIC(
      "Yandex Music",
      Identifier.of("client", "textures/music/yandex.png"),
      new Color(255, 204, 0)
   ),
   TELEGRAM(
      "Telegram",
      Identifier.of("client", "textures/music/telegram.png"),
      new Color(42, 171, 238)
   ),
   SPOTIFY(
      "Spotify",
      Identifier.of("client", "textures/music/spotify.png"),
      new Color(30, 215, 96)
   );

   private final Identifier f505;
   private final String displayName;
   private final Color f506;

   public int getAlphaColor(float alpha) {

      int v2 = (int)Math.max(0.0F, Math.min(255.0F, 32.0F * alpha));
      return Up.getColor(this.f506.getRed(), this.f506.getGreen(), this.f506.getBlue(), v2);
   }

   public String getDisplayName() {

      return this.displayName;
   }

   public int getBorderColor(float alpha) {

      int v2 = (int)Math.max(0.0F, Math.min(255.0F, 75.0F * alpha));
      return Up.getColor(this.f506.getRed(), this.f506.getGreen(), this.f506.getBlue(), v2);
   }

   public int getColor(float alpha) {
      int v2 = (int)Math.max(0.0F, Math.min(255.0F, (float)this.f506.getAlpha() * alpha));

      return Up.getColor(this.f506.getRed(), this.f506.getGreen(), this.f506.getBlue(), v2);
   }

   private nh(String displayName, Identifier icon, Color brandColor) {
      this.displayName = displayName;
      this.f505 = icon;
      this.f506 = brandColor;
   }

   public Identifier getIcon() {
      return this.f505;
   }

   public Color getBrandColor() {


      return this.f506;
   }

   public static nh detect(IMediaSession session, MediaInfo info) {
      String v2 = session != null && session.getOwner() != null ? session.getOwner().toLowerCase().trim() : "";
      String v3 = info != null && info.getTitle() != null ? info.getTitle().toLowerCase().trim() : "";
      String v4 = info != null && info.getArtist() != null ? info.getArtist().toLowerCase().trim() : "";
      if (!v2.contains("spotify") && !v3.contains("spotify") && !v4.contains("spotify")) {
         if (!v2.contains("yandex")
            && !v2.contains("yandex")
            && !v3.contains("yandex music")
            && !v3.contains("yandex music")
            && !v3.contains("yandex.music")) {

            if (!v3.contains("music.yandex")
               && !v4.contains("yandex music")
               && !v4.contains("yandex music")
               && !v4.contains("yandex")
               && !v4.contains("yandex")) {
               if (!v2.contains("telegram") && !v3.contains("telegram") && !v4.contains("telegram")) {
                  if (!v2.contains("soundcloud")
                     && !v3.contains("soundcloud")
                     && !v3.contains("on soundcloud")
                     && !v4.contains("soundcloud")
                     && !v2.contains("ypvlskddcnazfc23nngp4pv5c4")
                     && !v2.contains("eikjhbkpemdappjfcmdeeeamdpkgabmk")) {
                     boolean v5 = v2.contains("brave")
                        || v2.contains("chrome")
                        || v2.contains("msedge")
                        || v2.contains("edge")
                        || v2.contains("firefox")
                        || v2.contains("opera")
                        || v2.contains("vivaldi")
                        || v2.contains("browser");
                     if (v5) {
                        boolean v6 = v3.contains("youtube")
                           || v4.contains("youtube")
                           || v3.contains("youtu.be")
                           || v3.contains("vk.com")
                           || v3.contains("vk")
                           || v4.contains("vk");
                        if (!v6 && (v2.contains("brave") || v2.contains("ypvl") || !v3.isEmpty() || !v4.isEmpty())) {
                           return SOUNDCLOUD;
                        }
                     }

                     return OTHER;
                  }

                  return SOUNDCLOUD;
               }

               return TELEGRAM;
            }
         }

         return YANDEX_MUSIC;
      } else {
         return SPOTIFY;
      }
   }
}
