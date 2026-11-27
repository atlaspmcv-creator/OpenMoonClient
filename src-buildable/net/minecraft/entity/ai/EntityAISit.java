package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAISit extends EntityAIBase {
   private final EntityTameable theEntity;
   private boolean isSitting;

   public EntityAISit(EntityTameable var1) {
      this.theEntity = var1;
      this.setMutexBits(5);
   }

   @Override
   public boolean shouldExecute() {
      if (!this.theEntity.isTamed()) {
         return false;
      }

      if (this.theEntity.isInWater()) {
         return false;
      }

      if (!this.theEntity.onGround) {
         return false;
      }

      EntityLivingBase var1 = this.theEntity.getOwner();
      return var1 == null || (!(this.theEntity.getDistanceSqToEntity(var1) < 144.0) || var1.getAITarget() == null) && this.isSitting;
   }

   @Override
   public void startExecuting() {
      this.theEntity.getNavigator().clearPathEntity();
      this.theEntity.setSitting(true);
   }

   @Override
   public void resetTask() {
      this.theEntity.setSitting(false);
   }

   public void setSitting(boolean var1) {
      this.isSitting = var1;
   }
}
