import com.google.gson.JsonObject;
import com.moon.events.EventBus;
import java.util.function.Supplier;

public class ModeSetting<T extends Enum<T> & DisplayNameProvider & ModuleMode<?>> extends Setting<T> {
   private SettingChangeListener<T> onModeChange = null;
   Class<T> enumClass;

   protected ModeSetting(String text, Class<T> clazz, Module module) {
      super(text, SettingType.MODE);
      this.enumClass = clazz;
      this.onChange((enumValue, enumValue2) -> {
         if (module.isEnabled()) {
            EventBus eventBus = MoonClient.getInstance().getEventBus();
            eventBus.unsubscribe(((ModuleMode)enumValue).mode());
            eventBus.subscribe(((ModuleMode)enumValue2).mode());
         }

         if (this.onModeChange != null) {
            this.onModeChange.accept((T)enumValue, (T)enumValue2);
         }
      });
   }

   public static <T extends Enum<T> & DisplayNameProvider & ModuleMode<?>> ModeSetting.a<T> builder(String text, Class<T> clazz, Module module) {
      return new ModeSetting.a<>(text, clazz, module);
   }

   public T[] getEnumConstants() {
      return this.enumClass.getEnumConstants();
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      jsonObject.addProperty("value", this.getValue().ordinal());
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("value")) {
         this.setValue(this.getEnumConstants()[jsonObject.get("value").getAsInt()]);
      }
   }

   public static class a<U extends Enum<U> & DisplayNameProvider & ModuleMode<?>> {
      private final ModeSetting<U> setting;

      public a(String text, Class<U> clazz, Module module) {
         this.setting = new ModeSetting<>(text, clazz, module);
      }

      public ModeSetting.a<U> defaultValue(String text, U enumValue) {
         this.setting.displayName(text);
         this.setting.setValue((U)enumValue);
         return this;
      }

      public ModeSetting.a<U> onChange(SettingChangeListener<U> settingChangeListener) {
         this.setting.onModeChange = settingChangeListener;
         return this;
      }

      public ModeSetting.a<U> visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public ModeSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public ModeSetting<U> build() {
         return this.setting;
      }
   }
}
