package dev.clutch.utils.media;

import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public class Lr implements IMinecraft {
   public boolean touchingWater;
   public boolean isJumping;
   public Vec3d velocity;
   public int jumpingCooldown;
   private int f1306 = 0;
   public final PlayerEntity player;
   public float yaw;
   public boolean verticalCollision;
   public Vec3d pos;
   private final Object2DoubleMap<TagKey<Fluid>> f1304;
   public boolean isFallFlying;
   public boolean horizontalCollision;
   public float fallDistance;
   public boolean submergedInWater;
   private boolean f1307 = false;
   private final HashSet<TagKey<Fluid>> f1305;
   public float pitch;
   public boolean onGround;
   public Box boundingBox;
   public boolean sprinting;
   public boolean isSwimming;
   private static final double STEP_HEIGHT = 0.5;
   public final Lr.Mr input;

   public Lr clone() {
      Lr result = new Lr(this.player,
         this.input,
         this.pos,
         this.velocity,
         this.boundingBox,
         this.yaw,
         this.pitch,
         this.sprinting,
         this.fallDistance,
         this.jumpingCooldown,
         this.isJumping,
         this.isFallFlying,
         this.onGround,
         this.horizontalCollision,
         this.verticalCollision,
         this.touchingWater,
         this.isSwimming,
         this.submergedInWater,
         new Object2DoubleArrayMap(this.f1304),
         new HashSet<>(this.f1305));
      return result;
   }

   private double m1690() {
      int v1 = -693736383;
      return this.pos.y + (double)this.player.getStandingEyeHeight();
   }

   public boolean isInLava() {
      boolean v3;
      if (this.f1304.getDouble(FluidTags.LAVA) > 0.0) {

         v3 = true;
      } else {
         v3 = false;
      }

      return v3;
   }

   private double m1691(TagKey<Fluid> tag) {

      return this.f1304.getDouble(tag);
   }

   public BlockState getState(BlockPos pos) {

      return this.player.getEntityWorld().getBlockState(pos);
   }

   public boolean isClimbing() {
      BlockPos v1 = this.posToBlockPos(this.pos);
      BlockState v2 = this.getState(v1);
      if (v2.isIn(BlockTags.CLIMBABLE)) {

         return true;
      } else {
         boolean result;
         if (v2.getBlock() instanceof TrapdoorBlock && this.m1674(v1, v2)) {

            result = true;
         } else {
            result = false;
            
         }

         return result;
      }
   }

   private StatusEffectInstance m1696(RegistryEntry<StatusEffect> effect) {
      StatusEffectInstance v2 = this.player.getStatusEffect(effect);
      if (v2 != null) {
         if (v2.getDuration() >= this.f1306) {
            return v2;
         }

         
      }

      return null;
   }

   private void m1670(Vec3d movement) {
      Vec3d v2 = this.m1675(movement);
      Vec3d v3 = this.m1671(v2);
      if (v3.lengthSquared() > 1.0E-7) {
         this.pos = this.pos.add(v3);
         this.boundingBox = this.player.dimensions.getBoxAt(this.pos);
      }

      boolean v4 = !MathHelper.approximatelyEquals(movement.x, v3.x);
      boolean v5 = !MathHelper.approximatelyEquals(movement.z, v3.z);
      this.horizontalCollision = v4 || v5;
      this.verticalCollision = movement.y != v3.y;
      this.onGround = this.verticalCollision && movement.y < 0.0;
      if (!this.m1686()) {
         this.m1687();
      }

      if (this.onGround) {
         this.m1672();
      } else if (movement.y < 0.0) {
         this.fallDistance = this.fallDistance - (float)movement.y;
      }

      Vec3d v6 = this.velocity;
      if (this.horizontalCollision || this.verticalCollision) {
         double temp3 = v4 ? 0.0 : v6.x;
         double temp4 = this.onGround ? 0.0 : v6.y;

         Vec3d temp1 = new Vec3d(temp3, temp4, v5 ? 0.0 : v6.z);
         this.velocity = temp1;
      }
   }

   private boolean m1686() {

      return this.touchingWater;
   }

   private boolean m1674(BlockPos pos, BlockState state) {
      if (!(Boolean)state.get(TrapdoorBlock.OPEN)) {
         return false;
      } else {
         BlockState v3 = this.player.getEntityWorld().getBlockState(pos.down());
         boolean result = v3.isOf(Blocks.LADDER);

         return result && ((Direction)v3.get(LadderBlock.FACING)).equals(state.get(TrapdoorBlock.FACING));
      }
   }

   private float m1678() {
      float result = 0.42F * this.m1680() + this.m1679();

      return result;
   }

   private void m1689() {
      this.submergedInWater = this.f1305.contains(FluidTags.WATER);
      this.f1305.clear();
      double v1 = this.m1690() - 0.11111111F;
      if (this.player.getVehicle() instanceof BoatEntity v4
         && !v4.isSubmergedInWater()
         && v4.getBoundingBox().maxY >= v1
         && v4.getBoundingBox().minY <= v1) {
         return;
      }

      BlockPos v10 = BlockPos.ofFloored(this.pos.x, v1, this.pos.z);
      FluidState v5 = this.player.getEntityWorld().getFluidState(v10);
      int result = v10.getY();

      double v6 = (double)((float)result + v5.getHeight(this.player.getEntityWorld(), v10));
      if (v6 > v1) {

         this.f1305.addAll(v5.streamTags().toList());
      }
   }

   private void m1683(TagKey<Fluid> fluidTag) {
      int v2 = 660924438;
      int temp2 = v2 * (v2 + 1);

      this.velocity = this.velocity.add(0.0, 0.04F, 0.0);
   }

   public boolean hasStatusEffect(RegistryEntry<StatusEffect> effect) {
      int v3 = 1101607457;
      StatusEffectInstance v2 = this.player.getStatusEffect(effect);
      return v2 != null && v2.getDuration() >= this.f1306;
   }

   private Vec3d m1695(float pitch, float yaw) {
      float v3 = (float)((double)pitch * Math.PI / 180.0);
      double result = (double)(-yaw) * Math.PI;

      float v4 = (float)(result / 180.0);
      float v5 = MathHelper.cos((double)v4);
      float v6 = MathHelper.sin((double)v4);
      float v7 = MathHelper.cos((double)v3);
      float v8 = MathHelper.sin((double)v3);
      return new Vec3d((double)(v6 * v7), (double)(-v8), (double)(v5 * v7));
   }

   public static Lr simulateLocalPlayer(int ticks) {
      Lr v1 = fromClientPlayer(Lr.Mr.fromClientPlayer(EventItemUse.player.input.playerInput));

      for (int v2 = 0; v2 < ticks; v2++) {

         v1.tick();
      }

      return v1;
   }

   private boolean m1677() {
      int v1 = -122842265;
      int temp1 = v1 * (v1 + 1);

      return this.sprinting;
   }

   public void jump() {
      this.velocity = this.velocity.add(0.0, (double)this.m1678() - this.velocity.y, 0.0);
      if (this.m1677()) {
         float v1 = (float)Math.toRadians((double)this.yaw);
         this.velocity = this.velocity
            .add((double)(-MathHelper.sin((double)v1)) * 0.2, 0.0, (double)MathHelper.cos((double)v1) * 0.2);
      }
   }

   private float m1669() {
      return 0.1F;
   }

   private void m1664(Vec3d movementInput) {
      if (this.isSwimming && !this.player.hasVehicle()) {
         double v2 = this.m1694().y;
         double v4 = v2 < -0.2 ? 0.085 : 0.06;
         BlockPos v6 = new BlockPos(
            MathHelper.floor(this.pos.x),
            MathHelper.floor(this.pos.y + 1.0 - 0.1),
            MathHelper.floor(this.pos.z)
         );
         if (v2 <= 0.0 || this.input.playerInput.jump() || !this.player.getEntityWorld().getBlockState(v6).getFluidState().isEmpty()) {
            this.velocity = this.velocity.add(0.0, (v2 - this.velocity.y) * v4, 0.0);
         }
      }

      double v21 = this.velocity.y;
      double v22 = 0.08;
      boolean v23 = this.velocity.y <= 0.0;
      if (this.velocity.y <= 0.0 && this.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
         v22 = 0.01;
         this.m1672();
      }

      if (this.m1686() && this.player.shouldSwimInFluids()) {
         double v27 = this.pos.y;
         float v30 = this.m1677() ? 0.9F : 0.8F;
         float v32 = 0.02F;
         float v34 = (float)this.getAttributeValue(EntityAttributes.WATER_MOVEMENT_EFFICIENCY);
         if (!this.onGround) {
            v34 *= 0.5F;
         }

         if (v34 > 0.0F) {
            v30 += (0.54600006F - v30) * v34 / 3.0F;
            v32 += (this.m1669() - v32) * v34 / 3.0F;
         }

         if (this.hasStatusEffect(StatusEffects.DOLPHINS_GRACE)) {
            v30 = 0.96F;
         }

         this.m1666(v32, movementInput);
         this.m1670(this.velocity);
         Vec3d v35 = this.velocity;
         if (this.horizontalCollision && this.isClimbing()) {
            v35 = new Vec3d(v35.x, 0.2, v35.z);
         }

         this.velocity = v35.multiply((double)v30, 0.8, (double)v30);
         Vec3d v36 = this.player.applyFluidMovingSpeed(v22, v23, this.velocity);
         this.velocity = v36;
         if (this.horizontalCollision) {
            double v38 = v36.y + 0.6 - this.pos.y + v27;

            if (this.m1681(v36.x, v38, v36.z)) {
               this.velocity = new Vec3d(v36.x, 0.3, v36.z);
            }
         }
      } else if (this.isInLava() && this.player.shouldSwimInFluids()) {
         double v26 = this.pos.y;
         this.m1666(0.02F, movementInput);
         this.m1670(this.velocity);
         if (this.m1691(FluidTags.LAVA) <= this.m1685()) {
            this.velocity = this.velocity.multiply(0.5, 0.8, 0.5);
            this.velocity = this.player.applyFluidMovingSpeed(v22, v23, this.velocity);
         } else {
            this.velocity = this.velocity.multiply(0.5);
         }

         if (!this.player.hasNoGravity()) {
            this.velocity = this.velocity.add(0.0, -v22 / 4.0, 0.0);
         }

         if (this.horizontalCollision
            && this.m1681(this.velocity.x, this.velocity.y + 0.6 - this.pos.y + v26, this.velocity.z)) {
            this.velocity = new Vec3d(this.velocity.x, 0.3, this.velocity.z);
         }
      } else if (this.isFallFlying) {
         Vec3d v9 = this.velocity;
         if (v9.y > -0.5) {
            this.fallDistance = 1.0F;
         }

         Vec3d v10 = this.m1694();
         float v11 = this.pitch * (float) (Math.PI / 180.0);
         double v12 = Math.sqrt(v10.x * v10.x + v10.z * v10.z);
         double v14 = this.velocity.horizontalLength();
         double v16 = v10.length();
         float v18 = MathHelper.cos((double)v11);
         v18 = (float)((double)v18 * (double)v18 * Math.min(1.0, v16 / 0.4));
         v9 = this.velocity.add(0.0, v22 * (-1.0 + (double)v18 * 0.75), 0.0);
         if (v9.y < 0.0 && v12 > 0.0) {
            double v7 = v9.y * -0.1 * (double)v18;

            v9 = v9.add(v10.x * v7 / v12, v7, v10.z * v7 / v12);
         }

         if (v11 < 0.0F && v12 > 0.0) {
            double v24 = v14 * (double)(-MathHelper.sin((double)v11)) * 0.04;
            v9 = v9.add(-v10.x * v24 / v12, v24 * 3.2, -v10.z * v24 / v12);
         }

         if (v12 > 0.0) {
            v9 = v9.add((v10.x / v12 * v14 - v9.x) * 0.1, 0.0, (v10.z / v12 * v14 - v9.z) * 0.1);
         }

         this.velocity = v9.multiply(0.99, 0.98, 0.99);
         this.m1670(this.velocity);
      } else {
         BlockPos v25 = this.m1684();
         float v8 = this.player.getEntityWorld().getBlockState(v25).getBlock().getSlipperiness();
         float v29 = this.onGround ? v8 * 0.91F : 0.91F;
         Vec3d v31 = this.m1665(movementInput, v8);
         double v33 = v31.y;
         if (this.hasStatusEffect(StatusEffects.LEVITATION)) {
            StatusEffectInstance v13 = this.m1696(StatusEffects.LEVITATION);
            if (v13 != null) {
               v33 += (0.05 * (double)(v13.getAmplifier() + 1) - v31.y) * 0.2;
            }
         } else if (this.player.getEntityWorld().isClient() && !this.player.getEntityWorld().isChunkLoaded(v25)) {
            v33 = this.pos.y > (double)this.player.getEntityWorld().getBottomY() ? -0.1 : 0.0;
         } else if (!this.player.hasNoGravity()) {
            v33 -= v22;
         }

         if (this.player.hasNoDrag()) {
            this.velocity = new Vec3d(v31.x, v33, v31.z);
         } else {
            this.velocity = new Vec3d(v31.x * (double)v29, v33 * 0.98F, v31.z * (double)v29);
         }
      }

      if (this.player.getAbilities().flying && !this.player.hasVehicle()) {
         this.velocity = new Vec3d(this.velocity.x, v21 * 0.6, this.velocity.z);
         this.m1672();
      }
   }

   private void m1672() {

      this.fallDistance = 0.0F;
   }

   private boolean m1681(double offsetX, double offsetY, double offsetZ) {

      return this.m1682(this.boundingBox.offset(offsetX, offsetY, offsetZ));
   }

   private Vec3d m1673(Vec3d motion) {
      if (!this.isClimbing()) {
         return motion;
      } else {
         this.m1672();
         double v2 = MathHelper.clamp(motion.x, -0.15F, 0.15F);
         double result = MathHelper.clamp(motion.z, -0.15F, 0.15F);

         double v4 = result;
         double v6 = Math.max(motion.y, -0.15F);
         if (v6 < 0.0 && !this.getState(this.posToBlockPos(this.pos)).isOf(Blocks.SCAFFOLDING) && this.player.isHoldingOntoLadder()) {

            v6 = 0.0;
         }

         return new Vec3d(v2, v6, v4);
      }
   }

   public static Lr fromClientPlayer(Lr.Mr input) {
      ClientPlayerEntity v1 = EventItemUse.player;

      Lr v5 = new Lr(v1,
         input,
         v1.getEntityPos(),
         v1.getVelocity(),
         v1.getBoundingBox(),
         v1.getYaw(),
         v1.getPitch(),
         v1.isSprinting(),
         (float)v1.fallDistance,
         v1.jumpingCooldown,
         v1.jumping,
         v1.isGliding(),
         v1.isOnGround(),
         v1.horizontalCollision,
         v1.verticalCollision,
         v1.isTouchingWater(),
         v1.isSwimming(),
         v1.isSubmergedInWater(),
         new Object2DoubleArrayMap(v1.fluidHeight),
         new HashSet<>(v1.submergedFluidTag));
      return v5;
   }

   private float m1668() {
      float v1 = 0.02F;

      return this.input.playerInput.sprint() ? v1 + 0.006F : v1;
   }

   public Vec3d pos() {

      return this.player.getEntityPos();
   }

   private Vec3d m1671(Vec3d movement) {
      Box v2 = new Box(-0.3, 0.0, -0.3, 0.3, 1.8, 0.3).offset(this.pos);
      List v3 = Collections.emptyList();
      double result = movement.lengthSquared();

      Vec3d v4;
      if (result == 0.0) {
         v4 = movement;
      } else {
         v4 = Entity.adjustMovementForCollisions(this.player, movement, v2, this.player.getEntityWorld(), v3);
      }

      boolean v5 = movement.x != v4.x;
      boolean v6 = movement.y != v4.y;
      boolean v7 = movement.z != v4.z;
      boolean v8 = this.onGround || v6 && movement.y < 0.0;
      if (this.player.getStepHeight() > 0.0F && v8 && (v5 || v7)) {
         Vec3d v9 = Entity.adjustMovementForCollisions(
            this.player, new Vec3d(movement.x, (double)this.player.getStepHeight(), movement.z), v2, this.player.getEntityWorld(), v3
         );
         PlayerEntity v14 = this.player;
         Vec3d temp1 = new Vec3d(0.0, (double)this.player.getStepHeight(), 0.0);
         Vec3d v10 = Entity.adjustMovementForCollisions(v14, temp1, v2.stretch(movement.x, 0.0, movement.z), this.player.getEntityWorld(), v3);
         Vec3d v11 = Entity.adjustMovementForCollisions(
               this.player, new Vec3d(movement.x, 0.0, movement.z), v2.offset(v10), this.player.getEntityWorld(), v3
            )
            .add(v10);
         if (v10.y < (double)this.player.getStepHeight() && v11.horizontalLengthSquared() > v9.horizontalLengthSquared()) {
            v9 = v11;
         }

         if (v9.horizontalLengthSquared() > v4.horizontalLengthSquared()) {
            return v9.add(
               Entity.adjustMovementForCollisions(
                  this.player, new Vec3d(0.0, -v9.y + movement.y, 0.0), v2.offset(v9), this.player.getEntityWorld(), v3
               )
            );
         }
      }

      return v4;
   }

   private boolean m1692(TagKey<Fluid> tag, double speed) {
      if (this.m1693()) {
         return false;
      } else {
         Box v4 = this.boundingBox.contract(0.001);
         int v5 = MathHelper.floor(v4.minX);
         int v6 = MathHelper.ceil(v4.maxX);
         int v7 = MathHelper.floor(v4.minY);
         int v8 = MathHelper.ceil(v4.maxY);
         int v9 = MathHelper.floor(v4.minZ);
         int v10 = MathHelper.ceil(v4.maxZ);
         double v11 = 0.0;
         boolean v13 = true;
         boolean v14 = false;
         Vec3d v15 = Vec3d.ZERO;
         int v16 = 0;
         Mutable v17 = new Mutable();

         for (int v18 = v5; v18 < v6; v18++) {
            for (int v19 = v7; v19 < v8; v19++) {
               for (int v20 = v9; v20 < v10; v20++) {
                  v17.set(v18, v19, v20);
                  FluidState v21 = this.player.getEntityWorld().getFluidState(v17);
                  if (v21.isIn(tag)) {
                     double v22 = (double)((float)v19 + v21.getHeight(this.player.getEntityWorld(), v17));
                     if (v22 >= v4.minY) {
                        v14 = true;
                        v11 = Math.max(v22 - v4.minY, v11);
                        if (v13) {
                           Vec3d v24 = v21.getVelocity(this.player.getEntityWorld(), v17);
                           if (v11 < 0.4) {
                              v24 = v24.multiply(v11);
                           }

                           v15 = v15.add(v24);
                           v16++;
                        }
                     }
                  }
               }
            }
         }

         if (v15.length() > 0.0) {
            if (v16 > 0) {
               v15 = v15.multiply(1.0 / (double)v16);
            }

            v15 = v15.multiply(speed);
            if (Math.abs(this.velocity.x) < 0.003) {

               if (Math.abs(this.velocity.z) < 0.003 && v15.length() < 0.0045) {
                  v15 = v15.normalize().multiply(0.0045);
               }
            }

            this.velocity = this.velocity.add(v15);
         }

         this.f1304.put(tag, v11);
         return v14;
      }
   }

   public double getAttributeValue(RegistryEntry<EntityAttribute> attribute) {
      AttributeContainer result = this.player.getAttributes();

      return result.getValue(attribute);
   }

   public static Lr fromOtherPlayer(PlayerEntity player, Lr.Mr input) {
      Vec3d temp4 = player.getEntityPos();
      Vec3d temp5 = player.getEntityPos().subtract(new Vec3d(player.lastX, player.lastY, player.lastZ));
      Box var10006 = player.getBoundingBox();

      float var10007 = player.getYaw();
      float v5 = player.getPitch();
      boolean var10009 = player.isSprinting();
      float var10010 = (float)player.fallDistance;
      int var10011 = player.jumpingCooldown;
      boolean var10012 = player.jumping;
      boolean var10013 = player.isGliding();
      boolean var10014 = player.isOnGround();
      boolean var10015 = player.horizontalCollision;
      boolean var10016 = player.verticalCollision;
      boolean var10017 = player.isTouchingWater();
      boolean var10018 = player.isSwimming();
      boolean var10019 = player.isSubmergedInWater();
      Object2DoubleArrayMap var10020 = new Object2DoubleArrayMap(player.fluidHeight);
      HashSet var10021 = new HashSet(player.submergedFluidTag);
      Lr result = new Lr(
         player,
         input,
         temp4,
         temp5,
         var10006,
         var10007,
         v5,
         var10009,
         var10010,
         var10011,
         var10012,
         var10013,
         var10014,
         var10015,
         var10016,
         var10017,
         var10018,
         var10019,
         var10020,
         var10021
      );
      return result;
   }

   private BlockPos m1684() {
      int v1 = -713883305;
      int temp1 = v1 * (v1 + 1);

      return BlockPos.ofFloored(this.pos.x, this.boundingBox.minY - 0.5000001, this.pos.z);
   }

   private boolean m1676() {
      if (!this.onGround) {
         double result = (double)this.fallDistance;

         if (!(result < 0.5) || this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(0.0, (double)this.fallDistance - 0.5, 0.0))) {
            return false;
         }
      }

      return true;
   }

   public BlockPos posToBlockPos(Vec3d pos) {
      // NOTE: original built an empty BlockPos (no such ctor) and returned it; restored as floored pos
      return BlockPos.ofFloored(pos);
   }

   private Vec3d m1675(Vec3d movement) {
      if (movement.y <= 0.0 && this.m1676()) {
         double v2 = movement.x;

         double v4 = movement.z;
         double v6 = 0.05;

         while (v2 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(v2, -0.5, 0.0))) {
            if (v2 < v6 && v2 >= -v6) {
               v2 = 0.0;
               break;
            }

            double v11;
            if (v2 > 0.0) {

               v11 = -v6;
            } else {
               v11 = v6;
            }

            v2 += v11;
         }

         for (;
            v4 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(0.0, -0.5, v4));
            v4 += v4 > 0.0 ? -v6 : v6
         ) {
            if (v4 < v6 && v4 >= -v6) {
               v4 = 0.0;
               break;
            }

            
         }

         while (v2 != 0.0 && v4 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(v2, -0.5, v4))) {
            v2 = v2 < v6 && v2 >= -v6 ? 0.0 : (v2 > 0.0 ? v2 - v6 : v2 + v6);
            if (v4 < v6 && v4 >= -v6) {
               v4 = 0.0;
               break;
            }

            v4 += v4 > 0.0 ? -v6 : v6;
         }

         if (movement.x != v2 || movement.z != v4) {
            this.f1307 = true;
         }

         if (this.shouldClipAtLedge()) {
            movement = new Vec3d(v2, movement.y, v4);
         }
      }

      return movement;
   }

   private double m1685() {
      double v2;
      int result = (v2 = (double)this.player.getStandingEyeHeight() - 0.4) == 0.0 ? 0 : (v2 < 0.0 ? -1 : 1);

      return result < 0 ? 0.0 : 0.4;
   }

   private Vec3d m1694() {
      return this.m1695(this.pitch, this.yaw);
   }

   private boolean m1693() {
      Box v1 = this.boundingBox.expand(1.0);
      int v2 = MathHelper.floor(v1.minX);
      int v3 = MathHelper.ceil(v1.maxX);
      int v4 = MathHelper.floor(v1.minZ);
      int v5 = MathHelper.ceil(v1.maxZ);
      boolean v7;
      if (!this.player.getEntityWorld().isRegionLoaded(v2, v4, v3, v5)) {

         v7 = true;
      } else {
         v7 = false;
      }

      return v7;
   }

   private Vec3d m1665(Vec3d movementInput, float slipperiness) {
      this.m1666(this.m1667(slipperiness), movementInput);

      this.velocity = this.m1673(this.velocity);
      this.m1670(this.velocity);
      Vec3d v3 = this.velocity;

      BlockPos v4 = this.posToBlockPos(this.pos);
      BlockState v5 = this.getState(v4);
      if ((this.horizontalCollision || this.isJumping)
         && (this.isClimbing() || v5 != null && v5.isOf(Blocks.POWDER_SNOW) && PowderSnowBlock.canWalkOnPowderSnow(this.player))) {
         v3 = new Vec3d(v3.x, 0.2, v3.z);
      }

      return v3;
   }

   private float m1680() {
      float v1 = 0.0F;

      Block v2 = this.getState(this.posToBlockPos(this.pos)).getBlock();
      if (v2 != null) {
         v1 = v2.getJumpVelocityMultiplier();
      }

      float v3 = 0.0F;
      Block v4 = this.getState(this.m1684()).getBlock();
      if (v4 != null) {
         v3 = v4.getJumpVelocityMultiplier();
      }

      return v1 == 1.0F ? v3 : v1;
   }

   private void m1687() {
      if (this.player.getVehicle() instanceof BoatEntity) {
         BoatEntity v1 = (BoatEntity)this.player.getVehicle();

         if (!v1.isSubmergedInWater()) {
            this.touchingWater = false;
            return;
         }
      }

      if (this.m1692(FluidTags.WATER, 0.014)) {

         this.m1672();
         this.touchingWater = true;
      } else {
         this.touchingWater = false;
      }
   }

   public Lr(
      PlayerEntity player,
      Lr.Mr input,
      Vec3d pos,
      Vec3d velocity,
      Box boundingBox,
      float yaw,
      float pitch,
      boolean sprinting,
      float fallDistance,
      int jumpingCooldown,
      boolean isJumping,
      boolean isFallFlying,
      boolean onGround,
      boolean horizontalCollision,
      boolean verticalCollision,
      boolean touchingWater,
      boolean isSwimming,
      boolean submergedInWater,
      Object2DoubleMap<TagKey<Fluid>> fluidHeight,
      HashSet<TagKey<Fluid>> submergedFluidTag
   ) {
      this.player = player;
      this.input = input;
      this.pos = pos;
      this.velocity = velocity;
      this.boundingBox = boundingBox;
      this.yaw = yaw;
      this.pitch = pitch;
      this.sprinting = sprinting;
      this.fallDistance = fallDistance;
      this.jumpingCooldown = jumpingCooldown;
      this.isJumping = isJumping;
      this.isFallFlying = isFallFlying;
      this.onGround = onGround;
      this.horizontalCollision = horizontalCollision;
      this.verticalCollision = verticalCollision;
      this.touchingWater = touchingWater;
      this.isSwimming = isSwimming;
      this.submergedInWater = submergedInWater;
      this.f1304 = fluidHeight;
      this.f1305 = submergedFluidTag;
   }

   public boolean isSubmergedInWater() {
      return this.submergedInWater && this.m1686();
   }

   private float m1679() {
      if (this.hasStatusEffect(StatusEffects.JUMP_BOOST)) {
         StatusEffectInstance v1 = this.m1696(StatusEffects.JUMP_BOOST);
         int v2 = 1940751170;

         return 0.1F * (float)(v1.getAmplifier() + 1);
      } else {
         return 0.0F;
      }
   }

   private void m1688() {
      if (this.isSwimming) {
         this.isSwimming = this.m1677() && this.m1686() && !this.player.hasVehicle();
      } else {

         boolean temp1;
         if (this.m1677()
            && this.isSubmergedInWater()
            && !this.player.hasVehicle()
            && this.player.getEntityWorld().getFluidState(this.posToBlockPos(this.pos)).isIn(FluidTags.WATER)) {
            temp1 = true;
         } else {
            temp1 = false;
            
         }

         this.isSwimming = temp1;
      }
   }

   private boolean m1682(Box box) {
      if (this.player.getEntityWorld().isSpaceEmpty(this.player, box)) {

         if (!this.player.getEntityWorld().containsFluid(box)) {
            return true;
         }
      }

      return false;
   }

   private void m1666(float speed, Vec3d movementInput) {
      Vec3d v3 = Entity.movementInputToVelocity(movementInput, speed, this.yaw);
      Vec3d temp1 = this.velocity.add(v3);

      this.velocity = temp1;
   }

   public void tick() {
      this.f1306++;
      this.f1307 = false;
      if (!(this.pos.y <= -70.0)) {
         this.input.update();
         this.m1687();
         this.m1689();
         this.m1688();
         if (this.jumpingCooldown > 0) {
            this.jumpingCooldown--;
         }

         this.isJumping = this.input.playerInput.jump();
         double v1 = this.velocity.x;
         double v3 = this.velocity.y;
         double v5 = this.velocity.z;
         if (Math.abs(this.velocity.x) < 0.003) {
            v1 = 0.0;
         }

         if (Math.abs(this.velocity.y) < 0.003) {
            v3 = 0.0;
         }

         if (Math.abs(this.velocity.z) < 0.003) {
            v5 = 0.0;
         }

         if (this.onGround) {
            this.isFallFlying = false;
         }

         this.velocity = new Vec3d(v1, v3, v5);
         if (this.isJumping) {
            double v7 = this.isInLava() ? this.m1691(FluidTags.LAVA) : this.m1691(FluidTags.WATER);
            boolean v9 = this.m1686() && v7 > 0.0;
            double v10 = this.m1685();
            if (!v9 || this.onGround && !(v7 > v10)) {

               if (!this.isInLava() || this.onGround && !(v7 > v10)) {
                  if ((this.onGround || v9 && v7 <= v10) && this.jumpingCooldown == 0) {
                     this.jump();
                     this.jumpingCooldown = 10;
                  }
               } else {
                  this.m1683(FluidTags.LAVA);
               }
            } else {
               this.m1683(FluidTags.WATER);
            }
         }

         float v13 = this.input.movementSideways * 0.98F;
         float v8 = this.input.movementForward * 0.98F;
         float v14 = 0.0F;
         if (this.hasStatusEffect(StatusEffects.SLOW_FALLING) || this.hasStatusEffect(StatusEffects.LEVITATION)) {
            this.m1672();
         }

         this.m1664(new Vec3d((double)v13, (double)v14, (double)v8));
      }
   }

   public static Lr simulateOtherPlayer(PlayerEntity player, int ticks) {

            Lr v2 = fromOtherPlayer(player, Lr.Mr.guessInput(player));
      int v3 = 0;

      while (true) {

         if (v3 >= ticks) {
            return v2;
         }

         v2.tick();
         v3++;
      }
   }

   protected boolean shouldClipAtLedge() {
      boolean result = this.input.playerInput.sneak();

      if (!result && !this.input.forceSafeWalk) {
         result = false;
      } else {
         result = true;
         
      }

      return result;
   }

   private float m1667(float slipperiness) {
      float v3;
      if (this.onGround) {
         v3 = this.m1669();

         v3 *= 0.21600002F / (slipperiness * slipperiness * slipperiness);
      } else {
         v3 = this.m1668();
      }

      return v3;
   }

   @Environment(EnvType.CLIENT)
   public static class Mr extends Input {
      public PlayerInput playerInput;
      public boolean forceSafeWalk = false;
      public float movementSideways;
      public static final double MAX_WALKING_SPEED = 0.121;
      public float movementForward;

      public static Lr.Mr guessInput(PlayerEntity entity) {
         Vec3d result = entity.getEntityPos();
         Vec3d temp1 = new Vec3d(entity.lastX, entity.lastY, entity.lastZ);
         Vec3d v1 = result.subtract(temp1);
         double v2 = v1.horizontalLengthSquared();
         boolean var10006 = !entity.isOnGround();
         boolean var10007 = entity.isSneaking();
         boolean var10008;
         if (v2 >= 0.014641) {
            var10008 = true;
         } else {
            var10008 = false;
            
         }

         PlayerInput v12 = new PlayerInput(false, false, false, false, var10006, var10007, var10008);
         PlayerInput v4 = v12;
         if (v2 > 0.0025000000000000005) {
            double v5 = Kr.getDegreesRelativeToView(v1, entity.getYaw());
            double v7 = MathHelper.wrapDegrees(v5);
            v4 = Kr.getDirectionalInputForDegrees(v4, v7);
         }

         return new Lr.Mr(v4);
      }

      public Mr(PlayerInput input) {
         this.playerInput = input;
      }

      public static Lr.Mr fromClientPlayer(PlayerInput input) {
         Lr.Mr result = new Lr.Mr(input);
         return result;
      }

      public void update() {
         if (this.playerInput.forward() != this.playerInput.backward()) {
            float temp1;
            if (this.playerInput.forward()) {
               temp1 = 1.0F;
            } else {
               temp1 = -1.0F;
               
            }

            this.movementForward = temp1;
         } else {
            this.movementForward = 0.0F;
         }

         if (this.playerInput.left() == this.playerInput.right()) {
            this.movementSideways = 0.0F;
         } else {
            this.movementSideways = this.playerInput.left() ? 1.0F : -1.0F;
         }

         if (this.playerInput.sneak()) {
            this.movementSideways *= 0.3F;
            this.movementForward *= 0.3F;
         }
      }

      public String toString() {
         boolean result = this.playerInput.forward();
         boolean temp1 = this.playerInput.backward();
         boolean temp2 = this.playerInput.left();

         boolean temp3 = this.playerInput.right();
         boolean v16 = this.playerInput.jump();
         boolean v1 = this.playerInput.sneak();
         boolean v2 = this.playerInput.sprint();
         boolean v3 = v16;
         boolean v4 = temp3;
         boolean v5 = temp2;
         boolean v6 = temp1;
         boolean v7 = result;
         StringBuilder v11 = new StringBuilder()
            .append("SimulatedPlayerInput(forwards={")
            .append(v7)
            .append("}, backwards={")
            .append(v6)
            .append("}, left={")
            .append(v5)
            .append("}, right={")
            .append(v4)
            .append("}, jumping={")
            .append(v3);
         int temp2x = -745130999;

         StringBuilder v12 = v11.append(StrDec.d("1xjrGm8zL5L0t78UyA==", temp2x)).append(v2).append(", slowDown=");

         return v12.append(v1).append(")").toString();
      }

      
   }
}
