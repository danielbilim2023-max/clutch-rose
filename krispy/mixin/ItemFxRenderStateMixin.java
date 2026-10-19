package krispy.mixin;

import krispy.itemfx.ItemFx;
import krispy.itemfx.ItemFxState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ItemRenderState.class})
public abstract class ItemFxRenderStateMixin implements ItemFxState {
   @Shadow
   ItemDisplayContext displayContext;
   @Shadow
   private int layerCount;
   @Shadow
   private LayerRenderState[] layers;
   @Unique
   private int krispy$fx;

   @Override
   public int krispy$fx() {
      return this.krispy$fx;
   }

   @Override
   public void krispy$setFx(int var1) {
      this.krispy$fx = var1;
   }

   @Override
   public LayerRenderState krispy$layer0() {
      return this.layers[0];
   }

   @Inject(
      method = {"clear"},
      at = {@At("HEAD")}
   )
   private void krispy$clearFx(CallbackInfo var1) {
      this.krispy$fx = 0;
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void krispy$renderFx(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, int var4, int var5, CallbackInfo var6) {
      if (this.krispy$fx != 0 && this.layerCount > 0) {
         try {
            if (ItemFx.render(this.krispy$fx, this.displayContext, this.layers[0], var1, var2, var3)) {
               var6.cancel();
            }
         } catch (Throwable var8) {
            this.krispy$fx = 0;
            System.err.println("Krispy: custom item render failed: " + var8);
         }
      }
   }
}
