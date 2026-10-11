package dev.clutch.module.impl.player;

import java.awt.Color;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(name = "Block Entity Debug", category = Category.PLAYER, desc = "Highlights loaded underground block entities")
@Environment(EnvType.CLIENT)
public class BlockEntityDebug extends Module {
   private static final int MIN_Y = -10;
   private static final long SCAN_INTERVAL_TICKS = 10L;
   private static final long NOTIFICATION_COOLDOWN_TICKS = 100L;
   public static BlockEntityDebug INSTANCE;

   public final BooleanSetting showNBT = new BooleanSetting(this, "Show NBT", true);
   public final BooleanSetting deduplicate = new BooleanSetting(this, "Deduplicate", true);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", true);
   public final BooleanSetting storageColors = new BooleanSetting(this, "Colors", true);
   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final SliderSetting tracerAlpha = new SliderSetting(this, "Tracer Alpha", 230.0F, 1.0F, 255.0F, 1.0F);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Width", 0.035F, 0.005F, 0.12F, 0.005F);

   private Map<BlockPos, String> foundBlockEntities = Map.of();
   private final Map<BlockPos, Long> lastReportedTick = new HashMap<>();
   private Object scannedWorld;
   private long tickCount;

   public BlockEntityDebug() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.foundBlockEntities = Map.of();
      this.lastReportedTick.clear();
      this.scannedWorld = null;
      this.tickCount = 0L;
      this.refreshBlockEntities();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.foundBlockEntities = Map.of();
      this.lastReportedTick.clear();
      this.scannedWorld = null;
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (++this.tickCount % SCAN_INTERVAL_TICKS == 0L) this.refreshBlockEntities();
   }

   private void refreshBlockEntities() {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.foundBlockEntities = Map.of();
         this.scannedWorld = null;
         this.lastReportedTick.clear();
         return;
      }
      if (this.scannedWorld != EventItemUse.world) {
         this.foundBlockEntities = Map.of();
         this.lastReportedTick.clear();
         this.scannedWorld = EventItemUse.world;
      }

      int radius = Math.max(2, EventItemUse.options.getViewDistance().getValue()) + 3;
      ChunkPos center = EventItemUse.player.getChunkPos();
      Map<BlockPos, String> found = new LinkedHashMap<>();
      for (BlockEntity entity : EventItemUse.world.getBlockEntities()) {
         BlockPos pos = entity.getPos();
         if (pos.getY() >= MIN_Y || Math.abs((pos.getX() >> 4) - center.x) > radius
            || Math.abs((pos.getZ() >> 4) - center.z) > radius) continue;
         Identifier id = Registries.BLOCK_ENTITY_TYPE.getId(entity.getType());
         String typeId = id == null ? "unknown" : id.toString();
         if (typeId.contains("sculk")) continue;
         BlockPos immutablePos = pos.toImmutable();
         found.put(immutablePos, typeId);
         this.report(immutablePos, typeId, entity);
      }
      this.foundBlockEntities = Map.copyOf(found);
      this.lastReportedTick.keySet().retainAll(found.keySet());
   }

   private void report(BlockPos pos, String typeId, BlockEntity entity) {
      if (!this.showNBT.getValue()) return;
      Long lastReport = this.lastReportedTick.get(pos);
      if (this.deduplicate.getValue() && lastReport != null) return;
      if (!this.deduplicate.getValue() && lastReport != null && this.tickCount - lastReport < NOTIFICATION_COOLDOWN_TICKS) return;

      this.lastReportedTick.put(pos, this.tickCount);
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null || client.world == null) return;
      String nbt = entity.createNbtWithIdentifyingData(client.world.getRegistryManager()).toString();
      String message = typeId + " (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ") " + nbt;
      client.player.sendMessage(Text.literal(message), false);
   }

   public Map<BlockPos, String> getTargetSnapshot() {
      return this.foundBlockEntities;
   }

   public Color colorFor(BlockPos pos, String typeId) {
      if (this.storageColors.getValue() && StorageESP.INSTANCE != null && EventItemUse.world != null) {
         Block block = EventItemUse.world.getBlockState(pos).getBlock();
         Color configured = StorageESP.INSTANCE.configuredColor(block);
         if (configured != null) return configured;
      }
      return fallbackColor(typeId);
   }

   private static Color fallbackColor(String typeId) {
      return switch (typeId) {
         case "minecraft:mob_spawner" -> new Color(138, 126, 166);
         case "minecraft:furnace", "minecraft:blast_furnace", "minecraft:smoker" -> new Color(125, 125, 125);
         case "minecraft:barrel" -> new Color(255, 140, 140);
         case "minecraft:enchanting_table" -> new Color(80, 80, 255);
         case "minecraft:piston", "minecraft:sticky_piston" -> new Color(35, 226, 0);
         case "minecraft:shulker_box", "minecraft:white_shulker_box", "minecraft:orange_shulker_box",
              "minecraft:magenta_shulker_box", "minecraft:light_blue_shulker_box", "minecraft:yellow_shulker_box",
              "minecraft:lime_shulker_box", "minecraft:pink_shulker_box", "minecraft:gray_shulker_box",
              "minecraft:light_gray_shulker_box", "minecraft:cyan_shulker_box", "minecraft:purple_shulker_box",
              "minecraft:blue_shulker_box", "minecraft:brown_shulker_box", "minecraft:green_shulker_box",
              "minecraft:red_shulker_box", "minecraft:black_shulker_box" -> new Color(134, 0, 158);
         case "minecraft:chest" -> new Color(156, 91, 0);
         case "minecraft:trapped_chest" -> new Color(200, 91, 0);
         case "minecraft:ender_chest" -> new Color(117, 0, 255);
         default -> new Color(255, 255, 255);
      };
   }
}
