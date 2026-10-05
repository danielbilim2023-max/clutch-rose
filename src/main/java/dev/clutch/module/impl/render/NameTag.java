package dev.clutch.module.impl.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.text.StringVisitable.StyledVisitor;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fStack;
import org.joml.Vector4d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.utils.misc.Zq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.render.et;
import dev.clutch.utils.render.js;
import dev.clutch.utils.render.vs;
import dev.clutch.module.impl.misc.NameProtect;
import dev.clutch.module.impl.misc.ReportHelper;
import dev.clutch.utils.ItemUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventItemUse;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventRenderModel;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Name Tag",
   category = Category.RENDER,
   desc = "Shows entity names, HP, and armor"
)
@Environment(EnvType.CLIENT)
public class NameTag extends Module {
   public BooleanSetting player = new BooleanSetting(this, "Display players", true);
   private final List<Entity> entities;
   public BooleanSetting ignoreNaked = new BooleanSetting(this, "Ignore unarmored players", false).setVisible(() -> {

      return this.player.getValue();
   });
   public BooleanSetting mobs;
   public BooleanSetting handItems = new BooleanSetting(this, "Held items", false).setVisible(() -> {
      return this.player.getValue();
   });
   public BooleanSetting items;

   @EventTarget
   public void onTick(EventRenderModel e) {
      this.entities.clear();
      if (IMinecraft.EventItemUse.world != null) {
         for (Entity v3 : IMinecraft.EventItemUse.world.getEntities()) {
            if (Optimization.optEntities) {
               double ndx = v3.getX() - IMinecraft.EventItemUse.player.getX();
               double ndy = v3.getY() - IMinecraft.EventItemUse.player.getY();
               double ndz = v3.getZ() - IMinecraft.EventItemUse.player.getZ();
               if (ndx * ndx + ndy * ndy + ndz * ndz > 4096.0D) continue;
            }
            if (v3 instanceof PlayerEntity) {
               PlayerEntity v4 = (PlayerEntity)v3;
               if (this.player.getValue()
                  && (v4.getCustomName() == null || !v4.getCustomName().getString().startsWith("Ghost_"))
                  && (!this.ignoreNaked.getValue() || hasArmor(v4))) {
                  this.entities.add(v3);
               }
            } else if (v3 instanceof LivingEntity) {

               if (this.mobs.getValue()) {
                  this.entities.add(v3);
               }
            } else if (v3 instanceof ItemEntity && this.items.getValue()) {
               this.entities.add(v3);
            }
         }
      }
   }

   @EventTarget(
      priority = 500
   )
   public void onTick(EventReceivePacket e) {
      DrawContext v2 = e.getDrawContext();
      float v3 = e.getPartialTicks();
      et.capture();
      if (IMinecraft.EventItemUse.world != null && IMinecraft.EventItemUse.player != null) {
         for (Entity v5 : this.entities) {
            Vector4d v6 = Zq.getVector4D(v5, v3);
            if (!Zq.cantSee(v6)) {
               float v7 = (float)IMinecraft.EventItemUse.gameRenderer.getCamera().getCameraPos().distanceTo(v5.getBoundingBox().getCenter());
               if (Optimization.optNameTags && v7 > 64.0F) continue;
               if (!(v7 < 1.0F)) {
                  float v8 = (float)Zq.centerX(v6);
                  float v9 = (float)v6.y - 12.0F;
                  String v10 = "";
                  boolean v11 = false;
                  if (v5 instanceof PlayerEntity v12) {
                     v11 = Client.get().friendManager().isFriend(v12.getName().getString());
                     String v15 = Client.get().moduleManager().get(NameProtect.class).isEnabled()
                           && Client.get().moduleManager().get(NameProtect.class).friends.getValue()
                           && Client.get().friendManager().isFriend(v12.getNameForScoreboard())
                        ? "Friend"
                        : toColoredString(v12.getDisplayName()).replace("⚡", "");
                     String result = v15.replace(IMinecraft.EventItemUse.player.getName().getString(), "Clutch Solution");
                     String temp1 = String.valueOf(Formatting.RED);
                     String v16 = String.valueOf(v5.isInvisible() ? "null " : (int)this.getHealth(v12));
                     String v17 = temp1;
                     String v18 = result;
                     v10 = v18 + " " + v17 + v16 + "IMinecraft";
                  } else if (v5 instanceof LivingEntity v13) {
                     String v32 = v13.getType().getName().getString();
                     String v34 = String.valueOf(Formatting.GRAY);
                     String temp2 = String.valueOf(Formatting.WHITE);
                     int temp3 = (int)this.getHealth(v13);
                     String v19 = String.valueOf(Formatting.GRAY);
                     int v20 = temp3;
                     String v21 = temp2;
                     String v22 = v34;
                     String v23 = v32;
                     v10 = v23 + v22 + " / " + v21 + v20 + v19 + "IMinecraft";
                  } else if (v5 instanceof ItemEntity) {
                     ItemEntity v14 = (ItemEntity)v5;
                     ItemStack v31 = v14.getStack();
                     String v33 = v31.getFormattedName().getString();
                     String v35 = String.valueOf(Formatting.GRAY);
                     String v36 = String.valueOf(Formatting.WHITE);
                     int v24 = v14.getStack().getCount();

                     String v25 = v36;
                     String v26 = v35;
                     String v27 = v33;
                     v10 = v27 + v26 + " x" + v25 + v24;
                  }

                  this.renderTag(v2, v5, v10, v8, v9, v11, v3);
                  if (v5 instanceof PlayerEntity) {
                     PlayerEntity v29 = (PlayerEntity)v5;
                     if (this.player.getValue() && this.handItems.getValue() && (!Optimization.optNameTagsArmor || v7 <= 32.0F)) {
                        this.renderHandItems(v2, v29, v8, (float)v6.w);
                     }
                  }
               }
            }
         }
      }
   }

