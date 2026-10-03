package dev.clutch.module.impl.combat;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.js;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.system.Hu;

import dev.clutch.utils.discord.An;
@Environment(EnvType.CLIENT)
public class sg extends Screen implements IMinecraft {
   private final AutoSwap f341;
   private final int f342;
   private static final float PAD = 5.0F;
   private final List<ItemStack> f344;
   private static final float BTN_H = 14.0F;
   private static final float CELL_GAP = 4.0F;
   private static final float TITLE_H = 14.0F;
   private static final int MAX_COLS = 7;
   private static final float CELL_SIZE = 20.0F;
   private float f340 = 1.0F;
   private final Screen f343;
   private static final float BTN_W = 44.0F;

   private float m429(int i) {
      float result = this.m427();

      return result + (float)(i / this.m418()) * 24.0F;
   }

   private float m425() {
      float result = (float)this.height / this.f340 - this.m423();

      return result / 2.0F;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      this.f340 = 2.0F / (float)EventItemUse.getWindow().getScaleFactor();
      mouseX = (int)((float)mouseX / this.f340);
      mouseY = (int)((float)mouseY / this.f340);
      this.m417();
      float v5 = this.m424();
      float v6 = this.m425();
      float v7 = this.m422();
      float v8 = this.m423();
      vs.ws.blur(v5, v6, v7, v8, 1.0F, 8.0F, 0);
      vs.ys.rect(v5, v6, v7, v8, Up.getColor(0, 0.7F), 8.0F);
      int v21 = this.f342 + 1;
      String v9 = "Slot " + v21 + " — select an item";
      float v10 = Hu.sf_regular.getWidth(v9, 7.0F);
      Hu.sf_regular.draw(v9, v5 + (v7 - v10) / 2.0F, v6 + 5.0F + 2.0F, 7.0F, Up.getColor(255, 1.0F));
      if (this.f344.isEmpty()) {
         String v11 = "Inventory empty";
         float v12 = Hu.sf_regular.getWidth(v11, 7.0F);
         Hu.sf_regular.draw(v11, v5 + (v7 - v12) / 2.0F, this.m427() + 4.0F, 7.0F, Up.getColor(255, 1.0F));
      } else {
         ItemStack v25 = this.f341.tripleSlotItems[this.f342];

         for (int v27 = 0; v27 < this.f344.size(); v27++) {
            ItemStack v13 = this.f344.get(v27);
            float v14 = this.m428(v27);
            float v15 = this.m429(v27);
            boolean v16 = (float)mouseX >= v14 && (float)mouseX <= v14 + 20.0F && (float)mouseY >= v15 && (float)mouseY <= v15 + 20.0F;
            boolean v17 = v25 != null && ItemStack.areItemsAndComponentsEqual(v13, v25);
            int v18 = v17
               ? Up.getColor(255, 255, 255, 0.15F)
               : (
                  v16
                     ? Up.getColor(255, 255, 255, 0.12F)
                     : Up.getColor(255, 255, 255, 0.05F)
               );
            vs.ys.rect(v14, v15, 20.0F, 20.0F, v18, 4.0F);
            if (v17 || v16) {
               vs.ys.outline(
                  v14,
                  v15,
                  20.0F,
                  20.0F,
                  v17 ? 0.6F : 0.5F,
                  Up.getColor(255, 255, 255, v17 ? 0.3F : 0.2F),
                  4.0F
               );
            }

            js.drawItemCenteredWithContext(context, v13, (v14 + 10.0F) * this.f340, (v15 + 10.0F) * this.f340, 0.85F, 1.0F);
            if (v16) {
               String v19 = v13.getName().getString();
               float v20 = Hu.sf_bold.getWidth(v19, 7.0F);
               Hu.sf_bold.draw(v19, v5 + (v7 - v20) / 2.0F, this.m427() + this.m421() + 30.0F, 7.0F, Up.getColor(255, 1.0F));
            }
         }
      }

      float v26 = v5 + (v7 - 44.0F) / 2.0F;
      float v28 = this.m427() + (this.f344.isEmpty() ? 20.0F : this.m421()) + 6.0F;
      boolean v29 = (float)mouseX >= v26 && (float)mouseX <= v26 + 44.0F && (float)mouseY >= v28 && (float)mouseY <= v28 + 14.0F;
      int temp4 = 255;

      vs.ys.rect(v26, v28, 44.0F, 14.0F, Up.getColor(temp4, 255, 255, v29 ? 0.12F : 0.06F), 4.0F);
      vs.ys.outline(
         v26, v28, 44.0F, 14.0F, 0.6F, Up.getColor(255, 255, 255, v29 ? 0.3F : 0.1F), 4.0F
      );
      float v30 = Hu.sf_regular.getWidth("Reset", 6.0F);
      Hu.sf_regular.draw("Reset", v26 + (44.0F - v30) / 2.0F, v28 + 3.5F, 6.0F, Up.getColor(255, v29 ? 0.9F : 0.45F));
      super.render(context, mouseX, mouseY, delta);
   }

