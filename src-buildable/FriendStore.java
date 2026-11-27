import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import lombok.Generated;

public class FriendStore {
   @SerializedName("friends")
   private Friend[] friends;

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof FriendStore friendStore)) {
         return false;
      } else {
         return !friendStore.b(this) ? false : Arrays.deepEquals(this.dV(), friendStore.dV());
      }
   }

   @Generated
   protected boolean b(Object object) {
      return object instanceof FriendStore;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      byte byteValue2 = 1;
      return byteValue2 * 59 + Arrays.deepHashCode(this.dV());
   }

   @Generated
   @Override
   public String toString() {
      return "FriendStore(friends=" + Arrays.deepToString(this.dV()) + ")";
   }

   @Generated
   public Friend[] dV() {
      return this.friends;
   }

   @Generated
   public FriendStore a(Friend[] friendArray) {
      this.friends = friendArray;
      return this;
   }

   @Generated
   public FriendStore() {
   }

   @Generated
   public FriendStore(Friend[] friendArray) {
      this.friends = friendArray;
   }
}
