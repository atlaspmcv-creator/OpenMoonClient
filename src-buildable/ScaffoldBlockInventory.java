import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ScaffoldBlockInventory {
   private final Minecraft minecraft = Minecraft.getMinecraft();
   private int lastSlot = 0;
   private int blockCount = 0;

   @Deprecated
   public void onEnable() {
   }

   @Deprecated
   public void onDisable() {
   }

   @Deprecated
   public boolean hasBlocks() {
      return this.blockCount > 0;
   }

   public void selectSlot(int value) {
      if (value >= 0 && value <= 8) {
         this.minecraft.thePlayer.inventory.currentItem = value;
      }
   }

   @Deprecated
   public void x(int value) {
   }

   @Deprecated
   public void reset() {
   }

   public boolean hasBlockInHotbar() {
      for (int value = 0; value <= 8; value++) {
         ItemStack stack = this.minecraft.thePlayer.inventory.getStackInSlot(value);
         if (this.isBlockStack(stack)) {
            return true;
         }
      }

      return false;
   }

   public ScaffoldBlockSlot findBlockSlot() {
      ScaffoldBlockSlot scaffoldBlockSlot = new ScaffoldBlockSlot();
      InventoryLayoutSetting inventoryLayoutSetting = Settings.getInventory().getLayout();

      for (int value = 0; value < 9; value++) {
         if (inventoryLayoutSetting.getSlot(value) == InventoryItemType.BLOCKS) {
            ItemStack stack = this.minecraft.thePlayer.inventory.getStackInSlot(value);
            if (this.isBlockStack(stack)) {
               scaffoldBlockSlot.setItemStack(stack);
               scaffoldBlockSlot.y(value);
               return scaffoldBlockSlot;
            }
         }
      }

      for (int value2 = 0; value2 <= 8; value2++) {
         ItemStack stack2 = this.minecraft.thePlayer.inventory.getStackInSlot(value2);
         if (this.isBlockStack(stack2)) {
            scaffoldBlockSlot.setItemStack(stack2);
            scaffoldBlockSlot.y(value2);
            break;
         }
      }

      return scaffoldBlockSlot;
   }

   public boolean isBlockStack(ItemStack stack) {
      if (stack != null && stack.getItem() instanceof ItemBlock) {
         Block block = ((ItemBlock)stack.getItem()).getBlock();
         return MoonScaffoldBlockUtil.isPlaceableBlock(block);
      } else {
         return false;
      }
   }
}
