package dev.clutch.module.impl.render.esp;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

// Per-block visual config. Currently a single shared instance fed by the
// module settings (shape, colors, tracer toggle).
@Environment(EnvType.CLIENT)
public class ESPBlockData {
   public String shapeMode;
   public int lineRgb;
   public int sideRgb;
   public boolean tracer;
   public int tracerRgb;

   public ESPBlockData(String shapeMode, int lineRgb, int sideRgb, boolean tracer, int tracerRgb) {
      this.shapeMode = shapeMode;
      this.lineRgb = lineRgb;
      this.sideRgb = sideRgb;
      this.tracer = tracer;
      this.tracerRgb = tracerRgb;
   }
}
