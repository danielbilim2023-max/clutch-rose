package dev.clutch.module.impl.render;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.ft;
import dev.clutch.utils.render.ht;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Shader ESP",
   category = Category.RENDER,
   desc = "Shader ESP with glow halos around entities"
)
@Environment(EnvType.CLIENT)
public class ShaderESP extends Module implements Jf {
   public SliderSetting shimmerBrightness;
   public BooleanSetting outline;
   public ModeSetting typeColor;
   public BooleanSetting shimmer;
   public SliderSetting outlineWhite;
   public SliderSetting opacity;
   public SliderSetting innerGlow;
   private final Lf f760;
   private static ShaderESP instance;
   public Sf previewButton = Lf.button(this);
   public Framebuffer customFboReference;
   public BooleanSetting ignoreNaked;
   public SliderSetting shimmerWidth;
   public SliderSetting outlineWidth;
   public SliderSetting saturation;
   public BooleanSetting items;
   public SliderSetting glowStrength;
   public Tf tintColor;
   public BooleanSetting localPlayer = new BooleanSetting(this, "Local player", true);
   public ModeSetting outlineMode;
   public BooleanSetting friendColor;
   public SliderSetting glowFalloff;
   public BooleanSetting pulse;
   public BooleanSetting players = new BooleanSetting(this, "Players", true);
   public SliderSetting outlineStrength;
   public BooleanSetting mobs;
   public BooleanSetting fill;
   private Entity f761;
   public SliderSetting fillOpacity;
   public SliderSetting shimmerPeriod;
   public SliderSetting pulseSpeed;
   public BooleanSetting glow;
   public SliderSetting glowRadius;
   public SliderSetting pulseAmount;
   public Tf friendTint;
   private static final Set<Entity> allTargets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

   @EventTarget
   public void onTick(EventRenderModel event) {
      allTargets.clear();
      if (EventItemUse.world != null && EventItemUse.player != null) {
         for (Entity v3 : EventItemUse.world.getEntities()) {
            if (this.m835(v3)) {
               allTargets.add(v3);
            }
         }

         if (this.f761 != null && !this.f761.isRemoved()) {
            allTargets.add(this.f761);
         }
      }
   }

   @Override
   public void previewTick(Kf ctx) {

      this.f761 = ctx.dummy();
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      allTargets.clear();

      if (this.isEnabled()) {
         ht.getInstance().invalidate();
      }
   }

