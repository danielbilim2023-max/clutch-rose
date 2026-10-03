package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "No Render",
   desc = "Removes annoying overlays from your screen.",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class NoRender extends Module {
   public BooleanSetting ignoreScoreboard;
   public BooleanSetting ignoreTotemPop;
   public BooleanSetting noCameraClip;
   public BooleanSetting ignoreBossBar;
   public BooleanSetting ignoreZalupa;
   public BooleanSetting ignoreFire = new BooleanSetting(this, "Remove fire overlay", true);
   public BooleanSetting ignoreLava = new BooleanSetting(this, "Remove lava fog", true);
   public BooleanSetting removeCamreZalupa;

   public NoRender() {
      this.ignoreZalupa = new BooleanSetting(this, "Remove negative effects", true);
      this.ignoreScoreboard = new BooleanSetting(this, "Remove scoreboard", false);
      this.ignoreBossBar = new BooleanSetting(this, "Remove boss bar", false);
      this.noCameraClip = new BooleanSetting(this, "Camera through blocks", false);
      this.ignoreTotemPop = new BooleanSetting(this, "Remove totem pop animation", true);
      this.removeCamreZalupa = new BooleanSetting(this, "Remove camera shake", true);
   }

   public static NoRender getInstance() {
      return Uq.get(NoRender.class);
   }

   
}
