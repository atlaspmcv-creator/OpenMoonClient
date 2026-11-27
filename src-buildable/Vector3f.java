import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public record Vector3f(float x, float y, float z) {
   private static float PI = (float) Math.PI;
   private static float DEG_TO_RAD = PI / 180.0F;
   public static Vector3f ZEROS = new Vector3f(0.0F, 0.0F, 0.0F);
   public static Vector3f X_AXIS = new Vector3f(1.0F, 0.0F, 0.0F);
   public static Vector3f Y_AXIS = new Vector3f(0.0F, 1.0F, 0.0F);
   public static Vector3f Z_AXIS = new Vector3f(0.0F, 0.0F, 1.0F);
   public static float EPSILON = 1.0E-32F;

   public static Vector3f from(double doubleValue, double doubleValue2, double doubleValue3) {
      return new Vector3f((float)doubleValue, (float)doubleValue2, (float)doubleValue3);
   }

   public static Vector3f from(Vec3 vec) {
      return from(vec.xCoord, vec.yCoord, vec.zCoord);
   }

   public static Vector3f center(BlockPos pos) {
      return new Vector3f(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F);
   }

   public float dot(Vector3f vector3f) {
      return this.x * vector3f.x + this.y * vector3f.y + this.z * vector3f.z;
   }

   public Vector3f add(Vector3f vector3f) {
      return new Vector3f(this.x + vector3f.x, this.y + vector3f.y, this.z + vector3f.z);
   }

   public Vector3f add(float floatValue, float floatValue2, float floatValue3) {
      return new Vector3f(this.x + floatValue, this.y + floatValue2, this.z + floatValue3);
   }

   public Vector3f sub(Vector3f vector3f) {
      return new Vector3f(this.x - vector3f.x, this.y - vector3f.y, this.z - vector3f.z);
   }

   public Vector3f scale(float floatValue) {
      return new Vector3f(this.x * floatValue, this.y * floatValue, this.z * floatValue);
   }

   public float norm() {
      return MathHelper.sqrt_float(this.normSq());
   }

   public float normSq() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public Vector3f normalize() {
      float floatValue = this.normSq();
      return floatValue < EPSILON ? ZEROS : this.scale(MathHelper.sqrt_float(floatValue));
   }

   public AxisAlignedBB toBoundingBox(float floatValue, float floatValue2) {
      float floatValue3 = floatValue / 2.0F;
      return new AxisAlignedBB(this.x - floatValue3, this.y, this.z - floatValue3, this.x + floatValue3, this.y + floatValue2, this.z + floatValue3);
   }

   public Vector3f copy() {
      return new Vector3f(this.x, this.y, this.z);
   }

   public static Vector3f eulerAngles(float floatValue, float floatValue2) {
      float floatValue3 = MathHelper.cos(-floatValue * DEG_TO_RAD - PI);
      float floatValue4 = MathHelper.eS(-floatValue * DEG_TO_RAD - PI);
      float floatValue5 = -MathHelper.cos(-floatValue2 * DEG_TO_RAD);
      float floatValue6 = MathHelper.eS(-floatValue2 * DEG_TO_RAD);
      return new Vector3f(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5);
   }
}
