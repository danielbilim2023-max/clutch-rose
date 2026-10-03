package dev.clutch.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.notification.NotificationType;
import dev.clutch.notification.NotificationRenderer;
import dev.clutch.notification.INotification;
import dev.clutch.utils.misc.To;
import dev.clutch.notification.Notification;
import dev.clutch.module.setting.MatrixSetting;
import dev.clutch.ui.DraggableWidget;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.CrossHair;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

import dev.clutch.module.impl.render.BlockESP;
import dev.clutch.module.setting.Setting;
@Environment(EnvType.CLIENT)
public final class GuiSettingElement implements Ro, IMinecraft {
   private To f1094;
   private static final GuiSettingElement INSTANCE = new GuiSettingElement();
   private final NotificationType f1084;
   private To f1095;
   private float f1093;
   private float f1092;
   private int f1089;
   private final NotificationRenderer f1081 = new NotificationRenderer();
   private final Animation f1086;
   private boolean active;
   private final NotificationType f1085;
   private float f1091;
   private final Notification f1082 = new Notification();
   private boolean f1088;
   private final NotificationType f1083 = new NotificationType("Exit and save", true);
   private float f1090;
   private boolean f1087;

   private int[][] m1363(int gx, int gy) {
      // NOTE: original corner var v3 was undefined in src; this is a 2x2/2x1/1x2 brush per f1087/f1088 flags
      if (this.f1087 && this.f1088) {
         return new int[][]{{gx, gy}, {gx + 1, gy}, {gx, gy + 1}, {gx + 1, gy + 1}};
      } else if (this.f1087) {
         return new int[][]{{gx, gy}, {gx + 1, gy}};
      } else {
         return this.f1088 ? new int[][]{{gx, gy}, {gx, gy + 1}} : new int[][]{{gx, gy}};
      }
   }

