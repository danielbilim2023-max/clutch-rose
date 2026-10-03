package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Uf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "HoldMyItems",
   desc = "Custom hand animations and item rendering",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class HoldMyItems extends Module {
   public final BooleanSetting swimmingAnimation;
   public final ModeSetting hmiAnimationType;
   public SliderSetting rightZ;
   public Sf resetLeftButton;
   public SliderSetting rightX;
   public SliderSetting rightScale;
   public Sf resetRightButton;
   public Uf handsPosTitle;
   public Uf rightTitle;
   public Sf resetAllButton;
   public SliderSetting leftZ;
   public SliderSetting leftX;
   public final BooleanSetting swapHands;
   public SliderSetting rightY;
   public final BooleanSetting mb3DCompat;
   public final BooleanSetting climbAndCrawl;
   public SliderSetting leftY;
   public Uf leftTitle;
   public SliderSetting leftScale;
   public final SliderSetting hmiSmoothness;
   public final BooleanSetting hmiEnable = new BooleanSetting(this, "Enable", true);

   public void resetRight() {
      this.rightX.set(0.0F);

      this.rightY.set(0.0F);

      this.rightZ.set(0.0F);
      this.rightScale.set(1.0F);
   }

   public static HoldMyItems getInstance() {
      Module result = Uq.get(HoldMyItems.class);

      return (HoldMyItems)result;
   }

   public boolean shouldApplyTransforms() {
      if (this.isEnabled()) {

         boolean result = this.hmiEnable.getValue();

         if (result) {
            return true;
         }
      }

      return false;
   }

   public static HoldMyItems get() {
      HoldMyItems result = Uq.get(HoldMyItems.class);

      return result;
   }

   public void resetLeft() {
      this.leftX.set(0.0F);
      this.leftY.set(0.0F);
      this.leftZ.set(0.0F);

      this.leftScale.set(1.0F);
   }

   public void applyHandScale(MatrixStack matrices, Arm arm) {
      boolean result = this.isEnabled();

      if (result && this.hmiEnable.getValue()) {
         float v3 = arm == Arm.RIGHT ? this.rightScale.getValue() : this.leftScale.getValue();
         if (v3 != 1.0F) {

            matrices.scale(v3, v3, v3);
         }
      }
   }

   public HoldMyItems() {
      this.hmiAnimationType = new ModeSetting(this, "Animation type", "Sharp", "Normal");
      this.hmiSmoothness = new SliderSetting(this, "Smoothness", 1.0F, 0.1F, 6.0F, 0.05F);
      this.swapHands = new BooleanSetting(this, "Swap hands", false);
      this.climbAndCrawl = new BooleanSetting(this, "Crawl/Climb", true);
      this.swimmingAnimation = new BooleanSetting(this, "Swim animation", true);
      this.mb3DCompat = new BooleanSetting(this, "3D Compatibility", false);
      this.handsPosTitle = new Uf(this, "Hand positions");
      this.rightTitle = new Uf(this, "Right hand");
      this.rightX = new SliderSetting(this, "Right X", 0.0F, -2.0F, 2.0F, 0.05F);
      this.rightY = new SliderSetting(this, "Right Y", 0.0F, -2.0F, 2.0F, 0.05F);
      this.rightZ = new SliderSetting(this, "Right Z", 0.0F, -2.0F, 2.0F, 0.05F);
      this.rightScale = new SliderSetting(this, "Right hand size", 1.0F, 0.1F, 3.0F, 0.05F);
      this.resetRightButton = new Sf(this, "Reset right", this::resetRight);
      this.leftTitle = new Uf(this, "Left hand");
      this.leftX = new SliderSetting(this, "Left X", 0.0F, -2.0F, 2.0F, 0.05F);
      this.leftY = new SliderSetting(this, "Left Y", 0.0F, -2.0F, 2.0F, 0.05F);
      this.leftZ = new SliderSetting(this, "Left Z", 0.0F, -2.0F, 2.0F, 0.05F);
      this.leftScale = new SliderSetting(this, "Left hand size", 1.0F, 0.1F, 3.0F, 0.05F);
      this.resetLeftButton = new Sf(this, "Reset left", this::resetLeft);
      this.resetAllButton = new Sf(this, "Reset all", this::resetAll);
   }

   public void resetAll() {
      this.resetRight();

      this.resetLeft();
   }

   public void applyHandTranslation(MatrixStack matrices, Arm arm) {
      if (this.isEnabled() && this.hmiEnable.getValue()) {
         float result = arm == Arm.RIGHT ? this.rightX.getValue() : this.leftX.getValue();

         float v3 = result;
         float v4 = arm == Arm.RIGHT ? this.rightY.getValue() : this.leftY.getValue();
         float v5 = arm == Arm.RIGHT ? this.rightZ.getValue() : this.leftZ.getValue();
         if (v3 != 0.0F || v4 != 0.0F || v5 != 0.0F) {
            matrices.translate(v3, v4, v5);
         }
      }
   }

   
}
