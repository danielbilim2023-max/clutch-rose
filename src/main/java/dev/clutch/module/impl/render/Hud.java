package dev.clutch.module.impl.render;

import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.joml.Vector2f;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.theme.wo;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.satoshi.ep;
import dev.clutch.utils.render.zr;

import dev.clutch.module.setting.Setting;
import dev.clutch.notification.Notification;
@ModuleAnnotation(
   name = "Hud",
   desc = "Client HUD customization",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Hud extends Module {
   private zr f410;
   private long f408;
   private double f405;
   public BooleanSetting bpstps;
   public Animation keybindsMaxKeyWidthAnim;
   public Vf clickbinds_drag;
   public Vf inventory_drag;
   private final Map<String, Hud.fh> f404;
   public MinecraftClient EventItemUse;
   public Animation keybindsWidthAnim;
   public BooleanSetting arrayListHude;
   private boolean f411;
   private float f409;
   public BooleanSetting keybindslist;
   public BooleanSetting porionList;
   public SliderSetting volume;
   public Animation mainAnim;
   dev.clutch.utils.animation.satoshi.Animation animation;
   public Vf armor_drag;
   public BooleanSetting armorHud;
   public BooleanSetting waterMark = new BooleanSetting("Client logo", true);
   private double f407;
   private double f406;
   public ModeSetting typeNotify;
   public Vf keybinds_drag;
   public MultiSetting elempt;
   public Vf arraylist_drag;
   public BooleanSetting inventoryHud;
   public Vf cords_drag;
   public Vf bps_drag;
   public Vf potions_drag;
   private float f403;
   public Vf tps_drag;
   public Animation withpan;
   public Vf watermark_drag;
   public BooleanSetting cortds = new BooleanSetting("Coordinates", true);

   public Hud() {
      this.bpstps = new BooleanSetting("BPS and TPS", true);
      this.porionList = new BooleanSetting("Active effects", true);
      this.keybindslist = new BooleanSetting("Active keybinds", true);
      this.arrayListHude = new BooleanSetting("Array List", false);
      this.armorHud = new BooleanSetting("Armor", true);
      this.inventoryHud = new BooleanSetting("Inventory", true);
      BooleanSetting[] temp5 = new BooleanSetting[8];
      temp5[0] = this.waterMark;
      temp5[1] = this.keybindslist;
      temp5[2] = this.porionList;
      temp5[3] = this.bpstps;
      temp5[4] = this.cortds;
      temp5[5] = this.arrayListHude;
      temp5[6] = this.armorHud;
      temp5[7] = this.inventoryHud;
      this.elempt = new MultiSetting(this, "Show", temp5);
      this.volume = new SliderSetting(this, "Notification volume", 0.5F, 0.1F, 1.0F, 0.1F);
      this.typeNotify = new ModeSetting(this, "Notification type", "First", "Second", "Third");
      this.withpan = new Animation();
      this.watermark_drag = new Vf(this, "watermark_draggings");
      this.keybinds_drag = new Vf(this, "Keybinds_dragings");
      this.potions_drag = new Vf(this, "Potions_dragings");
      this.clickbinds_drag = new Vf(this, "ClickBinds_dragings", new Vector2f(8.0F, 100.0F));
      this.arraylist_drag = new Vf(this, "ArrayList_dragings", new Vector2f(10000.0F, 4.0F));
      this.armor_drag = new Vf(this, "Armor_dragings", new Vector2f(160.0F, 90.0F));
      this.inventory_drag = new Vf(this, "Inventory_dragings", new Vector2f(160.0F, 170.0F));
      this.cords_drag = new Vf(this, "Cords_dragings", new Vector2f(-999.0F, -999.0F));
      this.bps_drag = new Vf(this, "Bps_dragings", new Vector2f(-999.0F, -999.0F));
      this.tps_drag = new Vf(this, "Tps_dragings", new Vector2f(-999.0F, -999.0F));
      this.f403 = -1.0F;
      this.mainAnim = new Animation();
      this.keybindsWidthAnim = new Animation();
      this.keybindsMaxKeyWidthAnim = new Animation();
      this.f404 = new LinkedHashMap<>();
      this.animation = new ep(200, 1.0);
      this.f411 = false;
   }

   public static int getHudColor() {
      int result = wo.getHudColor();

      return result;
   }

   public static int getVisualsColor() {
      int result = wo.getVisualColor();

      return result;
   }

   public static float getAlpha() {
      float result;
      if (wo.getOpacity() < 0.98F) {
         result = wo.getOpacity();
      } else {
         result = 0.98F;

         
      }

      return result;
   }

   public static boolean getShadow() {

      return false;
   }

   @Environment(EnvType.CLIENT)
   private static class fh {
      boolean active;
      String name;
      boolean negative;
      int durationTicks;
      StatusEffectInstance effectInstance;
      String duration;
      int lvl;
      Animation animation;

      public fh(String name, String duration, int lvl, boolean negative, int durationTicks, StatusEffectInstance effectInstance) {
         this.name = name;
         this.duration = duration;
         this.lvl = lvl;
         this.negative = negative;
         this.durationTicks = durationTicks;
         this.animation = new Animation();
         this.active = true;
         this.effectInstance = effectInstance;
      }

      
   }
}
