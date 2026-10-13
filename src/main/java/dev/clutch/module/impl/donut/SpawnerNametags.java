package dev.clutch.module.impl.donut;

import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gui.DrawContext;
import org.joml.Vector4d;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Zq;
import dev.clutch.utils.render.vs;

@ModuleAnnotation(name = "Spawner Nametags", category = Category.PLAYER, desc = "Displays tags above found spawners")
@Environment(EnvType.CLIENT)
public class SpawnerNametags extends Module {
   private static final float FONT_SIZE = 6.0F;
   private static final float TAG_HEIGHT = 15.0F;
   private static final double MAX_DISTANCE_SQUARED = 4096.0;

   @EventTarget(priority = 500)
   public void onRender(EventReceivePacket event) {
      if (EventItemUse.world == null || EventItemUse.player == null || EventItemUse.gameRenderer == null) return;
      DrawContext context = event.getDrawContext();
      Set<BlockPos> positions = SpawnerFinder.getFoundSpawners();
      int framebufferHeight = EventItemUse.getWindow().getFramebufferHeight();
      double scale = EventItemUse.getWindow().getScaleFactor();
      Vec3d playerPos = EventItemUse.player.getEntityPos();

      for (BlockPos pos : positions) {
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
         if (!EventItemUse.world.getBlockState(pos).isOf(Blocks.SPAWNER)) continue;
         Vec3d target = new Vec3d(pos.getX() + 0.5, pos.getY() + 1.25, pos.getZ() + 0.5);
         if (playerPos.squaredDistanceTo(target) > MAX_DISTANCE_SQUARED || !Zq.isInFrontOfCamera(target)) continue;
         Vec3d projected = Zq.worldSpaceToScreenSpace(target);
         if (projected.z < 0.0 || projected.z > 1.0) continue;
         float x = (float)(projected.x / scale);
         float y = (float)((framebufferHeight - projected.y) / scale);
         this.renderTag(context, x, y);
      }
   }

   private void renderTag(DrawContext context, float centerX, float topY) {
      String label = "Spawner";
      float textWidth = Hu.sf_regular.getWidth(label, FONT_SIZE);
      float width = textWidth + 8.0F;
      float left = centerX - width * 0.5F;
      float top = topY - 3.0F;
      int background = Up.replAlpha(Up.background(), InterFace.getInstance().alphaHUD.getValue() * 0.5F);
      vs.ws.blur(left, top, width, TAG_HEIGHT, 1.0F, 4.0F, background);
      Client.get().render2D().flushAll();
      float textY = top + TAG_HEIGHT * 0.5F - Hu.sf_regular.getHeight(FONT_SIZE) * 0.5F - 0.1F;
      Hu.sf_regular.draw(label, left + 4.0F, textY, FONT_SIZE, Up.WHITE);
   }
}
