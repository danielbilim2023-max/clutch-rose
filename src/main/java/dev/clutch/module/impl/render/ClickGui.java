package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.screen.SpatialGui;
import dev.clutch.theme.Theme;
import dev.clutch.theme.xo;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventMouseButton;
import dev.clutch.event.impl.EventMouseScroll;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Click Gui",
   category = Category.RENDER,
   key = 344,
   desc = "Lets you customize the client GUI look",
   autoEnabled = true,
   allowDisable = false
)
@Environment(EnvType.CLIENT)
public class ClickGui extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/ClickGui");
   public ModeSetting guiType = new ModeSetting(this, "Menu style", "Normal");
   public BooleanSetting spatial;
   public Sf openThemeEditor;
   public SliderSetting size;
   public SliderSetting spatialSize;
   public SliderSetting blurStrength;
   public MultiSetting effect;
   public BooleanSetting smoothAnimations;
   public BooleanSetting singleCategory;
   public SliderSetting glowIntensity;
   public BooleanSetting distortion;
   public BooleanSetting sound;

   @EventTarget
   public void onMouseButton(EventMouseButton event) {
      if (SpatialGui.isActive() && SpatialGui.handleMouseButton(event.getButton(), event.getAction())) {
         event.cancel();
      }
   }

   @EventTarget
   public void onScroll(EventMouseScroll event) {
      if (SpatialGui.isActive() && SpatialGui.handleScroll(event.getHorizontal(), event.getVertical())) {
         event.cancel();
      }
   }

   @EventTarget
   public void onKey(EventPostMotion event) {
      if (event.getKey() == this.getKey()) {
         LOGGER.info("[SpatialGui] TOGGLE_KEY key={} spatialSetting={} currentScreen={}", this.getKey(), this.spatial.getValue(), EventItemUse.currentScreen);
         if (this.spatial.getValue()) {
            SpatialGui.toggle();
         } else {
            EventItemUse.setScreen(Client.get().getClickGuiScreen());
         }
      }
   }

   public ClickGui() {
      BooleanSetting[] temp5 = new BooleanSetting[8];
      temp5[0] = new BooleanSetting("Gray background", false);
      temp5[1] = new BooleanSetting("Dim the background", true);
      temp5[2] = new BooleanSetting("Blur background", true);
      temp5[3] = new BooleanSetting("Shader", false);
      temp5[4] = new BooleanSetting("Particles", true);
      temp5[5] = new BooleanSetting("Scan lines", true);
      temp5[6] = new BooleanSetting("Glow", true);
      temp5[7] = new BooleanSetting("Dots", true);
      this.effect = new MultiSetting(this, "Effects", temp5);
      this.spatial = new BooleanSetting(this, "Spatial", false);
      this.spatial.onAction(() -> {
         if (!this.spatial.getValue()) {
            SpatialGui.close();
         }
      });
      this.size = new SliderSetting(this, "Size", 1.0F, 0.5F, 1.5F, 0.05F);
      this.spatialSize = new SliderSetting(this, "Spatial size", 1.0F, 0.5F, 1.5F, 0.05F);
      this.sound = new BooleanSetting(this, "Interface sounds", true);
      this.blurStrength = new SliderSetting(this, "Blur strength", 15.0F, 5.0F, 30.0F, 1.0F);
      this.glowIntensity = new SliderSetting(this, "Glow brightness", 1.0F, 0.0F, 2.0F, 0.1F);
      this.distortion = new BooleanSetting(this, "Glass distortion", false);
      this.smoothAnimations = new BooleanSetting(this, "Smooth animations", true);
      this.singleCategory = new BooleanSetting(this, "Single category", true);
      this.openThemeEditor = new Sf(
         this, "Open custom theme editor", () -> {
            if (EventItemUse.currentScreen instanceof ClickGuiScreen v0) {
               v0.openThemeEditor();
            }
         }
      );
      this.blurStrength.onAction(() -> {
         try {
            float result = this.blurStrength.getValue();

            float v1 = result;
            Theme v5 = xo.get().getActive();
            float temp2 = v1 / 5.0F;

            v5.setSlider(1, temp2);
            xo.get().saveTheme(xo.get().getActive());
         } catch (Exception v4) {
         }
      });
      this.distortion.onAction(() -> {
         try {
            xo.get().getActive().setBool(1, this.distortion.getValue());
            xo result = xo.get();
            Theme temp1 = xo.get().getActive();

            result.saveTheme(temp1);
         } catch (Exception v5) {
         }
      });
   }


}
