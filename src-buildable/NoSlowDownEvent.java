import lombok.Generated;

public class NoSlowDownEvent extends CancellableEvent {
   private final NoSlowDownEvent.Cause cause;

   @Generated
   public NoSlowDownEvent.Cause getCause() {
      return this.cause;
   }

   @Generated
   public NoSlowDownEvent(NoSlowDownEvent.Cause cause2) {
      this.cause = cause2;
   }

   public enum Cause {
      SNEAKING,
      SPRINTING,
      ITEM,
      BLOCKS;
   }
}
