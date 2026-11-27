import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.functions.render.BatchedRenderFunctions;
import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;

public class BatchedRenderFunctionsImpl implements BatchedRenderFunctions {
   public RenderBatch prepare_batch(TemplateType templateType) {
      return new TextRenderBatch(TemplateShaderMapper.mapToShaderType(templateType));
   }

   public void render_batch(TemplateType templateType, RenderTemplate[] renderTemplateArray) {
      TextRenderBatch textRenderBatch = new TextRenderBatch(TemplateShaderMapper.mapToShaderType(templateType));

      for (RenderTemplate renderTemplate : renderTemplateArray) {
         textRenderBatch.add(renderTemplate);
      }

      textRenderBatch.render();
   }
}
