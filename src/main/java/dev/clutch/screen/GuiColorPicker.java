package dev.clutch.screen;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.notification.NotificationType;
import dev.clutch.notification.NotificationRenderer;
import dev.clutch.notification.INotification;
import dev.clutch.utils.misc.To;
import dev.clutch.notification.Notification;
import dev.clutch.ui.DraggableWidget;
import dev.clutch.module.Module;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.utils.IMinecraft;
import dev.clutch.manager.ConfigManager;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

import dev.clutch.module.impl.render.BlockESP;
@Environment(EnvType.CLIENT)
public final class GuiColorPicker implements Ro, IMinecraft {
   private static final GuiColorPicker INSTANCE = new GuiColorPicker();
   private double f1203;
   private final Notification f1186;
   private final NotificationType f1189;
   private double f1202;
   private boolean f1196;
   private float f1199;
   private To f1197;
   private OtherClientPlayerEntity f1194;
   private static final UUID DUMMY_UUID = UUID.fromString("32d0a964-137a-2c03-7cc9-df6700000101");
   private Jf f1192;
   private float f1204;
   private Vec3d f1201;
   private boolean active;
   private final NotificationType f1188;
   private boolean f1193;
   private final Animation f1190;
   private final NotificationRenderer f1185 = new NotificationRenderer();
   private boolean f1198;
   private final Kf f1187;
   private static final String DUMMY_NAME = "CLUTCH_PREVIEW";
   private float f1200;
   private Module f1191;
   private long f1195;

   private GuiColorPicker() {
      this.f1186 = new Notification();
      this.f1187 = new Kf();
      this.f1188 = new NotificationType("Exit and save", true);
      this.f1189 = new NotificationType("Show now", false);
      this.f1190 = new Animation();
      this.f1197 = To.EMPTY;
   }

   @Override
   public boolean mouseReleased(int button) {
      if (!this.active) {
         return false;
      } else {
         if (button == 0) {
            this.f1186.releaseDrag();

            this.f1198 = false;
         }

         return true;
      }
   }

   @Override
   public boolean mouseDragged(float deltaX, float deltaY) {
      return false;
   }

   private void m1453(float width, float height, boolean repeats) {
      float v4 = 18.0F;
      float v5 = 120.0F;
      float v6 = 118.0F;
      float v7 = height - 30.0F;
      this.f1188.set(width / 2.0F - v5 / 2.0F, v7, v5, v4);
      this.f1189.set(width / 2.0F - v6 / 2.0F, v7 - 24.0F, v6, repeats ? v4 : 0.0F);
      float result = v7 - 24.0F;

      float v8 = result - (repeats ? 22.0F : 0.0F);
      this.f1197 = new To(width / 2.0F - 80.0F, v8, 160.0F, 13.0F);
   }

   private void m1450(float mouseX, float mouseY) {
      if (EventItemUse.player != null) {

         float v3 = (mouseX - this.f1199) * 0.6F;
         float v4 = (mouseY - this.f1200) * 0.6F;
         this.f1199 = mouseX;
         this.f1200 = mouseY;
         float v5 = EventItemUse.player.getYaw() + v3;

         float v6 = MathHelper.clamp(EventItemUse.player.getPitch() + v4, -90.0F, 90.0F);
         EventItemUse.player.setYaw(v5);
         EventItemUse.player.setPitch(v6);
         EventItemUse.player.lastYaw = v5;

         EventItemUse.player.lastPitch = v6;
         EventItemUse.player.setHeadYaw(v5);
      }
   }

   public void rawMouseButton(float mouseX, float mouseY, int button, boolean pressed) {
      if (this.active) {
         if (!pressed) {
            if (button == 0) {

               this.f1186.releaseDrag();
               this.f1198 = false;
            }
         } else {
            if (this.f1196 && button == 0 && !this.m1454(mouseX, mouseY)) {

               this.f1198 = true;
               this.f1199 = mouseX;
               this.f1200 = mouseY;
            }
         }
      }
   }

   @Override
   public boolean mouseScrolled(float mouseX, float mouseY, double verticalAmount) {

      if (!this.active) {
         return false;
      } else {
         this.f1186.handleScroll(mouseX, mouseY, verticalAmount);
         return true;
      }
   }

   @Override
   public boolean isActive() {

      return this.active;
   }

   public Module module() {

      return this.f1191;
   }

   private void m1444() {
      if (this.f1192 != null) {
         this.f1192.previewStop();
      }

      this.m1449(false);
      this.m1446();
      if (this.f1191 != null && this.f1191.isEnabled() != this.f1193) {
         this.f1191.setEnabled(this.f1193, false);
      }

      this.f1186.releaseDrag();
      this.f1186.closePickers();

      this.active = false;
      this.f1191 = null;
      this.f1192 = null;
      this.f1187.reset();
   }

   private float m1447() {

      if (this.f1201 != null) {
         return this.f1204;
      } else {
         return EventItemUse.player == null ? 0.0F : MathHelper.wrapDegrees(EventItemUse.player.getYaw() + 180.0F);
      }
   }

