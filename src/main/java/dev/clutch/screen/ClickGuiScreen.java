package dev.clutch.screen;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import dev.clutch.notification.INotification;
import dev.clutch.notification.NotificationTask;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BlockSelectionSetting;
import dev.clutch.module.setting.EnchantSelectionSetting;
import dev.clutch.module.setting.ItemSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Sq;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Tq;
import dev.clutch.utils.misc.Uf;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.ChatUtil;
import dev.clutch.module.impl.render.Optimization;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.client.option.CloudRenderMode;
import dev.clutch.manager.Theme;
import dev.clutch.module.impl.render.ClickGui;
import dev.clutch.theme.xo;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.animation.satoshi.Animation;
import dev.clutch.utils.animation.satoshi.cp;
import dev.clutch.utils.animation.satoshi.ep;
import dev.clutch.utils.render.ct;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.et;
import dev.clutch.utils.render.fs;
import dev.clutch.utils.render.gs;
import dev.clutch.utils.render.qs;
import dev.clutch.utils.render.ss;
import dev.clutch.utils.render.ur;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.render.wr;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.SoundUtil;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.GuiFonts;
import dev.clutch.utils.system.Yt;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.motion.SpringValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.lwjgl.glfw.GLFW;

import dev.clutch.module.impl.render.Particles;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.impl.movement.AirStuck;
import dev.clutch.notification.Notification;
import dev.clutch.manager.DiscordManager;
@Environment(EnvType.CLIENT)
public class ClickGuiScreen extends Screen implements IMinecraft {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/ClickGuiScreen");
   private final GuiCheckBox f1139;
   public static Animation animation14 = new ep(300, 1.0);
   private final fs f1168;
   private int f1145;
   private final HashMap<String, Animation> f1167;
   double lastMouseY;
   private boolean spatialRender;
   private boolean spatialInput;
   private float spatialMouseX;
   private float spatialMouseY;
   private float spatialCanvasWidth;
   private float spatialCanvasHeight;
   private float spatialPanelX;
   private float spatialPanelY;
   private float spatialPanelWidth;
   private float spatialPanelHeight;
   private float f1149;
   private float f1140;
   private final Animation f1166;
   private int f1158;
   public static Animation animCategoryReset = new ep(300, 1.0);
   private long f1175;
   private SettingVisibility f1153;
   private float f1143;
   public Module select;
   public static final Animation animThemeMenu = new ep(250, 1.0);
   private final IdentityHashMap<Module, Animation> f1182;
   public static Animation animation4 = new ep(300, 1.0);
   private final ct f1170;
   public static Animation animation2 = new ep(300, 1.0);
   private SliderSetting f1152;
   public static Theme preSelectedTheme;
   boolean exit = false;
   public static Animation animUserInfo = new ep(300, 1.0);
   private final HashMap<String, float[]> f1177;
   private Module f1154;
   public dev.clutch.utils.animation.Animation glomalAnim = new dev.clutch.utils.animation.Animation();
   public Category active;
   private String activeConfig = null;
   private String lastLoadedConfig = null;
   private String pageTextFocus;
   private String configNameDraft = "";
   private String configFilter = "";
   private List<String> configListSnapshot = List.of();
   private long configListRefreshAt;
   private String selectedConfig;
   private String selectedConfigSummary;
   private String pendingConfigDelete;
   private boolean renamingConfig;
   private String configFeedback = "";
   private long configFeedbackUntil;
   private String themeNameDraft = "";
   private String selectedPaletteName;
   private String pendingPaletteDelete;
   private String keybindFilter = "";
   private Module selectedBindModule;
   private boolean awaitingBind;
   private int optimizationPreset = -1;
   private static ParticlesMode savedParticles = null;
   private static GraphicsMode savedGraphics = null;
   private static CloudRenderMode savedClouds = null;
   private static Boolean savedAo = null;
   private static Boolean savedShadows = null;
   private static Integer savedBlend = null;
   private final IdentityHashMap<Module, Long> f1181;
   private final Animation f1165;
   private long f1174;
   private final Animation f1164;
   public static Animation animation1 = new ep(300, 1.0);
   private static String f1162 = "";
   private String matchCacheQuery;
   private Category matchCacheCategory;
   private List<Module> matchCache;
   private String keybindFilterCacheKey;
   private List<Module> keybindFilterCache;
   private int paletteCacheSize = -1;
   private List<dev.clutch.theme.Theme> paletteCache;
   private static final long THEME_WAVE_MS = 650L;
   private static final float GUI_BASE_WIDTH = 740.0F;
   private static final float GUI_BASE_HEIGHT = 450.0F;
   private static final float GUI_SIDEBAR_WIDTH = 148.0F;
   private static final float GUI_SIDEBAR_COLLAPSED = 52.0F;
   private static final float GUI_CONTENT_WIDTH = 568.0F;
   private static final float GUI_GUTTER = 8.0F;
   private static final float GUI_OUTER_INSET = 8.0F;
   private static final String[] SETTINGS_SECTION_NAMES = {"Layout", "Motion", "Surface", "Interaction"};
   private static final Map<String, String> SETTING_HELP = Map.ofEntries(
      Map.entry("GUI font", "Applies to menu text and the theme editor."),
      Map.entry("Module layout", "Compact cards or expanded cards with more room."),
      Map.entry("Size", "Scales the entire menu, including mouse hit targets."),
      Map.entry("Single category", "Show modules from the selected category."),
      Map.entry("Smooth animations", "Animate navigation icons and hover feedback."),
      Map.entry("Effects", "Decorative particles behind the menu."),
      Map.entry("Blur strength", "Amount of world blur behind the glass."),
      Map.entry("Glow brightness", "Intensity of the menu's edge glow."),
      Map.entry("Glass distortion", "Refract the world around the glass edges."),
      Map.entry("Interface sounds", "Play feedback for menu actions."),
      Map.entry("Sound volume", "Volume of menu sounds, independent of game audio."),
      Map.entry("Open custom theme editor", "Edit and save your active custom palette."),
      Map.entry("Menus & wallpapers", "Choose menu scenes, sound feedback and reduced motion.")
   );
   private final float[] pageHoverAmounts = new float[5];
   private long pageMotionTime;
   private String pageTooltip;
   private float pageScrollTop = Float.NaN;
   private float pageScrollHeight;
   private final Map<String, Float> pageHoverAnim = new HashMap<>();
   private static final float PAGE_HEADER_H = 40.0F;
   // Cached page geometry: written each frame by the render pass, consumed by the click handlers.
   private float optListTop, optCardH, optCardGap;
   private float cfgSearchY, cfgSearchH, cfgNameY, cfgNameH, cfgActionsY, cfgActionH, cfgActionW, cfgActionGap, cfgListY, cfgRowH;
   private float kbSearchY, kbSearchH, kbTargetY, kbKeysY, kbKeyH, kbKeyGap, kbListY, kbRowH;
   private float thNameY, thNameH, thNewX, thNewW, thEditX, thEditW, thStylesY, thCardW, thCardH, thCardGap;
   private float thPalY, thPalW, thPalH, thPalGap;
   private static final String[][] SETTINGS_SECTION_KEYS = {
      {"Menu style", "Module layout", "GUI font", "Size", "Single category"},
      {"Smooth animations", "Effects"},
      {"Blur strength", "Glow brightness", "Glass distortion"},
      {"Interface sounds", "Sound volume", "Open custom theme editor", "Menus & wallpapers"}
   };
   private final HashMap<String, Float> f1176;
   private boolean f1161;
   private final IdentityHashMap<Setting<?>, Animation> f1183;
   public static boolean searchActive = false;
   double lastMouseX;
   private final List<ClickGuiScreen.lo> f1173;
   private final IdentityHashMap<Setting<?>, float[]> f1184;
   public static Theme selectedTheme;
   private float f1159;
   private Tf f1157;
   private float f1147;
   private float f1148;
   private float f1144;
   private long f1163;
   public static Animation animation3 = new ep(300, 1.0);
   private String avatarLogState;
   private String f1179;
   private final ur f1169;
   private static final int SEARCH_LIMIT = 24;
   private float f1151;
   private StringSetting f1155;
   private final gs f1172;
   private boolean f1141;
   private final Map<Setting<?>, Boolean> f1178;
   public static float S = 1.0F;
   public static boolean themeMenuOpen = false;
   private String f1156;
   private float f1160;
   private final qs f1171;
   public static Theme[] themes;
   private float f1150;
   private long f1142;
   private float f1146;
   private float scrollBarX;
   private float scrollBarY;
   private float scrollBarHeight;
   private float scrollThumbHeight;
   private boolean scrollBarDragging;
   private static final Category[] NAV_CATEGORIES = {Category.COMBAT, Category.MOVEMENT, Category.PLAYER, Category.RENDER, Category.OTHER};
   private static final String[] NAV_PAGES = {"Optimization", "Settings", "Configs", "Themes", "Keybinds"};
   private static final GuiIcons.Icon[] NAV_ICONS = {
      GuiIcons.Icon.COMBAT, GuiIcons.Icon.MOVEMENT, GuiIcons.Icon.DONUT, GuiIcons.Icon.RENDER, GuiIcons.Icon.MISC,
      GuiIcons.Icon.OPTIMIZATION, GuiIcons.Icon.SETTINGS, GuiIcons.Icon.CONFIGS, GuiIcons.Icon.THEMES, GuiIcons.Icon.KEYBINDS
   };
   private final SpringValue sidebarSpring = new SpringValue(0.0);
   private final Map<GuiIcons.Icon, GuiIcons.Motion> iconMotions = new java.util.EnumMap<>(GuiIcons.Icon.class);
   private final IdentityHashMap<Module, GuiIcons.Motion> moduleExpandIconMotions = new IdentityHashMap<>();
   private final IdentityHashMap<Module, GuiIcons.Motion> moduleInfoIconMotions = new IdentityHashMap<>();
   private final float[] navigationHover = new float[10];
   private final GuiIcons.Motion[] optimizationIconMotions = {new GuiIcons.Motion(), new GuiIcons.Motion(), new GuiIcons.Motion()};
   private long sidebarFrameNanos, sidebarLeaveNanos;
   private float sidebarExpansion, sidebarDelta;
   private float sidebarX, sidebarY, sidebarWidth, sidebarHeight;
   private boolean sidebarPinned;
   private float contentX, contentY, contentWidth, contentHeight;
   private boolean layoutReady;

   private void m1394(int screenWidth, int screenHeight) {
      if (System.currentTimeMillis() - this.f1174 >= this.f1175) {

         this.f1174 = System.currentTimeMillis();
         this.f1175 = -2540303484785464066L + 2540303484785464136L + (long)(Math.random() * 90.0);

         if (this.f1173.size() <= 60) {
            this.f1173.add(new ClickGuiScreen.lo((float)(Math.random() * (double)screenWidth), (float)(Math.random() * (double)screenHeight)));
         }
      }
   }

   private float m1398(Yt font, String desc) {
      float v3 = S;
      Float result = this.f1176.computeIfAbsent(font.getName() + "_" + desc + "_" + v3, d -> {
         int v3x = -471376899;
         int temp4 = v3x + 1;

         return font.getWrappedHeight(desc, 125.0F * S, 6.0F * S);
      });

      return result;
   }

   public void removed() {
      NotificationTask.closeAll();

      super.removed();
   }

   private float m1413(Module f, float innerW, Yt draw) {
      float v4 = 0.0F;
      Iterator v5 = f.getSettings().iterator();

      while (v5.hasNext()) {

         Setting v6 = (Setting)v5.next();

         v4 += this.m1412(f, v6, innerW, draw);
      }

      return v4 > 0.0F ? v4 + 8.0F * S : 0.0F;
   }

   private void m1430() {
      if (!f1162.isEmpty()) {
         f1162 = "";

         this.m1428();
      }
   }

   private void m1438(float mainX, float mainY, float wMain, float globalAnim, double mouseX, double mouseY, Yt draw, Yt regular) {
      animThemeMenu.setDirection(themeMenuOpen ? cp.FORWARDS : cp.BACKWARDS);
      float v11 = animThemeMenu.getOutput();
      float v12 = 16.0F * S;
      float menuHeight = v12 + 16.0F * S * v11;
      float v13 = mainY + 5.5F * S;
      float v14 = mainX + wMain - 14.0F * S;
      float v15 = 54.0F * S;
      float v16 = 200.0F * S;
      float v17 = v15 + (v16 - v15) * v11;
      float v18 = v14 - v17;
      vs.ys.glow(v18, v13, v17, menuHeight, Up.getColor(0, 0.18F * globalAnim), 5.0F * S, 8.0F, 1.0F);
      if (!this.spatialRender) {
         vs.ws.blur(v18, v13, v17, menuHeight, globalAnim, 5.0F * S, Up.multAlpha(Up.multDark(Up.background(), 0.7F), globalAnim));
      }
      vs.ys.rect(
         v18,
         v13,
         v17,
         menuHeight,
         Up.getColor(20, 18, 28, (int)(110.0F * globalAnim)),
         5.0F * S
      );
      vs.ys.outline(v18, v13, v17, menuHeight, 0.5F * S, Up.replAlpha(Up.client(), (0.35F + 0.35F * v11) * globalAnim), 5.0F * S);
      dt.enable(v18 - 1.0F * S, v13 - 1.0F * S, v17 + 2.0F * S, menuHeight + 2.0F * S, 2.0F);
      if (v11 > 0.05F) {
         float v19 = v11 * globalAnim;
         float v20 = v18 + 6.0F * S;
         float v21 = 3.0F * S;
         float v22 = 12.0F * S;

         for (int v23 = 0; v23 < themes.length; v23++) {
            Theme v24 = themes[v23];
            float v25 = v20 + (float)v23 * (v22 + v21);
            float v26 = v25 + v22 / 2.0F;
            float v27 = v13 + v12 / 2.0F;
            float v28 = 4.2F * S;
            boolean v29 = v24 == selectedTheme;
            boolean v30 = PacketUtil.isHovered((float)mouseX, (float)mouseY, v25 - 1.0F * S, v13 + 1.0F * S, v22 + 2.0F * S, v12 - 2.0F * S);
            if (v29) {
               float result = v26 - v28 - 2.5F * S;
               float temp1 = v27 - v28 - 2.5F * S;

               vr.glow(
                  result,
                  temp1,
                  (v28 + 2.5F * S) * 2.0F,
                  (v28 + 2.5F * S) * 2.0F,
                  Up.replAlpha(v24.getClient(), 0.55F * v19),
                  v28 + 2.5F * S,
                  3.0F * S,
                  0.8F
               );
               vs.ys.outline(
                  v26 - v28 - 1.8F * S,
                  v27 - v28 - 1.8F * S,
                  (v28 + 1.8F * S) * 2.0F,
                  (v28 + 1.8F * S) * 2.0F,
                  0.8F * S,
                  Up.replAlpha(v24.getClient(), 0.95F * v19),
                  v28 + 1.8F * S
               );
               vs.ys.rect(v26 - v28, v27 - v28, v28 * 2.0F, v28 * 2.0F, Up.replAlpha(v24.getClient(), v19), v28);
               vs.ys.rect(v26 - 1.2F * S, v27 - 1.2F * S, 2.4F * S, 2.4F * S, Up.getColor(255, v19), 1.2F * S);
            } else {
               if (v30) {
                  vr.glow(
                     v26 - v28 - 1.5F * S,
                     v27 - v28 - 1.5F * S,
                     (v28 + 1.5F * S) * 2.0F,
                     (v28 + 1.5F * S) * 2.0F,
                     Up.replAlpha(v24.getClient(), 0.4F * v19),
                     v28 + 1.5F * S,
                     2.0F * S,
                     0.7F
                  );
                  vs.ys.outline(
                     v26 - v28 - 1.2F * S,
                     v27 - v28 - 1.2F * S,
                     (v28 + 1.2F * S) * 2.0F,
                     (v28 + 1.2F * S) * 2.0F,
                     0.5F * S,
                     Up.getColor(255, (int)(180.0F * v19)),
                     v28 + 1.2F * S
                  );
                  String v31 = v24.getName();
                  this.f1179 = "Theme: " + v31;
               }

               vs.ys.rect(v26 - v28, v27 - v28, v28 * 2.0F, v28 * 2.0F, Up.replAlpha(v24.getClient(), (v30 ? 1.0F : 0.85F) * v19), v28);
            }
         }

         float v38 = v20 + (float)themes.length * (v22 + v21) + 2.0F * S;
         vs.ys.rect(v38, v13 + 3.5F * S, 0.5F * S, v12 - 7.0F * S, Up.getColor(255, (int)(25.0F * v19)), 0.25F * S);
         float v39 = v38 + 4.0F * S;
         float v40 = 44.0F * S;
         boolean v41 = PacketUtil.isHovered((float)mouseX, (float)mouseY, v39, v13 + 2.0F * S, v40, v12 - 4.0F * S);
         vs.ys.rect(v39, v13 + 2.0F * S, v40, v12 - 4.0F * S, Up.replAlpha(Up.client(), (v41 ? 0.3F : 0.15F) * v19), 3.5F * S);
         vs.ys.outline(v39, v13 + 2.0F * S, v40, v12 - 4.0F * S, 0.4F * S, Up.replAlpha(Up.client(), (v41 ? 0.9F : 0.35F) * v19), 3.5F * S);
         this.icon(GuiIcons.Icon.EDIT, v39 + 4.0F * S, v13 + 3.0F * S, 7.0F * S, Up.replAlpha(Up.client(), v19), v41);
         GuiFonts.bold().draw("Editor", v39 + 13.0F * S, v13 + 4.2F * S, 5.2F * S, Up.getColor(255, (v41 ? 1.0F : 0.85F) * v19));
         float v42 = v39 + v40 + 4.0F * S;
         float v43 = 12.0F * S;
         boolean v44 = PacketUtil.isHovered((float)mouseX, (float)mouseY, v42, v13 + 2.0F * S, v43, v12 - 4.0F * S);
         vs.ys.rect(
            v42,
            v13 + 2.0F * S,
            v43,
            v12 - 4.0F * S,
            Up.getColor(255, (int)((float)(v44 ? 25 : 10) * v19)),
            3.5F * S
         );
         this.icon(GuiIcons.Icon.CLOSE, v42 + 2.5F * S, v13 + 4.0F * S, 7.0F * S, Up.getColor(255, (v44 ? 0.95F : 0.45F) * v19), v44);
         float layoutY = v13 + v12 + 1.0F * S;
         float layoutX = v18 + 6.0F * S;
         float layoutW = v17 - 12.0F * S;
         float optionGap = 4.0F * S;
         float optionW = (layoutW - optionGap) / 2.0F;
         ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
         String activeLayout = clickGui == null ? "Compact" : clickGui.moduleLayout.getValue();
         String[] layoutNames = new String[]{"Compact", "Expanded"};
         for (int i = 0; i < layoutNames.length; i++) {
            float optionX = layoutX + i * (optionW + optionGap);
            float optionY = layoutY + 2.0F * S;
            boolean selected = layoutNames[i].equalsIgnoreCase(activeLayout);
            boolean hovered = PacketUtil.isHovered((float)mouseX, (float)mouseY, optionX, optionY, optionW, 10.0F * S);
            vs.ys.rect(optionX, optionY, optionW, 10.0F * S,
               Up.replAlpha(selectedTheme.getClient(), (selected ? 0.30F : hovered ? 0.16F : 0.07F) * v19), 3.0F * S);
            if (selected) {
               vs.ys.outline(optionX, optionY, optionW, 10.0F * S, 0.45F * S,
                  Up.replAlpha(selectedTheme.getClient(), 0.65F * v19), 3.0F * S);
            }
            regular.drawCentered(layoutNames[i], optionX + optionW / 2.0F, optionY + 2.0F * S, 5.2F * S,
               Up.getColor(255, (selected ? 0.95F : hovered ? 0.75F : 0.5F) * v19));
         }
      }

      if (v11 < 0.95F) {
         float v34 = (1.0F - v11) * globalAnim;
         float v35 = 3.5F * S;
         float v36 = v18 + 9.0F * S;
         float v37 = v13 + v12 / 2.0F;
         vr.glow(
            v36 - v35 - 1.0F * S,
            v37 - v35 - 1.0F * S,
            (v35 + 1.0F * S) * 2.0F,
            (v35 + 1.0F * S) * 2.0F,
            Up.replAlpha(selectedTheme.getClient(), 0.45F * v34),
            v35 + 1.0F * S,
            2.0F * S,
            0.7F
         );
         float v45 = v36 - v35;
         float v46 = v37 - v35;
         float temp2 = v35 * 2.0F;
         float temp3 = v35 * 2.0F;

         vs.ys.rect(v45, v46, temp2, temp3, Up.replAlpha(selectedTheme.getClient(), v34), v35);
         regular.draw(selectedTheme.getName(), v18 + 17.0F * S, v13 + 4.5F * S, 5.8F * S, Up.getColor(255, 0.88F * v34));
         this.icon(GuiIcons.Icon.CHEVRON_DOWN, v14 - 11.0F * S, v13 + 3.5F * S, 8.0F * S, Up.getColor(255, 0.45F * v34), false);
      }

      dt.disable();
   }

   private void m1432(float ox, float oy, int toColor) {
      this.f1143 = ox;
      this.f1144 = oy;
      this.f1145 = toColor;
      this.f1142 = System.currentTimeMillis();
      this.f1141 = true;
      int temp1 = 650;

      animation14.setDuration(temp1);
      animation14.reset();
   }

   /**
    * Draws a module name, colouring the searched substring with the client accent so matches
    * stand out. Falls back to the normal (optionally fading) draw when there is no active match.
    */
   private void drawModuleName(Module f, Yt draw, float x, float y, float maxWidth, int color, float size, boolean fade) {
      String name = f.getBigName();
      if (name == null) {
         return;
      }
      String needle = this.m1424();
      int index = needle.isEmpty() ? -1 : name.toLowerCase(java.util.Locale.ROOT).indexOf(needle);
      if (index < 0) {
         if (fade && maxWidth > 0.0F) {
            draw.drawFadingText(name, x, y, maxWidth, color, size);
         } else {
            draw.draw(name, x, y, size, color);
         }
         return;
      }
      int alpha = color >>> 24;
      int accent = (alpha << 24) | (Up.client() & 0x00FFFFFF);
      String before = name.substring(0, index);
      String match = name.substring(index, index + needle.length());
      String after = name.substring(index + needle.length());
      float cursor = x;
      if (!before.isEmpty()) {
         draw.draw(before, cursor, y, size, color);
         cursor += draw.getWidth(before, size);
      }
      draw.draw(match, cursor, y, size, accent);
      cursor += draw.getWidth(match, size);
      if (!after.isEmpty()) {
         draw.draw(after, cursor, y, size, color);
      }
   }

   private void m1416(Module f, float cx, float cy, float colW, float globalAnim, Yt draw, Yt regular, float clipTop, float clipBottom) {
      float v10 = this.m1414(f, colW, draw);
      float moduleRowH = (this.isExpandedModuleLayout() ? 34.0F : 22.0F) * S;
      float contentOffset = this.isExpandedModuleLayout() ? 6.0F * S : 0.0F;
      Animation result = f.getAnimation16();

      result.setDirection(f.isEnabled() ? cp.FORWARDS : cp.BACKWARDS);
      float v11 = f.getAnimation16().getOutput();
      boolean v12 = cy + moduleRowH >= clipTop - 4.0F * S && cy <= clipBottom + 4.0F * S;
      boolean v13 = v12 && PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, cx, cy, colW, moduleRowH);
      f.getAnimation12().setDirection(v13 ? cp.FORWARDS : cp.BACKWARDS);
      float v14 = f.getAnimation12().getOutput();
      f.animation1.setDirection(f == this.select ? cp.FORWARDS : cp.BACKWARDS);
      float v15 = f.animation1.getOutput();
      long v16 = this.f1181.getOrDefault(f, Long.valueOf(0L));
      long v18 = System.currentTimeMillis() - v16;
      float v20 = v18 < -5288449316209867024L + 5288449316209867724L ? 1.0F - (float)v18 / 700.0F : 0.0F;
      if (v20 > 0.001F) {
         v20 = (float)Math.sin((double)v20 * Math.PI / 2.0);
         if (v18 < -131469113555985606L + 131469113555985886L) {
            float v21 = (float)(Math.sin((double)((float)v18 * 0.045F)) * 2.5 * (double)S * (double)v20);
            cx += v21;
         }
      }

      vs.ys.glow(cx, cy, colW, v10, Up.getColor(0, 0.05F * globalAnim), 7.0F * S, 8.0F, 1.0F);
      vs.ys.rect(cx, cy, colW, v10, Up.getColor(255, (int)((10.0F + 14.0F * v11 + 8.0F * v14) * globalAnim)), 7.0F * S);
      if (v20 > 0.01F) {
         int v46 = Up.getColor(255, 55, 55, (int)(245.0F * v20 * globalAnim));
         vs.ys.outline(cx, cy, colW, v10, 0.8F * S, v46, 7.0F * S);
         vs.ys.glow(cx, cy, colW, v10, Up.replAlpha(v46, 0.45F * v20 * globalAnim), 7.0F * S, 10.0F, 1.0F);
      } else if (v15 > 0.01F) {
         vs.ys.outline(cx, cy, colW, v10, 0.5F * S, Up.replAlpha(Up.client(), 0.35F * globalAnim * v15), 7.0F * S);
      }

      float v47 = cx + colW - 8.0F * S;
      // The chevron is drawn on every row for a consistent look; it only rotates
      // (and the settings panel only opens) when the module actually has settings.
      float v22 = this.m1404(f);
      // Smooth rotation: 0 = pointing right (collapsed), Ï€/2 = pointing down (expanded)
      // v22 goes 0â†’1 as the panel opens, so angle sweeps 0â†’90Â°
      float expandChevronAngle = v22 * (float)(Math.PI / 2.0);
      float expandX = v47 - 7.0F * S;
      float expandY = cy + 7.0F * S + contentOffset;
      GuiIcons.drawChevron(expandX, expandY, 8.0F * S,
         Up.getColor(255, (0.35F + 0.4F * v22) * globalAnim), expandChevronAngle - (float)(Math.PI / 2.0));

