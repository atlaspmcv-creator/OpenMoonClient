import java.util.ArrayList;

public class BracketTokenHandler extends AttributeTokenHandler {
   public BracketTokenHandler() {
      super(AttributeTokenType.BRACKET);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (!attributeParserState.definingType) {
         throw new AttributeParseException("Cannot assign array to nothing");
      }

      attributeParserState.definingArray = true;
      attributeParserState.arrayAssign = new ArrayNode(new ArrayList<>());
   }
}
