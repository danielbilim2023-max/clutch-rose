package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.screen.GuiCategoryPanel;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.PacketUtil;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({Screen.class})
public abstract class ScreenMixin {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Unique
   private final Animation screenOpenAnim = new Animation();
   @Unique
   private boolean screenAnimInitialized = false;

   @Inject(
      method = {"method_25426"},
      at = {@At("HEAD")}
   )
   private void onScreenInit(CallbackInfo AutoTool) {
      Screen self = (Screen)(Object)this;
      if (!(self instanceof GuiCategoryPanel)) {
         this.screenOpenAnim.set(0.0);
         this.screenOpenAnim.run(1.0, 0.22, ap.CUBIC_OUT);
         this.screenAnimInitialized = true;
      }
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("HEAD")}
   )
   private void preRenderWithTooltip(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo AutoTool) {
      Screen self = (Screen)(Object)this;
      if (!(self instanceof GuiCategoryPanel)) {
         if (!this.screenAnimInitialized) {
            this.screenOpenAnim.set(0.0);
            this.screenOpenAnim.run(1.0, 0.22, ap.CUBIC_OUT);
            this.screenAnimInitialized = true;
         }

         this.screenOpenAnim.update();
         float progress = PacketUtil.clamp(this.screenOpenAnim.get(), 0.0F, 1.0F);
         if (progress < 0.999F) {
            float scale = 0.96F + 0.04F * progress;
            context.getMatrices().pushMatrix();
            context.getMatrices().translate((float)this.width / 2.0F, (float)this.height / 2.0F);
            context.getMatrices().scale(scale, scale);
            context.getMatrices().translate((float)(-this.width) / 2.0F, (float)(-this.height) / 2.0F);
         }
      }
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("RETURN")}
   )
   private void postRenderWithTooltip(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo AutoTool) {
      Screen self = (Screen)(Object)this;
      if (!(self instanceof GuiCategoryPanel)) {
         float progress = PacketUtil.clamp(this.screenOpenAnim.get(), 0.0F, 1.0F);
         if (progress < 0.999F) {
            context.getMatrices().popMatrix();
         }
      }
   }
}
