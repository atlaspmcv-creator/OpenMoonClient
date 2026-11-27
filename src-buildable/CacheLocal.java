public class CacheLocal {
   private int maxX = 18;
   private int maxY = 128;
   private int maxZ = 18;
   private int offsetX = 0;
   private int offsetY = 0;
   private int offsetZ = 0;
   private int[][][] cache = null;
   private int[] lastZs = null;
   private int lastDz = 0;

   public CacheLocal(int value, int value2, int value3) {
      this.maxX = value;
      this.maxY = value2;
      this.maxZ = value3;
      this.cache = new int[value][value2][value3];
      this.resetCache();
   }

   public void resetCache() {
      for (int value = 0; value < this.maxX; value++) {
         int[][] valueArray = this.cache[value];

         for (int value2 = 0; value2 < this.maxY; value2++) {
            int[] valueArray2 = valueArray[value2];

            for (int value3 = 0; value3 < this.maxZ; value3++) {
               valueArray2[value3] = -1;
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

   public int get(int value, int value2, int value3) {
      try {
         this.lastZs = this.cache[value - this.offsetX][value2 - this.offsetY];
         this.lastDz = value3 - this.offsetZ;
         return this.lastZs[this.lastDz];
      } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
         arrayIndexOutOfBoundsException.printStackTrace();
         return -1;
      }
   }

   public void setLast(int value) {
      try {
         this.lastZs[this.lastDz] = value;
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
