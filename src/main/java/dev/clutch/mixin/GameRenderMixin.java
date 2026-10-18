package dev.clutch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.Client;
import dev.clutch.module.impl.render.NoRender;
import dev.clutch.screen.GuiCheckBox;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.screen.SpatialGui;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.misc.Ab;
import dev.clutch.utils.media.Nr;
import dev.clutch.event.impl.EventRender3D;

@Environment(EnvType.CLIENT)
@Mixin({GameRenderer.class})
public abstract class GameRenderMixin {
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   @Final
   private GuiRenderer guiRenderer;
   @Shadow
   @Final
   private FogRenderer fogRenderer;
   @Shadow
   @Final
   GuiRenderState guiState;
   @Unique
   private static final ThreadLocal<EventRender3D> FOV_EVENT = new ThreadLocal<>();
   @Shadow
   @Final
   private Camera camera;

   @Inject(
      method = {"close"},
      at = {@At("RETURN")}
   )
   private void onClose(CallbackInfo ci) {
      SpatialGui.shutdown();
      if (Client.get() != null && Client.get().render2D() != null) {
         Client.get().render2D().close();
      }
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
         shift = Shift.AFTER
      )}
   )
   private void afterGuiRender(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
      // macOS UI disabled — restore the MAC-UI block below to re-enable.
      if (this.client.world != null && this.client.player != null) {
         if (!this.isLoadingScreen(this.client.currentScreen)) {
            if (this.client.getOverlay() == null) {
               if (this.shouldRenderOnTop(this.client.currentScreen)) {
                  this.guiState.clear();
                  int mouseX = (int)this.client.mouse.getScaledX(this.client.getWindow());
                  int mouseY = (int)this.client.mouse.getScaledY(this.client.getWindow());
                  float tickDelta = tickCounter.getTickProgress(false);
                  DrawContext context = new DrawContext(this.client, this.guiState, mouseX, mouseY);
                  // MAC-UI (disabled): draw glass screens through the immediate engine.
                  // if (this.client.currentScreen instanceof dev.clutch.ui.mac.MacRenderable glassScreen) {
                  //    float k = dev.clutch.ui.mac.MacDesktop.spaceScale();
                  //    glassScreen.renderFrame(context, mouseX * k, mouseY * k, tickDelta,
                  //       dev.clutch.ui.mac.MacDesktop.spaceWidth(),
                  //       dev.clutch.ui.mac.MacDesktop.spaceHeight());
                  // }

                  if (this.client.currentScreen instanceof ClickGuiScreen menu) {
                     menu.renderOverlay(context, tickCounter);
                  }

                  if (this.client.currentScreen instanceof InventoryScreen) {
                     Ab.render(context, mouseX, mouseY);
                  }

                  this.guiRenderer.render(this.fogRenderer.getFogBuffer(FogType.NONE));
               }
            }
         }
      }
   }

   @ModifyExpressionValue(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Math;max(FF)F",
         ordinal = 0
      )}
   )
   private float onNauseaDistortion(float original) {
      NoRender noRender = NoRender.getInstance();
      return noRender != null && noRender.isEnabled() && noRender.ignoreZalupa.getValue() ? 0.0F : original;
   }

   @Inject(
      method = {"method_3189"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onShowFloatingItem(ItemStack stack, CallbackInfo ci) {
      NoRender noRender = NoRender.getInstance();
      if (noRender != null && noRender.isEnabled() && noRender.ignoreTotemPop.getValue()) {
         ci.cancel();
      }
   }

   @Unique
   private boolean shouldRenderOnTop(Screen screen) {
      if (screen == null) {
         return true;
      } else if (screen instanceof ClickGuiScreen) {
         return true;
      } else {
         return screen instanceof ChatScreen ? true : screen instanceof InventoryScreen;
      }
   }

   @Unique
   private boolean isLoadingScreen(Screen screen) {
      if (screen == null) {
         return false;
      } else {
         String className = screen.getClass().getSimpleName().toLowerCase();
         String fullName = screen.getClass().getName().toLowerCase();
         if (className.contains("loading")) {
            return true;
         } else if (className.contains("progress")) {
            return true;
         } else if (className.contains("connecting")) {
            return true;
         } else if (className.contains("downloading")) {
            return true;
         } else if (className.contains("terrain")) {
            return true;
         } else if (className.contains("generating")) {
            return true;
         } else if (className.contains("saving")) {
            return true;
         } else if (className.contains("reload")) {
            return true;
         } else if (className.contains("resource")) {
            return true;
         } else {
            return className.contains("pack") ? true : fullName.contains("mojang");
         }
      }
   }

   @Shadow
   public abstract float getFov(Camera v1, float v2, boolean v3);

   @ModifyExpressionValue(
      method = {"method_3196"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Integer;intValue()I",
         remap = false
      )}
   )
   private int hookGetFov(int original) {
      EventRender3D event = new EventRender3D();
      event.hook();
      if (event.isCancelled()) {
         FOV_EVENT.set(event);
         return event.getFov();
      } else {
         FOV_EVENT.remove();
         return original;
      }
   }

   @ModifyExpressionValue(
      method = {"method_3196"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_16439(FFF)F",
         ordinal = 0
      )}
   )
   private float hookFovMultiplier(float original) {
      EventRender3D event = FOV_EVENT.get();
      return event != null && event.isCancelled() && event.isOverrideSprint() ? 1.0F : original;
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")}
   )
   private void afterGetFov(CallbackInfoReturnable<Float> cir) {
      FOV_EVENT.remove();
   }

   @Inject(
      method = {"method_3172"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void spectator$hideHand(CallbackInfo ci) {
      if (Nr.isActive()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4597$class_4598;method_22993()V",
         shift = Shift.AFTER
      )}
   )
   private void captureHandsForEditor(RenderTickCounter tickCounter, CallbackInfo ci) {
      GuiCheckBox editor = GuiCheckBox.getInstance();
      if (editor.isActive()) {
         editor.captureAfterHands();
      }
   }

   @Inject(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE_STRING",
         target = "Lnet/minecraft/class_3695;method_15405(Ljava/lang/String;)V",
         args = {"ldc=hand"}
      )}
   )
   public void hookWorldRender(
      RenderTickCounter tickCounter,
      CallbackInfo ci,
      @Local(ordinal = 0) Matrix4f projection,
      @Local(ordinal = 1) Matrix4f view,
      @Local(ordinal = 0) float tickDelta,
      @Local MatrixStack matrixStack
   ) {
      if (this.client.world != null && this.client.player != null) {
         MatrixStack worldSpaceStack = new MatrixStack();
         worldSpaceStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(this.camera.getPitch()));
         worldSpaceStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.camera.getYaw() + 180.0F));
         vs.zs.lastProjMat.set(this.client.gameRenderer.getBasicProjectionMatrix(this.getFov(this.camera, tickDelta, true)));
         vs.zs.lastModMat.set(RenderSystem.getModelViewMatrix());
         vs.zs.lastWorldSpaceMatrix.set(worldSpaceStack.peek().getPositionMatrix());
         if (SpatialGui.isActive() && this.client.currentScreen == null) {
            SpatialGui.renderOffscreen(tickCounter);
            SpatialGui.renderWorld(tickCounter, projection, view);
         }
      }
   }
}
