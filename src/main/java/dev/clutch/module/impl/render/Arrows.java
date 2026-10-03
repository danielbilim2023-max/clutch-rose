package dev.clutch.module.impl.render;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Arrows",
   category = Category.RENDER,
   desc = "Player arrows"
)
@Environment(EnvType.CLIENT)
public class Arrows extends Module {
   public SliderSetting size;
   public SliderSetting radius;
   public BooleanSetting onlyArmored = new BooleanSetting(this, "Ignore unarmored players", false);
   private static final Identifier ARROW_TEX = Identifier.of("client", "textures/arrow.png");
   private final Animation f402;

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null) {

         this.f402.run(EventItemUse.player.isSprinting() ? 1.0 : (EventItemUse.currentScreen == null ? 0.0 : 6.0), 0.1F, ap.SINE_OUT);
      }
   }

   private static float m455(Entity entity, float partialTicks) {
      float result = PacketUtil.interpolate(entity.lastRenderX, entity.getX(), (double)partialTicks);
      double temp1 = EventItemUse.player.lastRenderX;
      double temp2 = EventItemUse.player.getX();

      double v2 = (double)(result - PacketUtil.interpolate(temp1, temp2, (double)partialTicks));
      double v4 = (double)(
         PacketUtil.interpolate(entity.lastRenderZ, entity.getZ(), (double)partialTicks)
            - PacketUtil.interpolate(EventItemUse.player.lastRenderZ, EventItemUse.player.getZ(), (double)partialTicks)
      );
      return (float)(-(Math.atan2(v2, v4) * (180.0 / Math.PI)));
   }

   public Arrows() {
      this.size = new SliderSetting(this, "Size", 30.0F, 12.0F, 80.0F, 1.0F);
      this.radius = new SliderSetting(this, "Crosshair radius", 50.0F, 20.0F, 80.0F, 1.0F);
      this.f402 = new Animation();
   }

   @EventTarget(
      priority = -500
   )
   public void onDisplay(EventReceivePacket e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (!EventItemUse.options.hudHidden && EventItemUse.options.getPerspective().equals(Perspective.FIRST_PERSON)) {

            List<AbstractClientPlayerEntity> v2 = EventItemUse.world.getPlayers().stream().filter(p -> p != EventItemUse.player).filter(p -> {
               if (this.onlyArmored.getValue()) {
                  if (!m454(p)) {
                     return false;
                  }

                  
               }

               return true;
            }).toList();
            if (!v2.isEmpty()) {
               this.f402.update();
               float v3 = 2.0F;
               float v4 = (float)EventItemUse.getWindow().getScaleFactor();
               float v5 = v3 / v4;
               int v6 = (int)((float)EventItemUse.getWindow().getScaledWidth() / v5);
               int v7 = (int)((float)EventItemUse.getWindow().getScaledHeight() / v5);
               float v8 = e.getPartialTicks();
               float v9 = (float)v6 / 2.0F;
               float v10 = (float)v7 / 2.0F;
               float v11 = this.size.getValue() / 4.0F;
               float v12 = v10 - this.radius.getValue() - this.radius.getValue() / 4.0F * this.f402.get();
               float v13 = v12 + v11 / 2.0F - v10;

               for (AbstractClientPlayerEntity v15 : v2) {
                  int v16 = Client.get().friendManager().isFriend(v15.getName().getString()) ? Up.GREEN : Up.fade(1);
                  float v17 = m455(v15, v8) - EventItemUse.gameRenderer.getCamera().getYaw();
                  float v18 = (float)Math.toRadians((double)v17);
                  float v19 = v9 - v13 * (float)Math.sin((double)v18);
                  float v20 = v10 + v13 * (float)Math.cos((double)v18);
                  Client.get()
                     .render2D()
                     .getTexturePipeline()
                     .drawGlowTexture(
                        ARROW_TEX,
                        v19 - v11 / 2.0F,
                        v20 - v11 / 2.0F,
                        v11,
                        v11,
                        0.0F,
                        0.0F,
                        1.0F,
                        1.0F,
                        new int[]{v16, v16, v16, v16},
                        new float[]{0.0F, 0.0F, 0.0F, 0.0F},
                        1.0F,
                        v17
                     );
               }
            }
         }
      }
   }

   private static boolean m454(AbstractClientPlayerEntity player) {
      if (player.getEquippedStack(EquipmentSlot.HEAD).isEmpty() && player.getEquippedStack(EquipmentSlot.CHEST).isEmpty()) {
         ItemStack result = player.getEquippedStack(EquipmentSlot.LEGS);

         if (result.isEmpty()) {
            boolean v4 = player.getEquippedStack(EquipmentSlot.FEET).isEmpty();

            if (v4) {
               return false;
            }

            
         }
      }

      return true;
   }

   
}
