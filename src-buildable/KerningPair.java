import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class KerningPair {
   @SerializedName("unicode1")
   private int glyphOne;
   @SerializedName("unicode2")
   private int glyphTwo;
   @SerializedName("advance")
   private float advance;

   @Generated
   public int getGlyphOne() {
      return this.glyphOne;
   }

   @Generated
   public int getGlyphTwo() {
      return this.glyphTwo;
   }

   @Generated
   public float getAdvance() {
      return this.advance;
   }

   @Generated
   public KerningPair setGlyphOne(int value) {
      this.glyphOne = value;
      return this;
   }

   @Generated
   public KerningPair setGlyphTwo(int value) {
      this.glyphTwo = value;
      return this;
   }

   @Generated
   public KerningPair setAdvance(float floatValue) {
      this.advance = floatValue;
      return this;
   }
}
