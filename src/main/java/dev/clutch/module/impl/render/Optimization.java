package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

import dev.clutch.module.setting.Setting;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.utils.IMinecraft;
@ModuleAnnotation(
   name = "Optimization",
   desc = "Full client optimization for high stable FPS",
   category = Category.RENDER,
   autoEnabled = true
)
@Environment(EnvType.CLIENT)
public class Optimization extends Module {
   public static volatile boolean optParticles = true;
   public BooleanSetting sBlur = new BooleanSetting("Blur and render", true);
   public static volatile boolean optFrustum = true;
   public BooleanSetting sSmartTicks;
   public static volatile boolean optGc = true;
   public BooleanSetting sNameTagsArmor;
   public static volatile boolean optFontCache = true;
   public BooleanSetting sEntityLimit;
   public BooleanSetting sRaycasts;
   public BooleanSetting sFastProj;
   public BooleanSetting sFontCache;
   public BooleanSetting sFrustum;
   public static volatile boolean optNameTagsArmor = true;
   public BooleanSetting sNameTags;
   public static volatile boolean optNameTags = true;
   public BooleanSetting sFastDraw;
   public static volatile boolean optBlur = true;
   public static volatile boolean optGlow = true;
   public static volatile boolean optFastProj = true;
   public static volatile boolean optFastDraw = true;
   public BooleanSetting sEntities = new BooleanSetting("Entity search", true);
   public static volatile boolean optEntityLimit = true;
   public static volatile boolean active = true;
   public BooleanSetting sGc;
   public MultiSetting features;
   public static volatile boolean optScoreboard = true;
   public BooleanSetting sParticles;
   public static volatile boolean optEntities = true;
   private static Optimization f711;
   public static volatile boolean optSmartTicks = true;
   public BooleanSetting sScoreboard;
   public BooleanSetting sGlow;
   public static volatile boolean optRaycasts = true;
   public static volatile boolean performanceMode = false;

   @Override
   public void onEnable() {
      super.onEnable();

      this.syncFlags();
   }

   public static Optimization get() {
      if (f711 == null) {

         f711 = Uq.get(Optimization.class);
      }

      return f711;
   }

   public void syncFlags() {
      boolean v1 = this.isEnabled();
      active = v1;
      if (!v1) {
         optBlur = false;
         optEntities = false;
         optRaycasts = false;
         optGc = false;
         optSmartTicks = false;
         optNameTags = false;
         optFrustum = false;
         optFastProj = false;
         optFontCache = false;
         optParticles = false;
         optNameTagsArmor = false;
         optGlow = false;
         optScoreboard = false;
         optEntityLimit = false;
         optFastDraw = false;
      } else {
         optBlur = this.sBlur.getValue();
         optEntities = this.sEntities.getValue();
         optRaycasts = this.sRaycasts.getValue();
         optGc = this.sGc.getValue();
         optSmartTicks = this.sSmartTicks.getValue();

         optNameTags = this.sNameTags.getValue();
         optFrustum = this.sFrustum.getValue();
         optFastProj = this.sFastProj.getValue();
         optFontCache = this.sFontCache.getValue();
         optParticles = this.sParticles.getValue();
         optNameTagsArmor = this.sNameTagsArmor.getValue();
         optGlow = this.sGlow.getValue();
         optScoreboard = this.sScoreboard.getValue();
         optEntityLimit = this.sEntityLimit.getValue();
         optFastDraw = this.sFastDraw.getValue();
      }
   }

