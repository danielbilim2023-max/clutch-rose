package dev.clutch.module.impl.display.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import dev.clutch.utils.misc.Vf;

/** Base class for every draggable pill on the new HUD. */
public abstract class HudElement {
   protected final MinecraftClient mc = MinecraftClient.getInstance();
   protected final String name;
   protected final Vf drag;
   /** When true the interface editor shows panels even if their content is currently empty. */
   public static boolean editorMode;

   protected float x;
   protected float y;
   protected int width;
   protected int height;

   protected HudElement(String name, Vf drag) {
      this.name = name;
      this.drag = drag;
   }

   public Vf drag() {
      return this.drag;
   }

   public String getName() {
      return this.name;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   /** Per-element visibility; selection in the Hud module is handled by the renderer. */
   public boolean visible() {
      return this.mc.player != null && this.mc.world != null;
   }

   /** Called once per frame when the element is selected and enabled. */
   public final void render(DrawContext context, float alpha) {
      if ((!editorMode && !this.visible()) || alpha <= 0.01F) {
         this.drag.active = false;
         return;
      }
      this.drag.active = true;
      this.x = this.drag.position.x;
      this.y = this.drag.position.y;
      this.draw(context, alpha);
      this.drag.size.set(this.width, this.height);
   }

   /** Forces a position update without drawing, used by anchored elements. */
   public final void syncPosition() {
      this.x = this.drag.position.x;
      this.y = this.drag.position.y;
   }

   protected abstract void draw(DrawContext context, float alpha);
}
