package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Target information panel with health and equipment. */
public class TargetHud extends PillElement {
   private static final EquipmentSlot[] SLOTS = {
      EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS,
      EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
   };
   private static final float MAIN_H = 40.0F;
   private static final float SLOT = 10.0F;
   private static final float SLOT_GAP = 5.625F;
   private static final float SLOT_STRIDE = 15.625F;

   private final ItemStack[] equipment = new ItemStack[SLOTS.length];
   private float panelP;
   private float smoothWidth = -1.0F;
   private float smoothHealth = -1.0F;
   private long lastFrame = -1L;
   private String name = "";
   private String typeLabel = "";
   private Identifier skin;
   private ItemStack portrait = ItemStack.EMPTY;
   private float health;
   private float maxHealth = 20.0F;
   private int snapshotId = Integer.MIN_VALUE;

   public TargetHud(Vf drag) {
      super("TargetHud", drag);
      java.util.Arrays.fill(this.equipment, ItemStack.EMPTY);
   }

   @Override
   protected float rounding() {
      return 10.0F;
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && (this.target() != null
         || this.mc.currentScreen instanceof ChatScreen || this.panelP > 0.02F);
   }

   private LivingEntity target() {
      if (this.mc.player == null || this.mc.world == null) {
         return null;
      }
      dev.clutch.module.impl.render.InterFace interFace = dev.clutch.module.impl.render.InterFace.getInstance();
      String mode = interFace == null ? "Crosshair" : interFace.targetHudTarget.getValue();
      boolean mobs = interFace == null || interFace.targetHudMobs.getValue();
      float range = interFace == null ? 24.0F : interFace.targetHudRange.getValue();

      LivingEntity aura = AttackAura.target;
      if ("Aura".equals(mode)) {
         return this.valid(aura, range, mobs) ? aura : null;
      }
      if ("Crosshair".equals(mode)) {
         return this.lookTarget(range, mobs);
      }

      LivingEntity best = null;
      double bestScore = Double.MAX_VALUE;
      net.minecraft.util.math.Box box = this.mc.player.getBoundingBox().expand(range);
      for (LivingEntity candidate : this.mc.world.getEntitiesByClass(
         LivingEntity.class, box, entity -> this.valid(entity, range, mobs))) {
         double distance = this.mc.player.squaredDistanceTo(candidate);
         net.minecraft.util.math.Vec3d direction = new net.minecraft.util.math.Vec3d(
            candidate.getX() - this.mc.player.getX(),
            candidate.getY() - this.mc.player.getY(),
            candidate.getZ() - this.mc.player.getZ()).normalize();
         double facing = this.mc.player.getRotationVec(1.0F).dotProduct(direction);
         double score = distance - facing * 4.0;
         if (score < bestScore) {
            bestScore = score;
            best = candidate;
         }
      }
      return best;
   }

   private LivingEntity lookTarget(float range, boolean mobs) {
      net.minecraft.util.math.Vec3d start = this.mc.player.getEyePos();
      net.minecraft.util.math.Vec3d end = start.add(
         this.mc.player.getRotationVec(1.0F).multiply(range));
      net.minecraft.util.math.Box box = this.mc.player.getBoundingBox().expand(range);
      net.minecraft.util.hit.EntityHitResult hit = net.minecraft.entity.projectile.ProjectileUtil.raycast(
         this.mc.player, start, end, box,
         entity -> entity instanceof LivingEntity living && this.valid(living, range, mobs), range);
      return hit != null && hit.getEntity() instanceof LivingEntity living ? living : null;
   }

   private static ItemStack spawnEgg(EntityType<?> type) {
      Identifier id = EntityType.getId(type);
      Item item = Registries.ITEM.get(Identifier.of(id.getNamespace(), id.getPath() + "_spawn_egg"));
      return item == Items.AIR ? ItemStack.EMPTY : item.getDefaultStack();
   }

