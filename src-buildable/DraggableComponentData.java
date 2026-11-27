import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class DraggableComponentData {
   @SerializedName("ClientboundLocationPacket")
   private float x;
   @SerializedName("ClientboundPitEventsPacket")
   private float y;

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof DraggableComponentData draggableComponentData)) {
         return false;
      } else if (!draggableComponentData.canEqual(this)) {
         return false;
      } else {
         return Float.compare(this.x(), draggableComponentData.x()) != 0 ? false : Float.compare(this.y(), draggableComponentData.y()) == 0;
      }
   }

   @Generated
   protected boolean canEqual(Object object) {
      return object instanceof DraggableComponentData;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + Float.floatToIntBits(this.x());
      return value * 59 + Float.floatToIntBits(this.y());
   }

   @Generated
   @Override
   public String toString() {
      return "DraggableComponentData(x=" + this.x() + ", y=" + this.y() + ")";
   }

   @Generated
   public float x() {
      return this.x;
   }

   @Generated
   public float y() {
      return this.y;
   }

   @Generated
   public DraggableComponentData J(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public DraggableComponentData K(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public DraggableComponentData(float floatValue, float floatValue2) {
      this.x = floatValue;
      this.y = floatValue2;
   }

   @Generated
   public DraggableComponentData() {
   }
}
