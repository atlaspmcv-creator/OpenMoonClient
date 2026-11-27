public class CounterInt {
   private final int bsj;
   private int value;

   public CounterInt(int value2) {
      this.bsj = value2;
      this.value = value2;
   }

   public synchronized int nextValue() {
      return this.value++;
   }

   public synchronized void reset() {
      this.value = this.bsj;
   }

   public int getValue() {
      return this.value;
   }
}
