package dev.clutch.utils.render;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.Window;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix3x2fStack;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public class js {
   private static final int FORCED_GUI_SCALE = 2;
   private static final Random RANDOM = Random.create();
   private static final Map<String, js.Ks> SPRITE_CACHE = new ConcurrentHashMap<>();
   private static MinecraftClient EventItemUse() {
      return MinecraftClient.getInstance();
   }

   public static boolean hasGlint(ItemStack stack) {
      return stack.hasGlint();
   }

   private static int m1805(int color, float alpha) {
      int temp1 = 24;
      int v2 = (int)((color >> temp1 & 0xFF) * alpha);
      return v2 << 24 | color & 16777215;
   }

   public static void drawItemCenteredWithContext(DrawContext context, ItemStack stack, float centerX, float centerY, float scale, float alpha) {
      float v6 = 16.0F * scale;
      float v7 = centerX - v6 / 2.0F;
      float v8 = centerY - v6 / 2.0F;
      drawItemWithContext(context, stack, v7, v8, scale, alpha);
   }

   public static void clearCache() {
      SPRITE_CACHE.clear();
   }

   private static float m1802() {
      int temp1 = m1801();
      int v0 = 1278490804;
      return 2.0F / temp1;
   }

   private static Sprite m1803(ItemStack stack) {
      String v1 = m1804(stack);
      Ks result = SPRITE_CACHE.get(v1);
      if (result != null) {
         return result.sprite();
      } else {
         try {
            ItemRenderState v3 = new ItemRenderState();
            IMinecraft.EventItemUse.getItemModelManager().clearAndUpdate(v3, stack, ItemDisplayContext.GUI, IMinecraft.EventItemUse.world, null, 0);
            Sprite v4 = v3.getParticleSprite(RANDOM);
            if (v4 != null) {
               SPRITE_CACHE.put(v1, new Ks(v4));
               return v4;
            }
         } catch (Exception var6) {
         }

         return null;
      }
   }

   public static void drawItem(ItemStack stack, float x, float y, float scale, float alpha, int tintColor) {
      if (!stack.isEmpty() && !(alpha <= 0.01F) && !needsContextRender(stack)) {
         Sprite v6 = m1803(stack);
         if (v6 != null) {
            int v7 = m1805(tintColor, alpha);
            float result = 16.0F * scale;
            us.drawSprite(v6, x, y, result, result, v7, true);
         }
      }
   }

   public static void drawItem(ItemStack stack, float x, float y, float scale, float alpha) {
      drawItem(stack, x, y, scale, alpha, -1);
   }

   public static void drawItemWithContext(DrawContext context, ItemStack stack, float x, float y, float scale, float alpha) {
      if (!stack.isEmpty() && !(alpha <= 0.01F)) {
         float v6 = m1802();
         float v7 = scale * v6;
         float v8 = 16.0F * scale;
         float v9 = x + v8 / 2.0F;
         float v10 = y + v8 / 2.0F;
         Matrix3x2fStack v11 = context.getMatrices();
         v11.pushMatrix();
         v11.translate(v9, v10);
         v11.scale(v7, v7);
         v11.translate(-8.0F, -8.0F);
         context.drawItem(stack, 0, 0);
         v11.popMatrix();
      }
   }

   private static int m1801() {
      int v0 = (Integer)IMinecraft.EventItemUse.options.getGuiScale().getValue();
      if (v0 == 0) {
         Window result = IMinecraft.EventItemUse.getWindow();
         v0 = result.calculateScaleFactor(0, IMinecraft.EventItemUse.forcesUnicodeFont());
      }

      return v0;
   }

   public static boolean isBlockItem(ItemStack stack) {
      return stack.getItem() instanceof BlockItem;
   }

   public static boolean isPotionItem(ItemStack stack) {
      if (stack.getItem() != Items.POTION && stack.getItem() != Items.SPLASH_POTION) {
         Item result = stack.getItem();
         int v1 = -2009865502;
         int temp1 = v1 * (v1 + 1);
         if (result != Items.LINGERING_POTION && stack.getItem() != Items.TIPPED_ARROW) {
            return false;
         }
      }

      return true;
   }

   public static void drawBlockItem(DrawContext context, ItemStack stack, float x, float y, float scale, float alpha) {
      if (!stack.isEmpty() && !(alpha <= 0.01F)) {
         float v6 = m1802();
         float v7 = scale * v6;
         float v8 = 16.0F * scale;
         float v9 = x + v8 / 2.0F;
         float result = y + v8 / 2.0F;
         Matrix3x2fStack v11 = context.getMatrices();
         v11.pushMatrix();
         v11.translate(v9, result);
         v11.scale(v7, v7);
         v11.translate(-8.0F, -8.0F);
         context.drawItem(stack, 0, 0);
         v11.popMatrix();
      }
   }

   private static String m1804(ItemStack stack) {
      int v1 = stack.getComponents().hashCode();
      String v2 = stack.getItem().toString();
      StringBuilder result = new StringBuilder().append((Object)v2);
      return result.append("_").append(v1).toString();
   }

   public static void drawItemCentered(ItemStack stack, float centerX, float centerY, float scale, float alpha) {
      float v5 = 16.0F * scale;
      float v6 = centerX - v5 / 2.0F;
      float result = centerY - v5 / 2.0F;
      drawItem(stack, v6, result, scale, alpha);
   }

   public static boolean needsContextRender(ItemStack stack) {
      return isBlockItem(stack) || isPotionItem(stack) || hasGlint(stack);
   }

   private static record Ks(Sprite sprite) {
   }
}
