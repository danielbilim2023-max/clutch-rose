package dev.clutch.module;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.satoshi.Animation;
import dev.clutch.utils.animation.satoshi.ep;

@Environment(EnvType.CLIENT)
public enum Category {
   MOVEMENT("Movement", "H"),
   PLAYER("Donut", "N"),
   OTHER("Misc", "L"),
   COMBAT("Combat", "B"),
   RENDER("Render", "Q");

   private final String name;
   private final String f193;
   public Animation alphaS2;
   public dev.clutch.utils.animation.Animation animation;
   public Animation alphaS = new ep(300, 1.0);

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   private Category(final String name, final String icon) {
      this.alphaS2 = new ep(300, 1.0);
      this.animation = new dev.clutch.utils.animation.Animation();
      this.name = name;
      this.f193 = icon;
   }

   @Generated
   public dev.clutch.utils.animation.Animation getAnimation() {
      return this.animation;
   }

   @Generated
   public Animation getAlphaS() {

      return this.alphaS;
   }

   @Generated
   public String getIcon() {
      return this.f193;
   }

   @Generated
   public Animation getAlphaS2() {

      return this.alphaS2;
   }
}
