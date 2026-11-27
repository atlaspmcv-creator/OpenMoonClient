import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class HealthSorter implements EntitySorter {
   @Override
   public Comparator<Entity> getComparator() {
      return Comparator.comparingDouble(entity -> ((EntityLivingBase)entity).getHealth());
   }
}