   private static boolean m836(PlayerEntity p) {
      ItemStack result = p.getEquippedStack(EquipmentSlot.HEAD);

      if (result.isEmpty()) {

         if (p.getEquippedStack(EquipmentSlot.CHEST).isEmpty()
            && p.getEquippedStack(EquipmentSlot.LEGS).isEmpty()
            && p.getEquippedStack(EquipmentSlot.FEET).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public int getColor() {
      return this.typeColor.is("Theme") ? Up.getClientColor1(1) : this.tintColor.getValue();
   }

   private boolean m835(Entity entity) {
      if (entity instanceof PlayerEntity v2) {
         if (v2.getCustomName() != null && v2.getCustomName().getString().startsWith("Ghost_")) {
            return false;
         } else if (!this.players.getValue()) {
            return false;
         } else if (this.ignoreNaked.getValue() && !m836(v2)) {

            return false;
         } else {
            return true;
         }
      } else if (entity instanceof ClientPlayerEntity) {
         return this.localPlayer.getValue();
      } else if (entity instanceof LivingEntity) {
         return this.mobs.getValue();
      } else {
         return entity instanceof ItemEntity ? this.items.getValue() : false;
      }
   }

   @Override
   public boolean previewNeedsDummy() {
      return true;
   }

   public static boolean isEspTarget(Entity entity) {
      boolean result = allTargets.contains(entity);

      return result;
   }

   @Override
   public void previewStop() {

      this.f761 = null;
      allTargets.clear();
   }

   private void m834(ft.gt p) {
      p.color = this.getColor();
      p.friendEnabled = this.friendColor.getValue();

      p.friendColor = this.friendTint.getValue();
      p.opacity = this.opacity.getValue();
      p.saturation = this.saturation.getValue();
      p.glowEnabled = this.glow.getValue();
      p.glowRadius = this.glowRadius.getValue();
      p.glowStrength = this.glowStrength.getValue();
      p.glowFalloff = this.glowFalloff.getValue();
      p.fillEnabled = this.fill.getValue();
      p.fillOpacity = this.fillOpacity.getValue();
      p.innerGlow = this.innerGlow.getValue();
      p.outlineEnabled = this.outline.getValue();
      p.outlineMode = this.outlineMode.getValueIndex();
      p.outlineWidth = this.outlineWidth.getValue().intValue();
      p.outlineStrength = this.outlineStrength.getValue();
      p.outlineWhite = this.outlineWhite.getValue();

      p.pulseEnabled = this.pulse.getValue();
      p.pulseSpeed = this.pulseSpeed.getValue();
      p.pulseAmount = this.pulseAmount.getValue();
      p.shimmerEnabled = this.shimmer.getValue();
      p.shimmerWidth = this.shimmerWidth.getValue();
      p.shimmerPeriodSec = this.shimmerPeriod.getValue();
      p.shimmerBrightness = this.shimmerBrightness.getValue();
   }

   @Override
   public void previewSpawn(Kf ctx) {
   }

   @Override
   public Lf previewSettings() {
      return this.f760;
   }

   public void onRender3D() {
      if (EventItemUse.world != null) {

         if (EventItemUse.player != null) {
            if (allTargets.isEmpty()) {
               return;
            }

            Framebuffer v1 = EventItemUse.getFramebuffer();
            if (v1 == null) {
               return;
            }

            Framebuffer v2 = this.customFboReference;
            if (v2 != null && v2.getColorAttachmentView() != null) {
               ht v3 = ht.getInstance();
               this.m834(v3.params);
               v3.renderFromFbo(v2, v1.textureWidth, v1.textureHeight);
               return;
            }

            return;
         }
      }
   }

   public static Set<Entity> getAllTargets() {
      return allTargets;
   }

   public ShaderESP() {
      this.ignoreNaked = new BooleanSetting(this, "Ignore unarmored players", false).setVisible(() -> {
         Boolean result = this.players.getValue();

         return result;
      });
      this.mobs = new BooleanSetting(this, "Mobs", true);
      this.items = new BooleanSetting(this, "Items", false);
      this.typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
      this.tintColor = new Tf(this, "Color", -52395).setVisible(() -> {
         Boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.saturation = new SliderSetting(this, "Saturation", 1.15F, 0.0F, 2.0F, 0.05F);
      this.opacity = new SliderSetting(this, "Opacity", 1.0F, 0.05F, 1.0F, 0.01F);
      this.friendColor = new BooleanSetting(this, "Friend color", true);
      this.friendTint = new Tf(this, "Friend color", -11141291).setVisible(() -> this.friendColor.getValue());
      this.glow = new BooleanSetting(this, "Glow", true);
      this.glowRadius = new SliderSetting(this, "Glow radius", 0.55F, 0.0F, 1.0F, 0.01F).setVisible(() -> {
         Boolean result = this.glow.getValue();

         return result;
      });
      this.glowStrength = new SliderSetting(this, "Glow strength", 1.6F, 0.0F, 4.0F, 0.05F).setVisible(() -> {

         return this.glow.getValue();
      });
      this.glowFalloff = new SliderSetting(this, "Glow falloff", 1.1F, 0.2F, 4.0F, 0.05F)
         .setVisible(() -> this.glow.getValue());
      this.fill = new BooleanSetting(this, "Fill", true);
      this.fillOpacity = new SliderSetting(this, "Fill density", 0.45F, 0.0F, 1.5F, 0.01F)
         .setVisible(() -> {

            return this.fill.getValue();
         });
      this.innerGlow = new SliderSetting(this, "Inner glow", 0.6F, 0.0F, 2.0F, 0.05F)
         .setVisible(() -> {
            Boolean result = this.fill.getValue();

            return result;
         });
      this.outline = new BooleanSetting(this, "Outline", true);
      this.outlineMode = new ModeSetting(this, "Outline type", "Outside", "Inside", "Both").setVisible(() -> {

         return this.outline.getValue();
      });
      this.outlineWidth = new SliderSetting(this, "Outline width", 2.0F, 1.0F, 5.0F, 1.0F).setVisible(() -> {

         return this.outline.getValue();
      });
      this.outlineStrength = new SliderSetting(this, "Outline brightness", 1.8F, 0.0F, 3.0F, 0.05F)
         .setVisible(() -> {

            return this.outline.getValue();
         });
      this.outlineWhite = new SliderSetting(this, "Outline whiteness", 0.45F, 0.0F, 1.0F, 0.01F)
         .setVisible(() -> {

            return this.outline.getValue();
         });
      this.pulse = new BooleanSetting(this, "Pulsation", false);
      this.pulseSpeed = new SliderSetting(this, "Pulsation speed", 1.0F, 0.1F, 5.0F, 0.1F)
         .setVisible(() -> {
            return this.pulse.getValue();
         });
      this.pulseAmount = new SliderSetting(this, "Pulsation strength", 0.3F, 0.0F, 1.0F, 0.05F).setVisible(() -> {
         Boolean result = this.pulse.getValue();

         return result;
      });
      this.shimmer = new BooleanSetting(this, "Shimmer", false);
      this.shimmerWidth = new SliderSetting(this, "Shimmer Width", 0.04F, 0.01F, 0.15F, 0.01F)
         .setVisible(() -> {
            Boolean result = this.shimmer.getValue();
            return result;
         });
      this.shimmerPeriod = new SliderSetting(this, "Shimmer Period", 5.0F, 1.0F, 15.0F, 0.5F).setVisible(() -> {

         return this.shimmer.getValue();
      });
      this.shimmerBrightness = new SliderSetting(this, "Shimmer brightness", 0.8F, 0.0F, 2.0F, 0.05F)
         .setVisible(() -> {

            return this.shimmer.getValue();
         });
      this.f760 = Lf.withoutInterval(this, 4.0F, 0.0F);
      instance = this;
   }

   public static ShaderESP getInstance() {

      return instance;
   }

   @Override
   protected void onDisable() {
      allTargets.clear();
   }

   @Override
   protected void onEnable() {
      ht.getInstance().invalidate();
   }

   @Override
   public void previewStart(Kf ctx) {
      OtherClientPlayerEntity temp1 = ctx.dummy();

      this.f761 = temp1;
   }

   
}
