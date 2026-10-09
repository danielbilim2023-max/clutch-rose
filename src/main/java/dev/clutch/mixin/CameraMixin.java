package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.movement.Freecam;
import dev.clutch.module.impl.render.NoRender;
import dev.clutch.event.impl.EventSendPacket;
import dev.clutch.event.impl.EventRaytrace;

@Environment(EnvType.CLIENT)
@Mixin({Camera.class})
public abstract class CameraMixin {
   @Unique
   private EventRaytrace night$rotationEvent;
   @Unique
   private float night$originalYaw;
   @Unique
   private float night$originalPitch;
   @Unique
   private boolean night$inverseView;
   @Shadow
   private Vec3d pos;
   @Shadow
   @Final
   private Mutable blockPos;

   @Inject(
      method = {"method_19321"},
      at = {@At("HEAD")}
   )
   private void onUpdateHead(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci) {
      this.night$inverseView = thirdPerson && inverseView;
      if (focusedEntity != null) {
         this.night$originalYaw = focusedEntity.getYaw(tickProgress);
         this.night$originalPitch = focusedEntity.getPitch(tickProgress);
         this.night$rotationEvent = new EventRaytrace(this.night$originalYaw, this.night$originalPitch, tickProgress);
         this.night$rotationEvent.hook();
      } else {
         this.night$rotationEvent = null;
      }
   }

   @Inject(
      method = {"method_19318"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onClipToSpace(float desiredCameraDistance, CallbackInfoReturnable<Float> cir) {
      Freecam freecam = Freecam.getInstance();
      if (freecam != null && freecam.isEnabled()) {
         cir.setReturnValue(desiredCameraDistance);
         return;
      }
      NoRender noRender = NoRender.getInstance();
      if (noRender != null && noRender.isEnabled() && noRender.noCameraClip.getValue()) {
         cir.setReturnValue(desiredCameraDistance);
      }
   }

   @Shadow
   public abstract void setRotation(float v1, float v2);

   @Redirect(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19325(FF)V"
      )
   )
   private void redirectSetRotation(Camera instance, float yaw, float pitch) {
      if (this.night$rotationEvent != null
         && (this.night$rotationEvent.getYaw() != this.night$originalYaw || this.night$rotationEvent.getPitch() != this.night$originalPitch)) {
         if (this.night$inverseView) {
            this.setRotation(this.night$rotationEvent.getYaw() + 180.0F, -this.night$rotationEvent.getPitch());
         } else {
            this.setRotation(this.night$rotationEvent.getYaw(), this.night$rotationEvent.getPitch());
         }
      } else {
         this.setRotation(yaw, pitch);
      }
   }

   @Inject(
      method = {"setPos(Lnet/minecraft/util/math/Vec3d;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void posHook(Vec3d pos, CallbackInfo ci) {
      EventSendPacket event = new EventSendPacket(pos);
      event.hook();
      this.pos = pos = event.getPos();
      this.blockPos.set(pos.x, pos.y, pos.z);
      ci.cancel();
   }
}
