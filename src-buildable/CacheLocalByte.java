public class CacheLocalByte {
   private int maxX = 18;
   private int maxY = 128;
   private int maxZ = 18;
   private int offsetX = 0;
   private int offsetY = 0;
   private int offsetZ = 0;
   private byte[][][] cache = null;
   private byte[] bsa = null;
   private int lastDz = 0;

   public CacheLocalByte(int value, int value2, int value3) {
      this.maxX = value;
      this.maxY = value2;
      this.maxZ = value3;
      this.cache = new byte[value][value2][value3];
      this.resetCache();
   }

   public void resetCache() {
      for (int value = 0; value < this.maxX; value++) {
         byte[][] byteValueArray = this.cache[value];

         for (int value2 = 0; value2 < this.maxY; value2++) {
            byte[] byteValueArray2 = byteValueArray[value2];

            for (int value3 = 0; value3 < this.maxZ; value3++) {
               byteValueArray2[value3] = -1;
            }
         }
      }
   }

   public void setOffset(int value, int value2, int value3) {
      this.offsetX = value;
      this.offsetY = value2;
      this.offsetZ = value3;
      this.resetCache();
   }

   public byte get(int value, int value2, int value3) {
      try {
         this.bsa = this.cache[value - this.offsetX][value2 - this.offsetY];
         this.lastDz = value3 - this.offsetZ;
         return this.bsa[this.lastDz];
      } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
         arrayIndexOutOfBoundsException.printStackTrace();
         return -1;
      }
   }

   public void setLast(byte byteValue) {
      try {
         this.bsa[this.lastDz] = byteValue;
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
