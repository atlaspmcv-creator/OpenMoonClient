public class UnknownErrorReason implements ErrorReason {
   private final int n;

   UnknownErrorReason(int value) {
      this.n = value;
   }

   @Override
   public int getId() {
      return this.n;
   }

   @Override
   public String toString() {
      return "UnknownErrorReason{id=" + this.n + "}";
   }
}
