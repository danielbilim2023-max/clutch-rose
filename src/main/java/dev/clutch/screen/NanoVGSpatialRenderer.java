package dev.clutch.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Small NanoVG decoration pass for the already-rendered spatial framebuffer.
 * The ClickGUI itself remains Minecraft-rendered so its existing fonts,
 * textures, animations, and batching keep working unchanged.
 */
@Environment(EnvType.CLIENT)
final class NanoVGSpatialRenderer {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/SpatialGui/NanoVG");
   private static long context;
   private static boolean unavailable;
   private static boolean frameOpen;
   private static boolean missingFramebufferLogged;

   private NanoVGSpatialRenderer() {
   }

   static void renderFrame(float canvasWidth, float canvasHeight,
                           float panelX, float panelY, float panelWidth, float panelHeight,
                           float scale) {
      renderLayer(canvasWidth, canvasHeight, panelX, panelY, panelWidth, panelHeight, scale, false, true);
   }

   static void renderBackdrop(float canvasWidth, float canvasHeight,
                              float panelX, float panelY, float panelWidth, float panelHeight,
                              float scale) {
      renderLayer(canvasWidth, canvasHeight, panelX, panelY, panelWidth, panelHeight, scale, true, false);
   }

   private static void renderLayer(float canvasWidth, float canvasHeight,
                                   float panelX, float panelY, float panelWidth, float panelHeight,
                                   float scale, boolean backdrop, boolean border) {
      if (unavailable || canvasWidth <= 0.0F || canvasHeight <= 0.0F
         || panelWidth <= 0.0F || panelHeight <= 0.0F) {
         return;
      }

      int previousDrawFramebuffer = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
      int previousReadFramebuffer = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
      if (previousDrawFramebuffer == 0) {
         // Drawing to FBO 0 here would put the decoration on the main screen.
         // Minecraft's render pass should have the spatial target bound.
         if (!missingFramebufferLogged) {
            LOGGER.warn("[SpatialGui] NanoVG skipped: no off-screen framebuffer is bound");
            missingFramebufferLogged = true;
         }
         return;
      }
      missingFramebufferLogged = false;

      int[] previousViewport = new int[4];
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, previousViewport);
      boolean previousScissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
      boolean previousBlend = GL11.glIsEnabled(GL11.GL_BLEND);
      boolean previousDepth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
      boolean previousCull = GL11.glIsEnabled(GL11.GL_CULL_FACE);

