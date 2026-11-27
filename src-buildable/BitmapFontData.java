import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class BitmapFontData {
   @SerializedName("chars")
   private GlyphMetrics[] chars;

   @Generated
   public GlyphMetrics[] getChars() {
      return this.chars;
   }

   @Generated
   public BitmapFontData setChars(GlyphMetrics[] glyphMetricsArray) {
      this.chars = glyphMetricsArray;
      return this;
   }
}
