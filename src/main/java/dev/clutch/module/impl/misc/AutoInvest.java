package dev.clutch.module.impl.misc;

import java.util.Iterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Oq;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Invest",
   desc = "Automatic clan investments by bind or auto threshold",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoInvest extends Module {
   private int f931;
   public final SliderSetting autoPercent;
   public final ModeSetting mode = new ModeSetting(this, "Mode", "Bind", "Auto");
   public final StringSetting triggerAmount;
   public final SettingVisibility investKey = new SettingVisibility(this, "Invest key", -1).setVisible(() -> {

      boolean result = this.mode.is("Bind");

      return result;
   });
   public final SliderSetting bindPercent = new SliderSetting(this, "% of balance (Bind)", 50.0F, 1.0F, 100.0F, 1.0F)
      .setVisible(() -> {
         Boolean result = this.mode.is("Bind");

         return result;
      });

   private int m1183() {
      if (EventItemUse.world != null && EventItemUse.player != null) {
         Scoreboard v1 = EventItemUse.world.getScoreboard();
         ScoreboardObjective v2 = v1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (v2 == null) {
            return -1;
         } else {
            Iterator v3 = v1.getScoreboardEntries(v2).iterator();

            int v6;
            do {
               boolean result = v3.hasNext();

               if (!result) {
                  return -1;
               }

               ScoreboardEntry v4 = (ScoreboardEntry)v3.next();
               String v5 = Team.decorateName(v1.getScoreHolderTeam(v4.owner()), v4.name()).getString();
               // NOTE: original called missing this.m1184(String); m888 parses a balance line identically
               v6 = this.m888(v5);
            } while (v6 <= 0);

            return v6;
         }
      } else {
         return -1;
      }
   }

   @EventTarget
   public void onKey(EventPostMotion e) {
      if (EventItemUse.player != null && e.getKey() != -1) {
         if (this.mode.is("Bind")) {
            if (e.getKey() == this.investKey.get()) {
               int v2 = this.m1183();
               if (v2 <= 0) {
                  this.m1185("§cFailed to detect balance!");
                  return;
               }

               float result = (float)v2;
               float temp1 = this.bindPercent.getValue() / 100.0F;

               int v3 = (int)(result * temp1);
               if (v3 <= 0) {
                  this.m1185("§cInvest sum = 0!");
                  return;
               }

               EventItemUse.player.networkHandler.sendChatCommand("clan invest " + v3);
               int v6 = this.bindPercent.getValue().intValue();
               this.m1185("§aInvested §f" + v3 + " §acoins (" + v6 + "% of " + v2 + ")");
            }
         }
      }
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (this.mode.is("Auto")) {
            if (this.f931 > 0) {
               this.f931--;
            } else {

               int v2 = this.m1183();
               if (v2 > 0) {
                  int v3;
                  try {
                     String v4 = this.triggerAmount.getValue().trim();
                     v3 = v4.isEmpty() ? 0 : Integer.parseInt(v4);
                  } catch (NumberFormatException v12) {
                     return;
                  }

                  if (v2 >= v3) {
                     int v13 = (int)((float)v2 * (this.autoPercent.getValue() / 100.0F));
                     if (v13 > 0) {

                        EventItemUse.player.networkHandler.sendChatCommand("clan invest " + v13);
                        int v7 = this.autoPercent.getValue().intValue();
                        this.m1185(
                           "§aAuto-invest: §f" + v13 + " §acoins (" + v7 + "% of " + v2 + ")"
                        );
                        this.f931 = 100;
                     }
                  }
               }
            }
         }
      }
   }

   private int m888(String line) {

      if (line == null) {
         return -1;
      } else {
         String v2 = line.replaceAll("§.", "").replaceAll("[\\u00A7].", "").toLowerCase();

               if (!v2.contains("balance") && !v2.contains("coins")) {
                  return -1;
               } else {
                  String v3 = v2.replaceAll("[^0-9]", "");
                  if (v3.isEmpty()) {
                     return -1;
                  } else {
                     try {
                        return Integer.parseInt(v3);
                     } catch (NumberFormatException v8) {
                        return -1;
                     }
                  }
               }
      }
      }

   @Override
   public void onDisable() {
      this.f931 = 0;

      super.onDisable();
      
   }

   private void m1185(String text) {

      StringBuilder v6 = new StringBuilder();

      ChatUtil.addChatMessage(v6.append("§6[AutoInvest] ").append((Object)text).toString());
      Oq.send(text, Oq.Qq.INFO);
   }

   public AutoInvest() {
      this.triggerAmount = new StringSetting(this, "Coin trigger", "10000000").setVisible(() -> {

         return this.mode.is("Auto");
      });
      this.autoPercent = new SliderSetting(this, "% of balance (Auto)", 50.0F, 1.0F, 100.0F, 1.0F)
         .setVisible(() -> {

            return this.mode.is("Auto");
         });
      this.f931 = 0;
   }

   
}
