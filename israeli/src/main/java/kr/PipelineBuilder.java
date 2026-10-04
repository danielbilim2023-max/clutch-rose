/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.BlendFunction
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Snippet
 *  com.mojang.blaze3d.platform.DepthTestFunction
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_10789
 *  net.minecraft.class_2960
 */
package kr;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.mixin.RenderPipelineBuilderAccessor;
import kr.LineSmoothPipeline;
import net.minecraft.class_10789;
import net.minecraft.class_2960;

public class PipelineBuilder {
    public RenderPipeline.Builder jtg = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]);
    public boolean ibc;

    public PipelineBuilder(RenderPipeline.Snippet ... var1) {
        for (RenderPipeline.Snippet var5 : var1) {
            ((RenderPipelineBuilderAccessor)this.jtg).invokeWithSnippet(var5);
        }
    }

    public PipelineBuilder fyx() {
        this.ibc = true;
        return this;
    }

    public PipelineBuilder gam(class_2960 var1) {
        this.jtg.withLocation(var1);
        return this;
    }

    public PipelineBuilder oli(VertexFormat var1, VertexFormat.class_5596 var2) {
        this.jtg.withVertexFormat(var1, var2);
        return this;
    }

    public PipelineBuilder thj(class_2960 var1) {
        this.jtg.withVertexShader(var1);
        return this;
    }

    public PipelineBuilder ptz(class_2960 var1) {
        this.jtg.withFragmentShader(var1);
        return this;
    }

    public PipelineBuilder inz(String var1) {
        this.jtg.withSampler(var1);
        return this;
    }

    public PipelineBuilder pp(String var1, class_10789 var2) {
        this.jtg.withUniform(var1, var2);
        return this;
    }

    public PipelineBuilder miv(DepthTestFunction var1) {
        this.jtg.withDepthTestFunction(var1);
        return this;
    }

    public PipelineBuilder sc(boolean var1) {
        this.jtg.withDepthWrite(var1);
        return this;
    }

    public PipelineBuilder ybeh(BlendFunction var1) {
        this.jtg.withBlend(var1);
        return this;
    }

    public PipelineBuilder ok(boolean var1) {
        this.jtg.withCull(var1);
        return this;
    }

    public RenderPipeline wtq() {
        RenderPipeline var1 = this.jtg.build();
        ((LineSmoothPipeline)var1).obu(this.ibc);
        return var1;
    }
}

