import lombok.Generated;

public enum AttributeType {
   BYTE(5120, 1),
   UNSIGNED_BYTE(5121, 1),
   SHORT(5122, 2),
   UNSIGNED_SHORT(5123, 2),
   INT(5124, 4),
   UNSIGNED_INT(5125, 4),
   FLOAT(5126, 4),
   DOUBLE(5130, 8);

   private final int glType;
   private final int bytes;

   @Generated
   public int glType() {
      return this.glType;
   }

   @Generated
   public int bytes() {
      return this.bytes;
   }

   @Generated
   AttributeType(int value, int value2) {
      this.glType = value;
      this.bytes = value2;
   }
}
