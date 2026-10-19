package krispy.module.ext.setting;

import java.math.BigDecimal;
import java.util.Locale;
import krispy.utils.EncryptedString;

public final class NumberSetting extends Setting {
   private final float initial;
   private final float min;
   private final float max;
   private float step;
   private krispy.module.setting.NumberSetting backing;

   public NumberSetting(String var1, float var2, float var3, float var4) {
      super(var1);
      this.initial = var2;
      this.min = var3;
      this.max = var4;
   }

   public NumberSetting step(float var1) {
      if (var1 >= 0.0F && !Float.isInfinite(var1)) {
         this.step = var1;
      }

      return this;
   }

   public float step() {
      return this.step;
   }

   public krispy.module.setting.NumberSetting krispy() {
      if (this.backing == null) {
         double var1 = this.step > 0.0F ? (double)this.step : 0.01;
         this.backing = new krispy.module.setting.NumberSetting(EncryptedString.of(this.name()), (double)this.min, (double)this.max, (double)this.initial, var1);
      }

      return this.backing;
   }

   public float get() {
      return (float)this.krispy().getValue();
   }

   public int getInt() {
      return Math.round(this.get());
   }

   public void set(float var1) {
      float var2 = this.snap(var1);
      if (var2 != this.get()) {
         this.krispy().getValue((double)var2);
         this.notifyChanged();
      }
   }

   public float snap(float var1) {
      float var2 = Math.max(this.min, Math.min(this.max, var1));
      return this.step > 0.0F ? this.min + (float)Math.round((var2 - this.min) / this.step) * this.step : var2;
   }

   public int decimals() {
      return this.step > 0.0F ? Math.max(0, new BigDecimal(Float.toString(this.step)).stripTrailingZeros().scale()) : 2;
   }

   public String formatted() {
      return String.format(Locale.ROOT, "%." + this.decimals() + "f", this.get());
   }

   public float min() {
      return this.min;
   }

   public float max() {
      return this.max;
   }

   @Override
   protected Object snapshot() {
      return this.krispy().getValue();
   }
}