   private float m424() {
      return ((float)this.width / this.f340 - this.m422()) / 2.0F;
   }

   private int m419() {
      int result;
      if (this.f344.isEmpty()) {
         result = 0;
      } else {

         double v4 = (double)this.f344.size();

         result = (int)Math.ceil(v4 / (double)this.m418());
      }

      return result;
   }

   private float m420() {
      return (float)this.m418() * 20.0F + (float)(this.m418() - 1) * 4.0F;
   }

   private float m421() {
      float result = (float)this.m419() * 20.0F;

      int v3 = Math.max(0, this.m419() - 1);

      return result + (float)v3 * 4.0F;
   }

   private float m426() {

      return this.m424() + (this.m422() - this.m420()) / 2.0F;
   }

   public void close() {

      EventItemUse.setScreen(this.f343);
   }

   private float m423() {
      return 23.0F + (this.f344.isEmpty() ? 20.0F : this.m421()) + 6.0F + 14.0F + 5.0F;
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double v3 = click.x() / (double)this.f340;
      double v5 = click.y() / (double)this.f340;
      if (click.button() != 0) {
         return super.mouseClicked(click, doubled);
      } else {
         float v7 = this.m424();
         float v8 = this.m425();

         for (int v9 = 0; v9 < this.f344.size(); v9++) {
            float v10 = this.m428(v9);
            float v11 = this.m429(v9);
            if (v3 >= (double)v10 && v3 <= (double)(v10 + 20.0F) && v5 >= (double)v11 && v5 <= (double)(v11 + 20.0F)) {
               this.f341.tripleSlotItems[this.f342] = this.f344.get(v9).copy();
               this.close();
               return true;
            }
         }

         float v13 = v7 + (this.m422() - 44.0F) / 2.0F;
         float v14 = this.m427() + (this.f344.isEmpty() ? 20.0F : this.m421()) + 6.0F;
         if (v3 >= (double)v13 && v3 <= (double)(v13 + 44.0F) && v5 >= (double)v14 && v5 <= (double)(v14 + 14.0F)) {
            this.f341.tripleSlotItems[this.f342] = null;
            this.close();
            return true;
         } else {
            if (v3 < (double)v7 || v3 > (double)(v7 + this.m422()) || v5 < (double)v8 || v5 > (double)(v8 + this.m423())) {
               this.close();
            }

            return super.mouseClicked(click, doubled);
         }
      }
   }

   private int m418() {
      int result = Math.min(7, Math.max(1, this.f344.size()));

      return result;
   }

   private float m427() {
      float result = this.m425();

      return result + 5.0F + 14.0F + 4.0F;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   private void m417() {
      this.f344.clear();
      int v1 = 0;

      while (v1 < 36) {
         ItemStack result = EventItemUse.player.getInventory().getStack(v1);

         ItemStack v2 = result;
         if (!v2.isEmpty()) {
            this.f344.add(v2);
         }

         v1++;
         
      }
   }

   public sg(AutoSwap module, int slotIndex, Screen parent) {
      super(Text.literal("Item select"));
      this.f344 = new ArrayList<>();
      this.f341 = module;
      this.f342 = slotIndex;
      this.f343 = parent;
   }

   private float m428(int i) {
      float result = this.m426();
      float temp1 = (float)(i % this.m418());

      return result + temp1 * 24.0F;
   }

   public boolean shouldPause() {

      return false;
   }

   public sg(AutoSwap module, int slotIndex) {
      this(module, slotIndex, null);
   }

   private float m422() {

      return Math.max(this.m420(), 44.0F) + 10.0F;
   }

   
}
