import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.functions.render.ImmediateRenderFunctions;
import net.minecraft.client.Minecraft;

public class ImmediateRenderFunctionsLua implements ImmediateRenderFunctions {
   public void rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      task.addDrawCommand(Rect.create(floatValue, floatValue2, floatValue3, floatValue4, value));
      task.render();
   }

   public void gradient_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2, boolean flag) {
      RenderTask task = RenderTask.builder().shader(ShaderType.GRADIENT).build();
      task.addDrawCommand(GradientRect.of(floatValue, floatValue2, floatValue3, floatValue4, value, value2, flag));
      task.render();
   }

   public void rounded_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, value));
      task.render();
   }

   public void outline_rounded_rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      RenderTask task = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedOutline.create(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value));
      task.render();
   }

   public void triangle(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      RenderTask task = RenderTask.builder().shader(ShaderType.TRIANGLE).build();
      task.addDrawCommand(Triangle.create(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value));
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
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(fontType);
      RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      if (flag) {
         font.drawTextShadowed(task, text2, floatValue, floatValue2, floatValue3, value);
      } else {
         font.drawText(task, text2, floatValue, floatValue2, floatValue3, value);
      }

      task.render();
   }
}