   private boolean valid(LivingEntity entity, float range, boolean mobs) {
      if (entity == null || entity == this.mc.player || entity.isRemoved() || !entity.isAlive()) {
         return false;
      }
      if (entity instanceof net.minecraft.entity.decoration.ArmorStandEntity) {
         return false;
      }
      if (entity instanceof net.minecraft.entity.player.PlayerEntity player && player.isSpectator()) {
         return false;
      }
      if (!mobs && !(entity instanceof net.minecraft.entity.player.PlayerEntity)) {
         return false;
      }
      return this.mc.player.squaredDistanceTo(entity) <= (double)range * (double)range;
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      if (this.mc.player == null) {
         return;
      }
      long now = System.currentTimeMillis();
      float dt = this.lastFrame < 0L ? 16.0F : Math.min((float)(now - this.lastFrame), 100.0F);
      this.lastFrame = now;
      LivingEntity target = this.target();
      if (target == null && (this.mc.currentScreen instanceof ChatScreen || HudElement.editorMode)) {
         target = this.mc.player;
      }
      if (target != null) {
         this.snapshot(target);
      }

      this.panelP += ((target != null ? 1.0F : 0.0F) - this.panelP) * (1.0F - (float)Math.exp(-dt / 55.0F));
      this.panelP = MathHelper.clamp(this.panelP, 0.0F, 1.0F);
      if ((target == null && this.panelP <= 0.02F) || this.name.isEmpty()) {
         return;
      }

      float a = alpha * HudStyle.easeOutCubic(this.panelP);
      Yt font = HudFonts.BOLD;
      if (this.smoothHealth < 0.0F) {
         this.smoothHealth = this.health;
      }
      this.smoothHealth += (this.health - this.smoothHealth) * (1.0F - (float)Math.exp(-dt / 90.0F));

      String hp = Integer.toString(Math.round(this.smoothHealth));
      float nameWidth = font.getWidth(this.name, 9.375F) + 7.5F
         + font.getWidth(hp, 9.375F) + 1.0F + font.getWidth("hp", 6.25F);
      float textBlock = Math.max(68.75F, Math.max(nameWidth, font.getWidth(this.typeLabel, 6.25F)));
      float mainWidth = 38.75F + textBlock + 8.75F;

      float slotsWidth = 15.0F + SLOTS.length * SLOT + (SLOTS.length - 1) * SLOT_GAP;
      float targetWidth = Math.max(mainWidth, slotsWidth + 15.0F);
      if (this.smoothWidth < 0.0F) {
         this.smoothWidth = targetWidth;
      }
      this.smoothWidth += (targetWidth - this.smoothWidth) * (1.0F - (float)Math.exp(-dt / 70.0F));
      this.width = (int)Math.ceil(this.smoothWidth);
      this.height = (int)Math.ceil(62.5F);

      this.drawPill(context, a);

      float headX = this.x + 8.75F;
      float headY = this.y + 8.75F;
      if (this.skin != null) {
         HudItemQueue.texture(this.skin, headX, headY, 22.5F, 22.5F, 8.0F, 8.0F, 8.0F, 8.0F);
         HudItemQueue.texture(this.skin, headX, headY, 22.5F, 22.5F, 40.0F, 8.0F, 8.0F, 8.0F);
      } else if (!this.portrait.isEmpty()) {
         vr.rect(headX, headY, 22.5F, 22.5F, HudStyle.badgeBackground(a), 3.75F);
         drawItem(context, this.portrait, headX, headY, 22.5F);
      } else {
         vr.rect(headX, headY, 22.5F, 22.5F, HudStyle.badgeBackground(a), 3.75F);
         String letter = this.name.isEmpty() ? "?" : this.name.substring(0, 1).toUpperCase();
         font.draw(letter, headX + 11.25F - font.getWidth(letter, 11.25F) / 2.0F,
            HudStyle.textY(font, 11.25F, headY + 11.25F), 11.25F, HudStyle.accent(a));
      }

      float textX = this.x + 8.75F + 22.5F + 7.5F;
      font.draw(this.typeLabel, textX, this.y + 8.25F, 6.25F, HudStyle.dimText(a));
      float nameY = HudStyle.textY(font, 9.375F, this.y + 8.75F + 11.25F);
      font.draw(this.name, textX, nameY, 9.375F, HudStyle.text(a));
      float hpX = textX + font.getWidth(this.name, 9.375F) + 7.5F;
      font.draw(hp, hpX, nameY, 9.375F, HudStyle.text(a));
      font.draw("hp", hpX + font.getWidth(hp, 9.375F) + 1.0F, nameY + 3.0F, 6.25F, HudStyle.accent(a));

      float barY = this.y + 8.75F + 22.5F - 3.125F;
      float fill = this.maxHealth > 0.0F ? MathHelper.clamp(this.smoothHealth / this.maxHealth, 0.0F, 1.0F) : 0.0F;
      vr.rect(textX, barY, textBlock, 3.125F, HudStyle.badgeBackground(a), 1.5625F);
      if (fill > 0.01F) {
         vr.rect(textX, barY, Math.max(3.125F, textBlock * fill), 3.125F, HudStyle.accent(a), 1.5625F);
      }

      float slotsX = this.x + (this.width - slotsWidth) / 2.0F;
      float slotsY = this.y + MAIN_H + 5.0F;
      vr.blur(slotsX, slotsY, slotsWidth, 17.5F, 1.0F, 8.75F, HudStyle.background(a, moduleBackgroundAlpha()));
      vr.rect(slotsX, slotsY, slotsWidth, 17.5F, HudStyle.background(a, moduleBackgroundAlpha()), 8.75F);
      vr.outline(slotsX, slotsY, slotsWidth, 17.5F, 0.6F, HudStyle.outline(a), 8.75F);
      float slotX = slotsX + 7.5F;
      float slotCenter = slotsY + 8.75F;
      for (int i = 0; i < SLOTS.length; i++) {
         ItemStack stack = this.equipment[i];
         if (stack.isEmpty()) {
            font.draw("x", slotX + 5.0F - font.getWidth("x", 6.25F) / 2.0F,
               HudStyle.textY(font, 6.25F, slotCenter), 6.25F, HudStyle.dimText(a * 0.7F));
         } else {
            drawItem(context, stack, slotX, slotCenter - 5.0F, SLOT);
         }
         slotX += SLOT_STRIDE;
      }
   }

   private void snapshot(LivingEntity target) {
      if (this.snapshotId != target.getId()) {
         this.snapshotId = target.getId();
         this.name = target.getName().getString();
         this.typeLabel = target.getType().getName().getString();
         if (target instanceof AbstractClientPlayerEntity player) {
            this.skin = player.getSkin().body().texturePath();
            this.portrait = ItemStack.EMPTY;
         } else {
            this.skin = null;
            this.portrait = spawnEgg(target.getType());
         }
         java.util.Arrays.fill(this.equipment, ItemStack.EMPTY);
      }
      this.health = target.getHealth() + target.getAbsorptionAmount();
      this.maxHealth = Math.max(1.0F, target.getMaxHealth());
      for (int i = 0; i < SLOTS.length; i++) {
         ItemStack stack = target.getEquippedStack(SLOTS[i]);
         this.equipment[i] = stack == null ? ItemStack.EMPTY : stack;
      }
   }
}
