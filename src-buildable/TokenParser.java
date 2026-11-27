import java.io.IOException;
import java.io.PushbackReader;
import java.io.StringReader;
import java.util.ArrayList;

public class TokenParser {
   public static Token[] parse(String text) throws IOException, ParseException {
      StringReader stringReader = new StringReader(text);
      PushbackReader pushbackReader = new PushbackReader(stringReader);
      ArrayList list = new ArrayList();

      while (true) {
         int value = pushbackReader.read();
         if (value < 0) {
            return (Token[])list.toArray(new Token[0]);
         }

         char character = (char)value;
         if (!Character.isWhitespace(character)) {
            TokenType tokenType = TokenType.getTypeByFirstChar(character);
            if (tokenType == null) {
               throw new ParseException("Invalid character: '" + character + "', in: " + text);
            }

            Token token = readToken(character, tokenType, pushbackReader);
            list.add(token);
         }
      }
   }

   private static Token readToken(char character, TokenType tokenType, PushbackReader pushbackReader) throws IOException {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(character);

      while (true) {
         int value = pushbackReader.read();
         if (value < 0) {
            break;
         }

         char character2 = (char)value;
         if (!tokenType.hasCharNext(character2)) {
            pushbackReader.unread(character2);
            break;
         }

         stringBuilder.append(character2);
      }

      return new Token(tokenType, stringBuilder.toString());
   }
}
