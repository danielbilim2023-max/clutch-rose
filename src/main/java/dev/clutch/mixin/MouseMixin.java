package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import dev.clutch.utils.helper.Ra;
import dev.clutch.notification.INotification;
import dev.clutch.notification.NotificationTask;
import dev.clutch.module.impl.render.Emotions;
import dev.clutch.event.impl.EventJump;
import dev.clutch.event.impl.EventChatMessage;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventMouseButton;
import dev.clutch.event.impl.EventMouseScroll;
import dev.clutch.event.impl.EventPlayerInput;
import dev.clutch.event.impl.EventRender3D;
import dev.clutch.utils.IMinecraft;

import dev.clutch.screen.Ro;
import dev.clutch.screen.SpatialGui;
import dev.clutch.notification.Notification;
@Environment(EnvType.CLIENT)
@Mixin({Mouse.class})
public class MouseMixin {
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private double cursorDeltaX;
   @Shadow
   private double cursorDeltaY;

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
      Ro editor = NotificationTask.active();
      // SpatialGui owns editor input while the in-world panel is active. The
      // ordinary raw mouse coordinates are window-space and would otherwise
      // duplicate the event with a different coordinate system.
      if (editor != null && !(SpatialGui.isActive() && this.client.currentScreen == null)
         && (action == 1 || action == 0)) {
         editor.rawMouseButton(
            this.editorMouseX(this.client.mouse.getX()),
            this.editorMouseY(this.client.mouse.getY()),
            input.button(),
            action == 1
         );
      }

      Emotions emotions = Emotions.get();
      if (emotions != null && emotions.isEnabled() && this.client.currentScreen == null && input.button() == emotions.wheelBind.getValue()) {
         if (action == 1) {
            Ra.open();
         } else if (action == 0) {
            Ra.close(this.client);
         }
      }

      if (action == 1 && this.client.currentScreen == null || action == 1 && this.client.currentScreen instanceof ChatScreen) {
         EventPostMotion event = new EventPostMotion(input.getKeycode());
         event.hook();
      }

      if (action == 1 && this.client.currentScreen == null || action == 1 && this.client.currentScreen instanceof ChatScreen) {
         double mouseX = this.client.mouse.getX();
         double mouseY = this.client.mouse.getY();
         double d0 = mouseX * (double)this.client.getWindow().getScaledWidth() / (double)this.client.getWindow().getWidth();
         double d1 = mouseY * (double)this.client.getWindow().getScaledHeight() / (double)this.client.getWindow().getHeight();
         Screen screen = this.client.currentScreen;
         EventJump event = new EventJump(input.button(), action, input.modifiers(), screen, d0, d1);
         event.hook();
         if (dev.clutch.module.impl.display.hud.MediaPlayer.consumeClick) {
            dev.clutch.module.impl.display.hud.MediaPlayer.consumeClick = false;
            ci.cancel();
            return;
         }
      }

      if (action == 0) {
         MinecraftClient EventItemUse = MinecraftClient.getInstance();
         if (IMinecraft.EventItemUse.currentScreen != null) {
            double x = IMinecraft.EventItemUse.mouse.getX() * (double)IMinecraft.EventItemUse.getWindow().getScaledWidth() / (double)IMinecraft.EventItemUse.getWindow().getWidth();
            double y = IMinecraft.EventItemUse.mouse.getY() * (double)IMinecraft.EventItemUse.getWindow().getScaledHeight() / (double)IMinecraft.EventItemUse.getWindow().getHeight();
            new EventChatMessage(x, y, input.button(), IMinecraft.EventItemUse.currentScreen).hook();
         }
      }
   }

   @Inject(
      method = {"method_1600"},
      at = {@At("TAIL")}
   )
   private void onEditorCursorPos(long window, double x, double y, CallbackInfo ci) {
      if (SpatialGui.isActive() && this.client.currentScreen == null) {
         SpatialGui.handleMouseMove();
      }
      Ro editor = NotificationTask.active();
      if (editor != null && !(SpatialGui.isActive() && this.client.currentScreen == null)) {
         editor.rawMouseMoved(this.editorMouseX(x), this.editorMouseY(y));
      }
   }

   @Unique
   private float editorMouseX(double rawX) {
      float scaleFix = 2.0F / (float)this.client.getWindow().getScaleFactor();
      return (float)(Mouse.scaleX(this.client.getWindow(), rawX) / (double)scaleFix);
   }

   @Unique
   private float editorMouseY(double rawY) {
      float scaleFix = 2.0F / (float)this.client.getWindow().getScaleFactor();
      return (float)(Mouse.scaleY(this.client.getWindow(), rawY) / (double)scaleFix);
   }

   @Inject(
      method = {"method_1606"},
      at = {@At("HEAD")}
   )
   private void onUpdateMouse(double timeDelta, CallbackInfo ci) {
      EventRender3D event = new EventRender3D();
      event.hook();
      if (event.isCancelled() && event.isModifySensitivity() && (Integer)this.client.options.getFov().getValue() > 0) {
         double slowdown = (double)event.getFov() / (double)((Integer)this.client.options.getFov().getValue()).intValue();
         this.cursorDeltaX *= slowdown;
         this.cursorDeltaY *= slowdown;
      }
   }

   @Inject(
      method = {"method_1606"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD,
      cancellable = true
   )
   private void onLook(double timeDelta, CallbackInfo ci, double i, double j) {
      if (Ra.onMouseTurn(i, j)) {
         ci.cancel();
      } else {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client != null && client.player != null) {
            EventPlayerInput event = new EventPlayerInput(i, j);
            event.hook();
            if (!event.isCancelled()) {
               client.player.changeLookDirection(event.yaw, event.pitch);
            }

            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      EventMouseScroll event = new EventMouseScroll(horizontal, vertical);
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseButtonInput(long window, net.minecraft.client.input.MouseInput input, int action, CallbackInfo ci) {
      EventMouseButton event = new EventMouseButton(input.button(), action);
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }
}
