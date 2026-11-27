import com.google.gson.annotations.SerializedName;
import java.util.List;
import lombok.Generated;

public class FontData {
   @SerializedName("atlas")
   private FontAtlas atlas;
   @SerializedName("metrics")
   private FontMetrics metrics;
   @SerializedName("glyphs")
   private List<GlyphData> glyphs;
   @SerializedName("kerning")
   private List<KerningPair> kerning;

   @Generated
   public FontAtlas getAtlas() {
      return this.atlas;
   }

   @Generated
   public FontMetrics getMetrics() {
      return this.metrics;
   }

   @Generated
   public List<GlyphData> getGlyphs() {
      return this.glyphs;
   }

   @Generated
   public List<KerningPair> getKerning() {
      return this.kerning;
   }

   @Generated
   public FontData atlas(FontAtlas fontAtlas) {
      this.atlas = fontAtlas;
      return this;
   }

   @Generated
   public FontData metrics(FontMetrics fontMetrics) {
      this.metrics = fontMetrics;
      return this;
   }

   @Generated
   public FontData glyphs(List<GlyphData> list) {
      this.glyphs = list;
      return this;
   }

   @Generated
   public FontData kerning(List<KerningPair> list) {
      this.kerning = list;
      return this;
   }
}
