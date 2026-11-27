import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.Supplier;

public class SettingGroup extends Setting<List<Setting>> {
   protected SettingGroup() {
      super("", SettingType.GROUP);
   }

   public static SettingGroup.a builder() {
      return new SettingGroup.a();
   }

   @Override
   public JsonObject toJson() {
      return null;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
   }

   public static class a {
      private final SettingGroup setting = new SettingGroup();

      public SettingGroup.a settings(String text, Setting<?>... settingArray) {
         this.setting.displayName(text);
         this.setting.setValue(List.of(settingArray));

         for (Setting setting : settingArray) {
            setting.grouped(true);
            setting.group(this.setting);
         }

         return this;
      }

      public SettingGroup.a visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public SettingGroup.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public SettingGroup build() {
         return this.setting;
      }
   }
}
