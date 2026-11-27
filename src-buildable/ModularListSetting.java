import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.Generated;

public class ModularListSetting extends Setting<String> {
   private final List<String> availableValues = new CopyOnWriteArrayList<>();
   private Consumer<String> Ps;
   private Consumer<String> Pt;

   protected ModularListSetting(String text) {
      super(text, SettingType.MODULAR_LIST);
   }

   public boolean contains(String text) {
      return this.availableValues.contains(text);
   }

   public void remove(String text) {
      if (this.availableValues.remove(text) && this.Pt != null) {
         this.Pt.accept(text);
      }
   }

   public void add(String text) {
      if (!this.availableValues.contains(text)) {
         this.availableValues.add(text);
         if (this.Pt != null) {
            this.Pt.accept(text);
         }
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      JsonArray jsonArray = new JsonArray();

      for (String text : this.availableValues) {
         jsonArray.add(text);
      }

      jsonObject.add("available", jsonArray);
      jsonObject.addProperty("value", this.getValue());
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      JsonArray jsonArray = jsonObject.getAsJsonArray("available");

      for (int value = 0; value < jsonArray.size(); value++) {
         String text = jsonArray.get(value).getAsString();
         this.add(text);
      }

      this.setValue(jsonObject.get("value").getAsString());
   }

   public static ModularListSetting.a builder(String text) {
      return new ModularListSetting.a(text);
   }

   @Generated
   public List<String> getAvailableValues() {
      return this.availableValues;
   }

   @Generated
   public Consumer<String> zf() {
      return this.Ps;
   }

   @Generated
   public Consumer<String> zg() {
      return this.Pt;
   }

   public static class a {
      private final ModularListSetting Pu;

      public a(String text) {
         this.Pu = new ModularListSetting(text);
      }

      public ModularListSetting.a defaultValue(String text, String text2) {
         this.Pu.displayName(text);
         if (!this.Pu.availableValues.contains(text2)) {
            this.Pu.availableValues.add(text2);
         }

         this.Pu.setValue(text2);
         return this;
      }

      public ModularListSetting.a values(List<String> list) {
         for (String text : this.Pu.availableValues) {
            if (!this.Pu.availableValues.contains(text)) {
               this.Pu.availableValues.add(text);
            }
         }

         return this;
      }

      public ModularListSetting.a onChange(SettingChangeListener<String> settingChangeListener) {
         this.Pu.onChange(settingChangeListener);
         return this;
      }

      public ModularListSetting.a d(Consumer<String> consumer) {
         this.Pu.Pt = consumer;
         return this;
      }

      public ModularListSetting.a e(Consumer<String> consumer) {
         this.Pu.Ps = consumer;
         return this;
      }

      public ModularListSetting.a visibility(Supplier<Boolean> supplier) {
         this.Pu.visibility(supplier);
         return this;
      }

      public ModularListSetting.a tooltip(String text) {
         this.Pu.tooltip(text);
         return this;
      }

      public ModularListSetting build() {
         return this.Pu;
      }
   }
}
