import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class Glyph {
   private final Map<Character, Float> kerning = new HashMap<>();
   private GlyphData glyphData;
   private FontMetrics metrics;
   private final float texV0;
   private final float texU0;
   private final float texV1;
   private final float texU1;
   private final float glyphWidth;
   private final float glyphHeight;
   private float advance;
   private float size;
   private float ascent;
   private float lineHeight;

   public Glyph(GlyphData glyphData, FontAtlas fontAtlas, FontMetrics fontMetrics) {
      this.advance = glyphData.getAdvance();
      Bounds bounds = glyphData.getAtlasBounds();
      float floatValue;
      float floatValue2;
      float floatValue3;
      float floatValue4;
      if (bounds == null) {
         floatValue = 0.0F;
         floatValue2 = 0.0F;
         floatValue3 = 0.0F;
         floatValue4 = 0.0F;
         this.glyphWidth = 0.0F;
         this.glyphHeight = 0.0F;
         this.ascent = 0.0F;
      } else {
         floatValue = bounds.left();
         floatValue2 = bounds.top();
         floatValue3 = bounds.right();
         floatValue4 = bounds.bottom();
         Bounds bounds2 = glyphData.getPlaneBounds();
         if (bounds2 != null) {
            this.glyphWidth = bounds2.right() - bounds2.left();
            this.glyphHeight = bounds2.top() - bounds2.bottom();
            this.ascent = bounds2.top();
         } else {
            this.glyphWidth = 0.0F;
            this.glyphHeight = 0.0F;
            this.ascent = 0.0F;
         }
      }

      float floatValue5 = fontAtlas.width();
      float floatValue6 = fontAtlas.height();
      this.texV0 = 1.0F - floatValue2 / floatValue6;
      this.texU0 = floatValue / floatValue5;
      this.texV1 = 1.0F - floatValue4 / floatValue6;
      this.texU1 = floatValue3 / floatValue5;
      this.glyphData = glyphData;
      this.metrics = fontMetrics;
   }

   public GlyphQuad createQuad(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, boolean flag, FontRenderContext fontRenderContext) {
      float floatValue7 = floatValue2 + this.metrics.getLineBottom() * this.size;
      floatValue2 = floatValue7 - this.ascent * this.size;
      Bounds bounds = this.glyphData.getPlaneBounds();
      float floatValue8 = fontRenderContext.getColorState().isBold() ? -1.0F + floatValue4 : floatValue6 + floatValue5;
      float floatValue9 = fontRenderContext.getColorState().isItalic() ? 1.0F : 0.0F;
      return bounds == null
         ? GlyphQuad.create(
            floatValue,
            floatValue2,
            floatValue + this.glyphWidth * this.size,
            floatValue2 + this.glyphHeight * this.size,
            this.texU0,
            this.texV0,
            this.texU1,
            this.texV1,
            floatValue3,
            floatValue8,
            floatValue9,
            flag ? Integer.MIN_VALUE : (fontRenderContext.isApplyColorCodes() ? fontRenderContext.getRenderedColor() : fontRenderContext.getInitialColor())
         )
         : GlyphQuad.create(
            floatValue + bounds.left() * this.size,
            floatValue2,
            floatValue + bounds.right() * this.size,
            floatValue2 + this.glyphHeight * this.size,
            this.texU0,
            this.texV0,
            this.texU1,
            this.texV1,
            floatValue3,
            floatValue8,
            floatValue9,
            flag ? Integer.MIN_VALUE : (fontRenderContext.isApplyColorCodes() ? fontRenderContext.getRenderedColor() : fontRenderContext.getInitialColor())
         );
   }

   public void setKerning(char character, float floatValue) {
      this.kerning.put(character, floatValue);
   }

   public float getKerning(char character) {
      Float floatValue = this.kerning.get(character);
      return floatValue == null ? 0.0F : floatValue;
   }

   @Generated
   public Map<Character, Float> getKerningMap() {
      return this.kerning;
   }

   @Generated
   public GlyphData getGlyphData() {
      return this.glyphData;
   }

   @Generated
   public FontMetrics getMetrics() {
      return this.metrics;
   }

   @Generated
   public float getTexV0() {
      return this.texV0;
   }

   @Generated
   public float getTexU0() {
      return this.texU0;
   }

   @Generated
   public float getTexV1() {
      return this.texV1;
   }

   @Generated
   public float getTexU1() {
      return this.texU1;
   }

   @Generated
   public float width() {
      return this.glyphWidth;
   }

   @Generated
   public float height() {
      return this.glyphHeight;
   }

   @Generated
   public float getAdvance() {
      return this.advance;
   }

   @Generated
   public float getSize() {
      return this.size;
   }

   @Generated
   public float getAscent() {
      return this.ascent;
   }

   @Generated
   public float getLineHeight() {
      return this.lineHeight;
   }

   @Generated
   public Glyph setGlyphData(GlyphData glyphData) {
      this.glyphData = glyphData;
      return this;
   }

   @Generated
   public Glyph setMetrics(FontMetrics fontMetrics) {
      this.metrics = fontMetrics;
      return this;
   }

   @Generated
   public Glyph setAdvance(float floatValue) {
      this.advance = floatValue;
      return this;
   }

   @Generated
   public Glyph setSize(float floatValue) {
      this.size = floatValue;
      return this;
   }

   @Generated
   public Glyph setAscent(float floatValue) {
      this.ascent = floatValue;
      return this;
   }

   @Generated
   public Glyph setLineHeight(float floatValue) {
      this.lineHeight = floatValue;
      return this;
   }
}
