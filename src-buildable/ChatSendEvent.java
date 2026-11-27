import lombok.Generated;

public class ChatSendEvent extends CancellableEvent {
   private String message;

   @Generated
   public String getMessage() {
      return this.message;
   }

   @Generated
   public ChatSendEvent setMessage(String text) {
      this.message = text;
      return this;
   }

   @Generated
   public ChatSendEvent(String text) {
      this.message = text;
   }
}
