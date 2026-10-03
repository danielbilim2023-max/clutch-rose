package dev.clutch.utils;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.misc.Oq;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@Environment(EnvType.CLIENT)
public final class IInstanceAccess implements IMinecraft {
   private static final int USE_TOLERANCE = 8;
   private static final Map<UUID, Map<IInstanceAccess.Hr, Long>> COOLDOWNS = new HashMap<>();
   private static final Map<UUID, IInstanceAccess.Ir> USING = new HashMap<>();
   private static EventTick f1303;
   public static boolean debug;
   private static final List<BiConsumer<PlayerEntity, IInstanceAccess.Hr>> LISTENERS = new ArrayList<>();
   private static final IInstanceAccess INSTANCE = new IInstanceAccess();

   private IInstanceAccess() {
   }

   public static void tick(EventTick event) {
      if (event != f1303) {
         f1303 = event;
         if (EventItemUse.player != null && EventItemUse.world != null) {
            HashSet v1 = new HashSet();

            for (PlayerEntity v3 : EventItemUse.world.getPlayers()) {
               if (v3 != EventItemUse.player) {
                  v1.add(v3.getUuid());
                  IInstanceAccess.Ir v4 = USING.computeIfAbsent(v3.getUuid(), u -> {
                     IInstanceAccess.Ir var10000x = new IInstanceAccess.Ir();

                     return var10000x;
                  });
                  boolean v5 = v3.isUsingItem();
                  if (v5 && !v4.active) {
                     ItemStack v6 = v3.getActiveItem();
                     if (v6.isEmpty()) {
                        v6 = v3.getMainHandStack();
                     }

                     if (v6.isEmpty()) {
                        v6 = v3.getOffHandStack();
                     }

                     v4.stack = v6.copy();
                     v4.ticks = 0;
                  }

                  if (v5) {
                     v4.ticks++;
                  }

                  if (!v5 && v4.active) {
                     int v12 = v4.stack.isEmpty() ? 0 : v4.stack.getMaxUseTime(v3);
                     if (debug && v12 > 0) {
                        String result = v3.getName().getString();
                        String temp1 = v4.stack.getItem().getName().getString();
                        int v8 = v4.ticks;
                        String v9 = temp1;
                        String v10 = result;
                        Oq.send(v10 + ": " + v9 + " " + v8 + "/" + v12, Oq.Qq.INFO);
                     }

                     if (v12 > 0) {

                        if (v4.ticks >= v12 - (8)) {
                           m1657(v3, v4.stack);
                        }
                     }

                     v4.stack = ItemStack.EMPTY;
                     v4.ticks = 0;
                  }

                  v4.active = v5;
               }
            }

            USING.keySet().retainAll(v1);
            m1658();
         }
      }
   }

   public static Map<IInstanceAccess.Hr, Long> SettingVisibility(UUID uuid) {
      Map result;
      if (uuid == null) {
         result = null;
         int v2 = -2102314287;

         
      } else {
         result = COOLDOWNS.get(uuid);
      }

      Map v1 = result;
      return v1 == null ? Map.of() : v1;
   }

   public static int remaining(UUID uuid, IInstanceAccess.Hr item) {
      if (uuid == null) {
         return 0;
      } else {
         Map v2 = COOLDOWNS.get(uuid);
         if (v2 == null) {
            int v4 = 570013408;

            return 0;
         } else {
            Long v3 = (Long)v2.get(item);
            return v3 == null ? 0 : (int)Math.max(0.0, Math.ceil((double)(v3 - System.currentTimeMillis()) / 1000.0));
         }
      }
   }

   private static void m1658() {
      long result = System.currentTimeMillis();

      long v0 = result;
      COOLDOWNS.values().forEach(map -> map.values().removeIf(end -> {
            long var10000x = end;

            boolean v5;
            if (var10000x <= v0) {
               v5 = true;
            } else {
               v5 = false;
               
            }

            return v5;
         }));
      COOLDOWNS.entrySet().removeIf(entry -> {
         boolean var10000x = entry.getValue().isEmpty();

         return var10000x;
      });
   }

