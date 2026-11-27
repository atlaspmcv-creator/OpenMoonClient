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
   public FontAtlas wZ() {
      return this.atlas;
   }

   @Generated
   public FontMetrics wJ() {
      return this.metrics;
   }

   @Generated
   public List<GlyphData> xa() {
      return this.glyphs;
   }

   @Generated
   public List<KerningPair> xb() {
      return this.kerning;
   }

   @Generated
   public FontData a(FontAtlas fontAtlas) {
      this.atlas = fontAtlas;
      return this;
   }

   @Generated
   public FontData b(FontMetrics fontMetrics) {
      this.metrics = fontMetrics;
      return this;
   }

   @Generated
   public FontData e(List<GlyphData> list) {
      this.glyphs = list;
      return this;
   }

   @Generated
   public FontData f(List<KerningPair> list) {
      this.kerning = list;
      return this;
   }
}
