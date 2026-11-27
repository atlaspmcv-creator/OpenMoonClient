import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class MoveEvent extends Event {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private double x;
   private double y;
   private double z;
   private float forward;
   private float strafe;
   private float yaw;

   public void setDirection(double doubleValue) {
      this.x = -MathHelper.eS(MoveUtils.getMovementYawFromInput(this.yaw, this.forward, this.strafe)) * doubleValue;
      this.z = MathHelper.cos(MoveUtils.getMovementYawFromInput(this.yaw, this.forward, this.strafe)) * doubleValue;
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double getZ() {
      return this.z;
   }

   @Generated
   public float getForward() {
      return this.forward;
   }

   @Generated
   public float getStrafe() {
      return this.strafe;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public MoveEvent setX(double doubleValue) {
      this.x = doubleValue;
      return this;
   }

   @Generated
   public MoveEvent setY(double doubleValue) {
      this.y = doubleValue;
      return this;
   }

   @Generated
   public MoveEvent setZ(double doubleValue) {
      this.z = doubleValue;
      return this;
   }

   @Generated
   public MoveEvent setForward(float floatValue) {
      this.forward = floatValue;
      return this;
   }

   @Generated
   public MoveEvent setStrafe(float floatValue) {
      this.strafe = floatValue;
      return this;
   }

   @Generated
   public MoveEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public MoveEvent(double doubleValue, double doubleValue2, double doubleValue3, float floatValue, float floatValue2, float floatValue3) {
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
      this.forward = floatValue;
      this.strafe = floatValue2;
      this.yaw = floatValue3;
   }
}
