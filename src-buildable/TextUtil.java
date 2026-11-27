public final class TextUtil {
   private TextUtil() {
   }

   public static float centerY(Font font, float floatValue, float floatValue2) {
      if (font instanceof MsdfFont msdfFont) {
         Bounds bounds = glyphBounds(msdfFont, 'H');
         if (bounds == null) {
            return floatValue2 - font.M(floatValue) / 2.0F;
         }

         float floatValue3 = bounds.top() + bounds.bottom();
         return computeCenterY(msdfFont, floatValue3, 0.0F, floatValue, floatValue2);
      } else {
         return floatValue2 - font.M(floatValue) / 2.0F;
      }
   }

   public static float getHeight(Font font, float floatValue) {
      if (font instanceof MsdfFont msdfFont) {
         Bounds bounds = glyphBounds(msdfFont, 'H');
         if (bounds != null) {
            return (bounds.top() - bounds.bottom()) * floatValue;
         }
      }

      return font.M(floatValue);
   }

   public static float centerYForText(Font font, String text, float floatValue, float floatValue2) {
      if (font instanceof MsdfFont msdfFont) {
         float floatValue3 = -Float.MAX_VALUE;
         float floatValue4 = Float.MAX_VALUE;

         for (char character : text.toCharArray()) {
            Bounds bounds = glyphBounds(msdfFont, character);
            if (bounds != null) {
               floatValue3 = Math.max(floatValue3, bounds.top());
               floatValue4 = Math.min(floatValue4, bounds.bottom());
            }
         }

         return floatValue3 == -Float.MAX_VALUE ? floatValue2 - font.getStringHeight(text, floatValue) / 2.0F : computeCenterY(msdfFont, floatValue3, floatValue4, floatValue, floatValue2);
      } else {
         return floatValue2 - font.getStringHeight(text, floatValue) / 2.0F;
      }
   }

   private static float computeCenterY(MsdfFont msdfFont, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      FontMetrics fontMetrics = msdfFont.getProvider().getFontData().getMetrics();
      return floatValue4 - (fontMetrics.getLineBottom() - (floatValue + floatValue2) / 2.0F) * floatValue3;
   }

   private static Bounds glyphBounds(MsdfFont msdfFont, char character) {
      Glyph glyph = msdfFont.getProvider().getGlyphProvider().getGlyph(character);
      return glyph != null && glyph.getGlyphData() != null ? glyph.getGlyphData().getPlaneBounds() : null;
   }
}
