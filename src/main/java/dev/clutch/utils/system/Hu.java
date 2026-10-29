package dev.clutch.utils.system;

import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

import dev.clutch.module.Category;
@Environment(EnvType.CLIENT)
public class Hu {
   private static final Map<String, String> FONT_REGISTRY = new LinkedHashMap<>();
   public static final Yt gui = m1975("icongui", "icongui");
   public static final Yt sf_regular = m1975("sf_regular", "sf_regular");
   public static final Yt inter_regular = m1975("inter_regular", "inter_regular");
   public static final Yt inter_semibold = m1975("inter_semibold", "inter_semibold");
   public static final Yt icons5 = m1975("icons5", "icons5");
   public static final Yt icons2 = m1975("icons2", "icons2");
   public static final Yt category = m1975("category", "category");
   public static final Yt icon = m1975("nightix", "nightix");
   public static final Yt sfsemi = m1975("sfsemi", "sfsemi");
   public static final Yt sf_medium = m1975("sf_medium", "sf_medium");
   public static final Yt aeonik = m1975("aeonik", "aeonik");
   public static final Yt sf_bold = m1975("sf_bold", "sf_bold");
   public static final Yt mainmenuicons = m1975("mainmenuicons", "mainmenuicon");
   public static final Yt nightix_2 = m1975("nightix_2", "nightix_2");
   /** Ported 1:1 from the display pack: exact HUD glyphs and text metrics. */
   public static final Yt phobia_icons = m1975("phobia_icons", "phobia_icons");
   public static final Yt phobia_bold = m1975("phobia_bold", "phobia_bold");

   private static Yt m1975(String name, String path) {
      FONT_REGISTRY.put(name, path);
      Yt result = new Yt(name);
      return result;
   }

   private Hu() {
   }

   public static Map<String, String> getRegistry() {
      return FONT_REGISTRY;
   }

   
}