   private float getHealth(LivingEntity entity) {
      float v2 = entity.getHealth() + entity.getAbsorptionAmount();
      if (!Optimization.optScoreboard && entity instanceof PlayerEntity v3 && IMinecraft.EventItemUse.world != null) {
         ScoreboardObjective v4 = IMinecraft.EventItemUse.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
         if (v4 != null) {
            MutableText v5 = ReadableScoreboardScore.getFormattedScore(
               IMinecraft.EventItemUse.world.getScoreboard().getScore(v3, v4), v4.getNumberFormatOr(StyledNumberFormat.EMPTY)
            );

            try {
               v2 = Float.parseFloat(Up.removeFormatting(v5.getString()));
            } catch (Exception v8) {
               
            }
         }
      }

      return ItemUtil.isCopyTime() ? entity.getHealth() : MathHelper.clamp(v2, 0.0F, entity.getMaxHealth() + entity.getAbsorptionAmount());
   }

   private void renderHandItems(DrawContext context, PlayerEntity entity, float centerX, float feetY) {
      ItemStack v5 = entity.getMainHandStack();
      ItemStack v6 = entity.getOffHandStack();
      ArrayList<ItemStack> result = new ArrayList<>();

      ArrayList<ItemStack> v7 = result;
      if (!v5.isEmpty()) {
         v7.add(v5);
      }

      if (!v6.isEmpty()) {
         v7.add(v6);
      }

      if (!v7.isEmpty()) {
         float v8 = 6.0F;
         float v9 = 8.0F;
         float v10 = 4.0F;
         float v11 = 2.0F;
         float v12 = 13.0F;
         float v13 = 2.0F;
         float v14 = 2.0F;
         float v15 = (float)IMinecraft.EventItemUse.getWindow().getScaleFactor();
         float v16 = v14 / v15;
         int v17 = Client.get().friendManager().isFriend(entity.getName().getString()) ? Up.getColor(0, 255, 0) : Up.background();
         if (ReportHelper.isReported(entity)) {
            v17 = ReportHelper.getReportColor(v17);
            
         }

         float v18 = feetY + 2.0F;

         for (ItemStack v20 : v7) {
            String v21 = toColoredString(v20.getFormattedName());
            float v22 = Hu.sf_regular.getWidth(v21, v8);
            float v23 = v10 * 2.0F + v9 + v11 + v22;
            float v24 = centerX - v23 / 2.0F;
            vs.ws.blur(v24, v18 - 0.75F, v23, v12, 1.0F, 4.0F, Up.replAlpha(v17, InterFace.getInstance().alphaHUD.getValue() * 0.5F));
            Matrix3x2fStack v25 = context.getMatrices();
            v25.pushMatrix();
            v25.translate((v24 + v10 + v9 / 2.0F) * v16, (v18 + v12 / 2.0F - 1.0F) * v16);
            v25.scale(0.5F, 0.5F);
            js.drawItemWithContext(context, v20, -8.0F, -8.0F, 1.0F, 1.0F);
            v25.popMatrix();
            float v26 = v24 + v10 + v9 + v11;
            float v27 = v18 + v12 / 2.0F - 4.8F;
            Hu.sf_regular.draw(v21, v26, v27, v8, Up.WHITE);
            v18 += v12 + v13;
         }
      }
   }

