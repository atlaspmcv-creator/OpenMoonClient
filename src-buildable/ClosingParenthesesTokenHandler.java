public class ClosingParenthesesTokenHandler extends AttributeTokenHandler {
   public ClosingParenthesesTokenHandler() {
      super(AttributeTokenType.CLOSING_PARENTHESES);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      AttributeDefinition attributeDefinition = attributeParserState.typeDefinition;
      if (attributeDefinition != null && attributeParserState.typeDefinition.flow().isEmpty()) {
         attributeDefinition.flow().add(new ValueNode(attributeParserState.currentDefinition));
      }

      attributeParserState.definitions.add(attributeDefinition);
      attributeParserState.typeDefinition = null;
      attributeParserState.definingType = false;
   }
}
