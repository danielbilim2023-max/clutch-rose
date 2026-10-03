package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.PlayerInput;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventKey extends Qc {
   private PlayerInput input;

   @Generated
   public PlayerInput getInput() {

      return this.input;
   }

   @Generated
   public void setInput(PlayerInput input) {
      this.input = input;
      
   }

   public float sideways() {
      return this.input.left() ? 1.0F : (this.input.right() ? -1.0F : 0.0F);
   }

   public int forward() {
      byte result;
      if (this.input.forward()) {
         result = 1;
      } else if (this.input.backward()) {

         result = -1;
      } else {
         result = 0;
      }

      return result;
   }

   @Generated
   public EventKey(PlayerInput input) {
      this.input = input;
   }

   public void inputNone() {
      this.input = new PlayerInput(false, false, false, false, false, false, false);
   }

   public void setDirectional(boolean forward, boolean backward, boolean left, boolean right) {

      this.input = new PlayerInput(forward, backward, left, right, this.input.jump(), this.input.sneak(), this.input.sprint());
   }

   public void setJumping(boolean jump) {
      boolean temp3 = this.input.forward();
      boolean temp4 = this.input.backward();
      boolean temp5 = this.input.left();
      boolean var10006 = this.input.right();
      PlayerInput temp1 = new PlayerInput(temp3, temp4, temp5, var10006, jump, this.input.sneak(), this.input.sprint());
      this.input = temp1;

      
   }

   
}
