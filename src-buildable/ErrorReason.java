public interface ErrorReason {
   int getId();

   static ErrorReason fromId(int value) {
      StandardErrorReason standardErrorReason = StandardErrorReason.getById(value);
      return standardErrorReason != null ? standardErrorReason : new UnknownErrorReason(value);
   }
}
