import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;

public class CachedTextMetrics implements TextMetrics {
   private static final char IW = '§';
   private final Map<String, Float> IX = new ConcurrentHashMap<>();
   private final Map<String, Float> IY = new ConcurrentHashMap<>();
   private final GlyphProvider IZ;

   @Override
   public float aN(String text) {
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
                  Glyph glyph = this.IZ.b(character2);
                  if (glyph != null) {
                     float floatValue2 = flag ? this.IZ.a(character, character2) : 0.0F;
                     floatValue += glyph.wO() + floatValue2;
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
   public float aO(String text) {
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
                  Glyph glyph = this.IZ.b(character);
                  if (glyph != null && glyph.height() > floatValue) {
                     floatValue = glyph.height();
                  }
               }
            }
         }

         return floatValue;
      });
      return this.IY.get(text) + this.IZ.xs().xp().wJ().xk();
   }

   @Override
   public float wp() {
      return this.IZ.xs().xp().wJ().wR();
   }

   @Generated
   public Map<String, Float> wE() {
      return this.IX;
   }

   @Generated
   public Map<String, Float> wF() {
      return this.IY;
   }

   @Generated
   public GlyphProvider wG() {
      return this.IZ;
   }

   @Generated
   public CachedTextMetrics(GlyphProvider glyphProvider) {
      this.IZ = glyphProvider;
   }
}
