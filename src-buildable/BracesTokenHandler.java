import java.util.ArrayList;

public class BracesTokenHandler extends AttributeTokenHandler {
   public BracesTokenHandler() {
      super(AttributeTokenType.BRACES);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (attributeParserState.definingArray) {
         attributeParserState.structArrayDefinition = true;
      }

      attributeParserState.structAssign = new StructNode(attributeParserState.currentDefinition.trim(), new ArrayList<>());
      attributeParserState.definingStruct = true;
   }
}
