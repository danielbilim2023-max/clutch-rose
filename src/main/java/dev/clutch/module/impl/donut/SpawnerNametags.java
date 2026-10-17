package dev.clutch.module.impl.donut;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Zq;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.Hu;

@ModuleAnnotation(name = "Spawner Nametags", category = Category.PLAYER, desc = "Displays spawner mob tags above found spawners")
@Environment(EnvType.CLIENT)
public class SpawnerNametags extends Module {
   private static final float FONT_SIZE = 6.0F;
   private static final float TAG_HEIGHT = 15.0F;
   private static final Random RND = Random.create();

   public final SliderSetting size = new SliderSetting(this, "Size", 1.0F, 0.5F, 2.0F, 0.1F);

   /** Spawners tracked by this module independently of Spawner Finder. */
   private final Set<BlockPos> spawners = ConcurrentHashMap.newKeySet();
   private final Map<Long, Set<BlockPos>> chunkSpawners = new HashMap<>();
   private Object scannedWorld;

   @Override
   protected void onEnable() {
      this.scannedWorld = EventItemUse.world;
      this.scanNearbyLoadedChunks();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.spawners.clear();
      this.chunkSpawners.clear();
      this.scannedWorld = null;
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.spawners.clear();
         this.chunkSpawners.clear();
         this.scannedWorld = null;
         return;
      }
      if (this.scannedWorld != EventItemUse.world) {
         this.spawners.clear();
         this.chunkSpawners.clear();
         this.scannedWorld = EventItemUse.world;
         this.scanNearbyLoadedChunks();
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      this.scanChunk(event.getChunk());
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      Set<BlockPos> positions = this.chunkSpawners.remove(event.getPos().toLong());
      if (positions != null) {
         this.spawners.removeAll(positions);
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos == null || event.getNewState() == null) return;
      if (event.getNewState().isOf(Blocks.SPAWNER)) {
         this.addSpawner(pos);
      } else if (event.getOldState() != null && event.getOldState().isOf(Blocks.SPAWNER)) {
         this.removeSpawner(pos);
      }
   }

   private void scanNearbyLoadedChunks() {
      if (EventItemUse.world == null || EventItemUse.player == null || EventItemUse.options == null) return;
      int radius = Math.max(2, EventItemUse.options.getViewDistance().getValue()) + 3;
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int x = center.x - radius; x <= center.x + radius; x++) {
         for (int z = center.z - radius; z <= center.z + radius; z++) {
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(x, z)) continue;
            WorldChunk chunk = EventItemUse.world.getChunkManager().getChunk(x, z, ChunkStatus.FULL, false);
            if (chunk == null) continue;
            this.scanChunk(chunk);
         }
      }
   }

   private void scanChunk(WorldChunk chunk) {
      if (chunk == null) return;
      long key = chunk.getPos().toLong();
      HashSet<BlockPos> found = new HashSet<>();
      for (Map.Entry<BlockPos, ?> entry : chunk.getBlockEntities().entrySet()) {
         if (entry.getValue() instanceof BlockEntity be && be.getCachedState().isOf(Blocks.SPAWNER)) {
            found.add(entry.getKey().toImmutable());
         }
      }
      Set<BlockPos> previous = this.chunkSpawners.put(key, found);
      if (previous != null) {
         for (BlockPos oldPos : previous) {
            if (!found.contains(oldPos)) {
               this.spawners.remove(oldPos);
            }
         }
      }
      for (BlockPos pos : found) {
         this.addSpawner(pos);
      }
   }

   private void addSpawner(BlockPos pos) {
      BlockPos immutable = pos.toImmutable();
      if (!this.spawners.add(immutable)) return;
      this.chunkSpawners.computeIfAbsent(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4), key -> new HashSet<>()).add(immutable);
   }

   private void removeSpawner(BlockPos pos) {
      BlockPos immutable = pos.toImmutable();
      this.spawners.remove(immutable);
      Set<BlockPos> positions = this.chunkSpawners.get(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4));
      if (positions != null) {
         positions.remove(immutable);
      }
   }

   @EventTarget(priority = 500)
   public void onRender(EventReceivePacket event) {
      if (EventItemUse.world == null || EventItemUse.player == null || EventItemUse.gameRenderer == null) return;
      if (this.spawners.isEmpty()) return;
      int framebufferHeight = EventItemUse.getWindow().getFramebufferHeight();
      double scale = EventItemUse.getWindow().getScaleFactor();
      for (BlockPos pos : new ArrayList<>(this.spawners)) {
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
         if (!EventItemUse.world.getBlockState(pos).isOf(Blocks.SPAWNER)) continue;
         Vec3d target = new Vec3d((double) pos.getX() + 0.5, (double) pos.getY() + 1.25, (double) pos.getZ() + 0.5);
         if (!Zq.isInFrontOfCamera(target)) continue;
         Vec3d projected = Zq.worldSpaceToScreenSpace(target);
         if (projected.z < 0.0 || projected.z > 1.0) continue;
         float x = (float) (projected.x / scale);
         float y = (float) ((double) framebufferHeight - projected.y) / (float) scale;
         this.renderTag(this.labelFor(pos), x, y);
      }
   }

   private void renderTag(String label, float centerX, float topY) {
      float factor = Math.max(0.1F, this.size.getValue());
      float fontSize = FONT_SIZE * factor;
      float tagHeight = TAG_HEIGHT * factor;
      float textWidth = Hu.sf_regular.getWidth(label, fontSize);
      float width = textWidth + 8.0F * factor;
      float left = centerX - width * 0.5F;
      float top = topY - 3.0F * factor;
      int background = Up.replAlpha(Up.background(), InterFace.getInstance().alphaHUD.getValue() * 0.5F);
      vs.ws.blur(left, top, width, tagHeight, 1.0F, 4.0F * factor, background);
      Client.get().render2D().flushAll();
      float textY = top + tagHeight / 2.0F - Hu.sf_regular.getHeight(fontSize) * 0.5F - 0.1F;
      Hu.sf_regular.draw(label, left + 4.0F * factor, textY, fontSize, Up.WHITE);
   }

   private String labelFor(BlockPos pos) {
      String mob = this.spawnerMobName(pos);
      return mob == null || mob.isEmpty() ? "Spawner" : mob + " Spawner";
   }

   private String spawnerMobName(BlockPos pos) {
      try {
         if (EventItemUse.world == null) return null;
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) return null;
         BlockEntity be = EventItemUse.world.getBlockEntity(pos);
         if (!(be instanceof MobSpawnerBlockEntity spawner)) return null;
         var entry = spawner.getLogic().getSpawnEntry(EventItemUse.world, RND, pos);
         if (entry == null) return null;
         String id = entry.getNbt().getString("id").orElse("");
         if (id == null || id.isEmpty()) return null;
         var type = Registries.ENTITY_TYPE.get(Identifier.tryParse(id));
         if (type == null) return null;
         return type.getName().getString();
      } catch (Throwable ignored) {
         return null;
      }
   }
}
