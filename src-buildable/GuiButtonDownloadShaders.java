import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiButtonDownloadShaders extends GuiButton {
   public GuiButtonDownloadShaders(int value, int value2, int value3) {
      super(value, value2, value3, 22, 20, "");
   }

   public void drawButton(Minecraft mc, int value, int value2) {
      if (this.visible) {
         super.drawButton(mc, value, value2);
         ResourceLocation location = new ResourceLocation("optifine/textures/icons.png");
         mc.getTextureManager().f(location);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect(this.xPosition + 3, this.yPosition + 2, 0, 0, 16, 16);
      }
   }
}
