package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public final class EntitySelectors {
   public static final Predicate<Entity> selectAnything = Entity::isEntityAlive;
   public static final Predicate<Entity> IS_STANDALONE = var0 -> var0.isEntityAlive() && var0.riddenByEntity == null && var0.ridingEntity == null;
   public static final Predicate<Entity> selectInventories = var0 -> var0 instanceof IInventory && var0.isEntityAlive();
   public static final Predicate<Entity> NOT_SPECTATING = var0 -> !(var0 instanceof EntityPlayer) || !((EntityPlayer)var0).isSpectator();

   public static class ArmoredMob implements Predicate<Entity> {
      private final ItemStack armor;

      public ArmoredMob(ItemStack var1) {
         this.armor = var1;
      }

      public boolean apply(Entity var1) {
         if (!var1.isEntityAlive()) {
            return false;
         } else {
            return !(var1 instanceof EntityLivingBase var2)
               ? false
               : var2.getEquipmentInSlot(EntityLiving.getArmorPosition(this.armor)) == null
                  && (var2 instanceof EntityLiving ? ((EntityLiving)var2).canPickUpLoot() : var2 instanceof EntityArmorStand || var2 instanceof EntityPlayer);
         }
      }
   }
}
