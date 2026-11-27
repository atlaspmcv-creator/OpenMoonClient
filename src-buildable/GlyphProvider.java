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
   private static final TaggedLogger Jv = Logger.tag("engine/font/msdf/provider");
   private static final Random Jw = new Random();
   private final Map<Integer, Glyph> Jx = new HashMap<>();
   private final MsdfFontProvider Jy;
   private final String Jz;
   private int[][] JA;

   public void xq() {
      FontData fontData = this.Jy.xp();
      float floatValue = 0.0F;

      for (GlyphData glyphData : fontData.xa()) {
         Glyph glyph = new Glyph(glyphData, fontData.wZ(), fontData.wJ());
         float floatValue2 = glyph.wO();
         if (floatValue2 > floatValue) {
            floatValue = floatValue2;
         }

         this.Jx.put(glyphData.xc(), glyph);
      }

      this.bh(floatValue * 100.0F);
      Jv.info("Successfully created character provider cache for " + this.Jz);
   }

   private void bh(float floatValue) {
      int value = MathHelper.ceiling_float_int(floatValue);
      this.JA = new int[value][];

      for (int value2 = 0; value2 < value; value2++) {
         ArrayList list = new ArrayList();

         for (Entry entry : this.Jx.entrySet()) {
            Glyph glyph = (Glyph)entry.getValue();
            boolean flag = glyph.wI().xd() == null;
            if (Math.abs(glyph.wO() * 100.0F - value2) <= 0.5F && !flag) {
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

   public Glyph a(Glyph glyph) {
      int[] valueArray = this.JA[(int)(glyph.wO() * 100.0F)];
      return valueArray.length == 0 ? glyph : this.b((char)valueArray[Jw.nextInt(valueArray.length)]);
   }

   public float a(char character, char character2) {
      FontData fontData = this.Jy.xp();
      Glyph glyph = this.Jx.get(Integer.valueOf(character2));
      if (glyph.wH().containsKey(character)) {
         return glyph.a(character);
      }

      KerningPair kerningPair = fontData.xb().stream().filter(kerningPair2 -> kerningPair2.xf() == character && kerningPair2.xg() == character2).findFirst().orElse(new KerningPair());
      float floatValue = kerningPair.wO();
      glyph.a(character, floatValue);
      return floatValue;
   }

   public Glyph b(char character) {
      return this.Jx.get(Integer.valueOf(character));
   }

   @Generated
   public Map<Integer, Glyph> xr() {
      return this.Jx;
   }

   @Generated
   public MsdfFontProvider xs() {
      return this.Jy;
   }

   @Generated
   public String xt() {
      return this.Jz;
   }

   @Generated
   public int[][] xu() {
      return this.JA;
   }

   @Generated
   public GlyphProvider(MsdfFontProvider msdfFontProvider, String text) {
      this.Jy = msdfFontProvider;
      this.Jz = text;
   }
}
