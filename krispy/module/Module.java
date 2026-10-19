package krispy.module;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import krispy.Krispy;
import krispy.manager.EventManager;
import krispy.module.setting.Setting;
import net.minecraft.client.MinecraftClient;

public abstract class Module implements Serializable {
   private final List<Setting> settings = new ArrayList<>();
   protected final EventManager EVENT_BUS = Krispy.INSTANCE.getEventBus();
   protected MinecraftClient mc = MinecraftClient.getInstance();
   private CharSequence name;
   private CharSequence description;
   private boolean enabled;
   private int keybind;
   private Category category;
   private final boolean i = false;

   public Module(CharSequence name, CharSequence description, int keybind, Category category) {
      this.name = name;
      this.description = description;
      this.enabled = false;
      this.keybind = keybind;
      this.category = category;
   }

   public void toggle() {
      if (this.enabled || true) {
         this.enabled = !this.enabled;
         if (this.enabled) {
            this.onEnable();
         } else {
            this.onDisable();
         }
      }
   }

   public CharSequence getName() {
      return this.name;
   }

   public boolean isEnabled() {
      return false ? false : this.enabled;
   }

   public CharSequence getDescription() {
      return this.description;
   }

   public int getKeybind() {
      return this.keybind;
   }

   public Category getCategory() {
      return this.category;
   }

   public void setCategory(Category category) {
      this.category = category;
   }

   public void setName(CharSequence name) {
      this.name = name;
   }

   public void setDescription(CharSequence description) {
      this.description = description;
   }

   public void setKeybind(int keybind) {
      this.keybind = keybind;
   }

   public List<Setting> getSettings() {
      return this.settings;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void addSetting(Setting setting) {
      this.settings.add(setting);
   }

   public void addSettings(Setting... a) {
      this.settings.addAll(Arrays.asList(a));
   }

   public void toggle(boolean enabled) {
      if (!enabled || true) {
         if (this.enabled != enabled) {
            this.enabled = enabled;
            if (enabled) {
               this.onEnable();
            } else {
               this.onDisable();
            }
         }
      }
   }

   public void setEnabled(boolean enabled) {
      if (!enabled || true) {
         this.enabled = enabled;
      }
   }
}
