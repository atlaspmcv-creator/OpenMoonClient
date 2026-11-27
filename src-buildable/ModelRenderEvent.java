import lombok.Generated;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;

public class ModelRenderEvent extends CancellableEvent {
   private final EntityLivingBase entity;
   private final ModelBase model;
   private final float x;
   private final float y;
   private final float z;
   private final float yaw;
   private final float pitch;
   private final float scale;
   public boolean visible;

   @Generated
   public EntityLivingBase getEntity() {
      return this.entity;
   }

   @Generated
   public ModelBase getModel() {
      return this.model;
   }

   @Generated
   public float getX() {
      return this.x;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   @Generated
   public float getZ() {
      return this.z;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getPitch() {
      return this.pitch;
   }

   @Generated
   public float getScale() {
      return this.scale;
   }

   @Generated
   public boolean isVisible() {
      return this.visible;
   }

   @Generated
   public ModelRenderEvent(EntityLivingBase entity2, ModelBase modelBase, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, boolean flag) {
      this.entity = entity2;
      this.model = modelBase;
      this.x = floatValue;
      this.y = floatValue2;
      this.z = floatValue3;
      this.yaw = floatValue4;
      this.pitch = floatValue5;
      this.scale = floatValue6;
      this.visible = flag;
   }
}
