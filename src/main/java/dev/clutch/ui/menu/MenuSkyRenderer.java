package dev.clutch.ui.menu;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.clutch.module.impl.render.ShaderSky;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Draws the client's existing procedural sky shader behind title/menu screens. */
@Environment(EnvType.CLIENT)
public final class MenuSkyRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Clutch/MenuSky");
    private static final Identifier VERTEX = Identifier.of("client", "core/menu_sky");
    private static final Identifier FRAGMENT = Identifier.of("client", "core/shader_sky");
    private static final Identifier PIPELINE_ID = Identifier.of("client", "pipeline/menu_sky");
    private static final int UNIFORM_BYTES = 112;
    private static final long STARTED_AT = System.nanoTime();
    private static RenderPipeline pipeline;
    private static GpuBuffer vertices;
    private static GpuBuffer uniforms;
    private static ByteBuffer uniformData;
    private static boolean failed;
    private static boolean cleanupRegistered;

    private MenuSkyRenderer() {}

    private static RenderPipeline pipeline() {
        if (pipeline == null) {
            pipeline = RenderPipelines.register(RenderPipeline.builder(new Snippet[] {})
                .withLocation(PIPELINE_ID)
                .withVertexShader(VERTEX)
                .withFragmentShader(FRAGMENT)
                .withVertexFormat(VertexFormats.EMPTY, com.mojang.blaze3d.vertex.VertexFormat.DrawMode.TRIANGLES)
                .withUniform("ShaderSkyData", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false)
                .withCull(false)
                .build());
        }
        return pipeline;
    }

    public static boolean render(int width, int height) {
        if (failed || width <= 0 || height <= 0) return false;
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        if (framebuffer == null || framebuffer.getColorAttachmentView() == null) return false;
        try {
            initialize();
            writeUniforms(width, height);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniforms.slice(), uniformData);
            RenderPass pass = encoder.createRenderPass(() -> "client:menu_sky", framebuffer.getColorAttachmentView(), OptionalInt.empty());
            try {
                pass.setPipeline(pipeline());
                pass.setVertexBuffer(0, vertices);
                pass.setUniform("ShaderSkyData", uniforms);
                pass.draw(0, 3);
            } finally {
                pass.close();
            }
            return true;
        } catch (RuntimeException error) {
            failed = true;
            LOGGER.warn("Menu sky shader failed; falling back to the selected wallpaper", error);
            return false;
        }
    }

    private static void initialize() {
        if (uniforms != null) return;
        ByteBuffer zero = MemoryUtil.memAlloc(4);
        try {
            zero.putInt(0).flip();
            vertices = RenderSystem.getDevice().createBuffer(() -> "client:menu_sky_vertices", 32, zero);
        } finally {
            MemoryUtil.memFree(zero);
        }
        uniforms = RenderSystem.getDevice().createBuffer(() -> "client:menu_sky_uniforms", 136, UNIFORM_BYTES);
        uniformData = MemoryUtil.memAlloc(UNIFORM_BYTES);
        if (!cleanupRegistered) {
            cleanupRegistered = true;
            ClientLifecycleEvents.CLIENT_STOPPING.register(client -> close());
        }
    }

    private static void writeUniforms(int width, int height) {
        ShaderSky sky = ShaderSky.getInstance();
        int primary = sky == null ? 0xFF257C90 : ShaderSky.geteColor1();
        int secondary = sky == null ? 0xFF4E9C8D : ShaderSky.geteColor2();
        Color a = new Color(primary, true);
        Color b = new Color(secondary, true);
        Color accent = new Color(0xFFE6FBFF, true);
        float elapsed = MenuPreferences.ambientMotion() ? (System.nanoTime() - STARTED_AT) / 1_000_000_000.0F : 0.0F;
        boolean configured = sky != null && sky.isEnabled() && !sky.mode.is("Blur");
        float mode = configured ? mode(sky.mode.getValue()) : 3.0F;
        float speed = configured ? sky.speed.getValue() : 0.42F;
        float scale = configured ? sky.scale.getValue() : 1.15F;
        float intensity = configured ? sky.intensity.getValue() : 0.9F;
        float stars = configured ? sky.stars.getValue() : 0.52F;
        float vanillaSky = configured && sky.vanillaSky.getValue() ? 1.0F : 0.0F;
        float twinkle = configured ? sky.twinkle.getValue() : 0.75F;
        float parallax = configured ? sky.parallax.getValue() : 0.0F;
        float density = configured ? sky.density.getValue() : 0.9F;
        float brightness = configured ? sky.brightness.getValue() : 1.05F;

        uniformData.clear();
        uniformData.putFloat(0).putFloat(0).putFloat(elapsed).putFloat(1);
        putColor(a, 0.8F);
        putColor(b, 1.0F);
        putColor(accent, 1.0F);
        uniformData.putFloat(mode).putFloat(speed).putFloat(scale).putFloat(intensity);
        uniformData.putFloat(stars).putFloat(vanillaSky).putFloat(twinkle).putFloat(parallax);
        uniformData.putFloat(density).putFloat(brightness).putFloat((float)width / height).putFloat(1.0F);
        uniformData.flip();
    }

    private static float mode(String value) {
        return switch (value) {
            case "Night" -> 1.0F;
            case "Snow" -> 2.0F;
            case "Sky" -> 3.0F;
            case "Star" -> 4.0F;
            case "Glow" -> 5.0F;
            case "Nebula" -> 6.0F;
            case "Stratus" -> 7.0F;
            default -> 0.0F;
        };
    }

    private static void putColor(Color color, float alpha) {
        uniformData.putFloat(color.getRed() / 255.0F).putFloat(color.getGreen() / 255.0F)
            .putFloat(color.getBlue() / 255.0F).putFloat(alpha);
    }

    private static void close() {
        if (vertices != null) { vertices.close(); vertices = null; }
        if (uniforms != null) { uniforms.close(); uniforms = null; }
        if (uniformData != null) { MemoryUtil.memFree(uniformData); uniformData = null; }
        pipeline = null;
    }
}
