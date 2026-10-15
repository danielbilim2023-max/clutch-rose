package dev.clutch.module.impl.combat;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.mixin.MinecraftClientAccessor;
import dev.clutch.mixin.PlayerInteractEntityPacketAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Crystal Optimizer",
   desc = "Improves local crystal feedback and placement cadence",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public final class CrystalOptimizer extends Module {
   private static final Map<UUID, Long> HIDDEN_CRYSTALS = new ConcurrentHashMap<>();

   private final BooleanSetting hideAfterAttack = new BooleanSetting(this, "Hide after attack", true);
   private final SliderSetting hideDuration = new SliderSetting(this, "Hide duration (ms)", 450.0F, 100.0F, 1500.0F, 50.0F);
   private final BooleanSetting fasterPlacement = new BooleanSetting(this, "Faster placement", true);
   private final SliderSetting placementDelay = new SliderSetting(this, "Placement delay (ticks)", 0.0F, 0.0F, 1.0F, 1.0F)
      .setVisible(this.fasterPlacement::getValue);

   @Override
   protected void onEnable() {
      HIDDEN_CRYSTALS.clear();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      HIDDEN_CRYSTALS.clear();
      super.onDisable();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (!event.isSend() || !this.hideAfterAttack.getValue()
         || !(event.getPacket() instanceof PlayerInteractEntityC2SPacket packet)
         || EventItemUse.world == null) {
         return;
      }

      boolean[] attack = {false};
      packet.handle(new PlayerInteractEntityC2SPacket.Handler() {
         @Override
         public void attack() {
            attack[0] = true;
         }

         @Override
         public void interact(net.minecraft.util.Hand hand) {
         }

         @Override
         public void interactAt(net.minecraft.util.Hand hand, net.minecraft.util.math.Vec3d pos) {
         }
      });

      if (!attack[0]) {
         return;
      }

      int entityId = ((PlayerInteractEntityPacketAccessor)packet).clutch$getEntityId();
      Entity entity = EventItemUse.world.getEntityById(entityId);
      if (entity instanceof EndCrystalEntity) {
         long expiry = System.currentTimeMillis() + this.hideDuration.getValue().longValue();
         HIDDEN_CRYSTALS.put(entity.getUuid(), expiry);
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      long now = System.currentTimeMillis();
      HIDDEN_CRYSTALS.entrySet().removeIf(entry -> entry.getValue() <= now);

      if (!this.fasterPlacement.getValue() || EventItemUse.player == null || EventItemUse.currentScreen != null
         || (!EventItemUse.player.getMainHandStack().isOf(Items.END_CRYSTAL)
            && !EventItemUse.player.getOffHandStack().isOf(Items.END_CRYSTAL))) {
         return;
      }

      MinecraftClientAccessor client = (MinecraftClientAccessor)EventItemUse;
      int targetDelay = Math.max(0, Math.min(1, this.placementDelay.getValue().intValue()));
      if (client.clutch$getItemUseCooldown() > targetDelay) {
         client.clutch$setItemUseCooldown(targetDelay);
      }
   }

   public static boolean shouldHide(Entity entity) {
      if (!(entity instanceof EndCrystalEntity) || entity.getUuid() == null) {
         return false;
      }

      Long expiry = HIDDEN_CRYSTALS.get(entity.getUuid());
      if (expiry == null) {
         return false;
      }
      if (expiry <= System.currentTimeMillis()) {
         HIDDEN_CRYSTALS.remove(entity.getUuid(), expiry);
         return false;
      }
      return true;
   }
}
