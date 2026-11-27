package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public class InventoryLargeChest implements ILockableContainer {
   private final String name;
   private final ILockableContainer upperChest;
   private final ILockableContainer lowerChest;

   public InventoryLargeChest(String var1, ILockableContainer var2, ILockableContainer var3) {
      this.name = var1;
      if (var2 == null) {
         var2 = var3;
      }

      if (var3 == null) {
         var3 = var2;
      }

      this.upperChest = var2;
      this.lowerChest = var3;
      if (var2.isLocked()) {
         var3.setLockCode(var2.getLockCode());
      } else if (var3.isLocked()) {
         var2.setLockCode(var3.getLockCode());
      }
   }

   @Override
   public int getSizeInventory() {
      return this.upperChest.agH() + this.lowerChest.agH();
   }

   public boolean isPartOfLargeChest(IInventory var1) {
      return this.upperChest == var1 || this.lowerChest == var1;
   }

   @Override
   public String getName() {
      return this.upperChest.GU() ? this.upperChest.getName() : (this.lowerChest.GU() ? this.lowerChest.getName() : this.name);
   }

   @Override
   public boolean hasCustomName() {
      return this.upperChest.GU() || this.lowerChest.GU();
   }

   @Override
   public IChatComponent getDisplayName() {
      return this.hasCustomName() ? new ChatComponentText(this.getName()) : new ChatComponentTranslation(this.getName());
   }

   @Override
   public ItemStack getStackInSlot(int var1) {
      return var1 >= this.upperChest.agH() ? this.lowerChest.fq(var1 - this.upperChest.agH()) : this.upperChest.fq(var1);
   }

   @Override
   public ItemStack decrStackSize(int var1, int var2) {
      return var1 >= this.upperChest.agH() ? this.lowerChest.aM(var1 - this.upperChest.agH(), var2) : this.upperChest.aM(var1, var2);
   }

   @Override
   public ItemStack removeStackFromSlot(int var1) {
      return var1 >= this.upperChest.agH() ? this.lowerChest.fr(var1 - this.upperChest.agH()) : this.upperChest.fr(var1);
   }

   @Override
   public void setInventorySlotContents(int var1, ItemStack var2) {
      if (var1 >= this.upperChest.agH()) {
         this.lowerChest.e(var1 - this.upperChest.agH(), var2);
      } else {
         this.upperChest.e(var1, var2);
      }
   }

   @Override
   public int getInventoryStackLimit() {
      return this.upperChest.agI();
   }

   @Override
   public void markDirty() {
      this.upperChest.Zv();
      this.lowerChest.Zv();
   }

   @Override
   public boolean isUseableByPlayer(EntityPlayer var1) {
      return this.upperChest.w(var1) && this.lowerChest.w(var1);
   }

   @Override
   public void openInventory(EntityPlayer var1) {
      this.upperChest.x(var1);
      this.lowerChest.x(var1);
   }

   @Override
   public void closeInventory(EntityPlayer var1) {
      this.upperChest.y(var1);
      this.lowerChest.y(var1);
   }

   @Override
   public boolean isItemValidForSlot(int var1, ItemStack var2) {
      return true;
   }

   @Override
   public int getField(int var1) {
      return 0;
   }

   @Override
   public void setField(int var1, int var2) {
   }

   @Override
   public int getFieldCount() {
      return 0;
   }

   @Override
   public boolean isLocked() {
      return this.upperChest.isLocked() || this.lowerChest.isLocked();
   }

   @Override
   public void setLockCode(LockCode var1) {
      this.upperChest.setLockCode(var1);
      this.lowerChest.setLockCode(var1);
   }

   @Override
   public LockCode getLockCode() {
      return this.upperChest.getLockCode();
   }

   @Override
   public String getGuiID() {
      return this.upperChest.GW();
   }

   @Override
   public Container createContainer(InventoryPlayer var1, EntityPlayer var2) {
      return new ContainerChest(var1, this, var2);
   }

   @Override
   public void clear() {
      this.upperChest.clear();
      this.lowerChest.clear();
   }
}
