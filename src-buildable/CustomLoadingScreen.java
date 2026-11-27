import java.util.Properties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class CustomLoadingScreen {
   private final ResourceLocation locationTexture;
   private int scaleMode = 0;
   private int scale = 2;
   private final boolean center;
   private static final int SCALE_DEFAULT = 2;
   private static final int SCALE_MODE_FIXED = 0;
   private static final int SCALE_MODE_FULL = 1;
   private static final int SCALE_MODE_STRETCH = 2;

   public CustomLoadingScreen(ResourceLocation location, int value, int value2, boolean flag) {
      this.locationTexture = location;
      this.scaleMode = value;
      this.scale = value2;
      this.center = flag;
   }

   public static CustomLoadingScreen parseScreen(String text, int value, Properties properties) {
      ResourceLocation location = new ResourceLocation(text);
      int value2 = parseScaleMode(getProperty("scaleMode", value, properties));
      int value3 = value2 == 0 ? 2 : 1;
      int value4 = parseScale(getProperty("scale", value, properties), value3);
      boolean flag = OptiFineConfig.parseBoolean(getProperty("center", value, properties), false);
      return new CustomLoadingScreen(location, value2, value4, flag);
   }

   private static String getProperty(String text, int value, Properties properties) {
      if (properties == null) {
         return null;
      }

      String text2 = properties.getProperty("dim" + value + "." + text);
      if (text2 == null) {
         text2 = properties.getProperty(text);
      }

      return text2;
   }

   private static int parseScaleMode(String text) {
      if (text == null) {
         return 0;
      }

      text = text.toLowerCase().trim();
      if (text.equals("fixed")) {
         return 0;
      }

      if (text.equals("full")) {
         return 1;
      }

      if (text.equals("stretch")) {
         return 2;
      }

      CustomLoadingScreens.warn("Invalid scale mode: " + text);
      return 0;
   }

   private static int parseScale(String text, int value) {
      if (text == null) {
         return value;
      } else {
         text = text.trim();
         int value2 = OptiFineConfig.parseInt(text, -1);
         if (value2 < 1) {
            CustomLoadingScreens.warn("Invalid scale: " + text);
            return value;
         } else {
            return value2;
         }
      }
   }

   public void drawBackground(int value, int value2) {
      GlStateManager.disableLighting();
      GlStateManager.disableFog();
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      OptiFineConfig.getTextureManager().f(this.locationTexture);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      double doubleValue = 16 * this.scale;
      double doubleValue2 = value / doubleValue;
      double doubleValue3 = value2 / doubleValue;
      double doubleValue4 = 0.0;
      double doubleValue5 = 0.0;
      if (this.center) {
         doubleValue4 = (doubleValue - value) / (doubleValue * 2.0);
         doubleValue5 = (doubleValue - value2) / (doubleValue * 2.0);
      }

      switch (this.scaleMode) {
         case 1:
            doubleValue = Math.max(value, value2);
            doubleValue2 = this.scale * value / doubleValue;
            doubleValue3 = this.scale * value2 / doubleValue;
            if (this.center) {
               doubleValue4 = this.scale * (doubleValue - value) / (doubleValue * 2.0);
               doubleValue5 = this.scale * (doubleValue - value2) / (doubleValue * 2.0);
            }
            break;
         case 2:
            doubleValue2 = this.scale;
            doubleValue3 = this.scale;
            doubleValue4 = 0.0;
            doubleValue5 = 0.0;
      }

      worldRenderer.begin(7, DefaultVertexFormats.aqH);
      worldRenderer.pos(0.0, value2, 0.0).tex(doubleValue4, doubleValue5 + doubleValue3).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(value, value2, 0.0).tex(doubleValue4 + doubleValue2, doubleValue5 + doubleValue3).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(value, 0.0, 0.0).tex(doubleValue4 + doubleValue2, doubleValue5).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(0.0, 0.0, 0.0).tex(doubleValue4, doubleValue5).color(255, 255, 255, 255).endVertex();
      tessellator.draw();
   }
}
