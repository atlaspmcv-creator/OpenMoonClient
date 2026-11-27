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
         return !friendStore.canEqual(this) ? false : Arrays.deepEquals(this.getFriends(), friendStore.getFriends());
      }
   }

   @Generated
   protected boolean canEqual(Object object) {
      return object instanceof FriendStore;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      byte byteValue2 = 1;
      return byteValue2 * 59 + Arrays.deepHashCode(this.getFriends());
   }

   @Generated
   @Override
   public String toString() {
      return "FriendStore(friends=" + Arrays.deepToString(this.getFriends()) + ")";
   }

   @Generated
   public Friend[] getFriends() {
      return this.friends;
   }

   @Generated
   public FriendStore friends(Friend[] friendArray) {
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
