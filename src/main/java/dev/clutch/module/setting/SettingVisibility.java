package dev.clutch.module.setting;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;

// TODO-MISSING: key-bind setting (obfuscated name `SettingVisibility`, package q2/z per embedded
// bytecode comments) could not be decompiled; this minimal stub mirrors the members actually
// used across sources: (Module, String[, int]) constructors, int key storage with -1 default,
// covariant setVisible/set chaining, allowMouse flag, and int get() polling.
@Environment(EnvType.CLIENT)
public class SettingVisibility extends Setting<Integer> {
   public boolean allowMouse;

   public SettingVisibility(Module parent, String name, Integer value) {
      super(parent, name, value);
   }

   public SettingVisibility(Module parent, String name) {
      super(parent, name, -1);
   }

   public int get() {
      Integer value = this.getValue();
      return value == null ? -1 : value;
   }

   @Override
   public SettingVisibility setVisible(Supplier<Boolean> value) {
      super.setVisible(value);
      return this;
   }

   @Override
   public SettingVisibility set(Integer value) {
      super.set(value);
      return this;
   }
}
