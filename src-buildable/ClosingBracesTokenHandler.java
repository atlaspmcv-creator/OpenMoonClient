public class ClosingBracesTokenHandler extends AttributeTokenHandler {
   public ClosingBracesTokenHandler() {
      super(AttributeTokenType.CLOSING_BRACES);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (attributeParserState.definingArray && attributeParserState.arrayAssign != null) {
         attributeParserState.arrayAssign.flow().add(attributeParserState.structAssign);
      } else if (attributeParserState.typeDefinition != null) {
         attributeParserState.typeDefinition.flow().add(attributeParserState.structAssign);
      }

      if (attributeParserState.definingStructType) {
         String text = attributeParserState.parsingString ? attributeParserState.currentDefinition : attributeParserState.currentDefinition.replace(" ", "");
         attributeParserState.structAssign.flow().add(new AssignmentNode(attributeParserState.assignName, text));
         attributeParserState.definingStructType = false;
         attributeParserState.currentDefinition = "";
         attributeParserState.assignName = "";
      }

      attributeParserState.definingStruct = false;
   }
}
