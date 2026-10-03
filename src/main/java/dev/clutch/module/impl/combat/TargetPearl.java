package dev.clutch.module.impl.combat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.lwjgl.glfw.GLFW;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.utils.misc.Zq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.module.impl.render.SwingAnimation;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.MathUtil;
import dev.clutch.utils.BlockUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Target Pearl",
   desc = "Automatically throws a pearl after the enemy pearl",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class TargetPearl extends Module {
   private final SliderSetting f316;
   private final ModeSetting f311 = new ModeSetting(this, "Mode", "Always", "By bind");
   private final BooleanSetting f322;
   private final SettingVisibility f313;
   private final SliderSetting cooldown;
   private String f339;
   private long f331;
   private final BooleanSetting f321;
   private final BooleanSetting f317;
   private int f323;
   private Vec3d f333;
   private final SliderSetting f314;
   private int f326;
   private final BooleanSetting f319;
   private final BooleanSetting f318;
   private final ModeSetting f312 = new ModeSetting(this, "Targets", "All", "Aura target");
   private final BlockUtil f324;
   private int f336;
   private int f327;
   private long f334;
   private boolean f332;
   private int f335;
   private final SliderSetting f315;
   private final BooleanSetting f320;
   private boolean f328;
   private int f325;
   private final Set<Integer> f329;
   private long f330;
   private String f337;
   private String f338;

   private void m414(boolean state) {
      if (EventItemUse.options != null && EventItemUse.getWindow() != null) {
         KeyBinding[] result = new KeyBinding[6];
         result[0] = EventItemUse.options.forwardKey;
         result[1] = EventItemUse.options.backKey;
         result[2] = EventItemUse.options.leftKey;
         result[3] = EventItemUse.options.rightKey;
         result[4] = EventItemUse.options.jumpKey;

         result[5] = EventItemUse.options.sprintKey;
         KeyBinding[] v2 = result;
         KeyBinding[] v3 = v2;
         int v4 = v2.length;

         for (int v5 = 0; v5 < v4; v5++) {
            KeyBinding v6 = v3[v5];
            boolean v7 = state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v6.getDefaultKey().getCode());
            v6.setPressed(v7);
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.interactionManager != null) {
         if (EventItemUse.currentScreen != null) {
            if (this.f323 != 0) {
               this.m402();
            }
         } else if (this.f323 != 0) {
            this.m399();
         } else if (!this.m398()) {
            this.f339 = "waiting for bind";
         } else if ((float)(System.currentTimeMillis() - this.f330) < this.cooldown.getValue()) {
            this.f339 = "cooldown";
         } else if (EventItemUse.player.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())) {
            this.f339 = "pearl cooldown";
         } else {
            this.m403();
            this.m405();
            this.m404();
            boolean v2 = this.f321.getValue() && !this.f332;
            if (!v2) {

               for (Entity v4 : EventItemUse.world.getEntities()) {
                  if (v4 instanceof EnderPearlEntity v5 && EventItemUse.player.equals(v5.getOwner())) {
                     this.f330 = System.currentTimeMillis();
                     this.f339 = "own pearl flying";
                     return;
                  }
               }
            }

            LivingEntity v22 = AttackAura.target;
            this.f335 = 0;
            ArrayList<EnderPearlEntity> v23 = new ArrayList<>();

            for (Entity v6 : EventItemUse.world.getEntities()) {
               if (v6 instanceof EnderPearlEntity) {
                  EnderPearlEntity v7 = (EnderPearlEntity)v6;
                  this.f335++;
                  if (!this.f329.contains(v7.getId())
                     && !(v7.getVelocity().lengthSquared() < 1.0E-4)
                     && !(v7.squaredDistanceTo(EventItemUse.player) > (double)(this.f316.getValue() * this.f316.getValue()))) {
                     Entity v8 = v7.getOwner();
                     if (EventItemUse.player.equals(v8)) {
                        if (!v2) {
                           continue;
                        }
                     } else {
                        if (this.f318.getValue() && v8 instanceof PlayerEntity) {
                           PlayerEntity v9 = (PlayerEntity)v8;
                           if (Client.get().friendManager().isFriend(v9.getName().getString())) {
                              continue;
                           }
                        }

                        if (this.f312.is("Aura target") && !v2 && (v22 == null || v8 == null || !v8.equals(v22))) {
                           continue;
                        }
                     }

                     v23.add(v7);
                  }
               }
            }

            this.f336 = v23.size();
            if (v23.isEmpty()) {
               this.f339 = this.f335 == 0
                  ? "no pearls in the world"
                  : "no candidates (filters)";
               this.f337 = "-";
               this.f338 = "-";
            } else {
               EnderPearlEntity v25 = null;
               Vec3d v26 = null;
               double v27 = Double.MAX_VALUE;
               float v28 = Rotation.cameraYaw();
               float v10 = Rotation.cameraPitch();

               for (EnderPearlEntity v12 : v23) {
                  Vec3d v13 = this.m408(v12.getEntityPos(), v12.getVelocity(), v12);
                  if (v13 == null) {
                     this.f329.add(v12.getId());
                  } else if (!(EventItemUse.player.getEntityPos().distanceTo(v13) <= (double)this.f314.getValue().floatValue())
                     && !(EventItemUse.player.getEntityPos().distanceTo(v13) > 90.0)) {
                     float v14 = this.m412(EventItemUse.player.getEyePos(), v13);
                     float v33 = this.m413(EventItemUse.player.getEyePos(), v13);

                     float v15 = v33;
                     double v16 = Math.hypot((double)MathHelper.wrapDegrees(v14 - v28), (double)(v15 - v10));
                     if (v16 < v27) {
                        v27 = v16;
                        v25 = v12;
                        v26 = v13;
                     }
                  }
               }

               if (v25 != null && v26 != null) {
                  int v18 = (int)EventItemUse.player.getEntityPos().distanceTo(v26);
                  this.f337 = v18 + "m";
                  int v29 = MathUtil.getItemIndex(Items.ENDER_PEARL);
                  if (v29 == -1) {
                     this.f339 = "NO PEARLS!";
                     this.m411("TargetPearl: no pearls in inventory!");
                  } else if (v29 >= 9 && EventItemUse.player.isSprinting()) {
                     this.f339 = "waiting for sprint to end";
                  } else {
                     Vec3d v30 = EventItemUse.player.getEyePos().add(EventItemUse.player.getVelocity());
                     float v31 = this.m412(v30, v26);
                     Float v32 = this.m406(v30, v31, v26);
                     if (v32 == null) {
                        this.f339 = "no solution (can't reach)";
                        this.f338 = "no";
                     } else {
                        this.f338 = "ok";
                        this.f339 = "throwing!";
                        this.f333 = v26;
                        this.f334 = System.currentTimeMillis();
                        RotationMode.update(new Rotation(v31, v32), 500.0F, 500.0F, 5, 100);
                        if (this.f317.getValue()) {
                           this.m414(false);
                        }

                        AttackAura.stoptick = 3;
                        this.f326 = EventItemUse.player.getInventory().getSelectedSlot();
                        this.f325 = v29;
                        this.f327 = v25.getId();
                        this.f329.add(this.f327);
                        if (this.f325 < 9) {
                           EventItemUse.player.getInventory().setSelectedSlot(this.f325);
                           EventItemUse.interactionManager.syncSelectedSlot();
                        } else {
                           EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, this.f325, this.f326, SlotActionType.SWAP, EventItemUse.player);
                        }

                        this.f328 = true;
                        this.f330 = System.currentTimeMillis();
                        this.f324.reset();
                        this.f323 = 1;
                        String v19 = this.f337;
                        this.m410("TargetPearl: chasing pearl (" + v19 + ")");
                     }
                  }
               } else {
                  this.f339 = "landing close/far";
                  this.f337 = "-";
                  this.f338 = "-";
               }
            }
         }
      }
   }

   private float m412(Vec3d from, Vec3d To) {

      double result = -(To.x - from.x);
      double temp1 = To.z - from.z;

      return (float)Math.toDegrees(Math.atan2(result, temp1));
   }

   public TargetPearl() {
      this.f313 = new SettingVisibility(this, "Throw key").setVisible(() -> {

         return this.f311.is("By bind");
      });
      this.f314 = new SliderSetting(this, "Trigger distance", 6.0F, 3.0F, 15.0F, 0.5F);
      this.f315 = new SliderSetting(this, "Hit tolerance", 3.0F, 1.0F, 6.0F, 0.5F);
      this.cooldown = new SliderSetting(this, "Delay", 1000.0F, 200.0F, 3000.0F, 100.0F);
      this.f316 = new SliderSetting(this, "Track radius", 64.0F, 10.0F, 128.0F, 1.0F);
      this.f317 = new BooleanSetting(this, "Stop moving when throwing", true);
      this.f318 = new BooleanSetting(this, "Ignore friends", true);
      this.f319 = new BooleanSetting(this, "Point marker", true);
      this.f320 = new BooleanSetting(this, "Notifications", true);
      this.f321 = new BooleanSetting(this, "Test: chase own", false);
      this.f322 = new BooleanSetting(this, "Debug status", true);
      this.f323 = 0;
      this.f324 = new BlockUtil();
      this.f325 = -1;
      this.f326 = -1;
      this.f327 = -1;
      this.f328 = false;
      this.f329 = new HashSet<>();
      this.f330 = 0L;
      this.f331 = 0L;
      this.f332 = false;
      this.f333 = null;
      this.f334 = 0L;
      this.f335 = 0;
      this.f336 = 0;
      this.f337 = "-";
      this.f338 = "-";
      this.f339 = "start";
   }

   private void m402() {
      this.m401();
      this.m414(true);

      this.f323 = 0;
      this.f325 = -1;
      this.f327 = -1;
   }

   private void m399() {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.interactionManager != null) {
         if (this.f317.getValue()) {
            this.m414(false);
         }

         AttackAura.stoptick = 3;
         if (this.f324.hasTimePassed(9005789513118549144L + -9005789513118549094L)) {
            this.f324.reset();
            if (this.f323 == 1) {
               EnderPearlEntity v1 = this.m400(this.f327);
               if (v1 == null) {
                  this.f339 = "pearl lost";
                  this.m402();
                  return;
               }

               Vec3d v2 = this.m408(v1.getEntityPos(), v1.getVelocity(), v1);
               if (v2 == null) {
                  this.f339 = "landing lost";
                  this.m402();
                  return;
               }

               Vec3d v3 = EventItemUse.player.getEyePos().add(EventItemUse.player.getVelocity());
               float v4 = this.m412(v3, v2);
               Float v5 = this.m406(v3, v4, v2);
               if (v5 == null) {
                  this.f339 = "solution expired";

                  this.m402();
                  return;
               }

               this.f333 = v2;
               this.f334 = System.currentTimeMillis();
               RotationMode.update(new Rotation(v4, v5), 500.0F, 500.0F, 5, 100);
               SwingAnimation.interactItem(Hand.MAIN_HAND);
               if (EventItemUse.player.equals(v1.getOwner())) {
                  this.f332 = true;
               }

               this.f339 = "throw!";
               this.f323 = 2;
            } else if (this.f323 == 2) {
               this.m401();
               this.m414(true);
               this.f323 = 0;
               this.f339 = "done";
            }
         }
      } else {
         this.m402();
      }
   }

   private boolean m398() {
      if (!this.f311.is("By bind")) {
         return true;
      } else {
         int v1 = this.f313.get();
         if (v1 == -1) {
            return false;
         } else {
            if (v1 >= 0) {
               int temp1 = 7;

               if (v1 <= temp1) {
                  return GLFW.glfwGetMouseButton(EventItemUse.getWindow().getHandle(), v1) == 1;
               }
            }

            return InputUtil.isKeyPressed(EventItemUse.getWindow(), v1);
         }
      }
   }

   private Vec3d m408(Vec3d pos, Vec3d motion, Entity ignore) {
      Vec3d v4 = motion;
      Vec3d v5 = pos;
      int result = EventItemUse.world.getBottomY();

      int v6 = result;

      for (int v7 = 0; v7 < 200; v7++) {
         Vec3d v8 = v5;
         v5 = v5.add(v4);
         v4 = this.m409(v8, v4);
         BlockHitResult v9 = EventItemUse.world.raycast(new RaycastContext(v8, v5, ShapeType.COLLIDER, FluidHandling.NONE, ignore));
         if (v9.getType() != Type.MISS) {
            return v9.getPos();
         }

         if (v5.y < (double)(v6 - (16))) {
            return null;
         }
      }

      return null;
   }

   private Float m406(Vec3d eye, float yaw, Vec3d landing) {
      ArrayList<Float> v4 = new ArrayList<>();
      int v5 = -89;

      for (; v5 <= 89; v5 += 3) {
         Vec3d v6 = this.m407(eye, yaw, (float)v5);
         if (v6 != null && v6.distanceTo(landing) <= (double)this.f315.getValue().floatValue()) {
            v4.add((float)v5);
         }
      }

      if (v4.isEmpty()) {
         return null;
      } else {
         ArrayList<Float> v13 = new ArrayList<>();

         for (float v7 : v4) {
            for (float v8 = v7 - 2.0F; v8 <= v7 + 2.0F; v8++) {
               if (!(v8 < -89.0F) && !(v8 > 89.0F)) {
                  Vec3d v9 = this.m407(eye, yaw, v8);
                  if (v9 != null) {
                     double v18;
                     int v16 = (v18 = v9.distanceTo(landing) - (double)this.f315.getValue().floatValue()) == 0.0 ? 0 : (v18 < 0.0 ? -1 : 1);

                     if (v16 <= 0) {
                        v13.add(v8);
                     }
                  }
               }
            }
         }

         if (v13.isEmpty()) {
            return v4.stream().max(Comparator.naturalOrder()).orElse(null);
         } else {
            float v15 = EventItemUse.player.getPitch();
            Comparator<Float> v17 = Comparator.comparingDouble(p -> {

               return (double)Math.abs(MathHelper.wrapDegrees(p - v15));
            });

            v13.sort(v17.thenComparing(Comparator.reverseOrder()));
            return (Float)v13.get(0);
         }
      }
   }

   private void m410(String msg) {
      if (this.f320.getValue()) {

         if (EventItemUse.player != null) {

            EventItemUse.player.sendMessage(Text.literal(msg), true);
            return;
         }
      }
   }

   private void m404() {
      if (this.f330 != 0L) {
         if (System.currentTimeMillis() - this.f330 <= 6748463357904010742L + -6748463357904009942L) {
            for (Entity v2 : EventItemUse.world.getEntities()) {
               if (v2 instanceof EnderPearlEntity) {
                  EnderPearlEntity v3 = (EnderPearlEntity)v2;
                  if (v3.age <= 2 && !(v3.squaredDistanceTo(EventItemUse.player) > 16.0)) {
                     this.f329.add(v3.getId());
                     if (v3.getOwner() == null) {
                        try {
                           v3.setOwner(EventItemUse.player);
                        } catch (Exception v6) {
                        }
                     }
                  }
               }
            }

            return;
         }

         
      }
   }

   private Vec3d m409(Vec3d at, Vec3d motion) {
      boolean v3 = EventItemUse.world.getFluidState(BlockPos.ofFloored(at)).isIn(FluidTags.WATER);
      double v4 = v3 ? 0.8 : 0.99;
      return motion.multiply(v4).add(0.0, -0.03, 0.0);
   }

   private void m411(String msg) {
      Boolean result = this.f320.getValue();

      if (result && EventItemUse.player != null) {
         long v2 = System.currentTimeMillis();

         if (v2 - this.f331 >= 542007770507743L + -542007770504743L) {
            this.f331 = v2;

            EventItemUse.player.sendMessage(Text.literal(msg), true);
         }
      }
   }

   private void m403() {
      Iterator v1 = EventItemUse.world.getEntities().iterator();

      while (true) {
         boolean result = v1.hasNext();

         if (!result) {
            return;
         }

         Entity v2 = (Entity)v1.next();
         if (v2 instanceof EnderPearlEntity v3 && v3.getOwner() == null && v3.age <= 8) {
            PlayerEntity v4 = null;
            double v5 = 9.0;
            Iterator v15 = EventItemUse.world.getPlayers().iterator();

            Iterator v7 = v15;

            while (v7.hasNext()) {
               PlayerEntity v8 = (PlayerEntity)v7.next();
               double v9 = v8.squaredDistanceTo(v3);
               if (v9 < v5) {
                  v5 = v9;
                  v4 = v8;
               }
            }

            if (v4 != null) {
               try {
                  v3.setOwner(v4);
               } catch (Exception v14) {
               }
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      this.m402();

      this.f329.clear();
      this.f333 = null;
      super.onDisable();
   }

   private void m401() {
      if (this.f328 && EventItemUse.player != null && EventItemUse.interactionManager != null) {
         try {
            if (this.f325 < 9) {
               EventItemUse.player.getInventory().setSelectedSlot(this.f326);
               EventItemUse.interactionManager.syncSelectedSlot();
            } else {

               EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, this.f325, this.f326, SlotActionType.SWAP, EventItemUse.player);
               if (EventItemUse.player.networkHandler != null) {
                  EventItemUse.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId));
               }

               EventItemUse.player.closeHandledScreen();
            }
         } catch (Exception v3) {
         }

         this.f328 = false;
      }
   }

   private float m413(Vec3d from, Vec3d To) {

      Vec3d v3 = To.subtract(from);
      return (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v3.y, Math.hypot(v3.x, v3.z))), -90.0, 90.0);
   }

   @Override
   protected void onEnable() {
      this.m402();
      this.f329.clear();
      this.f332 = false;
      this.f330 = 0L;
      this.f339 = "start";

      super.onEnable();
   }

   @EventTarget
   public void onDisplay(EventReceivePacket e) {
      if (EventItemUse.player != null) {
         if (this.f322.getValue()) {
            DrawContext v2 = e.getDrawContext();
            String v8 = this.f339;
            int v3 = 8; // NOTE: original debug-text y var v3 was undefined in src
            v2.drawText(EventItemUse.textRenderer, "TP: " + v8, 8, v3, -1, true);
            int v9 = this.f336;
            int v10 = this.f335;
            v2.drawText(
               EventItemUse.textRenderer, "pearls: " + v10 + " candidate: " + v9, 8, v3 + 10, -5592406, true
            );
            String v11 = this.f338;
            String v12 = this.f337;
            v2.drawText(
               EventItemUse.textRenderer, "point: " + v12 + " pitch: " + v11, 8, v3 + 20, -5592406, true
            );
         }

         if (this.f319.getValue() && this.f333 != null) {
            if (System.currentTimeMillis() - this.f334 > 8550212680032270784L + -8550212680032267784L) {
               this.f333 = null;
            } else {
               Vec3d v15 = Zq.worldSpaceToScreenSpace(this.f333.add(0.0, 0.25, 0.0));
               if (!(v15.z <= 0.0) && !(v15.z >= 1.0)) {
                  double result = EventItemUse.player.getEntityPos().distanceTo(this.f333);

                  int v13 = (int)result;
                  String v16 = "TP " + v13 + "m";
                  float v4 = 7.0F;
                  float v5 = Hu.sf_regular.getWidth(v16, v4) + 8.0F;
                  float v6 = (float)v15.x - v5 / 2.0F;
                  float v7 = (float)v15.y;
                  vs.ys.rect(
                     v6,
                     v7,
                     v5,
                     v4 + 5.0F,
                     Up.getColor(11, 11, 11, 140),
                     3.0F
                  );
                  Hu.sf_regular.draw(v16, v6 + 4.0F, v7 + 2.5F, v4, Up.getColor(255));
               }
            }
         }
      }
   }

   private EnderPearlEntity m400(int id) {
      for (Entity v3 : EventItemUse.world.getEntities()) {

         if (v3 instanceof EnderPearlEntity v4 && v4.getId() == id) {
            return v4;
         }
      }

      return null;
   }

   private void m405() {
      if (this.f329.isEmpty()) {
         
      } else {
         HashSet v1 = new HashSet();

         for (Object result : EventItemUse.world.getEntities()) {

            Entity v3 = (Entity)result;
            if (v3 instanceof EnderPearlEntity) {
               v1.add(v3.getId());
            }
         }

         this.f329.retainAll(v1);
      }
   }

   private Vec3d m407(Vec3d eye, float yaw, float pitch) {
      double v4 = Math.toRadians((double)yaw);
      double v6 = Math.toRadians((double)pitch);
      double v8 = (double)(-MathHelper.sin((double)((float)v4)) * MathHelper.cos((double)((float)v6)));
      double v10 = (double)(-MathHelper.sin((double)((float)v6)));
      double v12 = (double)(MathHelper.cos((double)((float)v4)) * MathHelper.cos((double)((float)v6)));
      Vec3d result = new Vec3d(v8, v10, v12);

      Vec3d v14 = result.normalize();
      Vec3d v15 = v14.multiply(1.5);
      Vec3d v16 = EventItemUse.player.getVelocity();
      v15 = v15.add(v16.x, EventItemUse.player.isOnGround() ? 0.0 : v16.y, v16.z);
      Vec3d v17 = eye.add(v14.multiply(0.2));
      return this.m408(v17, v15, EventItemUse.player);
   }

   
}
