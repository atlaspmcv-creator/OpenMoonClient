import imgui.ImGui;
import lombok.Generated;

public class IntegerSettingImGuiComponent implements SettingImGuiComponent {
   private final IntegerSetting setting;
   private final int[] valueBuffer = new int[1];
   private long imGuiId;

   @Override
   public void init() {
      this.valueBuffer[0] = this.setting.getValue();
      this.imGuiId = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.setting.isVisible()) {
         ImGui.pushID(this.imGuiId);
         this.valueBuffer[0] = this.setting.getValue();
         ImGui.sliderInt(this.setting.displayName(), this.valueBuffer, this.setting.getMin(), this.setting.getMax());
         if (ImGui.isItemEdited()) {
            this.setting.setValueFromFloat(this.valueBuffer[0]);
         }

         ImGui.popID();
      }
   }

   @Generated
   public IntegerSettingImGuiComponent(IntegerSetting integerSetting) {
      this.setting = integerSetting;
   }
}
