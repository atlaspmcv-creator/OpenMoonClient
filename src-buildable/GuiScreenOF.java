import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;

public class GuiScreenOF extends GuiScreen {
   protected void actionPerformedRightClick(GuiButton guiButton) throws IOException {
   }

   protected void mouseClicked(int value, int value2, int value3) throws IOException {
      super.mouseClicked(value, value2, value3);
      if (value3 == 1) {
         GuiButton guiButton = getSelectedButton(value, value2, this.buttonList);
         if (guiButton != null && guiButton.enabled) {
            guiButton.playPressSound(this.mc.getSoundHandler());
            this.actionPerformedRightClick(guiButton);
         }
      }
   }

   public static GuiButton getSelectedButton(int value, int value2, List<GuiButton> list) {
      for (GuiButton guiButton : list) {
         if (guiButton.visible) {
            int value3 = GuiVideoSettings.c(guiButton);
            int value4 = GuiVideoSettings.d(guiButton);
            if (value >= guiButton.xPosition && value2 >= guiButton.yPosition && value < guiButton.xPosition + value3 && value2 < guiButton.yPosition + value4) {
               return guiButton;
            }
         }
      }

      return null;
   }
}
