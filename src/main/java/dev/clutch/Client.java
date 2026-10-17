package dev.clutch;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import lombok.Generated;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import dev.clutch.event.EventManager;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.ClientUtil;
import dev.clutch.ui.DraggableWidget;
import dev.clutch.ui.WindowTitle;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.manager.ModuleManager;
import dev.clutch.auth.Guard;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.CommandManager;
import dev.clutch.manager.Theme;
import dev.clutch.manager.GuiManager;
import dev.clutch.manager.rotation.RotationManager;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.WorldTracerRenderer;
import dev.clutch.manager.InventoryPresetManager;
import dev.clutch.manager.DiscordRPC;
import dev.clutch.manager.DiscordManager;
import dev.clutch.manager.ConfigManager;
import dev.clutch.manager.FriendManager;
import dev.clutch.utils.system.Bu;

@Environment(EnvType.CLIENT)
public class Client implements ClientModInitializer {
   private static volatile float worldRenderTickDelta;
   private static volatile Matrix4f worldRenderProjection = new Matrix4f();
   private static volatile Vec3d worldRenderCameraPos = Vec3d.ZERO;
   private static volatile float worldRenderCameraYaw;
   private static volatile float worldRenderCameraPitch;
   private static boolean worldRenderOriginValidated;
   private ConfigManager configManager;
   private ModuleManager moduleManager;
   private RotationManager componentManager;
   private ClickGuiScreen clickGuiScreen;
   private DiscordManager discordManager;
   private static final EventManager eventHandler = EventManager.threadSafe();
   private FriendManager friendManager;
   private final DiscordRPC rpc = new DiscordRPC();
   public static Client get;
   private us render2D;
   private InventoryPresetManager inventoryPresetManager;
   private CommandManager commandManager;
   public static String build = "5.0";
   private GuiManager guiManager;

   public void start() {
      eventHandler.registerLambdaFactory("", (lookupInMethod, klass) -> {

         Object[] var10002x = new Object[]{klass, null};

         var10002x[1] = MethodHandles.lookup();
         return (Lookup)lookupInMethod.invoke(null, var10002x);
      });

      Bu.register();
   }

   @Generated
   public us render2D() {

      return this.render2D;
   }

   @Generated
   public DiscordRPC rpc() {

      return this.rpc;
   }

   @Generated
   public ModuleManager moduleManager() {

      return this.moduleManager;
   }

   @Generated
   public ConfigManager configManager() {
      return this.configManager;
   }

   public Screen getClickGuiScreen() {
      return this.clickGuiScreen;
   }

   @Generated
   public ClickGuiScreen clickGuiScreen() {
      return this.clickGuiScreen;
   }

   @Generated
   public GuiManager guiManager() {

      return this.guiManager;
   }

   private static void silenceClutchLogs() {
      String[] names = {
         "client/GuiIcons", "Clutch/MenuMedia", "client/ClickGuiScreen", "Clutch/MenuPreferences",
         "client/SpatialGui/NanoVG", "Clutch/MenuSky", "client/SpatialGui", "client/Font",
         "client/FontRenderer", "client/FontInitializer", "client/GuiAudio", "client/HamasDetector",
         "client/SusChunkFinderV2", "client/PenguinCompanion", "client/AutoSafeAnchor", "client/AutoHitCrystal",
         "Clutch/DiscordAvatar", "dev.clutch.utils.helper.Na", "dev.clutch.mixin.PackScreenMixin"
      };
      try {
         Class<?> configurator = Class.forName("org.apache.logging.log4j.core.config.Configurator");
         Class<?> levelClass = Class.forName("org.apache.logging.log4j.Level");
         Object off = levelClass.getField("OFF").get(null);
         java.lang.reflect.Method setLevel = configurator.getMethod("setLevel", String.class, levelClass);
         for (String n : names) {
            try {
               setLevel.invoke(null, n, off);
            } catch (Throwable ignored) {
            }
         }
      } catch (Throwable ignored) {
      }
   }

