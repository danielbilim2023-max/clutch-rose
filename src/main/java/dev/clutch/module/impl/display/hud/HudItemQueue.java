package dev.clutch.module.impl.display.hud;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import dev.clutch.Client;

/**
 * Items and skin textures are drawn with vanilla pipelines, while the glass and text above are
 * batched by the client's 2D renderer. Queueing them lets the HUD flush its batches first so icons
 * land on top of the panels instead of underneath them.
 */
public final class HudItemQueue {
   private static final List<ItemDraw> ITEMS = new ArrayList<>();
   private static final List<TextureDraw> TEXTURES = new ArrayList<>();

   private HudItemQueue() {
   }

   public static void item(ItemStack stack, float x, float y, float size) {
      if (stack != null && !stack.isEmpty()) {
         ITEMS.add(new ItemDraw(stack, x, y, size));
      }
   }

   public static void texture(Identifier id, float x, float y, float width, float height,
                              float u, float v, float sourceWidth, float sourceHeight) {
      if (id != null && sourceWidth > 0.0F && sourceHeight > 0.0F) {
         TEXTURES.add(new TextureDraw(id, x, y, width, height, u, v, sourceWidth, sourceHeight));
      }
   }

   public static void flush(DrawContext context) {
      if (ITEMS.isEmpty() && TEXTURES.isEmpty()) {
         return;
      }
      Client.get().render2D().flushAll();
      for (TextureDraw draw : TEXTURES) {
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(draw.x, draw.y);
         matrices.scale(draw.width / draw.sourceWidth, draw.height / draw.sourceHeight);
         context.drawTexture(RenderPipelines.GUI_TEXTURED, draw.id, 0, 0, draw.u, draw.v,
            (int)draw.sourceWidth, (int)draw.sourceHeight, 64, 64);
         matrices.popMatrix();
      }
      for (ItemDraw draw : ITEMS) {
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(draw.x, draw.y);
         matrices.scale(draw.size / 16.0F, draw.size / 16.0F);
         context.drawItem(draw.stack, 0, 0);
         matrices.popMatrix();
      }
      TEXTURES.clear();
      ITEMS.clear();
   }

   private record ItemDraw(ItemStack stack, float x, float y, float size) {
   }

   private record TextureDraw(Identifier id, float x, float y, float width, float height,
                              float u, float v, float sourceWidth, float sourceHeight) {
   }
}
