import java.util.ArrayList;

public class ParenthesesTokenHandler extends AttributeTokenHandler {
   public ParenthesesTokenHandler() {
      super(AttributeTokenType.PARENTHESES);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      attributeParserState.definingType = true;
      attributeParserState.typeDefinition = new AttributeDefinition(attributeParserState.currentDefinition, new ArrayList<>());
      attributeParserState.currentDefinition = "";
   }
}
