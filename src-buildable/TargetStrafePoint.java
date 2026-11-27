import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class TargetStrafePoint {
   private final EntityLivingBase entity;
   private final Vec3 offset;
   private final Vec3 position;
   private final boolean valid;

   public Vec3 getInterpolatedPos() {
      float floatValue = Minecraft.getMinecraft().timer.renderPartialTicks;
      double doubleValue = Render2DUtils.lerp(this.entity.posX, this.entity.prevPosX, floatValue);
      double doubleValue2 = Render2DUtils.lerp(this.entity.posY, this.entity.prevPosY, floatValue);
      double doubleValue3 = Render2DUtils.lerp(this.entity.posZ, this.entity.prevPosZ, floatValue);
      Vec3 vec = new Vec3(doubleValue, doubleValue2, doubleValue3);
      return vec.add(this.offset);
   }

   @Generated
   public EntityLivingBase getEntity() {
      return this.entity;
   }

   @Generated
   public Vec3 getOffset() {
      return this.offset;
   }

   @Generated
   public Vec3 getPosition() {
      return this.position;
   }

   @Generated
   public boolean isValid() {
      return this.valid;
   }

   @Generated
   public TargetStrafePoint(EntityLivingBase entity2, Vec3 vec, Vec3 vec2, boolean flag) {
      this.entity = entity2;
      this.offset = vec;
      this.position = vec2;
      this.valid = flag;
   }
}
