package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.ClickGui;
import dev.clutch.ui.menu.MenuPreferences;

@Environment(EnvType.CLIENT)
public class Tq {
   private static final String DIR = "ui/";
   private static long f1280;
   private static long f1281;

   public static void sliderGrab() {

      m1615("gui_click", 0.35F);
   }

   public static void expand(boolean opened) {
      String v4;
      if (opened) {

         v4 = "gui_module_open";
      } else {
         v4 = "gui_module_close";
      }

      m1615(v4, 0.45F);
   }

   public static void chip(int index, int total) {
      float result;
      if (total <= 1) {
         result = 0.0F;
      } else {
         result = (float)index;
         int temp1 = total - 1;

         result /= (float)temp1;
      }

      float v2 = result;

      m1616("gui_mode_multi", 0.45F, 0.95F + 0.15F * v2);
   }

   public static void bindSet() {
      m1615("gui_bind", 0.4F);
   }

   public static void editCancel() {

      m1615("gui_clear", 0.35F);
   }

   public static void erase() {
      if (m1614(f1281, -311326746045217852L + 311326746045217877L)) {
         f1281 = System.currentTimeMillis();
         m1616("gui_key_click", 0.3F, 0.88F);
      }
   }

   public static void theme(int index, int total) {
      float v2 = total <= 1 ? 0.0F : (float)index / (float)(total - 1);

      m1616("gui_theme", 0.45F, 0.95F + 0.14F * v2);
   }

   public static void close() {

      m1615("gui_close", 0.45F);
   }

   public static void editCommit() {

      m1615("gui_bind", 0.35F);
   }

   public static void sliderRelease() {

      m1616("gui_slider", 0.3F, 1.25F);
   }

   private static boolean m1614(long last, long delay) {
      long v5;
      int result = (v5 = System.currentTimeMillis() - last - delay) == 0L ? 0 : (v5 < 0L ? -1 : 1);

      return result >= 0;
   }

   public static void searchClear() {

      m1615("gui_clear", 0.4F);

      
   }

   public static void bindReset() {

      m1615("gui_clear", 0.4F);
   }

   public static void button() {
      String result = "gui_open_button";

      m1615(result, 0.4F);
   }

   private static void m1616(String name, float volume, float pitch) {
      if (!soundsEnabled()) return;
      GuiAudio.play(DIR + name, volume * soundVolume(), pitch);
   }

   public static void colorTick(float percent) {
      if (m1614(f1280, 3567726959796513762L + -3567726959796513734L)) {
         f1280 = System.currentTimeMillis();
         float temp4 = Math.max(0.0F, Math.min(1.0F, percent));

         m1616("gui_slider", 0.3F, 0.9F + 0.35F * temp4);
      }
   }

   public static void bindStart() {
      m1615("gui_binding", 0.45F);
      
   }

   public static void toggle(boolean value) {
      String result;
      if (value) {
         result = "gui_boolean_enable";
      } else {
         int temp1 = 1746824509;

         result = StrDec.d("+RgqjUl3oSvR5jeXpVvXHCjVUg==", temp1);
      }

      m1615(result, 0.4F);
   }

   public static void sliderTick(float percent) {

      if (m1614(f1280, -1662669361348275224L + 1662669361348275246L)) {
         f1280 = System.currentTimeMillis();

         m1616("gui_slider", 0.35F, 0.9F + 0.35F * Math.max(0.0F, Math.min(1.0F, percent)));
      }
   }

   public static void scroll() {
      if (m1614(f1280, 8569784422328235068L + -8569784422328235013L)) {
         f1280 = System.currentTimeMillis();
         m1615("gui_scroll", 0.35F);
      }
   }

   public static void category(int index, int total) {

            float v2 = total <= 1 ? 0.0F : (float)index / (float)(total - 1);
      String result = "gui_category";

      m1616(result, 0.45F, 0.97F + 0.08F * v2);
   }

   private static void m1615(String name, float volume) {
      if (!soundsEnabled()) return;
      GuiAudio.play(DIR + name, volume * soundVolume());
   }

   /**
    * Plays a bundled {@code ui/} sample by name. Used by the macOS desktop,
    * which ships its own set of near-imperceptible system tones.
    */
   public static void ui(String name, float volume, float pitch) {
      if (!soundsEnabled()) return;
      GuiAudio.play(DIR + name, volume * soundVolume(), pitch);
   }

   public static void chipMulti(boolean value) {
      String result;
      if (value) {
         result = "gui_boolean2_enable";
      } else {

         result = "gui_boolean2_disable";
      }

      m1615(result, 0.4F);
      
   }

   public static void deny() {
      if (soundsEnabled()) GuiAudio.play(DIR + "gui_deny", 0.55F * soundVolume());
   }

   private static boolean soundsEnabled() {
      try {
         if (!MenuPreferences.sounds()) return false;
         ClickGui module = Client.get().moduleManager().get(ClickGui.class);
         return module == null || module.sound == null || module.sound.getValue();
      } catch (Exception ignored) {
         return true;
      }
   }

   private static float soundVolume() {
      try {
         ClickGui module = Client.get().moduleManager().get(ClickGui.class);
         return module == null || module.soundVolume == null ? 1.0F : module.soundVolume.getValue() / 100.0F;
      } catch (Exception ignored) {
         return 1.0F;
      }
   }

   public static void type() {
      boolean result = m1614(f1281, -505556471894276333L + 505556471894276358L);

      if (result) {
         f1281 = System.currentTimeMillis();
         String v3 = "gui_key_click";
         double temp3 = Math.random() * 0.12F - 0.06F;

         m1616(v3, 0.35F, 1.0F + (float)temp3);
      }
   }

   public static void open() {

      m1615("gui_open", 0.45F);
   }

   public static void editStart() {
      m1615("gui_click", 0.4F);

      
   }

   public static void editor() {

      m1615("gui_module_open", 0.4F);
   }

   public static void picker(boolean opened) {
      String result;
      if (opened) {
         result = "gui_multi_open";
      } else {

         result = "gui_multi_close";
      }

      m1615(result, 0.4F);
   }

   
}
