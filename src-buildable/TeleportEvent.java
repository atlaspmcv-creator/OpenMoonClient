import lombok.Generated;

public class TeleportEvent extends Event {
   private boolean keepPosition;
   private boolean keepRotation;

   @Generated
   public boolean isKeepPosition() {
      return this.keepPosition;
   }

   @Generated
   public boolean isKeepRotation() {
      return this.keepRotation;
   }

   @Generated
   public TeleportEvent setKeepPosition(boolean flag) {
      this.keepPosition = flag;
      return this;
   }

   @Generated
   public TeleportEvent setKeepRotation(boolean flag) {
      this.keepRotation = flag;
      return this;
   }
}
