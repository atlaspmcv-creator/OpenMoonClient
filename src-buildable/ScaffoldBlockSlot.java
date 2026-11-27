import net.minecraft.item.ItemStack;

public class ScaffoldBlockSlot {
   private ItemStack itemStack;
   private int position;

   public ItemStack itemStack() {
      return this.itemStack;
   }

   public void setItemStack(ItemStack stack) {
      this.itemStack = stack;
   }

   public int getPosition() {
      return this.position;
   }

   public void y(int value) {
      this.position = value;
   }

   public int getStackSize() {
      return this.itemStack != null ? this.itemStack.stackSize : 0;
   }

   public boolean hasItemStack() {
      return this.itemStack != null;
   }
}
