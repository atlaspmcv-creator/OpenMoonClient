import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class ColorSetting extends Setting<Integer> {
   private ColorSetting(String text) {
      super(text, SettingType.COLOR);
   }

   public static ColorSetting.a builder(String text) {
      return new ColorSetting.a(text);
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
         this.setValue(jsonObject.get("value").getAsInt());
      }
   }

   public static class a {
      private final ColorSetting setting;

      public a(String text) {
         this.setting = new ColorSetting(text);
      }

      public ColorSetting.a defaultValue(String text, int value) {
         this.setting.displayName(text);
         this.setting.setValue(value);
         return this;
      }

      public ColorSetting.a onChange(SettingChangeListener<Integer> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public ColorSetting.a visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public ColorSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public ColorSetting build() {
         return this.setting;
      }
   }
}
