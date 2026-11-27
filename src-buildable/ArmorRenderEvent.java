import lombok.Generated;
import net.minecraft.entity.EntityLivingBase;

public class ArmorRenderEvent extends CancellableEvent {
   private final EntityLivingBase entity;

   @Generated
   public EntityLivingBase getEntity() {
      return this.entity;
   }

   @Generated
   public ArmorRenderEvent(EntityLivingBase entity2) {
      this.entity = entity2;
   }
}
