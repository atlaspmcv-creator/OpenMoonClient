public class ParseException extends Exception {
   public ParseException(String text, Throwable throwable) {
      super(text, throwable);
   }

   public ParseException(String text) {
      super(text);
   }
}
