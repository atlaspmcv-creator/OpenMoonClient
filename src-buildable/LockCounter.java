public class LockCounter {
   private int bsy;

   public boolean lock() {
      this.bsy++;
      return this.bsy == 1;
   }

   public boolean unlock() {
      if (this.bsy <= 0) {
         return false;
      }

      this.bsy--;
      return this.bsy == 0;
   }

   public boolean isLocked() {
      return this.bsy > 0;
   }

   public int getLockCount() {
      return this.bsy;
   }

   @Override
   public String toString() {
      return "lockCount: " + this.bsy;
   }
}
