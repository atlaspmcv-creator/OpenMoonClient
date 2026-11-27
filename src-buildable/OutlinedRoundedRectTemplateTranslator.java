import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;

public class OutlinedRoundedRectTemplateTranslator extends RenderTemplateTranslator<OutlinedRoundedRectTemplate> {
   public DrawCommand translate(OutlinedRoundedRectTemplate outlinedRoundedRectTemplate) {
      return RoundedOutline.create(outlinedRoundedRectTemplate.x, outlinedRoundedRectTemplate.y, outlinedRoundedRectTemplate.width, outlinedRoundedRectTemplate.height, outlinedRoundedRectTemplate.radius, outlinedRoundedRectTemplate.thickness, outlinedRoundedRectTemplate.color);
   }
}
