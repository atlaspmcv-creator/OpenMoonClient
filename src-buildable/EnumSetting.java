import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class EnumSetting<T extends Enum<T> & DisplayNameProvider> extends Setting<T> {
   Class<T> enumClass;

   private EnumSetting(String text, Class<T> clazz) {
      super(text, SettingType.ENUM);
      this.enumClass = clazz;
   }

   public static <T extends Enum<T> & DisplayNameProvider> EnumSetting.a<T> builder(String text, Class<T> clazz) {
      return new EnumSetting.a<>(text, clazz);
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

   public static class a<U extends Enum<U> & DisplayNameProvider> {
      private final EnumSetting<U> setting;

      public a(String text, Class<U> clazz) {
         this.setting = new EnumSetting<>(text, clazz);
      }

      public EnumSetting.a<U> defaultValue(String text, U enumValue) {
         this.setting.displayName(text);
         this.setting.setValue((U)enumValue);
         return this;
      }

      public EnumSetting.a<U> onChange(SettingChangeListener<U> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public EnumSetting.a<U> visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public EnumSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public EnumSetting<U> build() {
         return this.setting;
      }
   }
}
