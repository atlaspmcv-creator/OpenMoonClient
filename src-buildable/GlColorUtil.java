import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public class GlColorUtil {
   private static final FloatBuffer colorBuffer = GLAllocation.createDirectFloatBuffer(4);

   public static void setColor(java.awt.Color color) {
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, 1.0F, 1.0F);
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GlStateManager.enableTexture2D();
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, OpenGlHelper.alF);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, OpenGlHelper.alH);
      colorBuffer.position(0);
      colorBuffer.put(color.getRed() / 255.0F);
      colorBuffer.put(color.getGreen() / 255.0F);
      colorBuffer.put(color.getBlue() / 255.0F);
      colorBuffer.put(color.getAlpha() / 255.0F);
      if (OptiFineConfig.axp()) {
         Shaders.setEntityColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
      }

      colorBuffer.flip();
      GL11.glTexEnv(8960, 8705, colorBuffer);
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
   }

   public static void resetColor() {
      GlStateManager.enableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, 5890);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alI);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      if (OptiFineConfig.axp()) {
         Shaders.setEntityColor(0.0F, 0.0F, 0.0F, 0.0F);
      }
   }
}
