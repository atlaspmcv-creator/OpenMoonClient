import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiTextField;

public class PasswordTextField extends GuiTextField {
   private static Minecraft minecraft = Minecraft.getMinecraft();
   private boolean maskText = false;

   public PasswordTextField(int value, int value2, int value3, int value4, int value5) {
      super(value, minecraft.fontRendererObj, value2, value3, value4, value5);
      this.setMaxStringLength(10000000);
   }

   public PasswordTextField(int value, int value2, int value3, int value4, int value5, boolean flag) {
      super(value, minecraft.fontRendererObj, value2, value3, value4, value5);
      this.maskText = flag;
      this.setMaxStringLength(10000000);
   }

   public void drawTextBox() {
      if (this.getEnableBackgroundDrawing()) {
         Gui.drawRect(this.xPosition, this.yPosition + this.height - 1, this.xPosition + this.width, this.yPosition + this.height, -1);
         int value = this.isEnabled ? this.enabledColor : this.disabledColor;
         int value2 = this.cursorPosition - this.lineScrollOffset;
         int value3 = this.selectionEnd - this.lineScrollOffset;
         String text2 = this.maskText ? this.text.replaceAll(".", "*") : this.text;
         String text3 = minecraft.fontRendererObj.trimStringToWidth(text2.substring(this.lineScrollOffset), this.getWidth());
         boolean flag = value2 >= 0 && value2 <= text3.length();
         boolean flag2 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && flag;
         int value4 = this.xPosition + 4;
         int value5 = this.yPosition + (this.height - 8) / 2;
         int value6 = value4;
         if (value3 > text3.length()) {
            value3 = text3.length();
         }

         if (text3.length() > 0) {
            String text4 = flag ? text3.substring(0, value2) : text3;
            value6 = minecraft.fontRendererObj.drawStringWithShadow(text4, value4, value5, value);
         }

         boolean flag3 = this.cursorPosition < text2.length() || text2.length() >= this.getMaxStringLength();
         int value7 = value6;
         if (!flag) {
            value7 = value2 > 0 ? value4 + this.width : value4;
         } else if (flag3) {
            value7 = value6 - 1;
            value6--;
         }

         if (text3.length() > 0 && flag && value2 < text3.length()) {
            value6 = minecraft.fontRendererObj.drawStringWithShadow(text3.substring(value2), value6, value5, value);
         }

         if (flag2) {
            if (flag3) {
               Gui.drawRect(value7, value5 - 1, value7 + 1, value5 + 1 + minecraft.fontRendererObj.FONT_HEIGHT, -3092272);
            } else {
               minecraft.fontRendererObj.drawStringWithShadow("_", value7, value5, value);
            }
         }

         if (value3 != value2) {
            int value8 = value4 + minecraft.fontRendererObj.getStringWidth(text3.substring(0, value3));
            this.drawCursorVertical(value7, value5 - 1, value8 - 1, value5 + 1 + minecraft.fontRendererObj.FONT_HEIGHT);
         }
      }
   }
}
