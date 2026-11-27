package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Team;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAIFindEntityNearestPlayer extends EntityAIBase {
   private static final Logger LOGGER = LogManager.getLogger();
   private final EntityLiving entityLiving;
   private final Predicate<Entity> predicate;
   private final EntityAINearestAttackableTarget.Sorter sorter;
   private EntityLivingBase entityTarget;

   public EntityAIFindEntityNearestPlayer(EntityLiving var1) {
      this.entityLiving = var1;
      if (var1 instanceof EntityCreature) {
         LOGGER.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.predicate = var1x -> {
         if (!(var1x instanceof EntityPlayer)) {
            return false;
         }

         if (((EntityPlayer)var1x).capabilities.disableDamage) {
            return false;
         }

         double var2 = this.maxTargetRange();
         if (var1x.isSneaking()) {
            var2 *= 0.8F;
         }

         if (var1x.isInvisible()) {
            float var4 = ((EntityPlayer)var1x).getArmorVisibility();
            if (var4 < 0.1F) {
               var4 = 0.1F;
            }

            var2 *= 0.7F * var4;
         }

         return !(var1x.getDistanceToEntity(this.entityLiving) > var2)
            && EntityAITarget.isSuitableTarget(this.entityLiving, (EntityLivingBase)var1x, false, true);
      };
      this.sorter = new EntityAINearestAttackableTarget.Sorter(var1);
   }

   @Override
   public boolean shouldExecute() {
      double var1 = this.maxTargetRange();
      List var3 = this.entityLiving
         .worldObj
         .getEntitiesWithinAABB(EntityPlayer.class, this.entityLiving.getEntityBoundingBox().expand(var1, 4.0, var1), this.predicate);
      var3.sort(this.sorter);
      if (var3.isEmpty()) {
         return false;
      }

      this.entityTarget = (EntityLivingBase)var3.get(0);
      return true;
   }

   @Override
   public boolean continueExecuting() {
      EntityLivingBase var1 = this.entityLiving.getAttackTarget();
      if (var1 == null) {
         return false;
      }

      if (!var1.isEntityAlive()) {
         return false;
      }

      if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).capabilities.disableDamage) {
         return false;
      }

      Team var2 = this.entityLiving.getTeam();
      Team var3 = var1.getTeam();
      if (var2 != null && var3 == var2) {
         return false;
      }

      double var4 = this.maxTargetRange();
      return !(this.entityLiving.getDistanceSqToEntity(var1) > var4 * var4)
         && (!(var1 instanceof EntityPlayerMP) || !((EntityPlayerMP)var1).theItemInWorldManager.isCreative());
   }

   @Override
   public void startExecuting() {
      this.entityLiving.setAttackTarget(this.entityTarget);
      super.startExecuting();
   }

   @Override
   public void resetTask() {
      this.entityLiving.setAttackTarget(null);
      super.startExecuting();
   }

   protected double maxTargetRange() {
      IAttributeInstance var1 = this.entityLiving.getEntityAttribute(SharedMonsterAttributes.followRange);
      return var1 == null ? 16.0 : var1.getAttributeValue();
   }
}
