import net.minecraft.world.World;

public class WorldPosition implements Cloneable {
   private World world;
   private double x;
   private double y;
   private double z;
   private float pitch;
   private float yaw;

   public WorldPosition(World world2, double doubleValue, double doubleValue2, double doubleValue3) {
      this(world2, doubleValue, doubleValue2, doubleValue3, 0.0F, 0.0F);
   }

   public WorldPosition(World world2, double doubleValue, double doubleValue2, double doubleValue3, float floatValue, float floatValue2) {
      this.world = world2;
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
      this.pitch = floatValue2;
      this.yaw = floatValue;
   }

   public World getWorld() {
      return this.world;
   }

   public void setWorld(World world2) {
      this.world = world2;
   }

   public double getX() {
      return this.x;
   }

   public void setX(double doubleValue) {
      this.x = doubleValue;
   }

   public void x(double doubleValue) {
      this.x += doubleValue;
   }

   public void y(double doubleValue) {
      this.x -= doubleValue;
   }

   public double getY() {
      return this.y;
   }

   public void z(double doubleValue) {
      this.y = doubleValue;
   }

   public void addY(double doubleValue) {
      this.y += doubleValue;
   }

   public void subtractY(double doubleValue) {
      this.y -= doubleValue;
   }

   public double getZ() {
      return this.z;
   }

   public void setZ(double doubleValue) {
      this.z = doubleValue;
   }

   public void addZ(double doubleValue) {
      this.z += doubleValue;
   }

   public void subtractZ(double doubleValue) {
      this.z -= doubleValue;
   }

   public float getYaw() {
      return this.yaw;
   }

   public void setYaw(float floatValue) {
      this.yaw = floatValue;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setPitch(float floatValue) {
      this.pitch = floatValue;
   }

   public WorldPosition add(WorldPosition worldPosition) {
      if (worldPosition != null && worldPosition.getWorld() == this.getWorld()) {
         this.x = this.x + worldPosition.x;
         this.y = this.y + worldPosition.y;
         this.z = this.z + worldPosition.z;
         return this;
      } else {
         throw new IllegalArgumentException("Cannot add Locations of differing worlds");
      }
   }

   public double distance2D(WorldPosition worldPosition) {
      return Math.sqrt(Math.pow(this.x - worldPosition.x, 2.0) + Math.pow(this.z - worldPosition.z, 2.0));
   }

   public double distance3D(WorldPosition worldPosition) {
      return Math.sqrt(Math.pow(this.x - worldPosition.x, 2.0) + Math.pow(this.y - worldPosition.y, 2.0) + Math.pow(this.z - worldPosition.z, 2.0));
   }

   public WorldPosition add(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x += doubleValue;
      this.y += doubleValue2;
      this.z += doubleValue3;
      return this;
   }

   public WorldPosition subtract(WorldPosition worldPosition) {
      if (worldPosition != null && worldPosition.getWorld() == this.getWorld()) {
         this.x = this.x - worldPosition.x;
         this.y = this.y - worldPosition.y;
         this.z = this.z - worldPosition.z;
         return this;
      } else {
         throw new IllegalArgumentException("Cannot add Locations of differing worlds");
      }
   }

   public WorldPosition subtract(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x -= doubleValue;
      this.y -= doubleValue2;
      this.z -= doubleValue3;
      return this;
   }

   public WorldPosition multiply(double doubleValue) {
      this.x *= doubleValue;
      this.y *= doubleValue;
      this.z *= doubleValue;
      return this;
   }

   public WorldPosition zero() {
      this.x = 0.0;
      this.y = 0.0;
      this.z = 0.0;
      return this;
   }

   @Override
   public boolean equals(Object object) {
      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      WorldPosition worldPosition = (WorldPosition)object;
      if (this.world == worldPosition.world || this.world != null && this.world.equals(worldPosition.world)) {
         if (Double.doubleToLongBits(this.x) != Double.doubleToLongBits(worldPosition.x)) {
            return false;
         } else if (Double.doubleToLongBits(this.y) != Double.doubleToLongBits(worldPosition.y)) {
            return false;
         } else if (Double.doubleToLongBits(this.z) != Double.doubleToLongBits(worldPosition.z)) {
            return false;
         } else {
            return Float.floatToIntBits(this.pitch) != Float.floatToIntBits(worldPosition.pitch)
               ? false
               : Float.floatToIntBits(this.yaw) == Float.floatToIntBits(worldPosition.yaw);
         }
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return "Location{world=" + this.world + ",x=" + this.x + ",y=" + this.y + ",z=" + this.z + ",pitch=" + this.pitch + ",yaw=" + this.yaw + "}";
   }

   public WorldPosition clone() {
      try {
         return (WorldPosition)super.clone();
      } catch (CloneNotSupportedException cloneNotSupportedException) {
         throw new Error(cloneNotSupportedException);
      }
   }
}
