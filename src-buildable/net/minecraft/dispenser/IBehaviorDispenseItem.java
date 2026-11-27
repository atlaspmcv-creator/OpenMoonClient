package net.minecraft.dispenser;

import net.minecraft.item.ItemStack;

public interface IBehaviorDispenseItem {
   IBehaviorDispenseItem itemDispenseBehaviorProvider = (var0, var1) -> var1;

   ItemStack dispense(IBlockSource var1, ItemStack var2);
}
