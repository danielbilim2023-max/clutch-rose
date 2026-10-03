package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Vector2f;
import dev.clutch.module.impl.player.ClickHelper;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.display.interfaceimpl.Information;
import dev.clutch.module.impl.display.interfaceimpl.Potions;
import dev.clutch.module.impl.display.interfaceimpl.WaterMark;
import dev.clutch.module.impl.display.interfaceimpl.ih;
import dev.clutch.module.impl.display.interfaceimpl.jh;
import dev.clutch.module.impl.display.interfaceimpl.lh;
import dev.clutch.module.impl.display.interfaceimpl.mh;
import dev.clutch.module.impl.display.interfaceimpl.oh;
import dev.clutch.module.impl.display.interfaceimpl.qh;
import dev.clutch.module.impl.display.interfaceimpl.rh;
import dev.clutch.event.impl.EventJump;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.impl.combat.UseTracker;
import dev.clutch.module.setting.Setting;
import dev.clutch.notification.Notification;
@ModuleAnnotation(
   name = "Inter Face",
   desc = "Client HUD customization",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class InterFace extends Module {
   private final ih f418;
   public ModeSetting targetHudMode;
   public Vf targetHudDrag;
   public ModeSetting typeNotify;
   public Vf arrayList;
   private final jh f417;
   private final mh f416;
   public ModeSetting hudStyle;
   public BooleanSetting notifyEffects;
   public BooleanSetting notifyArmor;
   public Vf itemHud;
   public Vf keyBind;
   public SliderSetting sizeHud;
   public SliderSetting alphaHUD;
   public Vf music;
   private final Information f413;
   public BooleanSetting notifyModules;
   private final lh f414;
   public MultiSetting element;
   public Vf notifications;
   public SliderSetting volume;
   public BooleanSetting islandLyrics;
   private final rh f421;
   public Vf useTracker;
   private final qh f420;
   public Vf islandDrag;
   private final oh f419;
   public BooleanSetting islandAlways;
   public Vf potion;
   private final WaterMark f412;
   public Vf information;
   public Vf waterMark;
   private final Potions f415;

   @EventTarget
   public void onMousePress(EventJump event) {
      if (this.isEnabled()) {
         if (this.element.getValue("Music Player")) {
            this.f416.onMouseClick(event);
         }

         if (this.element.getValue("Dynamic Island")) {
            this.f417.onMouseClick(event, this, this.islandDrag);
         }
      }
   }

   @Override
   protected void onDisable() {
      this.f416.shutdown();
      this.f417.shutdown();
   }

   @EventTarget
   public void onDisplayEvent(EventReceivePacket eventDisplay) {
      if (EventItemUse.player != null && EventItemUse.world != null && this.isEnabled()) {
         if (this.element.getValue("Potions")) {
            this.f415.onRender(this.potion, this, eventDisplay);
         }

         if (this.element.getValue("Information")) {
            this.f413.onRender(this.information, this);
         }

         if (this.element.getValue("Key Binds")) {
            this.f414.onRender(this.keyBind, this);
         }

         if (this.element.getValue("Water mark")) {
            this.f412.onRender(this.waterMark, this);
         }

         if (this.element.getValue("Music Player")) {
            this.f416.onRender(this.music, this);
         }

         if (this.element.getValue("Dynamic Island")) {
            this.f417.onRender(this.islandDrag, this);
         }

         if (this.element.getValue("ArrayList")) {
            this.f418.onRender(this.arrayList, this);
         }

         if (this.element.getValue("Notifications")) {
            this.f419.onRender(this.notifications, this, eventDisplay);
         }

         if (this.element.getValue("Target Hud")) {
            this.f420.onRender(this.targetHudDrag, this, eventDisplay);
         }

         if (this.element.getValue("Use Tracker")) {

            this.f421.onRender(this.useTracker, this);
         }

         if (this.element.getValue("Item hud")) {
            Vector2f v2 = ClickHelper.getInstance().getHudSize();

            this.itemHud.size.set(v2.x, v2.y);
            ClickHelper.getInstance().renderHud(eventDisplay.getDrawContext(), this.itemHud.position.x, this.itemHud.position.y);
         }
      }
   }

   public boolean isTargetHudTest() {
      return this.targetHudMode.is("Second");
   }

   public InterFace() {
      BooleanSetting[] temp5 = new BooleanSetting[11];
      temp5[0] = new BooleanSetting("Water mark", true);
      temp5[1] = new BooleanSetting("Information", true);
      temp5[2] = new BooleanSetting("Key Binds", true);
      temp5[3] = new BooleanSetting("Potions", true);
      temp5[4] = new BooleanSetting("Music Player", false);
      temp5[5] = new BooleanSetting("Dynamic Island", true);
      temp5[6] = new BooleanSetting("ArrayList", false);
      temp5[7] = new BooleanSetting("Notifications", true);
      temp5[8] = new BooleanSetting("Target Hud", true);
      temp5[9] = new BooleanSetting("Item hud", false);
      temp5[10] = new BooleanSetting("Use Tracker", false);
      this.element = new MultiSetting(this, "Elements", temp5);
      this.volume = new SliderSetting(this, "Notification volume", 0.5F, 0.1F, 1.0F, 0.1F);
      this.typeNotify = new ModeSetting(this, "Notification type", "First", "Second", "Third");
      this.hudStyle = new ModeSetting(this, "HUD style", "Hud 1", "Hud 2");
      this.targetHudMode = new ModeSetting(this, "TargetHud variant", "First", "Second")
         .setVisible(() -> this.element.getValue("Target Hud"));
      this.sizeHud = new SliderSetting(this, "Interface size", 1.0F, 0.5F, 1.5F, 0.05F);
      this.alphaHUD = new SliderSetting(this, "HUD opacity", 0.6F, 0.0F, 0.9F, 0.1F);
      this.notifyEffects = new BooleanSetting(this, "Effects", true);
      this.notifyModules = new BooleanSetting(this, "Modules", true);
      this.notifyArmor = new BooleanSetting(this, "Armor", true);
      this.islandLyrics = new BooleanSetting(this, "Lyrics", true);
      this.islandAlways = new BooleanSetting(this, "Don't hide island", true);
      this.waterMark = new Vf(this, "WaterMark", new Vector2f(5.0F, 5.0F));
      this.information = new Vf(this, "Information", new Vector2f(5.0F, 30.0F));
      this.keyBind = new Vf(this, "Key Binds", new Vector2f(750.0F, 80.0F));
      this.potion = new Vf(this, "Potions", new Vector2f(5.0F, 60.0F));
      this.music = new Vf(this, "Music Player", new Vector2f(10.0F, 400.0F));
      this.islandDrag = new Vf(this, "Dynamic Island", new Vector2f(350.0F, 6.0F));
      this.arrayList = new Vf(this, "ArrayList", new Vector2f(90.0F, 40.0F));
      this.notifications = new Vf(this, "Notifications", new Vector2f(0.0F, 200.0F));
      this.targetHudDrag = new Vf(this, "Target Hud", new Vector2f(550.0F, 230.0F));
      this.itemHud = new Vf(this, "Item hud", new Vector2f(200.0F, 90.0F));
      this.useTracker = new Vf(this, "Use Tracker", new Vector2f(200.0F, 120.0F));
      this.f412 = new WaterMark();
      this.f413 = new Information();
      this.f414 = new lh();
      this.f415 = new Potions();
      this.f416 = new mh();
      this.f417 = new jh();
      this.f418 = new ih();
      this.f419 = new oh();
      this.f420 = new qh();
      this.f421 = new rh();
      this.notifications.lockX = true;
      this.islandDrag.lockX = true;
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player != null && EventItemUse.world != null && this.isEnabled()) {
         MultiSetting result = this.element;
         String temp1 = "Music Player";

         if (result.getValue(temp1)) {
            this.f416.onTick();
         }

         if (this.element.getValue("Dynamic Island")) {
            this.f417.onTick();
         }

         result = this.element;
         temp1 = "Notifications";

         if (result.getValue(temp1)) {
            this.f419.onTick(this.notifyModules, this.notifyArmor, this.notifyEffects);
         }
      }
   }

   public boolean isHud2() {

      return this.hudStyle.is("Hud 2");
   }

   public static InterFace getInstance() {
      return Uq.get(InterFace.class);
   }

   
}
