import lombok.Generated;
import net.minecraft.entity.Entity;

public class NameTagRenderEvent extends CancellableEvent {
   private final Entity entity;

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public NameTagRenderEvent(Entity entity2) {
      this.entity = entity2;
   }
}
