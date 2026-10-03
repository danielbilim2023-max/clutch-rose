package dev.clutch.mixin;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.player.LockSlot;
import dev.clutch.module.impl.player.NoPush;
import dev.clutch.Client;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventMove;
import dev.clutch.event.EventCancelable;
import dev.clutch.event.impl.EventWorldChange;
import dev.clutch.event.impl.EventBlockBreak;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({ClientPlayerEntity.class})
public abstract class ClientPlayerEntityMixin extends AbstractClientPlayerEntity {
   @Shadow
   public float renderPitch;
   @Shadow
   public float renderYaw;
   @Shadow
   public float lastRenderPitch;
   @Shadow
   public float lastRenderYaw;

   @Inject(
      method = {"method_5773"},
      at = {@At("HEAD")}
   )
   private void onTickHead(CallbackInfo ci) {
      new EventTick().hook();
   }

   @Shadow
   public abstract boolean isUsingItem();

   public ClientPlayerEntityMixin(ClientWorld world, GameProfile profile) {
      super(world, profile);
   }

   @Redirect(
      method = {"method_67270"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_241;method_35582(F)Lnet/minecraft/class_241;",
         ordinal = 1
      )
   )
   private Vec2f cancelItemSlowdown(Vec2f vec2f, float multiplier) {
      EventBlockBreak event = new EventBlockBreak((byte)1);
      event.hook();
      return event.isCancelled() && this.isUsingItem() && !this.hasVehicle() ? vec2f.multiply(1.0F) : vec2f.multiply(multiplier);
   }

   @ModifyVariable(
      method = {"method_46742"},
      at = @At(
         value = "STORE",
         ordinal = 0
      ),
      ordinal = 0
   )
   private boolean modifySprintingFlag(boolean flag) {
      EventCancelable actionEvent = new EventCancelable(flag);
      actionEvent.hook();
      return actionEvent.isSprintState();
   }

   @Inject(
      method = {"method_66282"},
      at = {@At("TAIL")}
   )
   private void fixCameraRenderAngles(CallbackInfo ci) {
      MinecraftClient EventItemUse = MinecraftClient.getInstance();
      if (IMinecraft.EventItemUse.player != null && IMinecraft.EventItemUse.player == (Object) this) {
         Camera camera = IMinecraft.EventItemUse.gameRenderer.getCamera();
         this.renderPitch = this.lastRenderPitch + (camera.getPitch() - this.lastRenderPitch) * 0.5F;
         this.renderYaw = this.lastRenderYaw + (camera.getYaw() - this.lastRenderYaw) * 0.5F;
      }
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preMotion(CallbackInfo ci) {
      EventMove event = new EventMove(
         this.getX(), this.getY(), this.getZ(), (double)this.getYaw(1.0F), (double)this.getPitch(1.0F), this.isOnGround()
      );
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_30673"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void pushOutOfBlocks(double x, double z, CallbackInfo ci) {
      NoPush noPush = Client.get().moduleManager().get(NoPush.class);
      if (noPush.block.getValue() && noPush.isEnabled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_7290"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onDropSelectedItem(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
      LockSlot lockSlot = Client.get().moduleManager().get(LockSlot.class);
      if (lockSlot != null && lockSlot.isEnabled()) {
         int slot = IMinecraft.EventItemUse.player.getInventory().getSelectedSlot();
         if (lockSlot.isSlotLocked(slot) || lockSlot.isDropProtected(IMinecraft.EventItemUse.player.getMainHandStack(), slot)) {
            cir.setReturnValue(false);
         }
      }
   }

   @Shadow
   protected abstract void autoJump(float v1, float v2);

   @Inject(
      method = {"method_5784"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_742;method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V"
      )},
      cancellable = true
   )
   public void onMoveHook(MovementType movementType, Vec3d movement, CallbackInfo ci) {
      EventWorldChange event = new EventWorldChange(movement);
      event.hook();
      double d = this.getX();
      double e = this.getZ();
      super.move(movementType, event.getMovement());
      this.autoJump((float)(this.getX() - d), (float)(this.getZ() - e));
      ci.cancel();
   }
}
