import lombok.Generated;

public class SlotChangeEvent extends CancellableEvent {
   private int slot;

   @Generated
   public SlotChangeEvent setSlot(int value) {
      this.slot = value;
      return this;
   }

   @Generated
   public int getSlot() {
      return this.slot;
   }

   @Generated
   public SlotChangeEvent(int value) {
      this.slot = value;
   }
}
