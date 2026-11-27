import com.moon.scripting.api.enums.CustomFontType;

public class FontTypeConverter {
   public static FontType convert(CustomFontType customFontType) {
      switch (customFontType) {
         case SF:
            return FontType.SF;
         case TAHOMA:
            return FontType.TAHOMA;
         case VERDANA:
            return FontType.VERDANA;
         case INTER_MEDIUM:
            return FontType.INTER_MEDIUM;
         case PRODUCT_SANS:
            return FontType.PRODUCT_SANS;
         case ROBOTO_MEDIUM:
            return FontType.ROBOTO_MEDIUM;
         case MATERIAL_ICONS:
            return FontType.MATERIAL_ICONS;
         case VOLTE_SEMI_BOLD:
            return FontType.VOLTE_SEMI_BOLD;
         case MATERIAL_SYMBOLS_OUTLINED_REGULAR:
            return FontType.MATERIAL_SYMBOLS_OUTLINED_REGULAR;
         default:
            return FontType.VERDANA;
      }
   }
}
