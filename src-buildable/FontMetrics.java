import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class FontMetrics {
   @SerializedName("emSize")
   private float emSize;
   @SerializedName("lineHeight")
   private float lineHeight;
   @SerializedName("ascender")
   private float ascender;
   @SerializedName("descender")
   private float descender;
   @SerializedName("underlineY")
   private float underlineY;
   @SerializedName("underlineThickness")
   private float underlineThickness;

   public float xh() {
      return this.lineHeight + this.descender + this.underlineY / 2.0F;
   }

   @Generated
   public float xi() {
      return this.emSize;
   }

   @Generated
   public float wR() {
      return this.lineHeight;
   }

   @Generated
   public float xj() {
      return this.ascender;
   }

   @Generated
   public float xk() {
      return this.descender;
   }

   @Generated
   public float xl() {
      return this.underlineY;
   }

   @Generated
   public float xm() {
      return this.underlineThickness;
   }

   @Generated
   public FontMetrics bb(float floatValue) {
      this.emSize = floatValue;
      return this;
   }

   @Generated
   public FontMetrics bc(float floatValue) {
      this.lineHeight = floatValue;
      return this;
   }

   @Generated
   public FontMetrics bd(float floatValue) {
      this.ascender = floatValue;
      return this;
   }

   @Generated
   public FontMetrics be(float floatValue) {
      this.descender = floatValue;
      return this;
   }

   @Generated
   public FontMetrics bf(float floatValue) {
      this.underlineY = floatValue;
      return this;
   }

   @Generated
   public FontMetrics bg(float floatValue) {
      this.underlineThickness = floatValue;
      return this;
   }
}
