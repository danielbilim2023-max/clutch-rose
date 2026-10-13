package dev.clutch.module.impl.render;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.it;
import dev.clutch.event.impl.EventSync;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Shader Sky",
   category = Category.RENDER,
   desc = "Shader sky with blur or procedural shader"
)
@Environment(EnvType.CLIENT)
public class ShaderSky extends Module {
   public SliderSetting scale;
   public SliderSetting speed;
   public Tf color1;
   private static ShaderSky instance;
   public SliderSetting stars;
   public SliderSetting starAlpha;
   public SliderSetting twinkle;
   public SliderSetting parallax;
   public BooleanSetting vanillaSky;
   public BooleanSetting hideSunMoon;
   public BooleanSetting hideClouds;
   public BooleanSetting renderInEnd;
   public ModeSetting typeColor;
   public Tf color2;
   public ModeSetting mode;
   public SliderSetting intensity;
   public SliderSetting density;
   public SliderSetting brightness;

   public static int geteColor1() {
      if (getInstance().typeColor.is("Theme")) {
         return Up.getClientColor1(1);
      } else {
         Integer result = getInstance().color1.getValue();

         return result;
      }
   }

   @Generated
   public ModeSetting getMode() {
      return this.mode;
   }

   @Generated
   public BooleanSetting getVanillaSky() {

      return this.vanillaSky;
   }

   public ShaderSky() {
      String[] temp5 = new String[9];
      temp5[0] = "Aurora";
      temp5[1] = "Night";
      temp5[2] = "Snow";
      temp5[3] = "Sky";
      temp5[4] = "Star";
      temp5[5] = "Glow";
      temp5[6] = "Blur";
      temp5[7] = "Nebula";
      temp5[8] = "Stratus";
      this.mode = new ModeSetting(this, "Mode", temp5);
      this.intensity = new SliderSetting(this, "Strength", 1.0F, 0.1F, 1.0F, 0.05F);
      this.speed = new SliderSetting(this, "Speed", 1.0F, 0.1F, 3.0F, 0.1F);
      this.scale = new SliderSetting(this, "Scale", 1.1F, 0.45F, 3.0F, 0.05F);
      this.density = new SliderSetting(this, "Density", 1.0F, 0.2F, 2.0F, 0.05F)
         .setVisible(() -> !this.mode.is("Blur"));
      this.brightness = new SliderSetting(this, "Brightness", 1.0F, 0.2F, 2.0F, 0.05F)
         .setVisible(() -> !this.mode.is("Blur"));
      this.stars = new SliderSetting(this, "Stars", 0.75F, 0.0F, 1.0F, 0.05F);
      this.starAlpha = new SliderSetting(this, "Star alpha", 1.0F, 0.0F, 1.0F, 0.05F);
      this.twinkle = new SliderSetting(this, "Twinkle", 1.0F, 0.0F, 2.0F, 0.05F);
      // 1 keeps the sky fixed in the world; 0 locks the pattern to the camera.
      this.parallax = new SliderSetting(this, "Parallax", 1.0F, 0.0F, 1.0F, 0.05F);
      this.typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
      this.color1 = new Tf(this, "Color 1", -8788225).setVisible(() -> {
         boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.color2 = new Tf(this, "Color 2", -34074).setVisible(() -> {
         Boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.vanillaSky = new BooleanSetting(this, "Vanilla sky", false);
      this.hideSunMoon = new BooleanSetting(this, "Hide sun and moon", false);
      this.hideClouds = new BooleanSetting(this, "Hide clouds", false);
      this.renderInEnd = new BooleanSetting(this, "Render in End", false);
      instance = this;
   }

   @Override
   protected void onEnable() {
      it result = it.getInstance();

      it v1 = result;

      v1.invalidate();
      v1.setEnabled(true);
   }

   @Override
   protected void onDisable() {
      it.getInstance().setEnabled(false);
   }

   public static ShaderSky getInstance() {

      return instance;
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      if (this.isEnabled()) {
         it v2 = it.getInstance();

         v2.invalidate();
         v2.setEnabled(true);
      }
   }

   @Generated
   public SliderSetting getStars() {

      return this.stars;
   }

   @Generated
   public SliderSetting getSpeed() {

      return this.speed;
   }

   @Generated
   public SliderSetting getScale() {

      return this.scale;
   }

   @Generated
   public Tf getColor2() {
      return this.color2;
   }

   public static int geteColor2() {
      if (getInstance().typeColor.is("Theme")) {
         int result = Up.getClientColor1(1);

         result = Up.multDark(result, 0.25F);

         return result;
      } else {
         return getInstance().color2.getValue();
      }
   }

   @Generated
   public SliderSetting getIntensity() {

      return this.intensity;
   }

   @Generated
   public Tf getColor1() {
      return this.color1;
   }

   @Generated
   public ModeSetting getTypeColor() {

      return this.typeColor;
   }

   
}
