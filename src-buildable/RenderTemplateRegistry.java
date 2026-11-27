import com.moon.scripting.api.types.templates.GradientTemplate;
import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;
import com.moon.scripting.api.types.templates.RectTemplate;
import com.moon.scripting.api.types.templates.RenderTemplate;
import com.moon.scripting.api.types.templates.RoundedRectTemplate;
import com.moon.scripting.api.types.templates.TriangleTemplate;
import java.util.HashMap;
import java.util.Map;

public class RenderTemplateRegistry {
   private static final Map<Class<?>, RenderTemplateTranslator<?>> translators = new HashMap<>();

   public static DrawCommand toDrawCommand(RenderTemplate renderTemplate) {
      if (renderTemplate == null) {
         return null;
      }

      RenderTemplateTranslator renderTemplateTranslator = translators.get(renderTemplate.getClass());
      return renderTemplateTranslator == null ? null : renderTemplateTranslator.translate(cast(renderTemplate));
   }

   private static <T> T cast(Object object) {
      try {
         return (T)object;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   static {
      translators.put(GradientTemplate.class, new GradientTemplateTranslator());
      translators.put(RectTemplate.class, new RectTemplateTranslator());
      translators.put(RoundedRectTemplate.class, new RoundedRectTemplateTranslator());
      translators.put(OutlinedRoundedRectTemplate.class, new OutlinedRoundedRectTemplateTranslator());
      translators.put(TriangleTemplate.class, new TriangleTemplateTranslator());
   }
}
