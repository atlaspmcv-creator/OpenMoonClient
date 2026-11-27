public interface ErrorReason {
   int getId();

   static ErrorReason a(int value) {
      StandardErrorReason standardErrorReason = StandardErrorReason.getById(value);
      return standardErrorReason != null ? standardErrorReason : new UnknownErrorReason(value);
   }
}
