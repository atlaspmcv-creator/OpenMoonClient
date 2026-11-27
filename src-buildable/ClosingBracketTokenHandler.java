import java.util.List;

public class ClosingBracketTokenHandler extends AttributeTokenHandler {
   public ClosingBracketTokenHandler() {
      super(AttributeTokenType.CLOSING_BRACKET);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (attributeParserState.definingType && attributeParserState.typeDefinition != null) {
         if (this.hasPendingValue(attributeParserState)) {
            List list = attributeParserState.arrayAssign.flow();
            list.add(new ValueNode(attributeParserState.currentDefinition));
         }

         attributeParserState.typeDefinition.flow().add(attributeParserState.arrayAssign);
         attributeParserState.definingArray = false;
         attributeParserState.arrayAssign = null;
      } else {
         throw new AttributeParseException("Cannot assign array to nothing");
      }
   }
}
