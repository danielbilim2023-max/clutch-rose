package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.hit.HitResult.Type;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.MatrixSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.screen.GuiSettingElement;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.theme.wo;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.render.vs;
import dev.clutch.event.impl.EventReceivePacket;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Cross Hair",
   desc = "Custom crosshair",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class CrossHair extends Module {
   public final SliderSetting pixelSize;
   public final BooleanSetting targetColorToggle;
   public final Tf gradientColor1;
   public final Tf targetGradient1;
   public Sf openEditor = new Sf(this, "Crosshair editor", () -> {
      if (EventItemUse.currentScreen instanceof ClickGuiScreen v0) {
         v0.openCrosshairEditor();
      }
   }).setVisible(() -> {
      boolean result;
      if (this.isDrawing() && !this.isEditorOpen()) {
         result = true;
      } else {
         result = false;
         
      }

      return result;
   });
   public final ModeSetting targetColorMode;
   public final MatrixSetting grid;
   public final SliderSetting gradientSpeed;
   public final ModeSetting gradientMode;
   public final Tf pixelTint;
   public final Tf gradientColor2;
   public final SliderSetting targetGradientSpeed;
   public final SliderSetting silaAnim;
   public final Tf targetTint;
   public static final int GRID_SIZE = 21;
   public Animation animation;
   public final Tf targetGradient2;
   public final ModeSetting pixelColorMode;
   public final ModeSetting targetGradientMode;
   public final BooleanSetting pixelOutline;
   public ModeSetting type = new ModeSetting(this, "Mode", "Custom", "Dot", "Small circle");

   public boolean isEditorSettingVisible() {
      if (!this.isDrawing()) {
         return false;
      } else {
         boolean v5;
         label36: {
            label35: {
               if (!(EventItemUse.currentScreen instanceof ClickGuiScreen)) {
                  break label35;
               }

               if (!this.isEditorOpen()) {
                  v5 = true;
                  break label36;
               }
            }

            v5 = false;
         }

         boolean v1 = v5;
         return !v1;
      }
   }

   public CrossHair() {
      this.grid = new MatrixSetting(this, "Drawing", 21);
      this.pixelSize = new SliderSetting(this, "Pixel size", 1.0F, 0.5F, 4.0F, 0.5F)
         .setVisible(this::isEditorSettingVisible);
      this.pixelOutline = new BooleanSetting(this, "Drawing outline", true)
         .setVisible(this::isEditorSettingVisible);
      this.pixelColorMode = new ModeSetting(this, "Drawing color", "Theme", "Custom", "Gradient")
         .setVisible(this::isEditorSettingVisible);
      this.pixelTint = new Tf(this, "Custom color", -1).setVisible(() -> {
         boolean result;
         if (this.isEditorSettingVisible() && "Custom".equalsIgnoreCase(this.pixelColorMode.getValue())) {

            result = true;
         } else {
            result = false;
         }

         return result;
      });
      this.gradientMode = new ModeSetting(
            this,
            "Gradient mode",
            "Static",
            "Animated"
         )
         .setVisible(() -> {
            boolean result = this.isEditorSettingVisible();

            if (result) {

               if ("Gradient".equalsIgnoreCase(this.pixelColorMode.getValue())) {
                  return true;
               }
            }

            return false;
         });
      this.gradientColor1 = new Tf(this, "Gradient color 1", -65536)
         .setVisible(() -> {
            if (this.isEditorSettingVisible()) {
               boolean result = "Gradient".equalsIgnoreCase(this.pixelColorMode.getValue());

               if (result) {

                  return true;
               }
            }

            return false;
         });
      this.gradientColor2 = new Tf(this, "Gradient color 2", -16776961)
         .setVisible(() -> {
            if (this.isEditorSettingVisible()) {

               if ("Gradient".equalsIgnoreCase(this.pixelColorMode.getValue())) {
                  return true;
               }
            }

            return false;
         });
      this.gradientSpeed = new SliderSetting(this, "Gradient speed", 1.0F, 0.1F, 4.0F, 0.1F)
         .setVisible(() -> {
            if (this.isEditorSettingVisible() && "Gradient".equalsIgnoreCase(this.pixelColorMode.getValue())) {
               String result = "Animated";
               String temp1 = this.gradientMode.getValue();

               if (result.equalsIgnoreCase(temp1)) {
                  return true;
               }
            }

            return false;
         });
      this.targetColorToggle = new BooleanSetting(this, "Hover color", false)
         .setVisible(this::isEditorSettingVisible);
      this.targetColorMode = new ModeSetting(this, "Entity color", "Theme", "Custom", "Gradient")
         .setVisible(() -> {
            if (this.isEditorSettingVisible()) {
               Boolean result = this.targetColorToggle.getValue();
               if (result) {
                  return true;
               }
            }

            return false;
         });
      this.targetTint = new Tf(this, "Custom entity color", -65536)
         .setVisible(() -> {
            if (this.isEditorSettingVisible() && this.targetColorToggle.getValue()) {
               String temp1 = this.targetColorMode.getValue();

               if ("Custom".equalsIgnoreCase(temp1)) {
                  return true;
               }
            }

            return false;
         });
      this.targetGradientMode = new ModeSetting(
            this,
            "Entity gradient",
            "Static",
            "Animated"
         )
         .setVisible(() -> {
            if (this.isEditorSettingVisible() && this.targetColorToggle.getValue()) {

               if ("Gradient".equalsIgnoreCase(this.targetColorMode.getValue())) {

                  return true;
               }
            }

            return false;
         });
      this.targetGradient1 = new Tf(this, "Entity color 1", -65536).setVisible(() -> {
         if (this.isEditorSettingVisible()) {

            if (this.targetColorToggle.getValue() && "Gradient".equalsIgnoreCase(this.targetColorMode.getValue())) {
               return true;
            }
         }

         return false;
      });
      this.targetGradient2 = new Tf(this, "Entity color 2", -256)
         .setVisible(() -> {
            if (this.isEditorSettingVisible() && this.targetColorToggle.getValue()) {

               if ("Gradient".equalsIgnoreCase(this.targetColorMode.getValue())) {
                  return true;
               }
            }

            return false;
         });
      this.targetGradientSpeed = new SliderSetting(this, "Entity speed", 1.0F, 0.1F, 4.0F, 0.1F)
         .setVisible(
            () -> this.isEditorSettingVisible()
                  && this.targetColorToggle.getValue()
                  && "Gradient".equalsIgnoreCase(this.targetColorMode.getValue())
                  && "Animated".equalsIgnoreCase(this.targetGradientMode.getValue())
         );
      this.silaAnim = new SliderSetting(this, "Animation strength on hit", 5.0F, 0.0F, 10.0F, 1.0F)
         .setVisible(this::isEditorSettingVisible);
      this.animation = new Animation();
   }

   public boolean isDrawing() {
      boolean result = this.type.is("Custom");

      return result;
   }

   public static CrossHair getInstance() {

      return Uq.get(CrossHair.class);
   }

   public int resolvePixelColor(float alphaMul) {
      int temp1 = this.grid.center();
      int temp2 = this.grid.center();

      return this.resolvePixelColor(temp1, temp2, alphaMul);
   }

   private void m680(float centerX, float centerY, float ps, int c, float expand, CrossHair.Yi consumer) {
      for (int v7 = 0; v7 < this.grid.size; v7++) {
         int v8 = 0;

         while (true) {

            if (v8 >= this.grid.size) {
               break;
            }

            if (this.grid.get(v8, v7)) {
               int v9 = v8 - c;
               int v10 = v7 - c;
               float v11 = centerX + (float)v9 * ps + Math.signum((float)v9) * expand - ps / 2.0F;
               float v12 = centerY + (float)v10 * ps + Math.signum((float)v10) * expand - ps / 2.0F;

               consumer.accept(v11, v12, v8, v7);
            }

            v8++;
         }
      }
   }

   @EventTarget
   public void onRender(EventReceivePacket eventDisplay) {
      float v2 = 2.0F;
      float v3 = (float)EventItemUse.getWindow().getScaleFactor();
      float v4 = v2 / v3;
      int v5 = (int)((float)EventItemUse.getWindow().getScaledWidth() / v4);
      int v6 = (int)((float)EventItemUse.getWindow().getScaledHeight() / v4);
      float v7 = (float)(v5 / 2);
      float v8 = (float)(v6 / 2);
      if (this.type.is("Custom")) {
         this.animation.update();
         float v11 = 1.0F - EventItemUse.player.getAttackCooldownProgress(0.0F);
         this.animation.run((double)v11, 0.001F);
         this.drawPixelCrosshair(v7, v8, this.expandFor(this.animation.get()), 1.0F);
      } else {
         if (this.type.is("Small circle")) {
            this.animation.update();
            float v9 = 1.0F - EventItemUse.player.getAttackCooldownProgress(0.0F);
            this.animation.run((double)v9, 0.01F);
            vs.ys.roundedCircleProgress(
               eventDisplay.getDrawContext(), v7, v8, 4.0F, 1.0F, this.animation.get(), wo.getHudColor(), Up.getColor(0), Up.getColor(0)
            );
         }

         if (this.type.is("Dot")) {
            float result = v7 - 1.5F;
            float temp1 = v8 - 1.5F;
            int[] temp4 = new int[]{Up.getColor(255), Up.getColor(255), 0, 0};

            temp4[2] = Up.getColor(255);
            temp4[3] = Up.getColor(255);
            vs.ys.gradientRect(result, temp1, 3.0F, 3.0F, temp4, 4.0F);
            vs.ys.outline(v7 - 2.0F, v8 - 2.0F, 4.0F, 4.0F, 0.5F, Up.getColor(0), 4.0F);
         }
      }
   }

   public boolean isEditorOpen() {
      if (GuiSettingElement.getInstance() != null) {
         boolean result = GuiSettingElement.getInstance().isActive();

         if (result) {
            return true;
         }
      }

      return false;
   }

   public float expandFor(float animValue) {

      return this.silaAnim.getValue() * animValue;
   }

   public int resolvePixelColor(int gx, int gy, float alphaMul) {
      boolean result;
      if (this.targetColorToggle.getValue() && EventItemUse.crosshairTarget != null && EventItemUse.crosshairTarget.getType() == Type.ENTITY) {
         result = true;
      } else {
         result = false;
         
      }

      boolean v4 = result;
      String v5 = v4 ? this.targetColorMode.getValue() : this.pixelColorMode.getValue();

      int v6 = switch (v5) {
         case "Custom" -> v4 ? this.targetTint.getValue() : this.pixelTint.getValue();
         case "Gradient" -> {
            float v21 = (float)(gx + gy);

            float v9 = v21 / (float)Math.max(1, this.grid.size * 2 - 2);
            String v11 = v4 ? this.targetGradientMode.getValue() : this.gradientMode.getValue();
            float v10;
            if ("Animated".equalsIgnoreCase(v11)) {
               double v12 = (v4 ? this.targetGradientSpeed : this.gradientSpeed).getValue().doubleValue();
               double v14 = (double)System.currentTimeMillis() * v12 / 1000.0;
               double v22 = Math.sin(((double)v9 + v14) * Math.PI * 2.0);

               v10 = (float)((v22 + 1.0) / 2.0);
            } else {
               v10 = v9;
            }

            int v19 = v4 ? this.targetGradient1.getValue() : this.gradientColor1.getValue();
            int v13 = v4 ? this.targetGradient2.getValue() : this.gradientColor2.getValue();
            yield Up.interpolateColor(v19, v13, v10);
         }
         default -> Up.getClientColor1(1);
      };
      return Up.replAlpha(v6, alphaMul);
   }

   public void drawPixelCrosshair(float centerX, float centerY, float expand, float alphaMul) {
      if (!(alphaMul <= 0.01F)) {

         float v5 = Math.max(0.5F, this.pixelSize.getValue());
         int v6 = this.grid.center();
         if (this.pixelOutline.getValue()) {
            int result = Up.getColor(0, alphaMul * 0.85F);

            int v7 = result;
            this.m680(centerX, centerY, v5, v6, expand, (px, py, gx, gy) -> {
               float var10000x = px - 0.5F;
               float var10001x = py - 0.5F;
               int v6x = 1741069839;
               int temp4 = v6x + 1;

               vs.ys.rect(var10000x, var10001x, v5 + 1.0F, v5 + 1.0F, v7);
            });
         }

         this.m680(centerX, centerY, v5, v6, expand, (px, py, gx, gy) -> {
            int v7x = this.resolvePixelColor(gx, gy, alphaMul);
            int v8x = 650640821;
            int var10000x = v8x * (v8x + 1);

            vs.ys.rect(px, py, v5, v5, v7x);
         });
      }
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   private interface Yi {
      void accept(float v1, float v2, int v3, int v4);
   }
}
