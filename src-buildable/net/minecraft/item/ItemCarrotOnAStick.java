package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemCarrotOnAStick extends Item {
   public ItemCarrotOnAStick() {
      this.setCreativeTab(CreativeTabs.tabTransport);
      this.setMaxStackSize(1);
      this.setMaxDamage(25);
   }

   @Override
   public boolean isFull3D() {
      return true;
   }

   @Override
   public boolean shouldRotateAroundWhenRendering() {
      return true;
   }

   @Override
   public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
      if (var3.isRiding()
         && var3.ridingEntity instanceof EntityPig var4
         && var4.getAIControlledByPlayer().isControlledByPlayer()
         && var1.getMaxDamage() - var1.getMetadata() >= 7) {
         var4.getAIControlledByPlayer().boostSpeed();
         var1.damageItem(7, var3);
         if (var1.stackSize == 0) {
            ItemStack var6 = new ItemStack(Items.fishing_rod);
            var6.setTagCompound(var1.getTagCompound());
            return var6;
         }
      }

      var3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
      return var1;
   }
}
