import java.util.List;

public class CommaTokenHandler extends AttributeTokenHandler {
   public CommaTokenHandler() {
      super(AttributeTokenType.COMMA);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (attributeParserState.definingStruct && attributeParserState.definingStructType) {
         List list = attributeParserState.structAssign.flow();
         String text = attributeParserState.parsingString ? attributeParserState.currentDefinition : attributeParserState.currentDefinition.replace(" ", "");
         list.add(new AssignmentNode(attributeParserState.assignName, text));
         attributeParserState.assignName = "";
         attributeParserState.currentDefinition = "";
         attributeParserState.definingStructType = false;
      } else if (this.hasPendingValue(attributeParserState)) {
         List list2 = attributeParserState.arrayAssign.flow();
         list2.add(new ValueNode(attributeParserState.currentDefinition));
         attributeParserState.currentDefinition = "";
      } else {
         attributeParserState.currentDefinition = attributeParserState.currentDefinition + character;
      }
   }
}
