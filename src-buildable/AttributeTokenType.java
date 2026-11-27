import java.util.Arrays;
import lombok.Generated;

public enum AttributeTokenType {
   PARENTHESES('('),
   CLOSING_PARENTHESES(')'),
   QUOTATION('"'),
   BRACKET('['),
   CLOSING_BRACKET(']'),
   BRACES('{'),
   CLOSING_BRACES('}'),
   EQUALS('='),
   COMMA(',');

   private final char character;

   public static AttributeTokenType typeOf(char character2) {
      return Arrays.stream(values()).filter(attributeTokenType -> attributeTokenType.character() == character2).findFirst().orElse(null);
   }

   @Generated
   public char character() {
      return this.character;
   }

   @Generated
   AttributeTokenType(char character2) {
      this.character = character2;
   }
}
