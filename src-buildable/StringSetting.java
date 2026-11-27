import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class StringSetting extends Setting<String> {
   private StringSetting(String text) {
      super(text, SettingType.STRING);
   }

   public static StringSetting.a builder(String text) {
      return new StringSetting.a(text);
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      jsonObject.addProperty("value", this.getValue());
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("value")) {
         this.setValue(jsonObject.get("value").getAsString());
      }
   }

   public static class a {
      private final StringSetting setting;

      public a(String text) {
         this.setting = new StringSetting(text);
      }

      public StringSetting.a defaultValue(String text, String text2) {
         this.setting.displayName(text);
         this.setting.setValue(text2);
         return this;
      }

      public StringSetting.a onChange(SettingChangeListener<String> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public StringSetting.a visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public StringSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public StringSetting build() {
         return this.setting;
      }
   }
}
