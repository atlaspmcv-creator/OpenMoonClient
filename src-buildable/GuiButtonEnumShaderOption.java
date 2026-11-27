import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;

public class GuiButtonEnumShaderOption extends GuiButton {
   private EnumShaderOption enumShaderOption = null;

   public GuiButtonEnumShaderOption(EnumShaderOption enumShaderOption2, int value, int value2, int value3, int value4) {
      super(enumShaderOption2.ordinal(), value, value2, value3, value4, getButtonText(enumShaderOption2));
      this.enumShaderOption = enumShaderOption2;
   }

   public EnumShaderOption getEnumShaderOption() {
      return this.enumShaderOption;
   }

   private static String getButtonText(EnumShaderOption enumShaderOption2) {
      String text = I18n.format(enumShaderOption2.getResourceKey()) + ": ";
      switch (enumShaderOption2) {
         case ANTIALIASING:
            return text + GuiShaders.toStringAa(Shaders.bmq);
         case NORMAL_MAP:
            return text + GuiShaders.toStringOnOff(Shaders.bmm);
         case SPECULAR_MAP:
            return text + GuiShaders.toStringOnOff(Shaders.bmn);
         case RENDER_RES_MUL:
            return text + GuiShaders.toStringQuality(Shaders.bmd);
         case SHADOW_RES_MUL:
            return text + GuiShaders.toStringQuality(Shaders.bme);
         case HAND_DEPTH_MUL:
            return text + GuiShaders.toStringHandDepth(Shaders.bmc);
         case CLOUD_SHADOW:
            return text + GuiShaders.toStringOnOff(Shaders.bmb);
         case OLD_HAND_LIGHT:
            return text + Shaders.bmp.getUserValue();
         case OLD_LIGHTING:
            return text + Shaders.bmo.getUserValue();
         case SHADOW_CLIP_FRUSTRUM:
            return text + GuiShaders.toStringOnOff(Shaders.bml);
         case TWEAK_BLOCK_DAMAGE:
            return text + GuiShaders.toStringOnOff(Shaders.bma);
         default:
            return text + Shaders.getEnumShaderOption(enumShaderOption2);
      }
   }

   public void updateButtonText() {
      this.displayString = getButtonText(this.enumShaderOption);
   }
}
