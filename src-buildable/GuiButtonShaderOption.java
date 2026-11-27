import net.minecraft.client.gui.GuiButton;

public class GuiButtonShaderOption extends GuiButton {
   private ShaderOption shaderOption = null;

   public GuiButtonShaderOption(int value, int value2, int value3, int value4, int value5, ShaderOption shaderOption2, String text) {
      super(value, value2, value3, value4, value5, text);
      this.shaderOption = shaderOption2;
   }

   public ShaderOption getShaderOption() {
      return this.shaderOption;
   }

   public void valueChanged() {
   }

   public boolean isSwitchable() {
      return true;
   }
}
