import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class Glyph {
   private final Map<Character, Float> Ja = new HashMap<>();
   private GlyphData Jb;
   private FontMetrics metrics;
   private final float Jc;
   private final float Jd;
   private final float Je;
   private final float Jf;
   private final float Jg;
   private final float Jh;
   private float advance;
   private float size;
   private float Ji;
   private float lineHeight;

   public Glyph(GlyphData glyphData, FontAtlas fontAtlas, FontMetrics fontMetrics) {
      this.advance = glyphData.wO();
      Bounds bounds = glyphData.xe();
      float floatValue;
      float floatValue2;
      float floatValue3;
      float floatValue4;
      if (bounds == null) {
         floatValue = 0.0F;
         floatValue2 = 0.0F;
         floatValue3 = 0.0F;
         floatValue4 = 0.0F;
         this.Jg = 0.0F;
         this.Jh = 0.0F;
         this.Ji = 0.0F;
      } else {
         floatValue = bounds.left();
         floatValue2 = bounds.top();
         floatValue3 = bounds.right();
         floatValue4 = bounds.bottom();
         Bounds bounds2 = glyphData.xd();
         if (bounds2 != null) {
            this.Jg = bounds2.right() - bounds2.left();
            this.Jh = bounds2.top() - bounds2.bottom();
            this.Ji = bounds2.top();
         } else {
            this.Jg = 0.0F;
            this.Jh = 0.0F;
            this.Ji = 0.0F;
         }
      }

      float floatValue5 = fontAtlas.width();
      float floatValue6 = fontAtlas.height();
      this.Jc = 1.0F - floatValue2 / floatValue6;
      this.Jd = floatValue / floatValue5;
      this.Je = 1.0F - floatValue4 / floatValue6;
      this.Jf = floatValue3 / floatValue5;
      this.Jb = glyphData;
      this.metrics = fontMetrics;
   }

   public GlyphQuad a(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, boolean flag, FontRenderContext fontRenderContext) {
      float floatValue7 = floatValue2 + this.metrics.xh() * this.size;
      floatValue2 = floatValue7 - this.Ji * this.size;
      Bounds bounds = this.Jb.xd();
      float floatValue8 = fontRenderContext.ww().wq() ? -1.0F + floatValue4 : floatValue6 + floatValue5;
      float floatValue9 = fontRenderContext.ww().wr() ? 1.0F : 0.0F;
      return bounds == null
         ? GlyphQuad.a(
            floatValue,
            floatValue2,
            floatValue + this.Jg * this.size,
            floatValue2 + this.Jh * this.size,
            this.Jd,
            this.Jc,
            this.Jf,
            this.Je,
            floatValue3,
            floatValue8,
            floatValue9,
            flag ? Integer.MIN_VALUE : (fontRenderContext.wA() ? fontRenderContext.wz() : fontRenderContext.wy())
         )
         : GlyphQuad.a(
            floatValue + bounds.left() * this.size,
            floatValue2,
            floatValue + bounds.right() * this.size,
            floatValue2 + this.Jh * this.size,
            this.Jd,
            this.Jc,
            this.Jf,
            this.Je,
            floatValue3,
            floatValue8,
            floatValue9,
            flag ? Integer.MIN_VALUE : (fontRenderContext.wA() ? fontRenderContext.wz() : fontRenderContext.wy())
         );
   }

   public void a(char character, float floatValue) {
      this.Ja.put(character, floatValue);
   }

   public float a(char character) {
      Float floatValue = this.Ja.get(character);
      return floatValue == null ? 0.0F : floatValue;
   }

   @Generated
   public Map<Character, Float> wH() {
      return this.Ja;
   }

   @Generated
   public GlyphData wI() {
      return this.Jb;
   }

   @Generated
   public FontMetrics wJ() {
      return this.metrics;
   }

   @Generated
   public float wK() {
      return this.Jc;
   }

   @Generated
   public float wL() {
      return this.Jd;
   }

   @Generated
   public float wM() {
      return this.Je;
   }

   @Generated
   public float wN() {
      return this.Jf;
   }

   @Generated
   public float width() {
      return this.Jg;
   }

   @Generated
   public float height() {
      return this.Jh;
   }

   @Generated
   public float wO() {
      return this.advance;
   }

   @Generated
   public float wP() {
      return this.size;
   }

   @Generated
   public float wQ() {
      return this.Ji;
   }

   @Generated
   public float wR() {
      return this.lineHeight;
   }

   @Generated
   public Glyph a(GlyphData glyphData) {
      this.Jb = glyphData;
      return this;
   }

   @Generated
   public Glyph a(FontMetrics fontMetrics) {
      this.metrics = fontMetrics;
      return this;
   }

   @Generated
   public Glyph aN(float floatValue) {
      this.advance = floatValue;
      return this;
   }

   @Generated
   public Glyph aO(float floatValue) {
      this.size = floatValue;
      return this;
   }

   @Generated
   public Glyph aP(float floatValue) {
      this.Ji = floatValue;
      return this;
   }

   @Generated
   public Glyph aQ(float floatValue) {
      this.lineHeight = floatValue;
      return this;
   }
}
