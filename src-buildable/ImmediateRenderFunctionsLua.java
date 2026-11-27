import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.functions.render.ImmediateRenderFunctions;
import net.minecraft.client.Minecraft;

public class ImmediateRenderFunctionsLua implements ImmediateRenderFunctions {
   public void rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      task.a(Rect.b(floatValue, floatValue2, floatValue3, floatValue4, value));
      task.render();
   }

   public void gradient_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2, boolean flag) {
      RenderTask task = RenderTask.tf().b(ShaderType.GRADIENT).tm();
      task.a(GradientRect.a(floatValue, floatValue2, floatValue3, floatValue4, value, value2, flag));
      task.render();
   }

   public void rounded_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, value));
      task.render();
   }

   public void outline_rounded_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      RenderTask task = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      task.a(RoundedOutline.a(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value));
      task.render();
   }

   public void triangle(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      RenderTask task = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      task.a(Triangle.create(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value));
      task.render();
   }

   public void minecraft_text(String text2, float floatValue, float floatValue2, int value, boolean flag) {
      if (flag) {
         Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(text2, floatValue, floatValue2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.b(text2, floatValue, floatValue2, value);
      }
   }

   public void text(CustomFontType customFontType, String text2, float floatValue, float floatValue2, float floatValue3, int value, boolean flag) {
      FontType fontType = FontTypeConverter.convert(customFontType);
      Font font = MoonClient.getInstance().getMsdfFonts().a(fontType);
      RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      if (flag) {
         font.b(task, text2, floatValue, floatValue2, floatValue3, value);
      } else {
         font.c(task, text2, floatValue, floatValue2, floatValue3, value);
      }

      task.render();
   }
}
