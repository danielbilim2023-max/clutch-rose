package dev.clutch.module.impl.player;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;

@ModuleAnnotation(name = "Storage ESP", category = Category.RENDER, desc = "Highlights loaded storage blocks")
@Environment(EnvType.CLIENT)
public class StorageESP extends Module {
   public static StorageESP INSTANCE;
   public static final List<Block> TARGETS = List.of(
      Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.SHULKER_BOX,
      Blocks.WHITE_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX,
      Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX, Blocks.LIME_SHULKER_BOX,
      Blocks.PINK_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX,
      Blocks.CYAN_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX,
      Blocks.BROWN_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.RED_SHULKER_BOX,
      Blocks.BLACK_SHULKER_BOX, Blocks.BARREL, Blocks.FURNACE, Blocks.BLAST_FURNACE,
      Blocks.SMOKER, Blocks.SPAWNER, Blocks.ENCHANTING_TABLE, Blocks.PISTON,
      Blocks.STICKY_PISTON, Blocks.HOPPER, Blocks.DROPPER, Blocks.DISPENSER,
      Blocks.BREWING_STAND, Blocks.OBSERVER
   );

   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", true);
   public final SliderSetting tracerAlpha = new SliderSetting(this, "Tracer Alpha", 230.0F, 1.0F, 255.0F, 1.0F);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Width", 0.035F, 0.005F, 0.12F, 0.005F);
   public final Tf chestColor = new Tf(this, "Chest", new Color(156, 91, 0).getRGB());
   public final Tf trappedChestColor = new Tf(this, "Trapped Chest", new Color(200, 91, 0).getRGB());
   public final Tf enderChestColor = new Tf(this, "Ender Chest", new Color(117, 0, 255).getRGB());
   public final Tf spawnerColor = new Tf(this, "Spawner", new Color(138, 126, 166).getRGB());
   public final Tf shulkerColor = new Tf(this, "Shulker Box", new Color(134, 0, 158).getRGB());
   public final Tf furnaceColor = new Tf(this, "Furnace", new Color(125, 125, 125).getRGB());
   public final Tf barrelColor = new Tf(this, "Barrel", new Color(255, 140, 140).getRGB());
   public final Tf enchantingColor = new Tf(this, "Enchanting Table", new Color(80, 80, 255).getRGB());
   public final Tf pistonColor = new Tf(this, "Piston", new Color(35, 226, 0).getRGB());
   public final MultiSetting additionalColorBlocks;

   private final Map<Block, Tf> additionalColors = new LinkedHashMap<>();
   private List<BlockPos> targetSnapshot = List.of();
   private long tickCount;
   private Object scannedWorld;

   public StorageESP() {
      INSTANCE = this;
      List<BooleanSetting> choices = new ArrayList<>();
      for (Block block : TARGETS) {
         if (!hasDefaultColor(block)) {
            choices.add(BooleanSetting.of(Registries.BLOCK.getId(block).getPath(), false));
         }
      }
      this.additionalColorBlocks = new MultiSetting(this, "Additional Colors", choices.toArray(BooleanSetting[]::new));
      for (Block block : TARGETS) {
         if (hasDefaultColor(block)) continue;
         String key = Registries.BLOCK.getId(block).getPath();
         Tf color = new Tf(this, key, Color.WHITE.getRGB());
         color.setVisible(() -> this.additionalColorBlocks.getValue(key));
         this.additionalColors.put(block, color);
      }
   }

   @Override
   protected void onEnable() {
      this.targetSnapshot = List.of();
      this.scannedWorld = null;
      this.refreshTargets();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.targetSnapshot = List.of();
      this.scannedWorld = null;
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (++this.tickCount % 10L == 0L) this.refreshTargets();
   }

   private void refreshTargets() {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.targetSnapshot = List.of();
         this.scannedWorld = null;
         return;
      }
      if (this.scannedWorld != EventItemUse.world) {
         this.targetSnapshot = List.of();
         this.scannedWorld = EventItemUse.world;
      }

      int radius = Math.max(2, EventItemUse.options.getViewDistance().getValue()) + 3;
      ChunkPos center = EventItemUse.player.getChunkPos();
      Set<BlockPos> found = new LinkedHashSet<>();
      for (BlockEntity entity : EventItemUse.world.getBlockEntities()) {
         BlockPos pos = entity.getPos();
         if (Math.abs((pos.getX() >> 4) - center.x) > radius || Math.abs((pos.getZ() >> 4) - center.z) > radius) continue;
         Block block = entity.getCachedState().getBlock();
         if (TARGETS.contains(block) && this.configuredColor(block) != null) {
            found.add(pos.toImmutable());
         }
      }
      this.targetSnapshot = List.copyOf(found);
   }

   public List<BlockPos> getTargetSnapshot() {
      return this.targetSnapshot;
   }

   public void clearPositions() {
      this.targetSnapshot = List.of();
      this.scannedWorld = null;
   }

   public Color configuredColor(Block block) {
      if (block == Blocks.CHEST) return new Color(this.chestColor.getValue(), true);
      if (block == Blocks.TRAPPED_CHEST) return new Color(this.trappedChestColor.getValue(), true);
      if (block == Blocks.ENDER_CHEST) return new Color(this.enderChestColor.getValue(), true);
      if (block == Blocks.SPAWNER) return new Color(this.spawnerColor.getValue(), true);
      if (isShulker(block)) return new Color(this.shulkerColor.getValue(), true);
      if (block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER) {
         return new Color(this.furnaceColor.getValue(), true);
      }
      if (block == Blocks.BARREL) return new Color(this.barrelColor.getValue(), true);
      if (block == Blocks.ENCHANTING_TABLE) return new Color(this.enchantingColor.getValue(), true);
      if (block == Blocks.PISTON || block == Blocks.STICKY_PISTON) return new Color(this.pistonColor.getValue(), true);
      Tf color = this.additionalColors.get(block);
      if (color == null || !this.additionalColorBlocks.getValue(Registries.BLOCK.getId(block).getPath())) return null;
      return new Color(color.getValue(), true);
   }

   private static boolean isShulker(Block block) {
      return block == Blocks.SHULKER_BOX || block == Blocks.WHITE_SHULKER_BOX || block == Blocks.ORANGE_SHULKER_BOX
         || block == Blocks.MAGENTA_SHULKER_BOX || block == Blocks.LIGHT_BLUE_SHULKER_BOX || block == Blocks.YELLOW_SHULKER_BOX
         || block == Blocks.LIME_SHULKER_BOX || block == Blocks.PINK_SHULKER_BOX || block == Blocks.GRAY_SHULKER_BOX
         || block == Blocks.LIGHT_GRAY_SHULKER_BOX || block == Blocks.CYAN_SHULKER_BOX || block == Blocks.PURPLE_SHULKER_BOX
         || block == Blocks.BLUE_SHULKER_BOX || block == Blocks.BROWN_SHULKER_BOX || block == Blocks.GREEN_SHULKER_BOX
         || block == Blocks.RED_SHULKER_BOX || block == Blocks.BLACK_SHULKER_BOX;
   }

   private static boolean hasDefaultColor(Block block) {
      return block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST || block == Blocks.ENDER_CHEST
         || block == Blocks.SPAWNER || isShulker(block) || block == Blocks.FURNACE
         || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER || block == Blocks.BARREL
         || block == Blocks.ENCHANTING_TABLE || block == Blocks.PISTON || block == Blocks.STICKY_PISTON;
   }
}
