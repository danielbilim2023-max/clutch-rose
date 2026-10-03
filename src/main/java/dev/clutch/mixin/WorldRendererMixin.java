package dev.clutch.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.render.NoRender;
import dev.clutch.module.impl.render.ShaderESP;
import dev.clutch.module.impl.render.ShaderSky;
import dev.clutch.module.impl.render.Atmosphere;
import dev.clutch.utils.render.it;
import dev.clutch.utils.render.kt;
import dev.clutch.utils.render.pr;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({WorldRenderer.class})
public class WorldRendererMixin {
   @Shadow
   @Nullable
   private Framebuffer entityOutlineFramebuffer;

   @Inject(
      method = {"method_3254"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void espCancelOutlineDraw(CallbackInfo AutoTool) {
      ShaderESP esp = ShaderESP.getInstance();
      if (esp != null && esp.isEnabled() && !ShaderESP.getAllTargets().isEmpty()) {
         AutoTool.cancel();
      }
   }

   @Inject(
      method = {"method_62215"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9975;method_62302(I)V",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private static void renderShaderSkyLayer(GpuBufferSlice fogBuffer, SkyRenderState skyRenderState, SkyRendering skyRendering, CallbackInfo AutoTool) {
      pr.getInstance().setSkyRenderState(skyRenderState);
      ShaderSky shaderSky = ShaderSky.getInstance();
      if (shaderSky != null && shaderSky.isEnabled() && !shaderSky.mode.is("Blur")) {
         it.getInstance().renderCelestialShader();
      }
   }

   @Inject(
      method = {"method_22710"},
      at = {@At("RETURN")}
   )
   private void publishWorldRenderEvent(
      ObjectAllocator allocator,
      RenderTickCounter tickCounter,
      boolean renderBlockOutline,
      Camera camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo AutoTool
   ) {
      MatrixStack stack = new MatrixStack();
      Matrix4f basePositionMatrix = new Matrix4f(positionMatrix);
      stack.multiplyPositionMatrix(new Matrix4f(basePositionMatrix));
      new EventTrace(stack, tickCounter.getTickProgress(true), projectionMatrix).hook();
      ShaderESP.getInstance().customFboReference = this.entityOutlineFramebuffer;
      if (ShaderESP.getInstance().isEnabled()) {
         ShaderESP.getInstance().onRender3D();
      }

      ShaderSky shaderSky = ShaderSky.getInstance();
      if (shaderSky != null && shaderSky.isEnabled()) {
         it.getInstance().renderSky();
      }

      Atmosphere atmosphere = Atmosphere.getInstance();
      if (atmosphere != null && (atmosphere.usesAtmosphere() || kt.INSTANCE.hasVisibleStrike())) {
         pr.getInstance().render(atmosphere, camera, positionMatrix, projectionMatrix);
      }
   }

   @Inject(
      method = {"method_43788"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onHasBlindnessOrDarkness(Camera camera, CallbackInfoReturnable<Boolean> cir) {
      NoRender noRender = NoRender.getInstance();
      if (noRender != null && noRender.isEnabled()) {
         if (camera.getFocusedEntity() instanceof LivingEntity livingEntity) {
            boolean hasBlindness = livingEntity.hasStatusEffect(StatusEffects.BLINDNESS);
            boolean hasDarkness = livingEntity.hasStatusEffect(StatusEffects.DARKNESS);
            if (noRender.ignoreZalupa.getValue() && hasBlindness && !hasDarkness) {
               cir.setReturnValue(false);
            }

            if (noRender.ignoreZalupa.getValue() && hasDarkness && !hasBlindness) {
               cir.setReturnValue(false);
            }

            if (noRender.ignoreZalupa.getValue()) {
               cir.setReturnValue(false);
            }
         }
      }
   }
}