   public static void listen(BiConsumer<PlayerEntity, IInstanceAccess.Hr> listener) {
      int v1 = -1057681365;
      int temp1 = v1 * (v1 + 1);

      LISTENERS.add(listener);
      
   }

   public static int players() {
      int v0 = -42079387;
      int temp1 = v0 * (v0 + 1);

      return COOLDOWNS.size();
   }

   public static void clear() {
      COOLDOWNS.clear();
      USING.clear();

      
   }

   public static String format(int seconds) {
      Object[] temp1 = new Object[2];

      temp1[0] = seconds / (60);
      temp1[1] = seconds % (60);
      return String.format("%d:%02d", temp1);
   }

   private static void m1657(PlayerEntity player, ItemStack stack) {
      if (stack.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
         trigger(player, IInstanceAccess.Hr.NOTCH);
      } else if (stack.isOf(Items.GOLDEN_APPLE)) {
         trigger(player, IInstanceAccess.Hr.GAPPLE);
      } else if (stack.isOf(Items.CHORUS_FRUIT)) {
         trigger(player, IInstanceAccess.Hr.CHORUS);
      } else if (stack.isOf(Items.DRIED_KELP)) {
         trigger(player, IInstanceAccess.Hr.KELP);
      } else if (stack.isOf(Items.NETHERITE_SCRAP)) {
         trigger(player, IInstanceAccess.Hr.SCRAP);
      } else if (stack.isOf(Items.POTION)) {

         PotionContentsComponent v2 = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
         if (v2 == null) {
            return;
         }

         Iterator v3 = v2.getEffects().iterator();

         while (true) {

            if (!v3.hasNext()) {
               break;
            }

            StatusEffectInstance v4 = (StatusEffectInstance)v3.next();
            if (v4.getEffectType().value() == StatusEffects.INSTANT_HEALTH.value()) {
               trigger(player, IInstanceAccess.Hr.HEAL);
            }

            if (v4.getEffectType().value() == StatusEffects.NAUSEA.value()) {
               trigger(player, IInstanceAccess.Hr.NAUSEA);
            }
         }
      }
   }

   public static void trigger(PlayerEntity player, IInstanceAccess.Hr item) {
      Map result = COOLDOWNS.computeIfAbsent(player.getUuid(), u -> {
         EnumMap var10000x = new EnumMap(IInstanceAccess.Hr.class);

         return var10000x;
      });
      long temp2 = System.currentTimeMillis();

      result.put(item, temp2 + (long)item.seconds * (6223312682563616521L + -6223312682563615521L));

      for (BiConsumer v3 : LISTENERS) {
         v3.accept(player, item);
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum Gr {
      FIRE_RESISTANCE("Fireproof", StatusEffects.FIRE_RESISTANCE, -22016),
      ABSORPTION("Absorption", StatusEffects.ABSORPTION, -171),
      STRENGTH("Strength", StatusEffects.STRENGTH, -43691),
      REGENERATION("Regen", StatusEffects.REGENERATION, -43521),
      RESISTANCE("Resistance", StatusEffects.RESISTANCE, -7829249),
      SPEED("Speed", StatusEffects.SPEED, -11141121);
      public final RegistryEntry<StatusEffect> effect;
      public final int color;
      public final String label;

      private Gr(String label, RegistryEntry<StatusEffect> effect, int color) {
         this.label = label;
         this.effect = effect;
         this.color = color;
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum Hr {
      GAPPLE("Gap", 30, Items.GOLDEN_APPLE),
      NAUSEA("Nausea", 60, Items.POTION),
      KELP("Plast", 20, Items.DRIED_KELP),
      HEAL("Heal", 20, Items.POTION),
      CHORUS("Chorus", 20, Items.CHORUS_FRUIT),
      NOTCH("Enchant", 150, Items.ENCHANTED_GOLDEN_APPLE),
      SCRAP("Trap", 15, Items.NETHERITE_SCRAP);
      public final String label;
      public final int seconds;
      public final Item icon;

      private Hr(String label, int seconds, Item icon) {
         this.label = label;
         this.seconds = seconds;
         this.icon = icon;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class Ir {
      ItemStack stack = ItemStack.EMPTY;
      boolean active;
      int ticks;

      
   }
}
