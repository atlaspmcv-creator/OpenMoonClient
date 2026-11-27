import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public interface EntitySorter {
   Minecraft minecraft = Minecraft.getMinecraft();

   Comparator<Entity> getComparator();
}
