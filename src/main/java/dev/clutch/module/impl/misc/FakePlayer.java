package dev.clutch.module.impl.misc;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.StrayEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.entity.mob.ZoglinEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.ZombieHorseEntity;
import net.minecraft.entity.mob.ZombieVillagerEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.Particles;
import dev.clutch.module.impl.render.TotemGhost;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTrace;

@ModuleAnnotation(
   name = "Fake Player",
   desc = "Spawns a fake player [Ban on SP / HW]",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class FakePlayer extends Module {
   public static OtherClientPlayerEntity fakePlayer;
   private int f955 = 0;
   private long f956 = 0L;

   @EventTarget
   public void onPacket(EventStep event) {
      if (EventItemUse.player != null && EventItemUse.world != null && fakePlayer != null) {
         if (event.isSend()) {
            if (event.getPacket() instanceof PlayerInteractEntityC2SPacket v2 && EventItemUse.crosshairTarget instanceof EntityHitResult v8) {
               Entity v10 = v8.getEntity();
               if (v10 != null) {

                  if (v10.getId() == fakePlayer.getId()) {
                     v2.handle(new Handler() {
                        public void attack() {
                           FakePlayer.this.m1232();

                           
                        }

                        public void interactAt(Hand hand, Vec3d pos) {
                        }

                        public void interact(Hand hand) {
                        }

                        
                     });
                  }
               }
            }

            if (event.getPacket() instanceof ExplosionS2CPacket v7) {
               this.m1238(v7);
            }
         }
      }
   }

   private void m1237(OtherClientPlayerEntity target) {
      EventItemUse.player.playSound(SoundEvents.ITEM_TOTEM_USE, 1.0F, 1.0F);
      TotemGhost v2 = Client.get().moduleManager().get(TotemGhost.class);
      if (v2 != null) {
         v2.spawnGhost(target);
      }

      Particles v3 = Client.get().moduleManager().get(Particles.class);
      if (v3.totem.getValue()) {
         for (int v4 = 0; (float)v4 < v3.onTtSizs.getValue(); v4++) {
            double v5 = PacketUtil.randomValue(0.0, Math.PI * 2);
            double v7 = PacketUtil.randomValue(2.5, 4.0);
            double v9 = Math.cos(v5) * v7;
            double result = Math.sin(v5);

            double v11 = result * v7;
            double v13 = PacketUtil.randomValue(0.0, (double)(target.getHeight() / 2.0F));
            v3.spawnParticleTotem(
               v3.totemParticles,
               new Vec3d(
                  target.getX() + PacketUtil.randomValue(-0.2, 0.2),
                  target.getY() + (double)PacketUtil.randomValue(0.1F, target.getHeight()),
                  target.getZ() + PacketUtil.randomValue(-0.2, 0.2)
               ),
               new Vec3d(v9, v13, v11)
            );
         }
      } else {
         EventItemUse.particleManager.addEmitter(target, ParticleTypes.TOTEM_OF_UNDYING, 30);
      }

      target.clearStatusEffects();
      target.setHealth(4.0F);
      target.setAbsorptionAmount(12.0F);
      this.f955 = 1400;
   }

   private void m1238(ExplosionS2CPacket explosion) {
      Vec3d v2 = explosion.center();
      double v3 = fakePlayer.getEntityPos().distanceTo(v2);

      if (!(v3 > 11.0)) {
         float v5 = (float)((1.0 - v3 / 11.0) * 12.0);
         this.m1236(fakePlayer, v5);
         EventItemUse.player.playSound((SoundEvent)SoundEvents.ENTITY_GENERIC_EXPLODE.value(), 0.7F, 1.0F);
      }
   }

   private void m1236(OtherClientPlayerEntity target, float damage) {
      float v3 = target.getAbsorptionAmount();

      if (v3 > 0.0F) {
         float v4 = Math.min(v3, damage);
         target.setAbsorptionAmount(v3 - v4);
         damage -= v4;
      }

      if (damage > 0.0F) {

         float v9 = target.getHealth();
         float v5 = Math.max(target.getHealth() - damage, 0.5F);
         target.setHealth(v5);
      }

      target.hurtTime = 10;
      target.timeUntilRegen = 10;
      if (!target.hasStatusEffect(StatusEffects.REGENERATION) || target.getStatusEffect(StatusEffects.REGENERATION).getDuration() < 100) {
         target.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1));
      }

      if (!target.hasStatusEffect(StatusEffects.ABSORPTION) || target.getStatusEffect(StatusEffects.ABSORPTION).getDuration() < 20) {
         target.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 100, 1));
      }

      if (target.getHealth() <= 1.0F && target.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
         this.m1237(target);
      }
   }

   private float m1233(PlayerEntity attacker, LivingEntity target) {
      ItemStack result = attacker.getMainHandStack();

      ItemStack v3 = result;
      double v4 = attacker.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
      float v6 = attacker.getAttackCooldownProgress(0.5F);
      float v7 = (float)(v4 * (double)(0.2F + v6 * v6 * 0.8F));
      boolean v8 = attacker.getVelocity().y < -0.08 && !attacker.isOnGround() && !attacker.isSprinting();
      if (v8) {
         v7 *= 1.5F;
      }

      DynamicRegistryManager v9 = attacker.getEntityWorld().getRegistryManager();
      Registry<Enchantment> v10 = v9.getOrThrow(RegistryKeys.ENCHANTMENT);
      int v11 = v10.getEntry(Enchantments.SHARPNESS.getValue()).map(entry -> {

         return EnchantmentHelper.getLevel(entry, v3);
      }).orElse(0);
      if (v11 > 0) {
         float v12 = 0.5F + 0.5F * (float)v11;
         v7 += v12;
      }

      int v18 = v10.getEntry(Enchantments.SMITE.getValue()).map(entry -> {

         return EnchantmentHelper.getLevel(entry, v3);
      }).orElse(0);
      if (v18 > 0 && this.m1234(target)) {
         float v21 = (float)v18;

         float v13 = 2.5F * v21;
         v7 += v13;
      }

      int v19 = v10.getEntry(Enchantments.BANE_OF_ARTHROPODS.getValue()).map(entry -> {

         Integer var10000x = EnchantmentHelper.getLevel(entry, v3);

         return var10000x;
      }).orElse(0);

      if (v19 > 0 && this.m1235(target)) {
         float v14 = 2.5F * (float)v19;
         v7 += v14;
      }

      return v7;
   }

   private boolean m1234(Entity e) {
      if (!(e instanceof ZombieEntity) && !(e instanceof SkeletonEntity)) {

         if (!(e instanceof WitherSkeletonEntity)
            && !(e instanceof WitherEntity)
            && !(e instanceof ZoglinEntity)
            && !(e instanceof ZombieHorseEntity)
            && !(e instanceof ZombieVillagerEntity)
            && !(e instanceof HuskEntity)
            && !(e instanceof StrayEntity)
            && !(e instanceof DrownedEntity)
            && !(e instanceof PhantomEntity)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void onDisable() {
      this.onToggled(false);
      super.onDisable();
      
   }

   @EventTarget
   public void onRender(EventTrace event) {
      if (EventItemUse.player != null && EventItemUse.world != null && fakePlayer != null) {
         fakePlayer.setYaw(0.0F);
         fakePlayer.setPitch(0.0F);
         fakePlayer.setHeadYaw(0.0F);
         fakePlayer.setBodyYaw(0.0F);
         fakePlayer.setMainArm(EventItemUse.player.getMainArm());
         if (this.f955 > 0) {

            this.f955--;

            if (this.f955 % (20) == 0) {
               fakePlayer.setHealth(Math.min(fakePlayer.getHealth() + 1.0F, 20.0F));
            }
         }
      }
   }

   private void m1232() {
      if (!(EventItemUse.player.squaredDistanceTo(fakePlayer) > 36.0)) {
         float v1 = this.m1233(EventItemUse.player, fakePlayer);
         long v2 = System.currentTimeMillis();
         long result = v2 - this.f956;

         if (result >= -7428504770041729774L + 7428504770041729874L) {
            boolean v4 = EventItemUse.player.getVelocity().y < -0.08 && !EventItemUse.player.isOnGround() && !EventItemUse.player.isSprinting();
            EventItemUse.player.playSound(v4 ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT : SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, 1.0F, 1.0F);
            this.f956 = v2;
         }

         this.m1236(fakePlayer, v1);
      }
   }

   @Override
   public void onEnable() {
      this.onToggled(true);

      super.onEnable();
   }

   public void onToggled(boolean active) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (!active) {
            if (fakePlayer != null) {
               fakePlayer.discard();
               fakePlayer = null;
            }
         } else {
            GameProfile result = new GameProfile(UUID.fromString("32d0a964-137a-2c03-7cc9-df6700000000"), "CLUTCH_BOT");
            GameProfile v2 = result;
            fakePlayer = new OtherClientPlayerEntity(EventItemUse.world, v2);
            fakePlayer.refreshPositionAndAngles(
               EventItemUse.player.getX(),
               EventItemUse.player.getY(),
               EventItemUse.player.getZ(),
               EventItemUse.player.getYaw(),
               EventItemUse.player.getPitch()
            );
            fakePlayer.setStackInHand(Hand.MAIN_HAND, new ItemStack(Items.NETHERITE_SWORD));
            fakePlayer.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
            fakePlayer.setHealth(20.0F);
            fakePlayer.setAbsorptionAmount(0.0F);
            EventItemUse.world.addEntity(fakePlayer);
         }
      }
   }

   private boolean m1235(Entity e) {
      if (!(e instanceof SpiderEntity)) {

         if (!(e instanceof CaveSpiderEntity)) {

            if (!(e instanceof SilverfishEntity) && !(e instanceof EndermiteEntity) && !(e instanceof BeeEntity)) {
               return false;
            }
         }
      }

      return true;
   }

   
}
