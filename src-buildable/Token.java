public class Token {
   private final TokenType type;
   private final String text;

   public Token(TokenType tokenType, String text2) {
      this.type = tokenType;
      this.text = text2;
   }

   public TokenType getType() {
      return this.type;
   }

   public String getText() {
      return this.text;
   }

   @Override
   public String toString() {
      return this.text;
   }
}
