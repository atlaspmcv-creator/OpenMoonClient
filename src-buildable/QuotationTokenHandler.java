public class QuotationTokenHandler extends AttributeTokenHandler {
   public QuotationTokenHandler() {
      super(AttributeTokenType.QUOTATION);
   }

   @Override
   public void handleToken(AttributeParserState attributeParserState, char character) {
      if (!attributeParserState.parsingString) {
         attributeParserState.currentDefinition = "";
         attributeParserState.parsingString = true;
      } else {
         attributeParserState.parsingString = false;
      }
   }
}
