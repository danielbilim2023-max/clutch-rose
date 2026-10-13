package dev.clutch.screen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.animation.satoshi.cp;
import dev.clutch.utils.animation.satoshi.ep;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vs;
import dev.clutch.manager.InventoryPreset;
import dev.clutch.manager.InventoryPresetManager;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

@Environment(EnvType.CLIENT)
public final class GuiModeButton extends Screen implements IMinecraft {
   private final Map<String, GuiIcons.Motion> deleteIconMotions = new HashMap<>();
   private static final float TEXT = 6.5F;
   private final Animation f1128;
   private float f1134;
   private static final float PANEL_H = 250.0F;
   private static final float PANEL_W = 400.0F;
   private static final float CELL = 19.0F;
   private float f1132;
   private static final float SMALL = 6.0F;
   private static final float LEFT_W = 160.0F;
   private InventoryPreset f1138;
   private static final float ROW_GAP = 3.0F;
   private boolean f1129;
   private float f1136;
   private float f1131;
   private float f1133;
   private final Screen f1125;
   private float f1130;
   private static final float ROW_H = 18.0F;
   private final Map<String, dev.clutch.utils.animation.satoshi.Animation> f1127;
   private float f1135;
   private final List<GuiModeButton.Jo> f1126 = new ArrayList<>();
   private float f1137;
   private String name;

   public boolean charTyped(CharInput input) {
      if (this.f1129 && input.isValidChar()) {
         if (this.name.length() < 32) {
            String v9 = this.name;
            String v2 = input.asString();
            String v3 = v9;
            this.name = v3 + v2;
            return true;
         }
      }

      return super.charTyped(input);
   }

   public GuiModeButton(Screen parent) {
      super(Text.literal("Preset manager"));
      this.f1127 = new HashMap<>();
      this.f1128 = new Animation();
      this.name = "";
      this.f1133 = 1.0F;
      this.f1125 = parent;
   }

