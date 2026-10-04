/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  org.joml.Vector3d
 */
package kr;

import kr.KryptonClient;
import net.minecraft.class_243;
import org.joml.Vector3d;

public class MathUtil {
    public static double mte(double var0, double var2) {
        return var2 * (double)Math.round(var0 / var2);
    }

    public static double vep(float var0, double var1, double var3) {
        int var5 = (int)Math.ceil(Math.abs(var3 - var1) * (double)var0);
        return var1 < var3 ? Math.min(var1 + (double)var5, var3) : Math.max(var1 - (double)var5, var3);
    }

    public static double bfd(double var0, double var2, double var4) {
        return var2 + (var4 - var2) * var0;
    }

    public static double uaq(double var0, double var2, double var4) {
        double var6 = MathUtil.vwr(var0, 0.0, 1.0);
        var6 = var6 * var6 * (3.0 - 2.0 * var6);
        return var2 + (var4 - var2) * var6;
    }

    public static double wvk(double var0, double var2, double var4, double var6) {
        return MathUtil.bfd(1.0f - (float)Math.pow(var4, var6), var0, var2);
    }

    public static double vwr(double var0, double var2, double var4) {
        return Math.max(var2, Math.min(var0, var4));
    }

    public static int ofv(int var0, int var1, int var2) {
        return Math.max(var1, Math.min(var0, var2));
    }

    public static float qpr(float var0, float var1, float var2) {
        return (float)((1.0 - MathUtil.vwr(MathUtil.rzd() * (double)var2, 0.0, 1.0)) * (double)var0 + MathUtil.vwr(MathUtil.rzd() * (double)var2, 0.0, 1.0) * (double)var1);
    }

    public static double rzd() {
        return KryptonClient.lr.method_47599() > 0 ? 1.0 / (double)KryptonClient.lr.method_47599() : 1.0;
    }

    /*
     * Exception decompiling
     */
    public static double dns(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CASE]], but top level block is 16[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static Vector3d ytb(Vector3d var0, class_243 var1) {
        var0.x = var1.field_1352;
        var0.y = var1.field_1351;
        var0.z = var1.field_1350;
        return var0;
    }
}

