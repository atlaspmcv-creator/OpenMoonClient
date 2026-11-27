import com.mojang.authlib.GameProfile;
import lombok.Generated;

public class PlayerInfoEvent extends Event {
   private GameProfile gameProfile;
   private long timestamp;

   @Generated
   public GameProfile getGameProfile() {
      return this.gameProfile;
   }

   @Generated
   public long getTimestamp() {
      return this.timestamp;
   }

   @Generated
   public PlayerInfoEvent(GameProfile gameProfile2, long longValue) {
      this.gameProfile = gameProfile2;
      this.timestamp = longValue;
   }
}
