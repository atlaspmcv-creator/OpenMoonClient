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
      private final EnumSetting<U> Pc;

      public a(String text, Class<U> clazz) {
         this.Pc = new EnumSetting<>(text, clazz);
      }

      public EnumSetting.a<U> defaultValue(String text, U enumValue) {
         this.Pc.displayName(text);
         this.Pc.setValue((U)enumValue);
         return this;
      }

      public EnumSetting.a<U> onChange(SettingChangeListener<U> settingChangeListener) {
         this.Pc.onChange(settingChangeListener);
         return this;
      }

      public EnumSetting.a<U> visibility(Supplier<Boolean> supplier) {
         this.Pc.visibility(supplier);
         return this;
      }

      public EnumSetting.a tooltip(String text) {
         this.Pc.tooltip(text);
         return this;
      }

      public EnumSetting<U> build() {
         return this.Pc;
      }
   }
}