   public void onInitializeClient() {
      Guard.init();
      silenceClutchLogs();
      String v1 = build;
      // log output disabled
      get = this;
      DraggableWidget.init();
      WindowTitle.register();
      GuiIcons.initialize();
      this.start();
      WorldRenderEvents.END_MAIN.register(context -> {
         MatrixStack matrices = context.matrices();
         if (matrices == null) return;
         new EventTrace(matrices, worldRenderTickDelta, new Matrix4f(worldRenderProjection),
            worldRenderCameraPos, worldRenderCameraYaw, worldRenderCameraPitch).hook();
      });
      this.discordManager = new DiscordManager();
      this.configManager = new ConfigManager();
      this.configManager.setup();
      this.friendManager = new FriendManager();
      this.friendManager.init();
      this.inventoryPresetManager = new InventoryPresetManager();
      this.inventoryPresetManager.init();
      this.moduleManager = new ModuleManager();
      this.moduleManager.init();
      WorldTracerRenderer.register();

      this.componentManager = new RotationManager();

      this.componentManager.init();
      this.commandManager = new CommandManager();
      this.commandManager.init();
      this.configManager.init();
      // Start RPC after saved module states have been restored. Loading an old
      // disabled DiscordRPC setting must not leave the profile identity offline.
      this.discordManager.init();
      this.guiManager = new GuiManager();
      this.guiManager.init();
      this.render2D = new us();
      this.clickGuiScreen = new ClickGuiScreen();
      Theme v5 = this.guiManager.getCurrentTheme();

      ClickGuiScreen.selectedTheme = v5;
      ClickGuiScreen.preSelectedTheme = this.guiManager.getCurrentTheme();
      Runtime.getRuntime().addShutdownHook(new Thread(this::unload));
   }

   @Generated
   public DiscordManager discordManager() {

      return this.discordManager;
   }

   public DiscordManager getDiscordManager() {

      return this.discordManager;
   }

   @Generated
   public FriendManager friendManager() {
      return this.friendManager;
   }

   public static Client get() {

      return get;
   }

   public static void captureWorldRenderContext(net.minecraft.client.render.RenderTickCounter tickCounter,
                                                net.minecraft.client.render.Camera camera,
                                                 Matrix4f activeProjection) {
      worldRenderTickDelta = tickCounter.getTickProgress(true);
      worldRenderProjection = new Matrix4f(activeProjection);
      worldRenderCameraPos = camera.getCameraPos();
      worldRenderCameraYaw = camera.getYaw();
      worldRenderCameraPitch = camera.getPitch();
   }

   public static Matrix4f getWorldRenderClipTransform(Matrix4f modelViewMatrix, Matrix4f vertexMatrix) {
      return new Matrix4f(worldRenderProjection).mul(modelViewMatrix).mul(vertexMatrix);
   }

   public static Vec3d getWorldRenderCrosshairOrigin(float distance, Matrix4f vertexTransform) {
      Matrix4f projection = new Matrix4f(worldRenderProjection);
      Matrix4f vertexTransformInverse = new Matrix4f(vertexTransform).invert();

      // Use a point in view space to choose a stable depth, then unproject through the live vertex transform.
      Vector4f clipPoint = new Vector4f(0.0F, 0.0F, -distance, 1.0F);
      projection.transform(clipPoint);
      if (!Float.isFinite(clipPoint.w) || Math.abs(clipPoint.w) < 1.0E-6F) return Vec3d.ZERO;

      float ndcDepth = clipPoint.z / clipPoint.w;
      Vector4f crosshairPoint = new Vector4f(0.0F, 0.0F, ndcDepth, 1.0F);
      vertexTransformInverse.transform(crosshairPoint);
      if (!Float.isFinite(crosshairPoint.w) || Math.abs(crosshairPoint.w) < 1.0E-6F) return Vec3d.ZERO;

      crosshairPoint.div(crosshairPoint.w);
      if (!Float.isFinite(crosshairPoint.x) || !Float.isFinite(crosshairPoint.y)
         || !Float.isFinite(crosshairPoint.z)) return Vec3d.ZERO;

      if (!worldRenderOriginValidated) {
         Vector4f projectedOrigin = new Vector4f(crosshairPoint);
         vertexTransform.transform(projectedOrigin);
         if (Float.isFinite(projectedOrigin.w) && Math.abs(projectedOrigin.w) >= 1.0E-6F) {
            worldRenderOriginValidated = true;
            if (false) System.out.println("[ClutchWorldOverlay] crosshairOriginNdc="
               + projectedOrigin.x / projectedOrigin.w + "," + projectedOrigin.y / projectedOrigin.w
               + " coordinateSpace=camera-relative");
         }
      }
      return new Vec3d(crosshairPoint.x, crosshairPoint.y, crosshairPoint.z);
   }

   public void unload() {

      if (this.configManager != null) {
         this.configManager.autoSave();
      }
   }

   @Generated
   public RotationManager componentManager() {

      return this.componentManager;
   }

   @Generated
   public static EventManager eventHandler() {

      return eventHandler;
   }

   @Generated
   public InventoryPresetManager inventoryPresetManager() {
      return this.inventoryPresetManager;
   }

   @Generated
   public CommandManager commandManager() {
      return this.commandManager;
   }

   
}
