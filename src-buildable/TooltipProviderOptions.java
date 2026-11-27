import java.awt.Rectangle;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;

public class TooltipProviderOptions implements TooltipProvider {
   @Override
   public Rectangle getTooltipBounds(GuiScreen guiScreen, int value, int value2) {
      int value3 = guiScreen.width / 2 - 150;
      int value4 = guiScreen.height / 6 - 7;
      if (value2 <= value4 + 98) {
         value4 += 105;
      }

      int value5 = value3 + 150 + 150;
      int value6 = value4 + 84 + 10;
      return new Rectangle(value3, value4, value5 - value3, value6 - value4);
   }

   @Override
   public boolean isRenderBorder() {
      return false;
   }

   @Override
   public String[] getTooltipLines(GuiButton guiButton, int value) {
      if (guiButton instanceof IOptionControl iOptionControl) {
         GameSettings.Options options = iOptionControl.getOption();
         return getTooltipLines(options.getEnumString());
      } else {
         return null;
      }
   }

   public static String[] getTooltipLines(String text) {
      ArrayList list = new ArrayList();

      for (int value = 0; value < 10; value++) {
         String text2 = text + ".tooltip." + (value + 1);
         String text3 = Lang.get(text2, null);
         if (text3 == null) {
            break;
         }

         list.add(text3);
      }

      return list.size() == 0 ? null : (String[])list.toArray(new String[0]);
   }
}
