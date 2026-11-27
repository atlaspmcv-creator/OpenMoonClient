import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class FontAtlas {
   @SerializedName("type")
   private String type;
   @SerializedName("distanceRange")
   private float distanceRange;
   @SerializedName("size")
   private float size;
   @SerializedName("width")
   private float width;
   @SerializedName("height")
   private float height;
   @SerializedName("yOrigin")
   private String yOrigin;

   @Generated
   public String getType() {
      return this.type;
   }

   @Generated
   public float getDistanceRange() {
      return this.distanceRange;
   }

   @Generated
   public float getSize() {
      return this.size;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public String getYOrigin() {
      return this.yOrigin;
   }

   @Generated
   public FontAtlas setType(String text) {
      this.type = text;
      return this;
   }

   @Generated
   public FontAtlas setDistanceRange(float floatValue) {
      this.distanceRange = floatValue;
      return this;
   }

   @Generated
   public FontAtlas setSize(float floatValue) {
      this.size = floatValue;
      return this;
   }

   @Generated
   public FontAtlas setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public FontAtlas setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public FontAtlas setYOrigin(String text) {
      this.yOrigin = text;
      return this;
   }
}
