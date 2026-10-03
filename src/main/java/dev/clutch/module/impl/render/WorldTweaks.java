package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.LightmapTextureManager;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventRender2D;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "World Tweaks",
   desc = "Minor world rendering tweaks",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class WorldTweaks extends Module {
   public Tf tintColor;
   public BooleanSetting changeWorldColor;
   public ModeSetting worldColorMode;
   public SliderSetting fog;
   public Tf worldColor;
   public SliderSetting time;
   public BooleanSetting times = new BooleanSetting(this, "Change time", true);
   public BooleanSetting fogs = new BooleanSetting(this, "Change fog", true);
   public ModeSetting typeColor;

   public int getWorldColor() {

      return this.worldColorMode.is("Theme") ? Up.getClientColor1(1) : this.worldColor.getValue();
   }

   public int getColor() {
      if (this.typeColor.is("Theme")) {
         int v3 = Up.getClientColor1(1);

         return v3;
      } else {
         Integer result = this.tintColor.getValue();

         return result;
      }
   }

   public static WorldTweaks get() {

      return Uq.get(WorldTweaks.class);
   }

   public WorldTweaks() {
      this.time = new SliderSetting(this, "Time", 12.0F, 0.0F, 24.0F, 1.0F).setVisible(() -> {

         return this.times.getValue();
      });
      this.fog = new SliderSetting(this, "Fog distance", 100.0F, 2.0F, 200.0F, 1.0F)
         .setVisible(() -> {
            Boolean result = this.fogs.getValue();

            return result;
         });
      this.typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
      this.tintColor = new Tf(this, "Color", -16711681).setVisible(() -> this.typeColor.is("Custom"));
      this.changeWorldColor = new BooleanSetting(this, "World color", false);
      this.worldColorMode = new ModeSetting(this, "World color mode", "Theme", "Custom").setVisible(() -> {

         return this.changeWorldColor.getValue();
      });
      this.worldColor = new Tf(this, "Lighting color", -1).setVisible(() -> {
         if (this.changeWorldColor.getValue()) {

            if (this.worldColorMode.is("Custom")) {
               return true;
            }
         }

         return false;
      });
   }

   public boolean usesWorldColor() {

      return this.isEnabled() && this.changeWorldColor.getValue();
   }

   @EventTarget
   public void onFog(EventRender2D e) {
      Boolean result = this.fogs.getValue();

      if (result) {
         e.setDistance(this.fog.getValue());
         e.setColor(this.getColor());
         e.cancel();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (EventItemUse != null) {

         if (EventItemUse.gameRenderer != null) {
            LightmapTextureManager v1 = EventItemUse.gameRenderer.getLightmapTextureManager();
            if (v1 != null) {
               v1.tick();

               
            }
         }
      }
   }

   
}
