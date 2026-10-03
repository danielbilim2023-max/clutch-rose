package dev.clutch.mixin;

import java.util.EnumMap;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.utils.helper.Fa;
import dev.clutch.utils.helper.Oa;
import dev.clutch.utils.helper.Pa;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({PlayerEntityModel.class})
public abstract class PlayerEntityModelMixin {
   @Inject(
      method = {"method_62110"},
      at = {@At("TAIL")}
   )
   private void clutch$applyEmotePose(PlayerEntityRenderState state, CallbackInfo AutoTool) {
      if (state instanceof Pa carrier) {
         EnumMap<Oa, float[]> pose = carrier.clutch$getEmotePose();
         if (pose != null) {
            PlayerEntityModel model = (PlayerEntityModel)(Object)this;

            for (Entry<Oa, float[]> entry : pose.entrySet()) {
               ModelPart part = switch ((Oa)entry.getKey()) {
                  case HEAD -> model.head;
                  case BODY -> model.body;
                  case RIGHT_ARM -> model.rightArm;
                  case LEFT_ARM -> model.leftArm;
                  case RIGHT_LEG -> model.rightLeg;
                  case LEFT_LEG -> model.leftLeg;
               };
               clutch$apply(part, entry.getValue());
            }
         }
      }
   }

   @Unique
   private static void clutch$apply(ModelPart part, float[] values) {
      if (part != null) {
         float x = values[Fa.POS_X.ordinal()];
         float y = values[Fa.POS_Y.ordinal()];
         float z = values[Fa.POS_Z.ordinal()];
         if (!Float.isNaN(x)) {
            part.originX = x;
         }

         if (!Float.isNaN(y)) {
            part.originY = y;
         }

         if (!Float.isNaN(z)) {
            part.originZ = z;
         }

         float pitch = values[Fa.ROT_PITCH.ordinal()];
         float yaw = values[Fa.ROT_YAW.ordinal()];
         float roll = values[Fa.ROT_ROLL.ordinal()];
         if (!Float.isNaN(pitch)) {
            part.pitch = pitch;
         }

         if (!Float.isNaN(yaw)) {
            part.yaw = yaw;
         }

         if (!Float.isNaN(roll)) {
            part.roll = roll;
         }
      }
   }
}
