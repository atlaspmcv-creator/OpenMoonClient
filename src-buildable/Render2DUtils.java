import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class Render2DUtils {
   public static double lerp(double doubleValue, double doubleValue2, double doubleValue3) {
      return doubleValue2 + (doubleValue - doubleValue2) * doubleValue3;
   }

   public static void drawRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      if (floatValue3 < 0.0F) {
         floatValue3 = -floatValue3;
         floatValue -= floatValue3;
      }

      if (floatValue4 < 0.0F) {
         floatValue4 = -floatValue4;
         floatValue2 -= floatValue4;
      }

      GlStateManager.RH();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      setColor(value);
      GL11.glBegin(7);
      GL11.glVertex2f(floatValue, floatValue2 + floatValue4);
      GL11.glVertex2f(floatValue + floatValue3, floatValue2 + floatValue4);
      GL11.glVertex2f(floatValue + floatValue3, floatValue2);
      GL11.glVertex2f(floatValue, floatValue2);
      GL11.glEnd();
      GlStateManager.enableTexture2D();
      GlStateManager.RG();
      GlStateManager.resetColor();
   }

   public static void drawRoundedRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value, boolean flag, float floatValue6) {
      float floatValue7 = floatValue3 / 4.0F;
      float floatValue8 = floatValue4 / 4.0F;
      float floatValue9 = floatValue + floatValue3 - (floatValue7 + (flag ? floatValue6 : 0.0F));
      float floatValue10 = floatValue2 + floatValue4 - (floatValue8 + (flag ? floatValue6 : 0.0F));
      drawRect(floatValue, floatValue2, floatValue7 + (flag ? floatValue6 : 0.0F), floatValue5, value);
      drawRect(floatValue9, floatValue2, floatValue7, floatValue5, value);
      drawRect(floatValue, floatValue2 + floatValue4 - floatValue5, floatValue7 + (flag ? floatValue6 : 0.0F), floatValue5, value);
      drawRect(floatValue9, floatValue2 + floatValue4 - floatValue5, floatValue7, floatValue5, value);
      drawRect(floatValue, floatValue2, floatValue5, floatValue8 + (flag ? floatValue6 : 0.0F), value);
      drawRect(floatValue + floatValue3 - floatValue5, floatValue2, floatValue5, floatValue8 + (flag ? floatValue6 : 0.0F), value);
      drawRect(floatValue, floatValue10, floatValue5, floatValue8, value);
      drawRect(floatValue + floatValue3 - floatValue5, floatValue10, floatValue5, floatValue8, value);
   }

   public static void setColor(int value) {
      float floatValue = (value >> 16 & 0xFF) / 255.0F;
      float floatValue2 = (value >> 8 & 0xFF) / 255.0F;
      float floatValue3 = (value & 0xFF) / 255.0F;
      float floatValue4 = (value >> 24 & 0xFF) / 255.0F;
      GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
   }
}
