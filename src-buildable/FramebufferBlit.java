import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public final class FramebufferBlit {
   public static void blitToScreen(int value, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
      blitRegion(value, 0.0F, 0.0F, (float)scaledResolution.getScaledWidth_double(), (float)scaledResolution.getScaledHeight_double(), floatValue, floatValue2, floatValue3, floatValue4);
   }

   public static void blitWithIdentity(int value, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      GlStateManager.matrixMode(5889);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      GlStateManager.matrixMode(5888);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      blitRegion(value, -1.0F, 1.0F, 1.0F, -1.0F, floatValue, floatValue2, floatValue3, floatValue4);
      GlStateManager.matrixMode(5889);
      GlStateManager.popMatrix();
      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
   }

   public static void blitRegion(int value, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8) {
      blit(value, floatValue, floatValue2, floatValue3, floatValue4, 0.0F, 0.0F, 1.0F, 1.0F, floatValue5, floatValue6, floatValue7, floatValue8);
   }

   public static void blit(
      int value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      float floatValue11,
      float floatValue12
   ) {
      GlStateManager.bindTexture(value);
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.aqH);
      worldRenderer.pos(floatValue, floatValue4, 0.0).tex(floatValue5, floatValue6).color(floatValue9, floatValue10, floatValue11, floatValue12).endVertex();
      worldRenderer.pos(floatValue3, floatValue4, 0.0).tex(floatValue7, floatValue6).color(floatValue9, floatValue10, floatValue11, floatValue12).endVertex();
      worldRenderer.pos(floatValue3, floatValue2, 0.0).tex(floatValue7, floatValue8).color(floatValue9, floatValue10, floatValue11, floatValue12).endVertex();
      worldRenderer.pos(floatValue, floatValue2, 0.0).tex(floatValue5, floatValue8).color(floatValue9, floatValue10, floatValue11, floatValue12).endVertex();
      tessellator.draw();
   }
}
