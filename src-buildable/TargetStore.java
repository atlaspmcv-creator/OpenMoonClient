import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import lombok.Generated;

public class TargetStore {
   @SerializedName("targets")
   private Target[] targets;

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof TargetStore targetStore)) {
         return false;
      } else {
         return !targetStore.b(this) ? false : Arrays.deepEquals(this.zN(), targetStore.zN());
      }
   }

   @Generated
   protected boolean b(Object object) {
      return object instanceof TargetStore;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      byte byteValue2 = 1;
      return byteValue2 * 59 + Arrays.deepHashCode(this.zN());
   }

   @Generated
   @Override
   public String toString() {
      return "TargetStore(targets=" + Arrays.deepToString(this.zN()) + ")";
   }

   @Generated
   public Target[] zN() {
      return this.targets;
   }

   @Generated
   public TargetStore a(Target[] targetArray) {
      this.targets = targetArray;
      return this;
   }

   @Generated
   public TargetStore() {
   }

   @Generated
   public TargetStore(Target[] targetArray) {
      this.targets = targetArray;
   }
}
