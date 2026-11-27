import imgui.ImGui;
import imgui.type.ImString;
import lombok.Generated;

public class StringSettingImGuiComponent implements SettingImGuiComponent {
   private final StringSetting setting;
   private ImString input = new ImString(512);
   private long widgetId;

   @Override
   public void init() {
      this.input.set(this.setting.getValue());
      this.widgetId = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.setting.isVisible()) {
         ImGui.pushID(this.widgetId);
         this.input.set(this.setting.getValue());
         ImGui.inputText(this.setting.displayName(), this.input);
         if (ImGui.isItemEdited()) {
            this.setting.setValue(this.input.get());
         }

         ImGui.popID();
      }
   }

   @Generated
   public StringSettingImGuiComponent(StringSetting stringSetting) {
      this.setting = stringSetting;
   }
}