   private void m1449(boolean enabled) {
      this.f1196 = enabled;

      this.f1198 = false;
      if (enabled) {
         if (EventItemUse.player != null) {
            double v2 = Math.toRadians((double)EventItemUse.player.getYaw());
            this.f1201 = EventItemUse.player.getEntityPos();
            this.f1202 = -Math.sin(v2);
            this.f1203 = Math.cos(v2);
            this.f1204 = MathHelper.wrapDegrees(EventItemUse.player.getYaw() + 180.0F);
            return;
         }

         
      }

      this.f1201 = null;
   }

   public To panelBounds() {

      return this.f1186.bounds();
   }

   public void rawMouseMoved(float mouseX, float mouseY) {
      if (this.active) {

         if (!this.f1186.rawMouseMoved(mouseX, mouseY)) {
            if (this.f1198) {
               this.m1450(mouseX, mouseY);
            }
         }
      }
   }

   public boolean isEditing(Module candidate) {
      boolean result;
      if (this.active && this.f1191 == candidate) {
         result = true;
      } else {
         result = false;
         
      }

      return result;
   }

   private void m1451() {
      if (this.active && this.f1192 != null) {
         if (EventItemUse.world != null && EventItemUse.player != null) {
            this.m1448();
            if (this.f1192.previewNeedsDummy()) {
               if (this.f1194 != null && !this.f1194.isRemoved()) {

                  if (!this.f1192.previewControlsDummy()) {
                     Vec3d v1 = this.f1187.anchor();
                     this.f1194.setPosition(v1.x, v1.y, v1.z);
                     float v2 = this.m1447();
                     this.f1194.setYaw(v2);
                     this.f1194.setBodyYaw(v2);
                     this.f1194.setHeadYaw(v2);

                     this.f1194.setPitch(0.0F);
                  }
               } else {
                  this.m1445();
               }
            }

            this.f1192.previewTick(this.f1187);
            if (this.f1192.previewSettings().repeats()) {
               long v5 = System.currentTimeMillis();
               if (v5 >= this.f1195) {
                  this.f1192.previewSpawn(this.f1187);
                  this.f1187.nextPhase();
                  this.f1195 = v5 + Math.max(-4279777210350235553L + 4279777210350235753L, this.f1192.previewSettings().intervalMs());
               }
            }
         }
      }
   }

   private void m1446() {
      if (this.f1194 != null) {
         this.f1194.discard();
         this.f1194 = null;
      }

      this.f1187.setDummy(null);
   }

   private void m1445() {
      if (EventItemUse.world != null && EventItemUse.player != null) {
         this.m1446();
         OtherClientPlayerEntity result = new OtherClientPlayerEntity(EventItemUse.world, new GameProfile(DUMMY_UUID, "CLUTCH_PREVIEW"));
         OtherClientPlayerEntity v1 = result;
         Vec3d v2 = this.f1187.anchor();
         v1.refreshPositionAndAngles(v2.x, v2.y, v2.z, this.m1447(), 0.0F);
         Hand temp1 = Hand.MAIN_HAND;
         ItemStack temp2 = new ItemStack(Items.NETHERITE_SWORD);
         v1.setStackInHand(temp1, temp2);
         v1.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
         v1.setHealth(20.0F);
         v1.setAbsorptionAmount(0.0F);
         EventItemUse.world.addEntity(v1);
         this.f1194 = v1;
         this.f1187.setDummy(v1);
      }
   }

