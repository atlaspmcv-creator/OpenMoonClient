import com.moon.scripting.api.types.templates.TriangleTemplate;

public class TriangleTemplateTranslator extends RenderTemplateTranslator<TriangleTemplate> {
   public DrawCommand translate(TriangleTemplate triangleTemplate) {
      return Triangle.create(triangleTemplate.top_x, triangleTemplate.top_y, triangleTemplate.left_x, triangleTemplate.left_x, triangleTemplate.right_x, triangleTemplate.right_y, triangleTemplate.color);
   }
}
