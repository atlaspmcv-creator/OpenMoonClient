import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;

public class CachedTextMetrics implements TextMetrics {
   private static final char IW = '§';
   private final Map<String, Float> IX = new ConcurrentHashMap<>();
   private final Map<String, Float> IY = new ConcurrentHashMap<>();
   private final GlyphProvider IZ;

   @Override
   public float width(String text) {
      this.IX.computeIfAbsent(text, text2 -> {
         char[] characterArray = text.toCharArray();
         float floatValue = 0.0F;
         char character = 0;

         for (int value = 0; value < characterArray.length; value++) {
            boolean flag = character != 0;
            char character2 = characterArray[value];
            if (character2 != '\n' && character2 != '\r' && character2 != '\t') {
               if (character2 == 167) {
                  if (value >= characterArray.length - 2) {
                     break;
                  }

                  value++;
               } else {
                  Glyph glyph = this.IZ.getGlyph(character2);
                  if (glyph != null) {
                     float floatValue2 = flag ? this.IZ.getKerning(character, character2) : 0.0F;
                     floatValue += glyph.getAdvance() + floatValue2;
                     character = character2;
                  }
               }
            }
         }

         return floatValue;
      });
      return this.IX.get(text);
   }

   @Override
   public float height(String text) {
      this.IY.computeIfAbsent(text, text2 -> {
         char[] characterArray = text.toCharArray();
         float floatValue = 0.0F;

         for (int value = 0; value < characterArray.length; value++) {
            char character = characterArray[value];
            if (character != '\n' && character != '\r' && character != '\t') {
               if (character == 167) {
                  if (value >= characterArray.length - 2) {
                     break;
                  }

                  value++;
               } else {
                  Glyph glyph = this.IZ.getGlyph(character);
                  if (glyph != null && glyph.height() > floatValue) {
                     floatValue = glyph.height();
                  }
               }
            }
         }

         return floatValue;
      });
      return this.IY.get(text) + this.IZ.getFontProvider().getFontData().getMetrics().getDescender();
   }

   @Override
   public float lineHeight() {
      return this.IZ.getFontProvider().getFontData().getMetrics().getLineHeight();
   }

   @Generated
   public Map<String, Float> getWidthCache() {
      return this.IX;
   }

   @Generated
   public Map<String, Float> getHeightCache() {
      return this.IY;
   }

   @Generated
   public GlyphProvider getGlyphProvider() {
      return this.IZ;
   }

   @Generated
   public CachedTextMetrics(GlyphProvider glyphProvider) {
      this.IZ = glyphProvider;
   }
}
