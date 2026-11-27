import com.moon.scripting.api.functions.InventoryFunctions;
import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import com.moon.scripting.api.types.Potion;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;

public class InventoryFunctionsLua implements InventoryFunctions {
   private static final Minecraft minecraft = Minecraft.getMinecraft();

   public void drop(int value, boolean flag) {
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, value, flag ? 1 : 0, 4, minecraft.thePlayer);
   }

   public void shift(int value) {
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, value, 0, 1, minecraft.thePlayer);
   }

   public void swap(int value, int value2) {
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, value, value2, 2, minecraft.thePlayer);
   }

   public void window_click(int value, int value2, int value3, int value4) {
      minecraft.playerController.windowClick(value, value2, value3, value4, minecraft.thePlayer);
   }

   public Item get_item_in_window(int value, int value2) {
      if (minecraft.thePlayer == null) {
         return null;
      }

      Object object = null;
      if (value == minecraft.thePlayer.inventoryContainer.windowId) {
         return this.get_item(value2);
      }

      if (value == this.upper_container_id()) {
         if (!(minecraft.currentScreen instanceof GuiChest guiChest)) {
            return null;
         } else {
            object = guiChest.inventorySlots;
            if (object == null) {
               return null;
            }

            ItemStack stack = ((Container)object).inventoryItemStacks.get(value2);
            if (stack == null) {
               return null;
            }

            net.minecraft.item.Item item = stack.getItem();
            Item item2 = new Item();
            item2.name = item.getUnlocalizedName();
            item2.display_name = stack.getDisplayName();
            item2.max_stack_size = item.getItemStackLimit();
            item2.max_damage = item.getMaxDamage();
            item2.stack_size = stack.stackSize;
            item2.damage = stack.alz();
            item2.potions = new Potion[0];
            item2.solid = false;
            if (stack.getItem() != null) {
               if (stack.getItem() instanceof ItemBlock itemBlock) {
                  item2.solid = itemBlock.getBlock().getMaterial().isSolid();
               }

               if (stack.getItem() instanceof ItemPotion itemPotion) {
                  List list = itemPotion.getEffects(stack);
                  ArrayList list2 = new ArrayList();

                  for (PotionEffect potionEffect : (Iterable<PotionEffect>)list) {
                     net.minecraft.potion.Potion potion = net.minecraft.potion.Potion.potionTypes[potionEffect.getPotionID()];
                     Potion potion2 = new Potion();
                     potion2.id = potionEffect.getPotionID();
                     potion2.amplifier = potionEffect.getAmplifier();
                     potion2.duration = potionEffect.getDuration();
                     potion2.color = potion.getLiquidColor();
                     potion2.name = potion.getName();
                     potion2.bad_effect = potion.isBadEffect();
                     list2.add(potion2);
                  }

                  item2.potions = (Potion[])list2.toArray(new Potion[0]);
               }
            }

            NBTTagList nBTTagList = stack.getEnchantmentTagList();
            if (nBTTagList != null) {
               int value3 = nBTTagList.tagCount();
               Enchantment[] enchantmentArray = new Enchantment[value3];

               for (int value4 = 0; value4 < value3; value4++) {
                  Enchantment enchantment = new Enchantment();
                  NBTTagCompound nBTTagCompound = nBTTagList.getCompoundTagAt(value4);
                  short shortValue = nBTTagCompound.getShort("id");
                  short shortValue2 = nBTTagCompound.getShort("lvl");
                  enchantment.id = shortValue;
                  enchantment.level = shortValue2;
                  enchantmentArray[value4] = enchantment;
               }

               item2.enchantments = enchantmentArray;
            }

            return item2;
         }
      } else {
         return this.get_item(value2);
      }
   }

   public Item get_item(int value) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.inventory != null) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value);
         if (stack == null) {
            return null;
         }

         net.minecraft.item.Item item = stack.getItem();
         Item item2 = new Item();
         item2.name = item.getUnlocalizedName();
         item2.display_name = stack.getDisplayName();
         item2.max_stack_size = item.getItemStackLimit();
         item2.max_damage = item.getMaxDamage();
         item2.stack_size = stack.stackSize;
         item2.damage = stack.alz();
         item2.potions = new Potion[0];
         item2.solid = false;
         if (stack.getItem() != null) {
            if (stack.getItem() instanceof ItemBlock itemBlock) {
               item2.solid = itemBlock.getBlock().getMaterial().isSolid();
            }

            if (stack.getItem() instanceof ItemPotion itemPotion) {
               List list = itemPotion.getEffects(stack);
               ArrayList list2 = new ArrayList();

               for (PotionEffect potionEffect : (Iterable<PotionEffect>)list) {
                  net.minecraft.potion.Potion potion = net.minecraft.potion.Potion.potionTypes[potionEffect.getPotionID()];
                  Potion potion2 = new Potion();
                  potion2.id = potionEffect.getPotionID();
                  potion2.amplifier = potionEffect.getAmplifier();
                  potion2.duration = potionEffect.getDuration();
                  potion2.color = potion.getLiquidColor();
                  potion2.name = potion.getName();
                  potion2.bad_effect = potion.isBadEffect();
                  list2.add(potion2);
               }

               item2.potions = (Potion[])list2.toArray(new Potion[0]);
            }
         }

         NBTTagList nBTTagList = stack.getEnchantmentTagList();
         if (nBTTagList != null) {
            int value2 = nBTTagList.tagCount();
            Enchantment[] enchantmentArray = new Enchantment[value2];

            for (int value3 = 0; value3 < value2; value3++) {
               Enchantment enchantment = new Enchantment();
               NBTTagCompound nBTTagCompound = nBTTagList.getCompoundTagAt(value3);
               short shortValue = nBTTagCompound.getShort("id");
               short shortValue2 = nBTTagCompound.getShort("lvl");
               enchantment.id = shortValue;
               enchantment.level = shortValue2;
               enchantmentArray[value3] = enchantment;
            }

            item2.enchantments = enchantmentArray;
         }

         return item2;
      } else {
         return null;
      }
   }

   public double get_damage_reduction(int value) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.inventory != null) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value);
         if (stack == null) {
            return 0.0;
         }

         if (!(stack.getItem() instanceof ItemArmor)) {
            return -1.0;
         }

         float floatValue = ((ItemArmor)stack.getItem()).damageReduceAmount;
         Map map = EnchantmentHelper.getEnchantments(stack);
         if (map.containsKey(net.minecraft.enchantment.Enchantment.protection.effectId)) {
            int value2 = (Integer)map.get(net.minecraft.enchantment.Enchantment.protection.effectId);
            floatValue += net.minecraft.enchantment.Enchantment.protection.calcModifierDamage(value2, DamageSource.generic);
         }

         return floatValue;
      } else {
         return 0.0;
      }
   }

   public double get_damage_amount(int value) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.inventory != null) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value);
         if (stack == null) {
            return 0.0;
         } else {
            return stack.getItem() instanceof ItemTool itemTool ? itemTool.getToolMaterial().getDamageVsEntity() + this.calculateEnchantmentScore(stack) : 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public double get_harvest_level(int value) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.inventory != null) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value);
         if (stack == null) {
            return 0.0;
         } else {
            return stack.getItem() instanceof ItemTool itemTool ? itemTool.getToolMaterial().getHarvestLevel() + this.calculateEnchantmentScore(stack) : 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public int upper_container_id() {
      return minecraft.currentScreen instanceof GuiChest guiChest ? guiChest.inventorySlots.windowId : 0;
   }

   public int lower_container_id() {
      return this.player_inventory_id();
   }

   public int player_inventory_id() {
      return minecraft.thePlayer != null && minecraft.thePlayer.inventoryContainer != null ? minecraft.thePlayer.inventoryContainer.windowId : 0;
   }

   public String current_inventory() {
      GuiScreen guiScreen = minecraft.currentScreen;
      if (guiScreen == null) {
         return null;
      }

      if (guiScreen instanceof GuiChest) {
         return "chest";
      }

      if (guiScreen instanceof GuiBeacon) {
         return "beacon";
      }

      if (guiScreen instanceof GuiMerchant) {
         return "merchant";
      }

      if (guiScreen instanceof GuiHopper) {
         return "hopper";
      }

      if (guiScreen instanceof GuiFurnace) {
         return "furnace";
      }

      if (guiScreen instanceof GuiDispenser) {
         return "dispenser";
      }

      if (guiScreen instanceof GuiCrafting) {
         return "crafting";
      }

      if (guiScreen instanceof GuiContainer guiContainer) {
         Container container = guiContainer.inventorySlots;
         if (container instanceof ContainerRepair) {
            return "anvil";
         }

         if (container instanceof ContainerPlayer) {
            return "inventory";
         }
      }

      return null;
   }

   private double calculateEnchantmentScore(ItemStack stack) {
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
}
