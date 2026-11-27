import java.util.Comparator;
import net.minecraft.entity.Entity;

public class DistanceSorter implements EntitySorter {
   @Override
   public Comparator<Entity> getComparator() {
      return Comparator.comparingDouble(entity -> minecraft.thePlayer.getDistanceToEntity(entity));
   }
}
