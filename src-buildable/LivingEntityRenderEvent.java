import lombok.Generated;
import net.minecraft.entity.Entity;

public class LivingEntityRenderEvent extends CancellableEvent {
   private final Entity entity;
   private boolean riding;
   private boolean baby;

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public boolean isRiding() {
      return this.riding;
   }

   @Generated
   public boolean isBaby() {
      return this.baby;
   }

   @Generated
   public LivingEntityRenderEvent setRiding(boolean flag) {
      this.riding = flag;
      return this;
   }

   @Generated
   public LivingEntityRenderEvent setBaby(boolean flag) {
      this.baby = flag;
      return this;
   }

   @Generated
   public LivingEntityRenderEvent(Entity entity2, boolean flag, boolean flag2) {
      this.entity = entity2;
      this.riding = flag;
      this.baby = flag2;
   }
}