      try {
         ensureContext();
         if (context == 0L) {
            return;
         }

         int pixelWidth = Math.max(1, Math.round(canvasWidth * 2.0F));
         int pixelHeight = Math.max(1, Math.round(canvasHeight * 2.0F));
         GL11.glViewport(0, 0, pixelWidth, pixelHeight);
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
         GL11.glDisable(GL11.GL_DEPTH_TEST);
         GL11.glDisable(GL11.GL_CULL_FACE);
         GL11.glEnable(GL11.GL_BLEND);

         NanoVG.nvgBeginFrame(context, canvasWidth, canvasHeight, 2.0F);
         frameOpen = true;
         try (MemoryStack stack = MemoryStack.stackPush()) {
            NVGColor outer = NVGColor.malloc(stack);
            NVGColor innerFill = NVGColor.malloc(stack);
            NVGColor outline = NVGColor.malloc(stack);
            NVGColor inner = NVGColor.malloc(stack);
            NanoVG.nvgRGBAf(0.015F, 0.025F, 0.045F, 0.78F, outer);
            NanoVG.nvgRGBAf(0.025F, 0.055F, 0.090F, 0.72F, innerFill);
            NanoVG.nvgRGBAf(0.40F, 0.75F, 1.0F, 0.72F, outline);
            NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, 0.22F, inner);

            float inset = Math.max(1.0F, scale);
            float radius = 10.0F * scale;
            NanoVG.nvgSave(context);
            NanoVG.nvgShapeAntiAlias(context, true);

            if (backdrop) {
               NanoVG.nvgBeginPath(context);
               NanoVG.nvgRoundedRect(context, panelX, panelY, panelWidth, panelHeight, radius);
               NanoVG.nvgFillColor(context, outer);
               NanoVG.nvgFill(context);

               NanoVG.nvgBeginPath(context);
               NanoVG.nvgRoundedRect(context,
                  panelX + inset, panelY + inset,
                  Math.max(0.0F, panelWidth - inset * 2.0F),
                  Math.max(0.0F, panelHeight - inset * 2.0F),
                  Math.max(1.0F, radius - inset));
               NanoVG.nvgFillColor(context, innerFill);
               NanoVG.nvgFill(context);
            }

            if (border) {
               // A clean, vector anti-aliased outer edge and a restrained
               // inner highlight make the existing panel read as one surface.
               NanoVG.nvgBeginPath(context);
               NanoVG.nvgRoundedRect(context, panelX, panelY, panelWidth, panelHeight, radius);
               NanoVG.nvgStrokeWidth(context, Math.max(1.0F, scale));
               NanoVG.nvgStrokeColor(context, outline);
               NanoVG.nvgStroke(context);

               NanoVG.nvgBeginPath(context);
               NanoVG.nvgRoundedRect(context,
                  panelX + inset, panelY + inset,
                  Math.max(0.0F, panelWidth - inset * 2.0F),
                  Math.max(0.0F, panelHeight - inset * 2.0F),
                  Math.max(1.0F, radius - inset));
               NanoVG.nvgStrokeWidth(context, Math.max(0.6F, scale * 0.5F));
               NanoVG.nvgStrokeColor(context, inner);
               NanoVG.nvgStroke(context);
            }
            NanoVG.nvgRestore(context);
         }
         NanoVG.nvgEndFrame(context);
         frameOpen = false;
      } catch (Throwable error) {
         if (frameOpen) {
            try {
               NanoVG.nvgCancelFrame(context);
            } catch (Throwable ignored) {
            }
            frameOpen = false;
         }
         unavailable = true;
         LOGGER.error("[SpatialGui] NanoVG decoration disabled after render failure", error);
      } finally {
         if (frameOpen) {
            try {
               NanoVG.nvgCancelFrame(context);
            } catch (Throwable ignored) {
            }
            frameOpen = false;
         }
         GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, previousDrawFramebuffer);
         GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, previousReadFramebuffer);
         GL11.glViewport(previousViewport[0], previousViewport[1], previousViewport[2], previousViewport[3]);
         if (previousScissor) GL11.glEnable(GL11.GL_SCISSOR_TEST);
         else GL11.glDisable(GL11.GL_SCISSOR_TEST);
         if (previousBlend) GL11.glEnable(GL11.GL_BLEND);
         else GL11.glDisable(GL11.GL_BLEND);
         if (previousDepth) GL11.glEnable(GL11.GL_DEPTH_TEST);
         else GL11.glDisable(GL11.GL_DEPTH_TEST);
         if (previousCull) GL11.glEnable(GL11.GL_CULL_FACE);
         else GL11.glDisable(GL11.GL_CULL_FACE);
      }
   }

   private static void ensureContext() {
      if (context != 0L || unavailable) {
         return;
      }
      context = NanoVGGL3.nvgCreate(NanoVGGL3.NVG_ANTIALIAS | NanoVGGL3.NVG_STENCIL_STROKES);
      if (context == 0L) {
         unavailable = true;
         LOGGER.error("[SpatialGui] NanoVG context creation failed");
      } else {
         LOGGER.info("[SpatialGui] NanoVG context initialized");
      }
   }

   static void shutdown() {
      if (context != 0L) {
         try {
            NanoVGGL3.nvgDelete(context);
         } catch (Throwable error) {
            LOGGER.warn("[SpatialGui] NanoVG context cleanup failed", error);
         }
      }
      context = 0L;
      unavailable = false;
      frameOpen = false;
      missingFramebufferLogged = false;
   }
}
