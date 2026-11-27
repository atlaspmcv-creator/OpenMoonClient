import imgui.ImGui;
import lombok.Generated;

public class ColorSettingImGuiComponent implements SettingImGuiComponent {
   private final ColorSetting setting;
   private final float[] colorComponents = new float[4];
   private long imGuiId;

   @Override
   public void init() {
      java.awt.Color color = new java.awt.Color(this.setting.getValue());
      this.colorComponents[0] = color.getRed() / 255.0F;
      this.colorComponents[1] = color.getGreen() / 255.0F;
      this.colorComponents[2] = color.getBlue() / 255.0F;
      this.colorComponents[3] = color.getAlpha() / 255.0F;
      this.imGuiId = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.setting.isVisible()) {
         ImGui.pushID(this.imGuiId);
         java.awt.Color color = new java.awt.Color(this.setting.getValue());
         this.colorComponents[0] = color.getRed() / 255.0F;
         this.colorComponents[1] = color.getGreen() / 255.0F;
         this.colorComponents[2] = color.getBlue() / 255.0F;
         this.colorComponents[3] = color.getAlpha() / 255.0F;
         ImGui.colorEdit4(this.setting.displayName(), this.colorComponents, 2);
         if (ImGui.isItemEdited()) {
            this.setting.setValue(new java.awt.Color(this.colorComponents[0], this.colorComponents[1], this.colorComponents[2], this.colorComponents[3]).getRGB());
         }

         ImGui.popID();
      }
   }

   @Generated
   public ColorSettingImGuiComponent(ColorSetting colorSetting) {
      this.setting = colorSetting;
   }
}
