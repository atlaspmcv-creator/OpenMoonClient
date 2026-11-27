import lombok.Generated;

public class CancellableEvent extends Event {
   private boolean cancelled;

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public CancellableEvent setCancelled(boolean flag) {
      this.cancelled = flag;
      return this;
   }
}
