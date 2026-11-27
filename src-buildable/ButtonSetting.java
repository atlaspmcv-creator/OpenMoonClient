import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class ButtonSetting extends Setting<Void> {
   private ButtonSetting(String text) {
      super(text, SettingType.BUTTON);
   }

   public static ButtonSetting.a builder(String text) {
      return new ButtonSetting.a(text);
   }

   @Override
   public JsonObject toJson() {
      return null;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
   }

   public static class a {
      private final ButtonSetting OZ;

      public a(String text) {
         this.OZ = new ButtonSetting(text);
      }

      public ButtonSetting.a displayName(String text) {
         this.OZ.displayName(text);
         return this;
      }

      public ButtonSetting.a onChange(SettingChangeListener<Void> settingChangeListener) {
         this.OZ.onChange(settingChangeListener);
         return this;
      }

      public ButtonSetting.a visibility(Supplier<Boolean> supplier) {
         this.OZ.visibility(supplier);
         return this;
      }

      public ButtonSetting.a tooltip(String text) {
         this.OZ.tooltip(text);
         return this;
      }

      public ButtonSetting build() {
         return this.OZ;
      }
   }
}
