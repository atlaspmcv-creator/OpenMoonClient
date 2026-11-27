import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class BooleanSetting extends Setting<Boolean> {
   private BooleanSetting(String text) {
      super(text, SettingType.BOOLEAN);
   }

   public static BooleanSetting.a builder(String text) {
      return new BooleanSetting.a(text);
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
         this.setValue(jsonObject.get("value").getAsBoolean());
      }
   }

   public static class a {
      private final BooleanSetting OY;

      public a(String text) {
         this.OY = new BooleanSetting(text);
      }

      public BooleanSetting.a defaultValue(String text, boolean flag) {
         this.OY.displayName(text);
         this.OY.setValue(flag);
         return this;
      }

      public BooleanSetting.a onChange(SettingChangeListener<Boolean> settingChangeListener) {
         this.OY.onChange(settingChangeListener);
         return this;
      }

      public BooleanSetting.a visibility(Supplier<Boolean> supplier) {
         this.OY.visibility(supplier);
         return this;
      }

      public BooleanSetting.a tooltip(String text) {
         this.OY.tooltip(text);
         return this;
      }

      public BooleanSetting build() {
         return this.OY;
      }
   }
}
