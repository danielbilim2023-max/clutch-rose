package dev.clutch.module.impl.render;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;

/**
 * Anti Trap — stops trap entities from ever appearing on your client.
 *
 * <p>Traps are built from armour stands and chest minecarts: the spawn packet is cancelled
 * before the client creates the entity, so you can walk through without the client-side
 * collision/culling they cause. Enabling the module also sweeps entities that already
 * exist in the loaded world.</p>
 */
@ModuleAnnotation(name = "Anti Trap", category = Category.RENDER, desc = "Module that helps you escape Polish traps")
@Environment(EnvType.CLIENT)
public class AntiTrap extends Module {
   public static AntiTrap INSTANCE;

   public AntiTrap() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.clearTrapEntities();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || !(event.getPacket() instanceof EntitySpawnS2CPacket packet)) return;
      if (this.isTrapEntity(packet.getEntityType())) {
         event.setCancelled(true);
      }
   }

   private void clearTrapEntities() {
      ClientWorld world = EventItemUse.world;
      if (world == null) return;
      List<Entity> trapEntities = new ArrayList<>();
      for (Entity entity : world.getEntities()) {
         if (entity != null && this.isTrapEntity(entity.getType())) {
            trapEntities.add(entity);
         }
      }
      for (Entity entity : trapEntities) {
         removeEntity(entity);
      }
   }

   public boolean isTrapEntity(EntityType<?> entityType) {
      return entityType != null && (entityType.equals(EntityType.ARMOR_STAND) || entityType.equals(EntityType.CHEST_MINECART));
   }

   public static void removeEntity(Entity entity) {
      if (entity != null && !entity.isRemoved()) {
         entity.remove(Entity.RemovalReason.DISCARDED);
      }
   }
}
