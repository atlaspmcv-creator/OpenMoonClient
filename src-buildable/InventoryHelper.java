import java.util.ArrayList;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;

public class InventoryHelper {
   private static final int inventorySize = 36;
   private final InventoryManager inventoryManager;
   private final Minecraft minecraft;

   public InventoryHelper(InventoryManager inventoryManager2) {
      this.inventoryManager = inventoryManager2;
      this.minecraft = Minecraft.getMinecraft();
   }

   public int findPotionSlot(int value) {
      for (int value2 = 0; value2 <= 35; value2++) {
         ItemStack[] stackArray = this.minecraft.thePlayer.inventory.mainInventory;
         if (stackArray[value2] != null) {
            ItemStack stack = stackArray[value2];
            if (stack.getItem() instanceof ItemPotion itemPotion && itemPotion.getEffects(stack) != null) {
               for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                  if (potionEffect.getPotionID() == value) {
                     return value2;
                  }
               }
            }
         }
      }

      return -1;
   }

   public int getPreferredHotbarSlot(InventoryItemType inventoryItemType) {
      InventoryLayoutSetting inventoryLayoutSetting = this.getLayout();
      int value = inventoryLayoutSetting.hotbarIndex(inventoryItemType);
      if (value == -1) {
         value = inventoryLayoutSetting.firstEmptyHotbarSlot();
      }

      return value == -1 ? 8 : value;
   }

   public double getItemScore(InventoryItemType inventoryItemType, ItemStack stack) {
      Item item = stack.getItem();

      return switch (inventoryItemType) {
         case SWORD -> (item instanceof ItemSword itemSword ? itemSword.getDamageVsEntity() : 0.0F) + this.getEnchantmentScore(stack);
         case PICKAXE, AXE, SHOVEL -> (item instanceof ItemTool itemTool ? itemTool.getToolMaterial().getHarvestLevel() : 0) + this.getEnchantmentScore(stack);
         case BOW, FISHING_ROD -> this.getEnchantmentScore(stack);
         default -> stack.stackSize;
      };
   }

   public Slot findBestSlot(InventoryItemType inventoryItemType) {
      Slot slot = null;
      double doubleValue = 0.0;

      for (Slot slot2 : this.getSlots()) {
         ItemStack stack = slot2.getStack();
         if (inventoryItemType.matches(stack) && !this.isIgnoredItem(stack)) {
            double doubleValue2 = this.getItemScore(inventoryItemType, stack);
            if (slot == null || doubleValue2 > doubleValue || doubleValue2 == doubleValue && this.isAssignedSlot(slot2, inventoryItemType) && !this.isAssignedSlot(slot, inventoryItemType)) {
               slot = slot2;
               doubleValue = doubleValue2;
            }
         }
      }

      return slot;
   }

   public boolean sortNextSlot() {
      InventoryLayoutSetting inventoryLayoutSetting = this.getLayout();
      InventoryPlayer inventoryPlayer = this.minecraft.thePlayer.inventory;

      for (int value = 0; value < 36; value++) {
         InventoryItemType inventoryItemType = inventoryLayoutSetting.getSlot(value);
         if (inventoryItemType != null) {
            ItemStack stack = inventoryPlayer.getStackInSlot(value);
            if (!this.isIgnoredItem(stack)) {
               int value2 = inventoryItemType.unique() ? this.findBestInventorySlot(inventoryItemType) : this.findBestOtherSlot(inventoryItemType, value);
               if (value2 != -1 && value2 != value && (!inventoryItemType.matches(stack) || !(this.getItemScore(inventoryItemType, stack) >= this.getItemScore(inventoryItemType, inventoryPlayer.getStackInSlot(value2))))) {
                  this.swapSlots(value2, value);
                  return true;
               }
            }
         }
      }

      return false;
   }

   private int findBestInventorySlot(InventoryItemType inventoryItemType) {
      InventoryLayoutSetting inventoryLayoutSetting = this.getLayout();
      InventoryPlayer inventoryPlayer = this.minecraft.thePlayer.inventory;
      int value = -1;
      double doubleValue = 0.0;

      for (int value2 = 0; value2 < 36; value2++) {
         ItemStack stack = inventoryPlayer.getStackInSlot(value2);
         if (inventoryItemType.matches(stack) && !this.isIgnoredItem(stack)) {
            double doubleValue2 = this.getItemScore(inventoryItemType, stack);
            if (value == -1 || doubleValue2 > doubleValue || doubleValue2 == doubleValue && inventoryLayoutSetting.getSlot(value2) == inventoryItemType && inventoryLayoutSetting.getSlot(value) != inventoryItemType) {
               value = value2;
               doubleValue = doubleValue2;
            }
         }
      }

      return value;
   }

   private int findBestOtherSlot(InventoryItemType inventoryItemType, int value) {
      InventoryLayoutSetting inventoryLayoutSetting = this.getLayout();
      InventoryPlayer inventoryPlayer = this.minecraft.thePlayer.inventory;
      int value2 = -1;
      double doubleValue = 0.0;
      boolean flag = value < 9;

      for (int value3 = 0; value3 < 36; value3++) {
         boolean flag2 = inventoryLayoutSetting.getSlot(value3) == inventoryItemType;
         if (value3 != value && (!flag2 || flag && value3 >= 9)) {
            ItemStack stack = inventoryPlayer.getStackInSlot(value3);
            if (inventoryItemType.matches(stack) && !this.isIgnoredItem(stack)) {
               double doubleValue2 = this.getItemScore(inventoryItemType, stack);
               if (value2 == -1 || doubleValue2 > doubleValue || doubleValue2 == doubleValue && !flag2 && inventoryLayoutSetting.getSlot(value2) == inventoryItemType) {
                  value2 = value3;
                  doubleValue = doubleValue2;
               }
            }
         }
      }

      return value2;
   }

   private boolean isIgnoredItem(ItemStack stack) {
      return stack != null && this.inventoryManager.ignoreCustomDisplayNames.getValue() && stack.alH() && !(stack.getItem() instanceof ItemPotion);
   }

   private boolean isAssignedSlot(Slot slot, InventoryItemType inventoryItemType) {
      return slot.inventory == this.minecraft.thePlayer.inventory && slot.getSlotIndex() < 36 && this.getLayout().getSlot(slot.getSlotIndex()) == inventoryItemType;
   }

   private InventoryLayoutSetting getLayout() {
      return Settings.getInventory().getLayout();
   }

   public int findArmorSlot(int value) {
      double doubleValue = Double.NaN;
      byte byteValue = -1;

      for (Slot slot : this.getSlots()) {
         ItemStack stack = slot.getStack();
         if (stack != null && stack.getItem() instanceof ItemArmor itemArmor && itemArmor.armorType == value) {
            double doubleValue2 = this.getArmorScore(stack);
            if (Double.isNaN(doubleValue) || !(doubleValue2 <= doubleValue) || doubleValue2 == doubleValue && slot.slotNumber == value + 5) {
               byteValue = (byte)(slot.slotNumber != value + 5 ? slot.slotNumber : -1);
               doubleValue = doubleValue2;
            }
         }
      }

      return byteValue;
   }

   private double getArmorScore(ItemStack stack) {
      if (!(stack.getItem() instanceof ItemArmor)) {
         return -1.0;
      }

      float floatValue = ((ItemArmor)stack.getItem()).damageReduceAmount;
      Map map = EnchantmentHelper.getEnchantments(stack);
      if (map.containsKey(Enchantment.protection.effectId)) {
         int value = (Integer)map.get(Enchantment.protection.effectId);
         floatValue += Enchantment.protection.calcModifierDamage(value, DamageSource.generic);
      }

      return floatValue;
   }

   public int findSoupSlot() {
      for (int value = 0; value <= 35; value++) {
         if (this.minecraft.thePlayer != null && this.minecraft.theWorld != null && this.minecraft.thePlayer.inventory.mainInventory[value] != null) {
            ItemStack stack = this.minecraft.thePlayer.inventory.mainInventory[value];
            Item item = stack.getItem();
            if (item instanceof ItemSoup) {
               return value;
            }
         }
      }

      return -1;
   }

   private int countItems(InventoryItemType inventoryItemType) {
      int value = 0;

      for (int value2 = 0; value2 < 36; value2++) {
         ItemStack stack = this.minecraft.thePlayer.inventory.getStackInSlot(value2);
         if (inventoryItemType.matches(stack) && !this.isIgnoredItem(stack)) {
            value += stack.stackSize;
         }
      }

      return value;
   }

   private boolean hasExcessItems(Slot slot, InventoryItemType inventoryItemType, int value) {
      return this.countItems(inventoryItemType) > this.getLayout().indexesOf(inventoryItemType).size() * value && !this.isAssignedSlot(slot, inventoryItemType);
   }

   public int findDropSlot() {
      for (Slot slot : this.getSlots()) {
         if (this.shouldDrop(slot)) {
            return slot.slotNumber;
         }
      }

      return -1;
   }

   public boolean shouldDrop(Slot slot) {
      ItemStack stack = slot.getStack();
      if (stack == null) {
         return false;
      } else if (this.isIgnoredItem(stack)) {
         return false;
      } else {
         Item item = stack.getItem();
         InventoryItemType inventoryItemType = InventoryItemType.fromItemStack(stack);
         if (inventoryItemType != null && this.isManagedType(inventoryItemType)) {
            return slot != this.findBestSlot(inventoryItemType);
         } else if (item instanceof ItemArmor itemArmor) {
            int value = this.findArmorSlot(itemArmor.armorType);
            return slot.slotNumber != value && (value != -1 || slot.slotNumber != itemArmor.armorType + 5);
         } else if (!(item instanceof ItemPotion itemPotion)) {
            if (inventoryItemType == InventoryItemType.BLOCKS) {
               return this.hasExcessItems(slot, inventoryItemType, 64);
            }

            if (inventoryItemType == InventoryItemType.WATER_BUCKET || inventoryItemType == InventoryItemType.LAVA_BUCKET) {
               return this.hasExcessItems(slot, inventoryItemType, 1);
            }

            if (item instanceof ItemBlock && ((ItemBlock)item).getBlock().isFullBlock()) {
               return false;
            }

            if (!(item instanceof ItemFood) && !(item instanceof ItemExpBottle)) {
               switch (Item.getIdFromItem(item)) {
                  case 262:
                  case 263:
                  case 264:
                  case 265:
                  case 266:
                  case 280:
                  case 325:
                  case 368:
                  case 369:
                  case 370:
                  case 378:
                  case 388:
                  case 399:
                     return false;
                  default:
                     return true;
               }
            } else {
               return false;
            }
         } else {
            for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
               if (potionEffect != null && (Potion.potionTypes[potionEffect.getPotionID()].isBadEffect() || potionEffect.getPotionID() == 12)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private boolean isManagedType(InventoryItemType inventoryItemType) {
      return switch (inventoryItemType) {
         case SWORD -> true;
         case PICKAXE, AXE, SHOVEL, BOW, FISHING_ROD -> this.getLayout().contains(inventoryItemType);
         default -> false;
      };
   }

   private ArrayList<Slot> getSlots() {
      ArrayList list = new ArrayList<>(this.minecraft.thePlayer.inventoryContainer.inventorySlots);
      if (this.minecraft.thePlayer.openContainer != null) {
         list.removeIf(object -> this.minecraft.thePlayer.openContainer.inventorySlots.contains(object));
         list.addAll(this.minecraft.thePlayer.openContainer.inventorySlots);
      }

      return list;
   }

   private double getEnchantmentScore(ItemStack stack) {
      if (stack != null && stack.isItemEnchanted()) {
         NBTTagList nBTTagList = stack.getEnchantmentTagList();
         if (nBTTagList == null) {
            return 0.0;
         }

         double doubleValue = 0.0;

         for (int value = 0; value < nBTTagList.tagCount(); value++) {
            NBTTagCompound nBTTagCompound = nBTTagList.getCompoundTagAt(value);
            short shortValue = nBTTagCompound.getShort("lvl");
            switch (nBTTagCompound.getShort("id")) {
               case 0:
                  doubleValue += shortValue;
                  break;
               case 16:
                  doubleValue += 1.25 * shortValue;
                  break;
               case 20:
                  doubleValue += 0.5 * shortValue;
                  break;
               default:
                  doubleValue += 0.2 * shortValue;
            }
         }

         return doubleValue;
      } else {
         return 0.0;
      }
   }

   private static int toContainerIndex(int value) {
      return value < 9 ? 36 + value : value;
   }

   public void swapSlots(int value, int value2) {
      int value3 = this.minecraft.thePlayer.inventoryContainer.windowId;
      this.openSpoofInventory();
      if (value2 < 9) {
         this.windowClick(value3, toContainerIndex(value), value2, 2);
      } else if (value < 9) {
         this.windowClick(value3, toContainerIndex(value2), value, 2);
      } else {
         this.windowClick(value3, value, 0, 0);
         this.windowClick(value3, value2, 0, 0);
         if (this.minecraft.thePlayer.inventory.getItemStack() != null) {
            this.windowClick(value3, value, 0, 0);
         }
      }

      this.closeSpoofInventory();
   }

   private void windowClick(int value, int value2, int value3, int value4) {
      this.minecraft.playerController.windowClick(value, value2, value3, value4, this.minecraft.thePlayer);
   }

   public void swap(int value, int value2) {
      this.swapToHotbar(this.minecraft.thePlayer.inventoryContainer.windowId, value, value2);
   }

   public void shift(int value) {
      this.shiftClick(this.minecraft.thePlayer.inventoryContainer.windowId, value);
   }

   public void drop(int value, boolean flag) {
      this.dropSlot(this.minecraft.thePlayer.inventoryContainer.windowId, value, flag);
   }

   public void dropSlot(int value, int value2, boolean flag) {
      this.openSpoofInventory();
      this.minecraft.playerController.windowClick(value, value2, flag ? 1 : 0, 4, this.minecraft.thePlayer);
      this.closeSpoofInventory();
   }

   public void shiftClick(int value, int value2) {
      this.openSpoofInventory();
      this.minecraft.playerController.windowClick(value, value2, 0, 1, this.minecraft.thePlayer);
      this.closeSpoofInventory();
   }

   public void swapToHotbar(int value, int value2, int value3) {
      this.openSpoofInventory();
      this.minecraft.playerController.windowClick(value, value3, value2, 2, this.minecraft.thePlayer);
      this.closeSpoofInventory();
   }

   private void openSpoofInventory() {
      if (this.inventoryManager.inventoryMode.getValue() == InventoryManager.InventoryMode.SPOOF) {
         this.minecraft.thePlayer.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT));
      }
   }

   private void closeSpoofInventory() {
      if (this.inventoryManager.inventoryMode.getValue() == InventoryManager.InventoryMode.SPOOF) {
         this.minecraft.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(this.minecraft.thePlayer.inventoryContainer.windowId));
      }
   }
}
