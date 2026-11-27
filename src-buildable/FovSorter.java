import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class FovSorter implements EntitySorter {
   @Override
   public Comparator<Entity> getComparator() {
      return Comparator.comparingDouble(entity -> this.fovDistance((EntityLivingBase)entity));
   }

   private double fovDistance(EntityLivingBase entity) {
      Vec3 vec = entity.getPositionVector()
         .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
         .subtract(minecraft.thePlayer.getPositionVector().addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0));
      double doubleValue = Math.abs(minecraft.thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
      return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
   }
}
