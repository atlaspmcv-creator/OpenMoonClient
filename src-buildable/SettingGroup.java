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
      private final SettingGroup Ph = new SettingGroup();

      public SettingGroup.a settings(String text, Setting<?>... settingArray) {
         this.Ph.displayName(text);
         this.Ph.setValue(List.of(settingArray));

         for (Setting setting : settingArray) {
            setting.grouped(true);
            setting.group(this.Ph);
         }

         return this;
      }

      public SettingGroup.a visibility(Supplier<Boolean> supplier) {
         this.Ph.visibility(supplier);
         return this;
      }

      public SettingGroup.a tooltip(String text) {
         this.Ph.tooltip(text);
         return this;
      }

      public SettingGroup build() {
         return this.Ph;
      }
   }
}
