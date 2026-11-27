import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class Bounds {
   @SerializedName("left")
   private float left;
   @SerializedName("top")
   private float top;
   @SerializedName("right")
   private float right;
   @SerializedName("bottom")
   private float bottom;

   @Generated
   public float left() {
      return this.left;
   }

   @Generated
   public float top() {
      return this.top;
   }

   @Generated
   public float right() {
      return this.right;
   }

   @Generated
   public float bottom() {
      return this.bottom;
   }

   @Generated
   public Bounds aV(float floatValue) {
      this.left = floatValue;
      return this;
   }

   @Generated
   public Bounds aW(float floatValue) {
      this.top = floatValue;
      return this;
   }

   @Generated
   public Bounds aX(float floatValue) {
      this.right = floatValue;
      return this;
   }

   @Generated
   public Bounds aY(float floatValue) {
      this.bottom = floatValue;
      return this;
   }
}
