import lombok.Generated;

public class TabCompleteEvent extends Event {
   private final String message;
   private String suggestion;
   private boolean suggestionFound;

   @Generated
   public String getMessage() {
      return this.message;
   }

   @Generated
   public String getSuggestion() {
      return this.suggestion;
   }

   @Generated
   public boolean hasSuggestion() {
      return this.suggestionFound;
   }

   @Generated
   public TabCompleteEvent setSuggestion(String text) {
      this.suggestion = text;
      return this;
   }

   @Generated
   public TabCompleteEvent setSuggestionFound(boolean flag) {
      this.suggestionFound = flag;
      return this;
   }

   @Generated
   public TabCompleteEvent(String text, String text2, boolean flag) {
      this.message = text;
      this.suggestion = text2;
      this.suggestionFound = flag;
   }
}