   public static boolean isOptActive(String feature) {
      if (!active) {
         return false;
      } else if (feature != null && !feature.isEmpty()) {
         char v1 = feature.charAt(0);
         if (v1 != 1041 && v1 != 1073) {
            if (v1 != 1055 && v1 != 1087) {
               if (v1 != 1056 && v1 != 1088) {
                  label186:
                  if (v1 != 1057 && v1 != 1089) {
                     if (v1 != 1059) {

                        if (v1 != 1091) {
                           if (v1 != 1054 && v1 != 1086) {
                              if (v1 == 78 || v1 == 110) {
                                 return optNameTags;
                              }

                              if (v1 != 1060 && v1 != 1092) {
                                 if (v1 != 1050 && v1 != 1082) {
                                    if (v1 != 1051 && v1 != 1083) {
                                       if (v1 == 90 || v1 == 122) {
                                          return optFastDraw;
                                       }
                                       break label186;
                                    }

                                    if (feature.startsWith("Lim") || feature.startsWith("lim")) {
                                       return optParticles;
                                    }
                                    break label186;
                                 }

                                 if (feature.startsWith("Cache") || feature.startsWith("cache")) {
                                    return optFontCache;
                                 }
                                 break label186;
                              }

                              if (feature.startsWith("Frustum") || feature.startsWith("frustum")) {
                                 return optFrustum;
                              }
                              break label186;
                           }

                           if (feature.contains("Glow") || feature.contains("glow") || feature.contains("Glow") || feature.contains("glow")) {
                              return optGlow;
                           }

                           if (feature.contains("NameTag") || feature.contains("nametag")) {
                              return optNameTags;
                           }
                           break label186;
                        }
                     }

                     if (feature.startsWith("Smart ticks") || feature.startsWith("smart ticks")) {
                        return optSmartTicks;
                     }

                     if (feature.startsWith("Mult") || feature.startsWith("mult")) {
                        return optEntityLimit;
                     }
                  } else {
                     if (feature.startsWith("Lower") || feature.startsWith("lower")) {
                        return optGc;
                     }

                     if (feature.startsWith("Sorrow") || feature.startsWith("sorrow")) {
                        return optScoreboard;
                     }
                  }
               } else if (feature.startsWith("Rake") || feature.startsWith("rake")) {
                  return optRaycasts;
               }
            } else if (feature.startsWith("Search") || feature.startsWith("search")) {
               return optEntities;
            }
         } else {
            if (feature.startsWith("Blur") || feature.startsWith("blur")) {
               return optBlur;
            }

            if (feature.startsWith("Fast") || feature.startsWith("fast")) {
               return optFastProj;
            }

            if (feature.startsWith("Bronze") || feature.startsWith("bronze")) {
               return optNameTagsArmor;
            }
         }

         Optimization v2 = get();
         return v2 != null && v2.isEnabled() && v2.features.getValue(feature);
      } else {
         return true;
      }
   }

   @Override
   public void onDisable() {

      super.onDisable();
      this.syncFlags();
   }

   public Optimization() {
      this.sRaycasts = new BooleanSetting("Raycasts", true);
      this.sGc = new BooleanSetting("GC reduction", true);
      this.sSmartTicks = new BooleanSetting("Smart ticks", true);
      this.sNameTags = new BooleanSetting("NameTags optimization", true);
      this.sFrustum = new BooleanSetting("Entity frustum", true);
      this.sFastProj = new BooleanSetting("Fast projection", true);
      this.sFontCache = new BooleanSetting("Font cache", true);
      this.sParticles = new BooleanSetting("Particle limit", true);
      this.sNameTagsArmor = new BooleanSetting("Armor NameTags", true);
      this.sGlow = new BooleanSetting("Glow optimization", true);
      this.sScoreboard = new BooleanSetting("Scoreboard and health", true);
      this.sEntityLimit = new BooleanSetting("Smart entity limit", true);
      this.sFastDraw = new BooleanSetting("Zero-GC Draw", true);
      BooleanSetting[] temp5 = new BooleanSetting[15];
      temp5[0] = this.sBlur;
      temp5[1] = this.sEntities;
      temp5[2] = this.sRaycasts;
      temp5[3] = this.sGc;
      temp5[4] = this.sSmartTicks;
      temp5[5] = this.sNameTags;
      temp5[6] = this.sFrustum;
      temp5[7] = this.sFastProj;
      temp5[8] = this.sFontCache;
      temp5[9] = this.sParticles;
      temp5[10] = this.sNameTagsArmor;
      temp5[11] = this.sGlow;
      temp5[12] = this.sScoreboard;
      temp5[13] = this.sEntityLimit;
      temp5[14] = this.sFastDraw;
      for (BooleanSetting s : temp5) {
         s.onAction(this::syncFlags);
      }
      this.features = new MultiSetting(this, "Optimizations", temp5);
      f711 = this;
      this.syncFlags();
      this.features.onAction(this::syncFlags);
   }

   public static Frustum buildFrustum() {
      try {
         if (IMinecraft.EventItemUse.gameRenderer == null || IMinecraft.EventItemUse.options == null) return null;
         Camera camera = IMinecraft.EventItemUse.gameRenderer.getCamera();
         if (camera == null || !camera.isReady()) return null;
         Matrix4f rotation = new Matrix4f().rotation(camera.getRotation());
         Matrix4f projection = IMinecraft.EventItemUse.gameRenderer.getBasicProjectionMatrix(
            ((Integer) IMinecraft.EventItemUse.options.getFov().getValue()).floatValue());
         Frustum frustum = new Frustum(rotation, projection);
         Vec3d pos = camera.getCameraPos();
         frustum.setPosition(pos.x, pos.y, pos.z);
         return frustum;
      } catch (Exception e) {
         return null;
      }
   }

   public static boolean isOptActive() {

      return active;
   }

   
}
