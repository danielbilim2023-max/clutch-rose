package krispy.feature;

import krispy.module.Category;
import krispy.module.Module;
import krispy.module.setting.NumberSetting;
import krispy.utils.EncryptedString;

public final class SwingSpeedModule extends Module {
   public static SwingSpeedModule INSTANCE;
   private final NumberSetting level;

   public SwingSpeedModule() {
      super(
         EncryptedString.of("Swing Speed"),
         EncryptedString.of("Adjusts how quickly the held item swing animation plays"),
         -1,
         Category.MISC
      );
      this.level = new NumberSetting(EncryptedString.of("Swing Speed"), 1.0, 10.0, 5.0, 1.0);
      this.level.getValue(EncryptedString.of("1 = very fast, 10 = very slow"));
      this.addSettings(this.level);
      INSTANCE = this;
   }

   public int getLevel() {
      return this.level.getIntValue();
   }

   public static float adjust(float progress) {
      SwingSpeedModule module = INSTANCE;
      if (module == null || !module.isEnabled()) {
         return progress;
      }
      int level = Math.max(1, Math.min(10, module.getLevel()));
      float exponent = 0.25F + (float)(level - 1) * 0.30555555F;
      float clampedProgress = Math.min(1.0F, Math.max(0.0F, progress));
      return (float)Math.pow((double)clampedProgress, (double)exponent);
   }

   public static int adjustDuration(int duration) {
      SwingSpeedModule module = INSTANCE;
      if (module == null || !module.isEnabled()) {
         return duration;
      }
      int level = Math.max(1, Math.min(10, module.getLevel()));
      float exponent = 0.25F + (float)(level - 1) * 0.30555555F;
      return Math.max(1, Math.round((float)duration * exponent));
   }
}
