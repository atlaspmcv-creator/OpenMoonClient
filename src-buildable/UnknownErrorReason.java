public class UnknownErrorReason implements ErrorReason {
   private final int id;

   UnknownErrorReason(int value) {
      this.id = value;
   }

   @Override
   public int getId() {
      return this.id;
   }

   @Override
   public String toString() {
      return "UnknownErrorReason{id=" + this.id + "}";
   }
}
