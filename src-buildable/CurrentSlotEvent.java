import lombok.Generated;

public class CurrentSlotEvent extends Event {
   private int slot;

   @Generated
   public CurrentSlotEvent setSlot(int value) {
      this.slot = value;
      return this;
   }

   @Generated
   public int getSlot() {
      return this.slot;
   }

   @Generated
   public CurrentSlotEvent(int value) {
      this.slot = value;
   }
}
