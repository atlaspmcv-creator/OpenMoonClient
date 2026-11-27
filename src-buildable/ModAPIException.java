import org.jetbrains.annotations.ApiStatus.Internal;

public class ModAPIException extends RuntimeException {
   private final String identifier;
   private final ErrorReason reason;

   @Internal
   public ModAPIException(String text, ErrorReason errorReason) {
      super(String.format("Received error response '%s' from packet '%s'", errorReason, text));
      this.identifier = text;
      this.reason = errorReason;
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public ErrorReason getReason() {
      return this.reason;
   }

   @Override
   public String toString() {
      return "ModAPIException{identifier='" + this.identifier + "', reason=" + this.reason + "} " + super.toString();
   }
}
