import com.moon.scripting.api.types.templates.GradientTemplate;

public class GradientTemplateTranslator extends RenderTemplateTranslator<GradientTemplate> {
   public DrawCommand translate(GradientTemplate gradientTemplate) {
      return GradientRect.of(gradientTemplate.x, gradientTemplate.y, gradientTemplate.width, gradientTemplate.height, gradientTemplate.from, gradientTemplate.to, gradientTemplate.vertical);
   }
}
