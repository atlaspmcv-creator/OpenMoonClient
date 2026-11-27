import net.minecraft.entity.Entity;

public interface TargetFilter {
   boolean matches(Entity entity);

   String getLabel(Entity entity);
}
