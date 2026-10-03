package dev.clutch.utils;

import java.util.Iterator;
import java.util.Objects;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.StringUtils;
import dev.clutch.utils.helper.Wu;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventStep;

@Environment(EnvType.CLIENT)
public final class ItemUtil implements IMinecraft {
   public static boolean pvpEnd;
   public static int anarchy;
   public static String server = "Local   ";
   private static final Wu pvpWatch = new Wu();
   public static long timestamp;
   public static float TPS = 20.0F;

   @Generated
   public static int getAnarchy() {
      int v0 = -2091234488;

      return anarchy;
   }

   private static String m1600() {
      if (!nullCheck() && EventItemUse.getNetworkHandler() != null && EventItemUse.getNetworkHandler().getServerInfo() != null && EventItemUse.getNetworkHandler().getBrand() != null) {
         String v0 = EventItemUse.getNetworkHandler().getServerInfo().address.toLowerCase();

         String v1 = EventItemUse.getNetworkHandler().getBrand().toLowerCase();
         if (v1.contains("botfilter")) {
            return "FunTime";
         } else if (v1.contains("§6spooky§ccore")) {
            return "SpookyTime";
         } else if (v1.contains("holyworld") || v1.contains("vk.com/idwok")) {
            return "HolyWorld";
         } else {
            return v0.contains("reallyworld") ? "ReallyWorld" : v0;
         }
      } else {
         return "Vanilla";
      }
   }

   public static boolean isPvpMessage(String text) {
      if (text != null && !text.isEmpty()) {
         if (!text.contains("entered combat") && !text.contains("combat mode")) {

            if (!text.contains("in combat")) {

               if (!text.contains("entered combat") && !text.contains("combat enter") && !text.contains("enter pvp") && !text.contains("pvp mode")) {

                  if (!text.contains("pvp mode") && !text.contains("combat log")) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void tick() {
      anarchy = m1601();
      server = m1600();

      pvpEnd = m1602();
      if (inPvp()) {
         pvpWatch.reset();
      }
   }

   private static boolean m1602() {
      if (!nullCheck() && EventItemUse.inGameHud != null) {
         BossBarHud result = EventItemUse.inGameHud.getBossBarHud();

         if (result != null) {
            return EventItemUse.inGameHud.getBossBarHud().bossBars.values().stream().map(c -> {
               Text var10000x = c.getName();

               return var10000x.getString().toLowerCase();
            }).anyMatch(s -> (s.contains("pvp") || s.contains("pvp") || s.contains("of combat")) && (s.contains("0") || s.contains("1")));
         }
      }

      return false;
   }

   public static boolean nullCheck() {
      if (EventItemUse.player != null) {
         int v1 = -2007382160;

         if (EventItemUse.world != null) {
            return false;
         }
      }

      return true;
   }

   @Generated
   public static boolean isPvpEnd() {
      int v0 = 266117446;

      return pvpEnd;
   }

   public static String getPvpBossBarText() {
      if (!nullCheck() && EventItemUse.inGameHud != null && EventItemUse.inGameHud.getBossBarHud() != null) {

         Iterator v0 = EventItemUse.inGameHud.getBossBarHud().bossBars.values().iterator();

         String v2;
         while (true) {
            if (!v0.hasNext()) {
               return null;
            }

            ClientBossBar v1 = (ClientBossBar)v0.next();
            v2 = v1.getName().getString();
            String v3 = v2.toLowerCase();
            if (v3.contains("pvp") || v3.contains("pvp") || v3.contains("combat mode") || v3.contains("in combat") || v3.contains("combat:")) {
               break;
            }

            if (v3.contains("combat")) {
               
               break;
            }
         }

         return v2.trim();
      } else {
         return null;
      }
   }

   public static boolean inPvp() {
      boolean result = nullCheck();

      if (!result && EventItemUse.inGameHud != null) {

         if (EventItemUse.inGameHud.getBossBarHud() != null) {
            BossBarHud v3 = EventItemUse.inGameHud.getBossBarHud();

            return v3.bossBars.values().stream().map(c -> {
               String var10000x = c.getName().getString();

               return var10000x.toLowerCase();
            }).anyMatch(s -> {
               if (!s.contains("pvp")) {

                  if (!s.contains("pvp") && !s.contains("combat mode")) {

                     if (!s.contains("in combat")) {

                        if (!s.contains("combat:") && !s.contains("combat")) {
                           return false;
                        }
                     }
                  }
               }

               return true;
            });
         }
      }

      return false;
   }

   public static String getWorldType() {
      return EventItemUse.world.getRegistryKey().getValue().getPath();
   }

   public static String getPvpTitle() {
      String v0 = getPvpBossBarText();
      if (v0 != null && !v0.isEmpty()) {

         return v0;
      } else {
         return "Combat mode";
      }
   }

   public static boolean isHolyWorld() {

      return server.equals("HolyWorld");
   }

   @Generated
   private ItemUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean isReallyWorld() {
      return server.equals("ReallyWorld");
   }

   private static int m1601() {
      Scoreboard v0 = EventItemUse.world.getScoreboard();
      ScoreboardObjective v1 = v0.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      String v2 = server;
      switch (v2) {
         case "FunTime":
            if (v1 != null) {
               String[] v10 = v1.getDisplayName().getString().split("-");
               if (v10.length > 1) {
                  return Integer.parseInt(v10[1]);
               }
            }
            break;
         case "HolyWorld":

            for (ScoreboardEntry v5 : v0.getScoreboardEntries(v1)) {
               String v6 = Team.decorateName(v0.getScoreHolderTeam(v5.owner()), v5.name()).getString();
               if (!v6.isEmpty()) {
                  String v7 = StringUtils.substringBetween(v6, "#", " -◆-");
                  if (v7 != null && !v7.isEmpty()) {
                     return Integer.parseInt(v7.replace(" 1.20", ""));
                  }
               }
            }
      }

      return -1;
   }

   public static boolean isVanilla() {
      return server.equals("Vanilla");
   }

   public static void packet(EventStep e) {
      Packet result = e.getPacket();
      Objects.requireNonNull(result);
      Object v1 = result;
      switch (v1) {
         case WorldTimeUpdateS2CPacket v3:
            long v9 = System.nanoTime();
            float v11 = 20.0F;
            float v12 = v11 * (1.0E9F / (float)(v9 - timestamp));

            float v7 = v12;
            TPS = MathHelper.clamp(v7, 0.0F, v11);
            timestamp = v9;
            break;
         case GameMessageS2CPacket v4:
            String v10 = v4.content().getString().toLowerCase();
            if (isPvpMessage(v10)) {
               pvpWatch.reset();
            }
            break;
         case OverlayMessageS2CPacket v5:
            String v6 = v5.text().getString().toLowerCase();
            if (isPvpMessage(v6)) {
               pvpWatch.reset();
            }
            break;
         default:
            break;
      }
   }

   public static boolean isPvp() {
      if (pvpWatch.finished(1500.0)) {

         if (!inPvp()) {
            return false;
         }
      }

      return true;
   }

   public static boolean isFunTime() {

      return server.equals("FunTime");
   }

   public static boolean isCopyTime() {
      int v0 = 1617145408;

      return server.equals("SpookyTime");
   }

   
}
