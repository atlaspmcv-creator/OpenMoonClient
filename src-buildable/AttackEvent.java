import lombok.Generated;
import net.minecraft.entity.Entity;

public class AttackEvent extends CancellableEvent {
   private final Entity target;

   @Generated
   public Entity getTarget() {
      return this.target;
   }

   @Generated
   public AttackEvent(Entity entity) {
      this.target = entity;
   }
}
