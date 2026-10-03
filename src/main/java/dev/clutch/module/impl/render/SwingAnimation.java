package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.animation.ap;
import dev.clutch.event.impl.EventPacket;
import dev.clutch.event.impl.EventFOV;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Swing Animation",
   category = Category.RENDER,
   desc = "Hand swing animations"
)
@Environment(EnvType.CLIENT)
public class SwingAnimation extends Module {
   public ModeSetting typeSwing;
   public SliderSetting angle;
   public SliderSetting animSpeed;
   public ModeSetting easeSwin;
   public SliderSetting swingPowessss;
   public BooleanSetting auraOnly;
   public ModeSetting swingMode;
   public SliderSetting animSize;

   public static SwingAnimation get() {
      SwingAnimation result = Uq.get(SwingAnimation.class);

      return result;
   }

   public static void interactItem(Hand hand) {
      EventItemUse.player.swingHand(Hand.MAIN_HAND);

      sendSequencedPacket(id -> {
         float temp4 = EventItemUse.player.getYaw();
         float temp5 = EventItemUse.player.getPitch();

         PlayerInteractItemC2SPacket var10000x = new PlayerInteractItemC2SPacket(hand, id, temp4, temp5);
         return var10000x;
      });
   }

   public static void sendSequencedPacket(SequencedPacketCreator packetCreator) {

      EventItemUse.interactionManager.sendSequencedPacket(EventItemUse.world, packetCreator);
   }

   @EventTarget
   public void onSwingDuration(EventFOV e) {
      if (this.auraCheck()) {
         Item v2 = EventItemUse.player.getStackInHand(Hand.MAIN_HAND).getItem();
         if (v2 != Items.AIR) {

            float v3 = this.animSpeed.getValue();
            e.setAnimation(v3);
            e.cancel();
         }
      }
   }

   public SwingAnimation() {
      String temp4 = "Animation mode";
      String[] temp5 = new String[7];
      temp5[0] = "First";
      temp5[1] = "Second";
      temp5[2] = "Third";
      temp5[3] = "Fourth";
      temp5[4] = "Fifth";
      temp5[5] = "Sixth";
      temp5[6] = "Translate";
      this.swingMode = new ModeSetting(this, temp4, temp5);
      this.typeSwing = new ModeSetting(this, "Type", "First", "Second").setVisible(() -> {

         return this.swingMode.is("Third");
      });
      this.swingPowessss = new SliderSetting(this, "Angle", 90.0F, -180.0F, 180.0F, 1.0F).setVisible(() -> {

         return this.swingMode.is("Third");
      });
      this.angle = new SliderSetting(this, "Tilt angle", 40.0F, 0.0F, 70.0F, 1.0F)
         .setVisible(() -> this.swingMode.is("Translate"));
      this.easeSwin = new ModeSetting(this, "Interpolation mode", "First", "Second", "Third");
      this.auraOnly = new BooleanSetting(this, "Only with aura", false);
      this.animSpeed = new SliderSetting(this, "Animation speed", 1.0F, 0.1F, 4.0F, 0.1F);
      this.animSize = new SliderSetting(this, "Animation strength", 6.0F, 0.1F, 10.0F, 0.1F);
   }

   public boolean auraCheck() {

      if (!this.auraOnly.getValue()) {
         return true;
      } else {
         AttackAura v1 = AttackAura.get();
         return v1 != null && v1.isEnabled() && AttackAura.target != null;
      }
   }

