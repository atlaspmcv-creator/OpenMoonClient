public enum TokenType {
   IDENTIFIER("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."),
   NUMBER("0123456789", "0123456789."),
   OPERATOR("+-*/%!&|<>=", "&|="),
   COMMA(","),
   BRACKET_OPEN("("),
   BRACKET_CLOSE(")");

   private final String charsFirst;
   private final String charsNext;
   public static final TokenType[] VALUES = values();

   TokenType(String text) {
      this(text, "");
   }

   TokenType(String text, String text2) {
      this.charsFirst = text;
      this.charsNext = text2;
   }

   public String getCharsFirst() {
      return this.charsFirst;
   }

   public String getCharsNext() {
      return this.charsNext;
   }

   public static TokenType getTypeByFirstChar(char character) {
      for (TokenType tokenType : VALUES) {
         if (tokenType.getCharsFirst().indexOf(character) >= 0) {
            return tokenType;
         }
      }

      return null;
   }

   public boolean hasCharNext(char character) {
      return this.charsNext.indexOf(character) >= 0;
   }

   private static class IdentifierChars {
      static final String firstChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
      static final String nextChars = "0123456789";
   }
}
