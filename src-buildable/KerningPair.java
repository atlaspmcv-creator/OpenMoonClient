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
   public int xf() {
      return this.glyphOne;
   }

   @Generated
   public int xg() {
      return this.glyphTwo;
   }

   @Generated
   public float wO() {
      return this.advance;
   }

   @Generated
   public KerningPair aq(int value) {
      this.glyphOne = value;
      return this;
   }

   @Generated
   public KerningPair ar(int value) {
      this.glyphTwo = value;
      return this;
   }

   @Generated
   public KerningPair ba(float floatValue) {
      this.advance = floatValue;
      return this;
   }
}
