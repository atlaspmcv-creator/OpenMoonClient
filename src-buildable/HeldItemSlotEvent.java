import lombok.Generated;

public class HeldItemSlotEvent extends Event {
   int currentItem;

   @Generated
   public HeldItemSlotEvent setCurrentItem(int value) {
      this.currentItem = value;
      return this;
   }

   @Generated
   public int getCurrentItem() {
      return this.currentItem;
   }

   @Generated
   public HeldItemSlotEvent(int value) {
      this.currentItem = value;
   }
}
