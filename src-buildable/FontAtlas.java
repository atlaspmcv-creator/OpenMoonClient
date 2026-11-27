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
   public String wW() {
      return this.type;
   }

   @Generated
   public float wX() {
      return this.distanceRange;
   }

   @Generated
   public float wP() {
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
   public String wY() {
      return this.yOrigin;
   }

   @Generated
   public FontAtlas aP(String text) {
      this.type = text;
      return this;
   }

   @Generated
   public FontAtlas aR(float floatValue) {
      this.distanceRange = floatValue;
      return this;
   }

   @Generated
   public FontAtlas aS(float floatValue) {
      this.size = floatValue;
      return this;
   }

   @Generated
   public FontAtlas aT(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public FontAtlas aU(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public FontAtlas aQ(String text) {
      this.yOrigin = text;
      return this;
   }
}