   private boolean m1362(float mouseX, float mouseY) {
      if (mouseX >= this.f1090 && mouseY >= this.f1091) {

         if (mouseX < this.f1090 + this.f1092 && mouseY < this.f1091 + this.f1092) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean mouseScrolled(float mouseX, float mouseY, double verticalAmount) {
      if (!this.active) {
         return false;
      } else {
         this.f1082.handleScroll(mouseX, mouseY, verticalAmount);

         return true;
      }
   }

   public void rawMouseMoved(float mouseX, float mouseY) {

      if (!this.active) {
         
      } else if (!this.f1082.rawMouseMoved(mouseX, mouseY)) {
         this.m1364(mouseX, mouseY);
      }
   }

   @Override
   public void saveAndExit() {

      if (this.active) {
         if (Client.get() != null && Client.get().configManager() != null) {
            Client.get().configManager().autoSave();
         }

         this.m1358();
      }
   }

   @Override
   public void closeFromMenuRemoval() {
      this.saveAndExit();
      
   }

   @Override
   public void render(float width, float height, float mouseX, float mouseY, float parentAlpha) {

      if (this.active) {
         CrossHair v6 = CrossHair.getInstance();
         if (v6 != null && v6.isDrawing()) {
            this.f1081.setMouse(mouseX, mouseY);
            this.m1359(width, height);
            this.f1083.update(mouseX, mouseY);
            this.f1084.update(mouseX, mouseY);
            this.f1085.update(mouseX, mouseY);
            this.f1082.layout(v6, "Cross Hair", width - 168.0F - 16.0F, 14.0F, width, height, this.f1081);
            this.f1086.update();
            float v7 = this.f1086.get() * parentAlpha;
            vs.ys.rect(0.0F, 0.0F, width, height, Up.getColor(0, 0.55F * v7));
            Client.get().render2D().flushAll();
            Hu.sf_regular
               .drawCentered(
                  DraggableWidget.tr("Crosshair editor"),
                  width / 2.0F,
                  16.0F,
                  8.0F,
                  Up.getColor(240, v7)
               );
            Yt result = Hu.sf_regular;
            String v14 = DraggableWidget.tr("LMB — draw");
            String temp2 = DraggableWidget.tr("RMB — erase");
            String v8 = DraggableWidget.tr("Esc — exit");
            String v9 = temp2;
            String v10 = v14;
            StringBuilder v15 = new StringBuilder();

            v14 = v15.append((Object)v10).append("   •   ").append((Object)v9).append("   •   ").append((Object)v8).toString();
            float v18 = width / 2.0F;
            int temp5 = 255;

            result.drawCentered(v14, v18, 29.0F, 6.0F, Up.getColor(temp5, v7 * 0.45F));
            this.m1360(v6.grid, v7);
            this.f1081
               .drawToggleRow(
                  this.f1094,
                  DraggableWidget.tr("Mirror X"),
                  this.f1087,
                  "crosshair:mirrorx",
                  v7
               );
            this.f1081
               .drawToggleRow(
                  this.f1095,
                  DraggableWidget.tr("Mirror Y"),
                  this.f1088,
                  "crosshair:mirrory",
                  v7
               );
            this.f1081.drawButton(this.f1084, v7);
            this.f1081.drawButton(this.f1085, v7);
            this.f1081.drawButton(this.f1083, v7);
            this.f1082.draw(this.f1081, v7);
         } else {
            this.saveAndExit();
         }
      }
   }

   @Override
   public boolean isActive() {
      return this.active;
   }

   @Override
   public boolean mouseReleased(int button) {
      if (!this.active) {
         return false;
      } else {

         this.f1089 = -1;
         if (button == 0) {

            this.f1082.releaseDrag();
         }

         return true;
      }
   }

   private void m1358() {
      this.active = false;

      this.f1089 = -1;
      this.f1082.releaseDrag();
      this.f1082.closePickers();
   }

   private void m1359(float width, float height) {
      float v3 = Math.max(200.0F, width - 168.0F - 40.0F);
      float temp1 = Math.min(v3 * 0.75F, height - 150.0F);

      this.f1092 = PacketUtil.clamp(temp1, 110.0F, 340.0F);

      this.f1090 = v3 / 2.0F - this.f1092 / 2.0F;
      this.f1091 = 50.0F;
      this.f1093 = this.f1092 / 21.0F;
      float v4 = this.f1091 + this.f1092 + 8.0F;
      float v5 = this.f1092 / 2.0F - 3.0F;
      this.f1094 = new To(this.f1090, v4, v5, 13.0F);
      float v15 = this.f1090 + this.f1092 / 2.0F + 3.0F;
      To v14 = new To(v15, v4, v5, 13.0F);

      this.f1095 = v14;
      float v6 = 18.0F;
      float v7 = 120.0F;
      float v8 = 88.0F;
      float v9 = height - 30.0F;
      this.f1083.set(this.f1090 + this.f1092 / 2.0F - v7 / 2.0F, v9, v7, v6);
      this.f1084.set(this.f1090 + this.f1092 / 2.0F - v8 - 4.0F, v9 - 24.0F, v8, v6);
      this.f1085.set(this.f1090 + this.f1092 / 2.0F + 4.0F, v9 - 24.0F, v8, v6);
   }

   private int m1361(float mouse, float origin) {
      if (this.f1093 <= 0.0F) {

         return -1;
      } else {
         float result = (mouse - origin) / this.f1093;

         return (int)Math.floor((double)result);
      }
   }

   private void m1364(float mouseX, float mouseY) {
      if (this.f1089 >= 0 && this.m1362(mouseX, mouseY)) {
         CrossHair v3 = CrossHair.getInstance();
         if (v3 != null) {
            int v4 = this.m1361(mouseX, this.f1090);
            int v5 = this.m1361(mouseY, this.f1091);
            if (v3.grid.inBounds(v4, v5)) {

               for (int[] v9 : this.m1363(v4, v5)) {
                  v3.grid.put(v9[0], v9[1], this.f1089 == 1);
               }
            }
         }
      }
   }

   @Override
   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.active) {
         return false;
      } else if ((button == 0 || button == 1) && this.f1082.handleClick(mouseX, mouseY, button)) {
         return true;
      } else if (this.m1362(mouseX, mouseY)) {

         this.f1089 = button == 1 ? 0 : 1;
         this.m1364(mouseX, mouseY);
         return true;
      } else if (button != 0) {
         return true;
      } else {
         CrossHair v4 = CrossHair.getInstance();
         if (this.f1094.contains(mouseX, mouseY)) {
            this.f1087 = !this.f1087;
         } else if (this.f1095.contains(mouseX, mouseY)) {
            this.f1088 = !this.f1088;
         } else if (this.f1083.contains(mouseX, mouseY)) {

            this.f1083.press();
            this.saveAndExit();
         } else if (v4 != null && this.f1084.contains(mouseX, mouseY)) {
            this.f1084.press();
            v4.grid.clear();
         } else if (v4 != null && this.f1085.contains(mouseX, mouseY)) {
            this.f1085.press();
            v4.grid.reset();
         }

         return true;
      }
   }

