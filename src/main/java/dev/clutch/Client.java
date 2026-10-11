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
import dev.clutch.event.EventManager;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.ClientUtil;
import dev.clutch.ui.DraggableWidget;
import dev.clutch.ui.WindowTitle;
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

   public void onInitializeClient() {
      Guard.init();
      String v1 = build;
      System.out.println("[Clutch] Initializing client v" + v1);
      get = this;
      DraggableWidget.init();
      WindowTitle.register();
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
                                                Matrix4f projection) {
      worldRenderTickDelta = tickCounter.getTickProgress(true);
      worldRenderProjection = new Matrix4f(projection);
      worldRenderCameraPos = camera.getCameraPos();
      worldRenderCameraYaw = camera.getYaw();
      worldRenderCameraPitch = camera.getPitch();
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
