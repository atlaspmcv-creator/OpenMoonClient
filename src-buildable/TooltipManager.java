import java.awt.Rectangle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class TooltipManager {
   private final GuiScreen guiScreen;
   private final TooltipProvider tooltipProvider;
   private int lastMouseX = 0;
   private int lastMouseY = 0;
   private long mouseStillTime = 0L;

   public TooltipManager(GuiScreen guiScreen2, TooltipProvider tooltipProvider2) {
      this.guiScreen = guiScreen2;
      this.tooltipProvider = tooltipProvider2;
   }

   public void drawTooltips(int value, int value2, List list) {
      if (Math.abs(value - this.lastMouseX) <= 5 && Math.abs(value2 - this.lastMouseY) <= 5) {
         short shortValue = 700;
         if (System.currentTimeMillis() >= this.mouseStillTime + shortValue) {
            GuiButton guiButton = GuiScreenOF.getSelectedButton(value, value2, list);
            if (guiButton != null) {
               Rectangle rectangle = this.tooltipProvider.getTooltipBounds(this.guiScreen, value, value2);
               String[] textArray = this.tooltipProvider.getTooltipLines(guiButton, rectangle.width);
               if (textArray != null) {
                  if (textArray.length > 8) {
                     textArray = Arrays.copyOf(textArray, 8);
                     textArray[textArray.length - 1] = textArray[textArray.length - 1] + " ...";
                  }

                  if (this.tooltipProvider.isRenderBorder()) {
                     int value3 = -528449408;
                     this.drawRectBorder(rectangle.x, rectangle.y, rectangle.x + rectangle.width, rectangle.y + rectangle.height, value3);
                  }

                  Gui.drawRect(rectangle.x, rectangle.y, rectangle.x + rectangle.width, rectangle.y + rectangle.height, -536870912);

                  for (int value4 = 0; value4 < textArray.length; value4++) {
                     String text = textArray[value4];
                     int value5 = 14540253;
                     if (text.endsWith("!")) {
                        value5 = 16719904;
                     }

                     FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
                     fontRenderer.drawStringWithShadow(text, rectangle.x + 5, rectangle.y + 5 + value4 * 11, value5);
                  }
               }
            }
         }
      } else {
         this.lastMouseX = value;
         this.lastMouseY = value2;
         this.mouseStillTime = System.currentTimeMillis();
      }
   }

   private void drawRectBorder(int value, int value2, int value3, int value4, int value5) {
      Gui.drawRect(value, value2 - 1, value3, value2, value5);
      Gui.drawRect(value, value4, value3, value4 + 1, value5);
      Gui.drawRect(value - 1, value2, value, value4, value5);
      Gui.drawRect(value3, value2, value3 + 1, value4, value5);
   }
}
