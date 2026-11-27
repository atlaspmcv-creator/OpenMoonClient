import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;

public class ProtocolVersionSlider extends GuiButton {
   private final int minValue;
   private final int maxValue;
   private final String label;
   public boolean isMouseDown;
   private float sliderPosition = 1.0F;

   public ProtocolVersionSlider(int value, int value2, int value3, String text, int value4, int value5, float floatValue) {
      super(value, value2, value3, 125, 20, "");
      this.label = text;
      this.minValue = value4;
      this.maxValue = value5;
      this.sliderPosition = (floatValue - value4) / (value5 - value4);
      this.displayString = this.updateDisplayString();
   }

   public float getValue() {
      return this.minValue + (this.maxValue - this.minValue) * this.sliderPosition;
   }

   public void setSliderValue(float floatValue, boolean flag) {
      this.sliderPosition = (floatValue - this.minValue) / (this.maxValue - this.minValue);
      this.displayString = this.updateDisplayString();
   }

   public float getSliderPosition() {
      return this.sliderPosition;
   }

   private String updateDisplayString() {
      List list = Arrays.asList(GameVersion.values());
      int value = Math.round(this.getValue());
      GameVersion gameVersion = GameVersion.values()[GameVersion.values().length - 1 - value];
      if (gameVersion != null) {
         int value2 = gameVersion.version().getVersion();
         if (MoonProtocolManager.getInstance().getProtocolVersion() != value2) {
            MoonProtocolManager.getInstance().setProtocolVersion(value2);
         }

         return gameVersion.version().getName();
      } else {
         return "Invalid Selection";
      }
   }

   protected int getHoverState(boolean flag) {
      return 0;
   }

   protected void mouseDragged(Minecraft mc, int value, int value2) {
      if (this.visible) {
         if (this.isMouseDown) {
            this.sliderPosition = (float)(value - (this.xPosition + 4)) / (this.width - 8);
            if (this.sliderPosition < 0.0F) {
               this.sliderPosition = 0.0F;
            }

            if (this.sliderPosition > 1.0F) {
               this.sliderPosition = 1.0F;
            }

            this.displayString = this.updateDisplayString();
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect(this.xPosition + (int)(this.sliderPosition * (this.width - 8)), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect(this.xPosition + (int)(this.sliderPosition * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
      }
   }

   public void setSliderPosition(float floatValue) {
      this.sliderPosition = floatValue;
      this.displayString = this.updateDisplayString();
   }

   public boolean mousePressed(Minecraft mc, int value, int value2) {
      if (super.mousePressed(mc, value, value2)) {
         this.sliderPosition = (float)(value - (this.xPosition + 4)) / (this.width - 8);
         if (this.sliderPosition < 0.0F) {
            this.sliderPosition = 0.0F;
         }

         if (this.sliderPosition > 1.0F) {
            this.sliderPosition = 1.0F;
         }

         this.displayString = this.updateDisplayString();
         this.isMouseDown = true;
         return true;
      } else {
         return false;
      }
   }

   public void mouseReleased(int value, int value2) {
      this.isMouseDown = false;
   }

   public interface LabelProvider {
      String format(int value, String text, float floatValue);
   }
}
