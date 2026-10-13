package dev.clutch.utils.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.render.ShaderSky;

@Environment(EnvType.CLIENT)
public class it {
   private static RenderPipeline shaderPipelineCache;
   private static RenderPipeline SHADER_PIPELINE() {
      if (shaderPipelineCache == null) {
         shaderPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(it.SHADER_PIPELINE_ID)
         .withVertexShader(it.VERTEX_SHADER)
         .withFragmentShader(it.SHADER_FRAGMENT)
         .withVertexFormat(VertexFormats.POSITION, DrawMode.TRIANGLES)
         .withUniform("ShaderSkyData", UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );
      }
      return shaderPipelineCache;
   }
   private static final Identifier VERTEX_SHADER = Identifier.of("client", "core/shader_sky");
   private boolean enabled;
   private static final Identifier BLUR_FRAGMENT = Identifier.of("client", "core/shader_sky_blur");
   private static RenderPipeline blurPipelineCache;
   private static RenderPipeline BLUR_PIPELINE() {
      if (blurPipelineCache == null) {
         blurPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(it.BLUR_PIPELINE_ID)
         .withVertexShader(it.FULLSCREEN_VERTEX_SHADER)
         .withFragmentShader(BLUR_FRAGMENT)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .withUniform("ShaderSkyData", UniformType.UNIFORM_BUFFER)
         .withSampler("Sampler0")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );
      }
      return blurPipelineCache;
   }
   private static final Identifier FULLSCREEN_VERTEX_SHADER = Identifier.of(
      "client", "core/shader_sky_fullscreen"
   );
   private static final int SKY_LATITUDE_SEGMENTS = 32;
   private static final int SKY_LONGITUDE_SEGMENTS = 64;
   private static final float SKY_RADIUS = 512.0F;
   private static final Identifier BLUR_PIPELINE_ID = Identifier.of("client", "pipeline/shader_sky_blur");
   private static final Vector4f COLOR_MODULATOR = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
   private final ms f1559 = new ms();
   private static final int BUFFER_SIZE = 112;
   private static final Identifier SHADER_PIPELINE_ID = Identifier.of("client", "pipeline/shader_sky");
   private static final Matrix4f TEXTURE_MATRIX = new Matrix4f();
   private boolean f1564 = false;
   private GpuBuffer f1560;
   private static final Vector3f MODEL_OFFSET = new Vector3f(0.0F, 0.0F, 0.0F);
   private long f1565;
   private static final Identifier SHADER_FRAGMENT = Identifier.of("client", "core/shader_sky");
   private static it instance;
   private ByteBuffer f1563;
   private GpuBuffer f1561;
   private GpuBuffer f1562;
   private final MinecraftClient client;

   private void m1891(Framebuffer framebuffer) {
      GpuDevice result = RenderSystem.getDevice();

      CommandEncoder v2 = result.createCommandEncoder();
      Matrix4f v3 = new Matrix4f(RenderSystem.getModelViewMatrix());
      v3.m30(0.0F);
      v3.m31(0.0F);
      v3.m32(0.0F);
      GpuBufferSlice v4 = RenderSystem.getDynamicUniforms().write(v3, COLOR_MODULATOR, MODEL_OFFSET, TEXTURE_MATRIX);
      RenderPass v5 = v2.createRenderPass(
         () -> "client:shader_sky_pass",
         framebuffer.getColorAttachmentView(),
         OptionalInt.empty(),
         framebuffer.getDepthAttachmentView(),
         OptionalDouble.empty()
      );

      try {
         v5.setPipeline(SHADER_PIPELINE());
         v5.setVertexBuffer(0, this.f1562);
         RenderSystem.bindDefaultUniforms(v5);
         v5.setUniform("DynamicTransforms", v4);
         v5.setUniform("ShaderSkyData", this.f1560);
         v5.draw(0, getDomeVertexCount());
      } catch (Throwable v10) {
         if (v5 != null) {
            try {
               v5.close();
            } catch (Throwable v9) {
               v10.addSuppressed(v9);
            }
         }

         throw v10;
      }

      if (v5 != null) {
         v5.close();
      }
   }

   private static int m1893(String mode) {
      return switch (mode) {
         case "Night" -> 1;
         case "Snow" -> 2;
         case "Sky" -> 3;
         case "Star" -> 4;
         case "Glow" -> 5;
         case "Nebula" -> 6;
         case "Stratus" -> 7;
         default -> 0;
      };
   }

   public void renderSky() {
      ShaderSky v1 = ShaderSky.getInstance();
      if (this.enabled && v1 != null && v1.isEnabled()) {

         if (v1.mode.is("Blur")) {
            Framebuffer v2 = this.client.getFramebuffer();
            if (v2 != null) {

               if (v2.getColorAttachmentView() != null) {
                  this.m1888();
                  this.m1889(v2, v1);
                  return;
               }
            }
         }
      }
   }

   public static int getDomeVertexCount() {
      // One triangle per pole sector; two per sector in every interior band.
      return SKY_LONGITUDE_SEGMENTS * (SKY_LATITUDE_SEGMENTS - 1) * 6;
   }

   private void m1895(Framebuffer framebuffer, RenderPipeline pipeline, GpuTextureView texture) {
      CommandEncoder v4 = RenderSystem.getDevice().createCommandEncoder();
      GpuBufferSlice v5 = RenderSystem.getDynamicUniforms().write(RenderSystem.getModelViewMatrix(), COLOR_MODULATOR, MODEL_OFFSET, TEXTURE_MATRIX);
      RenderPass v6 = v4.createRenderPass(() -> {

         return "client:shader_sky_pass";
      }, framebuffer.getColorAttachmentView(), OptionalInt.empty(), framebuffer.getDepthAttachmentView(), OptionalDouble.empty());

      try {
         v6.setPipeline(pipeline);

         v6.setVertexBuffer(0, this.f1561);
         if (texture != null) {
            GpuSampler v7 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
            v6.bindTexture("Sampler0", texture, v7);
         }

         RenderSystem.bindDefaultUniforms(v6);
         String temp1 = "DynamicTransforms";

         v6.setUniform(temp1, v5);
         v6.setUniform("ShaderSkyData", this.f1560);
         v6.draw(0, 6);
      } catch (Throwable v13) {
         if (v6 != null) {
            try {
               v6.close();
            } catch (Throwable v12) {

               v13.addSuppressed(v12);
            }
         }

         throw v13;
      }

      if (v6 != null) {
         v6.close();
      }
   }

   public void renderCelestialShader() {
      ShaderSky v1 = ShaderSky.getInstance();
      if (this.enabled && v1 != null && v1.isEnabled() && !v1.mode.is("Blur")) {
         Framebuffer v2 = this.client.getFramebuffer();

         if (v2 != null && v2.getColorAttachmentView() != null) {
            this.m1888();
            this.m1890(v2.textureWidth, v2.textureHeight, v1);
            this.m1891(v2);
         }
      }
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
      if (enabled) {
         this.m1888();

         this.f1565 = System.nanoTime();
      }
   }

   private void m1890(int width, int height, ShaderSky module) {
      float opacity = m1894(module);
      Color primary = new Color(ShaderSky.geteColor1(), true);
      Color secondary = new Color(ShaderSky.geteColor2(), true);
      Color accent = Color.WHITE;
      if (module.mode.is("Nebula") || module.mode.is("Stratus")) {
         float[] hsb = Color.RGBtoHSB(primary.getRed(), primary.getGreen(), primary.getBlue(), null);
         accent = Color.getHSBColor(hsb[0], 1.0F, 1.0F);
      }
      Camera camera = this.client.gameRenderer.getCamera();
      this.f1563.clear();
      this.f1563.putFloat((float)Math.toRadians(camera.getYaw()));
      this.f1563.putFloat((float)Math.toRadians(camera.getPitch()));
      this.f1563.putFloat((float)(System.nanoTime() - this.f1565) / 1_000_000_000.0F);
      this.f1563.putFloat(opacity);
      m1892(this.f1563, primary, opacity, module.starAlpha.getValue());
      m1892(this.f1563, secondary, opacity);
      m1892(this.f1563, accent, opacity);
      this.f1563.putFloat((float)m1893(module.mode.getValue()));
      this.f1563.putFloat(module.speed.getValue());
      this.f1563.putFloat(module.scale.getValue());
      this.f1563.putFloat(module.intensity.getValue());
      this.f1563.putFloat(module.stars.getValue());
      this.f1563.putFloat(module.vanillaSky.getValue() ? 1.0F : 0.0F);
      this.f1563.putFloat(module.twinkle.getValue());
      this.f1563.putFloat(module.parallax.getValue());
      this.f1563.putFloat(module.density.getValue());
      this.f1563.putFloat(module.brightness.getValue());
      this.f1563.putFloat(0.0F);
      this.f1563.putFloat(0.0F);
      this.f1563.flip();
      RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.f1560.slice(), this.f1563);
   }

   public static it getInstance() {
      if (instance == null) {
         it result = new it();
         instance = result;
      }

      return instance;
   }

   public it() {
      this.enabled = false;
      this.f1565 = System.nanoTime();
      this.client = MinecraftClient.getInstance();
      instance = this;
   }

   public void close() {
      if (this.f1560 != null) {
         this.f1560.close();
         this.f1560 = null;
      }

      if (this.f1561 != null) {
         this.f1561.close();

         this.f1561 = null;
      }

      if (this.f1562 != null) {
         this.f1562.close();
         this.f1562 = null;
      }

      if (this.f1563 != null) {
         MemoryUtil.memFree(this.f1563);

         this.f1563 = null;
      }

      this.f1559.close();
      this.f1564 = false;
   }

   private static ByteBuffer m1896() {
      ByteBuffer vertices = MemoryUtil.memAlloc(getDomeVertexCount() * Float.BYTES * 3);
      for (int latitude = 0; latitude < SKY_LATITUDE_SEGMENTS; latitude++) {
         for (int longitude = 0; longitude < SKY_LONGITUDE_SEGMENTS; longitude++) {
            int nextLongitude = (longitude + 1) % SKY_LONGITUDE_SEGMENTS;
            if (latitude < SKY_LATITUDE_SEGMENTS - 1) {
               putSkyVertex(vertices, latitude, longitude);
               putSkyVertex(vertices, latitude + 1, longitude);
               putSkyVertex(vertices, latitude + 1, nextLongitude);
            }
            if (latitude > 0) {
               putSkyVertex(vertices, latitude, longitude);
               putSkyVertex(vertices, latitude + 1, nextLongitude);
               putSkyVertex(vertices, latitude, nextLongitude);
            }
         }
      }
      if (vertices.position() != vertices.capacity()) {
         MemoryUtil.memFree(vertices);
         throw new IllegalStateException("Sky mesh vertex count does not match its GPU draw count");
      }
      vertices.flip();
      return vertices;
   }

   private static void putSkyVertex(ByteBuffer vertices, int latitude, int longitude) {
      // Exact shared pole positions and wrapped longitudes prevent cracks.
      if (latitude == 0 || latitude == SKY_LATITUDE_SEGMENTS) {
         vertices.putFloat(0.0F).putFloat(latitude == 0 ? SKY_RADIUS : -SKY_RADIUS).putFloat(0.0F);
         return;
      }
      double polar = Math.PI * latitude / SKY_LATITUDE_SEGMENTS;
      double azimuth = Math.PI * 2.0 * longitude / SKY_LONGITUDE_SEGMENTS;
      double ringRadius = Math.sin(polar) * SKY_RADIUS;
      vertices.putFloat((float)(Math.cos(azimuth) * ringRadius));
      vertices.putFloat((float)(Math.cos(polar) * SKY_RADIUS));
      vertices.putFloat((float)(Math.sin(azimuth) * ringRadius));
   }

   private static void m1892(ByteBuffer buffer, Color color, float opacity) {
      m1892(buffer, color, opacity, (float)color.getAlpha() / 255.0F * opacity);
   }

   private static void m1892(ByteBuffer buffer, Color color, float opacity, float alpha) {
      float temp1 = (float)color.getRed();

      buffer.putFloat(temp1 / 255.0F);
      buffer.putFloat((float)color.getGreen() / 255.0F);
      buffer.putFloat((float)color.getBlue() / 255.0F);
      buffer.putFloat(alpha);
   }

   public void invalidate() {

      this.enabled = false;
      this.close();
   }

   private void m1889(Framebuffer framebuffer, ShaderSky module) {
      if (framebuffer.getColorAttachment() != null && framebuffer.getColorAttachmentView() != null) {
         ms result = this.f1559;
         GpuTexture temp1 = framebuffer.getColorAttachment();
         GpuTextureView temp2 = framebuffer.getColorAttachmentView();

         GpuTextureView v3 = result.blur(temp1, temp2, framebuffer.textureWidth, framebuffer.textureHeight, 3, 3.0F);
         if (v3 != null) {
            this.m1890(framebuffer.textureWidth, framebuffer.textureHeight, module);

            this.m1895(framebuffer, BLUR_PIPELINE(), v3);
         }
      }
   }

   private void m1888() {
      if (!this.f1564) {
         this.f1563 = MemoryUtil.memAlloc(BUFFER_SIZE);
         ByteBuffer v1 = MemoryUtil.memAlloc(4);
         v1.putInt(0);
         v1.flip();
         this.f1561 = RenderSystem.getDevice().createBuffer(() -> {
            int temp1 = -1921336362;
            int v0 = -1613326269;

            return StrDec.d("FtdOUq66kNE3MFlIWLuz89gwN3ZZl6cp/WAbjXvo", temp1);
         }, 32, v1);
         MemoryUtil.memFree(v1);
         this.f1560 = RenderSystem.getDevice().createBuffer(() -> {
            int temp1 = 152751778;

            return StrDec.d("YqIu1trP8FVDRTnMLM7Td6xFRukp6dGAkg==", temp1);
         }, 136, BUFFER_SIZE);
         ByteBuffer v2 = m1896();
         this.f1562 = RenderSystem.getDevice().createBuffer(() -> {

            return "client:shader_sky_celestial_vertex";
         }, 32, v2);

         MemoryUtil.memFree(v2);
         this.f1564 = true;
      }
   }

   private static float m1894(ShaderSky module) {
      int v1 = -977907367;
      int temp1 = v1 * (v1 + 1);

      if (module.mode.is("Blur")) {

         return module.intensity.getValue();
      } else {
         return module.vanillaSky.getValue() ? 0.78F : 1.0F;
      }
   }

   
}
