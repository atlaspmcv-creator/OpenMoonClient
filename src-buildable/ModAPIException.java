import org.jetbrains.annotations.ApiStatus.Internal;

public class ModAPIException extends RuntimeException {
   private final String l;
   private final ErrorReason m;

   @Internal
   public ModAPIException(String text, ErrorReason errorReason) {
      super(String.format("Received error response '%s' from packet '%s'", errorReason, text));
      this.l = text;
      this.m = errorReason;
   }

   public String h() {
      return this.l;
   }

   public ErrorReason i() {
      return this.m;
   }

   @Override
   public String toString() {
      return "ModAPIException{identifier='" + this.l + "', reason=" + this.m + "} " + super.toString();
   }
}
