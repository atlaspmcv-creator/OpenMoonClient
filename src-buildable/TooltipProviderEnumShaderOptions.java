import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class TooltipProviderEnumShaderOptions implements TooltipProvider {
   @Override
   public Rectangle getTooltipBounds(GuiScreen guiScreen, int value, int value2) {
      int value3 = guiScreen.width - 450;
      byte byteValue = 35;
      if (value3 < 10) {
         value3 = 10;
      }

      if (value2 <= byteValue + 94) {
         byteValue += 100;
      }

      int value4 = value3 + 150 + 150;
      int value5 = byteValue + 84 + 10;
      return new Rectangle(value3, byteValue, value4 - value3, value5 - byteValue);
   }

   @Override
   public boolean isRenderBorder() {
      return true;
   }

   @Override
   public String[] getTooltipLines(GuiButton guiButton, int value) {
      if (guiButton instanceof GuiButtonDownloadShaders) {
         return TooltipProviderOptions.getTooltipLines("of.options.shaders.DOWNLOAD");
      } else if (guiButton instanceof GuiButtonEnumShaderOption guiButtonEnumShaderOption) {
         EnumShaderOption enumShaderOption = guiButtonEnumShaderOption.getEnumShaderOption();
         return this.getTooltipLines(enumShaderOption);
      } else {
         return null;
      }
   }

   private String[] getTooltipLines(EnumShaderOption enumShaderOption) {
      return TooltipProviderOptions.getTooltipLines(enumShaderOption.getResourceKey());
   }
}
