/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldRenderEvent;

public class LightFinder
extends Module {
    private static long lastProvWarn;

    private static void logProviderIssue(Throwable var0) {
        long var1 = System.currentTimeMillis();
        if (var1 - lastProvWarn > 10000L) {
            lastProvWarn = var1;
            System.err.println("[Krypton] LightFinder needs the vanilla light provider (Starlight active?), skipping: " + String.valueOf(var0));
        }
    }

    public LightFinder() {
        super("Light Finder", "Renders all light sections for base finding", -1, ModuleCategory.BASEFINDING);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Light Finder");
        String var2 = "Light Finder";
        boolean var4 = false;
        StringBuilder var10 = new StringBuilder("Renders all light sections for base finding");
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void jw(WorldRenderEvent var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [39[UNCONDITIONALDOLOOP]], but top level block is 21[SWITCH]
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
}

