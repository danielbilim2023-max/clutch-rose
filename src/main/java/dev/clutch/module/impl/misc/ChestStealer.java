package dev.clutch.module.impl.misc;

import java.util.HashSet;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.ItemUtil;
import dev.clutch.utils.BlockUtil;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventRenderModel;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Chest Stealer",
   desc = "Made by Akar, so it may be unstable",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class ChestStealer extends Module {
   private final BlockUtil f946;
   private long f947;
   public final BooleanSetting autoClan;
   private BlockPos f948;
   private final BlockUtil f945;
   private boolean f949;
   private dm f950;
   public final BooleanSetting closeEmpty;
   private final BlockUtil f943;
   public final BooleanSetting autoEc;
   public final ModeSetting mode = new ModeSetting(this, "Mode", "Normal", "Warden", "Danj");
   private final BlockUtil f944;
   public final BooleanSetting autoOpen;
   private final Set<BlockPos> f942;

   private void m1217() {
      switch (this.f950) {
         case WAITING_EC:
            if (EventItemUse.currentScreen instanceof GenericContainerScreen) {
               this.f950 = dm.MOVING_TO_EC;
               this.f945.reset();
               this.f947 = (long)PacketUtil.random(120.0, 150.0);
            } else if (this.f945.hasTimePassed(-5577334861500426691L + 5577334861500431691L)) {
               this.f950 = dm.IDLE;
            }
            break;
         case IDLE:
            if (!(EventItemUse.currentScreen instanceof GenericContainerScreen v1)) {
               this.f950 = dm.IDLE;
               return;
            }

            if (!this.f945.hasTimePassed(this.f947)) {
               return;
            }

            int v9 = ((GenericContainerScreenHandler)v1.getScreenHandler()).getRows();
            int v3 = v9 * (9);
            int v4 = ((GenericContainerScreenHandler)v1.getScreenHandler()).slots.size();
            boolean v5 = false;

            for (int v6 = v3; v6 < v4; v6++) {
               Slot v7 = ((GenericContainerScreenHandler)v1.getScreenHandler()).getSlot(v6);
               if (v7.hasStack() && this.isValuableItem(v7.getStack())) {
                  EventItemUse.interactionManager.clickSlot(((GenericContainerScreenHandler)v1.getScreenHandler()).syncId, v6, 0, SlotActionType.QUICK_MOVE, EventItemUse.player);

                  this.f947 = (long)PacketUtil.random(120.0, 150.0);
                  this.f945.reset();
                  v5 = true;
                  return;
               }
            }

            if (!v5) {
               this.f950 = dm.CLOSING_EC;
            }
            break;
         case MOVING_TO_EC:
            if (EventItemUse.currentScreen != null) {
               EventItemUse.player.closeHandledScreen();
            }

            this.f950 = dm.IDLE;
      }
   }

   public ChestStealer() {
      this.autoClan = new BooleanSetting(this, "AutoClanStorage", false);
      this.autoEc = new BooleanSetting(this, "Auto /EventAttack", false);
      this.closeEmpty = new BooleanSetting(this, "Close when empty", true);
      this.autoOpen = new BooleanSetting(this, "AutoOpen", true);
      this.f942 = new HashSet<>();
      this.f943 = new BlockUtil();
      this.f944 = new BlockUtil();
      this.f945 = new BlockUtil();
      this.f946 = new BlockUtil();
      this.f947 = 0L;
      this.f948 = null;
      this.f949 = false;
      this.f950 = dm.IDLE;
   }

   private float m1222(float current, float target, float maxStep) {
      float v4 = MathHelper.wrapDegrees(target - current);
      if (v4 > maxStep) {
         v4 = maxStep;
      }

      if (v4 < -maxStep) {
         v4 = -maxStep;
      }

      return current + v4;
   }

   private boolean m1215() {
      String v1 = this.m1213();
      if (this.autoClan.getValue()) {
         int temp2 = 875517746;

         return v1.contains(StrDec.d("Qc2iNfSSL6aBnbgxH4hFkZU+1gIArVt3vmDs9Q==", temp2));
      } else {
         return true;
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (this.mode.is("Warden") || this.mode.is("Danj")) {
            if (this.autoOpen.getValue()) {
               if (!(EventItemUse.currentScreen instanceof GenericContainerScreen)) {
                  double v2 = EventItemUse.player.getX();
                  double v4 = EventItemUse.player.getZ();
                  boolean v6 = Math.abs(Math.abs(v2) - 2000.0) <= 150.0 && Math.abs(Math.abs(v4) - 2000.0) <= 150.0;
                  if (v6) {
                     BlockPos v7 = this.m1218();
                     if (v7 != null) {
                        float[] v8 = this.m1221(v7);
                        float v9 = this.m1222(EventItemUse.player.getYaw(), v8[0], 15.0F);

                        float v10 = this.m1222(EventItemUse.player.getPitch(), v8[1], 15.0F);
                        RotationMode.update(new Rotation(v9, v10), 400.0F, 400.0F, 1, 1);
                        if (this.f944.hasTimePassed(3163749777107290592L + -3163749777107290392L)) {
                           double v11 = 16.0;
                           if (EventItemUse.player.squaredDistanceTo(v7.toCenterPos()) < v11) {
                              BlockHitResult result = new BlockHitResult(v7.toCenterPos(), Direction.UP, v7, false);
                              BlockHitResult v13 = result;
                              EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, v13);
                              EventItemUse.player.swingHand(Hand.MAIN_HAND);
                              this.f942.add(v7);
                              this.f944.reset();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m1214() {
      String v1 = this.m1213();

      if (this.mode.is("Warden")) {
         return v1.contains("Chest");
      } else {
         return this.mode.is("Danj") ? v1.contains("Barrel") : true;
      }
   }

   @EventTarget
   public void onLoadWorld(EventSync event) {
      this.f942.clear();

      this.f944.reset();
      this.f943.reset();
   }

   private float[] m1221(BlockPos pos) {
      Vec3d v2 = EventItemUse.player.getEyePos();
      Vec3d v3 = pos.toCenterPos();
      double v4 = v3.x - v2.x;
      double v6 = v3.y - v2.y;
      double v8 = v3.z - v2.z;

      double v10 = Math.sqrt(v4 * v4 + v8 * v8);
      float v12 = (float)(Math.atan2(v8, v4) * 180.0 / Math.PI) - 90.0F;
      float v13 = (float)(-(Math.atan2(v6, v10) * 180.0 / Math.PI));
      return new float[]{v12, v13};
   }

   private void m1216(GenericContainerScreen screen) {
      int v2 = ((GenericContainerScreenHandler)screen.getScreenHandler()).getRows();
      int v3 = v2 * (9);
      boolean v4 = false;
      boolean v5 = true;

      for (int v6 = 0; v6 < v3; v6++) {
         Slot v7 = ((GenericContainerScreenHandler)screen.getScreenHandler()).getSlot(v6);
         if (v7.hasStack()) {
            v5 = false;
            boolean v8 = true;
            if (this.mode.is("Warden") || this.mode.is("Danj")) {
               v8 = this.isValuableItem(v7.getStack());
            }

            if (v8) {
               v4 = true;
               EventItemUse.interactionManager.clickSlot(((GenericContainerScreenHandler)screen.getScreenHandler()).syncId, v6, 0, SlotActionType.QUICK_MOVE, EventItemUse.player);
               this.f943.reset();
               this.f947 = 0L;
               return;
            }
         }
      }

      if (!v4 && (v5 || this.closeEmpty.getValue())) {
         EventItemUse.player.closeHandledScreen();
         if (this.autoEc.getValue()) {
            this.f950 = dm.WAITING_EC;
            this.f945.reset();
            EventItemUse.player.networkHandler.sendChatCommand("EventAttack");
         } else if (this.autoClan.getValue() && !ItemUtil.isPvp()) {
            AutoStorage v12 = Client.get().moduleManager().get(AutoStorage.class);
            if (v12 != null) {
               if (!v12.isEnabled()) {
                  v12.setEnabled(true);
               }

               v12.trigger();
               v12.triggeredByChestStealer = true;
            }
         }
      }
   }

   private boolean m1220(BlockPos pos) {
      Box v2 = new Box(pos).expand(0.0, 2.0, 0.0);

      for (ArmorStandEntity v5 : EventItemUse.world.getEntitiesByClass(ArmorStandEntity.class, v2, val -> {
         return true;
      })) {
         if (v5.hasCustomName()) {
            String v6 = v5.getCustomName().getString();
            if (v6.matches(".*\\d.*") || v6.contains(":")) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.f942.clear();
      this.f950 = dm.IDLE;
      this.f948 = null;

      this.f949 = false;
   }

   private String m1213() {
      if (EventItemUse.currentScreen instanceof GenericContainerScreen v1) {
         String result = v1.getTitle().getString();

         return result;
      } else {
         return "";
      }
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if ((this.mode.is("Warden") || this.mode.is("Danj")) && !this.autoOpen.getValue() && EventItemUse.currentScreen instanceof GenericContainerScreen result) {

            GenericContainerScreen v2 = result;
            if (this.f946.hasTimePassed(-3406515050729168870L + 3406515050729169370L)) {
               String v14 = v2.getTitle().getString();
               boolean v4 = v14.contains("0:00") || v14.contains("0.00");
               boolean v5 = this.m1219(v2);
               if (v4 || v5 && this.f949) {
                  EventItemUse.player.closeHandledScreen();
                  this.f946.reset();
                  this.f949 = true;
                  return;
               }

               if (!v5) {
                  this.f949 = false;
               }
            }
         }

         if (this.autoClan.getValue() && this.autoEc.getValue()) {
            this.autoEc.set(false);
         }

         if (this.f950 != dm.IDLE) {
            this.m1217();
         } else {
            if (EventItemUse.currentScreen instanceof GenericContainerScreen v13) {
               AutoStorage v16 = Client.get().moduleManager().get(AutoStorage.class);
               if (v16 != null && v16.isWorking()) {
                  return;
               }

               if (this.mode.is("Warden") || this.mode.is("Danj")) {
                  double v17 = EventItemUse.player.getX();
                  double v6 = EventItemUse.player.getY();
                  double v8 = EventItemUse.player.getZ();
                  boolean v10 = Math.abs(Math.abs(v17) - 2000.0) <= 150.0 && Math.abs(Math.abs(v8) - 2000.0) <= 150.0;
                  if (!v10) {
                     return;
                  }

                  if (!this.m1214()) {
                     return;
                  }

                  if (((GenericContainerScreenHandler)v13.getScreenHandler()).getRows() == 6) {
                     return;
                  }
               }

               if (!this.f943.hasTimePassed(this.f947)) {
                  return;
               }

               this.m1216(v13);
               return;
            }

            this.f947 = 0L;
         }
      }
   }

   public boolean isValuableItem(ItemStack stack) {
      Item v2 = stack.getItem();
      String v3 = stack.getName().getString();
      if (v2 == Items.ARROW || v3.contains("Arrow")) {
         return false;
      } else if (v3.contains("Cracker")) {
         return false;
      } else if (v3.contains("★")) {
         return true;
      } else {
         if (v2 != Items.SPLASH_POTION
            && v2 != Items.DRAGON_HEAD
            && v2 != Items.VILLAGER_SPAWN_EGG
            && v2 != Items.ZOMBIE_VILLAGER_SPAWN_EGG
            && v2 != Items.DIAMOND
            && v2 != Items.NETHERITE_SCRAP
            && v2 != Items.NETHERITE_INGOT
            && v2 != Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE
            && v2 != Items.ENCHANTED_GOLDEN_APPLE
            && v2 != Items.EMERALD_ORE
            && v2 != Items.ENDER_EYE
            && v2 != Items.TNT
            && v2 != Items.NETHER_STAR
            && v2 != Items.GOLDEN_APPLE
            && v2 != Items.WITHER_SKELETON_SKULL
            && v2 != Items.DIAMOND_BLOCK
            && v2 != Items.NETHERITE_SWORD
            && v2 != Items.NETHERITE_HELMET
            && v2 != Items.NETHERITE_LEGGINGS
            && v2 != Items.NETHERITE_CHESTPLATE
            && v2 != Items.NETHERITE_BOOTS
            && v2 != Items.TRIPWIRE_HOOK
            && v2 != Items.BEACON) {

            if (v2 != Items.SNOWBALL && v2 != Items.IRON_NUGGET && v2 != Items.TOTEM_OF_UNDYING && v2 != Items.ELYTRA && v2 != Items.REINFORCED_DEEPSLATE) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean m1219(GenericContainerScreen screen) {
      int v2 = ((GenericContainerScreenHandler)screen.getScreenHandler()).getRows();
      int v3 = v2 * (9);

      for (int v4 = 0; v4 < v3; v4++) {
         if (((GenericContainerScreenHandler)screen.getScreenHandler()).getSlot(v4).hasStack()) {

            return false;
         }
      }

      return true;
   }

   private BlockPos m1218() {
      BlockPos v1 = EventItemUse.player.getBlockPos();
      BlockPos v2 = null;
      double v3 = 36.0;

      for (int v5 = -6; v5 <= 6; v5++) {
         for (int v6 = -6; v6 <= 6; v6++) {
            for (int v7 = -6; v7 <= 6; v7++) {
               BlockPos result = v1.add(v5, v6, v7);

               BlockPos v8 = result;
               boolean v9 = false;
               if (this.mode.is("Warden")) {
                  v9 = EventItemUse.world.getBlockState(v8).getBlock() == Blocks.CHEST
                     || EventItemUse.world.getBlockState(v8).getBlock() == Blocks.TRAPPED_CHEST;
               } else if (this.mode.is("Danj")) {
                  v9 = EventItemUse.world.getBlockState(v8).getBlock() == Blocks.BARREL;
               } else {
                  v9 = EventItemUse.world.getBlockState(v8).getBlock() == Blocks.CHEST
                     || EventItemUse.world.getBlockState(v8).getBlock() == Blocks.TRAPPED_CHEST
                     || EventItemUse.world.getBlockState(v8).getBlock() == Blocks.BARREL;
               }

               if (v9) {
                  double v10 = v8.toCenterPos().squaredDistanceTo(EventItemUse.player.getEntityPos());
                  if (!(v10 > 36.0) && !this.f942.contains(v8)) {
                     if (this.m1220(v8)) {
                        
                     } else if (v10 < v3) {
                        v3 = v10;
                        v2 = v8;
                     }
                  }
               }
            }
         }
      }

      return v2;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.f942.clear();
      this.f943.reset();
      this.f944.reset();

      this.f950 = dm.IDLE;
      this.f946.reset();

   }

   @Environment(EnvType.CLIENT)
   private static enum dm {
      CLOSING_EC,
      WAITING_EC,
      IDLE,
      MOVING_TO_EC;
   }
}
