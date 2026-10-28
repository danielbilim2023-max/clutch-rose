package dev.clutch.module.impl.render;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector2f;
import dev.clutch.command.impl.GpsCommand;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventJump;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.display.hud.ArrayListElement;
import dev.clutch.module.impl.display.hud.AutoWardenHud;
import dev.clutch.module.impl.display.hud.BindPreview;
import dev.clutch.module.impl.display.hud.Cooldowns;
import dev.clutch.module.impl.display.hud.GpsHud;
import dev.clutch.module.impl.display.hud.Hotkeys;
import dev.clutch.module.impl.display.hud.HudItemQueue;
import dev.clutch.module.impl.display.hud.Info;
import dev.clutch.module.impl.display.hud.Keystrokes;
import dev.clutch.module.impl.display.hud.Logotype;
import dev.clutch.module.impl.display.hud.MediaPlayer;
import dev.clutch.module.impl.display.hud.Notifications;
import dev.clutch.module.impl.display.hud.Potions;
import dev.clutch.module.impl.display.hud.TargetHud;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.screen.InterfaceEditorScreen;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.utils.misc.Vf;

/**
 * Client HUD. The drawing itself lives in {@code display.hud}; this module owns the
 * element selection, opacity and drag settings and feeds each element its frame.
 */
