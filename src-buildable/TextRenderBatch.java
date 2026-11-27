import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import com.moon.scripting.api.types.templates.TextTemplate;
import java.util.ArrayList;
import java.util.List;

public class TextRenderBatch extends RenderBatch {
   private final ShaderType shaderType;
   private final List<RenderTemplate> templates = new ArrayList<>();

   public TextRenderBatch(ShaderType shaderType2) {
      this.shaderType = shaderType2;
   }

   public void add(RenderTemplate renderTemplate) {
      this.templates.add(renderTemplate);
   }

   public void render() {
      if (!this.templates.isEmpty()) {
         RenderTemplate renderTemplate = this.templates.get(0);
         RenderTask task = this.createRenderTask(renderTemplate);
         Font font = null;

         for (RenderTemplate renderTemplate2 : this.templates) {
            if (renderTemplate2 instanceof TextTemplate textTemplate) {
               if (font == null) {
                  FontType fontType = FontTypeConverter.convert(textTemplate.font_type);
                  font = MoonClient.getInstance().getMsdfFonts().getFont(fontType);
               }

               if (textTemplate.shadow) {
                  font.drawTextShadowed(task, textTemplate.text, textTemplate.size, textTemplate.x, textTemplate.y, textTemplate.color);
               } else {
                  font.drawText(task, textTemplate.text, textTemplate.size, textTemplate.x, textTemplate.y, textTemplate.color);
               }
            } else {
               DrawCommand drawCommand = RenderTemplateRegistry.toDrawCommand(renderTemplate2);
               if (drawCommand != null) {
                  task.addDrawCommand(drawCommand);
               }
            }
         }

         task.render();
      }
   }

   private RenderTask createRenderTask(RenderTemplate renderTemplate) {
      if (renderTemplate instanceof TextTemplate textTemplate) {
         FontType fontType = FontTypeConverter.convert(textTemplate.font_type);
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(fontType);
         return RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      } else {
         return RenderTask.builder().shader(this.shaderType).build();
      }
   }
}