   public static boolean hasArmor(PlayerEntity p) {
      if (p.getEquippedStack(EquipmentSlot.HEAD).isEmpty()) {
         boolean result = p.getEquippedStack(EquipmentSlot.CHEST).isEmpty();

         if (result && p.getEquippedStack(EquipmentSlot.LEGS).isEmpty()) {

            if (p.getEquippedStack(EquipmentSlot.FEET).isEmpty()) {
               return false;
            }
         }
      }

      return true;
   }

   private static String toColoredString(Text text) {
      StringBuilder v1 = new StringBuilder();
      StyledVisitor temp1 = (style, str) -> {
         TextColor v3x = style.getColor();
         if (v3x != null) {
            StringBuilder result = v1.append("§#");
            Object[] temp2 = new Object[1];

            temp2[0] = v3x.getRgb();
            result.append(String.format("%06X", temp2));
         }

         v1.append(str);
         return Optional.empty();
      };

      text.visit(temp1, Style.EMPTY);
      return v1.toString();
   }

   public NameTag() {
      this.mobs = new BooleanSetting(this, "Display mobs", true);
      this.items = new BooleanSetting(this, "Display items", true);
      this.entities = new ArrayList<>();
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {

      this.entities.clear();
   }

   private void renderTag(DrawContext context, Entity entity, String name, float x, float y, boolean isFriend, float tickDelta) {
      EventItemUse v8 = new EventItemUse(name);
      v8.hook();
      name = v8.getText();
      float v9 = 6.0F;
      float v10 = 4.0F;
      float v11 = 4.0F;
      ArrayList<ItemStack> v12 = new ArrayList<>();
      if (entity instanceof LivingEntity v13) {
         for (EquipmentSlot v15 : EquipmentSlot.VALUES) {
            ItemStack v16 = v13.getEquippedStack(v15);
            if (!v16.isEmpty()) {
               v12.add(v16);
            }
         }
      }

      float v38 = 10.0F;
      float v39 = 8.0F;
      float v40 = v12.isEmpty() ? 0.0F : v11 + (float)(v12.size() - 1) * v38 + v39;
      float v41 = Hu.sf_regular.getWidth(name, v9);
      float v17 = v41 + v40;
      float v18 = v17 + v10 * 2.0F;
      float v19 = 15.0F;
      float v20 = x - v18 / 2.0F;
      float v21 = y - 3.0F;
      int v22 = isFriend ? Up.getColor(0, 255, 0) : Up.background();
      if (ReportHelper.isReported(entity)) {
         v22 = ReportHelper.getReportColor(v22);
      }

      vs.ws.blur(v20, v21, v18, v19, 1.0F, 4.0F, Up.replAlpha(v22, InterFace.getInstance().alphaHUD.getValue() * 0.5F));
      Client.get().render2D().flushAll();
      float v23 = v20 + v10;
      float v24 = v21 + v19 / 2.0F - Hu.sf_regular.getHeight(v9) / 2.0F - 0.1F;

      Hu.sf_regular.draw(name, v23, v24, v9, Up.WHITE);
      if (!v12.isEmpty()) {
         float v25 = 2.0F;
         float v26 = (float)IMinecraft.EventItemUse.getWindow().getScaleFactor();
         float v27 = v25 / v26;
         float v28 = v23 + v41 + v11;
         float v29 = v21 + v19 / 2.0F - 0.5F;
         float v30 = 0.0F;

         for (ItemStack v32 : v12) {
            Matrix3x2fStack v33 = context.getMatrices();
            v33.pushMatrix();

            v33.translate((v28 + v30 + v39 / 2.0F) * v27, v29 * v27);

            v33.scale(0.5F, 0.5F);
            js.drawItemWithContext(context, v32, -8.0F, -8.0F, 1.0F, 1.0F);
            v33.popMatrix();
            v30 += v38;
         }
      }
   }

   public static NameTag get() {
      return Uq.get(NameTag.class);
   }

   
}
