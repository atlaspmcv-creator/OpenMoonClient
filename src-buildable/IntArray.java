public class IntArray {
   private int[] bso = null;
   private int position = 0;
   private int bsp = 0;

   public IntArray(int value) {
      this.bso = new int[value];
   }

   public void put(int value) {
      this.bso[this.position] = value;
      this.position++;
      if (this.bsp < this.position) {
         this.bsp = this.position;
      }
   }

   public void put(int value, int value2) {
      this.bso[value] = value2;
      if (this.bsp < value) {
         this.bsp = value;
      }
   }

   public void position(int value) {
      this.position = value;
   }

   public void put(int[] valueArray) {
      int value = valueArray.length;

      for (int value2 : valueArray) {
         this.bso[this.position] = value2;
         this.position++;
      }

      if (this.bsp < this.position) {
         this.bsp = this.position;
      }
   }

   public int get(int value) {
      return this.bso[value];
   }

   public int[] getArray() {
      return this.bso;
   }

   public void clear() {
      this.position = 0;
      this.bsp = 0;
   }

   public int getLimit() {
      return this.bsp;
   }

   public int getPosition() {
      return this.position;
   }
}
