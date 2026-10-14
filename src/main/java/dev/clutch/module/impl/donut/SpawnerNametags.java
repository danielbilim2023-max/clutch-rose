package dev.clutch.module.impl.donut;

import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Zq;

@ModuleAnnotation(
   name = "Spawner Nametags",
   category = Category.PLAYER,
   desc = "Labels spawners with mob type and distance"
)
@Environment(EnvType.CLIENT)
public class SpawnerNametags extends Module {
   public final SliderSetting maxDistance = new SliderSetting(this, "Max Distance", 64.0F, 8.0F, 128.0F, 4.0F);
   public final BooleanSetting showDistance = new BooleanSetting(this, "Show Distance", true);
   private static final net.minecraft.util.math.random.Random RND = net.minecraft.util.math.random.Random.create();

   @EventTarget
   public void onHud(EventReceivePacket event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.textRenderer == null) return;
      SpawnerFinder finder = SpawnerFinder.getInstance();
      if (finder == null || !finder.isEnabled() || finder.getSpawners().isEmpty()) return;
      DrawContext ctx = event.getDrawContext();
      if (ctx == null) return;
      Vec3d camPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      double scale = EventItemUse.getWindow().getScaleFactor();
      float maxDist = this.maxDistance.getValue();
      for (BlockPos pos : new ArrayList<>(finder.getSpawners())) {
         if (pos == null) continue;
         Vec3d center = new Vec3d((double) pos.getX() + 0.5D, (double) pos.getY() + 1.4D, (double) pos.getZ() + 0.5D);
         double dist = Math.sqrt(center.squaredDistanceTo(camPos));
         if (dist > maxDist) continue;
         Vec3d screen = Zq.worldSpaceToScreenSpace(center);
         if (screen.z <= 0.0D || screen.z >= 1.0D) continue;
         float sx = (float) (screen.x / scale);
         float sy = (float) (EventItemUse.getWindow().getScaledHeight() - screen.y / scale);
         if (Float.isNaN(sx) || Float.isNaN(sy)) continue;
         String label = this.spawnerMobName(pos);
         if (this.showDistance.getValue()) {
            label = label + " [" + (int) dist + "m]";
         }
         int w = EventItemUse.textRenderer.getWidth(label);
         try {
            ctx.drawTextWithShadow(EventItemUse.textRenderer, label, (int) (sx - w / 2), (int) sy, 0xFFFFFFFF);
         } catch (Throwable ignored) {
         }
      }
   }

   private String spawnerMobName(BlockPos pos) {
      try {
         if (EventItemUse.world == null) return "Spawner";
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) return "Spawner";
         BlockEntity be = EventItemUse.world.getBlockEntity(pos);
         if (!(be instanceof MobSpawnerBlockEntity spawner)) return "Spawner";
         var entry = spawner.getLogic().getSpawnEntry(EventItemUse.world, RND, pos);
         if (entry == null) return "Spawner";
         String id = entry.getNbt().getString("id").orElse("");
         if (id == null || id.isEmpty()) return "Spawner";
         var type = Registries.ENTITY_TYPE.get(Identifier.tryParse(id));
         if (type == null) return "Spawner";
         return type.getName().getString();
      } catch (Throwable ignored) {
         return "Spawner";
      }
   }
}
