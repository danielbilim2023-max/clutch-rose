/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_243
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.system.MemoryUtil
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.RenderState;
import net.minecraft.class_243;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class VertexBuilder {
    public VertexFormat pbv;
    public int rpqv;
    public double htv = 1.0;
    public ByteBuffer wc = null;
    public long vte;
    public long zkv;
    public ByteBuffer pbx = null;
    public long hwf;
    public int noh;
    public int jfp;
    public boolean us;
    public double onm;
    public double hlj;
    private static long lastZagWarn;

    public VertexBuilder(RenderPipeline var1) {
        this(var1.getVertexFormat(), var1.getVertexFormatMode());
    }

    public VertexBuilder(VertexFormat var1, VertexFormat.class_5596 var2) {
        this.pbv = var1;
        this.rpqv = var1.getVertexSize();
    }

    public VertexBuilder(VertexFormat var1, VertexFormat.class_5596 var2, int var3, int var4) {
        this(var1, var2);
        this.hpa(var3, var4);
    }

    public void zag() {
        long var0;
        if (this.us && (var0 = System.currentTimeMillis()) - lastZagWarn > 5000L) {
            lastZagWarn = var0;
            new Exception("[Krypton] VertexBuilder double-begin, discarding partial batch").printStackTrace();
        }
        if (!this.us) {
            this.zkv = this.vte;
            this.noh = 0;
            this.jfp = 0;
            this.us = true;
            if (RenderState.nnb) {
                class_243 var1 = KryptonClient.lr.field_1773.method_19418().method_71156();
                this.onm = var1.field_1352;
                this.hlj = var1.field_1350;
            } else {
                this.onm = 0.0;
                this.hlj = 0.0;
            }
        }
    }

    public VertexBuilder gqf(double var1, double var3, double var5) {
        long var7 = this.zkv;
        MemoryUtil.memPutFloat((long)var7, (float)((float)(var1 - this.onm)));
        MemoryUtil.memPutFloat((long)(var7 + 4L), (float)((float)var3));
        MemoryUtil.memPutFloat((long)(var7 + 8L), (float)((float)(var5 - this.hlj)));
        this.zkv += 12L;
        return this;
    }

    public VertexBuilder dky(double var1, double var3) {
        long var5 = this.zkv;
        MemoryUtil.memPutFloat((long)var5, (float)((float)var1));
        MemoryUtil.memPutFloat((long)(var5 + 4L), (float)((float)var3));
        this.zkv += 8L;
        return this;
    }

    public VertexBuilder cmk(float var1, float var2) {
        long var3 = this.zkv;
        MemoryUtil.memPutFloat((long)var3, (float)var1);
        MemoryUtil.memPutFloat((long)(var3 + 4L), (float)var2);
        this.zkv += 8L;
        return this;
    }

    public VertexBuilder arf(KryptonColor var1) {
        long var2 = this.zkv;
        MemoryUtil.memPutByte((long)var2, (byte)((byte)var1.kfl));
        MemoryUtil.memPutByte((long)(var2 + 1L), (byte)((byte)var1.smq));
        MemoryUtil.memPutByte((long)(var2 + 2L), (byte)((byte)var1.gx));
        MemoryUtil.memPutByte((long)(var2 + 3L), (byte)((byte)((float)var1.qg * (float)this.htv)));
        this.zkv += 4L;
        return this;
    }

    public int zea() {
        return this.noh++;
    }

    public void rlw(int var1, int var2) {
        long var3 = this.hwf + (long)this.jfp * 4L;
        MemoryUtil.memPutInt((long)var3, (int)var1);
        MemoryUtil.memPutInt((long)(var3 + 4L), (int)var2);
        this.jfp += 2;
    }

    public void uhx(int var1, int var2, int var3, int var4) {
        long var5 = this.hwf + (long)this.jfp * 4L;
        MemoryUtil.memPutInt((long)var5, (int)var1);
        MemoryUtil.memPutInt((long)(var5 + 4L), (int)var2);
        MemoryUtil.memPutInt((long)(var5 + 8L), (int)var3);
        MemoryUtil.memPutInt((long)(var5 + 12L), (int)var3);
        MemoryUtil.memPutInt((long)(var5 + 16L), (int)var4);
        MemoryUtil.memPutInt((long)(var5 + 20L), (int)var1);
        this.jfp += 6;
    }

    public void jj(int var1, int var2, int var3) {
        long var4 = this.hwf + (long)this.jfp * 4L;
        MemoryUtil.memPutInt((long)var4, (int)var1);
        MemoryUtil.memPutInt((long)(var4 + 4L), (int)var2);
        MemoryUtil.memPutInt((long)(var4 + 8L), (int)var3);
        this.jfp += 3;
    }

    public void asd() {
        this.fyg(4, 6);
    }

    public void hks() {
        this.fyg(3, 3);
    }

    public void nc() {
        this.fyg(2, 2);
    }

    public void fyg(int var1, int var2) {
        if (this.wc != null && this.pbx != null) {
            if ((this.noh + var1) * this.rpqv >= this.wc.capacity()) {
                int var3 = this.bnb();
                int var4 = Math.max(this.wc.capacity() * 2, this.wc.capacity() + var1 * this.rpqv);
                ByteBuffer var5 = BufferUtils.createByteBuffer((int)var4);
                MemoryUtil.memCopy((long)MemoryUtil.memAddress0((Buffer)this.wc), (long)MemoryUtil.memAddress0((Buffer)var5), (long)var3);
                this.wc = var5;
                this.vte = MemoryUtil.memAddress0((Buffer)this.wc);
                this.zkv = this.vte + (long)var3;
            }
            if ((this.jfp + var2) * 4 >= this.pbx.capacity()) {
                int var6 = Math.max(this.pbx.capacity() * 2, this.pbx.capacity() + var2 * 4);
                ByteBuffer var7 = BufferUtils.createByteBuffer((int)var6);
                MemoryUtil.memCopy((long)MemoryUtil.memAddress0((Buffer)this.pbx), (long)MemoryUtil.memAddress0((Buffer)var7), (long)((long)this.jfp * 4L));
                this.pbx = var7;
                this.hwf = MemoryUtil.memAddress0((Buffer)this.pbx);
            }
        } else {
            this.hpa(1024, 2048);
        }
    }

    public void hpa(int var1, int var2) {
        this.wc = BufferUtils.createByteBuffer((int)(this.rpqv * var1));
        this.zkv = this.vte = MemoryUtil.memAddress0((Buffer)this.wc);
        this.pbx = BufferUtils.createByteBuffer((int)(var2 * 4));
        this.hwf = MemoryUtil.memAddress0((Buffer)this.pbx);
    }

    public void zfy() {
        if (!this.us) {
            return;
        }
        this.us = false;
    }

    public boolean qsw() {
        return this.us;
    }

    public GpuBuffer oxq() {
        this.wc.limit(this.bnb());
        return this.pbv.uploadImmediateVertexBuffer(this.wc);
    }

    public GpuBuffer voj() {
        this.pbx.limit(this.jfp * 4);
        return this.pbv.uploadImmediateIndexBuffer(this.pbx);
    }

    public int nni() {
        return this.jfp;
    }

    public int bnb() {
        return (int)(this.zkv - this.vte);
    }
}

