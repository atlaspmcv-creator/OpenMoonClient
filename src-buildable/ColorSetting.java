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
      private final ColorSetting Pa;

      public a(String text) {
         this.Pa = new ColorSetting(text);
      }

      public ColorSetting.a defaultValue(String text, int value) {
         this.Pa.displayName(text);
         this.Pa.setValue(value);
         return this;
      }

      public ColorSetting.a onChange(SettingChangeListener<Integer> settingChangeListener) {
         this.Pa.onChange(settingChangeListener);
         return this;
      }

      public ColorSetting.a visibility(Supplier<Boolean> supplier) {
         this.Pa.visibility(supplier);
         return this;
      }

      public ColorSetting.a tooltip(String text) {
         this.Pa.tooltip(text);
         return this;
      }

      public ColorSetting build() {
         return this.Pa;
      }
   }
}
