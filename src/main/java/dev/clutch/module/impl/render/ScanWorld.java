package dev.clutch.module.impl.render;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.shader.ku;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Scan World",
   category = Category.RENDER,
   desc = "World scanning wave"
)
@Environment(EnvType.CLIENT)
public class ScanWorld extends Module {
   public Tf tintColor;
   public BooleanSetting periodic;
   private long f759;
   public SliderSetting interval;
   public SliderSetting duration;
   public ModeSetting typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
   private long f757;
   private static final byte DEATH_STATUS = 3;
   private int f758;
   public SliderSetting width;
   public BooleanSetting onTotem;
   private static final byte TOTEM_STATUS = 35;
   public SliderSetting maxRadius;
   public BooleanSetting onKill;
   private static final long KILL_WINDOW_MS = 6500L;

   @EventTarget
   public void onAttack(Event e) {
      if (e.getTarget() instanceof LivingEntity v2 && v2 != EventItemUse.player) {
         this.f758 = v2.getId();

         this.f759 = System.currentTimeMillis();
         return;
      }
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         int v2 = this.getColor();
         int v3 = v2 >> 16 & 255;
         int v4 = v2 >> 8 & 255;
         int v5 = v2 & 255;
         ku v6 = ku.getInstance();
         v6.setDuration(this.duration.getValue());

         v6.setWidth(this.width.getValue());
         v6.setMaxRadius(this.maxRadius.getValue());
         v6.setOuterColor(new Color(v3, v4, v5, 90));
         v6.setMidColor(new Color(v3, v4, v5, 90));
         v6.setInnerColor(new Color(v3, v4, v5, 180));
         v6.setScanlineColor(new Color(v3, v4, v5, 90));
         Matrix4f temp1 = e.getMatrixStack().peek().getPositionMatrix();
         GameRenderer v9 = EventItemUse.gameRenderer;
         Object temp3 = EventItemUse.options.getFov().getValue();

         v6.render(temp1, v9.getBasicProjectionMatrix(((Integer)temp3).floatValue()));
      }
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {

      this.f758 = -1;
      ku.getInstance().stopScan();
   }

   public ScanWorld() {
      this.tintColor = new Tf(this, "Color", -11477761).setVisible(() -> {
         boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.periodic = new BooleanSetting(this, "Periodically", true);
      this.interval = new SliderSetting(this, "Interval", 3.0F, 1.0F, 15.0F, 0.5F).setVisible(() -> {

         return this.periodic.getValue();
      });
      this.onTotem = new BooleanSetting(this, "On totem", true);
      this.onKill = new BooleanSetting(this, "In the event SettingVisibility a murder", true);
      this.duration = new SliderSetting(this, "Duration", 2.5F, 0.5F, 8.0F, 0.1F);
      this.width = new SliderSetting(this, "Width", 10.0F, 1.0F, 32.0F, 1.0F);
      this.maxRadius = new SliderSetting(this, "Radius", 80.0F, 10.0F, 256.0F, 2.0F);
      this.f758 = -1;
   }

   @Override
   protected void onEnable() {
      this.f758 = -1;

      if (EventItemUse.player != null) {
         this.f757 = System.currentTimeMillis();
         ku.getInstance().startScan(EventItemUse.player.getEntityPos());
      }
   }

   public int getColor() {
      if (this.typeColor.is("Theme")) {
         int result = Up.getClientColor1(1);

         return result;
      } else {
         return this.tintColor.getValue();
      }
   }

   @EventTarget
   public void onPacket(EventStep e) {
      if (e.getPacket() instanceof EntityStatusS2CPacket v2) {
         if (EventItemUse.world != null) {
            if (v2.getStatus() == 35 && this.onTotem.getValue()) {
               Entity v8 = v2.getEntity(EventItemUse.world);
               if (v8 == null) {
                  return;
               }

               ku.getInstance().startScan(v8.getEntityPos());
            } else if (v2.getStatus() == 3 && this.onKill.getValue()) {
               Entity v7 = v2.getEntity(EventItemUse.world);

               if (!(v7 instanceof LivingEntity v4)) {
                  return;
               }

               if (v4.getId() != this.f758) {
                  return;
               }

               long result = System.currentTimeMillis();

               if (result - this.f759 > 6243436267417933916L + -6243436267417927416L) {
                  return;
               }

               this.f758 = -1;
               ku.getInstance().startScan(v4.getEntityPos());
            }
         }
      }
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null) {
         if (EventItemUse.world != null) {
            if (!this.periodic.getValue()) {
               return;
            }

            long v2 = System.currentTimeMillis();
            long v4 = (long)(this.interval.getValue() * 1000.0F);
            if (v2 - this.f757 >= v4) {

               Vec3d v6 = EventItemUse.player.getEntityPos();
               ku.getInstance().startScan(v6);
               this.f757 = v2;
            }

            return;
         }

         
      }
   }

   @Override
   protected void onDisable() {
      ku result = ku.getInstance();

      result.stopScan();
   }

   
}
