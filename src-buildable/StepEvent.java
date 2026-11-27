import lombok.Generated;
import net.minecraft.entity.Entity;

public class StepEvent extends CancellableEvent {
   private final Entity entity;
   private float height;
   private boolean onGround;

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public boolean isOnGround() {
      return this.onGround;
   }

   @Generated
   public StepEvent setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public StepEvent setOnGround(boolean flag) {
      this.onGround = flag;
      return this;
   }

   @Generated
   public StepEvent(Entity entity2, float floatValue, boolean flag) {
      this.entity = entity2;
      this.height = floatValue;
      this.onGround = flag;
   }
}
