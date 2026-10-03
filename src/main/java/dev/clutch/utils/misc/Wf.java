package dev.clutch.utils.misc;

import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.module.setting.Setting;

@Environment(EnvType.CLIENT)
public class Wf<T> extends Setting<T> {
   public List<T> values;
   private T f220;

   public int getIndex() {
      int v1 = 0;

      for (Object v3 : this.values) {
         int v4 = -754089381;
         int temp2 = v4 * (v4 + 1);

         if (v3.equals(this.getValue())) {
            return v1;
         }

         v1++;
      }

      return 0;
   }

   public Wf<T> setAsObject(Object value) {
      Setting<?> result = super.set((T)value);

      Wf v2 = (Wf)result;
      this.f220 = (T)super.getValue();
      return v2;
   }

   public boolean is(T value) {
      Object result = this.getValue();

      return result.equals(value);
   }

   public Wf<T> setVisible(Supplier<Boolean> value) {
      Wf result = (Wf)super.setVisible(value);

      return result;
   }

   public Wf<T> set(T value) {
      Wf v2 = (Wf)super.set(value);

      int v4 = 1157534975;
      this.f220 = (T)super.getValue();
      return v2;
   }

   @SafeVarargs
   public Wf(Module parent, String name, T... values) {
      super(parent, name, (T)values[0]);
      this.values = List.of((T[])values);
      this.set((T)values[0]);
      this.f220 = (T)values[0];
   }

   public Wf<T> onSetVisible(Runnable action) {
      return (Wf<T>)super.onSetVisible(action);
   }

   public Wf<T> onAction(Runnable action) {
      Runnable temp1 = () -> {
         action.run();

         this.f220 = (T)super.getValue();
      };

      return (Wf<T>)super.onAction(temp1);
   }

   @Override
   public T getValue() {
      if (this.f220 == null) {
         this.f220 = (T)super.getValue();
      }

      return this.f220;
   }

   
}
