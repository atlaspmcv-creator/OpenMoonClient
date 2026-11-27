import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class MultiSelectSetting<T extends Enum<T> & DisplayNameProvider> extends Setting<Map<T, Boolean>> {
   Class<T> enumClass;

   protected MultiSelectSetting(String text, Class<T> clazz) {
      super(text, SettingType.MULTIPLE_CHOICE);
      this.enumClass = clazz;
      HashMap map = new HashMap();

      for (Enum enumValue : (Enum[])clazz.getEnumConstants()) {
         map.put(enumValue, false);
      }

      this.setValue(map);
   }

   public static <T extends Enum<T> & DisplayNameProvider> MultiSelectSetting.a<T> builder(String text, Class<T> clazz) {
      return new MultiSelectSetting.a<>(text, clazz);
   }

   public void toggle(T enumValue) {
      HashMap map = new HashMap<>(this.getValue());
      Map map2 = this.getValue();
      Boolean booleanValue = (Boolean)map2.get(enumValue);
      map2.put(enumValue, !booleanValue);
      if (this.getChangeListener() != null) {
         this.getChangeListener().accept(map, map2);
      }
   }

   public void setSelected(T enumValue, boolean flag) {
      HashMap map = new HashMap<>(this.getValue());
      Map map2 = this.getValue();
      map2.put(enumValue, flag);
      if (this.getChangeListener() != null) {
         this.getChangeListener().accept(map, map2);
      }
   }

   public boolean isSelected(T enumValue) {
      return this.getValue().get(enumValue);
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      JsonArray jsonArray = new JsonArray();
      jsonObject.addProperty("name", this.getId());
      this.getValue().forEach((enumValue, booleanValue) -> {
         if (booleanValue) {
            jsonArray.add(enumValue.name());
         }
      });
      jsonObject.add("value", jsonArray);
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("value")) {
         this.getValue().forEach((enumValue, booleanValue) -> this.setSelected((T)enumValue, false));

         for (JsonElement jsonElement : jsonObject.get("value").getAsJsonArray()) {
            String text = jsonElement.getAsString();
            this.getValue().forEach((enumValue2, booleanValue2) -> {
               if (enumValue2.name().equals(text)) {
                  this.setSelected((T)enumValue2, true);
               }
            });
         }
      }
   }

   public T[] getEnumConstants() {
      return this.enumClass.getEnumConstants();
   }

   public static class a<U extends Enum<U> & DisplayNameProvider> {
      private final MultiSelectSetting<U> setting;

      public a(String text, Class<U> clazz) {
         this.setting = new MultiSelectSetting<>(text, clazz);
      }

      public MultiSelectSetting.a<U> defaults(String text, U... enumArray) {
         this.setting.displayName(text);

         for (Enum enumValue : enumArray) {
            this.setting.setSelected((U)enumValue, true);
         }

         return this;
      }

      public MultiSelectSetting.a<U> onChange(SettingChangeListener<Map<U, Boolean>> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public MultiSelectSetting.a<U> visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public MultiSelectSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public MultiSelectSetting<U> build() {
         return this.setting;
      }
   }
}
