public class EqualsTokenHandler extends AttributeTokenHandler {
   public EqualsTokenHandler() {
      super(AttributeTokenType.EQUALS);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (attributeParserState.definingStruct && !attributeParserState.definingStructType) {
         attributeParserState.assignName = attributeParserState.currentDefinition.trim();
         attributeParserState.currentDefinition = "";
         attributeParserState.definingStructType = true;
      } else {
         attributeParserState.currentDefinition = attributeParserState.currentDefinition + character;
      }
   }
}
