import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;

class GuiSlotShaders extends GuiSlot {
   private ArrayList brm;
   private int selectedIndex;
   private long brn = 0L;
   final GuiShaders bro;

   public GuiSlotShaders(GuiShaders guiShaders, int value, int value2, int value3, int value4, int value5) {
      super(guiShaders.getMc(), value, value2, value3, value4, value5);
      this.bro = guiShaders;
      this.updateList();
      this.amountScrolled = 0.0F;
      int value6 = this.selectedIndex * value5;
      int value7 = (value4 - value3) / 2;
      if (value6 > value7) {
         this.scrollBy(value6 - value7);
      }
   }

   public int getListWidth() {
      return this.width - 20;
   }

   public void updateList() {
      this.brm = Shaders.listOfShaders();
      this.selectedIndex = 0;
      int value = 0;

      for (int value2 = this.brm.size(); value < value2; value++) {
         if (this.brm.get(value).equals(Shaders.bmz)) {
            this.selectedIndex = value;
            break;
         }
      }
   }

   @Override
   protected int getSize() {
      return this.brm.size();
   }

   protected void elementClicked(int value, boolean flag, int value2, int value3) {
      if (value != this.selectedIndex || this.lastClicked != this.brn) {
         String text = (String)this.brm.get(value);
         IShaderPack iShaderPack = Shaders.getShaderPack(text);
         if (this.checkCompatible(iShaderPack, value)) {
            this.selectIndex(value);
         }
      }
   }

   private void selectIndex(int value) {
      this.selectedIndex = value;
      this.brn = this.lastClicked;
      Shaders.setShaderPack((String)this.brm.get(value));
      Shaders.uninit();
      this.bro.updateButtons();
   }

   private boolean checkCompatible(IShaderPack iShaderPack, int value) {
      if (iShaderPack == null) {
         return true;
      }

      InputStream inputStream = iShaderPack.getResourceAsStream("/shaders/shaders.properties");
      Properties properties = ResUtils.readProperties(inputStream, "Shaders");
      if (properties == null) {
         return true;
      }

      String text = "version.1.8.9";
      String text2 = properties.getProperty(text);
      if (text2 == null) {
         return true;
      }

      text2 = text2.trim();
      String text3 = "M5";
      int value2 = OptiFineConfig.compareRelease(text3, text2);
      if (value2 >= 0) {
         return true;
      }

      String text4 = ("HD_U_" + text2).replace('_', ' ');
      String text5 = I18n.format("of.message.shaders.nv1", text4);
      String text6 = I18n.format("of.message.shaders.nv2");
      GuiYesNoCallback guiYesNoCallback = (flag, value3) -> {
         if (flag) {
            this.selectIndex(value);
         }

         this.mc.displayGuiScreen(this.bro);
      };
      GuiYesNo guiYesNo = new GuiYesNo(guiYesNoCallback, text5, text6, 0);
      this.mc.displayGuiScreen(guiYesNo);
      return false;
   }

   protected boolean isSelected(int value) {
      return value == this.selectedIndex;
   }

   protected int getScrollBarX() {
      return this.width - 6;
   }

   protected int getContentHeight() {
      return this.getSize() * 18;
   }

   protected void drawBackground() {
   }

   protected void drawSlot(int value, int value2, int value3, int value4, int value5, int value6) {
      String text = (String)this.brm.get(value);
      if (text.equals("OFF")) {
         text = Lang.get("of.options.shaders.packNone");
      } else if (text.equals("(internal)")) {
         text = Lang.get("of.options.shaders.packDefault");
      }

      this.bro.drawCenteredString(text, this.width / 2, value3 + 1, 14737632);
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }
}
