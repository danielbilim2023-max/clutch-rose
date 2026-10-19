package krispy.mixin;

import krispy.Krispy;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import krispy.feature.FreecamModule;
import krispy.feature.FreelookModule;

@Mixin({Camera.class})
public class CameraMixin {
   @Shadow
   private boolean thirdPerson;
   @Unique
   private float tickDelta;

   @Unique
   private static FreecamModule krispy$freecam() {
      try {
         return Krispy.INSTANCE != null && Krispy.INSTANCE.MODULE_MANAGER != null
            ? (FreecamModule)Krispy.INSTANCE.MODULE_MANAGER.getModuleByClass(FreecamModule.class)
            : null;
      } catch (Throwable var1) {
         return null;
      }
   }

   @Unique
   private static FreelookModule krispy$freelook() {
      try {
         return Krispy.INSTANCE != null && Krispy.INSTANCE.MODULE_MANAGER != null
            ? (FreelookModule)Krispy.INSTANCE.MODULE_MANAGER.getModuleByClass(FreelookModule.class)
            : null;
      } catch (Throwable var1) {
         return null;
      }
   }

   @Inject(
      method = {"update"},
      at = {@At("HEAD")}
   )
   private void onUpdateHead(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      this.tickDelta = var5;
      FreecamModule var7 = krispy$freecam();
      if (var7 != null && var7.isEnabled()) {
         var7.updateCameraMovement();
      }
   }

   @Inject(
      method = {"update"},
      at = {@At("TAIL")}
   )
   private void keepPlayerVisible(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      FreecamModule var7 = krispy$freecam();
      if (var7 != null && var7.isEnabled()) {
         this.thirdPerson = true;
      }
   }

   @ModifyArgs(
      method = {"update"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"
      )
   )
   private void update(Args var1) {
      FreecamModule var2 = krispy$freecam();
      if (var2 != null && var2.isEnabled()) {
         var1.set(0, var2.getInterpolatedX(this.tickDelta));
         var1.set(1, var2.getInterpolatedY(this.tickDelta));
         var1.set(2, var2.getInterpolatedZ(this.tickDelta));
      }
   }

   @ModifyArgs(
      method = {"update"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"
      )
   )
   private void onUpdateSetRotationArgs(Args var1) {
      FreecamModule var2 = krispy$freecam();
      if (var2 != null && var2.isEnabled()) {
         var1.set(0, (float)var2.getInterpolatedYaw(this.tickDelta));
         var1.set(1, (float)var2.getInterpolatedPitch(this.tickDelta));
      } else {
         FreelookModule var3 = krispy$freelook();
         if (var3 != null && var3.isEnabled()) {
            var1.set(0, var3.getCameraYaw());
            var1.set(1, var3.getCameraPitch());
         }
      }
   }

   @ModifyArg(
      method = {"update"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/Camera;clipToSpace(F)F"
      ),
      index = 0
   )
   private float useFreelookDistance(float var1) {
      FreelookModule var2 = krispy$freelook();
      return var2 != null && var2.isEnabled() ? var2.getDistance() : var1;
   }

   @Inject(
      method = {"clipToSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void allowFreelookThroughWalls(float var1, CallbackInfoReturnable<Float> var2) {
      FreelookModule var3 = krispy$freelook();
      if (var3 != null && var3.isEnabled() && var3.isThroughWalls()) {
         var2.setReturnValue(var1);
      }
   }
}
