public final class TextUtil {
   private TextUtil() {
   }

   public static float a(Font font, float floatValue, float floatValue2) {
      if (font instanceof MsdfFont msdfFont) {
         Bounds bounds = a(msdfFont, 'H');
         if (bounds == null) {
            return floatValue2 - font.M(floatValue) / 2.0F;
         }

         float floatValue3 = bounds.top() + bounds.bottom();
         return a(msdfFont, floatValue3, 0.0F, floatValue, floatValue2);
      } else {
         return floatValue2 - font.M(floatValue) / 2.0F;
      }
   }

   public static float a(Font font, float floatValue) {
      if (font instanceof MsdfFont msdfFont) {
         Bounds bounds = a(msdfFont, 'H');
         if (bounds != null) {
            return (bounds.top() - bounds.bottom()) * floatValue;
         }
      }

      return font.M(floatValue);
   }

   public static float a(Font font, String text, float floatValue, float floatValue2) {
      if (font instanceof MsdfFont msdfFont) {
         float floatValue3 = -Float.MAX_VALUE;
         float floatValue4 = Float.MAX_VALUE;

         for (char character : text.toCharArray()) {
            Bounds bounds = a(msdfFont, character);
            if (bounds != null) {
               floatValue3 = Math.max(floatValue3, bounds.top());
               floatValue4 = Math.min(floatValue4, bounds.bottom());
            }
         }

         return floatValue3 == -Float.MAX_VALUE ? floatValue2 - font.b(text, floatValue) / 2.0F : a(msdfFont, floatValue3, floatValue4, floatValue, floatValue2);
      } else {
         return floatValue2 - font.b(text, floatValue) / 2.0F;
      }
   }

   private static float a(MsdfFont msdfFont, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      FontMetrics fontMetrics = msdfFont.wT().xp().wJ();
      return floatValue4 - (fontMetrics.xh() - (floatValue + floatValue2) / 2.0F) * floatValue3;
   }

   private static Bounds a(MsdfFont msdfFont, char character) {
      Glyph glyph = msdfFont.wT().xn().b(character);
      return glyph != null && glyph.wI() != null ? glyph.wI().xd() : null;
   }
}
