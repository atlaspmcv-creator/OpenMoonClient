import com.moon.scripting.api.types.templates.RenderTemplate;

public abstract class RenderTemplateTranslator<T extends RenderTemplate> {
   public abstract DrawCommand translate(T renderTemplate);
}