      v47 -= 12.0F * S;
      float v51 = 22.0F * S;
      float v52 = 11.0F * S;
      this.m1415(v47 - v51, cy + 5.5F * S + contentOffset, v51, v52, v11, v14, globalAnim);
      v47 -= v51 + 5.0F * S;
      float v25 = 11.0F * S;
      float v26 = v47 - v25;
      float v27 = cy + 5.5F * S + contentOffset;
      boolean v28 = v12
         && PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, v26 - 2.0F * S, v27 - 2.0F * S, v25 + 4.0F * S, v25 + 4.0F * S);
      if (v28) {
         this.f1179 = f.getDesc();
      }

      vr.glow(v26, v27, v25, v25, Up.replAlpha(Up.client(), (v28 ? 0.45F : 0.2F) * globalAnim), v25 / 2.0F, 3.0F, 0.8F);
      vs.ys.rect(v26, v27, v25, v25, Up.getColor(255, (int)(18.0F * globalAnim)), v25 / 2.0F);
      vr.outline(
         v26,
         v27,
         v25,
         v25,
         0.5F * S,
         v28 ? Up.replAlpha(Up.client(), 0.9F * globalAnim) : Up.getColor(255, (int)(65.0F * globalAnim)),
         v25 / 2.0F
      );
      ClickGui guiSettings = Client.get().moduleManager().get(ClickGui.class);
      GuiIcons.draw(GuiIcons.Icon.INFO, v26 + 1.0F * S, v27 + 1.0F * S, 9.0F * S,
         Up.getColor(255, (v28 ? 0.9F : 0.45F) * globalAnim),
         this.moduleInfoIconMotions.computeIfAbsent(f, ignored -> new GuiIcons.Motion()), v28,
         guiSettings == null || guiSettings.smoothAnimations.getValue());
      v47 = v26 - 5.0F * S;
      boolean v29 = this.f1154 == f;
      float v30 = v47 - (cx + 8.0F * S) - 4.0F * S;
      if (f.getKey() > 0 || v29) {
         String v31 = v29 ? "..." : SoundUtil.keyName(f.getKey()).replace("NONE", "n/a");
         float v32 = draw.getWidth(v31, 5.5F * S) + 10.0F * S;
         float v33 = v47 - v32;
         vs.ys.rect(v33, cy + 6.0F * S + contentOffset, v32, 10.0F * S, Up.getColor(255, (int)(14.0F * globalAnim)), 3.0F * S);
         if (v29) {
            vs.ys.outline(v33, cy + 6.0F * S + contentOffset, v32, 10.0F * S, 0.5F * S, Up.replAlpha(Up.client(), globalAnim), 3.0F * S);
         }

         regular.drawCentered(v31, v33 + v32 / 2.0F, cy + 7.5F * S + contentOffset, 5.5F * S, Up.getColor(255, 0.6F * globalAnim));
         v30 = v33 - (cx + 8.0F * S) - 4.0F * S;
      }

      int nameColor = Up.getColor(255, globalAnim * (0.55F + 0.37F * Math.max(v11, v14)));
      if (v30 > 20.0F * S) {
         this.drawModuleName(f, draw, cx + 8.0F * S, cy + 6.5F * S + contentOffset, v30, nameColor, 7.0F * S, true);
      } else {
         this.drawModuleName(f, draw, cx + 8.0F * S, cy + 6.5F * S + contentOffset, 0.0F, nameColor, 7.0F * S, false);
      }

      if (!(v22 <= 0.005F)) {
         float v53 = cy + moduleRowH;
         float v54 = v10 - moduleRowH;
         if (v54 > 0.5F * S) {
            dt.enable(cx - 1.0F * S, v53, colW + 2.0F * S, v54 + 1.0F * S, 2.0F);
            float v55 = cx + 8.0F * S;
            float v34 = colW - 16.0F * S;
            float v35 = (1.0F - v22) * 7.0F * S;
            float v36 = v53 + 2.0F * S - v35;
            float v37 = globalAnim * v22;
            vs.ys.rect(v55, v53 - 0.5F * S, v34, 0.5F * S, Up.getColor(255, (int)(14.0F * v37)), 0.25F * S);

            for (Setting v39 : f.getSettings()) {
               float v40 = this.m1412(f, v39, v34, draw);
               if (!(v40 <= 0.0F)) {
                  if (v36 + v40 >= clipTop - 30.0F * S && v36 <= clipBottom + 30.0F * S) {
                     this.m1417(f, v39, v55, v36, v34, v37, draw, regular);
                  }

                  if (v39 instanceof SliderSetting) {
                     SliderSetting v41 = (SliderSetting)v39;
                     if (this.f1152 == v41) {
                        float v42 = v34 - 4.0F * S;
                        float v43 = PacketUtil.clamp(((float)this.lastMouseX - (v55 + 2.0F * S)) / v42, 0.0F, 1.0F);
                        float v44 = PacketUtil.clamp(PacketUtil.round(v41.min + (v41.max - v41.min) * v43, v41.increment), v41.min, v41.max);
                        if (v41.getValue() != v44) {
                           v41.set(v44);
                           Tq.sliderTick(v43);
                        }
                     }
                  }

                  if (v39 instanceof Tf) {
                     Tf v56 = (Tf)v39;
                     if (this.f1157 == v56 && v56.pickerOpen) {
                        float v57 = v55 + 2.0F * S;
                        float v58 = v34 - 4.0F * S;
                        float v59 = PacketUtil.clamp(((float)this.lastMouseX - v57) / v58, 0.0F, 1.0F);
                        v56.updateHsbBar(this.f1158, v59);
                        Tq.colorTick(v59);
                     }
                  }

                  v36 += v40;
               }
            }

            dt.disable();
         }
      }
   }

   private float m1423(MultiSetting s, float width) {
      float[] v3 = this.f1184.get(s);
      if (v3 != null && v3[0] == width) {
         return v3[1];
      } else {
         List temp2 = this.m1431(s);

         return this.m1421(s, temp2, width);
      }
   }

   protected void init() {
      this.exit = false;
      this.layoutReady = false;
      this.sidebarFrameNanos = 0L;
      this.sidebarLeaveNanos = 0L;
      if (!this.sidebarPinned) {
         this.sidebarSpring.reset(0.0);
         this.sidebarExpansion = 0.0F;
      }
      searchActive = false;
      this.f1163 = System.currentTimeMillis();
      this.f1154 = null;
      this.f1141 = false;
      Tq.open();
      Sq.start(0.15F);

      this.glomalAnim.run(1.0, 0.25, ap.SINE_OUT);
      selectedTheme = Client.get().guiManager().getCurrentTheme();
      preSelectedTheme = Client.get().guiManager().getCurrentTheme();
      themes = Theme.values();
   }

   private void m1397(int screenWidth, int screenHeight, float globalAnim) {
      if (!(globalAnim <= 0.01F)) {

         float v6 = (float)screenWidth;
         float temp2 = (float)screenHeight;

         this.f1170.draw(v6, temp2, globalAnim * 0.18F, Up.getColor(255), 4.0F * S, 1.0F, 50.0F, 3000.0F, 100.0F);
      }
   }

   private int m1405(Category c) {
      int v2 = 0;

      try {
         for (Module result : Client.get().moduleManager().values()) {

            Module v4 = result;
            if (v4.getCategory() == c) {
               v2++;
            }
         }
      } catch (Exception v7) {
      }

      return v2;
   }

   private boolean m1400(Setting<?> s) {

      Object result = this.f1178.getOrDefault(s, false);

      return (Boolean)result;
   }

   private boolean m1393(String name) {
      ClickGui v2 = (ClickGui) Client.get().moduleManager().get(ClickGui.class);
      boolean result;
      if (v2 != null && v2.effect.getValue(name)) {
         result = true;
         
      } else {
         result = false;
      }

      return result;
   }

   private boolean isExpandedModuleLayout() {
      ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
      return clickGui != null && clickGui.moduleLayout.is("Expanded");
   }

   private List<String> m1431(MultiSetting s) {
      ArrayList v2 = new ArrayList();

      for (BooleanSetting v4 : s.getValues()) {

         v2.add(v4.getName());
         
      }

      return v2;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   private void m1437() {
      if (this.exit) {

         if (this.glomalAnim.isFinished()) {
            this.close();
            Sq.stop();
            this.exit = false;
         }
      }
   }

   private float m1399(String key, float target) {
      HashMap result = this.f1177;
      Function temp2 = k -> {
         float[] var10000x = new float[1];

         var10000x[0] = target;
         return var10000x;
      };

      float[] v3 = (float[])result.computeIfAbsent(key, temp2);
      v3[0] += (target - v3[0]) * 0.2F;
      return v3[0];
   }

   public boolean charTyped(CharInput input) {
      if (this.pageTextFocus != null) {
         if (input.isValidChar()) this.appendPageText(input.asString());
         return true;
      } else if (searchActive) {
         if (input.isValidChar() && f1162.length() < 24) {
            String v9 = f1162;
            String v3 = input.asString();
            String v4 = v9;
            f1162 = v4 + v3;
            this.m1428();
            Tq.type();
         }

         return true;
      } else if (this.f1155 == null) {
         return super.charTyped(input);
      } else {
         if (input.isValidChar()) {
            String v2 = input.asString();
            if (this.f1155.isOnlyNumber()) {
               boolean result = v2.matches("[0-9.,-]+");

               if (!result) {
                  return true;
               }
            }

            String v6 = this.f1156;
            this.f1156 = v6 + v2;
            Tq.type();
         }

         return true;
      }
   }

   public boolean shouldPause() {

      return false;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float delta) {

            this.m1437();
      this.glomalAnim.update();
      mouseX = (int)((float)mouseX / this.f1140);
      mouseY = (int)((float)mouseY / this.f1140);
      this.lastMouseX = (double)mouseX;
      this.lastMouseY = (double)mouseY;
   }

   private boolean m1401(Module f) {

      if (f != null && f.getSettings() != null) {

         if (!f.getSettings().isEmpty()) {
            for (Setting<?> v3 : f.getSettings()) {
               if (v3.getVisible().get()) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   private boolean m1439(float mainX, float mainY, float wMain, double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         float v9 = animThemeMenu.getOutput();
         float v10 = 16.0F * S;
         float v11 = mainY + 5.5F * S;
         float v12 = mainX + wMain - 14.0F * S;
         float v13 = 54.0F * S;
         float v14 = 200.0F * S;
         float v15 = v13 + (v14 - v13) * v9;
         float v16 = v12 - v15;
         float menuHeight = v10 + 16.0F * S * v9;
         if (!PacketUtil.isHovered((float)mouseX, (float)mouseY, v16, v11, v15, menuHeight)) {
            return false;
         } else if (v9 < 0.5F) {
            themeMenuOpen = true;
            Tq.category(0, 1);
            return true;
         } else {
            float v17 = v16 + 6.0F * S;
            float v18 = 3.0F * S;
            float v19 = 12.0F * S;

            for (int v20 = 0; v20 < themes.length; v20++) {
               Theme v21 = themes[v20];
               float v22 = v17 + (float)v20 * (v19 + v18);
               if (PacketUtil.isHovered((float)mouseX, (float)mouseY, v22 - 1.0F * S, v11 + 1.0F * S, v19 + 2.0F * S, v10 - 2.0F * S)) {
                  if (v21 != selectedTheme) {
                     int v23 = v21.getClient();
                     preSelectedTheme = selectedTheme;
                     selectedTheme = v21;
                     Client.get().guiManager().setGuiTheme(v21);
                     if (v21 == Theme.CUSTOM) {
                        xo.get().setActive(xo.get().getCustomTheme());
                        animation14.setDuration(300);
                        animation14.reset();
                     } else {
                        this.m1432((float)mouseX, (float)mouseY, v23);
                     }
                  } else {
                     Client.get().guiManager().setGuiTheme(v21);
                     if (v21 == Theme.CUSTOM) {
                        xo.get().setActive(xo.get().getCustomTheme());
                     }
                  }

                  Tq.theme(v20, themes.length);
                  return true;
               }
            }

            float v26 = v17 + (float)themes.length * (v19 + v18) + 2.0F * S;
            float v27 = v26 + 4.0F * S;
            float v28 = 44.0F * S;
            if (PacketUtil.isHovered((float)mouseX, (float)mouseY, v27, v11 + 2.0F * S, v28, v10 - 4.0F * S)) {
               this.openThemeEditor();
               return true;
            } else {
               float v29 = v27 + v28 + 4.0F * S;
               float v24 = 12.0F * S;
               if (PacketUtil.isHovered((float)mouseX, (float)mouseY, v29, v11 + 2.0F * S, v24, v10 - 4.0F * S)) {
                  themeMenuOpen = false;

                  Tq.category(0, 1);
                  return true;
               } else {
                  float layoutY = v11 + v10 + 3.0F * S;
                  float layoutX = v16 + 6.0F * S;
                  float layoutW = v15 - 12.0F * S;
                  float optionGap = 4.0F * S;
                  float optionW = (layoutW - optionGap) / 2.0F;
                  ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
                  if (clickGui != null && PacketUtil.isHovered((float)mouseX, (float)mouseY, layoutX, layoutY, layoutW, 10.0F * S)) {
                     int layoutIndex = mouseX < layoutX + optionW ? 0 : 1;
                     clickGui.moduleLayout.set(layoutIndex == 0 ? "Compact" : "Expanded");
                     Tq.category(layoutIndex, 2);
                  }
                  return true;
               }
            }
         }
      }
   }

   private float m1429(int idx, int total) {
      float v3 = animCategoryReset.getOutput();
      if (v3 >= 1.0F) {
         return 1.0F;
      } else {
         float v4 = 0.07F;
         int temp1 = Math.max(0, total - 1);

         float v5 = 1.0F + (float)temp1 * v4;
         return MathHelper.clamp(v3 * v5 - (float)idx * v4, 0.0F, 1.0F);
      }
   }

   private void m1433(float x, float y, float w, float h, float globalAnim) {
      if (this.f1141) {
         long v6 = System.currentTimeMillis();
         float v8 = (float)(v6 - this.f1142) / 650.0F;
         if (v8 >= 1.0F) {
            this.f1141 = false;
         } else {
            if (v8 < 0.0F) {
               v8 = 0.0F;
            }

            if (!(globalAnim <= 0.01F)) {
               float v9 = 1.0F - (1.0F - v8) * (1.0F - v8) * (1.0F - v8);
               float v10 = (float)Math.hypot((double)(this.f1143 - x), (double)(this.f1144 - y));
               float v11 = (float)Math.hypot((double)(this.f1143 - (x + w)), (double)(this.f1144 - y));
               float v12 = (float)Math.hypot((double)(this.f1143 - x), (double)(this.f1144 - (y + h)));
               float v13 = (float)Math.hypot((double)(this.f1143 - (x + w)), (double)(this.f1144 - (y + h)));
               float v14 = Math.max(Math.max(v10, v11), Math.max(v12, v13)) + 24.0F * S;
               float v15 = Math.max(1.0F, v14 * v9);
               float result = 1.0F - v8;

               float v16 = result * globalAnim;
               if (!(v16 <= 0.004F)) {
                  int v17 = this.f1145;
                  dt.enable(x, y, w, h, 2.0F);
                  vr.rect(this.f1143 - v15, this.f1144 - v15, v15 * 2.0F, v15 * 2.0F, Up.replAlpha(v17, 0.14F * v16), v15);
                  vr.glow(this.f1143 - v15, this.f1144 - v15, v15 * 2.0F, v15 * 2.0F, Up.replAlpha(v17, 0.3F * v16), v15, 14.0F * S, 1.0F);
                  vr.outline(this.f1143 - v15, this.f1144 - v15, v15 * 2.0F, v15 * 2.0F, 1.5F * S, Up.replAlpha(v17, 0.85F * v16), v15);
                  float v18 = v15 - 16.0F * S * v9 - 6.0F * S;
                  if (v18 > 2.0F) {
                     vr.outline(this.f1143 - v18, this.f1144 - v18, v18 * 2.0F, v18 * 2.0F, 1.0F * S, Up.replAlpha(v17, 0.35F * v16), v18);
                  }

                  float v20 = (float)v6 * 0.008F;

                  for (int v21 = 0; v21 < 24; v21++) { // NOTE: original loop bound var v19 was undefined in src; 24 sparkles (cosmetic)
                     float v22 = (float)((double)((float)v21 / 24.0F) * Math.PI * 2.0);
                     float v23 = (float)Math.sin((double)(v22 * 3.0F + v20)) * 4.0F * S * (0.3F + 0.7F * (1.0F - v8));
                     float v24 = v15 + v23;
                     float v25 = this.f1143 + (float)Math.cos((double)v22) * v24;
                     float v26 = this.f1144 + (float)Math.sin((double)v22) * v24;
                     float v27 = 2.2F * S * (1.0F - v8 * 0.5F);
                     vr.rect(v25 - v27 / 2.0F, v26 - v27 / 2.0F, v27, v27, Up.replAlpha(v17, 0.55F * v16), v27 / 2.0F);
                  }

                  dt.disable();
               }
            }
         }
      }
   }

   public boolean mouseReleased(Click click) {
      this.scrollBarDragging = false;
      Ro v2 = NotificationTask.active();
      if (v2 != null) {
         boolean result = v2.mouseReleased(click.button());

         return result;
      } else {
         if (this.f1152 != null || this.f1157 != null) {
            Tq.sliderRelease();
         }

         this.f1152 = null;
         this.f1157 = null;
         return super.mouseReleased(click);
      }
   }

   private static float m1395(float edge0, float edge1, float value) {

      float v3 = MathHelper.clamp((value - edge0) / (edge1 - edge0), 0.0F, 1.0F);
      return v3 * v3 * (3.0F - 2.0F * v3);
   }

   private float m1411(List<String> values, float innerW, Yt draw) {
      float v4 = 0.0F;
      float v5 = 0.0F;

      for (String v7 : values) {
         float temp2 = 6.0F * S;

         float v8 = Math.max(draw.getWidth(v7, temp2) + 12.0F * S, 34.0F * S);

         if (v4 + v8 > innerW && v4 > 0.0F) {
            v4 = 0.0F;
            v5 += 15.0F * S;
         }

         v4 += v8 + 4.0F * S;
      }

      return v5 + 12.0F * S;
   }

   private float m1420(Iterable<String> values, float width) {
      Yt v3 = GuiFonts.regular();
      float v4 = 0.0F;
      float v5 = 0.0F;

      for (String v7 : values) {
         float v8 = Math.max(v3.getWidth(v7, 6.0F * S) + 10.0F * S, 26.0F * S);
         if (v4 + v8 > width && v4 > 0.0F) {
            v4 = 0.0F;
            float result = v5 + 12.0F * S;

            v5 = result;
         }

         v4 += v8 + 3.0F * S;
      }

      return v5 + 10.0F * S;
   }

   private float m1419(Module f, Setting<?> setting) {
      Animation v3 = this.f1183.computeIfAbsent(setting, k -> {
         ep result = new ep(300, 1.0);
         return result;
      });
      v3.setDirection(setting.getVisible().get() ? cp.FORWARDS : cp.BACKWARDS);

      return v3.getOutput();
   }

   public boolean shouldCloseOnEsc() {
      Ro v1 = NotificationTask.active();
      if (v1 != null) {
         v1.saveAndExit();
         return false;
      } else {
         if (!this.exit) {
            this.glomalAnim.run(0.0, 0.3F, ap.SINE_IN);
            this.exit = true;
            Tq.close();
         }

         return false;
      }
   }

   private void m1409(Yt draw, String text, float tx, float ty, float size, float globalAnim) {
      int result = 255;

      int v7 = Up.getColor(result, 0.92F * globalAnim);
      int v8 = Up.replAlpha(Up.client(), 0.95F * globalAnim);
      float v9 = (float)(System.currentTimeMillis() % (-4793078086392305072L + 4793078086392307272L)) / 2200.0F;
      float v10 = tx;

      for (int v11 = 0; v11 < text.length(); v11++) {

         String v12 = String.valueOf(text.charAt(v11));
         float v13 = v9 * (float)(text.length() + 3) - 1.5F;
         float v14 = Math.abs((float)v11 - v13);

         float v15 = Math.max(0.0F, 1.0F - v14 / 1.6F);
         v15 *= v15;
         draw.draw(v12, v10, ty, size, Up.overCol(v7, v8, v15));
         v10 += draw.getWidth(v12, size);
      }
   }

   private boolean m1425() {
      boolean result;
      if (!this.m1424().isEmpty()) {
         result = true;
      } else {
         result = false;
         
      }

      return result;
   }

   private float m1421(Setting<?> key, Iterable<String> values, float width) {
      float[] v4 = this.f1184.get(key);

      if (v4 != null && v4[0] == width) {
         return v4[1];
      } else {
         float v5 = this.m1420(values, width);
         float[] temp2 = new float[]{width, 0.0F};

         temp2[1] = v5;
         this.f1184.put(key, temp2);
         return v5;
      }
   }

   public void openThemeEditor() {
      this.m1436();

      GuiKeybind.getInstance().open();
      Tq.editor();
   }

   private void m1436() {
      this.exit = false;
      this.glomalAnim.run(1.0, 0.2F, ap.QUAD_OUT);
   }

   private float m1412(Module f, Setting<?> setting, float innerW, Yt draw) {
      if (!setting.getVisible().get()) {
         return 0.0F;
      } else if (setting instanceof Vf) {
         return 0.0F;
      } else if (setting instanceof SliderSetting) {
         return 30.0F * S;
      } else if (setting instanceof ModeSetting v11) {
         return 15.0F * S + this.m1411(v11.values, innerW, draw) + 5.0F * S;
      } else if (setting instanceof MultiSetting v10) {
         if (this.m1431(v10).size() > 3) {
            float v6 = this.m1400(v10) ? (float)(v10.getValues().size() * (15)) * S + 4.0F * S : 0.0F;
            float v12 = 12.0F * S;

            return v12 + 17.0F * S + 4.0F * S + v6;
         } else {
            return 15.0F * S + this.m1411(this.m1431(v10), innerW, draw) + 5.0F * S;
         }
      } else if (setting instanceof Tf v5) {
         v5.pickerAnim.setDirection(v5.pickerOpen ? cp.FORWARDS : cp.BACKWARDS);
         float result = 18.0F * S;
         float temp1 = v5.pickerAnim.getOutput() * 40.0F;

         return result + temp1 * S;
      } else if (setting instanceof BooleanSetting) {
         return 19.0F * S;
      } else if (setting instanceof SettingVisibility) {
         return 19.0F * S;
      } else if (setting instanceof ItemSetting) {
         return 20.0F * S;
      } else if (setting instanceof BlockSelectionSetting) {
         return 20.0F * S;
      } else if (setting instanceof EnchantSelectionSetting) {
         return 20.0F * S;
      } else if (setting instanceof StringSetting) {
         return 20.0F * S;
      } else if (setting instanceof Sf) {
         return 20.0F * S;
      } else {
         return setting instanceof Uf ? 14.0F * S : 0.0F;
      }
   }

   /** Renders the existing menu as a panel for the world-space presentation. */
   public void renderSpatialOverlay(float mouseX, float mouseY, float canvasWidth, float canvasHeight) {
      this.spatialRender = true;
      this.spatialMouseX = mouseX;
      this.spatialMouseY = mouseY;
      this.spatialCanvasWidth = canvasWidth;
      this.spatialCanvasHeight = canvasHeight;
      try {
         this.glomalAnim.update();
         this.renderOverlay(null, EventItemUse.getRenderTickCounter());
      } finally {
         this.spatialRender = false;
      }
   }

   public boolean isSpatialInputCapturing() {
      return NotificationTask.anyActive()
         || this.f1154 != null || this.f1153 != null || this.f1155 != null || searchActive
         || this.pageTextFocus != null || this.awaitingBind;
   }

   /** Forwards the world-space ray pointer to overlay editors that track motion. */
   public void handleSpatialMouseMove(float mouseX, float mouseY) {
      Ro editor = NotificationTask.active();
      if (editor != null) {
         editor.rawMouseMoved(mouseX, mouseY);
      }
   }

   /** Sends a world-space pointer button event to the active overlay editor. */
   public void handleSpatialMouseButton(float mouseX, float mouseY, int button, boolean pressed) {
      Ro editor = NotificationTask.active();
      if (editor != null) {
         editor.rawMouseButton(mouseX, mouseY, button, pressed);
      }
   }

   /** Keeps spatial pointer coordinates in the fixed 1024x576 canvas. */
   public void setSpatialInputMode(boolean enabled) {
      this.spatialInput = enabled;
   }

   /** Commits text controls when a spatial ray leaves the world panel. */
   public boolean finishSpatialOutsideClick() {
      boolean handled = false;
      if (searchActive) {
         searchActive = false;
         Tq.editCommit();
         handled = true;
      }
      if (this.f1155 != null) {
         this.f1155.set(this.f1156);
         this.f1155 = null;
         Tq.editCommit();
         handled = true;
      }
      if (this.pageTextFocus != null) {
         this.pageTextFocus = null;
         Tq.editCommit();
         handled = true;
      }
      return handled;
   }

   public float getSpatialPanelX() {
      return this.spatialPanelX;
   }

   public float getSpatialPanelY() {
      return this.spatialPanelY;
   }

   public float getSpatialPanelWidth() {
      return this.spatialPanelWidth;
   }

   public float getSpatialPanelHeight() {
      return this.spatialPanelHeight;
   }

   private float fittedGuiScale(int width, int height) {
      ClickGui clickGui = Client.get().moduleManager().get(ClickGui.class);
      float requested = clickGui == null ? 1.0F : clickGui.size.getValue();
      float fitWidth = Math.max(1.0F, (float)width - 24.0F) / GUI_BASE_WIDTH;
      float fitHeight = Math.max(1.0F, (float)height - 24.0F) / GUI_BASE_HEIGHT;
      return Math.max(0.5F, Math.min(requested, Math.min(fitWidth, fitHeight)));
   }

   public void renderOverlay(DrawContext context, RenderTickCounter tickCounter) {
      float v3 = 2.0F;
      float v4 = (float)EventItemUse.getWindow().getScaleFactor();
      this.f1140 = v3 / v4;
      int v5 = this.spatialRender && this.spatialCanvasWidth > 0.0F
         ? Math.max(1, Math.round(this.spatialCanvasWidth))
         : (int)((float)EventItemUse.getWindow().getScaledWidth() / this.f1140);
      int v6 = this.spatialRender && this.spatialCanvasHeight > 0.0F
         ? Math.max(1, Math.round(this.spatialCanvasHeight))
         : (int)((float)EventItemUse.getWindow().getScaledHeight() / this.f1140);
      float v7 = this.glomalAnim.get();
      if (this.spatialRender) {
         this.lastMouseX = this.spatialMouseX;
         this.lastMouseY = this.spatialMouseY;
      }
      if (context != null) {
         context.getMatrices().pushMatrix();
      }

      Ro v8 = NotificationTask.active();
      if (v8 != null) {
         float var112 = this.spatialRender
            ? this.spatialMouseX
            : (float)(EventItemUse.mouse.getScaledX(EventItemUse.getWindow()) / (double)this.f1140);
         float var113 = this.spatialRender
            ? this.spatialMouseY
            : (float)(EventItemUse.mouse.getScaledY(EventItemUse.getWindow()) / (double)this.f1140);
         v8.render((float)v5, (float)v6, var112, var113, v7);
         if (!this.spatialRender) {
            us.endOverlay();
         }
         if (context != null) {
            context.getMatrices().popMatrix();
         }
      } else {
         float v9 = this.spatialRender
            ? this.spatialMouseX
            : (float)(EventItemUse.mouse.getScaledX(EventItemUse.getWindow()) / (double)this.f1140);
         float v10 = this.spatialRender
            ? this.spatialMouseY
            : (float)(EventItemUse.mouse.getScaledY(EventItemUse.getWindow()) / (double)this.f1140);
         if (!this.spatialRender && this.m1393("Dots")) {
            this.f1172.draw((float)v5, (float)v6, v9, v10, v7 * 0.1F, Up.getColor(255), 6.0F, 0.7F, 3.0F, 100.0F);
         }
         this.f1173.clear();

         et.capture();
         S = this.fittedGuiScale(v5, v6);
         if (this.f1157 != null && this.f1157.pickerOpen && this.f1160 > 1.0F) {
            float var115 = PacketUtil.clamp(((float)this.lastMouseX - this.f1159) / this.f1160, 0.0F, 1.0F);
            this.f1157.updateHsbBar(this.f1158, var115);
            Tq.colorTick(var115);
         }

         float var120 = (GUI_BASE_HEIGHT - GUI_OUTER_INSET * 2.0F) * S;
         float outerWidth = GUI_BASE_WIDTH * S;
         float outerHeight = GUI_BASE_HEIGHT * S;
         float outerX = (float)v5 / 2.0F - outerWidth / 2.0F;
         float outerY = (float)v6 / 2.0F - outerHeight / 2.0F
            + (this.exit ? 60.0F * S - 60.0F * S * v7 : -60.0F * S + 60.0F * S * v7);
         float v16 = outerX + GUI_OUTER_INSET * S;
         float v17 = outerY + GUI_OUTER_INSET * S;
         this.updateSidebar(v16, v17, var120, v9, v10);
         float var116 = this.sidebarWidth;
         float var118 = GUI_GUTTER * S;
         float innerWidth = Math.max(1.0F, outerWidth - GUI_OUTER_INSET * 2.0F * S);
         float var117 = Math.max(1.0F, innerWidth - var116 - var118);
         if (this.spatialRender) {
            this.spatialPanelX = outerX;
            this.spatialPanelY = outerY;
            this.spatialPanelWidth = outerWidth;
            this.spatialPanelHeight = outerHeight;
         }
         float v20 = v16 + var116 + var118;
         Yt v22 = GuiFonts.regular();
         Yt v23 = v22;
         this.contentX = v20; this.contentY = v17; this.contentWidth = var117; this.contentHeight = var120;
         this.layoutReady = true;
         this.lastMouseX = v9; this.lastMouseY = v10;
         if (PacketUtil.isHovered(v9, v10, this.sidebarX, this.sidebarY, this.sidebarWidth, this.sidebarHeight)) {
            this.lastMouseX = this.lastMouseY = -10000.0;
         }
         this.renderGlassSurface(v16, v17, innerWidth, var120, v7, false);
         String v60 = this.guiUserName();
         float v72 = v17 + 10.0F * S;
         String greetingName = v60;
         if (greetingName == null || greetingName.isBlank()) {
            greetingName = "Player";
         }
         String greetingPrefix = "Hello, ";
         v22.draw(greetingPrefix, v20 + 14.0F * S, v72, 7.0F * S, Up.getColor(255, 0.48F * v7));
         v22.draw(
            greetingName,
            v20 + 14.0F * S + v22.getWidth(greetingPrefix, 7.0F * S),
            v72,
            7.0F * S,
            Up.replAlpha(selectedTheme.getClient(), 0.95F * v7)
         );
         String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
         v22.draw(
            currentTime,
            v20 + var117 - 104.0F * S,
            v72,
            7.0F * S,
            Up.replAlpha(Up.client(), 0.95F * v7)
         );
         this.m1438(v20, v17, var117, v7, this.lastMouseX, this.lastMouseY, v22, v23);

         float var128 = v17 + 26.0F * S;
         vs.ys.rect(v20 + 14.0F * S, var128, var117 - 28.0F * S, 0.5F * S, Up.getColor(255, (int)(16.0F * v7)), 0.25F * S);
         float var129 = v20 + 12.0F * S;
         float v78 = var128 + 8.0F * S;
         float v79 = var117 - 24.0F * S;
         float v80 = v17 + var120 - 10.0F * S - v78;
         float v81 = 10.0F * S;
         float v82 = (v79 - v81) / 2.0F;
         float v83 = var129 + v82 + v81;
         this.f1147 = this.f1147 + (this.f1146 - this.f1147) * 0.2F;
         dt.enable(var129 - 2.0F * S, v78 - 2.0F * S, v79 + 4.0F * S, v80 + 4.0F * S, 2.0F);

         this.f1147 = this.f1147 + (this.f1146 - this.f1147) * 0.2F;
         ArrayList<Module> v84 = new ArrayList<>(this.matchedModules());

         this.pageTooltip = null;
         this.pageScrollTop = Float.NaN;
         if (!this.m1425() && this.activeConfig != null) {
            v84.clear();
            if ("Optimization".equals(this.activeConfig)) {
               this.mOptPage(v22, var129, v78, v79, v7);
            } else if ("Settings".equals(this.activeConfig)) {
               this.mSettingsPage(v22, var129, v78, v79, v80, v7);
            } else if ("Configs".equals(this.activeConfig)) {
               this.mConfigsPage(v22, var129, v78, v79, v80, v7);
            } else if ("Keybinds".equals(this.activeConfig)) {
               this.mKeybindsPage(v22, var129, v78, v79, v80, v7);
            } else if ("Themes".equals(this.activeConfig)) {
               this.mThemesPage(v22, var129, v78, v79, v80, v7);
            }
         }

         int var130 = (v84.size() + 1) / 2;
         List<Module> var131 = v84.subList(0, Math.min(var130, v84.size()));
         List<Module> v87 = v84.size() > var130 ? v84.subList(var130, v84.size()) : Collections.emptyList();
         float v88 = v78;
         float v89 = v78 + v80;
         float v90 = 8.0F * S;
         this.f1179 = this.pageTooltip;
         float v91 = 0.0F;

         for (Module v93 : var131) {
            v91 += this.m1414(v93, v82, v22) + v90;
         }

         float var132 = 0.0F;

         for (Module v94 : v87) {
            var132 += this.m1414(v94, v82, v22) + v90;
         }

         if (this.m1425() || this.activeConfig == null) {
            this.f1148 = Math.max(0.0F, Math.max(v91, var132) - v80);
         }
         if (this.f1146 > this.f1148) {
            this.f1146 = this.f1148;
         }

         if (this.f1146 < 0.0F) {
            this.f1146 = 0.0F;
         }

         float var134 = v78 - this.f1147;
         int var135 = 0;
         int v95 = v84.size();

         for (Module v97 : var131) {
            float v98 = this.m1414(v97, v82, v22);
            float v99 = this.m1429(var135, v95);
            if (v99 > 0.02F && var134 + v98 >= v88 - 20.0F * S && var134 <= v89 + 20.0F * S) {
               this.m1416(v97, var129, var134 + (1.0F - v99) * 12.0F * S, v82, v7 * v99, v22, v23, v88, v89);
            }

            var134 += v98 + v90;
            var135++;
         }

         float var136 = v78 - this.f1147;

         for (Module var139 : v87) {
            float var142 = this.m1414(var139, v82, v22);
            float var100 = this.m1429(var135, v95);
            if (var100 > 0.02F && var136 + var142 >= v88 - 20.0F * S && var136 <= v89 + 20.0F * S) {
               this.m1416(var139, v83, var136 + (1.0F - var100) * 12.0F * S, v82, v7 * var100, v22, v23, v88, v89);
            }

            var136 += var142 + v90;
            var135++;
         }

         this.f1166.setDirection(this.m1425() && v84.isEmpty() ? cp.FORWARDS : cp.BACKWARDS);
         float var138 = this.f1166.getOutput();
         if (var138 > 0.01F) {
            v22.drawCentered(
               "Nothing found",
               var129 + v79 / 2.0F,
               v78 + v80 / 2.0F,
               7.0F * S,
               Up.getColor(255, v7 * var138 * 0.5F)
            );
         }

         dt.disable();
         this.f1146 = MathHelper.clamp(this.f1146, 0.0F, this.f1148);
         this.f1147 = MathHelper.clamp(this.f1147, 0.0F, this.f1148);
         this.renderModuleScrollBar(var129, Float.isNaN(this.pageScrollTop) ? v78 : this.pageScrollTop,
            v79, Float.isNaN(this.pageScrollTop) ? v80 : this.pageScrollHeight, v7);
         this.lastMouseX = v9; this.lastMouseY = v10;
         this.renderSidebar(v7, v22);
         if (this.f1179 != null && !this.f1179.isEmpty() && v7 > 0.05F) {
            float var140 = 6.0F * S;
            float var143 = 190.0F * S;
            float var144 = Math.min(v22.getWidth(this.f1179, var140), var143 - 16.0F * S);
            float var101 = var144 + 16.0F * S;
            float var102 = 18.0F * S;
            float var103 = (float)this.lastMouseX + 12.0F * S;
            float var104 = (float)this.lastMouseY + 14.0F * S;
            if (var103 + var101 > (float)v5 - 4.0F * S) {
               var103 = (float)this.lastMouseX - var101 - 10.0F * S;
            }

            if (var104 + var102 > (float)v6 - 4.0F * S) {
               var104 = (float)this.lastMouseY - var102 - 8.0F * S;
            }

            vs.ys.glow(var103, var104, var101, var102, Up.getColor(0, 0.25F * v7), 5.0F * S, 8.0F, 1.0F);
            if (!this.spatialRender) {
               vs.ws.blur(var103, var104, var101, var102, v7, 5.0F * S, Up.multAlpha(Up.multDark(Up.background(), 0.7F), v7));
            }
            vs.ys.rect(var103, var104, var101, var102, Up.getColor(0, 0.35F * v7), 5.0F * S);
            vs.ys.outline(var103, var104, var101, var102, 0.5F * S, Up.replAlpha(Up.client(), 0.45F * v7), 5.0F * S);
            v22.drawFadingText(
               this.f1179, var103 + 8.0F * S, var104 + 5.5F * S, var101 - 14.0F * S, Up.getColor(255, 0.85F * v7), var140
            );
         }

         this.m1433(outerX, outerY, outerWidth, outerHeight, v7);
         if (!this.spatialRender) {
            us.endOverlay();
         }
         if (context != null) {
            context.getMatrices().popMatrix();
         }

         int var141 = v84.size();
      }
   }

   public boolean keyPressed(KeyInput input) {
      int v2 = input.key();
      if (v2 == GLFW.GLFW_KEY_F && (input.modifiers() & GLFW.GLFW_MOD_CONTROL) != 0
         && !this.isSpatialInputCapturing()) {
         searchActive = true;
         this.f1163 = System.currentTimeMillis();
         Tq.editStart();
         return true;
      }
      if (this.pageTextFocus != null) {
         this.focusPageTextKey(v2);
         return true;
      }
      if (this.awaitingBind && this.selectedBindModule != null) {
         if (v2 == GLFW.GLFW_KEY_ESCAPE || v2 == GLFW.GLFW_KEY_BACKSPACE || v2 == GLFW.GLFW_KEY_DELETE) {
            this.selectedBindModule.setKey(-1);
            Tq.bindReset();
         } else if (v2 >= 0) {
            this.assignKey(this.selectedBindModule, v2);
            Tq.bindSet();
         }
         this.awaitingBind = false;
         return true;
      }
      if (isMovementKey(input)
         && !this.isSpatialInputCapturing()) {
         SpatialGui.open();
         if (SpatialGui.isActive()) {
            EventItemUse.setScreen(null);
            keepMovementKeyPressed(input);
            return true;
         }
      }
      Ro v3 = NotificationTask.active();
      if (v3 != null) {
         if (v2 == 256) {
            v3.saveAndExit();
         }

         return true;
      } else if (this.f1154 != null) {
         boolean v7 = v2 == 256 || v2 == 261;
         this.f1154.setKey(v7 ? -1 : v2);
         this.f1154 = null;
         if (v7) {
            Tq.bindReset();
         } else {
            Tq.bindSet();
         }

         return true;
      } else if (this.f1153 != null) {
         boolean v4 = v2 == 256 || v2 == 261;
         int temp1;
         if (v4) {
            temp1 = -1;
         } else {
            temp1 = v2;
            
         }

         this.f1153.set(temp1);
         this.f1153 = null;
         if (v4) {
            Tq.bindReset();
         } else {
            Tq.bindSet();
         }

         return true;
      } else if (searchActive) {
         if (v2 == 256) {
            if (!f1162.isEmpty()) {
               this.m1430();
            } else {
               searchActive = false;
               
            }

            Tq.searchClear();
         } else if (v2 == 257 || v2 == 335) {
            searchActive = false;
            Tq.editCommit();
         } else if (v2 == 259 && !f1162.isEmpty()) {
            f1162 = f1162.substring(0, f1162.length() - 1);
            this.m1428();
            Tq.erase();
         }

         return true;
      } else if (this.f1155 == null) {
         return super.keyPressed(input);
      } else {
         if (v2 == 257 || v2 == 335) {
            this.f1155.set(this.f1156);
            this.f1155 = null;
            Tq.editCommit();
         } else if (v2 == 256) {
            this.f1155 = null;
            Tq.editCancel();
         } else if (v2 == 259 && !this.f1156.isEmpty()) {
            this.f1156 = this.f1156.substring(0, this.f1156.length() - 1);
            Tq.erase();
         }

         return true;
      }
   }

   private static boolean isMovementKey(KeyInput input) {
      return EventItemUse.options.forwardKey.matchesKey(input)
         || EventItemUse.options.backKey.matchesKey(input)
         || EventItemUse.options.leftKey.matchesKey(input)
         || EventItemUse.options.rightKey.matchesKey(input);
   }

   private static void keepMovementKeyPressed(KeyInput input) {
      if (EventItemUse.options.forwardKey.matchesKey(input)) EventItemUse.options.forwardKey.setPressed(true);
      if (EventItemUse.options.backKey.matchesKey(input)) EventItemUse.options.backKey.setPressed(true);
      if (EventItemUse.options.leftKey.matchesKey(input)) EventItemUse.options.leftKey.setPressed(true);
      if (EventItemUse.options.rightKey.matchesKey(input)) EventItemUse.options.rightKey.setPressed(true);
   }


   private float m1414(Module f, float colW, Yt draw) {
      float v4 = colW - 16.0F * S;
      float v5 = (this.isExpandedModuleLayout() ? 34.0F : 22.0F) * S;
      float v6 = this.m1404(f);
      if (v6 > 0.001F) {

         v5 += this.m1413(f, v4, draw) * v6;
      }

      return v5;
   }

   private boolean m1426(Module f) {
      String v2 = this.m1424();
      return v2.isEmpty() ? f.getCategory() == this.active : f.getSearchKey().contains(v2);
   }

   /**
    * Ranked, cached result list for the current query + category. Rebuilt only when the query
    * or category changes, so the module grid is not re-filtered and re-sorted every frame.
    */
   private List<Module> matchedModules() {
      String needle = this.m1424();
      Category category = this.active;
      List<Module> cached = this.matchCache;
      if (cached != null && needle.equals(this.matchCacheQuery) && category == this.matchCacheCategory) {
         return cached;
      }
      List<Module> list = new ArrayList<>();
      if (needle.isEmpty()) {
         for (Module module : Client.get().moduleManager().values()) {
            if (module.getCategory() == category) list.add(module);
         }
      } else {
         Map<Module, Integer> scores = new HashMap<>();
         for (Module module : Client.get().moduleManager().values()) {
            int score = this.searchScore(module, needle);
            if (score >= 0) {
               list.add(module);
               scores.put(module, score);
            }
         }
         list.sort((a, b) -> Integer.compare(scores.get(b), scores.get(a)));
      }
      this.matchCacheQuery = needle;
      this.matchCacheCategory = category;
      this.matchCache = list;
      return list;
   }

   /** Exact &gt; prefix &gt; word start &gt; substring (earlier wins) &gt; other fields &gt; fuzzy. */
   private int searchScore(Module module, String needle) {
      String display = module.getBigName() == null ? module.getName() : module.getBigName();
      String lower = display == null ? "" : display.toLowerCase(java.util.Locale.ROOT);
      if (lower.equals(needle)) return 10000;
      if (lower.startsWith(needle)) return 9000;
      if (lower.contains(" " + needle)) return 8000;
      int index = lower.indexOf(needle);
      if (index >= 0) return 7000 - Math.min(999, index);
      String key = module.getSearchKey();
      if (key.contains(" " + needle)) return 5000;
      if (key.contains(needle)) return 4000;
      if (fuzzyMatch(key, needle)) return 2000;
      return -1;
   }

   private static boolean fuzzyMatch(String haystack, String needle) {
      int i = 0;
      for (int j = 0; j < haystack.length() && i < needle.length(); j++) {
         if (haystack.charAt(j) == needle.charAt(i)) i++;
      }
      return i == needle.length();
   }

   private float m1408(Yt draw, float cx, float cy, float size, float globalAnim) {
      int temp5 = 255;

      draw.draw("/", cx, cy, size, Up.getColor(temp5, 0.3F * globalAnim));
      return cx + draw.getWidth("/", size) + 5.0F * S;
   }

   private Animation m1392(String key) {

      Object result = this.f1167.computeIfAbsent(key, k -> {
         int temp2 = 300;
         ep var10000x = new ep(temp2, 1.0);
         return var10000x;
      });

      return (Animation)result;
   }

   private float m1404(Module f) {
      boolean result = this.m1402(f);

      boolean v2 = result;
      Animation v3 = this.f1182.get(f);
      if (v3 == null) {
         ep v6 = new ep(240, 1.0, v2 ? cp.FORWARDS : cp.BACKWARDS);
         if (v2) {
            v6.timerUtil.setTime(0L);
         }

         this.f1182.put(f, v6);
         return v2 ? 1.0F : 0.0F;
      } else {
         v3.setDirection(v2 ? cp.FORWARDS : cp.BACKWARDS);
         return v3.getOutput();
      }
   }

   public void openCrosshairEditor() {
      this.m1436();
      GuiSettingElement.getInstance().open();
      Tq.editor();
      
   }

   private void m1415(float tx, float ty, float tw, float AirStuck, float on, float hov, float globalAnim) {
      vs.ys.rect(
         tx, ty, tw, AirStuck, Up.overCol(Up.getColor(255, 0.1F * globalAnim), Up.replAlpha(Up.client(), 0.75F * globalAnim), on), AirStuck / 2.0F
      );
      float v8 = AirStuck - 3.0F * S;
      float v9 = tx + 1.5F * S + (tw - v8 - 3.0F * S) * on;
      float temp1 = ty + 1.5F * S;
      int temp4 = 255;
      float temp5 = globalAnim * (0.55F + 0.45F * Math.max(on, hov));

      vs.ys.rect(v9, temp1, v8, v8, Up.getColor(temp4, temp5), v8 / 2.0F);
   }

   private void m1396(float globalAnim) {
      for (int v2 = this.f1173.size() - 1; v2 >= 0; v2--) {
         ClickGuiScreen.lo v3 = this.f1173.get(v2);
         float v4 = v3.progress();
         if (v4 >= 1.0F) {
            this.f1173.remove(v2);
         } else {
            float v5 = 1.0F - (1.0F - v4) * (1.0F - v4) * (1.0F - v4);

            float v6 = v3.maxRadius * v5 * S;
            if (!(v6 < 0.4F)) {
               float v7 = m1395(0.0F, 0.18F, v4) * (1.0F - m1395(0.45F, 1.0F, v4));
               float v8 = v7 * globalAnim * 0.75F;
               if (!(v8 < 0.004F)) {
                  float v9 = 1.1F + 2.6F * (1.0F - v5);
                  float v10 = v3.y - v3.drift * v5 * S;
                  vs.ys.outline(v3.x - v6, v10 - v6, v6 * 2.0F, v6 * 2.0F, v9, Up.replAlpha(Up.client(), v8), v6);
               }
            }
         }
      }
   }

   private void m1417(Module f, Setting<?> setting, float sx, float sy, float sw, float globalAnim, Yt draw, Yt regular) {
      if (setting instanceof SliderSetting v70) {
         float v77 = MathHelper.clamp((v70.getValue() - v70.min) / (v70.max - v70.min), 0.0F, 1.0F);
         v70.getAnimation().update();
         v70.getAnimation().run((double)v77, 0.06F, ap.LINEAR);
         boolean v85 = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, sx, sy, sw, 26.0F * S);
         v70.animation.setDirection(v85 ? cp.FORWARDS : cp.BACKWARDS);
         float v92 = v70.animation.getOutput();
         String var100 = String.valueOf((double)Math.round((double)v70.getValue().floatValue() * 100.0) / 100.0);
         float var108 = draw.getWidth(var100, 6.0F * S);
         draw.drawFadingText(v70.getName(), sx, sy, sw - var108 - 8.0F * S, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         draw.draw(var100, sx + sw - var108, sy, 6.0F * S, Up.getColor(255, (0.55F + 0.35F * v92) * globalAnim));
         float var114 = sy + 14.0F * S;
         float var119 = sw - 4.0F * S;
         vs.ys.rect(sx + 2.0F * S, var114, var119, 2.0F * S, Up.getColor(255, (int)(22.0F * globalAnim)), 1.0F * S);
         float var124 = var119 * v70.getAnimation().get();
         if (var124 > 0.5F) {
            float var129 = this.f1152 == v70 ? 1.4F : 1.0F;
            vr.glow(sx + 2.0F * S, var114, var124, 2.0F * S, Up.replAlpha(Up.client(), 0.45F * var129 * globalAnim), 1.0F * S, 3.0F, 0.8F);
            vs.ys.rect(sx + 2.0F * S, var114, var124, 2.0F * S, Up.replAlpha(Up.client(), 0.85F * globalAnim), 1.0F * S);
         }

         float var130 = sx + 2.0F * S + var124;
         float var135 = var114 + 1.0F * S;
         vr.glow(var130 - 3.0F * S, var135 - 3.0F * S, 6.0F * S, 6.0F * S, Up.replAlpha(Up.client(), 0.45F * globalAnim), 3.0F * S, 3.0F, 0.8F);
         vs.ys.rect(var130 - 2.0F * S, var135 - 2.0F * S, 4.0F * S, 4.0F * S, Up.getColor(255, globalAnim), 4.0F * S);
      } else if (setting instanceof ModeSetting v69) {
         String v76 = v69.getValue();
         float v84 = draw.getWidth(v76, 6.0F * S);
         draw.drawFadingText(v69.getName(), sx, sy, sw - v84 - 8.0F * S, Up.getColor(255, 0.5F * globalAnim), 6.0F * S);
         draw.draw(v76, sx + sw - v84, sy, 6.0F * S, Up.replAlpha(Up.client(), 0.95F * globalAnim));
         float v91 = 0.0F;
         float v99 = 13.0F * S;

         for (String var113 : v69.values) {
            float var118 = Math.max(draw.getWidth(var113, 6.0F * S) + 12.0F * S, 34.0F * S);
            if (v91 + var118 > sw && v91 > 0.0F) {
               v91 = 0.0F;
               v99 += 15.0F * S;
            }

            boolean var123 = var113.equals(v76);
            String var165 = f.getName();
            String v37 = v69.getName();
            String v38 = var165;
            Animation var128 = this.m1392(v38 + ":" + v37 + ":" + var113);
            var128.setDirection(var123 ? cp.FORWARDS : cp.BACKWARDS);
            float var134 = var128.getOutput();
            if (var134 > 0.02F) {
               vr.glow(sx + v91, sy + v99, var118, 12.0F * S, Up.replAlpha(Up.client(), 0.3F * globalAnim * var134), 6.0F * S, 5.0F, 0.8F);
            }

            vs.ys.rect(
               sx + v91,
               sy + v99,
               var118,
               12.0F * S,
               Up.overCol(Up.getColor(255, (int)(14.0F * globalAnim)), Up.replAlpha(Up.client(), 0.85F * globalAnim), var134),
               6.0F * S
            );
            regular.drawCentered(
               var113, sx + v91 + var118 / 2.0F, sy + v99 + 2.5F * S, 6.0F * S, Up.getColor(255, globalAnim * (0.45F + 0.5F * var134))
            );
            v91 += var118 + 4.0F * S;
         }
      } else if (setting instanceof MultiSetting v68) {
         List v75 = this.m1431(v68);
         if (v75.size() <= 3) {
            int v83 = v68.getValues().size();
            int v90 = 0;

            for (BooleanSetting var105 : v68.getValues()) {
               if (var105.getValue()) {
                  v90++;
               }
            }

            String v98 = v90 + " / " + v83;
            float var106 = draw.getWidth(v98, 6.0F * S);
            draw.drawFadingText(v68.getName(), sx, sy, sw - var106 - 8.0F * S, Up.getColor(255, 0.5F * globalAnim), 6.0F * S);
            draw.draw(v98, sx + sw - var106, sy, 6.0F * S, Up.replAlpha(Up.client(), 0.9F * globalAnim));
            float var112 = 0.0F;
            float var117 = 13.0F * S;

            for (BooleanSetting var127 : v68.getValues()) {
               float var133 = Math.max(draw.getWidth(var127.getName(), 6.0F * S) + 12.0F * S, 34.0F * S);
               if (var112 + var133 > sw && var112 > 0.0F) {
                  var112 = 0.0F;
                  var117 += 15.0F * S;
               }

               String var164 = f.getName();
               String var169 = v68.getName();
               String v49 = var127.getName();
               String v50 = var169;
               String v51 = var164;
               Animation var138 = this.m1392(v51 + ":" + v50 + ":" + v49);
               var138.setDirection(var127.getValue() ? cp.FORWARDS : cp.BACKWARDS);
               float var141 = var138.getOutput();
               if (var141 > 0.02F) {
                  vr.glow(sx + var112, sy + var117, var133, 12.0F * S, Up.replAlpha(Up.client(), 0.3F * globalAnim * var141), 6.0F * S, 5.0F, 0.8F);
               }

               vs.ys.rect(
                  sx + var112,
                  sy + var117,
                  var133,
                  12.0F * S,
                  Up.overCol(Up.getColor(255, (int)(14.0F * globalAnim)), Up.replAlpha(Up.client(), 0.85F * globalAnim), var141),
                  6.0F * S
               );
               regular.drawCentered(
                  var127.getName(),
                  sx + var112 + var133 / 2.0F,
                  sy + var117 + 2.5F * S,
                  6.0F * S,
                  Up.getColor(255, globalAnim * (0.45F + 0.5F * var141))
               );
               var112 += var133 + 4.0F * S;
            }
         } else {
            draw.draw(v68.getName(), sx, sy, 6.0F * S, Up.getColor(255, 0.6F * globalAnim));
            float v82 = sy + 11.0F * S;
            boolean v89 = this.m1400(v68);
            int v96 = Up.overCol(Up.getColor(255, (int)(30.0F * globalAnim)), Up.client(), v89 ? 0.65F : 0.0F);
            vs.ys.rect(sx, v82, sw, 15.0F * S, Up.getColor(255, (int)(14.0F * globalAnim)), 4.0F * S);
            vs.ys.outline(sx, v82, sw, 15.0F * S, 0.5F * S, v96, 4.0F * S);
            String var104 = v68.getNames();
            if (var104.isEmpty()) {
               var104 = "Nothing";
            }

            float var111 = sw - 20.0F * S;

            while (var104.length() > 4 && draw.getWidth(var104 + "...", 6.0F * S) > var111) {
               var104 = var104.substring(0, var104.length() - 1);
            }

            if (draw.getWidth(v68.getNames().isEmpty() ? "Nothing" : v68.getNames(), 6.0F * S) > var111) {
               var104 = var104 + "...";
            }

            regular.drawFadingText(var104, sx + 6.0F * S, v82 + 4.0F * S, var111, Up.getColor(255, 0.75F * globalAnim), 6.0F * S);
            draw.draw(
               v89 ? "^" : "v", sx + sw - 10.0F * S, v82 + 4.0F * S, 6.0F * S, Up.getColor(255, (v89 ? 0.85F : 0.45F) * globalAnim)
            );
            if (v89) {
               float var116 = v82 + 17.0F * S;
               float var121 = (float)(v68.getValues().size() * (15)) * S + 4.0F * S;
               int var126 = Up.overCol(
                  Up.getColor(16, 17, 24, (int)(245.0F * globalAnim)), Up.background(), 0.45F
               );
               int var132 = Up.overCol(
                  Up.getColor(42, 45, 58, (int)(180.0F * globalAnim)), Up.client(), 0.3F
               );
               vr.glow(sx, var116, sw, var121, Up.getColor(0, 0.2F * globalAnim), 4.0F * S, 6.0F * S, 0.7F);
               vs.ys.rect(sx, var116, sw, var121, var126, 4.0F * S);
               vs.ys.outline(sx, var116, sw, var121, 0.5F * S, var132, 4.0F * S);
               float var137 = var116 + 2.0F * S;
               float var140 = 15.0F * S;

               for (BooleanSetting var144 : v68.getValues()) {
                  String var162 = f.getName();
                  String var167 = v68.getName();
                  String v41 = var144.getName();
                  String v42 = var167;
                  String v43 = var162;
                  Animation var145 = this.m1392(v43 + ":" + v42 + ":" + v41);
                  var145.setDirection(var144.getValue() ? cp.FORWARDS : cp.BACKWARDS);
                  float var146 = var145.getOutput();
                  boolean var147 = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, sx + 2.0F * S, var137, sw - 4.0F * S, var140);
                  var162 = f.getName();
                  var167 = v68.getName();
                  String v44 = var144.getName();
                  String v45 = var167;
                  String v46 = var162;
                  Animation var148 = this.m1392(v46 + ":" + v45 + ":" + v44 + ":hov");
                  var148.setDirection(var147 ? cp.FORWARDS : cp.BACKWARDS);
                  float v28 = var148.getOutput();
                  if (var146 > 0.01F || v28 > 0.01F) {
                     int v29 = Up.overCol(
                        Up.getColor(255, (int)(14.0F * globalAnim * v28)),
                        Up.replAlpha(Up.client(), (0.12F + 0.08F * v28) * globalAnim),
                        var146
                     );
                     vs.ys.rect(sx + 3.0F * S, var137 + 0.5F * S, sw - 6.0F * S, var140 - 1.0F * S, v29, 3.0F * S);
                  }

                  float var149 = 6.5F * S;
                  float v30 = sx + 8.0F * S;
                  float v31 = var137 + (var140 - var149) / 2.0F;
                  int v32 = Up.overCol(
                     Up.getColor(255, (int)((80.0F + 60.0F * v28) * globalAnim)), Up.replAlpha(Up.client(), globalAnim), var146
                  );
                  vs.ys.outline(v30, v31, var149, var149, 0.6F * S, v32, var149 / 2.0F);
                  if (var146 > 0.02F) {
                     vr.glow(v30, v31, var149, var149, Up.replAlpha(Up.client(), 0.5F * globalAnim * var146), var149 / 2.0F, 3.0F * S, 0.8F);
                     float v33 = 3.0F * S;
                     float v34 = v30 + (var149 - v33) / 2.0F;
                     float v35 = v31 + (var149 - v33) / 2.0F;
                     vs.ys.rect(v34, v35, v33, v33, Up.replAlpha(Up.client(), globalAnim * var146), v33 / 2.0F);
                  }

                  float var150 = v30 + var149 + 6.0F * S;
                  float var151 = var137 + (var140 - 6.2F * S) / 2.0F + 0.5F * S;
                  int var152 = Up.overCol(
                     Up.getColor(255, (int)((130.0F + 50.0F * v28) * globalAnim)),
                     Up.getColor(255, (int)(245.0F * globalAnim)),
                     var146
                  );
                  regular.draw(var144.getName(), var150, var151, 6.2F * S, var152);
                  var137 += var140;
               }
            }
         }
      } else if (setting instanceof BooleanSetting v67) {
         v67.animation.setDirection(PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, sx, sy, sw, 16.0F * S) ? cp.FORWARDS : cp.BACKWARDS);
         float v74 = v67.animation.getOutput();
         v67.animation2.setDirection(v67.getValue() ? cp.FORWARDS : cp.BACKWARDS);
         float v81 = v67.animation2.getOutput();
         draw.drawFadingText(
            v67.getName(), sx, sy + 1.0F * S, sw - 34.0F * S, Up.getColor(255, (0.55F + 0.3F * v74) * globalAnim), 6.5F * S
         );
         this.m1415(sx + sw - 20.0F * S, sy, 20.0F * S, 10.0F * S, v81, v74, globalAnim);
      } else if (setting instanceof SettingVisibility v66) {
         boolean v73 = this.f1153 == v66;
         String var160 = f.getName();
         String v52 = v66.getName();
         String v53 = var160;
         Animation v80 = this.m1392(v53 + ":" + v52 + ":act");
         cp var161;
         if (v73) {
            var161 = cp.FORWARDS;
            
         } else {
            var161 = cp.BACKWARDS;
         }

         v80.setDirection(var161);
         float v88 = v80.getOutput();
         String v95 = v73 ? "..." : (v66.get() == -1 ? "Press key" : SoundUtil.keyName(v66.get()));
         float var103 = draw.getWidth(v95, 6.0F * S) + 12.0F * S;
         draw.drawFadingText(v66.getName(), sx, sy + 1.0F * S, sw - var103 - 10.0F * S, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         float var110 = sx + sw - var103;
         vs.ys.rect(
            var110,
            sy,
            var103,
            12.0F * S,
            Up.overCol(Up.getColor(255, (int)(14.0F * globalAnim)), Up.replAlpha(Up.client(), 0.25F * globalAnim), v88),
            3.0F * S
         );
         vs.ys.outline(var110, sy, var103, 12.0F * S, 0.5F * S, Up.replAlpha(Up.client(), globalAnim * v88), 3.0F * S);
         if (v88 > 0.02F) {
            vs.ys.glow(var110, sy, var103, 12.0F * S, Up.replAlpha(Up.client(), 0.15F * globalAnim * v88), 3.0F * S, 6.0F, 1.0F);
         }

         regular.drawCentered(v95, var110 + var103 / 2.0F, sy + 2.5F * S, 6.0F * S, Up.getColor(255, 0.65F * globalAnim));
      } else if (setting instanceof EnchantSelectionSetting enchantSetting) {
         draw.drawFadingText(enchantSetting.getName(), sx, sy + 1.0F * S, sw * 0.4F, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         String enchantPill = enchantSetting.size() + (enchantSetting.size() == 1 ? " enchant" : " enchants");
         float enchantPillW = Math.min(draw.getWidth(enchantPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
         float enchantPillX = sx + sw - enchantPillW;
         boolean enchantHover = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, enchantPillX, sy, enchantPillW, 12.0F * S);
         vr.glow(enchantPillX, sy, enchantPillW, 12.0F * S, Up.replAlpha(Up.client(), (enchantHover ? 0.36F : 0.22F) * globalAnim), 6.0F * S, 5.0F, 0.8F);
         vs.ys.rect(enchantPillX, sy, enchantPillW, 12.0F * S, Up.replAlpha(Up.client(), 0.3F * globalAnim), 3.0F * S);
         vs.ys.outline(enchantPillX, sy, enchantPillW, 12.0F * S, 0.5F * S, Up.replAlpha(Up.client(), (enchantHover ? 0.9F : 0.45F) * globalAnim), 3.0F * S);
         regular.drawFadingText(enchantPill, enchantPillX + 7.0F * S, sy + 2.5F * S, enchantPillW - 12.0F * S, Up.replAlpha(Up.client(), 0.95F * globalAnim), 6.0F * S);
      } else if (setting instanceof BlockSelectionSetting blockSetting) {
         draw.drawFadingText(blockSetting.getName(), sx, sy + 1.0F * S, sw * 0.4F, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         String blockPill = blockSetting.size() + (blockSetting.size() == 1 ? " block" : " blocks");
         float blockPillW = Math.min(draw.getWidth(blockPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
         float blockPillX = sx + sw - blockPillW;
         boolean blockHover = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, blockPillX, sy, blockPillW, 12.0F * S);
         vr.glow(blockPillX, sy, blockPillW, 12.0F * S, Up.replAlpha(Up.client(), (blockHover ? 0.36F : 0.22F) * globalAnim), 6.0F * S, 5.0F, 0.8F);
         vs.ys.rect(blockPillX, sy, blockPillW, 12.0F * S, Up.replAlpha(Up.client(), 0.3F * globalAnim), 3.0F * S);
         vs.ys.outline(blockPillX, sy, blockPillW, 12.0F * S, 0.5F * S, Up.replAlpha(Up.client(), (blockHover ? 0.9F : 0.45F) * globalAnim), 3.0F * S);
         regular.drawFadingText(blockPill, blockPillX + 7.0F * S, sy + 2.5F * S, blockPillW - 12.0F * S, Up.replAlpha(Up.client(), 0.95F * globalAnim), 6.0F * S);
      } else if (setting instanceof ItemSetting itemSetting) {
         draw.drawFadingText(itemSetting.getName(), sx, sy + 1.0F * S, sw * 0.4F, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         String pillText = itemSetting.getDisplayName();
         float pillW = Math.min(draw.getWidth(pillText, 6.0F * S) + 14.0F * S, sw * 0.55F);
         float pillX = sx + sw - pillW;
         boolean pillHover = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, pillX, sy, pillW, 12.0F * S);
         vr.glow(pillX, sy, pillW, 12.0F * S, Up.replAlpha(Up.client(), (pillHover ? 0.36F : 0.22F) * globalAnim), 6.0F * S, 5.0F, 0.8F);
         vs.ys.rect(pillX, sy, pillW, 12.0F * S, Up.replAlpha(Up.client(), 0.3F * globalAnim), 3.0F * S);
         vs.ys.outline(pillX, sy, pillW, 12.0F * S, 0.5F * S, Up.replAlpha(Up.client(), (pillHover ? 0.9F : 0.45F) * globalAnim), 3.0F * S);
         regular.drawFadingText(pillText, pillX + 7.0F * S, sy + 2.5F * S, pillW - 12.0F * S, Up.replAlpha(Up.client(), 0.95F * globalAnim), 6.0F * S);
      } else if (setting instanceof StringSetting v65) {
         boolean v72 = this.f1155 == v65;
         String var159 = f.getName();
         String v54 = v65.getName();
         String v55 = var159;
         Animation v79 = this.m1392(v55 + ":" + v54 + ":act");
         v79.setDirection(v72 ? cp.FORWARDS : cp.BACKWARDS);
         float v87 = v79.getOutput();
         String var157;
         if (v72) {
            var157 = this.f1156;
            String v56 = System.currentTimeMillis() / (-956984213875541175L + 956984213875541575L) % (-5655870090472305355L + 5655870090472305357L) == 0L
               ? "_"
               : "";
            String v57 = var157;
            var157 = v57 + v56;
         } else {
            var157 = v65.getValue();
         }

         String v94 = var157;
         boolean var102 = v94.isEmpty();
         String var109 = var102 ? "None" : v94;
         float var115 = Math.min(draw.getWidth(var109, 6.0F * S) + 14.0F * S, sw * 0.55F);
         draw.drawFadingText(v65.getName(), sx, sy + 1.0F * S, sw - var115 - 10.0F * S, Up.getColor(255, 0.6F * globalAnim), 6.5F * S);
         float var120 = sx + sw - var115;
         boolean var125 = !var102;
         if (var125) {
            vr.glow(var120, sy, var115, 12.0F * S, Up.replAlpha(Up.client(), 0.22F * globalAnim), 6.0F * S, 5.0F, 0.8F);
         }

         vs.ys.rect(
            var120,
            sy,
            var115,
            12.0F * S,
            var125 ? Up.replAlpha(Up.client(), 0.3F * globalAnim) : Up.getColor(255, (int)(14.0F * globalAnim)),
            3.0F * S
         );
         vs.ys.outline(var120, sy, var115, 12.0F * S, 0.5F * S, Up.replAlpha(Up.client(), globalAnim * v87), 3.0F * S);
         regular.drawFadingText(
            var109,
            var120 + 7.0F * S,
            sy + 2.5F * S,
            var115 - 12.0F * S,
            var125 ? Up.replAlpha(Up.client(), 0.95F * globalAnim) : Up.getColor(255, 0.55F * globalAnim),
            6.0F * S
         );
      } else if (setting instanceof Sf v64) {
         String temp1 = f.getName();
         String v58 = v64.getName();
         String v59 = temp1;
         Animation var155 = this.m1392(v59 + ":" + v58 + ":btn");

         Animation v71 = var155;
         v71.setDirection(PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, sx, sy, sw, 16.0F * S) ? cp.FORWARDS : cp.BACKWARDS);
         float v78 = v71.getOutput();
         v64.pressAnim.update();
         float v86 = v64.pressAnim.get();
         draw.draw("Button", sx, sy + 2.0F * S, 6.5F * S, Up.getColor(255, 0.6F * globalAnim));
         float v93 = Math.max(draw.getWidth(v64.getName(), 6.0F * S) + 16.0F * S, 44.0F * S);
         float var101 = sx + sw - v93;
         vr.glow(var101, sy, v93, 13.0F * S, Up.replAlpha(Up.client(), (0.2F + 0.25F * v78) * globalAnim), 6.0F * S, 5.0F, 0.8F);
         vs.ys.rect(var101, sy, v93, 13.0F * S, Up.replAlpha(Up.client(), (0.55F + 0.3F * v78) * globalAnim), 6.0F * S);
         regular.drawCentered(v64.getName(), var101 + v93 / 2.0F, sy + 2.5F * S, 6.0F * S, Up.getColor(255, 0.95F * globalAnim));
      } else if (setting instanceof Uf v63) {
         draw.draw(v63.getName(), sx, sy + 1.0F * S, 6.0F * S, Up.getColor(255, 0.45F * globalAnim));
         vs.ys.rect(sx, sy + 10.0F * S, sw, 0.5F * S, Up.getColor(255, (int)(18.0F * globalAnim)), 0.25F * S);
      } else if (setting instanceof Tf v9) {
         draw.draw(v9.getName(), sx, sy + 1.0F * S, 6.5F * S, Up.getColor(255, 0.6F * globalAnim));
         int v10 = v9.getValue();
         vs.ys.rect(sx + sw - 14.0F * S, sy, 10.0F * S, 10.0F * S, Up.replAlpha(v10, globalAnim), 5.0F * S);
         vs.ys.outline(sx + sw - 14.0F * S, sy, 10.0F * S, 10.0F * S, 0.5F * S, Up.getColor(255, (int)(60.0F * globalAnim)), 5.0F * S);
         if (v9.pickerOpen) {
            float v11 = sy + 16.0F * S;
            float v12 = sx + 2.0F * S;
            float v13 = sw - 4.0F * S;
            float[] v14 = v9.getHsb();
            int v15 = 32; // NOTE: original segment-count var v15 was undefined in src; 32 gradient segments (cosmetic)
            float v16 = v13 / (float)v15;

            for (int v17 = 0; v17 < 3; v17++) {
               float v18 = v11 + (float)(v17 * (12)) * S;
               vs.ys.rect(
                  v12,
                  v18,
                  v13,
                  4.0F * S,
                  Up.getColor(18, 19, 26, (int)(220.0F * globalAnim)),
                  2.0F * S
               );

               for (int v19 = 0; v19 < v15; v19++) {
                  float v20 = (float)v19 / (float)v15;
                  float v21 = (float)(v19 + 1) / (float)v15;

                  int v22 = switch (v17) {
                     case 0 -> Color.HSBtoRGB(v20, 1.0F, 1.0F);
                     case 1 -> Color.HSBtoRGB(v14[0], v20, Math.max(0.2F, v14[2]));
                     default -> Color.HSBtoRGB(v14[0], v14[1], v20);
                  };

                  int v23 = switch (v17) {
                     case 0 -> Color.HSBtoRGB(v21, 1.0F, 1.0F);
                     case 1 -> Color.HSBtoRGB(v14[0], v21, Math.max(0.2F, v14[2]));
                     default -> Color.HSBtoRGB(v14[0], v14[1], v21);
                  };
                  int v24 = Up.replAlpha(v22, globalAnim);
                  int v25 = Up.replAlpha(v23, globalAnim);
                  float v26 = v19 == 0 ? 2.0F * S : 0.0F;
                  float v27 = v19 == v15 - 1 ? 2.0F * S : 0.0F;
                  vs.ys.gradientRect(
                     v12 + (float)v19 * v16,
                     v18,
                     v16 + (v19 == v15 - 1 ? 0.0F : 0.5F * S),
                     4.0F * S,
                     new int[]{v24, v25, v25, v24},
                     v26,
                     v27,
                     v27,
                     v26
                  );
               }

               vs.ys.outline(
                  v12,
                  v18,
                  v13,
                  4.0F * S,
                  0.5F * S,
                  Up.getColor(40, 43, 56, (int)(150.0F * globalAnim)),
                  2.0F * S
               );
               float var131 = v17 == 0 ? v14[0] : (v17 == 1 ? v14[1] : v14[2]);
               float var136 = v12 + v13 * var131;
               float var139 = 3.2F * S;

               int var142 = switch (v17) {
                  case 0 -> Color.HSBtoRGB(v14[0], 1.0F, 1.0F);
                  default -> v10;
               };
               vr.glow(
                  var136 - var139, v18 + 2.0F * S - var139, var139 * 2.0F, var139 * 2.0F, Up.replAlpha(var142, 0.45F * globalAnim), var139, 3.0F * S, 0.7F
               );
               vs.ys.rect(var136 - var139, v18 + 2.0F * S - var139, var139 * 2.0F, var139 * 2.0F, Up.getColor(255, globalAnim), var139);
               vs.ys.rect(
                  var136 - var139 + 1.0F * S,
                  v18 + 2.0F * S - var139 + 1.0F * S,
                  (var139 - 1.0F * S) * 2.0F,
                  (var139 - 1.0F * S) * 2.0F,
                  Up.replAlpha(var142, globalAnim),
                  var139 - 1.0F * S
               );
            }
         }
      }
   }

   private boolean m1402(Module f) {
      return this.m1401(f) && f == this.select;
   }

   private float m1407(Yt draw, String text, float cx, float cy, float size, int color) {
      draw.draw(text, cx, cy, size, color);

      return cx + draw.getWidth(text, size) + 5.0F * S;
   }

   private String m1406(Category c) {

      return c == Category.OTHER ? "Misc" : c.getName();
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double inputScale = this.spatialInput ? 1.0D : (double)this.f1140;
      float v3 = (float)((int)(click.x() / inputScale));
      float v4 = (float)((int)(click.y() / inputScale));
      Ro v5 = NotificationTask.active();
      if (v5 != null) {
         return v5.mouseClicked(v3, v4, click.button());
      } else if (this.f1154 != null) {
         this.f1154 = null;
         Tq.bindReset();
         return true;
      } else if (this.f1153 != null) {
         if (this.f1153.allowMouse && click.button() != 0 && click.button() != 1) {
            this.f1153.set(click.button());
            Tq.bindSet();
         } else {
            Tq.bindReset();
         }

         this.f1153 = null;
         return true;
      } else {
         if (this.f1155 != null) {
            this.f1155.set(this.f1156);
            this.f1155 = null;
            Tq.editCommit();
         }

         // SpatialGui renders into its own fixed logical canvas. Using the
         // live window dimensions here makes hit regions drift away from the
         // pixels whenever the window's scaled size differs from that canvas.
         int v6 = this.spatialInput && this.spatialCanvasWidth > 0.0F
            ? Math.max(1, Math.round(this.spatialCanvasWidth))
            : (int)((float)EventItemUse.getWindow().getScaledWidth() / this.f1140);
         int v7 = this.spatialInput && this.spatialCanvasHeight > 0.0F
            ? Math.max(1, Math.round(this.spatialCanvasHeight))
            : (int)((float)EventItemUse.getWindow().getScaledHeight() / this.f1140);
         S = this.fittedGuiScale(v6, v7);
         float v8 = GUI_SIDEBAR_WIDTH * S;
         float v9 = GUI_CONTENT_WIDTH * S;
         float v10 = 8.0F * S;
         float v11 = GUI_BASE_WIDTH * S;
         float v12 = (GUI_BASE_HEIGHT - GUI_OUTER_INSET * 2.0F) * S;
         float v13 = (float)v6 / 2.0F - v11 / 2.0F + GUI_OUTER_INSET * S;
         float v14 = (float)v7 / 2.0F - GUI_BASE_HEIGHT * S / 2.0F + GUI_OUTER_INSET * S;
         float v15 = v13;
         float v17 = v13 + v8 + v10;
         if (this.layoutReady) { v13 = this.sidebarX; v14 = this.contentY; v15 = this.sidebarX; v17 = this.contentX; v8 = this.sidebarWidth; v9 = this.contentWidth; }
         float v19 = 8.0F * S;
         Yt v20 = GuiFonts.regular();
         if (this.handleSidebarClick(v3, v4, click.button())) return true;
         if (!this.m1425() && this.m1439(v17, v14, v9, (double)v3, (double)v4, click.button())) {
            return true;
         } else {
            if (searchActive) { searchActive = false; Tq.editCommit(); }
            if (themeMenuOpen && click.button() == 0) themeMenuOpen = false;
                  float v63 = v14 + 26.0F * S;
                  float v64 = v17 + 12.0F * S;
                  float v65 = v63 + 8.0F * S;
                  float v66 = v9 - 24.0F * S;
                  float v38 = v14 + v12 - 10.0F * S - v65;
                  float v39 = 10.0F * S;
                  float v40 = (v66 - v39) / 2.0F;
                  float v41 = v64 + v40 + v39;
                  float v42 = 8.0F * S;
                  if (click.button() == 0 && this.scrollBarHeight > 0.0F
                     && PacketUtil.isHovered(v3, v4, this.scrollBarX - 3.0F * S, this.scrollBarY,
                        6.0F * S, this.scrollBarHeight)) {
                     this.scrollBarDragging = true;
                     this.setScrollFromBar(v4);
                     return true;
                  }
                  if (!this.m1425() && this.activeConfig != null) {
                     this.handlePageClick(this.activeConfig, v3, v4, v64, v65, v66, v38, click.button());
                     return true;
                  }
                  ArrayList<Module> v43 = new ArrayList<>(this.matchedModules());

                  int v67 = (v43.size() + 1) / 2;
                  float moduleRowH = (this.isExpandedModuleLayout() ? 34.0F : 22.0F) * S;
                  boolean v68 = PacketUtil.isHovered(v3, v4, v64, v65, v66, v38);
                  if (v68) {
                     for (int v46 = 0; v46 < 2; v46++) {
                        float v47 = v46 == 0 ? v64 : v41;
                        List<Module> v48 = v46 == 0
                           ? v43.subList(0, Math.min(v67, v43.size()))
                           : (v43.size() > v67 ? v43.subList(v67, v43.size()) : Collections.emptyList());
                        float v49 = v65 - this.f1147;

                        for (Module v51 : v48) {
                           float v52 = this.m1414(v51, v40, v20);
                           if (PacketUtil.isHovered(v3, v4, v47, v49, v40, moduleRowH)) {
                              float v53 = v47 + v40 - 8.0F * S;
                              if (v3 >= v47 + v40 - 16.0F * S && (click.button() == 0 || click.button() == 1)) {
                                 if (!this.m1401(v51)) {
                                    this.m1403(v51);
                                    return true;
                                 }

                                 boolean expanding = v51 != this.select;
                                 this.select = expanding ? v51 : null;
                                 Tq.expand(expanding);

                                 return true;
                              }

                              v53 -= 12.0F * S;
                              v53 -= 22.0F * S + 5.0F * S;
                              v53 -= 11.0F * S + 5.0F * S;
                              if (v51.getKey() > 0 || this.f1154 == v51) {
                                 String v54 = this.f1154 == v51 ? "..." : SoundUtil.keyName(v51.getKey()).replace("NONE", "n/a");
                                 float v55 = v20.getWidth(v54, 5.5F * S) + 10.0F * S;
                                 if (click.button() == 0 && PacketUtil.isHovered(v3, v4, v53 - v55, v49, v55 + 4.0F * S, moduleRowH)) {
                                    this.f1154 = v51;
                                    Tq.bindStart();
                                    return true;
                                 }
                              }

                              if (click.button() == 2) {
                                 this.f1154 = v51;
                                 Tq.bindStart();
                                 return true;
                              }

                              if (click.button() == 0) {
                                 v51.setEnabled(!v51.isEnabled());
                                 if (this.spatialInput) {
                                    LOGGER.info("[SpatialGui] MODULE_CLICK name={} enabled={}",
                                       v51.getName(), v51.isEnabled());
                                 }
                                 if (v51.isEnabled()) {
                                    Tq.toggle(true);
                                 } else {
                                    Tq.toggle(false);
                                 }

                                 return true;
                              }

                              if (click.button() == 1) {
                                 if (!this.m1401(v51)) {
                                    this.m1403(v51);
                                    return true;
                                 }

                                 boolean expanding = v51 != this.select;
                                 this.select = expanding ? v51 : null;
                                 Tq.expand(expanding);

                                 return true;
                              }
                           }

                           float v74 = this.m1404(v51);
                           label207:
                           if (v74 > 0.35F) {
                              if (click.button() != 0) {

                                 if (click.button() != 1) {
                                    break label207;
                                 }
                              }

                              if (PacketUtil.isHovered(v3, v4, v47, v49 + moduleRowH, v40, v52 - moduleRowH)) {
                                 float v75 = (1.0F - v74) * 7.0F * S;
                                 if (this.m1418(v51, v47 + 8.0F * S, v49 + moduleRowH + 2.0F * S - v75, v40 - 16.0F * S, v3, v4, click.button(), v20)
                                    )
                                  {
                                    return true;
                                 }
                              }
                           }

                           v49 += v52 + v42;
                        }
                     }
                  }

                  float v69 = 0.0F;
                  float v70 = 0.0F;
            return super.mouseClicked(click, doubled);
         }
      }
   }

   public ClickGuiScreen() {
      super(Text.literal("Clutch"));
      this.f1139 = GuiCheckBox.getInstance();
      this.f1140 = 1.0F;
      this.f1141 = false;
      this.f1142 = 0L;
      this.f1143 = 0.0F;
      this.f1144 = 0.0F;
      this.f1145 = 0;
      this.select = null;
      this.active = Category.COMBAT;
      this.f1146 = 0.0F;
      this.f1147 = 0.0F;
      this.f1148 = 0.0F;
      this.f1149 = 0.0F;
      this.f1150 = 0.0F;
      this.f1151 = 0.0F;
      this.f1152 = null;
      this.f1153 = null;
      this.f1154 = null;
      this.f1155 = null;
      this.f1156 = "";
      this.f1157 = null;
      this.f1158 = 0;
      this.f1159 = 0.0F;
      this.f1160 = 0.0F;
      this.f1161 = false;
      this.f1163 = System.currentTimeMillis();
      this.f1164 = new ep(300, 1.0, cp.BACKWARDS);
      this.f1165 = new ep(300, 1.0, cp.BACKWARDS);
      this.f1166 = new ep(300, 1.0, cp.BACKWARDS);
      this.f1167 = new HashMap<>();
      this.f1168 = new fs();
      this.f1169 = new ur();
      this.f1170 = new ct();
      this.f1171 = new qs();
      this.f1172 = new gs();
      this.f1173 = new ArrayList<>();
      this.f1175 = -5278364759087856865L + 5278364759087856955L;
      this.f1176 = new HashMap<>();
      this.f1177 = new HashMap<>();
      this.f1178 = new HashMap<>();
      this.f1179 = null;
      this.f1181 = new IdentityHashMap<>();
      this.f1182 = new IdentityHashMap<>();
      this.f1183 = new IdentityHashMap<>();
      this.f1184 = new IdentityHashMap<>();
   }

   public void openHandsEditor() {

      this.m1436();
      this.f1139.open();
      Tq.editor();
   }

   private String m1424() {
      return f1162.trim().toLowerCase();
   }

   private int m1427() {
      return this.matchedModules().size();
   }

   public void openPreviewEditor(Module target) {
      this.m1436();
      GuiColorPicker.getInstance().open(target);
      Tq.editor();

      
   }

   private void m1428() {
      this.f1163 = System.currentTimeMillis();
      this.f1146 = 0.0F;
      animCategoryReset.reset();
      
   }

   public boolean mouseDragged(Click click, double deltaX, double deltaY) {
      if (this.scrollBarDragging) {
         double inputScale = this.spatialInput ? 1.0D : (double)this.f1140;
         this.setScrollFromBar((float)(click.y() / inputScale));
         return true;
      }
      Ro v6 = NotificationTask.active();
      if (v6 != null) {
         double inputScale = this.spatialInput ? 1.0D : (double)this.f1140;
         double temp1 = deltaX / inputScale;
         float mouseX = (float)(click.x() / inputScale);
         float mouseY = (float)(click.y() / inputScale);
         return v6.mouseDragged(mouseX, mouseY, (float)temp1, (float)(deltaY / inputScale));
      } else {
         return super.mouseDragged(click, deltaX, deltaY);
      }
   }

   private void renderModuleScrollBar(float x, float y, float width, float height, float globalAnim) {
      this.scrollBarHeight = 0.0F;
      this.scrollThumbHeight = 0.0F;
      if (height <= 0.0F || this.f1148 <= 0.0F) {
         this.scrollBarDragging = false;
         return;
      }

      float inset = 4.0F * S;
      this.scrollBarX = x + width + 8.0F * S - 1.5F;
      this.scrollBarY = y + inset;
      this.scrollBarHeight = Math.max(0.0F, height - inset * 2.0F);
      this.scrollThumbHeight = Math.min(this.scrollBarHeight, Math.max(14.0F * S,
         this.scrollBarHeight * height / (height + this.f1148)));
      float thumbRange = this.scrollBarHeight - this.scrollThumbHeight;
      float scrollProgress = MathHelper.clamp(this.f1147 / this.f1148, 0.0F, 1.0F);
      float thumbY = this.scrollBarY + thumbRange * scrollProgress;
      vs.ys.rect(this.scrollBarX, this.scrollBarY, 3.0F * S, this.scrollBarHeight,
         Up.getColor(255, 0.24F * globalAnim), 1.5F * S);
      vs.ys.rect(this.scrollBarX - 0.75F * S, thumbY, 4.5F * S, this.scrollThumbHeight,
         Up.replAlpha(Up.client(), 0.9F * globalAnim), 2.25F * S);
   }

   private void setScrollFromBar(float mouseY) {
      float thumbRange = this.scrollBarHeight - this.scrollThumbHeight;
      if (thumbRange <= 0.0F || this.f1148 <= 0.0F) {
         this.f1146 = 0.0F;
         this.f1147 = 0.0F;
         return;
      }
      float progress = MathHelper.clamp(
         (mouseY - this.scrollBarY - this.scrollThumbHeight * 0.5F) / thumbRange, 0.0F, 1.0F);
      this.f1146 = this.f1148 * progress;
      this.f1147 = this.f1146;
   }

   public boolean mouseScrolled(double mouseXRaw, double mouseYRaw, double horizontalAmount, double verticalAmount) {
      double inputScale = this.spatialInput ? 1.0D : (double)this.f1140;
      float v9 = (float)(mouseXRaw / inputScale);

      float v10 = (float)(mouseYRaw / inputScale);
      Ro v11 = NotificationTask.active();
      if (v11 != null) {
         return v11.mouseScrolled(v9, v10, verticalAmount);
      } else {
         int v12 = this.spatialInput && this.spatialCanvasWidth > 0.0F
            ? Math.max(1, Math.round(this.spatialCanvasWidth))
            : (int)((float)EventItemUse.getWindow().getScaledWidth() / this.f1140);
         int v13 = this.spatialInput && this.spatialCanvasHeight > 0.0F
            ? Math.max(1, Math.round(this.spatialCanvasHeight))
            : (int)((float)EventItemUse.getWindow().getScaledHeight() / this.f1140);
         S = this.fittedGuiScale(v12, v13);
         float v14 = GUI_SIDEBAR_WIDTH * S;
         float v15 = GUI_CONTENT_WIDTH * S;
         float v16 = 8.0F * S;
         float v17 = GUI_BASE_WIDTH * S;
         float v18 = (GUI_BASE_HEIGHT - GUI_OUTER_INSET * 2.0F) * S;
         float v19 = (float)v12 / 2.0F - v17 / 2.0F + GUI_OUTER_INSET * S;
         float v20 = (float)v13 / 2.0F - GUI_BASE_HEIGHT * S / 2.0F + GUI_OUTER_INSET * S;
         float v21 = v19 + v14 + v16;
         if (this.layoutReady) { v20 = this.contentY; v21 = this.contentX; v14 = this.sidebarWidth; v15 = this.contentWidth; }
         if (PacketUtil.isHovered(v9, v10, this.sidebarX, this.sidebarY, this.sidebarWidth, this.sidebarHeight)) return true;
         float v23 = v20 + 26.0F * S;
         float v24 = v21 + 12.0F * S;
         float v25 = v23 + 8.0F * S;
         float v26 = v15 - 24.0F * S;
         float result = v20 + v18 - 10.0F * S;

         float v27 = result - v25;
         if (PacketUtil.isHovered(v9, v10, v24, v25, v26, v27)) {
            float v28 = this.f1146;
            this.f1146 = PacketUtil.clamp((float)((double)this.f1146 - verticalAmount * 25.0 * (double)S), 0.0F, this.f1148);
            if (this.f1146 != v28) {
               Tq.scroll();
            }

            return true;
         } else {
            return super.mouseScrolled(mouseXRaw, mouseYRaw, horizontalAmount, verticalAmount);
         }
      }
   }

   private float m1422(ModeSetting s, float width) {

      return this.m1421(s, s.values, width);
   }

   private boolean m1418(Module f, float sx, float sy, float sw, float mx, float my, int button, Yt draw) {
      for (Setting<?> v10 : f.getSettings()) {
         float v11 = this.m1412(f, v10, sw, draw);
         if (!(v11 <= 0.0F) && v10.getVisible().get()) {
            if (v10 instanceof SliderSetting v12) {
               if (button == 0 && PacketUtil.isHovered(mx, my, sx, sy, sw, 26.0F * S)) {
                  this.f1152 = v12;
                  Tq.sliderGrab();
                  return true;
               }
            } else if (v10 instanceof ModeSetting v13) {
               float v34 = 0.0F;
               float v39 = 13.0F * S;
               int v42 = 0;

               for (String v48 : v13.values) {
                  float result = draw.getWidth(v48, 6.0F * S);
                  float temp1 = 12.0F * S;

                  float v50 = Math.max(result + temp1, 34.0F * S);
                  if (v34 + v50 > sw && v34 > 0.0F) {
                     v34 = 0.0F;
                     v39 += 15.0F * S;
                  }

                  if ((button == 0 || button == 1) && PacketUtil.isHovered(mx, my, sx + v34, sy + v39, v50 + 2.0F * S, 14.0F * S)) {
                     if (!v48.equals(v13.getValue())) {
                        Tq.chip(v42, v13.values.size());
                     }

                     v13.set(v48);
                     return true;
                  }

                  v34 += v50 + 4.0F * S;
                  v42++;
               }
            } else if (v10 instanceof MultiSetting v14) {
               if (this.m1431(v14).size() > 3) {
                  float v33 = sy + 11.0F * S;
                  if (PacketUtil.isHovered(mx, my, sx, v33, sw, 15.0F * S)) {
                     this.f1178.put(v14, !this.m1400(v14));
                     Tq.expand(this.m1400(v14));
                     return true;
                  }

                  if (this.m1400(v14)) {
                     float v38 = v33 + 17.0F * S;
                     float v41 = v38 + 2.0F * S;
                     float v44 = 15.0F * S;

                     for (BooleanSetting v49 : v14.getValues()) {
                        if (PacketUtil.isHovered(mx, my, sx + 2.0F * S, v41, sw - 4.0F * S, v44)) {
                           v49.set(!v49.getValue());
                           Tq.chipMulti(v49.getValue());
                           return true;
                        }

                        v41 += v44;
                     }

                     if (PacketUtil.isHovered(mx, my, sx, v38, sw, (float)(v14.getValues().size() * (15)) * S + 4.0F * S)) {
                        return true;
                     }
                  }
               } else {
                  float v32 = 0.0F;
                  float v37 = 13.0F * S;

                  for (BooleanSetting v43 : v14.getValues()) {
                     float v46 = Math.max(draw.getWidth(v43.getName(), 6.0F * S) + 12.0F * S, 34.0F * S);
                     if (v32 + v46 > sw) {

                        if (v32 > 0.0F) {
                           v32 = 0.0F;
                           v37 += 15.0F * S;
                        }
                     }

                     if ((button == 0 || button == 1) && PacketUtil.isHovered(mx, my, sx + v32, sy + v37, v46 + 2.0F * S, 14.0F * S)) {
                        v43.set(!v43.getValue());
                        Tq.chipMulti(v43.getValue());
                        return true;
                     }

                     v32 += v46 + 4.0F * S;
                  }
               }
            } else if (v10 instanceof BooleanSetting v15) {
               if ((button == 0 || button == 1) && PacketUtil.isHovered(mx, my, sx, sy, sw, 14.0F * S)) {
                  v15.set(!v15.getValue());
                  Tq.toggle(v15.getValue());
                  return true;
               }
            } else if (v10 instanceof Sf v16) {
               float v31 = Math.max(draw.getWidth(v16.getName(), 6.0F * S) + 16.0F * S, 44.0F * S);
               if ((button == 0 || button == 1) && PacketUtil.isHovered(mx, my, sx + sw - v31 - 2.0F * S, sy - 2.0F * S, v31 + 4.0F * S, 17.0F * S)) {
                  v16.press();
                  Tq.button();
                  return true;
               }
            } else if (v10 instanceof SettingVisibility v17) {
               if (button == 0) {
                  String v30 = v17.get() == -1 ? "Press key" : SoundUtil.keyName(v17.get());
                  float v36 = draw.getWidth(v30, 6.0F * S) + 12.0F * S;
                  if (PacketUtil.isHovered(mx, my, sx + sw - v36 - 2.0F * S, sy - 2.0F * S, v36 + 4.0F * S, 16.0F * S)) {
                     this.f1153 = v17;
                     Tq.bindStart();
                     return true;
                  }
               }
            } else if (v10 instanceof EnchantSelectionSetting enchantSetting) {
               if (button == 0 || button == 1) {
                  String enchantPill = enchantSetting.size() + " enchants";
                  float enchantPillW = Math.min(draw.getWidth(enchantPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
                  if (PacketUtil.isHovered(mx, my, sx + sw - enchantPillW - 2.0F * S, sy - 2.0F * S, enchantPillW + 4.0F * S, 16.0F * S)) {
                     enchantSetting.openPicker();
                     Tq.picker(true);
                     return true;
                  }
               }
            } else if (v10 instanceof BlockSelectionSetting blockSetting) {
               if (button == 0 || button == 1) {
                  String blockPill = blockSetting.size() + " blocks";
                  float blockPillW = Math.min(draw.getWidth(blockPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
                  if (PacketUtil.isHovered(mx, my, sx + sw - blockPillW - 2.0F * S, sy - 2.0F * S, blockPillW + 4.0F * S, 16.0F * S)) {
                     blockSetting.openPicker();
                     Tq.picker(true);
                     return true;
                  }
               }
            } else if (v10 instanceof ItemSetting itemSetting) {
               if (button == 0 || button == 1) {
                  String pillText = itemSetting.getDisplayName();
                  float pillW = Math.min(draw.getWidth(pillText, 6.0F * S) + 14.0F * S, sw * 0.55F);
                  if (PacketUtil.isHovered(mx, my, sx + sw - pillW - 2.0F * S, sy - 2.0F * S, pillW + 4.0F * S, 16.0F * S)) {
                     itemSetting.openPicker();
                     Tq.picker(true);
                     return true;
                  }
               }
            } else if (v10 instanceof StringSetting v18) {
               if (button == 0) {
                  String v29 = v18.getValue().isEmpty() ? "None" : v18.getValue();
                  float v35 = Math.min(draw.getWidth(v29, 6.0F * S) + 14.0F * S, sw * 0.55F);
                  float temp2 = sx + sw - v35 - 2.0F * S;
                  float temp3 = sy - 2.0F * S;

                  if (PacketUtil.isHovered(mx, my, temp2, temp3, v35 + 4.0F * S, 16.0F * S)) {
                     this.f1155 = v18;
                     this.f1156 = v18.getValue();
                     Tq.editStart();
                     return true;
                  }
               }
            } else if (!(v10 instanceof Uf) && v10 instanceof Tf v19) {
               if (button == 0 && PacketUtil.isHovered(mx, my, sx, sy, sw, 14.0F * S)) {
                  v19.pickerOpen = !v19.pickerOpen;
                  Tq.picker(v19.pickerOpen);
                  return true;
               }

               if (v19.pickerOpen && button == 0) {
                  float v20 = sy + 16.0F * S;
                  float v21 = sx + 2.0F * S;
                  float v22 = sw - 4.0F * S;

                  for (int v23 = 0; v23 < 3; v23++) {
                     float v24 = v20 + (float)(v23 * (12)) * S;
                     if (PacketUtil.isHovered(mx, my, v21 - 2.0F * S, v24 - 3.0F * S, v22 + 4.0F * S, 10.0F * S)) {
                        this.f1157 = v19;
                        this.f1158 = v23;
                        this.f1159 = v21;
                        this.f1160 = v22;
                        float v25 = PacketUtil.clamp((mx - v21) / v22, 0.0F, 1.0F);
                        v19.updateHsbBar(v23, v25);
                        Tq.sliderGrab();
                        return true;
                     }
                  }

                  if (PacketUtil.isHovered(mx, my, sx, sy, sw, 54.0F * S)) {
                     return true;
                  }
               }
            }

            sy += v11;
         }
      }

      return false;
   }

   private void updateSidebar(float x, float y, float height, float mx, float my) {
      long now = System.nanoTime();
      this.sidebarDelta = this.sidebarFrameNanos == 0L ? 1.0F / 60.0F : Math.min(0.05F, (now - this.sidebarFrameNanos) / 1.0E9F);
      this.sidebarFrameNanos = now;
      this.sidebarX = x;
      this.sidebarY = y;
      this.sidebarHeight = height;
      float currentWidth = (GUI_SIDEBAR_COLLAPSED + (GUI_SIDEBAR_WIDTH - GUI_SIDEBAR_COLLAPSED) * this.sidebarExpansion) * S;
      boolean hovering = PacketUtil.isHovered(mx, my, x - 2.0F * S, y, currentWidth + 4.0F * S, height);
      if (hovering) this.sidebarLeaveNanos = now;
      boolean expanded = this.sidebarPinned || searchActive || hovering || now - this.sidebarLeaveNanos < 180_000_000L;
      ClickGui settings = Client.get().moduleManager().get(ClickGui.class);
      if (settings != null && !settings.smoothAnimations.getValue()) this.sidebarSpring.reset(expanded ? 1.0 : 0.0);
      this.sidebarExpansion = this.sidebarSpring.update(expanded ? 1.0 : 0.0, this.sidebarDelta, 22.0);
      this.sidebarWidth = (GUI_SIDEBAR_COLLAPSED + (GUI_SIDEBAR_WIDTH - GUI_SIDEBAR_COLLAPSED) * this.sidebarExpansion) * S;
   }

   private void renderGlassSurface(float x, float y, float w, float h, float alpha, boolean drawer) {
      float r = 13.0F * S;
      vr.glow(x, y + 3.0F * S, w, h, Up.getColor(0, (drawer ? 0.24F : 0.17F) * alpha), r, 18.0F * S, 0.7F);
      if (!this.spatialRender) vs.ws.blur(x, y, w, h, alpha, r, Up.getColor(24, 27, 34, (int)(175.0F * alpha)));
      vr.rect(x, y, w, h, Up.getColor(24, 27, 34, (int)((drawer ? 239.0F : 221.0F) * alpha)), r);
      vr.gradientRect(x, y, w, h, new int[]{Up.getColor(255, 0.055F * alpha), Up.getColor(255, 0.035F * alpha),
         Up.getColor(255, 0.005F * alpha), Up.getColor(255, 0.01F * alpha)}, r, r, r, r);
      vr.outline(x, y, w, h, 0.6F * S, Up.getColor(255, 0.12F * alpha), r);
   }

   private String guiUserName() {
      DiscordManager manager = Client.get().getDiscordManager();
      if (manager != null && manager.getInfo() != null) {
         String name = manager.getInfo().userName();
         if (name != null && !name.isBlank() && !"Unknown".equalsIgnoreCase(name)) return name;
      }
      String name = EventItemUse.getSession() == null ? null : EventItemUse.getSession().getUsername();
      return name == null || name.isBlank() ? "Player" : name;
   }

   private void icon(GuiIcons.Icon icon, float x, float y, float size, int color, boolean hovered) {
      ClickGui settings = Client.get().moduleManager().get(ClickGui.class);
      GuiIcons.draw(icon, x, y, size, color, this.iconMotions.computeIfAbsent(icon, k -> new GuiIcons.Motion()),
         hovered, settings == null || settings.smoothAnimations.getValue());
   }

   private void renderSidebar(float alpha, Yt font) {
      float x = this.sidebarX, y = this.sidebarY, w = this.sidebarWidth, h = this.sidebarHeight;
      float labels = m1395(0.15F, 0.92F, this.sidebarExpansion) * alpha;
      vr.rect(x + 1.0F * S, y + 1.0F * S, w - 2.0F * S, h - 2.0F * S,
         Up.getColor(255, alpha * 0.018F), 12.0F * S);
      dt.enable(x + 2.0F * S, y + 2.0F * S, w - 4.0F * S, h - 4.0F * S, 2.0F);
      boolean brandHover = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY,
         x + 6.0F * S, y + 6.0F * S, w - 12.0F * S, 34.0F * S);
      vr.rect(x + 11.0F * S, y + 10.0F * S, 30.0F * S, 30.0F * S, Up.replAlpha(Up.client(), (brandHover ? 0.20F : 0.12F) * alpha), 9.0F * S);
      GuiFonts.bold().drawCentered("C", x + 26.0F * S, y + 15.0F * S, 17.0F * S, Up.replAlpha(Up.client(), alpha));
      font.draw("Clutch", x + 49.0F * S, y + 13.0F * S, 10.0F * S, Up.getColor(255, labels));
      font.draw("Client v7", x + 49.0F * S, y + 26.0F * S, 5.5F * S, Up.getColor(255, labels * 0.48F));
      if (this.sidebarExpansion > 0.75F) this.icon(this.sidebarPinned ? GuiIcons.Icon.CHEVRON_LEFT : GuiIcons.Icon.CHEVRON_RIGHT,
         x + w - 19.0F * S, y + 19.0F * S, 9.0F * S, Up.getColor(255, labels * 0.65F), brandHover);
      float searchY = y + 48.0F * S;
      boolean searchHover = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, x + 6.0F * S, searchY, w - 12.0F * S, 24.0F * S);
      vr.rect(x + 6.0F * S, searchY, w - 12.0F * S, 24.0F * S, Up.getColor(255, alpha * (searchHover || searchActive ? 0.09F : 0.035F)), 8.0F * S);
      if (searchActive) vr.outline(x + 6.0F * S, searchY, w - 12.0F * S, 24.0F * S, 0.6F * S, Up.replAlpha(Up.client(), alpha * 0.55F), 8.0F * S);
      this.icon(GuiIcons.Icon.SEARCH, x + 19.0F * S, searchY + 6.0F * S, 13.0F * S, Up.getColor(255, alpha * 0.7F), searchHover);
      if (labels > 0.005F) {
         float tx = x + 46.0F * S, tw = Math.max(1.0F, w - 54.0F * S);
         font.drawFadingTextReverse(f1162.isEmpty() ? (searchActive ? "" : "Search modules") : f1162,
            tx, searchY + 7.5F * S, tw, Up.getColor(255, labels * (f1162.isEmpty() ? 0.4F : 0.95F)), 6.5F * S);
         if (searchActive && (System.currentTimeMillis() - this.f1163 < 500L || System.currentTimeMillis() / 500L % 2L == 0L)) {
            vr.rect(tx + Math.min(font.getWidth(f1162, 6.5F * S), tw), searchY + 7.0F * S, 0.7F * S, 9.0F * S, Up.replAlpha(Up.client(), labels), 0.3F * S);
         }
      }
      float rowY = y + 82.0F * S;
      font.draw("MODULES", x + 16.0F * S, rowY, 5.0F * S, Up.getColor(255, labels * 0.32F));
      rowY += 12.0F * S;
      for (int i = 0; i < NAV_CATEGORIES.length; i++) {
         this.renderNavigationRow(i, NAV_CATEGORIES[i].getName(), rowY,
            this.activeConfig == null && this.active == NAV_CATEGORIES[i] && !this.m1425(), alpha, labels, font);
         rowY += 24.0F * S;
      }
      vr.rect(x + 14.0F * S, rowY + 4.0F * S, w - 28.0F * S, 0.5F * S, Up.getColor(255, alpha * 0.08F), 0.2F * S);
      rowY += 14.0F * S;
      font.draw("WORKSPACE", x + 16.0F * S, rowY, 5.0F * S, Up.getColor(255, labels * 0.32F));
      rowY += 12.0F * S;
      for (int i = 0; i < NAV_PAGES.length; i++) {
         this.renderNavigationRow(i + 5, NAV_PAGES[i], rowY, NAV_PAGES[i].equals(this.activeConfig) && !this.m1425(), alpha, labels, font);
         rowY += 24.0F * S;
      }
      this.renderUserCard(x + 6.0F * S, y + h - 42.0F * S, w - 12.0F * S, alpha, labels, font);
      dt.disable();
   }

   private void renderNavigationRow(int index, String name, float y, boolean selected, float alpha, float labels, Yt font) {
      float x = this.sidebarX + 6.0F * S, w = this.sidebarWidth - 12.0F * S, h = 22.0F * S;
      boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, x, y, w, h);
      this.navigationHover[index] += ((hovered ? 1.0F : 0.0F) - this.navigationHover[index]) * (float)-Math.expm1(-18.0F * this.sidebarDelta);
      float hover = this.navigationHover[index];
      if (hover > 0.002F || selected) vr.rect(x, y, w, h, selected ? Up.replAlpha(Up.client(), alpha * 0.15F)
         : Up.getColor(255, alpha * hover * 0.06F), 7.0F * S);
      if (selected) vr.rect(x + 1.0F * S, y + 7.0F * S, 2.0F * S, 8.0F * S, Up.replAlpha(Up.client(), alpha), 1.0F * S);
      this.icon(NAV_ICONS[index], x + 13.0F * S, y + 4.5F * S, 13.0F * S,
         selected ? Up.replAlpha(Up.client(), alpha) : Up.getColor(255, alpha * (0.52F + hover * 0.36F)), selected);
      if (labels > 0.005F) {
         font.draw(name, x + (40.0F + 4.0F * (1.0F - this.sidebarExpansion)) * S, y + 6.0F * S,
            7.5F * S, Up.getColor(255, labels * (selected ? 0.98F : 0.62F + 0.28F * hover)));
         if (index < 5) {
            String count = Integer.toString(this.m1405(NAV_CATEGORIES[index]));
            font.draw(count, x + w - 7.0F * S - font.getWidth(count, 5.5F * S), y + 7.0F * S, 5.5F * S, Up.getColor(255, labels * 0.3F));
         }
      }
   }

   private void renderUserCard(float x, float y, float w, float alpha, float labels, Yt font) {
      vr.rect(x, y, w, 34.0F * S, Up.getColor(255, alpha * 0.045F), 9.0F * S);
      vr.outline(x, y, w, 34.0F * S, 0.5F * S, Up.getColor(255, alpha * 0.075F), 9.0F * S);
      Identifier avatar = null;
      DiscordManager manager = Client.get().getDiscordManager();
      if (manager != null && manager.getInfo() != null) {
         String url = manager.getInfo().avatarUrl();
         if (url != null && !url.isBlank()) {
            avatar = vs.xs.urlIdentifier(url);
            if (avatar == null) avatar = manager.getAvatarId();
         }
      }
      float ax = x + 8.0F * S, ay = y + 5.0F * S, size = 24.0F * S;
      if (avatar != null) vs.xs.texture(avatar, ax, ay, size, size, 1.0F, size / 2.0F, Up.getColor(255, alpha));
      else {
         vr.rect(ax, ay, size, size, Up.replAlpha(Up.client(), 0.15F * alpha), size / 2.0F);
         font.drawCentered(this.guiUserName().substring(0, 1).toUpperCase(java.util.Locale.ROOT), ax + size / 2.0F, ay + 5.0F * S, 10.0F * S, Up.getColor(255, alpha * 0.8F));
      }
      if (labels > 0.005F) {
         font.drawFadingText(this.guiUserName(), x + 40.0F * S, y + 7.0F * S, Math.max(1.0F, w - 46.0F * S), Up.getColor(255, labels * 0.9F), 6.5F * S);
         font.draw("Lifetime", x + 40.0F * S, y + 19.0F * S, 5.0F * S, Up.getColor(255, labels * 0.36F));
      }
   }

   private boolean handleSidebarClick(float mx, float my, int button) {
      if (!PacketUtil.isHovered(mx, my, this.sidebarX, this.sidebarY, this.sidebarWidth, this.sidebarHeight)) return false;
      float x = this.sidebarX + 6.0F * S, w = this.sidebarWidth - 12.0F * S, y = this.sidebarY;
      if (button == 0 && PacketUtil.isHovered(mx, my, x, y + 6.0F * S, w, 34.0F * S)) {
         this.sidebarPinned = !this.sidebarPinned;
         Tq.expand(this.sidebarPinned);
         return true;
      }
      if (PacketUtil.isHovered(mx, my, x, y + 48.0F * S, w, 24.0F * S)) {
         if (button == 1) { this.m1430(); searchActive = false; Tq.searchClear(); }
         else if (button == 0) { searchActive = true; this.f1163 = System.currentTimeMillis(); Tq.editStart(); }
         return true;
      }
      float rowY = y + 94.0F * S;
      for (int i = 0; i < 10; i++) {
         if (i == 5) rowY += 26.0F * S;
         if (button == 0 && PacketUtil.isHovered(mx, my, x, rowY, w, 22.0F * S)) {
            this.m1430(); searchActive = false; this.awaitingBind = false; this.pageTextFocus = null;
            this.pendingConfigDelete = null; this.pendingPaletteDelete = null; this.f1146 = this.f1147 = 0.0F;
            if (i < 5) { this.active = NAV_CATEGORIES[i]; this.activeConfig = null; }
            else this.activeConfig = NAV_PAGES[i - 5];
            animCategoryReset.reset();
            Tq.category(i, 10);
            return true;
         }
         rowY += 24.0F * S;
      }
      return true;
   }

   private void applyOptimizationPreset(int idx) {
      try {
         Module m = Client.get().moduleManager().get(Optimization.class);
         if (!(m instanceof Optimization opt)) return;
         boolean[] vals;
         if (idx == 0) {
            vals = new boolean[]{true, true, true, true, true, true, true, true, true, true, true, true, true, true, true};
         } else if (idx == 1) {
            vals = new boolean[]{false, true, true, true, true, true, true, true, true, false, false, false, true, false, true};
         } else {
            vals = new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
         }
         BooleanSetting[] all = new BooleanSetting[]{opt.sBlur, opt.sEntities, opt.sRaycasts, opt.sGc, opt.sSmartTicks, opt.sNameTags, opt.sFrustum, opt.sFastProj, opt.sFontCache, opt.sParticles, opt.sNameTagsArmor, opt.sGlow, opt.sScoreboard, opt.sEntityLimit, opt.sFastDraw};
         for (int i = 0; i < all.length && i < vals.length; i++) {
            all[i].set(vals[i]);
         }
         opt.syncFlags();
         try {
            if (EventItemUse.options != null) {
               Optimization.performanceMode = idx == 0;
               if (idx == 0) {
                  if (savedParticles == null) savedParticles = EventItemUse.options.getParticles().getValue();
                  if (savedGraphics == null) savedGraphics = EventItemUse.options.getPreset().getValue();
                  if (savedClouds == null) savedClouds = EventItemUse.options.getCloudRenderMode().getValue();
                  if (savedAo == null) savedAo = EventItemUse.options.getAo().getValue();
                  if (savedShadows == null) savedShadows = EventItemUse.options.getEntityShadows().getValue();
                  if (savedBlend == null) savedBlend = EventItemUse.options.getBiomeBlendRadius().getValue();
                  EventItemUse.options.getParticles().setValue(ParticlesMode.MINIMAL);
                  EventItemUse.options.getPreset().setValue(GraphicsMode.FAST);
                  EventItemUse.options.applyGraphicsMode(GraphicsMode.FAST);
                  EventItemUse.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
                  EventItemUse.options.getAo().setValue(false);
                  EventItemUse.options.getEntityShadows().setValue(false);
                  EventItemUse.options.getBiomeBlendRadius().setValue(0);
               } else {
                  if (savedParticles != null) {
                     EventItemUse.options.getParticles().setValue(savedParticles);
                     savedParticles = null;
                  }
                  if (savedGraphics != null) {
                     EventItemUse.options.getPreset().setValue(savedGraphics);
                     EventItemUse.options.applyGraphicsMode(savedGraphics);
                     savedGraphics = null;
                  }
                  if (savedClouds != null) {
                     EventItemUse.options.getCloudRenderMode().setValue(savedClouds);
                     savedClouds = null;
                  }
                  if (savedAo != null) {
                     EventItemUse.options.getAo().setValue(savedAo);
                     savedAo = null;
                  }
                  if (savedShadows != null) {
                     EventItemUse.options.getEntityShadows().setValue(savedShadows);
                     savedShadows = null;
                  }
                  if (savedBlend != null) {
                     EventItemUse.options.getBiomeBlendRadius().setValue(savedBlend);
                     savedBlend = null;
                  }
               }
            }
         } catch (Exception e2) {
         }
      } catch (Exception e) {
      }
   }

   private void mSettingsPage(Yt draw, float gx, float gy, float gw, float gh, float globalAnim) {
      ClickGui module = Client.get().moduleManager().get(ClickGui.class);
      if (module == null) return;

      float headingY = gy + 4.0F * S;
      draw.draw("Client settings", gx, headingY, 7.0F * S, Up.getColor(255, globalAnim * 0.9F));
      draw.draw("Display, motion and interaction", gx, headingY + 9.0F * S, 5.0F * S,
         Up.getColor(255, globalAnim * 0.42F));

      float listTop = gy + 24.0F * S;
      float listBottom = gy + gh - 3.0F * S;
      float viewport = Math.max(0.0F, listBottom - listTop);
      this.pageScrollTop = listTop;
      this.pageScrollHeight = viewport;
      float settingX = gx + 8.0F * S;
      float settingWidth = gw - 16.0F * S;
      List<List<Setting<?>>> groups = this.clickGuiSettingsGroups(module);
      float y = listTop - this.f1147;
      float contentHeight = 0.0F;
      Yt regular = GuiFonts.regular();

      dt.enable(gx, listTop, gw, viewport, 2.0F);
      for (int groupIndex = 0; groupIndex < groups.size(); groupIndex++) {
         List<Setting<?>> settings = groups.get(groupIndex);
         float groupHeight = 20.0F * S;
         for (Setting<?> setting : settings) {
            float height = this.m1412(module, setting, settingWidth, draw);
            if (height > 0.0F) groupHeight += height + 3.0F * S;
         }
         if (y + groupHeight >= listTop && y <= listBottom) {
            vs.ys.rect(gx, y, gw, groupHeight, Up.getColor(255, (int)(7.0F * globalAnim)), 5.0F * S);
            vs.ys.outline(gx, y, gw, groupHeight, 0.5F * S,
               Up.getColor(255, (int)(15.0F * globalAnim)), 5.0F * S);
         }
         y += 5.0F * S;
         contentHeight += 5.0F * S;
         float labelY = y;
         if (labelY + 10.0F * S >= listTop && labelY <= listBottom) {
            draw.draw(SETTINGS_SECTION_NAMES[groupIndex], gx + 8.0F * S, labelY, 5.1F * S,
               Up.replAlpha(Up.client(), 0.76F * globalAnim));
            vs.ys.rect(gx + gw - 22.0F * S, labelY + 4.0F * S, 21.0F * S, 0.6F * S,
               Up.getColor(255, (int)(28.0F * globalAnim)), 0.3F * S);
         }
         y += 11.0F * S;
         contentHeight += 11.0F * S;

         for (Setting<?> setting : settings) {
            float height = this.m1412(module, setting, settingWidth, draw);
            if (height <= 0.0F) continue;
            if (y + height >= listTop && y <= listBottom) {
               this.m1417(module, setting, settingX, y, settingWidth, globalAnim, draw, regular);
               if (this.lastMouseY >= listTop && this.lastMouseY <= listBottom
                     && PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY,
                        settingX, y, settingWidth, height)) {
                  this.pageTooltip = SETTING_HELP.get(setting.getName());
               }
            }
            if (setting instanceof SliderSetting slider && this.f1152 == slider) {
               float trackWidth = settingWidth - 4.0F * S;
               float progress = PacketUtil.clamp(((float)this.lastMouseX - (settingX + 2.0F * S)) / trackWidth, 0.0F, 1.0F);
               float value = PacketUtil.clamp(PacketUtil.round(slider.min + (slider.max - slider.min) * progress, slider.increment),
                  slider.min, slider.max);
               if (slider.getValue() != value) {
                  slider.set(value);
                  Tq.sliderTick(progress);
               }
            }
            y += height + 3.0F * S;
            contentHeight += height + 3.0F * S;
         }
         y += 4.0F * S;
         contentHeight += 4.0F * S;
      }
      dt.disable();

      this.f1148 = Math.max(0.0F, contentHeight - viewport);
      this.f1146 = Math.min(this.f1146, this.f1148);
      this.f1147 = Math.min(this.f1147, this.f1148);
   }

   private List<List<Setting<?>>> clickGuiSettingsGroups(ClickGui module) {
      List<List<Setting<?>>> groups = new ArrayList<>();
      for (String[] keys : SETTINGS_SECTION_KEYS) {
         List<Setting<?>> group = new ArrayList<>();
         for (String key : keys) {
            for (Setting<?> setting : module.getSettings()) {
               if (setting.getName().equals(key)) {
                  group.add(setting);
                  break;
               }
            }
         }
         groups.add(group);
      }
      return groups;
   }

   private boolean handleClickGuiSetting(Module module, Setting<?> setting, float sx, float sy, float sw,
      float mouseX, float mouseY, int button, Yt draw) {
      if (!setting.getVisible().get()) return false;
      if (setting instanceof SliderSetting slider) {
         if (button == 0 && PacketUtil.isHovered(mouseX, mouseY, sx, sy, sw, 26.0F * S)) {
            this.f1152 = slider;
            Tq.sliderGrab();
            return true;
         }
      } else if (setting instanceof ModeSetting mode) {
         float x = 0.0F;
         float rowY = 13.0F * S;
         int index = 0;
         for (String value : mode.values) {
            float width = Math.max(draw.getWidth(value, 6.0F * S) + 12.0F * S, 34.0F * S);
            if (x + width > sw && x > 0.0F) {
               x = 0.0F;
               rowY += 15.0F * S;
            }
            if ((button == 0 || button == 1)
               && PacketUtil.isHovered(mouseX, mouseY, sx + x, sy + rowY, width + 2.0F * S, 14.0F * S)) {
               if (!value.equals(mode.getValue())) Tq.chip(index, mode.values.size());
               mode.set(value);
               return true;
            }
            x += width + 4.0F * S;
            index++;
         }
      } else if (setting instanceof MultiSetting multi && multi.getValues().size() <= 3) {
         float x = 0.0F;
         float rowY = 13.0F * S;
         for (BooleanSetting value : multi.getValues()) {
            float width = Math.max(draw.getWidth(value.getName(), 6.0F * S) + 12.0F * S, 34.0F * S);
            if (x + width > sw && x > 0.0F) {
               x = 0.0F;
               rowY += 15.0F * S;
            }
            if ((button == 0 || button == 1)
               && PacketUtil.isHovered(mouseX, mouseY, sx + x, sy + rowY, width + 2.0F * S, 14.0F * S)) {
               value.set(!value.getValue());
               Tq.chipMulti(value.getValue());
               return true;
            }
            x += width + 4.0F * S;
         }
      } else if (setting instanceof BooleanSetting toggle) {
         if ((button == 0 || button == 1) && PacketUtil.isHovered(mouseX, mouseY, sx, sy, sw, 14.0F * S)) {
            toggle.set(!toggle.getValue());
            Tq.toggle(toggle.getValue());
            return true;
         }
      } else if (setting instanceof EnchantSelectionSetting enchantSetting) {
         if (button == 0 || button == 1) {
            String enchantPill = enchantSetting.size() + " enchants";
            float enchantPillW = Math.min(draw.getWidth(enchantPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
            if (PacketUtil.isHovered(mouseX, mouseY, sx + sw - enchantPillW - 2.0F * S, sy - 2.0F * S, enchantPillW + 4.0F * S, 16.0F * S)) {
               enchantSetting.openPicker();
               Tq.picker(true);
               return true;
            }
         }
      } else if (setting instanceof BlockSelectionSetting blockSetting) {
         if (button == 0 || button == 1) {
            String blockPill = blockSetting.size() + " blocks";
            float blockPillW = Math.min(draw.getWidth(blockPill, 6.0F * S) + 14.0F * S, sw * 0.55F);
            if (PacketUtil.isHovered(mouseX, mouseY, sx + sw - blockPillW - 2.0F * S, sy - 2.0F * S, blockPillW + 4.0F * S, 16.0F * S)) {
               blockSetting.openPicker();
               Tq.picker(true);
               return true;
            }
         }
      } else if (setting instanceof ItemSetting itemSetting) {
         if (button == 0 || button == 1) {
            String pillText = itemSetting.getDisplayName();
            float pillW = Math.min(draw.getWidth(pillText, 6.0F * S) + 14.0F * S, sw * 0.55F);
            if (PacketUtil.isHovered(mouseX, mouseY, sx + sw - pillW - 2.0F * S, sy - 2.0F * S, pillW + 4.0F * S, 16.0F * S)) {
               itemSetting.openPicker();
               Tq.picker(true);
               return true;
            }
         }
      } else if (setting instanceof Sf action) {
         float width = Math.max(draw.getWidth(action.getName(), 6.0F * S) + 16.0F * S, 44.0F * S);
         if ((button == 0 || button == 1)
            && PacketUtil.isHovered(mouseX, mouseY, sx + sw - width - 2.0F * S, sy - 2.0F * S,
               width + 4.0F * S, 17.0F * S)) {
            action.press();
            Tq.button();
            return true;
         }
      }
      return false;
   }

   private float pageHover(String key, boolean hovered) {
      float current = this.pageHoverAnim.getOrDefault(key, 0.0F);
      float target = hovered ? 1.0F : 0.0F;
      float delta = Math.min(0.05F, Math.max(this.sidebarDelta, 0.001F));
      current += (target - current) * (float)(1.0D - Math.exp(-16.0D * delta));
      this.pageHoverAnim.put(key, current);
      return current;
   }

   private boolean smoothAnimationsEnabled() {
      ClickGui settings = Client.get().moduleManager().get(ClickGui.class);
      return settings == null || settings.smoothAnimations.getValue();
   }

   private float drawPageHeader(Yt draw, GuiIcons.Icon icon, String title, String subtitle,
      float gx, float gy, float gw, float globalAnim) {
      float chip = 26.0F * S;
      float top = gy + 3.0F * S;
      boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, gx, top, chip, chip);
      float hover = this.pageHover("pagehdr", hovered);
      int accent = Up.client();
      vr.glow(gx, top, chip, chip, Up.replAlpha(accent, (0.18F + 0.22F * hover) * globalAnim), chip * 0.34F, 9.0F * S, 0.8F);
      vr.rect(gx, top, chip, chip, Up.replAlpha(accent, (0.14F + 0.08F * hover) * globalAnim), chip * 0.34F);
      vr.outline(gx, top, chip, chip, 0.6F * S, Up.replAlpha(accent, (0.38F + 0.4F * hover) * globalAnim), chip * 0.34F);
      GuiIcons.draw(icon, gx + chip * 0.25F, top + chip * 0.25F, chip * 0.5F,
         Up.replAlpha(accent, globalAnim), this.iconMotions.computeIfAbsent(icon, k -> new GuiIcons.Motion()),
         hovered, this.smoothAnimationsEnabled());
      float textX = gx + chip + 9.0F * S;
      draw.draw(title, textX, top + 0.5F * S, 9.5F * S, Up.getColor(255, globalAnim * 0.96F));
      draw.draw(subtitle, textX, top + 15.0F * S, 5.1F * S, Up.getColor(255, globalAnim * 0.4F));
      vr.gradientRect(gx, top + chip + 4.5F * S, gw, 0.9F * S,
         new int[]{Up.replAlpha(accent, 0.0F), Up.replAlpha(accent, 0.8F * globalAnim),
            Up.replAlpha(accent, 0.8F * globalAnim), Up.replAlpha(accent, 0.0F)}, 0.45F * S);
      return gy + PAGE_HEADER_H * S;
   }

   private void drawPageBadge(Yt draw, String label, GuiIcons.Icon icon, int color, float gx, float gy, float gw, float globalAnim) {
      float width = draw.getWidth(label, 5.4F * S) + (icon == null ? 14.0F * S : 30.0F * S);
      float height = 15.0F * S;
      float x = gx + gw - width;
      float y = gy + 8.0F * S;
      vr.rect(x, y, width, height, Up.replAlpha(color, 0.12F * globalAnim), height * 0.5F);
      vr.outline(x, y, width, height, 0.5F * S, Up.replAlpha(color, 0.36F * globalAnim), height * 0.5F);
      float textX = x + 7.0F * S;
      if (icon != null) {
         GuiIcons.draw(icon, x + 6.0F * S, y + (height - 8.0F * S) * 0.5F, 8.0F * S,
            Up.replAlpha(color, globalAnim * 0.9F), null, false, false);
         textX = x + 17.0F * S;
      }
      draw.draw(label, textX, y + (height - 5.4F * S) * 0.5F, 5.4F * S, Up.replAlpha(color, globalAnim * 0.92F));
   }

   private float chipWidth(Yt draw, String label) {
      return draw.getWidth(label, 5.0F * S) + 12.0F * S;
   }

   private float drawChip(Yt draw, String label, float x, float y, float alpha, boolean accent, float hover) {
      float width = this.chipWidth(draw, label);
      float height = 12.0F * S;
      int color = accent ? Up.client() : Up.getColor(255);
      vr.rect(x, y, width, height, Up.replAlpha(color, (accent ? 0.16F + 0.08F * hover : 0.055F + 0.04F * hover) * alpha), height * 0.5F);
      vr.outline(x, y, width, height, 0.5F * S, Up.replAlpha(color, (accent ? 0.5F : 0.14F) * alpha), height * 0.5F);
      draw.drawCentered(label, x + width * 0.5F, y + (height - 5.0F * S) * 0.5F, 5.0F * S,
         Up.getColor(255, alpha * (accent ? 0.92F : 0.62F)));
      return width;
   }

   private void mConfigsPage(Yt draw, float gx, float gy, float gw, float gh, float globalAnim) {
      List<String> configs = this.cachedConfigs();
      java.util.Set<String> withBackup = Client.get().configManager().configsWithBackup();
      int accent = Up.client();
      float y = this.drawPageHeader(draw, GuiIcons.Icon.CONFIGS, "Configurations",
         "Save, load and share complete setups", gx, gy, gw, globalAnim);
      this.drawPageBadge(draw, configs.size() + " saved", GuiIcons.Icon.SAVE, accent, gx, gy, gw, globalAnim);
      y += 5.0F * S;

      float searchH = 20.0F * S;
      this.cfgSearchY = y;
      this.cfgSearchH = searchH;
      this.drawPageInput(draw, "configSearch", "Search configs", this.configFilter, gx, y, gw, searchH, globalAnim);
      y += searchH + 6.0F * S;

      float nameH = 22.0F * S;
      float saveWidth = 58.0F * S;
      this.cfgNameY = y;
      this.cfgNameH = nameH;
      this.drawPageInput(draw, "configName", "Name this setup", this.configNameDraft, gx, y, gw - saveWidth - 6.0F * S,
         nameH, globalAnim);
      this.drawPageButton(draw, "Save", gx + gw - saveWidth, y, saveWidth, nameH, globalAnim, true);
      y += nameH + 6.0F * S;

      float actionGap = 5.0F * S;
      float actionWidth = (gw - actionGap * 3.0F) / 4.0F;
      float actionHeight = 22.0F * S;
      this.cfgActionsY = y;
      this.cfgActionH = actionHeight;
      this.cfgActionW = actionWidth;
      this.cfgActionGap = actionGap;
      this.drawPageButton(draw, "Paste", gx, y, actionWidth, actionHeight, globalAnim, false);
      this.drawPageButton(draw, "Copy JSON", gx + actionWidth + actionGap, y, actionWidth, actionHeight, globalAnim, false);
      this.drawPageButton(draw, this.renamingConfig ? "Rename now" : "Rename", gx + (actionWidth + actionGap) * 2.0F, y,
         actionWidth, actionHeight, globalAnim, false);
      this.drawPageButton(draw, this.pendingConfigDelete != null ? "Confirm" : "Delete", gx + (actionWidth + actionGap) * 3.0F, y,
         actionWidth, actionHeight, globalAnim, this.pendingConfigDelete != null);
      y += actionHeight + 5.0F * S;

      if (!this.configFeedback.isEmpty() && System.currentTimeMillis() < this.configFeedbackUntil) {
         draw.drawFadingText(this.configFeedback, gx + 2.0F * S, y, gw - 4.0F * S,
            Up.getColor(255, globalAnim * 0.68F), 5.4F * S);
         y += 13.0F * S;
      }
      float listY = y + 2.0F * S;
      float listBottom = gy + gh - 4.0F * S;
      float viewport = Math.max(0.0F, listBottom - listY);
      this.cfgListY = listY;
      this.pageScrollTop = listY;
      this.pageScrollHeight = viewport;
      List<String> filtered = new ArrayList<>();
      String needle = this.configFilter.trim().toLowerCase(java.util.Locale.ROOT);
      for (String name : configs) {
         if (needle.isEmpty() || name.toLowerCase(java.util.Locale.ROOT).contains(needle)) filtered.add(name);
      }
      float rowH = 34.0F * S;
      this.cfgRowH = rowH;
      dt.enable(gx, listY, gw, viewport, 2.0F);
      for (int i = 0; i < filtered.size(); i++) {
         String name = filtered.get(i);
         float rowY = listY + (float)i * (rowH + 4.0F * S) - this.f1147;
         if (rowY + rowH < listY || rowY > listBottom) continue;
         boolean selected = name.equals(this.selectedConfig);
         boolean active = name.equals(this.lastLoadedConfig);
         boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, gx, rowY, gw, rowH);
         float hover = this.pageHover("cfg:" + name, hovered && !selected);
         vr.rect(gx, rowY, gw, rowH, selected
            ? Up.replAlpha(accent, 0.15F * globalAnim)
            : Up.getColor(255, (int)((11.0F + 5.0F * hover) * globalAnim)), 6.0F * S);
         vr.outline(gx, rowY, gw, rowH, 0.5F * S, selected
            ? Up.replAlpha(accent, 0.5F * globalAnim)
            : Up.getColor(255, (int)((11.0F + 10.0F * hover) * globalAnim)), 6.0F * S);
         if (selected) {
            vr.rect(gx + 1.5F * S, rowY + 6.0F * S, 2.5F * S, rowH - 12.0F * S,
               Up.replAlpha(accent, globalAnim), 1.2F * S);
         }
         float iconSize = 20.0F * S;
         float iconY = rowY + (rowH - iconSize) / 2.0F;
         vr.rect(gx + 9.0F * S, iconY, iconSize, iconSize,
            Up.replAlpha(active ? accent : Up.getColor(255), (active ? 0.18F : 0.07F) * globalAnim), iconSize * 0.3F);
         GuiIcons.draw(GuiIcons.Icon.SAVE, gx + 9.0F * S + iconSize * 0.27F, iconY + iconSize * 0.27F, iconSize * 0.46F,
            Up.replAlpha(active ? accent : Up.getColor(255), globalAnim * (active ? 0.95F : 0.6F)), null, false, false);
         float textX = gx + 9.0F * S + iconSize + 8.0F * S;
         String info = active ? "ACTIVE" : "CONFIG";
         if (selected && this.selectedConfigSummary != null) {
            info = (active ? "ACTIVE / " : "") + this.selectedConfigSummary;
         }
         draw.drawFadingText(name, textX, rowY + 8.0F * S, gw - 160.0F * S,
            Up.getColor(255, globalAnim * (selected ? 0.96F : 0.82F)), 6.2F * S);
         draw.drawFadingText(info, textX, rowY + 20.0F * S, gw - 160.0F * S,
            Up.getColor(255, globalAnim * (selected || active ? 0.62F : 0.34F)), 4.6F * S);
         float buttonH = rowH - 12.0F * S;
         float buttonY = rowY + 6.0F * S;
         if (withBackup.contains(name)) {
            this.drawPageButton(draw, "Restore", gx + gw - 90.0F * S, buttonY, 40.0F * S, buttonH, globalAnim, false);
         }
         this.drawPageButton(draw, "Load", gx + gw - 46.0F * S, buttonY, 40.0F * S, buttonH, globalAnim, selected);
      }
      dt.disable();
      if (filtered.isEmpty()) {
         String empty = configs.isEmpty() ? "No configs saved yet" : "No configs match this search";
         draw.drawCentered(empty, gx + gw * 0.5F, listY + 12.0F * S, 6.0F * S,
            Up.getColor(255, globalAnim * 0.48F));
      }
      this.f1148 = Math.max(0.0F, filtered.size() * (rowH + 4.0F * S) - viewport);
   }

   private void mKeybindsPage(Yt draw, float gx, float gy, float gw, float gh, float globalAnim) {
      List<Module> modules = this.getFilteredModules();
      java.util.Set<Integer> conflicts = this.boundKeyConflicts();
      int boundCount = 0;
      for (Module module : Client.get().moduleManager().values()) if (module.getKey() > 0) boundCount++;
      int accent = Up.client();
      float y = this.drawPageHeader(draw, GuiIcons.Icon.KEYBINDS, "Keybinds",
         "Assign module hotkeys on a live keyboard", gx, gy, gw, globalAnim);
      this.drawPageBadge(draw, boundCount + " bound", GuiIcons.Icon.LINK, accent, gx, gy, gw, globalAnim);
      y += 5.0F * S;

      float searchH = 20.0F * S;
      this.kbSearchY = y;
      this.kbSearchH = searchH;
      this.drawPageInput(draw, "keybindSearch", "Find a module", this.keybindFilter, gx, y, gw, searchH, globalAnim);
      y += searchH + 6.0F * S;

      boolean hasTarget = this.selectedBindModule != null;
      float targetH = 30.0F * S;
      this.kbTargetY = y;
      vr.rect(gx, y, gw, targetH, Up.replAlpha(accent, (hasTarget ? 0.12F : 0.05F) * globalAnim), 6.0F * S);
      vr.outline(gx, y, gw, targetH, 0.5F * S, Up.replAlpha(accent, (hasTarget ? 0.5F : 0.16F) * globalAnim), 6.0F * S);
      GuiIcons.draw(GuiIcons.Icon.LOCK, gx + 9.0F * S, y + (targetH - 15.0F * S) * 0.5F, 15.0F * S,
         Up.replAlpha(hasTarget ? accent : Up.getColor(255), globalAnim * (hasTarget ? 0.95F : 0.4F)), null, false, false);
      String targetText = this.awaitingBind && hasTarget ? "Press a key for " + this.selectedBindModule.getName()
         : hasTarget ? this.selectedBindModule.getName() : "Select a module to bind";
      String targetSub = this.awaitingBind && hasTarget ? "listening for input"
         : hasTarget ? "click a key below, or right-click a module to clear"
         : "click any module in the list below to start";
      draw.drawFadingText(targetText, gx + 30.0F * S, y + 7.0F * S, gw - 40.0F * S,
         Up.replAlpha(hasTarget ? accent : Up.getColor(255), globalAnim * (hasTarget ? 0.95F : 0.5F)), 6.4F * S);
      draw.drawFadingText(targetSub, gx + 30.0F * S, y + 18.0F * S, gw - 40.0F * S,
         Up.getColor(255, globalAnim * 0.4F), 4.7F * S);
      y += targetH + 8.0F * S;

      String[][] rows = keyboardRows();
      float keyHeight = 18.0F * S;
      float keyGap = 2.5F * S;
      this.kbKeysY = y;
      this.kbKeyH = keyHeight;
      this.kbKeyGap = keyGap;
      for (int row = 0; row < rows.length; row++) {
         float rowWidth = keyboardRowWidth(rows[row], keyGap);
         float keyX = gx + (gw - rowWidth) * 0.5F;
         float keyY = y + (keyHeight + keyGap) * row;
         for (String label : rows[row]) {
            float keyWidth = keyWidth(label);
            int key = keyCodeForLabel(label);
            boolean bound = key >= 0 && this.moduleForKey(key) != null;
            boolean conflict = key >= 0 && conflicts.contains(key);
            boolean selected = key >= 0 && this.selectedBindModule != null && this.selectedBindModule.getKey() == key;
            boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, keyX, keyY, keyWidth, keyHeight);
            float hover = this.pageHover("kb:" + label, hovered);
            int fill;
            if (conflict) {
               float pulse = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 220.0);
               fill = Up.getColor(235, 90, 90, (int)((46.0F + 34.0F * pulse) * globalAnim));
            } else if (selected) {
               fill = Up.replAlpha(accent, (0.58F + 0.1F * hover) * globalAnim);
            } else if (bound) {
               fill = Up.replAlpha(accent, (0.16F + 0.1F * hover) * globalAnim);
            } else {
               fill = Up.getColor(255, (int)((16.0F + 6.0F * hover) * globalAnim));
            }
            vr.rect(keyX, keyY, keyWidth, keyHeight, fill, 4.0F * S);
            int edge = conflict ? Up.getColor(235, 90, 90, globalAnim)
               : selected ? Up.replAlpha(accent, globalAnim)
               : bound ? Up.replAlpha(accent, (0.42F + 0.3F * hover) * globalAnim)
               : Up.getColor(255, (int)((11.0F + 15.0F * hover) * globalAnim));
            vr.outline(keyX, keyY, keyWidth, keyHeight, 0.6F * S, edge, 4.0F * S);
            if (conflict || selected) {
               vr.glow(keyX, keyY, keyWidth, keyHeight,
                  conflict ? Up.getColor(235, 90, 90, 0.35F * globalAnim) : Up.replAlpha(accent, 0.35F * globalAnim),
                  4.0F * S, 7.0F * S, 0.85F);
            }
            String keyLabel = keyDisplayLabel(label);
            float labelSize = keyLabel.length() > 3 ? 4.3F * S : 5.2F * S;
            draw.drawCentered(keyLabel, keyX + keyWidth * 0.5F, keyY + (keyHeight - labelSize) * 0.5F, labelSize,
               conflict ? Up.getColor(255, 255, 255, globalAnim)
                  : Up.getColor(255, globalAnim * (bound || selected ? 0.97F : 0.55F + 0.3F * hover)));
            if (hovered) {
               Module owner = key >= 0 ? this.moduleForKey(key) : null;
               if (owner != null) this.pageTooltip = owner.getName() + "  -  " + (conflict ? "duplicate binding" : "bound");
            }
            keyX += keyWidth + keyGap;
         }
      }

      float listY = y + rows.length * (keyHeight + keyGap) + 9.0F * S;
      draw.draw("Module list", gx, listY, 5.2F * S, Up.getColor(255, globalAnim * 0.42F));
      listY += 10.0F * S;
      float listBottom = gy + gh - 4.0F * S;
      float viewport = Math.max(0.0F, listBottom - listY);
      this.kbListY = listY;
      this.pageScrollTop = listY;
      this.pageScrollHeight = viewport;
      float rowH = 24.0F * S;
      this.kbRowH = rowH;
      dt.enable(gx, listY, gw, viewport, 2.0F);
      for (int i = 0; i < modules.size(); i++) {
         Module module = modules.get(i);
         float rowY = listY + (float)i * (rowH + 3.0F * S) - this.f1147;
         if (rowY + rowH < listY || rowY > listBottom) continue;
         boolean selected = module == this.selectedBindModule;
         boolean bound = module.getKey() > 0;
         boolean conflict = bound && conflicts.contains(module.getKey());
         boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, gx, rowY, gw, rowH);
         float hover = this.pageHover("kbm:" + module.getName(), hovered && !selected);
         vr.rect(gx, rowY, gw, rowH, selected
            ? Up.replAlpha(accent, 0.15F * globalAnim)
            : Up.getColor(255, (int)((11.0F + 5.0F * hover) * globalAnim)), 5.0F * S);
         if (selected) vr.rect(gx + 1.5F * S, rowY + 5.0F * S, 2.5F * S, rowH - 10.0F * S,
            Up.replAlpha(accent, globalAnim), 1.2F * S);
         if (conflict) vr.outline(gx, rowY, gw, rowH, 0.6F * S, Up.getColor(235, 90, 90, 0.65F * globalAnim), 5.0F * S);
         draw.drawFadingText(module.getName(), gx + 9.0F * S, rowY + (rowH - 6.0F * S) * 0.5F, gw - 110.0F * S,
            Up.getColor(255, globalAnim * (selected ? 0.95F : 0.8F)), 5.8F * S);
         String keyName = bound ? SoundUtil.keyName(module.getKey()).replace("NONE", "-") : "-";
         float pillW = draw.getWidth(keyName, 5.0F * S) + 14.0F * S;
         float pillH = 16.0F * S;
         float pillX = gx + gw - pillW - 46.0F * S;
         float pillY = rowY + (rowH - pillH) * 0.5F;
         int pillColor = conflict ? Up.getColor(235, 90, 90) : accent;
         vr.rect(pillX, pillY, pillW, pillH, Up.replAlpha(pillColor, (bound ? 0.16F : 0.05F) * globalAnim), pillH * 0.5F);
         vr.outline(pillX, pillY, pillW, pillH, 0.5F * S, Up.replAlpha(pillColor, (bound ? 0.55F : 0.14F) * globalAnim), pillH * 0.5F);
         draw.drawCentered(keyName, pillX + pillW * 0.5F, pillY + (pillH - 5.0F * S) * 0.5F, 5.0F * S,
            conflict ? Up.getColor(235, 90, 90, globalAnim) : Up.getColor(255, globalAnim * (bound ? 0.85F : 0.35F)));
         if (conflict) {
            String duplicate = "DUPLICATE";
            float dupW = draw.getWidth(duplicate, 4.2F * S);
            draw.draw(duplicate, pillX - dupW - 6.0F * S, rowY + (rowH - 4.2F * S) * 0.5F, 4.2F * S,
               Up.getColor(235, 90, 90, 0.85F * globalAnim));
         }
         draw.draw("Clear", gx + gw - 34.0F * S, rowY + (rowH - 4.6F * S) * 0.5F, 4.6F * S,
            Up.getColor(255, globalAnim * (bound ? (hovered ? 0.9F : 0.6F) : 0.22F)));
      }
      dt.disable();
      if (modules.isEmpty()) {
         draw.drawCentered("No modules found", gx + gw * 0.5F, listY + 8.0F * S, 5.5F * S,
            Up.getColor(255, globalAnim * 0.45F));
      }
      this.f1148 = Math.max(0.0F, modules.size() * (rowH + 3.0F * S) - viewport);
   }

   private void mThemesPage(Yt draw, float gx, float gy, float gw, float gh, float globalAnim) {
      Theme activeStyle = Client.get().guiManager().getCurrentTheme();
      dev.clutch.theme.Theme activePalette = xo.get().getActive();
      int accent = activeStyle.getClient();
      String activeName = activeStyle == Theme.CUSTOM ? activePalette.name : activeStyle.getName();
      float y = this.drawPageHeader(draw, GuiIcons.Icon.THEMES, "Themes",
         "Live previews, styles and your saved palettes", gx, gy, gw, globalAnim);
      this.drawPageBadge(draw, activeName, GuiIcons.Icon.STAR, accent, gx, gy, gw, globalAnim);
      y += 5.0F * S;

      float nameH = 22.0F * S;
      float newWidth = 58.0F * S;
      float editWidth = 64.0F * S;
      this.thNameY = y;
      this.thNameH = nameH;
      this.thNewX = gx + gw - newWidth - editWidth - 6.0F * S;
      this.thNewW = newWidth;
      this.thEditX = gx + gw - editWidth;
      this.thEditW = editWidth;
      this.drawPageInput(draw, "themeName", "New palette name", this.themeNameDraft, gx, y,
         gw - newWidth - editWidth - 12.0F * S, nameH, globalAnim);
      this.drawPageButton(draw, "+ Create", this.thNewX, y, newWidth, nameH, globalAnim, false);
      this.drawPageButton(draw, "Edit active", this.thEditX, y, editWidth, nameH, globalAnim, true);
      y += nameH + 8.0F * S;

      float heroH = 62.0F * S;
      boolean heroHovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, gx, y, gw, heroH);
      float heroHover = this.pageHover("themes:hero", heroHovered);
      float heroY = y - heroHover * 1.5F * S;
      vr.rect(gx, heroY, gw, heroH, Up.getColor(255, (int)((12.0F + 4.0F * heroHover) * globalAnim)), 8.0F * S);
      vr.outline(gx, heroY, gw, heroH, 0.6F * S, Up.replAlpha(accent, (0.45F + 0.3F * heroHover) * globalAnim), 8.0F * S);
      float previewW = Math.min(300.0F * S, gw * 0.6F);
      this.drawGuiThemePreview(gx + 9.0F * S, heroY + 9.0F * S, previewW, heroH - 18.0F * S,
         activeStyle.getRect(), activeStyle.getRectTwo(), activeStyle.getClient(), activeStyle.getText(), activeStyle.getText_dark(),
         activePalette.get(2), activePalette.get(5), activePalette.get(6), globalAnim);
      float infoX = gx + previewW + 20.0F * S;
      draw.draw("ACTIVE THEME", infoX, heroY + 9.0F * S, 4.8F * S, Up.getColor(255, globalAnim * 0.4F));
      draw.drawFadingText(activeName, infoX, heroY + 18.0F * S, gw - previewW - 32.0F * S,
         Up.replAlpha(accent, globalAnim * 0.95F), 8.0F * S);
      int[] swatches = {activeStyle.getClient(), activeStyle.getRect(), activeStyle.getRectTwo(), activeStyle.getText()};
      float swatchX = infoX;
      float swatchY = heroY + heroH - 24.0F * S;
      for (int color : swatches) {
         vr.rect(swatchX, swatchY, 15.0F * S, 15.0F * S, Up.replAlpha(color, globalAnim), 4.0F * S);
         vr.outline(swatchX, swatchY, 15.0F * S, 15.0F * S, 0.5F * S, Up.getColor(255, globalAnim * 0.12F), 4.0F * S);
         swatchX += 19.0F * S;
      }
      y += heroH + 10.0F * S;

      draw.draw("Styles", gx, y, 5.2F * S, Up.getColor(255, globalAnim * 0.42F));
      y += 11.0F * S;
      this.thStylesY = y;
      Theme[] styles = Theme.values();
      float styleGap = 5.0F * S;
      float styleWidth = (gw - styleGap * 2.0F) / 3.0F;
      float styleHeight = 30.0F * S;
      this.thCardW = styleWidth;
      this.thCardH = styleHeight;
      this.thCardGap = styleGap;
      for (int i = 0; i < styles.length; i++) {
         Theme style = styles[i];
         float cardX = gx + (i % 3) * (styleWidth + styleGap);
         float cardY = y + (i / 3) * (styleHeight + 5.0F * S);
         boolean selected = style == activeStyle;
         boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, cardX, cardY, styleWidth, styleHeight);
         float hover = this.pageHover("themes:style:" + style.name(), hovered);
         float cardTop = cardY - hover * 2.0F * S;
         vr.rect(cardX, cardTop, styleWidth, styleHeight, selected
            ? Up.replAlpha(style.getClient(), 0.16F * globalAnim)
            : Up.getColor(255, (int)((12.0F + 5.0F * hover) * globalAnim)), 6.0F * S);
         vr.outline(cardX, cardTop, styleWidth, styleHeight, 0.6F * S, selected
            ? Up.replAlpha(style.getClient(), 0.8F * globalAnim)
            : Up.getColor(255, (int)((13.0F + 14.0F * hover) * globalAnim)), 6.0F * S);
         if (selected || hover > 0.01F) {
            vr.glow(cardX, cardTop, styleWidth, styleHeight,
               Up.replAlpha(style.getClient(), (selected ? 0.24F : 0.14F * hover) * globalAnim), 6.0F * S, 10.0F * S, 0.8F);
         }
         float previewWidth = Math.min(30.0F * S, styleWidth * 0.34F);
         dev.clutch.theme.Theme previewPalette = style == Theme.CUSTOM ? activePalette : null;
         this.drawGuiThemePreview(cardX + 4.0F * S, cardTop + 4.0F * S, previewWidth, styleHeight - 8.0F * S,
            style.getRect(), style.getRectTwo(), style.getClient(), style.getText(), style.getText_dark(),
            previewPalette == null ? Up.replAlpha(style.getClient(), 0.38F) : previewPalette.get(2),
            previewPalette == null ? style.getClient() : previewPalette.get(5),
            previewPalette == null ? style.getRectTwo() : previewPalette.get(6), globalAnim);
         draw.drawFadingText(style.getName(), cardX + previewWidth + 9.0F * S, cardTop + 8.0F * S,
            styleWidth - previewWidth - 20.0F * S,
            Up.getColor(255, globalAnim * (selected ? 0.95F : 0.68F)), 5.6F * S);
         if (selected) {
            float checkSize = 9.0F * S;
            float checkX = cardX + styleWidth - checkSize - 5.0F * S;
            float checkY = cardTop + 5.0F * S;
            vr.rect(checkX, checkY, checkSize, checkSize, Up.replAlpha(style.getClient(), globalAnim), checkSize * 0.5F);
            GuiIcons.draw(GuiIcons.Icon.CHECK, checkX + checkSize * 0.2F, checkY + checkSize * 0.2F, checkSize * 0.6F,
               Up.getColor(16, 18, 24, globalAnim), null, false, false);
         }
      }
      y += ((styles.length + 2) / 3) * (styleHeight + 5.0F * S) + 8.0F * S;

      draw.draw("Saved palettes", gx, y, 5.2F * S, Up.getColor(255, globalAnim * 0.42F));
      y += 11.0F * S;

      List<dev.clutch.theme.Theme> palettes = this.userPalettes();
      float listY = y;
      float listBottom = gy + gh - 4.0F * S;
      float viewport = Math.max(0.0F, listBottom - listY);
      this.thPalY = listY;
      this.pageScrollTop = listY;
      this.pageScrollHeight = viewport;
      float cardH = 56.0F * S;
      float paletteGap = 5.0F * S;
      float cardW = (gw - paletteGap * 2.0F) / 3.0F;
      this.thPalW = cardW;
      this.thPalH = cardH;
      this.thPalGap = paletteGap;
      dt.enable(gx, listY, gw, viewport, 2.0F);
      for (int i = 0; i < palettes.size(); i++) {
         dev.clutch.theme.Theme palette = palettes.get(i);
         float cardX = gx + (i % 3) * (cardW + paletteGap);
         float cardY = listY + (float)(i / 3) * (cardH + paletteGap) - this.f1147;
         if (cardY + cardH < listY || cardY > listBottom) continue;
         boolean selected = palette == activePalette;
         boolean deleting = this.pendingPaletteDelete != null && this.pendingPaletteDelete.equals(palette.name);
         boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, cardX, cardY, cardW, cardH);
         float hover = this.pageHover("themes:pal:" + palette.name, hovered);
         float cardTop = cardY - hover * 2.0F * S;
         vr.rect(cardX, cardTop, cardW, cardH, selected
            ? Up.replAlpha(palette.get(0), 0.14F * globalAnim)
            : Up.getColor(255, (int)((11.0F + 5.0F * hover) * globalAnim)), 7.0F * S);
         vr.outline(cardX, cardTop, cardW, cardH, 0.6F * S, deleting
            ? Up.getColor(235, 90, 90, 0.75F * globalAnim)
            : selected ? Up.replAlpha(palette.get(0), 0.85F * globalAnim)
            : Up.getColor(255, (int)((12.0F + 14.0F * hover) * globalAnim)), 7.0F * S);
         if (selected || hover > 0.01F) {
            vr.glow(cardX, cardTop, cardW, cardH,
               Up.replAlpha(palette.get(0), (selected ? 0.22F : 0.12F * hover) * globalAnim), 7.0F * S, 11.0F * S, 0.8F);
         }
         this.drawPalettePreview(palette, cardX + 6.0F * S, cardTop + 6.0F * S, cardW - 12.0F * S, 26.0F * S, globalAnim);
         draw.drawFadingText(palette.name, cardX + 6.0F * S, cardTop + 37.0F * S, cardW - 46.0F * S,
            Up.replAlpha(palette.get(3), globalAnim * (selected ? 0.98F : 0.72F)), 5.6F * S);
         int[] strip = {palette.get(0), palette.get(5), palette.get(3)};
         for (int color = 0; color < strip.length; color++) {
            vr.rect(cardX + 6.0F * S + color * 9.0F * S, cardTop + 47.0F * S, 7.0F * S, 4.0F * S,
               Up.replAlpha(strip[color], globalAnim), 1.5F * S);
         }
         if (selected) {
            vr.rect(cardX + cardW - 12.0F * S, cardTop + 6.0F * S, 7.0F * S, 7.0F * S,
               Up.replAlpha(palette.get(0), globalAnim), 3.5F * S);
         }
         this.drawPageButton(draw, deleting ? "Del?" : "Edit", cardX + cardW - 34.0F * S, cardTop + 34.0F * S,
            28.0F * S, 16.0F * S, globalAnim, selected);
      }
      dt.disable();
      if (palettes.isEmpty()) {
         draw.draw("No saved palettes yet", gx + 2.0F * S, listY + 8.0F * S, 5.2F * S,
            Up.getColor(255, globalAnim * 0.42F));
      }
      int paletteRows = (palettes.size() + 2) / 3;
      this.f1148 = Math.max(0.0F, paletteRows * (cardH + paletteGap) - viewport);
   }

   private void drawPalettePreview(dev.clutch.theme.Theme palette, float x, float y, float width, float height, float alpha) {
      this.drawGuiThemePreview(x, y, width, height, palette.get(1), palette.get(7), palette.get(0),
         palette.get(3), palette.get(4), palette.get(2), palette.get(5), palette.get(6), alpha);
   }

   private void drawGuiThemePreview(float x, float y, float width, float height, int background, int sidebarColor,
                                   int accent, int text, int secondary, int outline, int element, int separator,
                                   float alpha) {
      if (width < 12.0F * S || height < 6.0F * S || alpha <= 0.0F) return;
      float radius = Math.min(3.0F * S, height * 0.2F);
      vs.ys.rect(x, y, width, height, Up.replAlpha(background, alpha), radius);
      vs.ys.outline(x, y, width, height, Math.max(0.35F * S, height * 0.025F), Up.replAlpha(outline, alpha), radius);

      float inset = Math.min(1.0F * S, height * 0.08F);
      float railWidth = Math.max(4.0F * S, width * 0.105F);
      float railHeight = height - inset * 2.0F;
      if (railWidth >= width - inset * 3.0F) railWidth = width * 0.17F;
      vs.ys.rect(x + inset, y + inset, railWidth, railHeight,
         Up.replAlpha(sidebarColor, alpha), Math.min(radius, railWidth * 0.25F));

      float logoSize = Math.min(2.8F * S, Math.min(railWidth * 0.52F, railHeight * 0.2F));
      vs.ys.rect(x + inset + (railWidth - logoSize) / 2.0F, y + inset + 1.0F * S,
         logoSize, logoSize, Up.replAlpha(accent, alpha), logoSize * 0.28F);
      float navY = y + inset + logoSize + 2.0F * S;
      float navWidth = Math.max(1.2F * S, railWidth * 0.34F);
      for (int i = 0; i < 3; i++) {
         float navAlpha = i == 0 ? 0.95F : 0.34F;
         vs.ys.rect(x + inset + (railWidth - navWidth) / 2.0F, navY + i * 2.3F * S,
            navWidth, Math.max(0.8F * S, 1.0F * S),
            Up.replAlpha(i == 0 ? accent : secondary, alpha * navAlpha), 0.6F * S);
      }

      float contentX = x + inset + railWidth + 2.2F * S;
      float contentRight = x + width - inset - 1.2F * S;
      float contentWidth = contentRight - contentX;
      if (contentWidth <= 3.0F * S) return;
      float headerY = y + inset + 1.2F * S;
      float headerLine = Math.max(0.8F * S, height * 0.045F);
      vs.ys.rect(contentX, headerY, contentWidth * 0.3F, headerLine,
         Up.replAlpha(text, alpha * 0.8F), headerLine / 2.0F);
      float themeChipWidth = Math.max(2.2F * S, contentWidth * 0.15F);
      vs.ys.rect(contentRight - themeChipWidth, headerY - 0.35F * S, themeChipWidth, headerLine + 0.7F * S,
         Up.replAlpha(accent, alpha * 0.8F), headerLine);

      float separatorY = y + inset + Math.max(4.0F * S, height * 0.3F);
      vs.ys.rect(contentX, separatorY, contentWidth, Math.max(0.45F * S, height * 0.025F),
         Up.replAlpha(separator, alpha * 0.78F), 0.3F * S);
      float rowsY = separatorY + 1.1F * S;
      float rowsHeight = y + height - inset - rowsY;
      if (rowsHeight <= 0.8F * S) return;
      float gap = Math.max(0.55F * S, contentWidth * 0.018F);
      float colWidth = Math.max(1.0F * S, (contentWidth - gap) / 2.0F);
      float rowHeight = Math.max(0.8F * S, (rowsHeight - gap * 2.0F) / 3.0F);
      int card = Up.interpolate(background, element, 0.16);
      for (int i = 0; i < 3; i++) {
         float rowY = rowsY + i * (rowHeight + gap);
         for (int column = 0; column < 2; column++) {
            float cardX = contentX + column * (colWidth + gap);
            vs.ys.rect(cardX, rowY, colWidth, rowHeight, Up.replAlpha(card, alpha), rowHeight * 0.3F);
            float labelWidth = colWidth * (column == 0 ? 0.48F : 0.4F);
            vs.ys.rect(cardX + Math.max(0.65F * S, rowHeight * 0.24F), rowY + rowHeight * 0.43F,
               Math.max(0.65F * S, labelWidth), Math.max(0.5F * S, rowHeight * 0.12F),
               Up.replAlpha(i == 0 && column == 0 ? text : secondary, alpha * (i == 0 ? 0.8F : 0.48F)),
               rowHeight * 0.1F);
            float toggleWidth = Math.min(colWidth * 0.2F, Math.max(1.4F * S, rowHeight * 0.72F));
            float toggleHeight = Math.max(0.85F * S, rowHeight * 0.46F);
            float toggleX = cardX + colWidth - toggleWidth - rowHeight * 0.15F;
            float toggleY = rowY + (rowHeight - toggleHeight) / 2.0F;
            vs.ys.rect(toggleX, toggleY, toggleWidth, toggleHeight,
               Up.replAlpha(i == 0 && column == 0 ? accent : secondary, alpha * (i == 0 && column == 0 ? 0.95F : 0.24F)),
               toggleHeight / 2.0F);
         }
      }
   }

   private void handlePageClick(String page, float mouseX, float mouseY, float gx, float gy, float gw, float gh, int button) {
      if (button != 0 && button != 1) return;
      this.pageTextFocus = null;
      if ("Optimization".equals(page)) {
         for (int i = 0; i < 3; i++) {
            float rowY = this.optListTop + (float)i * (this.optCardH + this.optCardGap);
            if (button == 0 && PacketUtil.isHovered(mouseX, mouseY, gx, rowY - 3.0F * S, gw, this.optCardH + 3.0F * S)) {
               this.optimizationPreset = i;
               this.applyOptimizationPreset(i);
               return;
            }
         }
      } else if ("Settings".equals(page)) {
         ClickGui module = Client.get().moduleManager().get(ClickGui.class);
         if (module == null) return;
         float listTop = gy + 24.0F * S;
         float listBottom = gy + gh - 3.0F * S;
         if (mouseY < listTop || mouseY > listBottom) return;
         float settingX = gx + 8.0F * S;
         float settingWidth = gw - 16.0F * S;
         float y = listTop - this.f1147;
         Yt draw = GuiFonts.regular();
         for (List<Setting<?>> group : this.clickGuiSettingsGroups(module)) {
            y += 16.0F * S;
            for (Setting<?> setting : group) {
               float height = this.m1412(module, setting, settingWidth, draw);
               if (height <= 0.0F) continue;
               if (PacketUtil.isHovered(mouseX, mouseY, settingX, y, settingWidth, height)) {
                  this.handleClickGuiSetting(module, setting, settingX, y, settingWidth, mouseX, mouseY, button, draw);
                  return;
               }
               y += height + 3.0F * S;
            }
            y += 4.0F * S;
         }
      } else if ("Configs".equals(page)) {
         this.handleConfigClick(mouseX, mouseY, gx, gy, gw, gh, button);
      } else if ("Keybinds".equals(page)) {
         this.handleKeybindClick(mouseX, mouseY, gx, gy, gw, gh, button);
      } else if ("Themes".equals(page)) {
         this.handleThemeClick(mouseX, mouseY, gx, gy, gw, gh, button);
      }
   }

   private void handleConfigClick(float mouseX, float mouseY, float gx, float gy, float gw, float gh, int button) {
      if (PacketUtil.isHovered(mouseX, mouseY, gx, this.cfgSearchY, gw, this.cfgSearchH)) {
         this.focusPageField("configSearch", false);
         return;
      }
      float saveWidth = 58.0F * S;
      if (PacketUtil.isHovered(mouseX, mouseY, gx, this.cfgNameY, gw - saveWidth - 6.0F * S, this.cfgNameH)) {
         this.focusPageField("configName", false);
         return;
      }
      if (button != 0) return;
      if (PacketUtil.isHovered(mouseX, mouseY, gx + gw - saveWidth, this.cfgNameY, saveWidth, this.cfgNameH)) {
         this.saveNamedConfig();
         return;
      }
      float gap = this.cfgActionGap;
      float actionWidth = this.cfgActionW;
      float actionHeight = this.cfgActionH;
      float actionsY = this.cfgActionsY;
      if (PacketUtil.isHovered(mouseX, mouseY, gx, actionsY, actionWidth, actionHeight)) {
         this.importClipboardConfig();
         return;
      }
      if (PacketUtil.isHovered(mouseX, mouseY, gx + actionWidth + gap, actionsY, actionWidth, actionHeight)) {
         this.copySelectedConfig();
         return;
      }
      if (PacketUtil.isHovered(mouseX, mouseY, gx + (actionWidth + gap) * 2.0F, actionsY, actionWidth, actionHeight)) {
         if (this.renamingConfig) this.renameSelectedConfig();
         else if (this.selectedConfig != null) {
            this.renamingConfig = true;
            this.configNameDraft = "";
            this.pageTextFocus = "configName";
            this.pendingConfigDelete = null;
         } else this.setConfigFeedback("Select a config to rename");
         return;
      }
      if (PacketUtil.isHovered(mouseX, mouseY, gx + (actionWidth + gap) * 3.0F, actionsY, actionWidth, actionHeight)) {
         this.deleteSelectedConfig();
         return;
      }

      List<String> configs = this.filteredConfigs();
      float listY = this.cfgListY;
      float listBottom = gy + gh - 4.0F * S;
      if (mouseY < listY || mouseY > listBottom) return;
      float rowH = this.cfgRowH;
      float buttonH = rowH - 12.0F * S;
      float buttonY = 6.0F * S;
      for (int i = 0; i < configs.size(); i++) {
         String name = configs.get(i);
         float rowY = listY + (float)i * (rowH + 4.0F * S) - this.f1147;
         if (rowY + rowH < listY || rowY > listBottom || !PacketUtil.isHovered(mouseX, mouseY, gx, rowY, gw, rowH)) continue;
         float restoreX = gx + gw - 90.0F * S;
         float loadX = gx + gw - 46.0F * S;
         if (Client.get().configManager().hasBackup(name)
            && PacketUtil.isHovered(mouseX, mouseY, restoreX, rowY + buttonY, 40.0F * S, buttonH)) {
            this.selectConfig(name);
            this.configNameDraft = name;
            this.renamingConfig = false;
            boolean restored = Client.get().configManager().restoreBackup(name);
            this.setConfigFeedback(restored ? "Restored previous " + name : "No backup for " + name);
         } else if (PacketUtil.isHovered(mouseX, mouseY, loadX, rowY + buttonY, 40.0F * S, buttonH)) {
            this.selectConfig(name);
            this.configNameDraft = name;
            this.renamingConfig = false;
            boolean loaded = Client.get().configManager().load(name);
            if (loaded) this.lastLoadedConfig = name;
            this.setConfigFeedback(loaded ? "Loaded " + name : "Could not load " + name);
         } else {
            this.selectConfig(name);
            this.configNameDraft = name;
            this.renamingConfig = false;
            this.pendingConfigDelete = null;
         }
         return;
      }
   }

   private void handleKeybindClick(float mouseX, float mouseY, float gx, float gy, float gw, float gh, int button) {
      if (PacketUtil.isHovered(mouseX, mouseY, gx, this.kbSearchY, gw, this.kbSearchH)) {
         this.focusPageField("keybindSearch", false);
         return;
      }
      if (button != 0 && button != 1) return;
      String[][] rows = keyboardRows();
      for (int row = 0; row < rows.length; row++) {
         float rowWidth = keyboardRowWidth(rows[row], this.kbKeyGap);
         float keyX = gx + (gw - rowWidth) * 0.5F;
         float keyY = this.kbKeysY + (this.kbKeyH + this.kbKeyGap) * row;
         for (String label : rows[row]) {
            float keyWidth = keyWidth(label);
            if (PacketUtil.isHovered(mouseX, mouseY, keyX, keyY, keyWidth, this.kbKeyH)) {
               int key = keyCodeForLabel(label);
               if (button == 1) {
                  this.clearKeyBinding(key);
               } else if (this.selectedBindModule != null) {
                  this.assignKey(this.selectedBindModule, key);
                  this.awaitingBind = false;
                  Tq.bindSet();
               } else {
                  this.selectedBindModule = this.moduleForKey(key);
               }
               return;
            }
            keyX += keyWidth + this.kbKeyGap;
         }
      }

      float listY = this.kbListY;
      float listBottom = gy + gh - 4.0F * S;
      float rowH = this.kbRowH;
      List<Module> modules = this.getFilteredModules();
      if (mouseY < listY || mouseY > listBottom) return;
      for (int i = 0; i < modules.size(); i++) {
         Module module = modules.get(i);
         float rowY = listY + (float)i * (rowH + 3.0F * S) - this.f1147;
         if (rowY + rowH < listY || rowY > listBottom || !PacketUtil.isHovered(mouseX, mouseY, gx, rowY, gw, rowH)) continue;
         if (button == 1 || mouseX >= gx + gw - 38.0F * S) {
            module.setKey(-1);
            if (module == this.selectedBindModule) {
               this.selectedBindModule = null;
               this.awaitingBind = false;
            }
            Tq.bindReset();
         } else {
            this.selectedBindModule = module;
            this.awaitingBind = true;
            Tq.bindStart();
         }
         return;
      }
   }

   private void handleThemeClick(float mouseX, float mouseY, float gx, float gy, float gw, float gh, int button) {
      float nameWidth = gw - this.thNewW - this.thEditW - 12.0F * S;
      if (PacketUtil.isHovered(mouseX, mouseY, gx, this.thNameY, nameWidth, this.thNameH)) {
         this.focusPageField("themeName", false);
         return;
      }
      if (button != 0 && button != 1) return;
      if (button == 0 && PacketUtil.isHovered(mouseX, mouseY, this.thNewX, this.thNameY, this.thNewW, this.thNameH)) {
         String name = this.themeNameDraft.trim();
         if (name.isEmpty()) name = this.nextPaletteName();
         if (!xo.get().canCreate()) {
            this.setConfigFeedback("Theme limit reached");
         } else {
            dev.clutch.theme.Theme created = xo.get().createTheme(name);
            this.applyPalette(created);
            this.themeNameDraft = "";
            this.setConfigFeedback("Created " + created.name);
         }
         return;
      }
      if (button == 0 && PacketUtil.isHovered(mouseX, mouseY, this.thEditX, this.thNameY, this.thEditW, this.thNameH)) {
         this.applyPalette(xo.get().getActive());
         this.openActiveThemeEditor();
         return;
      }
      Theme[] styles = Theme.values();
      float cardWidth = this.thCardW;
      float cardHeight = this.thCardH;
      float cardGap = this.thCardGap;
      for (int i = 0; i < styles.length; i++) {
         float cardX = gx + (i % 3) * (cardWidth + cardGap);
         float cardY = this.thStylesY + (i / 3) * (cardHeight + 5.0F * S);
         if (button == 0 && PacketUtil.isHovered(mouseX, mouseY, cardX, cardY - 3.0F * S, cardWidth, cardHeight + 3.0F * S)) {
            Theme style = styles[i];
            if (style == Theme.CUSTOM) {
               this.applyPalette(xo.get().getActive());
            } else {
               Client.get().guiManager().setGuiTheme(style);
               selectedTheme = style;
               preSelectedTheme = style;
            }
            this.pendingPaletteDelete = null;
            Tq.theme(i, styles.length);
            return;
         }
      }
      List<dev.clutch.theme.Theme> palettes = this.userPalettes();
      float listY = this.thPalY;
      float listBottom = gy + gh - 4.0F * S;
      if (mouseY < listY || mouseY > listBottom) return;
      float cardH = this.thPalH;
      float paletteGap = this.thPalGap;
      float cardW = this.thPalW;
      for (int i = 0; i < palettes.size(); i++) {
         dev.clutch.theme.Theme palette = palettes.get(i);
         float cardX = gx + (i % 3) * (cardW + paletteGap);
         float cardY = listY + (float)(i / 3) * (cardH + paletteGap) - this.f1147;
         if (cardY + cardH < listY || cardY > listBottom
               || !PacketUtil.isHovered(mouseX, mouseY, cardX, cardY - 3.0F * S, cardW, cardH + 3.0F * S)) continue;
         float paletteEditX = cardX + cardW - 34.0F * S;
         float editY = cardY + 34.0F * S;
         boolean editButton = PacketUtil.isHovered(mouseX, mouseY, paletteEditX, editY, 28.0F * S, 16.0F * S);
         if (button == 1) {
            this.pendingPaletteDelete = palette.name;
         } else if (editButton && palette.name.equals(this.pendingPaletteDelete)) {
            xo.get().deleteTheme(palette);
            this.pendingPaletteDelete = null;
            this.selectedPaletteName = xo.get().getActive().name;
         } else if (editButton) {
            this.applyPalette(palette);
            this.openActiveThemeEditor();
         } else {
            this.selectedPaletteName = palette.name;
            this.applyPalette(palette);
            this.pendingPaletteDelete = null;
         }
         return;
      }
   }

   private List<String> filteredConfigs() {
      List<String> result = new ArrayList<>();
      String needle = this.configFilter.trim().toLowerCase(java.util.Locale.ROOT);
      for (String name : this.cachedConfigs()) {
         if (needle.isEmpty() || name.toLowerCase(java.util.Locale.ROOT).contains(needle)) result.add(name);
      }
      result.sort(String.CASE_INSENSITIVE_ORDER);
      return result;
   }

   private List<String> cachedConfigs() {
      long now = System.nanoTime();
      if (now >= this.configListRefreshAt) {
         List<String> names = new ArrayList<>(Client.get().configManager().listConfigs());
         names.sort(String.CASE_INSENSITIVE_ORDER);
         this.configListSnapshot = List.copyOf(names);
         this.configListRefreshAt = now + 1_000_000_000L;
      }
      return this.configListSnapshot;
   }

   private void saveNamedConfig() {
      List<String> configs = Client.get().configManager().listConfigs();
      String name = this.configNameDraft.trim();
      if (name.isEmpty()) name = this.nextConfigName("config", configs);
      final String targetName = name;
      if (configs.stream().anyMatch(existing -> existing.equalsIgnoreCase(targetName))
            && (this.selectedConfig == null || !this.selectedConfig.equalsIgnoreCase(targetName))) {
         this.setConfigFeedback("Name already exists");
         return;
      }
      boolean saved = Client.get().configManager().save(targetName);
      if (saved) {
         this.configListRefreshAt = 0L;
         this.selectConfig(targetName);
         this.lastLoadedConfig = targetName;
         this.configNameDraft = targetName;
         this.renamingConfig = false;
      }
      this.setConfigFeedback(saved ? "Saved " + targetName : "Could not save config");
   }

   private void importClipboardConfig() {
      String name = this.configNameDraft.trim();
      if (name.isEmpty()) {
         this.setConfigFeedback("Enter a name before importing");
         return;
      }
      String clipboard = EventItemUse.keyboard.getClipboard();
      boolean imported = Client.get().configManager().importConfig(name, clipboard);
      if (imported) {
         this.configListRefreshAt = 0L;
         this.selectConfig(name);
         this.configNameDraft = name;
         this.renamingConfig = false;
      }
      this.setConfigFeedback(imported ? "Imported " + name : "Clipboard is not a valid config");
   }

   private void copySelectedConfig() {
      if (this.selectedConfig == null) {
         this.setConfigFeedback("Select a config to copy");
         return;
      }
      String json = Client.get().configManager().exportConfig(this.selectedConfig);
      if (json == null) {
         this.setConfigFeedback("Could not export config");
         return;
      }
      EventItemUse.keyboard.setClipboard(json);
      this.setConfigFeedback("Copied " + this.selectedConfig);
   }

   private void renameSelectedConfig() {
      if (this.selectedConfig == null) {
         this.setConfigFeedback("Select a config to rename");
         this.renamingConfig = false;
         return;
      }
      String next = this.configNameDraft.trim();
      if (next.isEmpty()) {
         this.setConfigFeedback("Enter a new name first");
         return;
      }
      String old = this.selectedConfig;
      boolean renamed = Client.get().configManager().renameConfig(old, next);
      if (renamed) {
         this.configListRefreshAt = 0L;
         this.selectConfig(next);
         this.configNameDraft = next;
         if (old.equals(this.lastLoadedConfig)) this.lastLoadedConfig = next;
      }
      this.renamingConfig = false;
      this.setConfigFeedback(renamed ? "Renamed to " + next : "Could not rename config");
   }

   private void deleteSelectedConfig() {
      if (this.selectedConfig == null) {
         this.setConfigFeedback("Select a config to delete");
         return;
      }
      if (!this.selectedConfig.equals(this.pendingConfigDelete)) {
         this.pendingConfigDelete = this.selectedConfig;
         this.setConfigFeedback("Press Delete again to confirm");
         return;
      }
      String deleted = this.selectedConfig;
      boolean success = Client.get().configManager().deleteConfig(deleted);
      if (success) {
         this.configListRefreshAt = 0L;
         this.selectConfig(null);
         this.configNameDraft = "";
         this.pendingConfigDelete = null;
         if (deleted.equals(this.lastLoadedConfig)) this.lastLoadedConfig = null;
      }
      this.setConfigFeedback(success ? "Deleted " + deleted : "Could not delete config");
   }

   private String nextConfigName(String prefix, List<String> existing) {
      int index = 1;
      while (true) {
         String candidate = prefix + "-" + index++;
         boolean exists = false;
         for (String name : existing) {
            if (name.equalsIgnoreCase(candidate)) {
               exists = true;
               break;
            }
         }
         if (!exists) return candidate;
      }
   }

   private String nextPaletteName() {
      int index = 1;
      List<dev.clutch.theme.Theme> themes = xo.get().getThemes();
      while (true) {
         String candidate = "Palette " + index++;
         boolean exists = false;
         for (dev.clutch.theme.Theme theme : themes) {
            if (theme.name.equalsIgnoreCase(candidate)) {
               exists = true;
               break;
            }
         }
         if (!exists) return candidate;
      }
   }

   private List<Module> getFilteredModules() {
      String needle = this.keybindFilter.trim().toLowerCase(java.util.Locale.ROOT);
      if (this.keybindFilterCache != null && needle.equals(this.keybindFilterCacheKey)) {
         return this.keybindFilterCache;
      }
      List<Module> modules = new ArrayList<>(Client.get().moduleManager().values());
      modules.sort((a, b) -> String.CASE_INSENSITIVE_ORDER.compare(a.getName(), b.getName()));
      if (!needle.isEmpty()) modules.removeIf(module -> !module.getName().toLowerCase(java.util.Locale.ROOT).contains(needle));
      this.keybindFilterCacheKey = needle;
      this.keybindFilterCache = modules;
      return modules;
   }

   /** Keys currently bound to more than one module, so the UI can flag duplicates. */
   private java.util.Set<Integer> boundKeyConflicts() {
      Map<Integer, Integer> counts = new HashMap<>();
      for (Module module : Client.get().moduleManager().values()) {
         int key = module.getKey();
         if (key > 0) counts.merge(key, 1, Integer::sum);
      }
      java.util.Set<Integer> conflicts = new java.util.HashSet<>();
      for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
         if (entry.getValue() > 1) conflicts.add(entry.getKey());
      }
      return conflicts;
   }

   private Module moduleForKey(int key) {
      for (Module module : Client.get().moduleManager().values()) {
         if (module.getKey() == key) return module;
      }
      return null;
   }

   private void assignKey(Module target, int key) {
      for (Module module : Client.get().moduleManager().values()) {
         if (module != target && module.getKey() == key) module.setKey(-1);
      }
      target.setKey(key);
   }

   private void clearKeyBinding(int key) {
      boolean cleared = false;
      for (Module module : Client.get().moduleManager().values()) {
         if (module.getKey() == key) {
            module.setKey(-1);
            if (module == this.selectedBindModule) this.awaitingBind = false;
            cleared = true;
         }
      }
      if (cleared) Tq.bindReset();
   }

   private List<dev.clutch.theme.Theme> userPalettes() {
      List<dev.clutch.theme.Theme> all = xo.get().getThemes();
      if (this.paletteCache != null && this.paletteCacheSize == all.size()) {
         return this.paletteCache;
      }
      List<dev.clutch.theme.Theme> palettes = new ArrayList<>();
      for (dev.clutch.theme.Theme palette : all) if (!palette.builtin) palettes.add(palette);
      palettes.sort((a, b) -> String.CASE_INSENSITIVE_ORDER.compare(a.name, b.name));
      this.paletteCacheSize = all.size();
      this.paletteCache = palettes;
      return palettes;
   }

   private void applyPalette(dev.clutch.theme.Theme palette) {
      if (palette == null) return;
      xo.get().setActive(palette);
      Client.get().guiManager().setGuiTheme(Theme.CUSTOM);
      selectedTheme = Theme.CUSTOM;
      preSelectedTheme = Theme.CUSTOM;
      this.selectedPaletteName = palette.name;
   }

   private void openActiveThemeEditor() {
      Client.get().guiManager().setGuiTheme(Theme.CUSTOM);
      selectedTheme = Theme.CUSTOM;
      preSelectedTheme = Theme.CUSTOM;
      GuiKeybind.getInstance().open(xo.get().getActive());
      Tq.editor();
   }

   private void selectConfig(String name) {
      this.selectedConfig = name;
      this.selectedConfigSummary = null;
      if (name == null) return;
      dev.clutch.manager.ConfigManager.ConfigInfo info = Client.get().configManager().getInfo(name);
      if (info == null) return;
      String size = info.sizeBytes() < 1024L
         ? info.sizeBytes() + " B"
         : String.format(java.util.Locale.ROOT, "%.1f KB", info.sizeBytes() / 1024.0);
      this.selectedConfigSummary = info.enabledModules() + " enabled / " + info.moduleCount()
         + " modules / " + info.settingCount() + " settings / " + size;
   }

   private void setConfigFeedback(String message) {
      this.configFeedback = message;
      this.configFeedbackUntil = System.currentTimeMillis() + 2800L;
   }

   private void focusPageField(String field, boolean clearOnFocus) {
      if (!field.equals(this.pageTextFocus) && clearOnFocus) this.setPageText(field, "");
      this.pageTextFocus = field;
      this.awaitingBind = false;
      this.pendingConfigDelete = null;
      Tq.editStart();
   }

   private String getPageText(String field) {
      return switch (field) {
         case "configSearch" -> this.configFilter;
         case "configName" -> this.configNameDraft;
         case "themeName" -> this.themeNameDraft;
         case "keybindSearch" -> this.keybindFilter;
         default -> "";
      };
   }

   private void setPageText(String field, String value) {
      switch (field) {
         case "configSearch" -> this.configFilter = value;
         case "configName" -> this.configNameDraft = value;
         case "themeName" -> this.themeNameDraft = value;
         case "keybindSearch" -> this.keybindFilter = value;
      }
   }

   private void drawPageInput(Yt draw, String field, String placeholder, String value, float x, float y, float width,
      float height, float alpha) {
      boolean focused = field.equals(this.pageTextFocus);
      boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, x, y, width, height);
      float hover = this.pageHover("input:" + field, hovered && !focused);
      float radius = 5.0F * S;
      int accent = Up.client();
      vr.rect(x, y, width, height, Up.getColor(255, (int)((focused ? 20.0F : 13.0F + 4.0F * hover) * alpha)), radius);
      vr.outline(x, y, width, height, focused ? 0.7F * S : 0.5F * S,
         focused ? Up.replAlpha(accent, 0.7F * alpha)
            : Up.getColor(255, (int)((16.0F + 16.0F * hover) * alpha)), radius);
      if (focused) vr.glow(x, y, width, height, Up.replAlpha(accent, 0.16F * alpha), radius, 6.0F * S, 0.7F);
      String text = value.isEmpty() ? placeholder : value;
      int color = Up.getColor(255, alpha * (value.isEmpty() ? 0.38F : 0.82F));
      draw.drawFadingText(text, x + 8.0F * S, y + (height - 6.0F * S) * 0.5F, width - 15.0F * S, color, 5.5F * S);
      if (focused && (System.currentTimeMillis() / 500L) % 2L == 0L) {
         float caretX = x + 8.0F * S + Math.min(width - 18.0F * S, draw.getWidth(value, 5.5F * S));
         vr.rect(caretX, y + height * 0.24F, 0.8F * S, height * 0.52F, Up.replAlpha(accent, 0.9F * alpha), 0.4F * S);
      }
   }

   private void drawPageButton(Yt draw, String label, float x, float y, float width, float height, float alpha, boolean active) {
      boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, x, y, width, height);
      float hover = this.pageHover("btn:" + label + "@" + (int)x + "," + (int)y, hovered);
      float radius = 5.0F * S;
      int accent = Up.client();
      if (active) {
         vr.rect(x, y, width, height, Up.replAlpha(accent, (0.18F + 0.08F * hover) * alpha), radius);
         vr.outline(x, y, width, height, 0.6F * S, Up.replAlpha(accent, 0.6F * alpha), radius);
      } else {
         vr.rect(x, y, width, height, Up.getColor(255, (int)((13.0F + 8.0F * hover) * alpha)), radius);
         vr.outline(x, y, width, height, 0.5F * S,
            Up.replAlpha(Up.getColor(255), (0.08F + 0.1F * hover) * alpha), radius);
      }
      draw.drawCentered(label, x + width * 0.5F, y + (height - 5.0F * S) * 0.5F,
         5.0F * S, Up.getColor(255, alpha * (active ? 0.94F : 0.62F + 0.26F * hover)));
   }

   private void focusPageTextKey(int key) {
      if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
         this.pageTextFocus = null;
         Tq.editCommit();
      } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
         String value = this.getPageText(this.pageTextFocus);
         if (!value.isEmpty()) this.setPageText(this.pageTextFocus, value.substring(0, value.length() - 1));
         Tq.erase();
      }
   }

   private void appendPageText(String text) {
      if (this.pageTextFocus == null || text == null || text.isEmpty()) return;
      String current = this.getPageText(this.pageTextFocus);
      int maxLength = this.pageTextFocus.endsWith("Search") ? 32 : 64;
      for (int i = 0; i < text.length() && current.length() < maxLength; i++) {
         char c = text.charAt(i);
         boolean allowed = this.pageTextFocus.endsWith("Search")
            ? !Character.isISOControl(c)
            : (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
               || c == ' ' || c == '_' || c == '-' || c == '.';
         if (allowed) current += c;
      }
      this.setPageText(this.pageTextFocus, current);
      Tq.type();
   }

   private static String[][] keyboardRows() {
      return new String[][]{
         {"F1", "F2", "F3", "F4", "F5", "F6", "F7", "F8", "F9", "F10", "F11", "F12"},
         {"ESC", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "=", "BKSP"},
         {"TAB", "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]"},
         {"CAPS", "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "ENT"},
         {"LSHIFT", "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/", "RSHIFT"},
         {"LCTRL", "LALT", "SPACE", "RALT", "RCTRL"},
         {"INS", "HOME", "PGUP", "DEL", "END", "PGDN", "UP", "LEFT", "DOWN", "RIGHT"}
      };
   }

   private float keyWidth(String label) {
      return switch (label) {
         case "SPACE" -> 65.0F * S;
         case "BKSP", "CAPS", "LSHIFT", "RSHIFT", "LCTRL", "RCTRL", "TAB", "ENT" -> 22.0F * S;
         default -> 15.0F * S;
      };
   }

   private static String keyDisplayLabel(String label) {
      return switch (label) {
         case "LSHIFT", "RSHIFT" -> "SHIFT";
         case "LCTRL", "RCTRL" -> "CTRL";
         case "LALT", "RALT" -> "ALT";
         default -> label;
      };
   }

   private float keyboardRowWidth(String[] labels, float gap) {
      float width = 0.0F;
      for (String label : labels) width += this.keyWidth(label) + gap;
      return Math.max(0.0F, width - gap);
   }

   private int keyCodeForLabel(String label) {
      if (label.length() == 1 && Character.isLetterOrDigit(label.charAt(0))) return Character.toUpperCase(label.charAt(0));
      return switch (label) {
         case "F1" -> GLFW.GLFW_KEY_F1;
         case "F2" -> GLFW.GLFW_KEY_F2;
         case "F3" -> GLFW.GLFW_KEY_F3;
         case "F4" -> GLFW.GLFW_KEY_F4;
         case "F5" -> GLFW.GLFW_KEY_F5;
         case "F6" -> GLFW.GLFW_KEY_F6;
         case "F7" -> GLFW.GLFW_KEY_F7;
         case "F8" -> GLFW.GLFW_KEY_F8;
         case "F9" -> GLFW.GLFW_KEY_F9;
         case "F10" -> GLFW.GLFW_KEY_F10;
         case "F11" -> GLFW.GLFW_KEY_F11;
         case "F12" -> GLFW.GLFW_KEY_F12;
         case "ESC" -> GLFW.GLFW_KEY_ESCAPE;
         case "BKSP" -> GLFW.GLFW_KEY_BACKSPACE;
         case "TAB" -> GLFW.GLFW_KEY_TAB;
         case "CAPS" -> GLFW.GLFW_KEY_CAPS_LOCK;
         case "LSHIFT" -> GLFW.GLFW_KEY_LEFT_SHIFT;
         case "RSHIFT" -> GLFW.GLFW_KEY_RIGHT_SHIFT;
         case "LCTRL" -> GLFW.GLFW_KEY_LEFT_CONTROL;
         case "RCTRL" -> GLFW.GLFW_KEY_RIGHT_CONTROL;
         case "LALT" -> GLFW.GLFW_KEY_LEFT_ALT;
         case "RALT" -> GLFW.GLFW_KEY_RIGHT_ALT;
         case "SPACE" -> GLFW.GLFW_KEY_SPACE;
         case "ENT" -> GLFW.GLFW_KEY_ENTER;
         case "INS" -> GLFW.GLFW_KEY_INSERT;
         case "HOME" -> GLFW.GLFW_KEY_HOME;
         case "PGUP" -> GLFW.GLFW_KEY_PAGE_UP;
         case "DEL" -> GLFW.GLFW_KEY_DELETE;
         case "END" -> GLFW.GLFW_KEY_END;
         case "PGDN" -> GLFW.GLFW_KEY_PAGE_DOWN;
         case "UP" -> GLFW.GLFW_KEY_UP;
         case "LEFT" -> GLFW.GLFW_KEY_LEFT;
         case "DOWN" -> GLFW.GLFW_KEY_DOWN;
         case "RIGHT" -> GLFW.GLFW_KEY_RIGHT;
         case "-" -> GLFW.GLFW_KEY_MINUS;
         case "=" -> GLFW.GLFW_KEY_EQUAL;
         case "[" -> GLFW.GLFW_KEY_LEFT_BRACKET;
         case "]" -> GLFW.GLFW_KEY_RIGHT_BRACKET;
         case ";" -> GLFW.GLFW_KEY_SEMICOLON;
         case "'" -> GLFW.GLFW_KEY_APOSTROPHE;
         case "," -> GLFW.GLFW_KEY_COMMA;
         case "." -> GLFW.GLFW_KEY_PERIOD;
         case "/" -> GLFW.GLFW_KEY_SLASH;
         default -> -1;
      };
   }

   private void mOptPage(Yt draw, float gx, float gy, float gw, float globalAnim) {
      this.f1148 = 0.0F;
      String[] names = new String[]{"Performance", "Balanced", "Quality"};
      String[] descs = new String[]{
         "Maximum FPS. Fast graphics, no clouds, minimal particles.",
         "Balanced visuals with quiet background savings.",
         "Untouched rendering. Every effect and detail kept."
      };
      String[][] chips = new String[][]{
         {"FAST GFX", "NO CLOUDS", "MIN PARTICLES"},
         {"SMART TICKS", "FONT CACHE", "RAYCAST HOOK"},
         {"FULL VISUALS", "ALL EFFECTS", "GLOW ON"}
      };
      GuiIcons.Icon[] icons = new GuiIcons.Icon[]{GuiIcons.Icon.OPTIMIZATION, GuiIcons.Icon.SETTINGS, GuiIcons.Icon.RENDER};
      int accent = Up.client();
      float y = this.drawPageHeader(draw, GuiIcons.Icon.OPTIMIZATION, "Optimization",
         "One-tap tuning presets for every setup", gx, gy, gw, globalAnim);
      this.drawPageBadge(draw, this.optimizationPreset >= 0 ? names[this.optimizationPreset] : "Custom",
         GuiIcons.Icon.SETTINGS, accent, gx, gy, gw, globalAnim);
      y += 6.0F * S;
      boolean smooth = this.smoothAnimationsEnabled();
      float ch = 74.0F * S;
      float gap = 8.0F * S;
      this.optListTop = y;
      this.optCardH = ch;
      this.optCardGap = gap;
      for (int q = 0; q < 3; q++) {
         boolean ss = this.optimizationPreset == q;
         boolean hovered = PacketUtil.isHovered((float)this.lastMouseX, (float)this.lastMouseY, gx, y, gw, ch);
         float hover = this.pageHover("opt:" + q, hovered);
         float cardY = y - hover * 2.0F * S;
         vr.rect(gx, cardY, gw, ch, ss
            ? Up.replAlpha(accent, 0.13F * globalAnim)
            : Up.getColor(255, (int)((13.0F + 5.0F * hover) * globalAnim)), 7.0F * S);
         vr.outline(gx, cardY, gw, ch, 0.6F * S, ss
            ? Up.replAlpha(accent, 0.65F * globalAnim)
            : Up.getColor(255, (int)((14.0F + 13.0F * hover) * globalAnim)), 7.0F * S);
         if (ss || hover > 0.01F) {
            vr.glow(gx, cardY, gw, ch, Up.replAlpha(accent, (ss ? 0.2F : 0.13F * hover) * globalAnim), 7.0F * S, 12.0F * S, 0.8F);
         }
         vr.rect(gx + 1.5F * S, cardY + 9.0F * S, 2.5F * S, ch - 18.0F * S,
            Up.replAlpha(accent, (ss ? 1.0F : 0.22F + 0.5F * hover) * globalAnim), 1.2F * S);
         float iconSize = 30.0F * S;
         float iconX = gx + 15.0F * S;
         float iconY = cardY + (ch - iconSize) / 2.0F;
         vr.rect(iconX, iconY, iconSize, iconSize,
            Up.replAlpha(accent, (ss ? 0.2F : 0.1F + 0.08F * hover) * globalAnim), iconSize * 0.32F);
         GuiIcons.draw(icons[q], iconX + iconSize * 0.26F, iconY + iconSize * 0.26F, iconSize * 0.48F,
            Up.replAlpha(accent, globalAnim * (ss ? 1.0F : 0.7F)), this.optimizationIconMotions[q], hovered, smooth);
         float textX = iconX + iconSize + 12.0F * S;
         draw.draw(names[q], textX, cardY + 12.0F * S, 8.5F * S, Up.getColor(255, globalAnim * (ss ? 0.98F : 0.86F)));
         draw.draw(descs[q], textX, cardY + 27.0F * S, 5.1F * S, Up.getColor(255, globalAnim * 0.45F));
         float chipX = textX;
         float chipY = cardY + ch - 21.0F * S;
         for (String chip : chips[q]) chipX += this.drawChip(draw, chip, chipX, chipY, globalAnim, ss, hover) + 4.0F * S;
         String status = ss ? "ACTIVE" : "APPLY";
         float statusW = draw.getWidth(status, 5.4F * S) + 18.0F * S;
         float statusX = gx + gw - statusW - 13.0F * S;
         float statusY = cardY + 13.0F * S;
         float statusH = 17.0F * S;
         vr.rect(statusX, statusY, statusW, statusH, ss
            ? Up.replAlpha(accent, 0.9F * globalAnim)
            : Up.replAlpha(Up.getColor(255), (0.05F + 0.1F * hover) * globalAnim), statusH * 0.5F);
         if (!ss) {
            vr.outline(statusX, statusY, statusW, statusH, 0.5F * S,
               Up.replAlpha(Up.getColor(255), (0.14F + 0.16F * hover) * globalAnim), statusH * 0.5F);
         }
         draw.drawCentered(status, statusX + statusW * 0.5F, statusY + (statusH - 5.4F * S) * 0.5F, 5.4F * S,
            ss ? Up.getColor(18, 20, 28, globalAnim) : Up.getColor(255, globalAnim * (0.55F + 0.35F * hover)));
         y += ch + gap;
      }
   }

   private void m1403(Module f) {

      this.f1181.put(f, System.currentTimeMillis());
      Tq.deny();
   }

   @Environment(EnvType.CLIENT)
   private static final class lo {
      final float lifeMs;
      final float y;
      final float drift;
      final float maxRadius;
      final float x;
      final long born = System.currentTimeMillis();

      float progress() {
         long result = System.currentTimeMillis();

         return (float)(result - this.born) / this.lifeMs;
      }

      lo(float x, float y) {
         this.x = x;
         this.y = y;
         this.maxRadius = 10.0F + (float)Math.random() * 7.0F;
         this.lifeMs = 1400.0F + (float)Math.random() * 700.0F;
         this.drift = 4.0F + (float)Math.random() * 6.0F;
      }

      
   }
}