   @EventTarget
   public void onEvent(EventPacket event) {
      if (this.isEnabled()) {
         if (this.auraCheck()) {
            boolean v2 = event.getArm() == Arm.RIGHT;
            ModeSetting v3 = this.swingMode;
            if (event.getArm() == EventItemUse.player.getMainArm()) {
               ItemStack v4 = EventItemUse.player.getStackInHand(event.getHand());
               MatrixStack v5 = event.getMatrices();
               float v6 = event.getSwingProgress();
               int v7 = v2 ? 1 : -1;
               float v8;
               if (this.easeSwin.is("First")) {
                  v8 = (float)ap.SINE_OUT.ease((double)v6);
               } else if (this.easeSwin.is("Third")) {
                  v8 = v6;
               } else {
                  v8 = (float)ap.BACK_OUT.ease((double)v6);
               }

               float v10 = MathHelper.sin((double)(v8 * v8 * (float) Math.PI));
               float v11 = MathHelper.sin((double)(MathHelper.sqrt(v8) * (float) Math.PI));
               float v12 = v10 * v11;
               if (this.easeSwin.is("Third")) {
                  v12 = (float)Math.sin((double)v6 * (Math.PI / 2) * 2.0);
               }

               float v13 = this.animSize.getValue();
               Arm v14 = event.getArm();
               String v15 = v3.getValue();
               int v16 = 0;
               switch (v15.hashCode()) {
                  case -1238167250:
                     if (v15.equals("Translate")) {
                        v16 = 6;
                     }
                     break;
                  case 806875501:
                     if (v15.equals("Second")) {
                        v16 = 1;
                     }
                     break;
                  case 1008256768:
                     if (v15.equals("Fifth")) {
                        v16 = 4;
                     }
                     break;
                  case 1167095222:
                     if (v15.equals("First")) {
                        v16 = 0;
                     }
                     break;
                  case 1262828492:
                     if (v15.equals("Third")) {
                        v16 = 2;
                     }
                     break;
                  case 1380603331:
                     if (v15.equals("Fourth")) {
                        v16 = 3;
                     }
                     break;
                  case 1424802345:
                     if (v15.equals("Sixth")) {
                        v16 = 5;
                     }
               }

               switch (v16) {
                  case 0:
                     v5.translate((float)v7 * 0.56F, -0.52F, -0.72F);

                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(v12 * -180.0F * v13 / 10.0F));
                     v5.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(v12 * (v2 ? -60.0F * v13 / 10.0F : 60.0F * v13 / 10.0F)));
                     v5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(v12 * (v2 ? -60.0F * v13 / 10.0F : 60.0F * v13 / 10.0F)));
                     break;
                  case 1:
                     v5.translate((float)v7 * 0.56F, -0.42F, -0.72F);
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(v12 * -(24.0F * v13)));
                     v5.translate(0.0, -0.1, 0.0);
                     break;
                  case 2:
                     v5.translate((double)((float)v7 * 0.7F), -0.35F, -0.9);
                     v5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)(v7 * (60))));
                     v5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)(v7 * (-60))));
                     v5.multiply(
                        RotationAxis.POSITIVE_X
                           .rotationDegrees(-this.swingPowessss.getValue() - (this.typeSwing.is("First") ? v13 * 24.0F * v12 : -(v13 * 24.0F) * v12))
                     );
                     break;
                  case 3:
                     v5.translate(
                        (double)v7 * (0.2F - 0.1 * (double)v12 * (double)(0.25F * v13)), 0.0, -0.2F - 0.2 * (double)v12 * (double)(0.25F * v13)
                     );
                     this.m875(v5, v14, 0.0F);
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F - 4.0F * v12 * 0.35F * v13));
                     float v23 = (float)v7;

                     v5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(v23 * (-60.0F + 0.6F * v13 * v12)));
                     v5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)v7 * (110.0F + 40.0F * v12 * 0.2F * v13)));
                     break;
                  case 4:
                     v5.translate((float)v7 * 0.56F, -0.42F, -0.72F);
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(0.0F + v8 * 360.0F));
                     v5.translate(0.0, -0.1, 0.0);
                     break;
                  case 5:
                     v5.translate((double)((float)v7 * 0.7F), -0.35F, -0.9);
                     v5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)(v7 * (65))));
                     v5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)(v7 * (-10))));
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - v13 * 24.0F * v12));
                     break;
                  case 6:
                     v5.translate((float)v7 * 0.6F, 0.0F, -0.8F);
                     v5.translate((float)v7 * 0.56F, -1.0F, -0.82F);
                     v5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)v7 * 90.0F));
                     float temp2 = (float)v7;

                     v5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(temp2 * -60.0F));
                     float v17 = MathHelper.clamp(v6, 0.0F, 1.0F);
                     float v18 = v13 / 6.0F * 70.0F;
                     float v19 = -this.angle.getValue() - 40.0F * MathHelper.sin((double)(v17 * (float) Math.PI)) * v18 / 50.0F;
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(v19));
                     v5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-20.0F));
                     v5.translate((float)v7 * -0.5F, 0.08F, 0.0F);
               }

               event.cancel();
            }
         }
      }
   }

   public void onEatAnimsHands(MatrixStack matrices, float tickDelta, Arm arm, ItemStack stack, PlayerEntity player) {
      float v6 = (float)player.getItemUseTimeLeft() - tickDelta + 1.0F;
      float v7 = v6 / (float)stack.getMaxUseTime(player);
      if (v7 < 0.8F) {
         float v8 = MathHelper.abs(MathHelper.cos((double)(v6 / 5.0F * (float) Math.PI)) * 0.015F);
         matrices.translate(0.0F, v8, 0.0F);
      }

      float v13 = 1.0F - (float)Math.pow((double)v7, 27.0);
      int v9 = arm == Arm.RIGHT ? 1 : -1;
      float temp1 = v13 * 0.6F;

      matrices.translate(temp1 * (float)v9, v13 * -0.5F, v13 * 0.0F);
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)v9 * v13 * 90.0F));
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(v13 * 10.0F));
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)v9 * v13 * 30.0F));
   }

   private void m875(MatrixStack matrices, Arm arm, float equipProgress) {
      int v4 = arm == Arm.RIGHT ? 1 : -1;
      matrices.translate((float)v4 * 0.56F, -0.52F + equipProgress * -0.6F, -0.72F);
   }

   
}