   public void render(DrawContext context, int rawMouseX, int rawMouseY, float delta) {
      float v5 = 2.0F;
      float v6 = (float)EventItemUse.getWindow().getScaleFactor();
      this.f1133 = v5 / v6;
      float v7 = (float)EventItemUse.getWindow().getScaledWidth() / this.f1133;
      float v8 = (float)EventItemUse.getWindow().getScaledHeight() / this.f1133;
      this.f1136 = (float)rawMouseX / this.f1133;
      float temp1 = (float)rawMouseY;

      this.f1137 = temp1 / this.f1133;
      this.f1128.update();
      float v9 = this.f1128.get();
      this.f1130 = this.f1130 + (this.f1131 - this.f1130) * 0.2F;
      this.f1134 = v7 / 2.0F - 200.0F;
      this.f1135 = v8 / 2.0F - 125.0F + (1.0F - v9) * 30.0F;
      us.beginOverlay();
      vs.ys.rect(0.0F, 0.0F, v7, v8, Up.getColor(0, 0.6F * v9));
      vs.ys.glow(this.f1134, this.f1135, 400.0F, 249.5F, Up.getColor(0, 0.15F * v9), 8.0F, 15.0F, 1.0F);
      vs.ws.blur(this.f1134, this.f1135, 400.0F, 250.0F, v9, 8.0F, Up.multAlpha(Up.multDark(Up.background(), 0.6F), v9));
      vs.ys.outline(this.f1134, this.f1135, 400.0F, 250.0F, 0.5F, Up.replAlpha(Up.client(), v9 * 0.35F), 8.0F);
      Yt v10 = Hu.sf_regular;
      vs.ys.rect(this.f1134 + 160.0F, this.f1135 + 8.0F, 0.5F, 234.0F, Up.getColor(255, 0.05F * v9), 1.0F);
      GuiIcons.drawStill(GuiIcons.Icon.GRID, this.f1134 + 9.0F, this.f1135 + 9.0F, 11.0F, Up.multAlpha(Up.client(), v9));
      v10.draw(
         "Inventory presets",
         this.f1134 + 22.0F,
         this.f1135 + 11.5F,
         7.0F,
         Up.getColor(200, v9)
      );
      v10.draw(
         "Preview",
         this.f1134 + 160.0F + 12.0F,
         this.f1135 + 11.5F,
         7.0F,
         Up.getColor(200, v9)
      );
      float v11 = this.f1134 + 10.0F;
      float v12 = 140.0F;
      float v13 = this.f1135 + 28.0F;
      this.m1383(v10, v11, v13, v12, v9);
      float v14 = v13 + 16.0F + 3.0F;
      boolean v15 = this.m1384(v10, "Save current", v11, v14, v12, v9, true);
      this.f1126.clear();
      List<InventoryPreset> v16 = this.m1382().presets();
      float v17 = v14 + 16.0F + 6.0F;
      float v18 = this.f1135 + 250.0F - 32.0F - v17;
      this.f1132 = Math.max(0.0F, (float)v16.size() * 21.0F - v18);
      this.f1131 = PacketUtil.clamp(this.f1131, 0.0F, this.f1132);
      dt.enable(v11, v17, v12, v18, 2.0F);
      InventoryPreset v19 = null;
      float v20 = v17 - this.f1130;

      for (InventoryPreset v22 : v16) {
         boolean v23 = v22.name().equalsIgnoreCase(this.m1382().activeName());
         boolean v24 = m1390(this.f1136, this.f1137, v11, v20, v12, 18.0F);
         if (v24) {
            v19 = v22;
         }

         String v29 = v22.name();
         float v25 = this.m1388("row:" + v29, v24);
         String v30 = v22.name();
         dev.clutch.utils.animation.satoshi.Animation v26 = this.m1387("active:" + v30);
         v26.setDirection(v23 ? cp.FORWARDS : cp.BACKWARDS);
         float v27 = v26.getOutput();
         vs.ys.rect(
            v11, v20, v12, 18.0F, Up.overCol(Up.getColor(40, 0.15F * v9), Up.replAlpha(Up.client(), 0.25F * v9), v27), 5.0F
         );
         vs.ys.outline(v11, v20, v12, 18.0F, 0.5F, Up.replAlpha(Up.client(), v9 * Math.max(v25, v27)), 5.0F);
         v10.drawFadingText(
            v22.name(), v11 + 6.0F, v20 + 5.5F, v12 - 26.0F, Up.getColor(255, v9 * (0.5F + 0.5F * Math.max(v25, v27))), 6.5F
         );
         boolean v28 = m1390(this.f1136, this.f1137, v11 + v12 - 18.0F, v20, 18.0F, 18.0F);
         GuiIcons.draw(GuiIcons.Icon.TRASH, v11 + v12 - 14.0F, v20 + 4.0F, 10.0F,
               v28
                  ? Up.getColor(235, 70, 70, v9)
                  : Up.getColor(255, v9 * 0.35F),
               this.deleteIconMotions.computeIfAbsent(v22.name(), name -> new GuiIcons.Motion()), v28, true);
         this.f1126.add(new GuiModeButton.Jo(v22, v11, v20, v12, 18.0F));
         v20 += 21.0F;
      }

      dt.disable();
      boolean v32 = this.m1382().activePreset().isPresent();
      this.m1384(
         v10,
         v32
            ? "Disable preset"
            : "No preset selected",
         v11,
         this.f1135 + 250.0F - 26.0F,
         v12,
         v9,
         false
      );
      InventoryPreset v33 = v19 != null ? v19 : this.f1138;
      if (v33 == null) {
         v33 = this.m1382().activePreset().orElse(v16.isEmpty() ? null : (InventoryPreset)v16.get(0));
      }

      this.m1385(context, v10, v33, v9, rawMouseX, rawMouseY);
      us.endOverlay();
   }

