package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
@ModuleAnnotation(
   name = "Glass Farmer",
   desc = "Legit glass farm: aims first, then places/breaks the center with a delay",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class GlassFarmer extends Module {
   private final long f965;
   private int f961;
   private BlockPos f964;
   private int f967;
   private int f960;
   private long f962;
   private BlockPos f957 = null;
   private boolean f963;
   private int f959;
   private GlassFarmer.jm f958 = GlassFarmer.jm.BUILDING;
   private final int f966;
   private static MinecraftClient EventItemUse() {
      return MinecraftClient.getInstance();
   }

   private void m1243() {
      int v1 = this.m1247(Items.SAND);
      if (v1 == -1) {
         this.f960--;
         this.f958 = GlassFarmer.jm.DIGGING;
      } else {

         BlockPos v2 = this.f957.add(this.f959, this.f960, this.f961);
         if (EventItemUse().world.getBlockState(v2).getBlock() == Blocks.SAND) {
            this.m1246();
            this.m1245();
         } else {
            if (this.f959 == 0 && this.f961 == 0 && EventItemUse().player.getBlockPos().getY() <= v2.getY()) {
               if (EventItemUse().player.isOnGround()) {
                  EventItemUse().options.jumpKey.setPressed(true);
                  return;
               }

               EventItemUse().options.jumpKey.setPressed(false);
            }

            EventItemUse().player.getInventory().setSelectedSlot(v1);
            this.m1249(v2);
            if (this.f963 && v2.equals(this.f964)) {
               if (System.currentTimeMillis() - this.f962 >= -4138955517859563026L + 4138955517859563061L) {
                  new BlockHitResult(
                     new Vec3d((double)v2.getX() + 0.5, (double)v2.getY() + 0.5, (double)v2.getZ() + 0.5),
                     Direction.UP,
                     v2,
                     false
                  );
                  EventItemUse().options.useKey.setPressed(true);
                  this.f967 = 0;
                  this.m1246();
                  this.m1245();
               }
            } else {
               this.f962 = System.currentTimeMillis();
               this.f963 = true;
               this.f964 = v2;
            }
         }
      }
   }

   public GlassFarmer() {
      this.f959 = -1;
      this.f960 = 0;
      this.f961 = -1;
      this.f962 = 0L;
      this.f963 = false;
      this.f964 = null;
      this.f965 = -5807240798992629179L + 5807240798992629214L;
      this.f966 = 3;
      this.f967 = 0;
   }

   private void m1246() {

      this.f959++;
      if (this.f959 > 1) {
         this.f959 = -1;
         this.f961++;
         if (this.f961 > 1) {
            this.f961 = -1;

            this.f960++;
         }
      }
   }

   @Override
   public void onEnable() {
      if (EventItemUse().player == null) {
         this.toggle();
      } else {
         this.f957 = EventItemUse().player.getBlockPos();
         this.f958 = GlassFarmer.jm.BUILDING;
         this.f959 = -1;
         this.f960 = 0;

         this.f961 = -1;
         this.f967 = 0;
         this.f962 = 0L;

         this.f963 = false;
         this.f964 = null;
      }
   }

   private void m1245() {
      this.f963 = false;
      this.f962 = 0L;
   }

   private int m1248() {
      int v1 = 0;

      while (true) {

         if (v1 >= 9) {
            return -1;
         }

         String v2 = EventItemUse().player.getInventory().getStack(v1).getItem().getTranslationKey();
         if (v2.contains("shovel")) {
            return v1;
         }

         v1++;
         
      }
   }

   @Override
   public void onDisable() {
      this.f957 = null;

      EventItemUse().options.attackKey.setPressed(false);
      EventItemUse().options.useKey.setPressed(false);
      EventItemUse().options.jumpKey.setPressed(false);
      this.f964 = null;
   }

   private void m1244() {
      int v1 = this.m1248();
      if (v1 == -1) {
         this.toggle();
      } else {
         BlockPos v2 = this.f957.add(0, this.f960, 0);
         if (EventItemUse().world.getBlockState(v2).getBlock() == Blocks.SAND) {
            EventItemUse().player.getInventory().setSelectedSlot(v1);
            this.m1249(v2);
            if (this.f963) {

               if (v2.equals(this.f964)) {
                  if (System.currentTimeMillis() - this.f962 < -2071331663817401580L + 2071331663817401615L) {
                     return;
                  }

                  if (EventItemUse().interactionManager.updateBlockBreakingProgress(v2, Direction.UP)) {
                     if (!EventItemUse().options.attackKey.isPressed()) {
                        EventItemUse().options.attackKey.setPressed(true);
                     }

                     this.m1245();
                  }

                  return;
               }
            }

            this.f962 = System.currentTimeMillis();
            this.f963 = true;

            this.f964 = v2;
            return;
         } else {

            this.f960--;
            this.m1245();
            if (this.f960 < 0) {
               this.toggle();
            }
         }
      }
   }

   private int m1247(Item item) {
      int v2 = 0;

      while (true) {

         if (v2 >= 9) {
            return -1;
         }

         if (EventItemUse().player.getInventory().getStack(v2).getItem() == item) {
            return v2;
         }

         v2++;
      }
   }

   private void m1249(BlockPos pos) {
      double v2 = (double)pos.getX() + 0.5 - EventItemUse().player.getX();
      double v4 = (double)pos.getY() + 0.5 - (EventItemUse().player.getY() + (double)EventItemUse().player.getStandingEyeHeight());
      double v6 = (double)pos.getZ() + 0.5 - EventItemUse().player.getZ();
      double result = v2 * v2 + v6 * v6;
      double v8 = Math.sqrt(result);
      float v10 = (float)(Math.toDegrees(Math.atan2(v6, v2)) - 90.0);
      float v11 = (float)(-Math.toDegrees(Math.atan2(v4, v8)));
      Rotation v15 = new Rotation(v10, v11);
      RotationMode.update(v15, 140.0F, 140.0F, 6, 1);
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse().player != null && EventItemUse().interactionManager != null && EventItemUse().world != null) {
         if (this.f958 == GlassFarmer.jm.BUILDING) {
            EventItemUse().options.attackKey.setPressed(false);

            if (this.f967 < 3) {
               this.f967++;
               return;
            }

            this.m1243();
         } else if (this.f958 == GlassFarmer.jm.DIGGING) {
            EventItemUse().options.useKey.setPressed(false);

            EventItemUse().options.jumpKey.setPressed(false);

            this.m1244();
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum jm {
      BUILDING,
      DIGGING;
   }
}
