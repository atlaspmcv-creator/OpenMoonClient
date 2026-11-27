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

   public float getLineBottom() {
      return this.lineHeight + this.descender + this.underlineY / 2.0F;
   }

   @Generated
   public float getEmSize() {
      return this.emSize;
   }

   @Generated
   public float getLineHeight() {
      return this.lineHeight;
   }

   @Generated
   public float getAscender() {
      return this.ascender;
   }

   @Generated
   public float getDescender() {
      return this.descender;
   }

   @Generated
   public float getUnderlineY() {
      return this.underlineY;
   }

   @Generated
   public float getUnderlineThickness() {
      return this.underlineThickness;
   }

   @Generated
   public FontMetrics setEmSize(float floatValue) {
      this.emSize = floatValue;
      return this;
   }

   @Generated
   public FontMetrics setLineHeight(float floatValue) {
      this.lineHeight = floatValue;
      return this;
   }

   @Generated
   public FontMetrics setAscender(float floatValue) {
      this.ascender = floatValue;
      return this;
   }

   @Generated
   public FontMetrics setDescender(float floatValue) {
      this.descender = floatValue;
      return this;
   }

   @Generated
   public FontMetrics setUnderlineY(float floatValue) {
      this.underlineY = floatValue;
      return this;
   }

   @Generated
   public FontMetrics setUnderlineThickness(float floatValue) {
      this.underlineThickness = floatValue;
      return this;
   }
}
