package dev.clutch.utils.misc;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@Environment(EnvType.CLIENT)
public class Oq {
   private static final List<Oq.Pq> entries = new ArrayList<>();

   public static void send(String text, Oq.Qq type, Identifier texture, long ms) {

      add(text, type, null, texture, null, ms);
   }

   public static void send(String text, Oq.Qq type, Identifier texture) {

      add(text, type, null, texture, null, -5806241729028253041L + 5806241729028256041L);
   }

   public static void send(String text) {

      add(text, Oq.Qq.INFO, null, null, null, -5188614054444044406L + 5188614054444047406L);
   }

   public static void send(String text, Oq.Qq type, String glyph, long ms) {
      add(text, type, glyph, null, null, ms);
      
   }

   public static void send(String text, Oq.Qq type, String glyph) {

      long v6 = 6433714409658919558L + -6433714409658916558L;

      add(text, type, glyph, null, null, v6);
   }

   public static void send(String text, Oq.Qq type, long ms) {

      add(text, type, null, null, null, ms);
   }

   public static void send(String text, Oq.Qq type, ItemStack item, long ms) {
      int v5 = 141123551;
      add(text, type, null, null, item, ms);
   }

   public static void send(String text, Oq.Qq type, ItemStack item) {

      add(text, type, null, null, item, 6523837450566461252L + -6523837450566458252L);
   }

   public static void send(String text, Oq.Qq type) {

      long temp5 = 6531463129147555173L + -6531463129147552173L;

      add(text, type, null, null, null, temp5);
   }

   public static List<Oq.Pq> entries() {

      return entries;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy SettingVisibility the class file (if you have the rights to distribute it!)
   private static void add(String text, Oq.Qq type, String glyph, Identifier texture, ItemStack item, long ms) {
      List v7 = entries;
      synchronized (entries){} // $VF: monitorenter 

      try {
         List v14 = entries;
         Oq.Pq temp1 = new Oq.Pq(text, type, glyph, texture, item, ms);
         v14.add(temp1);
         // $VF: monitorexit
      } finally {
         // $VF: monitorexit
      }
   }

   @Environment(EnvType.CLIENT)
   public static class Pq {
      public final Oq.Qq type;
      public final String iconGlyph;
      public boolean removing;
      private final long created;
      public final Identifier effectTexture;
      public final String text;
      private final long duration;
      public final ItemStack itemStack;
      public final Animation anim = new Animation();

      public boolean isExpired() {
         long result = System.currentTimeMillis();
         int v2 = 1751930919;
         int temp1 = v2 * (v2 + 1);

         result -= this.created;

         return result >= this.duration;
      }

      Pq(String text, Oq.Qq type, String iconGlyph, Identifier effectTexture, ItemStack itemStack, long duration) {
         this.removing = false;
         this.created = System.currentTimeMillis();
         this.text = text;
         this.type = type;
         this.iconGlyph = iconGlyph;
         this.effectTexture = effectTexture;
         this.itemStack = itemStack;
         this.duration = duration;
      }

      
   }

   @Environment(EnvType.CLIENT)
   public static enum Qq {
      INFO,
      WARNING,
      MODULE,
      EFFECT;
   }
}
