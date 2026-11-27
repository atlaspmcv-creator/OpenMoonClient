import lombok.Generated;

public class CurrentItemEvent extends Event {
   private int currentItem;

   @Generated
   public int getCurrentItem() {
      return this.currentItem;
   }

   @Generated
   public CurrentItemEvent setCurrentItem(int value) {
      this.currentItem = value;
      return this;
   }

   @Generated
   public CurrentItemEvent(int value) {
      this.currentItem = value;
   }
}
