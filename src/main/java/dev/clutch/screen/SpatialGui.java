package dev.clutch.screen;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.Client;
import dev.clutch.module.impl.render.ClickGui;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.wr;
import dev.clutch.utils.render.dt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import org.lwjgl.system.MemoryStack;

/** A real world-space ClickGUI screen backed by an off-screen texture. */
@Environment(EnvType.CLIENT)
public final class SpatialGui {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/SpatialGui");
   private static final MinecraftClient MC = MinecraftClient.getInstance();
   private static final double ANCHOR_DISTANCE = 2.5D;
   private static final double PANEL_CENTER_HEIGHT = 1.40D;
   private static final float PANEL_WORLD_WIDTH = 5.0F;
   private static final int SPATIAL_TEXTURE_WIDTH = 2048;
   private static final int SPATIAL_TEXTURE_HEIGHT = 1152;
   private static final float SPATIAL_LOGICAL_WIDTH = SPATIAL_TEXTURE_WIDTH / 2.0F;
   private static final float SPATIAL_LOGICAL_HEIGHT = SPATIAL_TEXTURE_HEIGHT / 2.0F;
   private static final float BASE_WIDTH = 532.0F;
   private static final float BASE_HEIGHT = 296.0F;
   private static final Vector4f COLOR_MODULATOR = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
   private static final Vector3f MODEL_OFFSET = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Matrix4f TEXTURE_MATRIX = new Matrix4f();
   private static final int VERTEX_SIZE = 24;
   private static final int PANEL_VERTEX_COUNT = 6;
   private static final int VERTEX_DATA_SIZE = VERTEX_SIZE * PANEL_VERTEX_COUNT;
   private static final int WHITE = 0xFFFFFFFF;
   /** Both faces use the same lightly translucent gray panel surface. */
   private static final BlendFunction PANEL_BLEND = BlendFunction.TRANSLUCENT;
   private static final RenderPipeline PANEL_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/spatial_panel"))
         .withVertexShader(Identifier.of("client", "core/spatial_panel"))
         .withFragmentShader(Identifier.of("client", "core/spatial_panel"))
         // Submit two explicit triangles. This avoids backend-dependent quad
         // expansion, which was the source of the partial/triangular panel.
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
         .withBlend(PANEL_BLEND)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );
   private static final RenderPipeline BACK_PANEL_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/spatial_panel_back"))
         .withVertexShader(Identifier.of("client", "core/spatial_panel"))
         .withFragmentShader(Identifier.of("client", "core/spatial_panel_back"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
         .withBlend(PANEL_BLEND)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );

   private static boolean active;
   private static boolean closing;
   private static boolean rendered;
   private static Vec3d anchor;
   private static Vec3d facing;
   private static float facingYaw;
   private static int draggingButton = -1;
   private static Pointer lastPointer;
   private static long renderFrames;
   private static long worldFrames;
   private static boolean ignoreOpeningToggle;
   private static SimpleFramebuffer panelFramebuffer;
   private static RawProjectionMatrix spatialProjection;
   private static RawProjectionMatrix worldProjection;
   private static GpuBuffer panelVertices;
   private static ByteBuffer panelVertexData;

   private SpatialGui() {
   }

   public static boolean isActive() {
      return (active || closing) && MC.world != null && MC.player != null;
   }

   private static boolean isInputActive() {
      return active && !closing && MC.world != null && MC.player != null;
   }

   public static void open() {
      PlayerEntity player = MC.player;
      if (player == null || MC.world == null) {
         return;
      }
      Vec3d look = player.getRotationVec(1.0F);
      facing = new Vec3d(look.x, 0.0D, look.z);
      if (facing.lengthSquared() < 0.0001D) {
         double yaw = Math.toRadians(player.getYaw());
         facing = new Vec3d(-Math.sin(yaw), 0.0D, Math.cos(yaw));
      } else {
         facing = facing.normalize();
      }
      facingYaw = player.getYaw();
      anchor = new Vec3d(player.getX(), player.getY() + PANEL_CENTER_HEIGHT, player.getZ())
         .add(facing.multiply(ANCHOR_DISTANCE));
      ClickGuiScreen screen = getScreen();
      if (screen != null) {
         screen.init();
         screen.setSpatialInputMode(true);
      }
      active = true;
      closing = false;
      rendered = false;
      ignoreOpeningToggle = false;
      draggingButton = -1;
      lastPointer = null;
      renderFrames = 0L;
      worldFrames = 0L;
      LOGGER.info("[SpatialGui] OPEN_WORLD player={} anchor={} yaw={} screenInitialized={}",
         player.getName().getString(), anchor, facingYaw, screen != null);
   }

   public static void close() {
      if (!active || closing) {
         return;
      }
      active = false;
      closing = true;
      ignoreOpeningToggle = false;
      draggingButton = -1;
      lastPointer = null;
      ClickGuiScreen screen = getScreen();
      if (screen != null) {
         // Reuse the normal GUI close animation and sound. The spatial
         // texture stays alive until the animation reaches zero.
         screen.shouldCloseOnEsc();
      }
      LOGGER.info("[SpatialGui] CLOSE_BEGIN");
   }

   public static void shutdown() {
      close();
      active = false;
      closing = false;
      rendered = false;
      anchor = null;
      facing = null;
      ClickGuiScreen screen = getScreen();
      if (screen != null) {
         screen.setSpatialInputMode(false);
      }
      dev.clutch.utils.misc.Sq.stop();
      if (panelFramebuffer != null) {
         panelFramebuffer.delete();
         panelFramebuffer = null;
      }
      NanoVGSpatialRenderer.shutdown();
      if (panelVertices != null) {
         panelVertices.close();
         panelVertices = null;
      }
      if (panelVertexData != null) {
         MemoryUtil.memFree(panelVertexData);
         panelVertexData = null;
      }
      if (spatialProjection != null) {
         spatialProjection.close();
         spatialProjection = null;
      }
      if (worldProjection != null) {
         worldProjection.close();
         worldProjection = null;
      }
   }

   public static void toggle() {
      if (closing) {
         open();
      } else if (active) {
         close();
      } else {
         open();
         ignoreOpeningToggle = active;
      }
   }

   /** Builds the GUI texture after the world pass, never touching the main framebuffer. */
   public static void renderOffscreen(RenderTickCounter tickCounter) {
      if (!isActive() || MC.currentScreen != null) {
         return;
      }
      ClickGuiScreen screen = getScreen();
      if (screen == null) {
         return;
      }
      int width = SPATIAL_TEXTURE_WIDTH;
      int height = SPATIAL_TEXTURE_HEIGHT;
      ensureFramebuffer(width, height);
      if (panelFramebuffer == null || panelFramebuffer.getColorAttachment() == null
         || panelFramebuffer.getDepthAttachment() == null) {
         LOGGER.error("[SpatialGui] OFFSCREEN_ABORT framebuffer unavailable {}x{}", width, height);
         return;
      }

      ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
      ClickGuiScreen.S = clickGui == null ? 1.0F : clickGui.size.getValue();
      float logicalWidth = logicalWidth();
      float logicalHeight = logicalHeight();
      Pointer pointer = currentPointer(logicalWidth, logicalHeight, panelWorldScale(screen));
      float mouseX = pointer == null ? -10000.0F : pointer.renderX;
      float mouseY = pointer == null ? -10000.0F : pointer.renderY;

      CommandEncoder clearEncoder = RenderSystem.getDevice().createCommandEncoder();
      clearEncoder.clearColorAndDepthTextures(panelFramebuffer.getColorAttachment(), 0,
         panelFramebuffer.getDepthAttachment(), 1.0D);
      if (spatialProjection == null) {
         spatialProjection = new RawProjectionMatrix("client:spatial_gui_projection");
      }
      Matrix4f ortho = new Matrix4f().setOrtho(0.0F, logicalWidth, logicalHeight, 0.0F, -100.0F, 100.0F);
      RenderSystem.backupProjectionMatrix();
      RenderSystem.getModelViewStack().pushMatrix();
      boolean targetStarted = false;
      boolean overlayStarted = false;
      try (MemoryStack stack = MemoryStack.stackPush()) {
         IntBuffer previousViewport = stack.mallocInt(4);
         IntBuffer previousScissor = stack.mallocInt(4);
         GL11.glGetIntegerv(GL11.GL_VIEWPORT, previousViewport);
         GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, previousScissor);
         boolean previousScissorEnabled = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
         try {
            // RenderPass selects the attachment, but it does not resize the GL
            // viewport. Keep the logical canvas and the target texture aligned.
            GL11.glViewport(0, 0, width, height);
            RenderSystem.setProjectionMatrix(spatialProjection.set(ortho), ProjectionType.ORTHOGRAPHIC);
            RenderSystem.getModelViewStack().set(new Matrix4f());
            wr.beginTarget(panelFramebuffer);
            targetStarted = true;
            dt.beginTarget(height);
            us.beginOverlay();
            overlayStarted = true;
            screen.renderSpatialOverlay(mouseX, mouseY, logicalWidth, logicalHeight);
            Client.get().render2D().flushAll();
            NanoVGSpatialRenderer.renderFrame(logicalWidth, logicalHeight,
               screen.getSpatialPanelX(), screen.getSpatialPanelY(),
               screen.getSpatialPanelWidth(), screen.getSpatialPanelHeight(), ClickGuiScreen.S);
            finishClosing(screen);
            rendered = true;
            renderFrames++;
            if (renderFrames == 1L || renderFrames % 120L == 0L) {
               LOGGER.info("[SpatialGui] OFFSCREEN_RENDER frame={} target={}x{} logical={}x{} panel={}x{} at {},{} viewport={}x{}",
                  renderFrames, width, height, logicalWidth, logicalHeight,
                  screen.getSpatialPanelWidth(), screen.getSpatialPanelHeight(),
                  screen.getSpatialPanelX(), screen.getSpatialPanelY(), width, height);
            }
         } catch (Throwable error) {
            rendered = false;
            LOGGER.error("[SpatialGui] OFFSCREEN_RENDER failed", error);
         } finally {
            if (overlayStarted) {
               try {
                  us.endOverlay();
               } catch (Throwable error) {
                  LOGGER.error("[SpatialGui] OFFSCREEN_RENDER state restore failed", error);
               }
            }
            if (targetStarted) {
               dt.endTarget();
               wr.endTarget();
            }
            GL11.glViewport(previousViewport.get(0), previousViewport.get(1),
               previousViewport.get(2), previousViewport.get(3));
            if (previousScissorEnabled) {
               GL11.glEnable(GL11.GL_SCISSOR_TEST);
               GL11.glScissor(previousScissor.get(0), previousScissor.get(1),
                  previousScissor.get(2), previousScissor.get(3));
            } else {
               GL11.glDisable(GL11.GL_SCISSOR_TEST);
            }
            RenderSystem.getModelViewStack().popMatrix();
            RenderSystem.restoreProjectionMatrix();
         }
      }
   }

   private static void finishClosing(ClickGuiScreen screen) {
      if (!closing || !screen.glomalAnim.isFinished()) {
         return;
      }
      closing = false;
      rendered = false;
      anchor = null;
      facing = null;
      screen.exit = false;
      screen.setSpatialInputMode(false);
      dev.clutch.utils.misc.Sq.stop();
      LOGGER.info("[SpatialGui] CLOSE_COMPLETE");
   }

   /** Draws the off-screen texture as an upright, depth-tested world quad. */
   public static void renderWorld(RenderTickCounter tickCounter, Matrix4f worldProjectionMatrix, Matrix4f worldView) {
      if (!isActive() || !rendered || anchor == null || facing == null
         || worldProjectionMatrix == null || worldView == null
         || MC.currentScreen != null || panelFramebuffer == null
         || panelFramebuffer.getColorAttachmentView() == null || !hasLineOfSight()) {
         return;
      }
      ClickGuiScreen screen = getScreen();
      Framebuffer main = MC.getFramebuffer();
      if (screen == null || main == null || main.getColorAttachmentView() == null || panelVertices == null) {
         return;
      }

      float logicalWidth = logicalWidth();
      float logicalHeight = logicalHeight();
      float panelX = screen.getSpatialPanelX();
      float panelY = screen.getSpatialPanelY();
      float panelWidth = screen.getSpatialPanelWidth();
      float panelHeight = screen.getSpatialPanelHeight();
      if (panelWidth <= 0.0F || panelHeight <= 0.0F) {
         panelWidth = BASE_WIDTH * ClickGuiScreen.S;
         panelHeight = BASE_HEIGHT * ClickGuiScreen.S;
         panelX = (logicalWidth - panelWidth) * 0.5F;
         panelY = (logicalHeight - panelHeight) * 0.5F;
      }
      float worldScale = PANEL_WORLD_WIDTH / panelWidth;
      float panelWorldHeight = panelHeight * worldScale;
      float centerOffsetX = (panelX + panelWidth * 0.5F - logicalWidth * 0.5F) * worldScale;
      float centerOffsetY = (panelY + panelHeight * 0.5F - logicalHeight * 0.5F) * worldScale;
      Camera camera = MC.gameRenderer.getCamera();
      Vec3d cameraPos = camera.getCameraPos();
      Vec3d right = rightVector();
      Vec3d panelCenter = anchor.add(right.multiply(centerOffsetX)).add(0.0D, -centerOffsetY, 0.0D);

      // The front uses the GUI sub-rectangle. The reverse face uses the same
      // solid panel base and deliberately does not render another view.
      boolean frontSide = cameraPos.subtract(panelCenter).dotProduct(facing) < 0.0D;

      float u0 = clamp(panelX / logicalWidth, 0.0F, 1.0F);
      float u1 = clamp((panelX + panelWidth) / logicalWidth, 0.0F, 1.0F);
      float v0 = clamp(1.0F - (panelY + panelHeight) / logicalHeight, 0.0F, 1.0F);
      float v1 = clamp(1.0F - panelY / logicalHeight, 0.0F, 1.0F);
      writePanelVertices(frontSide ? u0 : 0.0F, frontSide ? v0 : 0.0F,
         frontSide ? u1 : 1.0F, frontSide ? v1 : 1.0F);
      worldFrames++;
      if (worldFrames == 1L || worldFrames % 120L == 0L) {
         LOGGER.info("[SpatialGui] WORLD_DRAW begin frame={} anchor={} distance={} size={}x{} uv={}..{} / {}..{}",
            worldFrames, panelCenter, cameraPos.distanceTo(panelCenter), PANEL_WORLD_WIDTH, panelWorldHeight,
            u0, v0, u1, v1);
      }

      RenderSystem.backupProjectionMatrix();
      try {
         if (worldProjection == null) {
            worldProjection = new RawProjectionMatrix("client:spatial_world_projection");
         }
         // Bind the captured world projection for this world-space quad only;
         // the render hook is deliberately independent of whichever projection
         // Minecraft has active at the hand marker.
         RenderSystem.setProjectionMatrix(worldProjection.set(worldProjectionMatrix), ProjectionType.PERSPECTIVE);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         float panelYaw = frontSide ? 180.0F - facingYaw : -facingYaw;
         drawWorldPanel(encoder, main, worldView, panelCenter, cameraPos, panelWorldHeight, panelYaw, frontSide);
         if (worldFrames == 1L || worldFrames % 120L == 0L) {
            LOGGER.info("[SpatialGui] WORLD_DRAW flushed frame={} side={}", worldFrames,
               frontSide ? "front" : "back");
         }
      } catch (Throwable error) {
         LOGGER.error("[SpatialGui] WORLD_DRAW failed", error);
      } finally {
         RenderSystem.restoreProjectionMatrix();
      }
   }

   private static void drawWorldPanel(CommandEncoder encoder, Framebuffer main, Matrix4f worldView,
                                      Vec3d panelCenter, Vec3d cameraPos, float panelWorldHeight,
                                      float panelYaw, boolean frontSide) {
      RenderSystem.getModelViewStack().pushMatrix();
      try {
         RenderSystem.getModelViewStack().set(worldView);
         RenderSystem.getModelViewStack().translate(
            (float)(panelCenter.x - cameraPos.x),
            (float)(panelCenter.y - cameraPos.y),
            (float)(panelCenter.z - cameraPos.z)
         );
         RenderSystem.getModelViewStack().rotate(RotationAxis.POSITIVE_Y.rotationDegrees(panelYaw));
         RenderSystem.getModelViewStack().scale(PANEL_WORLD_WIDTH, panelWorldHeight, 1.0F);

         GpuBufferSlice transforms = RenderSystem.getDynamicUniforms().write(
            RenderSystem.getModelViewMatrix(), COLOR_MODULATOR, MODEL_OFFSET, TEXTURE_MATRIX);
         RenderPass pass = encoder.createRenderPass(() -> "client:spatial_panel_pass",
            main.getColorAttachmentView(), OptionalInt.empty(), main.getDepthAttachmentView(), OptionalDouble.empty());
         try {
            pass.setPipeline(frontSide ? PANEL_PIPELINE : BACK_PANEL_PIPELINE);
            pass.setVertexBuffer(0, panelVertices);
            if (frontSide) {
               pass.bindTexture("Sampler0", panelFramebuffer.getColorAttachmentView(),
                  RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            }
            RenderSystem.bindDefaultUniforms(pass);
            pass.setUniform("DynamicTransforms", transforms);
            pass.draw(0, PANEL_VERTEX_COUNT);
         } finally {
            pass.close();
         }
      } finally {
         RenderSystem.getModelViewStack().popMatrix();
      }
   }

   public static boolean handleMouseButton(int button, int action) {
      if (!isInputActive() || MC.currentScreen != null) return false;
      if (action == 0 && draggingButton == button) {
         ClickGuiScreen screen = getScreen();
         Pointer pointer = currentPointer();
         if (screen != null) {
            Pointer releasePointer = pointer != null ? pointer : lastPointer;
            if (releasePointer != null) {
               screen.mouseReleased(new Click(releasePointer.renderX, releasePointer.renderY,
                  new MouseInput(button, 0)));
            }
         }
         draggingButton = -1;
         lastPointer = null;
         return true;
      }
      Pointer pointer = currentPointer();
      ClickGuiScreen screen = getScreen();
      if (screen == null) return false;
      if (pointer == null) {
         LOGGER.info("[SpatialGui] INPUT button={} action={} miss", button, action);
         return action == 1 && button == 0 && screen.finishSpatialOutsideClick();
      }
      if (action == 1) {
         LOGGER.info("[SpatialGui] INPUT button={} action={} pointer=({}, {}) panel=({}, {} {}x{})",
            button, action, pointer.renderX, pointer.renderY,
            screen.getSpatialPanelX(), screen.getSpatialPanelY(),
            screen.getSpatialPanelWidth(), screen.getSpatialPanelHeight());
         draggingButton = button;
         lastPointer = pointer;
         screen.mouseClicked(new Click(pointer.renderX, pointer.renderY, new MouseInput(button, 0)), false);
      }
      return true;
   }

   public static void handleMouseMove() {
      if (!isInputActive() || draggingButton < 0 || MC.currentScreen != null) return;
      Pointer pointer = currentPointer();
      if (pointer == null) return;
      if (lastPointer != null) {
         ClickGuiScreen screen = getScreen();
         if (screen != null) {
            screen.mouseDragged(new Click(pointer.renderX, pointer.renderY, new MouseInput(draggingButton, 0)),
               pointer.renderX - lastPointer.renderX, pointer.renderY - lastPointer.renderY);
         }
      }
      lastPointer = pointer;
   }

   public static boolean handleScroll(double horizontal, double vertical) {
      if (!isInputActive() || MC.currentScreen != null) return false;
      Pointer pointer = currentPointer();
      ClickGuiScreen screen = getScreen();
      if (pointer == null || screen == null) return false;
      screen.mouseScrolled(pointer.renderX, pointer.renderY, horizontal, vertical);
      return true;
   }

   public static boolean handleKey(KeyInput input, int action) {
      if (!isInputActive() || MC.currentScreen != null) return false;
      ClickGuiScreen screen = getScreen();
      // Binding/search/text capture must win over the spatial toggle key and
      // Escape, just as it does in the normal Screen input path.
      if (screen != null && screen.isSpatialInputCapturing()) {
         if (action == 1 || action == 2) {
            screen.keyPressed(input);
         }
         return true;
      }
      if (action == 1 && input.key() == 256) {
         close();
         return true;
      }
      ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
      if (ignoreOpeningToggle && action == 1 && clickGui != null && input.key() == clickGui.getKey()) {
         ignoreOpeningToggle = false;
         LOGGER.info("[SpatialGui] OPENING_TOGGLE_SUPPRESSED key={}", input.key());
         return true;
      }
      if (action == 1 && clickGui != null && input.key() == clickGui.getKey()) {
         close();
         return true;
      }
      return false;
   }

   public static boolean handleChar(CharInput input) {
      if (!isInputActive() || MC.currentScreen != null) return false;
      ClickGuiScreen screen = getScreen();
      if (screen == null || !screen.isSpatialInputCapturing()) return false;
      screen.charTyped(input);
      return true;
   }

   private static ClickGuiScreen getScreen() {
      if (Client.get() == null || Client.get().getClickGuiScreen() == null) return null;
      return (ClickGuiScreen)Client.get().getClickGuiScreen();
   }

   private static float logicalWidth() {
      if (active || closing) {
         return SPATIAL_LOGICAL_WIDTH;
      }
      float scaleFactor = (float)MC.getWindow().getScaleFactor();
      return MC.getWindow().getScaledWidth() / (2.0F / Math.max(0.001F, scaleFactor));
   }

   private static float logicalHeight() {
      if (active || closing) {
         return SPATIAL_LOGICAL_HEIGHT;
      }
      float scaleFactor = (float)MC.getWindow().getScaleFactor();
      return MC.getWindow().getScaledHeight() / (2.0F / Math.max(0.001F, scaleFactor));
   }

   private static float panelWorldScale(ClickGuiScreen screen) {
      float width = screen == null ? 0.0F : screen.getSpatialPanelWidth();
      return PANEL_WORLD_WIDTH / Math.max(1.0F, width > 0.0F ? width : BASE_WIDTH * ClickGuiScreen.S);
   }

   private static Pointer currentPointer() {
      return currentPointer(logicalWidth(), logicalHeight(), panelWorldScale(getScreen()));
   }

   private static Pointer currentPointer(float logicalWidth, float logicalHeight, float worldScale) {
      ClickGuiScreen screen = getScreen();
      if (anchor == null || facing == null || screen == null || !hasLineOfSight()) return null;
      float panelWidth = screen.getSpatialPanelWidth();
      float panelHeight = screen.getSpatialPanelHeight();
      float panelX = screen.getSpatialPanelX();
      float panelY = screen.getSpatialPanelY();
      if (panelWidth <= 0.0F || panelHeight <= 0.0F) {
         panelWidth = BASE_WIDTH * ClickGuiScreen.S;
         panelHeight = BASE_HEIGHT * ClickGuiScreen.S;
         panelX = (logicalWidth - panelWidth) * 0.5F;
         panelY = (logicalHeight - panelHeight) * 0.5F;
      }
      float centerOffsetX = (panelX + panelWidth * 0.5F - logicalWidth * 0.5F) * worldScale;
      float centerOffsetY = (panelY + panelHeight * 0.5F - logicalHeight * 0.5F) * worldScale;
      Camera camera = MC.gameRenderer.getCamera();
      Vec3d origin = camera.getCameraPos();
      // Use the exact camera orientation used by the world projection. The
      // player entity can be interpolated differently or overridden by a
      // camera/rotation module, which otherwise shifts the hit point.
      Vec3d direction = Vec3d.fromPolar(camera.getPitch(), camera.getYaw()).normalize();
      Vec3d center = anchor.add(rightVector().multiply(centerOffsetX)).add(0.0D, -centerOffsetY, 0.0D);
      double denominator = direction.dotProduct(facing);
      if (Math.abs(denominator) < 0.0001D) return null;
      double distance = center.subtract(origin).dotProduct(facing) / denominator;
      if (distance <= 0.0D) return null;
      Vec3d hit = origin.add(direction.multiply(distance));
      Vec3d relative = hit.subtract(center);
      boolean frontSide = origin.subtract(center).dotProduct(facing) < 0.0D;
      if (!frontSide) return null;
      Vec3d screenRight = rightVector();
      float renderX = panelX + panelWidth * 0.5F + (float)(relative.dotProduct(screenRight) / worldScale);
      float renderY = panelY + panelHeight * 0.5F - (float)(relative.y / worldScale);
      if (renderX < panelX || renderX > panelX + panelWidth || renderY < panelY || renderY > panelY + panelHeight) return null;
      return new Pointer(renderX, renderY);
   }

   private static Vec3d rightVector() {
      double yaw = Math.toRadians(facingYaw);
      return new Vec3d(-Math.cos(yaw), 0.0D, -Math.sin(yaw));
   }

   private static boolean hasLineOfSight() {
      if (MC.world == null || MC.player == null || anchor == null || facing == null) return false;
      Vec3d start = MC.gameRenderer.getCamera().getCameraPos();
      HitResult result = MC.world.raycast(new RaycastContext(start, anchor, RaycastContext.ShapeType.COLLIDER,
         RaycastContext.FluidHandling.NONE, MC.player));
      return result.getType() == HitResult.Type.MISS
         || result.getPos().squaredDistanceTo(start) >= start.squaredDistanceTo(anchor) - 0.04D;
   }

   private static void ensureFramebuffer(int width, int height) {
      if (panelFramebuffer == null) panelFramebuffer = new SimpleFramebuffer("client_spatial_gui", width, height, true);
      else if (panelFramebuffer.textureWidth != width || panelFramebuffer.textureHeight != height) panelFramebuffer.resize(width, height);
      if (panelVertexData == null) panelVertexData = MemoryUtil.memAlloc(VERTEX_DATA_SIZE);
      if (panelVertices == null || panelVertices.isClosed()) {
         panelVertices = RenderSystem.getDevice().createBuffer(() -> "client:spatial_panel_vertices",
            GpuBuffer.USAGE_VERTEX | GpuBuffer.USAGE_COPY_DST, VERTEX_DATA_SIZE);
      }
   }

   private static void writePanelVertices(float u0, float v0, float u1, float v1) {
      panelVertexData.clear();
      // Local +Y is the world-space top edge. Framebuffer textures use
      // bottom-left UVs, so the visual top samples v1 and the bottom v0.
      // Winding is explicit: top-left, bottom-left, bottom-right and then
      // top-left, bottom-right, top-right.
      putVertex(-0.5F, 0.5F, u0, v1);
      putVertex(-0.5F, -0.5F, u0, v0);
      putVertex(0.5F, -0.5F, u1, v0);
      putVertex(-0.5F, 0.5F, u0, v1);
      putVertex(0.5F, -0.5F, u1, v0);
      putVertex(0.5F, 0.5F, u1, v1);
      panelVertexData.flip();
      RenderSystem.getDevice().createCommandEncoder().writeToBuffer(panelVertices.slice(0L, VERTEX_DATA_SIZE), panelVertexData);
   }

   private static void putVertex(float x, float y, float u, float v) {
      panelVertexData.putFloat(x).putFloat(y).putFloat(0.0F);
      panelVertexData.putFloat(u).putFloat(v).putInt(WHITE);
   }

   private static float clamp(float value, float min, float max) {
      return Math.max(min, Math.min(max, value));
   }

   private record Pointer(float renderX, float renderY) {
   }
}
