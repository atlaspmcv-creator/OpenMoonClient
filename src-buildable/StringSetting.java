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
      private final StringSetting Pw;

      public a(String text) {
         this.Pw = new StringSetting(text);
      }

      public StringSetting.a defaultValue(String text, String text2) {
         this.Pw.displayName(text);
         this.Pw.setValue(text2);
         return this;
      }

      public StringSetting.a onChange(SettingChangeListener<String> settingChangeListener) {
         this.Pw.onChange(settingChangeListener);
         return this;
      }

      public StringSetting.a visibility(Supplier<Boolean> supplier) {
         this.Pw.visibility(supplier);
         return this;
      }

      public StringSetting.a tooltip(String text) {
         this.Pw.tooltip(text);
         return this;
      }

      public StringSetting build() {
         return this.Pw;
      }
   }
}
