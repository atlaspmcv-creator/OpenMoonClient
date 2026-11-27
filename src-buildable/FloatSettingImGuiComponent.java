import imgui.ImGui;
import lombok.Generated;

public class FloatSettingImGuiComponent implements SettingImGuiComponent {
   private final FloatSetting setting;
   private final float[] valueBuffer = new float[1];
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
         ImGui.sliderFloat(this.setting.displayName(), this.valueBuffer, this.setting.getMin(), this.setting.getMax());
         if (ImGui.isItemEdited()) {
            this.setting.setValue(this.valueBuffer[0]);
         }

         ImGui.popID();
      }
   }

   @Generated
   public FloatSettingImGuiComponent(FloatSetting floatSetting) {
      this.setting = floatSetting;
   }
}
