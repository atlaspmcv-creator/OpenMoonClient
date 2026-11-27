import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class DynamicTargetSelector extends TargetSelectionStrategy {
   private EntityLivingBase target;

   public DynamicTargetSelector(KillAura killAura2) {
      super(killAura2);
   }

   @Override
   public void reset() {
      this.target = null;
   }

   @Override
   public EntityLivingBase selectTarget(List<EntityLivingBase> list) {
      List<EntityLivingBase> list2 = list.stream().filter(entity -> entity.hurtResistantTime <= 16).toList();
      boolean flag = this.target == null || this.target.isDead || this.target.hurtResistantTime > 16;
      if (this.target != null && (this.target.isDead || this.target.getDistanceToEntity(minecraft.thePlayer) > this.killAura.getAimReach().getValue())) {
         this.target = null;
      }

      if (!list2.isEmpty() && flag) {
         this.target = list2.stream().min(Comparator.comparingDouble(this::getAngleTo)).orElse(null);
      }

      return this.target;
   }

   private double getAngleTo(EntityLivingBase entity) {
      Vec3 vec = entity.getPositionVector()
         .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
         .subtract(minecraft.thePlayer.getPositionVector().addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0));
      double doubleValue = Math.abs(minecraft.thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
      return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
   }
}