   @Override
   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.active) {
         return false;
      } else if ((button == 0 || button == 1) && this.f1186.handleClick(mouseX, mouseY, button)) {
         return true;
      } else {
         if (button == 0) {
            if (this.f1197.contains(mouseX, mouseY)) {
               this.m1449(!this.f1196);
            } else if (this.f1188.contains(mouseX, mouseY)) {
               this.f1188.press();
               this.saveAndExit();
            } else {

               if (this.f1189.contains(mouseX, mouseY)) {
                  this.f1189.press();
                  this.m1455();
               }
            }
         }

         return true;
      }
   }

   private boolean m1454(float mouseX, float mouseY) {
      boolean result = this.f1186.bounds().contains(mouseX, mouseY);

      return result || this.f1197.contains(mouseX, mouseY) || this.f1188.contains(mouseX, mouseY) || this.f1189.contains(mouseX, mouseY);
   }

   @Override
   public void closeFromMenuRemoval() {

      this.saveAndExit();
      
   }

   @Override
   public void saveAndExit() {
      if (this.active) {
         Client result = Client.get();

         if (result != null && Client.get().configManager() != null) {
            ConfigManager v3 = Client.get().configManager();

            v3.autoSave();
         }

         this.m1444();
      }
   }

   public void open(Module target) {
      if (target instanceof Jf v2) {
         if (this.active) {
            this.m1444();
         }

         this.active = true;
         this.f1191 = target;
         this.f1192 = v2;
         this.f1193 = target.isEnabled();
         if (!target.isEnabled()) {
            target.setEnabled(true, false);
         }

         this.f1187.reset();
         this.f1186.reset();
         this.f1186.unplace();
         this.m1449(false);
         this.m1448();
         if (v2.previewNeedsDummy()) {
            this.m1445();
         }

         this.f1187.setDummy(this.f1194);
         v2.previewStart(this.f1187);
         this.f1195 = System.currentTimeMillis() + 4301664688222090556L + -4301664688222090306L;
         this.f1190.set(0.0);

         this.f1190.run(1.0, 0.24F, ap.EXPO_OUT);
         
      }
   }

   public static GuiColorPicker getInstance() {

      return INSTANCE;
   }

   private void m1448() {
      if (this.f1191 != null && this.f1192 != null && EventItemUse.player != null) {
         Lf v1 = this.f1192.previewSettings();
         float v2 = v1.distance(4.0F);
         float v3 = v1.height(0.0F);
         Vec3d v4 = this.f1201 != null ? this.f1201 : EventItemUse.player.getEntityPos();

         double v5;
         double v7;
         if (this.f1201 != null) {
            v5 = this.f1202;
            v7 = this.f1203;
         } else {
            double v9 = Math.toRadians((double)EventItemUse.player.getYaw());
            v5 = -Math.sin(v9);
            v7 = Math.cos(v9);
         }

         this.f1187.setDistance(v2);
         this.f1187.setHeight(v3);
         this.f1187.setAnchor(new Vec3d(v4.x + v5 * (double)v2, v4.y + (double)v3, v4.z + v7 * (double)v2));
      }
   }

   @Override
   public void render(float width, float height, float mouseX, float mouseY, float parentAlpha) {
      if (this.active && this.f1191 != null) {
         this.f1185.setMouse(mouseX, mouseY);
         this.m1451();
         this.f1186.layout(this.f1191, this.f1191.getBigName(), width - 168.0F - 16.0F, 14.0F, width, height, this.f1185);
         boolean v6 = this.f1192.previewSettings().repeats();
         this.m1453(width, height, v6);
         this.f1188.update(mouseX, mouseY);
         if (v6) {
            this.f1189.update(mouseX, mouseY);
         }

         this.f1190.update();
         float v7 = this.f1190.get() * parentAlpha;
         this.m1452(0.0F, 0.0F, width, 62.0F, v7, true);
         this.m1452(0.0F, height - 62.0F, width, 62.0F, v7, false);
         Client.get().render2D().flushAll();
         Yt result = Hu.sf_regular;
         String temp1 = DraggableWidget.tr("Preview");

         String v8 = this.f1191.getBigName();
         String v9 = temp1;
         result.drawCentered(v9 + " — " + v8, width / 2.0F, 16.0F, 8.0F, Up.getColor(240, v7));
         Hu.sf_regular
            .drawCentered(
               DraggableWidget.tr(
                  v6
                     ? "The effect loops on its own — tweak settings on the right"
                     : "The effect is always visible — tweak settings on the right"
               ),
               width / 2.0F,
               29.0F,
               6.0F,
               Up.getColor(255, v7 * 0.45F)
            );
         result = Hu.sf_regular;
         temp1 = DraggableWidget.tr(
            this.f1196
               ? "Drag empty space to look around"
               : "Preview settings — at the very bottom of the panel"
         );
         String v10 = DraggableWidget.tr("Esc — exit");
         String v11 = temp1;
         result.drawCentered(v11 + "   •   " + v10, width / 2.0F, 39.0F, 5.5F, Up.getColor(255, v7 * 0.3F));

         this.f1185
            .drawToggleRow(
               this.f1197,
               DraggableWidget.tr("Free camera"),
               this.f1196,
               "preview:freecamera",
               v7
            );
         if (v6) {
            this.f1185.drawButton(this.f1189, v7);
         }

         this.f1185.drawButton(this.f1188, v7);
         this.f1186.draw(this.f1185, v7);
      }
   }

   private void m1455() {
      if (this.f1192 != null) {
         if (EventItemUse.player != null) {
            if (!this.f1192.previewSettings().repeats()) {
               return;
            }

            this.m1448();
            this.f1192.previewSpawn(this.f1187);
            this.f1187.nextPhase();
            long temp1 = System.currentTimeMillis();
            long temp2 = -8063876610323430122L + 8063876610323430322L;

            this.f1195 = temp1 + Math.max(temp2, this.f1192.previewSettings().intervalMs());
            return;
         }

         
      }
   }

   private void m1452(float x, float y, float width, float height, float alpha, boolean fadeDown) {

      int v7 = Up.getColor(0, 0.55F * alpha);
      int v8 = Up.getColor(0, 0.0F);
      int result;
      if (fadeDown) {
         result = v7;
      } else {
         result = v8;
         
      }

      int v9 = result;
      int v10 = fadeDown ? v8 : v7;
      vs.ys.gradientRect(x, y, width, height, new int[]{v9, v9, v10, v10}, 0.0F);
   }

   
}
