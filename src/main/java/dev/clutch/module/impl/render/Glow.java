package dev.clutch.module.impl.render;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Formatting;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.mixin.EntityFlagAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Up;

@ModuleAnnotation(
   name = "Glow",
   category = Category.RENDER,
   desc = "Outlines players and mobs in the theme color"
)
@Environment(EnvType.CLIENT)
public class Glow extends Module {
   private static final String TEAM_NAME = "clutch_glow";

   public final ModeSetting colorMode = new ModeSetting(this, "Color", "Theme", "Custom", "Rainbow");
   public final Tf customColor = new Tf(this, "Color", new Color(246, 124, 180).getRGB())
      .setVisible(() -> this.colorMode.is("Custom"));
   public final BooleanSetting self = new BooleanSetting(this, "Self", true);
   public final BooleanSetting players = new BooleanSetting(this, "Players", true);
   public final BooleanSetting monsters = new BooleanSetting(this, "Monsters", true);
   public final BooleanSetting animals = new BooleanSetting(this, "Animals", false);

   private final Map<Integer, String> glowed = new HashMap<>();
   private final Map<String, String> prevTeam = new HashMap<>();
   private Formatting lastColor = null;

   public Glow() {
      super();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.clearAll();
   }

   private int resolveArgb() {
      if (this.colorMode.is("Rainbow")) {
         return Up.rainbow(10, 0, 0.85F, 1.0F, 1.0F);
      }
      if (this.colorMode.is("Custom")) {
         Integer v = this.customColor.getValue();
         return v == null ? Up.client() : v;
      }
      return Up.client();
   }

   private static Formatting nearestFormatting(int argb) {
      int r = argb >> 16 & 255;
      int g = argb >> 8 & 255;
      int b = argb & 255;
      Formatting best = Formatting.WHITE;
      double bestD = Double.MAX_VALUE;
      for (Formatting f : Formatting.values()) {
         if (!f.isColor()) continue;
         Integer cv = f.getColorValue();
         if (cv == null) continue;
         int fr = cv >> 16 & 255;
         int fg = cv >> 8 & 255;
         int fb = cv & 255;
         double d = (double) ((fr - r) * (fr - r) + (fg - g) * (fg - g) + (fb - b) * (fb - b));
         if (d < bestD) {
            bestD = d;
            best = f;
         }
      }
      return best;
   }

   private boolean shouldGlow(Entity entity) {
      if (!(entity instanceof LivingEntity)) return false;
      if (entity instanceof ArmorStandEntity) return false;
      if (!entity.isAlive() || entity.isRemoved()) return false;
      if (entity == EventItemUse.player) return this.self.getValue();
      if (entity instanceof PlayerEntity) return this.players.getValue();
      if (entity instanceof HostileEntity) return this.monsters.getValue();
      return this.animals.getValue();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.clearAll();
         return;
      }

      Scoreboard scoreboard;
      try {
         scoreboard = EventItemUse.world.getScoreboard();
      } catch (Exception e) {
         return;
      }
      if (scoreboard == null) return;

      Team team = scoreboard.getTeam(TEAM_NAME);
      if (team == null) {
         try {
            team = scoreboard.addTeam(TEAM_NAME);
         } catch (Exception e) {
            return;
         }
      }

      Formatting fmt = nearestFormatting(this.resolveArgb());
      if (fmt != this.lastColor) {
         try {
            team.setColor(fmt);
         } catch (Exception e) {
         }
         this.lastColor = fmt;
      }

      Set<Integer> seen = new HashSet<>();
      try {
         for (Entity entity : EventItemUse.world.getEntities()) {
            if (!this.shouldGlow(entity)) continue;
            // Respect glow from other sources (e.g. spectral arrows).
            if (!this.glowed.containsKey(entity.getId()) && entity.isGlowing()) continue;
            seen.add(entity.getId());
            // NOTE: setGlowing(true) does nothing on the client in 1.21.11
            // (Entity.isGlowing reads tracker flag 6, but setGlowing writes
            // back its current value). Drive the flag directly instead.
            try {
               if (!entity.isGlowing()) {
                  ((EntityFlagAccessor) entity).clutch$setFlag(6, true);
               }
            } catch (Exception e) {
               continue;
            }
            String holder;
            try {
               holder = entity.getNameForScoreboard();
            } catch (Exception e) {
               continue;
            }
            Team cur = null;
            try {
               cur = entity.getScoreboardTeam();
            } catch (Exception e) {
            }
            if (cur != team) {
               if (!this.prevTeam.containsKey(holder)) {
                  String prevName = null;
                  try {
                     prevName = cur == null ? null : cur.getName();
                  } catch (Exception e) {
                  }
                  this.prevTeam.put(holder, prevName);
               }
               try {
                  scoreboard.addScoreHolderToTeam(holder, team);
               } catch (Exception e) {
               }
            }
            this.glowed.put(entity.getId(), holder);
         }
      } catch (Exception e) {
      }

      for (Integer id : new HashSet<>(this.glowed.keySet())) {
         if (!seen.contains(id)) {
            this.restoreEntity(id);
         }
      }
   }

   private void restoreEntity(Integer id) {
      String holder = this.glowed.remove(id);
      if (holder == null) return;
      try {
         if (EventItemUse.world != null) {
            Entity entity = EventItemUse.world.getEntityById(id);
            if (entity != null) {
               try {
                  ((EntityFlagAccessor) entity).clutch$setFlag(6, false);
               } catch (Exception e) {
               }
            }
            Scoreboard scoreboard = EventItemUse.world.getScoreboard();
            if (scoreboard != null) {
               Team glow = scoreboard.getTeam(TEAM_NAME);
               if (glow != null) {
                  scoreboard.removeScoreHolderFromTeam(holder, glow);
               }
               String prev = this.prevTeam.remove(holder);
               if (prev != null) {
                  Team prevTeam = scoreboard.getTeam(prev);
                  if (prevTeam != null) {
                     scoreboard.addScoreHolderToTeam(holder, prevTeam);
                  }
               }
            } else {
               this.prevTeam.remove(holder);
            }
         } else {
            this.prevTeam.remove(holder);
         }
      } catch (Exception e) {
      }
   }

   private void clearAll() {
      try {
         for (Integer id : new HashSet<>(this.glowed.keySet())) {
            this.restoreEntity(id);
         }
         this.glowed.clear();
         this.prevTeam.clear();
         if (EventItemUse.world != null) {
            Scoreboard scoreboard = EventItemUse.world.getScoreboard();
            if (scoreboard != null) {
               Team team = scoreboard.getTeam(TEAM_NAME);
               if (team != null) {
                  scoreboard.removeTeam(team);
               }
            }
         }
      } catch (Exception e) {
      }
      this.lastColor = null;
   }
}
