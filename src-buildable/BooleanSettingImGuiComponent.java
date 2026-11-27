import imgui.ImGui;
import lombok.Generated;

public class BooleanSettingImGuiComponent implements SettingImGuiComponent {
   private final BooleanSetting setting;
   private long imguiId;

   @Override
   public void init() {
      this.imguiId = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.setting.isVisible()) {
         ImGui.pushID(this.imguiId);
         ImGui.checkbox(this.setting.displayName(), this.setting.getValue());
         if (ImGui.isItemClicked()) {
            this.setting.setValue(!this.setting.getValue());
         }

         ImGui.popID();
      }
   }

   @Generated
   public BooleanSettingImGuiComponent(BooleanSetting booleanSetting) {
      this.setting = booleanSetting;
   }
}