@ModuleAnnotation(
   name = "Inter Face",
   desc = "Client HUD customization",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class InterFace extends Module {
   public ModeSetting typeNotify;
   public SliderSetting volume;
   public SliderSetting alphaHUD;
   public SliderSetting backgroundAlpha;
   public BooleanSetting showBps;
   public BooleanSetting showTps;
   public BooleanSetting arrayListShowModes;
   public BooleanSetting arrayListSideBar;
   public SliderSetting arrayListBackgroundAlpha;
   public SliderSetting arrayListAnimation;
   public SliderSetting arrayListFontSize;
   public ModeSetting arrayListColorMode;
   public MultiSetting element;
   public BooleanSetting notifyModules;
   public ModeSetting targetHudTarget;
   public BooleanSetting targetHudMobs;
   public SliderSetting targetHudRange;
   public final Sf openInterfaceEditor;

   public Vf logotypeDrag;
   public Vf infoDrag;
   public Vf potionsDrag;
   public Vf cooldownsDrag;
   public Vf hotkeysDrag;
   public Vf arrayListDrag;
   public Vf targetHudDrag;
   public Vf notificationsDrag;
   public Vf bindPreviewDrag;
   public Vf autoWardenDrag;
   public Vf gpsDrag;
   public Vf mediaPlayerDrag;
   public Vf keystrokesDrag;

   private final Logotype logotype;
   private final Info info;
   private final Potions potions;
   private final Cooldowns cooldowns;
   private final Hotkeys hotkeys;
   private final ArrayListElement arrayList;
   private final TargetHud targetHud;
   private final Notifications notifications;
   private final BindPreview bindPreview;
   private final AutoWardenHud autoWarden;
   private final GpsHud gps;
   private final MediaPlayer mediaPlayer;
   private final Keystrokes keystrokes;

   public InterFace() {
      BooleanSetting[] elements = new BooleanSetting[]{
         new BooleanSetting("Logotype", true),
         new BooleanSetting("Info", true),
         new BooleanSetting("Potions", true),
         new BooleanSetting("Cooldowns", false),
         new BooleanSetting("TargetHud", true),
         new BooleanSetting("Notifications", true),
         new BooleanSetting("Hotkeys", false),
         new BooleanSetting("BindPreview", false),
         new BooleanSetting("ArrayList", true),
         new BooleanSetting("AutoWarden", false),
         new BooleanSetting("MediaPlayer", true),
         new BooleanSetting("Keystrokes", true)
      };
      this.element = new MultiSetting(this, "Elements", elements);
      this.typeNotify = new ModeSetting(this, "Notification type", "First", "Second", "Third", "Fourth", "Fifth");
      this.volume = new SliderSetting(this, "Notification volume", 0.5F, 0.1F, 1.0F, 0.1F);
      this.alphaHUD = new SliderSetting(this, "HUD opacity", 0.9F, 0.0F, 1.0F, 0.05F);
      this.backgroundAlpha = new SliderSetting(this, "HUD: Background Alpha", 190.0F, 0.0F, 255.0F, 5.0F);
      this.showBps = new BooleanSetting("Show BPS", true)
         .setVisible(() -> this.element.getValue("Info"));
      this.showTps = new BooleanSetting("Show TPS", true)
         .setVisible(() -> this.element.getValue("Logotype"));
      this.arrayListShowModes = new BooleanSetting("ArrayList: Show Modes", true)
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.arrayListBackgroundAlpha = new SliderSetting(this, "ArrayList: Background Alpha", 190.0F, 0.0F, 255.0F, 5.0F)
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.arrayListAnimation = new SliderSetting(this, "ArrayList: Animation Speed", 200.0F, 100.0F, 400.0F, 10.0F)
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.arrayListFontSize = new SliderSetting(this, "ArrayList: Font Size", 7.0F, 5.0F, 9.0F, 0.25F)
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.arrayListSideBar = new BooleanSetting("ArrayList: Side Bar", false)
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.arrayListColorMode = new ModeSetting(this, "ArrayList: Color Mode", "White", "Accent", "Gradient")
         .setVisible(() -> this.element.getValue("ArrayList"));
      this.targetHudTarget = new ModeSetting(this, "TargetHud: Target", "Crosshair", "Nearest", "Aura")
         .setVisible(() -> this.element.getValue("TargetHud"));
      this.targetHudMobs = new BooleanSetting("TargetHud: Mobs", true)
         .setVisible(() -> this.element.getValue("TargetHud"));
      this.targetHudRange = new SliderSetting(this, "TargetHud: Range", 24.0F, 4.0F, 48.0F, 1.0F)
         .setVisible(() -> this.element.getValue("TargetHud"));
      this.notifyModules = new BooleanSetting("Modules", true);

      this.logotypeDrag = new Vf(this, "Logotype position", new Vector2f(8.0F, 8.0F));
      this.infoDrag = new Vf(this, "Info position", new Vector2f(10.0F, 210.0F));
      this.potionsDrag = new Vf(this, "Potions position", new Vector2f(10.0F, 160.0F));
      this.cooldownsDrag = new Vf(this, "Cooldowns position", new Vector2f(8.0F, 142.0F));
      this.hotkeysDrag = new Vf(this, "Hotkeys position", new Vector2f(8.0F, 214.0F));
      this.keystrokesDrag = new Vf(this, "Keystrokes position", new Vector2f(10.0F, 120.0F));
      this.arrayListDrag = new Vf(this, "ArrayList position", new Vector2f(3000.0F, 40.0F));
      this.targetHudDrag = new Vf(this, "TargetHud position", new Vector2f(170.0F, 96.0F));
      this.notificationsDrag = new Vf(this, "Notifications position", new Vector2f(0.0F, 84.0F));
      this.bindPreviewDrag = new Vf(this, "BindPreview position", new Vector2f(130.0F, 214.0F));
      this.autoWardenDrag = new Vf(this, "AutoWarden position", new Vector2f(160.0F, 100.0F));
      this.gpsDrag = new Vf(this, "GPS position", new Vector2f(200.0F, 20.0F));
      this.mediaPlayerDrag = new Vf(this, "MediaPlayer position", new Vector2f(0.0F, 30.0F));

      this.logotype = new Logotype(this.logotypeDrag);
      this.info = new Info(this.infoDrag);
      this.potions = new Potions(this.potionsDrag);
      this.cooldowns = new Cooldowns(this.cooldownsDrag);
      this.hotkeys = new Hotkeys(this.hotkeysDrag);
      this.arrayList = new ArrayListElement(this.arrayListDrag);
      this.targetHud = new TargetHud(this.targetHudDrag);
      this.notifications = new Notifications(this.notificationsDrag);
      this.bindPreview = new BindPreview(this.bindPreviewDrag);
      this.autoWarden = new AutoWardenHud(this.autoWardenDrag);
      this.gps = new GpsHud(this.gpsDrag);
      this.mediaPlayer = new MediaPlayer(this.mediaPlayerDrag);
      this.keystrokes = new Keystrokes(this.keystrokesDrag);

      this.openInterfaceEditor = new Sf(this, "Open interface editor", () -> {
         if (EventItemUse.currentScreen instanceof dev.clutch.screen.ClickGuiScreen parent) {
            EventItemUse.setScreen(new InterfaceEditorScreen(parent, this));
         }
      });
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      GpsCommand.hudMode = true;
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      GpsCommand.hudMode = false;
   }

   @EventTarget
   public void onDisplayEvent(EventReceivePacket event) {
      if (!this.isEnabled() || EventItemUse.player == null || EventItemUse.world == null) {
         return;
      }
      if (EventItemUse.currentScreen instanceof InterfaceEditorScreen) {
         return;
      }
      this.renderElements(event.getDrawContext(), MathHelper.clamp(this.alphaHUD.getValue(), 0.0F, 1.0F));
   }

   @EventTarget
   public void onMousePress(EventJump event) {
      if (this.isEnabled() && EventItemUse.currentScreen == null) {
         if (this.element.getValue("Keystrokes")) {
            this.keystrokes.onClick(event.getButton());
         }
         if (this.element.getValue("MediaPlayer")) {
            this.mediaPlayer.onMouseClick(event);
         }
      }
   }

   public void renderEditorElements(EventReceivePacket event) {
      if (EventItemUse.player == null || EventItemUse.world == null) {
         return;
      }
      dev.clutch.module.impl.display.hud.HudElement.editorMode = true;
      try {
         this.renderElements(event.getDrawContext(), 0.95F);
      } finally {
         dev.clutch.module.impl.display.hud.HudElement.editorMode = false;
      }
   }

   private void renderElements(DrawContext context, float alpha) {
      if (this.element.getValue("Logotype")) {
         this.logotype.render(context, alpha);
      }
      if (this.element.getValue("Info")) {
         this.info.render(context, alpha);
      }
      if (this.element.getValue("Potions")) {
         this.potions.render(context, alpha);
      }
      if (this.element.getValue("Cooldowns")) {
         this.cooldowns.render(context, alpha);
      }
      if (this.element.getValue("Hotkeys")) {
         this.hotkeys.render(context, alpha);
      }
      if (this.element.getValue("ArrayList")) {
         this.arrayList.render(context, alpha);
      }
      if (this.element.getValue("TargetHud")) {
         this.targetHud.render(context, alpha);
      }
      if (this.element.getValue("Notifications")) {
         this.notifications.render(context, alpha);
      }
      if (this.element.getValue("BindPreview")) {
         this.bindPreview.render(context, alpha);
      }
      if (this.element.getValue("AutoWarden")) {
         this.autoWarden.render(context, alpha);
      }
      if (this.element.getValue("MediaPlayer")) {
         this.mediaPlayer.render(context, alpha);
      }
      if (this.element.getValue("Keystrokes")) {
         this.keystrokes.render(context, alpha);
      }
      if (GpsCommand.INSTANCE != null && GpsCommand.INSTANCE.hasTarget()) {
         this.gps.render(context, alpha);
      }
      HudItemQueue.flush(context);
   }

   public List<Vf> getEditorElements() {
      List<Vf> result = new ArrayList<>();
      if (this.element.getValue("Logotype")) result.add(this.logotypeDrag);
      if (this.element.getValue("Info")) result.add(this.infoDrag);
      if (this.element.getValue("Potions")) result.add(this.potionsDrag);
      if (this.element.getValue("Cooldowns")) result.add(this.cooldownsDrag);
      if (this.element.getValue("Hotkeys")) result.add(this.hotkeysDrag);
      if (this.element.getValue("ArrayList")) result.add(this.arrayListDrag);
      if (this.element.getValue("TargetHud")) result.add(this.targetHudDrag);
      if (this.element.getValue("Notifications")) result.add(this.notificationsDrag);
      if (this.element.getValue("BindPreview")) result.add(this.bindPreviewDrag);
      if (this.element.getValue("AutoWarden")) result.add(this.autoWardenDrag);
      if (this.element.getValue("Keystrokes")) result.add(this.keystrokesDrag);
      if (this.element.getValue("MediaPlayer")) result.add(this.mediaPlayerDrag);
      if (GpsCommand.INSTANCE != null && GpsCommand.INSTANCE.hasTarget()) result.add(this.gpsDrag);
      return result;
   }

   public float getElementScale(Vf element) {
      return 1.0F;
   }

   public SliderSetting getElementScaleSetting(Vf element) {
      return null;
   }

   public boolean isHud2() {
      return true;
   }

   public static InterFace getInstance() {
      return Uq.get(InterFace.class);
   }
}
