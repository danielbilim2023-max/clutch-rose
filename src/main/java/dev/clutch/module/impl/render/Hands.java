package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Uf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.screen.ClickGuiScreen;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Hands",
   desc = "First-person hand position and size",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Hands extends Module {
   public SliderSetting ry;
   public Sf openEditor = new Sf(this, "Hand editor", () -> {
      Screen v3 = EventItemUse.currentScreen;
      if (v3 instanceof ClickGuiScreen) {

         ClickGuiScreen v0 = (ClickGuiScreen)v3;

         v0.openHandsEditor();
      }
   });
   public Sf resetRightButton;
   private boolean f673;
   public Sf resetLeftButton;
   public SliderSetting lz;
   public SliderSetting rz;
   public SliderSetting rx;
   public SliderSetting rScale;
   public Uf rightTitle = new Uf(this, "Right hand");
   public SliderSetting ly;
   public Sf resetAllButton;
   public SliderSetting lScale;
   public SliderSetting lx;
   public Uf leftTitle;
   private boolean f674;
   private boolean f672;

   public void resetRight() {
      this.rx.set(0.0F);
      this.ry.set(0.0F);

      this.rz.set(0.0F);
      this.rScale.set(1.0F);
   }

   public void applyEmptyHandAlignment(MatrixStack matrices, Arm arm) {
      if (this.shouldApplyTransforms()) {
         float temp1 = arm == Arm.RIGHT ? -0.08F : 0.08F;

         matrices.translate(temp1, 0.08F, 0.0F);
      }
   }

   public void applyHandScale(MatrixStack matrices, Arm arm) {
      if (this.shouldApplyTransforms()) {
         Float result;
         if (arm == Arm.RIGHT) {
            result = this.rScale.getValue();
         } else {
            result = this.lScale.getValue();
         }

         float v3 = result;

         matrices.scale(v3, v3, v3);
      }
   }

   public boolean isEditorActive() {

      return this.f672;
   }

   public void applyHandTranslation(MatrixStack matrices, Arm arm) {
      if (this.shouldApplyTransforms()) {
         float v3 = arm == Arm.RIGHT ? this.rx.getValue() : this.lx.getValue();
         Float result;
         if (arm == Arm.RIGHT) {

            result = this.ry.getValue();
         } else {
            result = this.ly.getValue();
         }

         float v4 = result;
         float v5 = arm == Arm.RIGHT ? this.rz.getValue() : this.lz.getValue();

         matrices.translate(v3, v4, v5);
      }
   }

   @Override
   protected void onEnable() {
      SwingAnimation v1 = SwingAnimation.get();
      if (this.f673 && v1 != null && !v1.isEnabled()) {
         v1.setEnabled(true, false);
      }

      GlassHands v2 = GlassHands.getInstance();
      if (this.f674 && v2 != null) {

         if (!v2.isEnabled()) {

            v2.setEnabled(true, false);
         }
      }
   }

   @Override
   protected void onDisable() {
      SwingAnimation v1 = SwingAnimation.get();
      this.f673 = v1 != null && v1.isEnabled();
      if (v1 != null && v1.isEnabled()) {
         v1.setEnabled(false, false);
      }

      GlassHands v2 = GlassHands.getInstance();
      this.f674 = v2 != null && v2.isEnabled();
      if (v2 != null) {

         if (v2.isEnabled()) {
            v2.setEnabled(false, false);
         }
      }
   }

   public boolean shouldApplyTransforms() {
      if (!this.isEnabled()) {

         if (!this.f672) {
            return false;
         }
      }

      return true;
   }

   public void resetLeft() {
      this.lx.set(0.0F);

      this.ly.set(0.0F);
      this.lz.set(0.0F);
      this.lScale.set(1.0F);
   }

   public Hands() {
      this.rx = new SliderSetting(this, "Right X", 0.0F, -2.0F, 2.0F, 0.05F);
      this.ry = new SliderSetting(this, "Right Y", 0.0F, -2.0F, 2.0F, 0.05F);
      this.rz = new SliderSetting(this, "Right Z", 0.0F, -2.0F, 2.0F, 0.05F);
      this.rScale = new SliderSetting(this, "Right hand size", 1.0F, 0.1F, 3.0F, 0.05F);
      this.resetRightButton = new Sf(this, "Reset right", this::resetRight);
      this.leftTitle = new Uf(this, "Left hand");
      this.lx = new SliderSetting(this, "Left X", 0.0F, -2.0F, 2.0F, 0.05F);
      this.ly = new SliderSetting(this, "Left Y", 0.0F, -2.0F, 2.0F, 0.05F);
      this.lz = new SliderSetting(this, "Left Z", 0.0F, -2.0F, 2.0F, 0.05F);
      this.lScale = new SliderSetting(this, "Left hand size", 1.0F, 0.1F, 3.0F, 0.05F);
      this.resetLeftButton = new Sf(this, "Reset left", this::resetLeft);
      this.resetAllButton = new Sf(this, "Reset all", this::resetAll);
   }

   public static Hands get() {
      Module result = Uq.get(Hands.class);

      return (Hands)result;
   }

   public void resetAll() {

      this.resetRight();
      this.resetLeft();
   }

   public void setEditorActive(boolean editorActive) {

      this.f672 = editorActive;
   }

   
}
