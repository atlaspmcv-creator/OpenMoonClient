import com.moon.scripting.api.types.templates.RectTemplate;

public class RectTemplateTranslator extends RenderTemplateTranslator<RectTemplate> {
   public DrawCommand translate(RectTemplate rectTemplate) {
      return Rect.create(rectTemplate.x, rectTemplate.y, rectTemplate.width, rectTemplate.height, rectTemplate.color);
   }
}
