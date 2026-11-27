import com.moon.scripting.api.enums.TemplateType;

public class TemplateShaderMapper {
   public static ShaderType mapToShaderType(TemplateType templateType) {
      switch (templateType) {
         case RECT:
            return ShaderType.RECTANGLE;
         case TEXT:
            return ShaderType.MSDF;
         case GRADIENT:
            return ShaderType.GRADIENT;
         case TRIANGLE:
            return ShaderType.TRIANGLE;
         case ROUNDED_RECT:
            return ShaderType.ROUNDED_RECTANGLE;
         case OUTLINED_ROUNDED_RECT:
            return ShaderType.OUTLINE_ROUNDED_RECTANGLE;
         default:
            return ShaderType.RECTANGLE;
      }
   }
}
