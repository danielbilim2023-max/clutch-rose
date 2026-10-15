package dev.clutch.mixin;

import dev.clutch.Client;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.dimension.DimensionType;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.ShaderSky;
import dev.clutch.utils.render.it;

@Environment(EnvType.CLIENT)
@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
   @Inject(method = {"method_22710"}, at = {@At("HEAD")})
   private void captureWorldRenderContext(
      ObjectAllocator allocator,
      RenderTickCounter tickCounter,
      boolean renderBlockOutline,
      Camera camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      com.mojang.blaze3d.buffers.GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      Client.captureWorldRenderContext(tickCounter, camera, basicProjectionMatrix);
   }

   @Inject(method = {"renderClouds"}, at = {@At("HEAD")}, cancellable = true)
   private void clutch$hideClouds(
      FrameGraphBuilder frameGraphBuilder,
      CloudRenderMode cloudRenderMode,
      Vec3d cameraPos,
      long time,
      float tickProgress,
      int color,
      float cloudHeight,
      CallbackInfo ci
   ) {
      ShaderSky module = ShaderSky.getInstance();
      if (module != null && module.isEnabled() && module.hideClouds.getValue()) {
         ci.cancel();
      }
   }

   @Inject(method = {"method_62215"}, at = {@At("RETURN")})
   private static void clutch$renderShaderSky(
      com.mojang.blaze3d.buffers.GpuBufferSlice fogBuffer,
      SkyRenderState skyState,
      SkyRendering skyRendering,
      CallbackInfo ci
   ) {
      ShaderSky module = ShaderSky.getInstance();
      if (module == null || !module.isEnabled()) {
         return;
      }
      if (skyState.skybox == DimensionType.Skybox.END && !module.renderInEnd.getValue()) {
         return;
      }

      it renderer = it.getInstance();
      if (module.mode.is("Blur")) {
         renderer.renderSky();
      } else {
         renderer.renderCelestialShader();
      }
   }
}
