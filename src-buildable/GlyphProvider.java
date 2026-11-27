import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import lombok.Generated;
import net.minecraft.util.MathHelper;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class GlyphProvider {
   private static final TaggedLogger logger = Logger.tag("engine/font/msdf/provider");
   private static final Random random = new Random();
   private final Map<Integer, Glyph> glyphs = new HashMap<>();
   private final MsdfFontProvider fontProvider;
   private final String name;
   private int[][] JA;

   public void buildCache() {
      FontData fontData = this.fontProvider.getFontData();
      float floatValue = 0.0F;

      for (GlyphData glyphData : fontData.getGlyphs()) {
         Glyph glyph = new Glyph(glyphData, fontData.getAtlas(), fontData.getMetrics());
         float floatValue2 = glyph.getAdvance();
         if (floatValue2 > floatValue) {
            floatValue = floatValue2;
         }

         this.glyphs.put(glyphData.getUnicode(), glyph);
      }

      this.buildFallbackIndex(floatValue * 100.0F);
      logger.info("Successfully created character provider cache for " + this.name);
   }

   private void buildFallbackIndex(float floatValue) {
      int value = MathHelper.ceiling_float_int(floatValue);
      this.JA = new int[value][];

      for (int value2 = 0; value2 < value; value2++) {
         ArrayList list = new ArrayList();

         for (Entry entry : this.glyphs.entrySet()) {
            Glyph glyph = (Glyph)entry.getValue();
            boolean flag = glyph.getGlyphData().getPlaneBounds() == null;
            if (Math.abs(glyph.getAdvance() * 100.0F - value2) <= 0.5F && !flag) {
               int value3 = (Integer)entry.getKey();
               if (value3 != 167) {
                  list.add(value3);
               }
            }
         }

         int[] valueArray = new int[list.size()];

         for (int value4 = 0; value4 < list.size(); value4++) {
            valueArray[value4] = (Integer)list.get(value4);
         }

         this.JA[value2] = valueArray;
      }
   }

   public Glyph randomVariant(Glyph glyph) {
      int[] valueArray = this.JA[(int)(glyph.getAdvance() * 100.0F)];
      return valueArray.length == 0 ? glyph : this.getGlyph((char)valueArray[random.nextInt(valueArray.length)]);
   }

   public float getKerning(char character, char character2) {
      FontData fontData = this.fontProvider.getFontData();
      Glyph glyph = this.glyphs.get(Integer.valueOf(character2));
      if (glyph.getKerningMap().containsKey(character)) {
         return glyph.getKerning(character);
      }

      KerningPair kerningPair = fontData.getKerning().stream().filter(kerningPair2 -> kerningPair2.getGlyphOne() == character && kerningPair2.getGlyphTwo() == character2).findFirst().orElse(new KerningPair());
      float floatValue = kerningPair.getAdvance();
      glyph.setKerning(character, floatValue);
      return floatValue;
   }

   public Glyph getGlyph(char character) {
      return this.glyphs.get(Integer.valueOf(character));
   }

   @Generated
   public Map<Integer, Glyph> getGlyphs() {
      return this.glyphs;
   }

   @Generated
   public MsdfFontProvider getFontProvider() {
      return this.fontProvider;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public int[][] getFallbackTable() {
      return this.JA;
   }

   @Generated
   public GlyphProvider(MsdfFontProvider msdfFontProvider, String text) {
      this.fontProvider = msdfFontProvider;
      this.name = text;
   }
}
