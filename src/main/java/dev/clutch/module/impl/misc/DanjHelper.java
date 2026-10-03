package dev.clutch.module.impl.misc;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Oq;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

@ModuleAnnotation(
   name = "DanjHelper",
   desc = "Dungeon barrel tracking: open timers and gradient ESP",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class DanjHelper extends Module {
   private final Set<BlockPos> f953;
   private static RenderPipeline boxPipelineCache;
   private static RenderPipeline BOX_PIPELINE() {
      if (boxPipelineCache == null) {
         boxPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "danj_helper_esp"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return boxPipelineCache;
   }
   private final Map<BlockPos, DanjHelper.fm> f951 = new ConcurrentHashMap<>();
   private static final int COLOR_YELLOW = Up.getColor(255, 220, 50, 180);
   private final Set<BlockPos> f952 = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private static final int COLOR_GREEN = Up.getColor(60, 255, 60, 180);
   private static final int COLOR_UNKNOWN = Up.getColor(180, 180, 180, 120);
   private static final Pattern TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{2})(?::(\\d{2}))?");
   private static final int COLOR_RED = Up.getColor(255, 60, 60, 180);
   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache =  RenderLayer.of(
      "danj_helper_esp", RenderSetup.builder(BOX_PIPELINE()).expectedBufferSize(4096).build()
   );
      }
      return boxLayerCache;
   }
   private static final Pattern SECONDS_PATTERN = Pattern.compile("(\\d+)\\s*(s|s|sec|sec)");
   private final BufferAllocator f954;

   @EventTarget(
      priority = -500
   )
   public void onRender3D(EventTrace event) {
      if (EventItemUse.player != null) {

         if (EventItemUse.world != null) {
            if (!this.m1224()) {
               return;
            }

            Matrix4f v2 = event.getMatrixStack().peek().getPositionMatrix();
            Vec3d v3 = EventItemUse.gameRenderer.getCamera().getCameraPos();
            Immediate v4 = VertexConsumerProvider.immediate(this.f954);
            VertexConsumer v5 = v4.getBuffer(BOX_LAYER());
            ChunkPos v6 = EventItemUse.player.getChunkPos();
            int v7 = (Integer)EventItemUse.options.getViewDistance().getValue();

            for (int v8 = v6.x - v7; v8 <= v6.x + v7; v8++) {
               for (int v9 = v6.z - v7; v9 <= v6.z + v7; v9++) {
                  WorldChunk v10 = EventItemUse.world.getChunk(v8, v9);
                  if (v10 != null) {
                     for (BlockEntity v12 : v10.getBlockEntities().values()) {
                        if (v12 instanceof BarrelBlockEntity) {
                           BlockPos v13 = v12.getPos();

                           if (this.m1225(v13)) {
                              if (!this.f951.containsKey(v13)) {
                                 this.f951.put(v13, new DanjHelper.fm(v13));
                              }

                              DanjHelper.fm v14 = this.f951.get(v13);
                              int v15 = this.m1229(v14);
                              float v16 = (float)((double)v13.getX() - v3.x);
                              float v17 = (float)((double)v13.getY() - v3.y);
                              float v18 = (float)((double)v13.getZ() - v3.z);
                              int v19 = Up.replAlpha(v15, 0.8F);
                              int v20 = Up.replAlpha(v15, 0.0F);
                              this.m1230(v5, v2, v16, v17, v18, v16 + 1.0F, v17 + 1.0F, v18 + 1.0F, v19, v20);
                           }
                        }
                     }
                  }
               }
            }

            v4.draw();
            return;
         }
      }
   }

   @Override
   public void onDisable() {
      this.m1231();
      super.onDisable();
   }

   public DanjHelper() {
      this.f953 = Collections.newSetFromMap(new ConcurrentHashMap<>());
      this.f954 = new BufferAllocator(262144);
   }

   private void m1226() {
      Box v1 = EventItemUse.player.getBoundingBox().expand(32.0);

      for (Entity v4 : EventItemUse.world.getOtherEntities(EventItemUse.player, v1)) {
         if (v4 instanceof ArmorStandEntity) {
            ArmorStandEntity v5 = (ArmorStandEntity)v4;
            if (v5.hasCustomName() && v5.getCustomName() != null) {
               String v6 = v5.getCustomName().getString();
               String v7 = Up.removeFormatting(v6);
               if (v7 != null) {
                  long v8 = this.m1227(v7);
                  if (v8 >= 0L) {
                     BlockPos v10 = v5.getBlockPos().down();
                     this.f951.computeIfAbsent(v10, DanjHelper.fm::new).updateFromHologram(v8);
                  }
               }
            }
         }
      }
   }

   private void m1228() {
      for (Entry v2 : this.f951.entrySet()) {
         BlockPos v3 = (BlockPos)v2.getKey();
         DanjHelper.fm v4 = (DanjHelper.fm)v2.getValue();
         if (v4.hasTimer()) {
            float v5 = v4.getRemainingSeconds();
            if (v5 <= 30.0F && v5 > 0.0F) {
               if (!this.f952.contains(v3)) {
                  ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;
                  int v7 = v3.getZ();
                  int v8 = v3.getX();
                  StringBuilder temp1 = new StringBuilder();
                  result.sendChatMessage(temp1.append(".gps set ").append(v8).append(" ").append(v7).toString());
                  this.f952.add(v3);
               }

               if (!this.f953.contains(v3)) {
                  int v17 = (int)v5;
                  int v19 = v3.getX();
                  int v9 = v3.getZ();
                  int v10 = v3.getY();
                  int v11 = v19;
                  int v12 = v17;
                  StringBuilder v18 = new StringBuilder()
                     .append("Barrel opens in ")
                     .append(v12)
                     .append(" sec! [");

                  String v6 = v18.append(v11).append(", ").append(v10).append(", ").append(v9).append("]").toString();
                  ChatUtil.addChatMessage("§b[DanjHelper] " + v6);
                  Oq.send(v6, Oq.Qq.WARNING);
                  this.f953.add(v3);
               }
            }
         }
      }
   }

   private boolean m1225(BlockPos pos) {
      if (EventItemUse.player == null) {
         return false;
      } else {
         double v2 = (double)pos.getX();

         double v4 = (double)pos.getY();
         double v6 = (double)pos.getZ();
         boolean v13;
         if (Math.abs(Math.abs(v2) - 2000.0) <= 150.0 && Math.abs(Math.abs(v6) - 2000.0) <= 150.0) {
            v13 = true;
            
         } else {
            v13 = false;
         }

         boolean v8 = v13;
         boolean v9 = Math.abs(v4 - EventItemUse.player.getY()) <= 30.0;
         return v8 && v9;
      }
   }

   @EventTarget
   public void onTick(EventRenderModel event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (!this.m1224()) {
            
         } else {
            this.m1226();
            this.m1228();
         }
      }
   }

   private int m1229(DanjHelper.fm data) {
      if (!data.hasTimer()) {
         return COLOR_UNKNOWN;
      } else {
         float result = data.getRemainingSeconds();

         float v2 = result;
         if (v2 <= 0.0F) {
            float v9 = (float)(Math.sin((double)System.currentTimeMillis() / 200.0) * 0.3 + 0.7);
            int v4 = (int)(255.0F * v9);
            int temp2 = (int)(128.0F * v9);

            int temp3 = 220;

            return Up.getColor(0, v4, temp2, temp3);
         } else if (v2 > 120.0F) {
            return COLOR_RED;
         } else if (v2 > 20.0F) {
            float v8 = 1.0F - (v2 - 20.0F) / 100.0F;
            return Up.interpolateColor(COLOR_RED, COLOR_YELLOW, v8);
         } else {
            float v3 = 1.0F - v2 / 20.0F;
            return Up.interpolateColor(COLOR_YELLOW, COLOR_GREEN, v3);
         }
      }
   }

   private void m1230(VertexConsumer b, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, int cB, int cT) {
      b.vertex(m, x1, y1, z1).color(cB);
      b.vertex(m, x2, y1, z1).color(cB);
      b.vertex(m, x2, y1, z2).color(cB);

      b.vertex(m, x1, y1, z2).color(cB);
      b.vertex(m, x1, y2, z1).color(cT);
      b.vertex(m, x1, y2, z2).color(cT);
      b.vertex(m, x2, y2, z2).color(cT);
      b.vertex(m, x2, y2, z1).color(cT);
      b.vertex(m, x1, y1, z1).color(cB);
      b.vertex(m, x1, y2, z1).color(cT);
      b.vertex(m, x2, y2, z1).color(cT);
      b.vertex(m, x2, y1, z1).color(cB);
      b.vertex(m, x1, y1, z2).color(cB);
      b.vertex(m, x2, y1, z2).color(cB);
      b.vertex(m, x2, y2, z2).color(cT);
      b.vertex(m, x1, y2, z2).color(cT);
      b.vertex(m, x1, y1, z1).color(cB);
      b.vertex(m, x1, y1, z2).color(cB);
      b.vertex(m, x1, y2, z2).color(cT);
      b.vertex(m, x1, y2, z1).color(cT);
      b.vertex(m, x2, y1, z1).color(cB);
      b.vertex(m, x2, y2, z1).color(cT);
      b.vertex(m, x2, y2, z2).color(cT);
      b.vertex(m, x2, y1, z2).color(cB);
   }

   private boolean m1224() {
      if (EventItemUse.player == null) {
         return false;
      } else {
         double v1 = EventItemUse.player.getX();
         double v3 = EventItemUse.player.getZ();
         boolean result;
         if (Math.abs(Math.abs(v1) - 2000.0) <= 150.0 && Math.abs(Math.abs(v3) - 2000.0) <= 150.0) {
            result = true;
            
         } else {
            result = false;
         }

         return result;
      }
   }

   private long m1227(String text) {
      Matcher v2 = TIME_PATTERN.matcher(text);
      if (v2.find()) {

         if (v2.group(3) != null) {
            int v11 = Integer.parseInt(v2.group(1));

            int v13 = Integer.parseInt(v2.group(2));
            int v14 = Integer.parseInt(v2.group(3));
            return (long)v11 * (-5624114452571252731L + 5624114452571256331L) + (long)v13 * (5478348055371226065L + -5478348055371226005L) + (long)v14;
         } else {
            int v10 = Integer.parseInt(v2.group(1));
            int v12 = Integer.parseInt(v2.group(2));
            return (long)v10 * (7166640676863138222L + -7166640676863138162L) + (long)v12;
         }
      } else {
         Matcher v3 = SECONDS_PATTERN.matcher(text);
         if (v3.find()) {
            return Long.parseLong(v3.group(1));
         } else {
            String v4 = text.replaceAll("[^0-9:]", "").trim();
            if (!v4.isEmpty()) {

               if (v4.matches("\\d+")) {
                  long v5 = Long.parseLong(v4);
                  if (v5 > 0L && v5 < 4592092146544430167L + -4592092146544394167L) {
                     return v5;
                  }
               }
            }

            return -5697456532267250498L + 5697456532267250497L;
         }
      }
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      this.m1231();
   }

   private void m1231() {
      this.f951.clear();

      this.f952.clear();
      this.f953.clear();
      
   }

   @Environment(EnvType.CLIENT)
   private static class fm {
      final BlockPos pos;
      long readyAtMs = -8840816442520516787L + 8840816442520516786L;

      fm(BlockPos pos) {
         this.pos = pos;
      }

      boolean hasTimer() {

         return this.readyAtMs > 0L;
      }

      void updateFromHologram(long remainingSeconds) {
         long temp1 = System.currentTimeMillis() + remainingSeconds * (6260795015245929251L + -6260795015245928251L);

         this.readyAtMs = temp1;
      }

      float getRemainingSeconds() {

         if (this.readyAtMs <= 0L) {
            return -1.0F;
         } else {
            float result = (float)(this.readyAtMs - System.currentTimeMillis()) / 1000.0F;

            float v1 = result;
            return Math.max(0.0F, v1);
         }
      }

      
   }
}
