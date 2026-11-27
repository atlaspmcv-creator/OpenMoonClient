import com.moon.scripting.api.types.templates.RoundedRectTemplate;

public class RoundedRectTemplateTranslator extends RenderTemplateTranslator<RoundedRectTemplate> {
   public DrawCommand translate(RoundedRectTemplate roundedRectTemplate) {
      return RoundedRect.a(roundedRectTemplate.x, roundedRectTemplate.y, roundedRectTemplate.width, roundedRectTemplate.height, roundedRectTemplate.radius, roundedRectTemplate.color);
   }
}
