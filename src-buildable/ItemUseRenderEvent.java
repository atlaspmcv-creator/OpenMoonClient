import lombok.Generated;

public class ItemUseRenderEvent extends Event {
   private boolean cancel;

   @Generated
   public boolean isCancelled() {
      return this.cancel;
   }

   @Generated
   public ItemUseRenderEvent setCancelled(boolean flag) {
      this.cancel = flag;
      return this;
   }
}