   public boolean keyPressed(KeyInput input) {
      if (this.f1129) {

         if (input.key() == 257) {
            this.m1389();
         } else if (input.key() == 259 && !this.name.isEmpty()) {

            this.name = this.name.substring(0, this.name.length() - 1);
         } else if (input.key() == 256) {
            this.f1129 = false;
         }

         return true;
      } else if (input.key() == 256) {
         this.client.setScreen(this.f1125);
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   private static boolean m1390(float mouseX, float mouseY, float x, float y, float w, float h) {

      return PacketUtil.isHovered(mouseX, mouseY, x, y, w, h);
   }

   private void m1389() {
      InventoryPreset v1 = this.m1382().saveCurrent(this.name);
      if (v1 != null) {
         this.f1138 = v1;
         this.name = "";

         this.f1129 = false;
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() != 0) {
         return super.mouseClicked(click, doubled);
      } else {
         float v3 = (float)(click.x() / (double)this.f1133);
         double result = click.y();

         float v4 = (float)(result / (double)this.f1133);
         float v5 = this.f1134 + 10.0F;
         float v6 = 140.0F;
         float v7 = this.f1135 + 28.0F;
         this.f1129 = m1390(v3, v4, v5, v7, v6, 16.0F);
         if (m1390(v3, v4, v5, v7 + 16.0F + 3.0F, v6, 16.0F)) {
            this.m1389();
            return true;
         } else {
            for (GuiModeButton.Jo v9 : this.f1126) {
               if (m1390(v3, v4, v9.x + v9.w() - 18.0F, v9.y, 18.0F, v9.h)) {
                  this.m1382().delete(v9.preset());
                  if (this.f1138 == v9.preset()) {
                     this.f1138 = null;
                  }

                  return true;
               }

               if (m1390(v3, v4, v9.x, v9.y, v9.w() - 18.0F, v9.h)) {
                  this.m1382().activate(v9.preset());
                  this.client.setScreen(this.f1125);
                  return true;
               }
            }

            if (m1390(v3, v4, v5, this.f1135 + 250.0F - 26.0F, v6, 16.0F) && this.m1382().activePreset().isPresent()) {
               this.m1382().deactivate();
               return true;
            } else {
               return true;
            }
         }
      }
   }

   private InventoryPresetManager m1382() {
      InventoryPresetManager result = Client.get().inventoryPresetManager();

      return result;
   }

   private boolean m1384(Yt font, String label, float x, float y, float w, float alpha, boolean accent) {
      boolean v8 = m1390(this.f1136, this.f1137, x, y, w, 16.0F);
      float v9 = this.m1388("btn:" + label, v8);
      vs.ys.glow(x, y, w, 16.0F, Up.getColor(0, 0.06F * alpha), 5.0F, 7.0F, 1.0F);
      int temp4 = 40;

      vs.ys.rect(x, y, w, 16.0F, Up.overCol(Up.getColor(temp4, 0.15F * alpha), Up.replAlpha(Up.client(), (accent ? 0.3F : 0.2F) * alpha), v9), 5.0F);
      vs.ys.outline(x, y, w, 16.0F, 0.5F, Up.replAlpha(Up.client(), alpha * (accent ? 0.4F + 0.6F * v9 : v9)), 5.0F);
      font.drawCentered(label, x + w / 2.0F, y + 4.5F, 6.5F, Up.getColor(255, alpha * (0.55F + 0.45F * v9)));
      return v8;
   }

   private boolean m1386(DrawContext context, ItemStack stack, float x, float y, float alpha) {
      boolean v6 = m1390(this.f1136, this.f1137, x, y, 17.0F, 17.0F);

      vs.ys.rect(x, y, 17.0F, 17.0F, Up.getColor(40, 0.15F * alpha), 4.0F);
      if (v6) {
         vs.ys.outline(x, y, 17.0F, 17.0F, 0.5F, Up.replAlpha(Up.client(), alpha), 4.0F);
      }

      if (!stack.isEmpty()) {
         Matrix3x2fStack v7 = context.getMatrices();
         v7.pushMatrix();
         v7.translate((x + 8.5F) * this.f1133, (y + 8.5F) * this.f1133);

         v7.scale(this.f1133, this.f1133);
         context.drawItem(stack, -8, -8);
         context.drawStackOverlay(this.textRenderer, stack, -8, -8);
         v7.popMatrix();
      }

      return v6 && !stack.isEmpty();
   }

   private void m1383(Yt font, float x, float y, float w, float alpha) {
      float v6 = this.m1388("input", m1390(this.f1136, this.f1137, x, y, w, 16.0F) || this.f1129);
      dev.clutch.utils.animation.satoshi.Animation v7 = this.m1387("input:focus");
      v7.setDirection(this.f1129 ? cp.FORWARDS : cp.BACKWARDS);
      float v8 = v7.getOutput();
      vs.ys.rect(
         x,
         y,
         w,
         16.0F,
         Up.overCol(Up.getColor(40, 0.15F * alpha), Up.getColor(25, 0.3F * alpha), Math.max(v6, v8)),
         5.0F
      );
      vs.ys.outline(x, y, w, 16.0F, 0.5F, Up.replAlpha(Up.client(), alpha * v8), 5.0F);
      boolean v9 = this.name.isEmpty() && v8 < 0.99F;
      if (v9) {
         font.draw(
            "Preset name",
            x + 6.0F,
            y + 4.5F + 4.0F * v8,
            6.5F,
            Up.getColor(255, alpha * (1.0F - v8) * 0.35F)
         );
      }

      if (!this.name.isEmpty()) {
         float temp2 = x + 6.0F;
         float temp3 = y + 4.5F;
         float temp4 = w - 14.0F;
         int temp5 = 255;

         font.drawFadingTextReverse(this.name, temp2, temp3, temp4, Up.getColor(temp5, alpha * 0.85F), 6.5F);
      }

      if (v8 > 0.01F) {
         long result = System.currentTimeMillis() / (1622127246888916032L + -1622127246888915582L) % (4287120421635506352L + -4287120421635506350L);

         if (result == 0L) {
            vs.ys.rect(x + 6.5F + font.getWidth(this.name, 6.5F), y + 4.5F, 0.6F, 8.0F, Up.replAlpha(Up.client(), alpha * v8), 0.3F);
         }
      }
   }

   private dev.clutch.utils.animation.satoshi.Animation m1387(String key) {
      return this.f1127.computeIfAbsent(key, k -> new ep(300, 1.0));
   }

   public void close() {

      this.client.setScreen(this.f1125);
   }

   protected void init() {

      this.f1128.set(0.0);
      this.f1128.run(1.0, 0.25, ap.SINE_OUT);
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      double temp1 = (double)this.f1131;
      this.f1131 = PacketUtil.clamp((float)(temp1 - vertical * 24.0), 0.0F, this.f1132);
      return true;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   private void m1385(DrawContext context, Yt font, InventoryPreset preset, float alpha, int rawMouseX, int rawMouseY) {
      float v7 = this.f1134 + 160.0F + 12.0F;
      float v8 = this.f1135 + 34.0F;
      if (preset == null) {
         font.draw(
            "No saved presets yet",
            v7,
            v8,
            6.5F,
            Up.getColor(255, alpha * 0.35F)
         );
      } else {
         font.draw(preset.name(), v7, v8, 6.5F, Up.replAlpha(Up.client(), alpha));
         float v9 = v7 + 26.0F;
         float v10 = v8 + 24.0F;
         ItemStack v11 = ItemStack.EMPTY;
         float temp3 = v8 + 14.0F;

         font.draw("Armor", v7, temp3, 6.0F, Up.getColor(255, alpha * 0.35F));

         for (int v12 = 0; v12 < 4; v12++) {
            ItemStack v13 = preset.slot(36 + v12).toStack();
            if (this.m1386(context, v13, v7, v10 + (float)v12 * 19.0F, alpha)) {
               v11 = v13;
            }
         }

         font.draw("Offhand", v7, v10 + 76.0F + 4.0F, 6.0F, Up.getColor(255, alpha * 0.35F));
         ItemStack v18 = preset.slot(40).toStack();
         if (this.m1386(context, v18, v7, v10 + 76.0F + 15.0F, alpha)) {
            v11 = v18;
         }

         font.draw("Inventory", v9, v8 + 14.0F, 6.0F, Up.getColor(255, alpha * 0.35F));

         for (int v19 = 0; v19 < 3; v19++) {
            for (int v14 = 0; v14 < 9; v14++) {
               ItemStack v15 = preset.slot(9 + v19 * (9) + v14).toStack();
               float v22 = (float)v14;

               if (this.m1386(context, v15, v9 + v22 * 19.0F, v10 + (float)v19 * 19.0F, alpha)) {
                  v11 = v15;
               }
            }
         }

         font.draw("Hotbar", v9, v10 + 57.0F + 4.0F, 6.0F, Up.getColor(255, alpha * 0.35F));

         for (int v20 = 0; v20 < 9; v20++) {
            ItemStack v21 = preset.slot(v20).toStack();
            if (this.m1386(context, v21, v9 + (float)v20 * 19.0F, v10 + 57.0F + 15.0F, alpha)) {
               v11 = v21;
            }
         }

         if (!v11.isEmpty()) {
            us.endOverlay();
            context.drawItemTooltip(this.textRenderer, v11, rawMouseX, rawMouseY);
            us.beginOverlay();
         }
      }
   }

   public boolean shouldPause() {
      return false;
   }

   private float m1388(String key, boolean hovered) {

      dev.clutch.utils.animation.satoshi.Animation v3 = this.m1387(key + ":hover");
      v3.setDirection(hovered ? cp.FORWARDS : cp.BACKWARDS);

      return v3.getOutput();
   }

   @Environment(EnvType.CLIENT)
   private static record Jo(InventoryPreset preset, float x, float y, float w, float h) {      public float h() {

         return this.h;
      }

      public float y() {

         return this.y;
      }

      

      @Override
      public final boolean equals(Object o) {

         return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.preset, ((GuiModeButton.Jo)o).preset) && java.util.Objects.equals(this.x, ((GuiModeButton.Jo)o).x) && java.util.Objects.equals(this.y, ((GuiModeButton.Jo)o).y) && java.util.Objects.equals(this.w, ((GuiModeButton.Jo)o).w) && java.util.Objects.equals(this.h, ((GuiModeButton.Jo)o).h));
      }

      public InventoryPreset preset() {
         return this.preset;
      }

      

      public float w() {
         return this.w;
      }

      public float x() {
         return this.x;
      }

      
   }
}
