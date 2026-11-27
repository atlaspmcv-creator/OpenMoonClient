import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;

public class AttributeTokenizer<T> {
   private static final Map<AttributeTokenType, AttributeTokenHandler> TYPE_MAP = new HashMap<AttributeTokenType, AttributeTokenHandler>() {
      {
         this.put(AttributeTokenType.PARENTHESES, new ParenthesesTokenHandler());
         this.put(AttributeTokenType.CLOSING_PARENTHESES, new ClosingParenthesesTokenHandler());
         this.put(AttributeTokenType.QUOTATION, new QuotationTokenHandler());
         this.put(AttributeTokenType.BRACKET, new BracketTokenHandler());
         this.put(AttributeTokenType.CLOSING_BRACKET, new ClosingBracketTokenHandler());
         this.put(AttributeTokenType.BRACES, new BracesTokenHandler());
         this.put(AttributeTokenType.CLOSING_BRACES, new ClosingBracesTokenHandler());
         this.put(AttributeTokenType.EQUALS, new EqualsTokenHandler());
         this.put(AttributeTokenType.COMMA, new CommaTokenHandler());
      }
   };
   private final AttributeFile<T> file;
   private final AttributeParserState state = new AttributeParserState();

   public List<AttributeDefinition> tokenize() {
      String text = this.file.content();
      String[] textArray = text.split("\n");

      for (String text2 : textArray) {
         char[] characterArray = text2.toCharArray();

         for (char character : characterArray) {
            AttributeTokenType attributeTokenType = AttributeTokenType.typeOf(character);
            if (attributeTokenType != null) {
               AttributeTokenHandler attributeTokenHandler = TYPE_MAP.get(attributeTokenType);
               attributeTokenHandler.handleToken(this.state, character);
            } else {
               this.state.currentDefinition = this.state.currentDefinition + character;
            }
         }

         if (this.state.definingStructType) {
            String text3 = this.state.parsingString ? this.state.currentDefinition : this.state.currentDefinition.replace(" ", "");
            this.state.structAssign.flow().add(new AssignmentNode(this.state.assignName, text3));
            this.state.definingStructType = false;
            this.state.assignName = "";
         }

         if (this.isArrayValueComplete(this.state)) {
            List list = this.state.arrayAssign.flow();
            list.add(new ValueNode(this.state.currentDefinition));
         }

         this.state.currentDefinition = "";
      }

      return this.state.definitions;
   }

   private boolean isArrayValueComplete(AttributeParserState attributeParserState) {
      return attributeParserState.definingArray && !attributeParserState.parsingString && !attributeParserState.currentDefinition.isBlank() && !attributeParserState.structArrayDefinition;
   }

   @Generated
   public AttributeTokenizer(AttributeFile<T> attributeFile) {
      this.file = attributeFile;
   }
}