   @Override
   public boolean mouseDragged(float deltaX, float deltaY) {
      return false;
   }

   private GuiSettingElement() {
      this.f1084 = new NotificationType("Clear", false);
      this.f1085 = new NotificationType("Reset", false);
      this.f1086 = new Animation();
      this.f1087 = true;
      this.f1088 = true;
      this.f1089 = -1;
      this.f1094 = To.EMPTY;
      this.f1095 = To.EMPTY;
   }

   public void open() {
      if (!this.active) {
         this.active = true;
         this.f1089 = -1;
         this.f1082.reset();
         this.f1082.unplace();
         this.f1086.set(0.0);
         this.f1086.run(1.0, 0.24F, ap.EXPO_OUT);
         
      }
   }

   public static GuiSettingElement getInstance() {
      return INSTANCE;
   }

   private void m1360(MatrixSetting grid, float alpha) {
      vs.ys.glow(this.f1090, this.f1091, this.f1092, this.f1092, Up.getColor(0, 0.2F * alpha), 4.0F, 12.0F, 1.0F);
      vs.ys.rect(this.f1090, this.f1091, this.f1092, this.f1092, Up.getColor(18, 0.85F * alpha), 4.0F);
      int v3 = grid.center();
      int v4 = Up.replAlpha(Up.client(), alpha);
      int v5 = Up.getColor(255, 0.07F * alpha);
      int v6 = Up.getColor(255, 0.18F * alpha);

      for (int v7 = 1; v7 < 21; v7++) {
         float v8 = (float)v7 * this.f1093;
         boolean v9 = v7 == v3 || v7 == v3 + 1;
         int v10 = v9 ? v6 : v5;
         vs.ys.rect(this.f1090 + v8, this.f1091, 0.5F, this.f1092, v10);
         vs.ys.rect(this.f1090, this.f1091 + v8, this.f1092, 0.5F, v10);
      }

      for (int v16 = 0; v16 < 21; v16++) {
         for (int v18 = 0; v18 < 21; v18++) {

            if (grid.get(v18, v16)) {
               int v20 = CrossHair.getInstance() != null ? CrossHair.getInstance().resolvePixelColor(v18, v16, alpha) : Up.replAlpha(Up.client(), alpha);
               vs.ys.rect(
                  this.f1090 + (float)v18 * this.f1093 + 0.5F,
                  this.f1091 + (float)v16 * this.f1093 + 0.5F,
                  this.f1093 - 1.0F,
                  this.f1093 - 1.0F,
                  v20,
                  1.0F
               );
            }
         }
      }

      int v17 = this.m1361(this.f1081.mouseX(), this.f1090);
      int v19 = this.m1361(this.f1081.mouseY(), this.f1091);
      if (grid.inBounds(v17, v19)) {
         int v21 = CrossHair.getInstance() != null ? CrossHair.getInstance().resolvePixelColor(v17, v19, alpha * 0.4F) : Up.replAlpha(Up.client(), alpha * 0.35F);
         int[][] v22 = this.m1363(v17, v19);
         int v11 = v22.length;
         int v12 = 0;

         while (v12 < v11) {
            int[] v13 = v22[v12];
            vs.ys.rect(
               this.f1090 + (float)v13[0] * this.f1093 + 0.5F,
               this.f1091 + (float)v13[1] * this.f1093 + 0.5F,
               this.f1093 - 1.0F,
               this.f1093 - 1.0F,
               v21,
               1.0F
            );
            v12++;
         }
      }

      vs.ys.outline(this.f1090, this.f1091, this.f1092, this.f1092, 0.5F, Up.replAlpha(Up.client(), alpha * 0.35F), 4.0F);
   }

   public void rawMouseButton(float mouseX, float mouseY, int button, boolean pressed) {
      if (this.active) {
         if (!pressed) {
            this.f1089 = -1;
            if (button == 0) {
               this.f1082.releaseDrag();
            }
         } else {
            boolean result = this.m1362(mouseX, mouseY);

            if (result) {
               this.f1089 = button == 1 ? 0 : 1;
               this.m1364(mouseX, mouseY);
            }
         }
      }
   }

   
}
