package dev.clutch.mixin;

import java.util.EnumMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import dev.clutch.utils.helper.Oa;
import dev.clutch.utils.helper.Pa;

@Environment(EnvType.CLIENT)
@Mixin({PlayerEntityRenderState.class})
public abstract class PlayerEntityRenderStateMixin implements Pa {
   @Unique
   private EnumMap<Oa, float[]> clutch$emotePose;

   @Override
   public EnumMap<Oa, float[]> clutch$getEmotePose() {
      return this.clutch$emotePose;
   }

   @Override
   public void clutch$setEmotePose(EnumMap<Oa, float[]> pose) {
      this.clutch$emotePose = pose;
   }
}
