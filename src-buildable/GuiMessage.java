import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public class GuiMessage extends GuiScreen {
   private final GuiScreen parentScreen;
   private final String messageLine1;
   private final String messageLine2;
   private final List<String> listLines2 = Lists.newArrayList();
   protected String confirmButtonText;
   private int ticksUntilEnable;

   public GuiMessage(GuiScreen guiScreen, String text, String text2) {
      this.parentScreen = guiScreen;
      this.messageLine1 = text;
      this.messageLine2 = text2;
      this.confirmButtonText = I18n.format("gui.done");
   }

   public void initGui() {
      this.buttonList.add(new GuiOptionButton(0, this.width / 2 - 74, this.height / 6 + 96, this.confirmButtonText));
      this.listLines2.clear();
      this.listLines2.addAll(this.fontRendererObj.listFormattedStringToWidth(this.messageLine2, this.width - 50));
   }

   protected void actionPerformed(GuiButton guiButton) throws IOException {
      OptiFineConfig.getMinecraft().displayGuiScreen(this.parentScreen);
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.messageLine1, this.width / 2, 70, 16777215);
      int value3 = 90;

      for (String text : this.listLines2) {
         this.drawCenteredString(this.fontRendererObj, text, this.width / 2, value3, 16777215);
         value3 += this.fontRendererObj.FONT_HEIGHT;
      }

      super.drawScreen(value, value2, floatValue);
   }

   public void setButtonDelay(int value) {
      this.ticksUntilEnable = value;

      for (GuiButton guiButton : this.buttonList) {
         guiButton.enabled = false;
      }
   }

   public void updateScreen() {
      super.updateScreen();
      if (--this.ticksUntilEnable == 0) {
         for (GuiButton guiButton : this.buttonList) {
            guiButton.enabled = true;
         }
      }
   }
}
