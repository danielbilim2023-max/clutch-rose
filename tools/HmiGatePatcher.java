import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/**
 * Adds a gate to HMI's renderOverhaul redirect: when Clutch's 3D Hands module is disabled,
 * vanilla renderFirstPersonItem is called instead of HMI's custom pose.
 */
public final class HmiGatePatcher {
   public static void main(String[] args) throws Exception {
      File in = new File(args[0]);
      File out = new File(args[1]);
      Map<String, byte[]> entries = new LinkedHashMap<>();

      try (ZipFile zip = new ZipFile(in)) {
         Enumeration<? extends ZipEntry> e = zip.entries();
         while (e.hasMoreElements()) {
            ZipEntry ze = e.nextElement();
            if (ze.isDirectory()) {
               entries.put(ze.getName(), new byte[0]);
               continue;
            }
            try (InputStream is = zip.getInputStream(ze)) {
               entries.put(ze.getName(), is.readAllBytes());
            }
         }
      }

      String target = "com/holdmylua/source/mixin/render/HeldItemRendererMixin.class";
      byte[] original = entries.get(target);
      if (original == null) throw new IllegalStateException("missing " + target);

      ClassReader reader = new ClassReader(original);
      ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);

      ClassVisitor visitor = new ClassVisitor(Opcodes.ASM9, writer) {
         @Override
         public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
            MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
            if (!name.equals("renderOverhaul")) return mv;

            return new MethodVisitor(Opcodes.ASM9, mv) {
               @Override
               public void visitCode() {
                  super.visitCode();
                  Label originalBody = new Label();
                  super.visitMethodInsn(Opcodes.INVOKESTATIC,
                     "dev/clutch/module/impl/render/ThreeDHands", "isActive", "()Z", false);
                  super.visitJumpInsn(Opcodes.IFNE, originalBody);
                  super.visitVarInsn(Opcodes.ALOAD, 0);
                  super.visitVarInsn(Opcodes.ALOAD, 2);
                  super.visitVarInsn(Opcodes.FLOAD, 3);
                  super.visitVarInsn(Opcodes.FLOAD, 4);
                  super.visitVarInsn(Opcodes.ALOAD, 5);
                  super.visitVarInsn(Opcodes.FLOAD, 6);
                  super.visitVarInsn(Opcodes.ALOAD, 7);
                  super.visitVarInsn(Opcodes.FLOAD, 8);
                  super.visitVarInsn(Opcodes.ALOAD, 9);
                  super.visitVarInsn(Opcodes.ALOAD, 10);
                  super.visitVarInsn(Opcodes.ILOAD, 11);
                  super.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "net/minecraft/class_759", "method_3228",
                     "(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V", false);
                  super.visitInsn(Opcodes.RETURN);
                  super.visitLabel(originalBody);
                  super.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
               }
            };
         }
      };

      reader.accept(visitor, 0);
      entries.put(target, writer.toByteArray());

      try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(out))) {
         for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
            ZipEntry ze = new ZipEntry(entry.getKey());
            zos.putNextEntry(ze);
            zos.write(entry.getValue());
            zos.closeEntry();
         }
      }
      System.out.println("patched " + target + " -> " + out);
   }
}
